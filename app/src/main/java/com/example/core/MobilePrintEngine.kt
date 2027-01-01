package com.example.core

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.graphics.pdf.PdfRenderer
import android.hardware.usb.UsbConstants
import android.hardware.usb.UsbDevice
import android.hardware.usb.UsbManager
import android.net.Uri
import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo
import android.net.wifi.WifiManager
import android.os.Bundle
import android.os.CancellationSignal
import android.os.ParcelFileDescriptor
import android.print.PageRange
import android.print.PrintAttributes
import android.print.PrintDocumentAdapter
import android.print.PrintDocumentInfo
import android.print.PrintManager
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

enum class PrinterConnectionMode(val labelEn: String, val labelHi: String) {
    WIRELESS("Wireless (Wi-Fi / LAN)", "वायरलेस (Wi-Fi / LAN)"),
    WIRED_USB("Wired (USB OTG)", "वायर्ड (USB केबल)")
}

data class DetectedPrinterInfo(
    val id: String,
    val name: String,
    val mode: PrinterConnectionMode,
    val detail: String,
    val protocol: String
)

enum class PrintPageSize(
    val labelEn: String,
    val labelHi: String,
    val widthPt: Int,
    val heightPt: Int,
    val dimensionsLabel: String
) {
    A4("A4", "A4", 595, 842, "210 × 297 mm"),
    A3("A3", "A3", 842, 1191, "297 × 420 mm"),
    A5("A5", "A5", 420, 595, "148 × 210 mm"),
    LETTER("Letter", "लेटर", 612, 792, "8.5 × 11 in"),
    LEGAL("Legal", "लीगल", 612, 1008, "8.5 × 14 in"),
    TABLOID("Tabloid", "टैबलॉइड", 792, 1224, "11 × 17 in"),
    PHOTO_4X6("4×6 Photo", "4×6 फ़ोटो", 288, 432, "4 × 6 in");

    fun toMediaSize(landscape: Boolean): PrintAttributes.MediaSize {
        val base = when (this) {
            A4 -> PrintAttributes.MediaSize.ISO_A4
            A3 -> PrintAttributes.MediaSize.ISO_A3
            A5 -> PrintAttributes.MediaSize.ISO_A5
            LETTER -> PrintAttributes.MediaSize.NA_LETTER
            LEGAL -> PrintAttributes.MediaSize.NA_LEGAL
            TABLOID -> PrintAttributes.MediaSize.NA_TABLOID
            PHOTO_4X6 -> PrintAttributes.MediaSize.NA_INDEX_4X6
        }
        return if (landscape) base.asLandscape() else base.asPortrait()
    }

    fun effectivePoints(landscape: Boolean): Pair<Int, Int> =
        if (landscape) heightPt to widthPt else widthPt to heightPt
}

enum class PrintColorMode(val labelEn: String, val labelHi: String, val androidMode: Int) {
    COLOR("Color", "रंगीन", PrintAttributes.COLOR_MODE_COLOR),
    MONOCHROME("Black & White", "श्वेत-श्याम", PrintAttributes.COLOR_MODE_MONOCHROME)
}

enum class PrintSourceMode(val labelEn: String, val labelHi: String) {
    PDF("PDF File", "PDF फ़ाइल"),
    IMAGES("Photos / Camera", "फ़ोटो / कैमरा"),
    TEXT("Quick Notes / Text", "टेक्स्ट / नोट्स")
}

object MobilePrintEngine {

    private val networkServiceTypes = listOf(
        "_ipp._tcp." to "IPP / Mopria",
        "_ipps._tcp." to "Secure IPP",
        "_pdl-datastream._tcp." to "JetDirect (9100)",
        "_printer._tcp." to "LPD / LAN"
    )

    fun isUsbPrinterDevice(device: UsbDevice): Boolean {
        if (device.deviceClass == UsbConstants.USB_CLASS_PRINTER) return true
        for (i in 0 until device.interfaceCount) {
            if (device.getInterface(i).interfaceClass == UsbConstants.USB_CLASS_PRINTER) return true
        }
        val desc = "${device.manufacturerName.orEmpty()} ${device.productName.orEmpty()}".lowercase()
        return desc.contains("printer") || desc.contains("laserjet") || desc.contains("deskjet") ||
            desc.contains("ecotank") || desc.contains("pixma") || desc.contains("brother")
    }

    fun detectWiredUsbPrinters(context: Context): List<DetectedPrinterInfo> {
        val usbManager = context.getSystemService(Context.USB_SERVICE) as? UsbManager ?: return emptyList()
        return runCatching {
            usbManager.deviceList.values
                .filter { isUsbPrinterDevice(it) }
                .map { dev ->
                    val name = listOfNotNull(
                        dev.manufacturerName?.takeIf { it.isNotBlank() },
                        dev.productName?.takeIf { it.isNotBlank() }
                    ).joinToString(" ").ifBlank { "USB Printer (${dev.vendorId}:${dev.productId})" }
                    DetectedPrinterInfo(
                        id = "usb_${dev.deviceName}",
                        name = name,
                        mode = PrinterConnectionMode.WIRED_USB,
                        detail = "USB OTG connected • ${dev.deviceName}",
                        protocol = "USB Printer Class"
                    )
                }
        }.getOrDefault(emptyList())
    }

    /**
     * Scans BOTH wired USB OTG printers and wireless/LAN mDNS printers (IPP, IPPS, JetDirect, LPD).
     * Releases discovery listeners and Wi-Fi multicast lock automatically after timeoutMs.
     */
    suspend fun scanAllPrinters(
        context: Context,
        timeoutMs: Long = 3500L
    ): List<DetectedPrinterInfo> = withContext(Dispatchers.IO) {
        val found = LinkedHashMap<String, DetectedPrinterInfo>()
        detectWiredUsbPrinters(context).forEach { found[it.id] = it }

        val nsdManager = context.getSystemService(Context.NSD_SERVICE) as? NsdManager
        val wifiManager = context.applicationContext.getSystemService(Context.WIFI_SERVICE) as? WifiManager
        val multicastLock = runCatching {
            wifiManager?.createMulticastLock("scholardesk_printer_mdns")?.apply {
                setReferenceCounted(false)
                acquire()
            }
        }.getOrNull()

        val activeListeners = mutableListOf<NsdManager.DiscoveryListener>()
        if (nsdManager != null) {
            networkServiceTypes.forEach { (serviceType, protocolLabel) ->
                val listener = object : NsdManager.DiscoveryListener {
                    override fun onDiscoveryStarted(regType: String?) {}
                    override fun onStartDiscoveryFailed(serviceType: String?, errorCode: Int) {}
                    override fun onStopDiscoveryFailed(serviceType: String?, errorCode: Int) {}
                    override fun onDiscoveryStopped(serviceType: String?) {}
                    override fun onServiceLost(service: NsdServiceInfo?) {}
                    override fun onServiceFound(service: NsdServiceInfo?) {
                        val s = service ?: return
                        val rawName = s.serviceName?.trim().orEmpty().ifBlank { "Wireless Printer" }
                        val key = "net_${rawName.lowercase()}"
                        synchronized(found) {
                            if (!found.containsKey(key)) {
                                found[key] = DetectedPrinterInfo(
                                    id = key,
                                    name = rawName,
                                    mode = PrinterConnectionMode.WIRELESS,
                                    detail = "Wi-Fi / LAN discovered • Ready via Print Service",
                                    protocol = protocolLabel
                                )
                            }
                        }
                        runCatching {
                            @Suppress("DEPRECATION")
                            nsdManager.resolveService(s, object : NsdManager.ResolveListener {
                                override fun onResolveFailed(serviceInfo: NsdServiceInfo?, errorCode: Int) {}
                                override fun onServiceResolved(resolved: NsdServiceInfo?) {
                                    val r = resolved ?: return
                                    @Suppress("DEPRECATION")
                                    val host = r.host?.hostAddress.orEmpty()
                                    val port = r.port
                                    if (host.isNotBlank()) {
                                        synchronized(found) {
                                            found[key] = DetectedPrinterInfo(
                                                id = key,
                                                name = rawName,
                                                mode = PrinterConnectionMode.WIRELESS,
                                                detail = "IP: $host:$port",
                                                protocol = protocolLabel
                                            )
                                        }
                                    }
                                }
                            })
                        }
                    }
                }
                runCatching {
                    nsdManager.discoverServices(serviceType, NsdManager.PROTOCOL_DNS_SD, listener)
                    activeListeners.add(listener)
                }
            }
            delay(timeoutMs)
            activeListeners.forEach { listener ->
                runCatching { nsdManager.stopServiceDiscovery(listener) }
            }
        }
        runCatching {
            if (multicastLock?.isHeld == true) multicastLock.release()
        }
        synchronized(found) { found.values.toList() }
    }

    fun grayscalePaint(): Paint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG).apply {
        val cm = ColorMatrix().apply { setSaturation(0f) }
        colorFilter = ColorMatrixColorFilter(cm)
    }

    /**
     * Generates a print-ready PDF (with exact page size, orientation, and real Color or Grayscale output)
     * from images, an existing PDF URI, or plain text notes. Also doubles as "Save as PDF".
     */
    suspend fun buildPrintReadyPdf(
        context: Context,
        sourceMode: PrintSourceMode,
        pageSize: PrintPageSize,
        landscape: Boolean,
        colorMode: PrintColorMode,
        pdfUri: Uri? = null,
        images: List<Bitmap> = emptyList(),
        textBody: String = "",
        jobTitle: String = "ScholarDesk_Print"
    ): Result<File> = withContext(Dispatchers.IO) {
        runCatching {
            val (pw, ph) = pageSize.effectivePoints(landscape)
            val margin = if (pageSize == PrintPageSize.PHOTO_4X6) 10f else 28f
            val doc = PdfDocument()
            val drawPaint = if (colorMode == PrintColorMode.MONOCHROME) grayscalePaint() else Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)

            fun drawBitmapCentered(canvas: Canvas, bmp: Bitmap) {
                canvas.drawColor(Color.WHITE)
                val availW = (pw - margin * 2).coerceAtLeast(1f)
                val availH = (ph - margin * 2).coerceAtLeast(1f)
                val scale = min(availW / bmp.width.coerceAtLeast(1), availH / bmp.height.coerceAtLeast(1))
                val drawW = bmp.width * scale
                val drawH = bmp.height * scale
                val matrix = Matrix().apply {
                    postScale(scale, scale)
                    postTranslate((pw - drawW) / 2f, (ph - drawH) / 2f)
                }
                canvas.drawBitmap(bmp, matrix, drawPaint)
            }

            try {
                when (sourceMode) {
                    PrintSourceMode.IMAGES -> {
                        require(images.isNotEmpty()) { "Add at least one image or capture a photo to print." }
                        images.forEachIndexed { idx, bmp ->
                            val page = doc.startPage(PdfDocument.PageInfo.Builder(pw, ph, idx + 1).create())
                            drawBitmapCentered(page.canvas, bmp)
                            doc.finishPage(page)
                        }
                    }

                    PrintSourceMode.PDF -> {
                        val uri = pdfUri ?: throw IllegalArgumentException("Select a PDF file to print.")
                        val pfd = context.contentResolver.openFileDescriptor(uri, "r")
                            ?: throw IllegalStateException("Cannot open selected PDF.")
                        pfd.use { descriptor ->
                            PdfRenderer(descriptor).use { renderer ->
                                val count = renderer.pageCount.coerceAtMost(30)
                                require(count > 0) { "Selected PDF has no pages." }
                                for (i in 0 until count) {
                                    renderer.openPage(i).use { srcPage ->
                                        val renderScale = (1400f / max(srcPage.width, srcPage.height).coerceAtLeast(1)).coerceIn(0.6f, 2.2f)
                                        val rw = (srcPage.width * renderScale).roundToInt().coerceAtLeast(1)
                                        val rh = (srcPage.height * renderScale).roundToInt().coerceAtLeast(1)
                                        val bmp = Bitmap.createBitmap(rw, rh, Bitmap.Config.ARGB_8888)
                                        bmp.eraseColor(Color.WHITE)
                                        srcPage.render(bmp, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)

                                        val outPage = doc.startPage(PdfDocument.PageInfo.Builder(pw, ph, i + 1).create())
                                        drawBitmapCentered(outPage.canvas, bmp)
                                        doc.finishPage(outPage)
                                        bmp.recycle()
                                    }
                                }
                            }
                        }
                    }

                    PrintSourceMode.TEXT -> {
                        val clean = textBody.trim()
                        require(clean.isNotBlank()) { "Enter some text or notes to print." }
                        val inkColor = if (colorMode == PrintColorMode.MONOCHROME) Color.BLACK else Color.parseColor("#1F4E5F")
                        val bodyColor = if (colorMode == PrintColorMode.MONOCHROME) Color.BLACK else Color.parseColor("#1B1C19")
                        val contentW = (pw - margin * 2).toInt().coerceAtLeast(80)

                        val headingPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                            color = inkColor
                            textSize = if (pageSize == PrintPageSize.A3) 20f else 15f
                            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
                        }
                        val bodyPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                            color = bodyColor
                            textSize = when (pageSize) {
                                PrintPageSize.A3 -> 14f
                                PrintPageSize.A5 -> 10.5f
                                PrintPageSize.PHOTO_4X6 -> 9.5f
                                else -> 11.5f
                            }
                            typeface = Typeface.create(Typeface.SERIF, Typeface.NORMAL)
                        }

                        var pageNum = 1
                        var page = doc.startPage(PdfDocument.PageInfo.Builder(pw, ph, pageNum).create())
                        var canvas = page.canvas
                        canvas.drawColor(Color.WHITE)
                        var y = margin

                        val titleLayout = StaticLayout.Builder.obtain(jobTitle, 0, jobTitle.length, headingPaint, contentW).build()
                        canvas.save()
                        canvas.translate(margin, y)
                        titleLayout.draw(canvas)
                        canvas.restore()
                        y += titleLayout.height + 12f

                        clean.replace("\r\n", "\n").split("\n").forEach { para ->
                            if (para.isBlank()) {
                                y += 8f
                                return@forEach
                            }
                            val layout = StaticLayout.Builder.obtain(para, 0, para.length, bodyPaint, contentW)
                                .setAlignment(Layout.Alignment.ALIGN_NORMAL)
                                .setLineSpacing(3f, 1.15f)
                                .build()
                            if (y + layout.height > ph - margin) {
                                doc.finishPage(page)
                                pageNum++
                                page = doc.startPage(PdfDocument.PageInfo.Builder(pw, ph, pageNum).create())
                                canvas = page.canvas
                                canvas.drawColor(Color.WHITE)
                                y = margin
                            }
                            canvas.save()
                            canvas.translate(margin, y)
                            layout.draw(canvas)
                            canvas.restore()
                            y += layout.height + 6f
                        }
                        doc.finishPage(page)
                    }
                }

                val safe = jobTitle.replace(Regex("[^a-zA-Z0-9_\\- ]"), "").replace(Regex("\\s+"), "_").take(36).ifBlank { "Print" }
                val outFile = File(DocumentPhotoToolsEngine.exportsDir(context), "${safe}_${pageSize.name}_${System.currentTimeMillis()}.pdf")
                FileOutputStream(outFile).use { doc.writeTo(it) }
                outFile
            } finally {
                doc.close()
            }
        }
    }

    /**
     * Launches Android's native system Print Manager with exact MediaSize (A4/A3/A5/Letter/Legal/etc.),
     * ColorMode (Color / Black & White), and orientation. Automatically exposes ALL connected
     * Wireless, Wired USB, Wi-Fi Direct, Bluetooth, Mopria printers AND built-in "Save as PDF".
     */
    fun launchSystemPrint(
        context: Context,
        pdfFile: File,
        jobName: String,
        pageSize: PrintPageSize,
        landscape: Boolean,
        colorMode: PrintColorMode,
        copies: Int
    ): Result<Unit> = runCatching {
        val printManager = context.getSystemService(Context.PRINT_SERVICE) as? PrintManager
            ?: throw IllegalStateException("Android Print Service is unavailable on this device.")

        val attributes = PrintAttributes.Builder()
            .setMediaSize(pageSize.toMediaSize(landscape))
            .setColorMode(colorMode.androidMode)
            .setMinMargins(PrintAttributes.Margins.NO_MARGINS)
            .build()

        val safeJob = "$jobName (${pageSize.labelEn}, ${colorMode.labelEn}, x${copies.coerceIn(1, 20)})"
        printManager.print(
            safeJob,
            ScholarPrintDocumentAdapter(pdfFile, jobName),
            attributes
        )
    }

    private class ScholarPrintDocumentAdapter(
        private val file: File,
        private val docName: String
    ) : PrintDocumentAdapter() {
        override fun onLayout(
            oldAttributes: PrintAttributes?,
            newAttributes: PrintAttributes?,
            cancellationSignal: CancellationSignal?,
            callback: LayoutResultCallback?,
            extras: Bundle?
        ) {
            if (cancellationSignal?.isCanceled == true) {
                callback?.onLayoutCancelled()
                return
            }
            val info = PrintDocumentInfo.Builder(docName.ifBlank { file.name })
                .setContentType(PrintDocumentInfo.CONTENT_TYPE_DOCUMENT)
                .setPageCount(PrintDocumentInfo.PAGE_COUNT_UNKNOWN)
                .build()
            callback?.onLayoutFinished(info, true)
        }

        override fun onWrite(
            pages: Array<out PageRange>?,
            destination: ParcelFileDescriptor?,
            cancellationSignal: CancellationSignal?,
            callback: WriteResultCallback?
        ) {
            if (destination == null) {
                callback?.onWriteFailed("Invalid print destination")
                return
            }
            runCatching {
                FileInputStream(file).use { input ->
                    FileOutputStream(destination.fileDescriptor).use { output ->
                        val buffer = ByteArray(16 * 1024)
                        while (true) {
                            if (cancellationSignal?.isCanceled == true) {
                                callback?.onWriteCancelled()
                                return
                            }
                            val read = input.read(buffer)
                            if (read <= 0) break
                            output.write(buffer, 0, read)
                        }
                    }
                }
                callback?.onWriteFinished(arrayOf(PageRange.ALL_PAGES))
            }.onFailure { err ->
                callback?.onWriteFailed(err.localizedMessage ?: "Failed writing print stream")
            }
        }
    }
}
