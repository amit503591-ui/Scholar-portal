package com.example.core

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Matrix
import android.graphics.pdf.PdfDocument
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import android.os.Build
import androidx.core.content.FileProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

enum class OutputImageFormat(val label: String, val extension: String, val mimeType: String) {
    JPEG("JPEG", "jpg", "image/jpeg"),
    PNG("PNG", "png", "image/png"),
    WEBP("WebP", "webp", "image/webp")
}

enum class PdfPagePreset(val labelEn: String, val labelHi: String, val widthPt: Int, val heightPt: Int) {
    A4("A4", "A4 आकार", 595, 842),
    LETTER("Letter", "लेटर आकार", 612, 792),
    FIT_IMAGE("Fit Image", "इमेज अनुसार", 0, 0)
}

data class ExamPhotoPreset(
    val id: String,
    val labelEn: String,
    val labelHi: String,
    val widthPx: Int,
    val heightPx: Int,
    val maxKb: Int,
    val format: OutputImageFormat = OutputImageFormat.JPEG
)

data class ResizedImageResult(
    val bytes: ByteArray,
    val widthPx: Int,
    val heightPx: Int,
    val qualityUsed: Int,
    val format: OutputImageFormat,
    val previewBitmap: Bitmap,
    val tempFile: File
) {
    val sizeKb: Double get() = bytes.size / 1024.0
}

data class ConvertedPdfResult(
    val file: File,
    val sizeBytes: Long,
    val pageCount: Int,
    val qualityUsed: Int
) {
    val sizeKb: Double get() = sizeBytes / 1024.0
}

data class PdfImagePageResult(
    val pageNumber: Int,
    val file: File,
    val previewBitmap: Bitmap,
    val widthPx: Int,
    val heightPx: Int,
    val sizeBytes: Long,
    val qualityUsed: Int,
    val format: OutputImageFormat
) {
    val sizeKb: Double get() = sizeBytes / 1024.0
}

object DocumentPhotoToolsEngine {

    val examPhotoPresets: List<ExamPhotoPreset> = listOf(
        ExamPhotoPreset("passport", "Passport", "पासपोर्ट", 350, 450, 50),
        ExamPhotoPreset("signature", "Signature", "हस्ताक्षर", 300, 100, 20),
        ExamPhotoPreset("ssc_rrb", "SSC / RRB", "SSC / रेलवे", 200, 230, 50),
        ExamPhotoPreset("rssb_rpsc", "RSSB / RPSC", "राजस्थान फ़ॉर्म", 300, 400, 100),
        ExamPhotoPreset("thumb", "Thumbprint", "अँगूठे का निशान", 240, 240, 30),
        ExamPhotoPreset("hd_doc", "HD Document", "दस्तावेज़ स्कैन", 1200, 1600, 250)
    )

    fun createCameraCaptureTarget(context: Context): Pair<File, Uri> {
        val dir = File(context.cacheDir, "camera").apply { mkdirs() }
        val file = File(dir, "capture_${System.currentTimeMillis()}.jpg")
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        return file to uri
    }

    fun exportsDir(context: Context): File =
        File(context.cacheDir, "exports").apply { mkdirs() }

    private fun compressFormat(format: OutputImageFormat): Bitmap.CompressFormat = when (format) {
        OutputImageFormat.JPEG -> Bitmap.CompressFormat.JPEG
        OutputImageFormat.PNG -> Bitmap.CompressFormat.PNG
        OutputImageFormat.WEBP -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            Bitmap.CompressFormat.WEBP_LOSSY
        } else {
            @Suppress("DEPRECATION")
            Bitmap.CompressFormat.WEBP
        }
    }

    fun encodeBitmap(bitmap: Bitmap, format: OutputImageFormat, quality: Int): ByteArray {
        val out = ByteArrayOutputStream()
        val safeQuality = quality.coerceIn(1, 100)
        val source = if (format == OutputImageFormat.JPEG && bitmap.hasAlpha()) {
            val flattened = Bitmap.createBitmap(bitmap.width, bitmap.height, Bitmap.Config.ARGB_8888)
            val canvas = Canvas(flattened)
            canvas.drawColor(Color.WHITE)
            canvas.drawBitmap(bitmap, 0f, 0f, null)
            flattened
        } else bitmap
        source.compress(compressFormat(format), safeQuality, out)
        if (source !== bitmap) source.recycle()
        return out.toByteArray()
    }

    /**
     * Scales bitmap to target dimensions (exact or aspect-locked), then uses binary search on
     * compression quality (plus gentle downscaling if needed for strict KB targets) to fit maxKb.
     */
    fun compressBitmapToTarget(
        source: Bitmap,
        targetWidthPx: Int?,
        targetHeightPx: Int?,
        lockAspectRatio: Boolean,
        maxKb: Int?,
        format: OutputImageFormat,
        initialQuality: Int = 92
    ): Pair<ByteArray, Triple<Int, Int, Int>> {
        val origW = source.width.coerceAtLeast(1)
        val origH = source.height.coerceAtLeast(1)

        val (scaledW, scaledH) = when {
            targetWidthPx != null && targetWidthPx > 0 && targetHeightPx != null && targetHeightPx > 0 -> {
                if (lockAspectRatio) {
                    val ratio = min(targetWidthPx.toFloat() / origW, targetHeightPx.toFloat() / origH)
                    (origW * ratio).roundToInt().coerceAtLeast(1) to (origH * ratio).roundToInt().coerceAtLeast(1)
                } else {
                    targetWidthPx.coerceIn(16, 4096) to targetHeightPx.coerceIn(16, 4096)
                }
            }
            targetWidthPx != null && targetWidthPx > 0 -> {
                val ratio = targetWidthPx.toFloat() / origW
                targetWidthPx.coerceIn(16, 4096) to (origH * ratio).roundToInt().coerceAtLeast(1)
            }
            targetHeightPx != null && targetHeightPx > 0 -> {
                val ratio = targetHeightPx.toFloat() / origH
                (origW * ratio).roundToInt().coerceAtLeast(1) to targetHeightPx.coerceIn(16, 4096)
            }
            else -> origW to origH
        }

        var working = if (scaledW != origW || scaledH != origH) {
            Bitmap.createScaledBitmap(source, scaledW, scaledH, true)
        } else {
            source.copy(Bitmap.Config.ARGB_8888, false)
        }

        val targetBytes = maxKb?.takeIf { it > 0 }?.times(1024)
        var bestBytes = encodeBitmap(working, format, initialQuality)
        var bestQuality = initialQuality

        if (targetBytes != null && bestBytes.size > targetBytes) {
            // PNG is lossless; only lossy formats support quality binary search before downscaling
            if (format != OutputImageFormat.PNG) {
                var low = 10
                var high = initialQuality.coerceAtLeast(15)
                var fitBytes: ByteArray? = null
                var fitQuality = low
                while (low <= high) {
                    val mid = (low + high) / 2
                    val attempt = encodeBitmap(working, format, mid)
                    if (attempt.size <= targetBytes) {
                        fitBytes = attempt
                        fitQuality = mid
                        low = mid + 1
                    } else {
                        high = mid - 1
                    }
                }
                if (fitBytes != null) {
                    bestBytes = fitBytes
                    bestQuality = fitQuality
                } else {
                    bestBytes = encodeBitmap(working, format, 10)
                    bestQuality = 10
                }
            }

            // If still above targetBytes, gently downscale up to 5 steps
            var steps = 0
            while (bestBytes.size > targetBytes && steps < 5 && max(working.width, working.height) > 80) {
                val nw = (working.width * 0.80f).roundToInt().coerceAtLeast(48)
                val nh = (working.height * 0.80f).roundToInt().coerceAtLeast(48)
                val next = Bitmap.createScaledBitmap(working, nw, nh, true)
                if (next !== working) working.recycle()
                working = next
                bestQuality = if (format == OutputImageFormat.PNG) 100 else 65
                bestBytes = encodeBitmap(working, format, bestQuality)
                if (format != OutputImageFormat.PNG && bestBytes.size > targetBytes) {
                    bestBytes = encodeBitmap(working, format, 25)
                    bestQuality = 25
                }
                steps++
            }
        }

        val outW = working.width
        val outH = working.height
        working.recycle()
        return bestBytes to Triple(outW, outH, bestQuality)
    }

    suspend fun resizeImage(
        context: Context,
        source: Bitmap,
        targetWidthPx: Int?,
        targetHeightPx: Int?,
        lockAspectRatio: Boolean,
        maxKb: Int?,
        format: OutputImageFormat,
        quality: Int = 92
    ): Result<ResizedImageResult> = withContext(Dispatchers.IO) {
        runCatching {
            val (bytes, meta) = compressBitmapToTarget(
                source = source,
                targetWidthPx = targetWidthPx,
                targetHeightPx = targetHeightPx,
                lockAspectRatio = lockAspectRatio,
                maxKb = maxKb,
                format = format,
                initialQuality = quality
            )
            val file = File(exportsDir(context), "resized_${System.currentTimeMillis()}.${format.extension}")
            FileOutputStream(file).use { it.write(bytes) }
            val preview = BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
                ?: Bitmap.createScaledBitmap(source, meta.first.coerceAtLeast(1), meta.second.coerceAtLeast(1), true)
            ResizedImageResult(
                bytes = bytes,
                widthPx = meta.first,
                heightPx = meta.second,
                qualityUsed = meta.third,
                format = format,
                previewBitmap = preview,
                tempFile = file
            )
        }
    }

    /**
     * Converts a list of images into a single PDF, iteratively lowering JPEG quality and
     * page image resolution if targetMaxKb is specified so the final PDF respects the size cap.
     */
    suspend fun imagesToPdf(
        context: Context,
        bitmaps: List<Bitmap>,
        pagePreset: PdfPagePreset,
        targetMaxKb: Int?
    ): Result<ConvertedPdfResult> = withContext(Dispatchers.IO) {
        runCatching {
            require(bitmaps.isNotEmpty()) { "Please add at least one image." }
            val targetBytes = targetMaxKb?.takeIf { it > 0 }?.times(1024L)
            val maxSideSteps = if (targetBytes == null) listOf(1600) else listOf(1400, 1100, 850, 650, 480)
            val qualitySteps = if (targetBytes == null) listOf(88) else listOf(82, 65, 48, 32, 20)

            val outFile = File(exportsDir(context), "ScholarDesk_Images_${System.currentTimeMillis()}.pdf")
            var finalSize = 0L
            var usedQuality = qualitySteps.first()

            outer@ for (stepIdx in maxSideSteps.indices) {
                val maxSide = maxSideSteps[stepIdx]
                val q = qualitySteps[stepIdx]
                val doc = PdfDocument()
                try {
                    bitmaps.forEachIndexed { idx, raw ->
                        val ratio = min(1f, maxSide.toFloat() / max(raw.width, raw.height).coerceAtLeast(1))
                        val scaledW = (raw.width * ratio).roundToInt().coerceAtLeast(1)
                        val scaledH = (raw.height * ratio).roundToInt().coerceAtLeast(1)
                        val scaled = if (ratio < 0.99f) {
                            Bitmap.createScaledBitmap(raw, scaledW, scaledH, true)
                        } else raw

                        val jpegBytes = encodeBitmap(scaled, OutputImageFormat.JPEG, q)
                        val compressedBmp = BitmapFactory.decodeByteArray(jpegBytes, 0, jpegBytes.size) ?: scaled

                        val (pw, ph) = if (pagePreset == PdfPagePreset.FIT_IMAGE) {
                            compressedBmp.width.coerceIn(200, 1200) to compressedBmp.height.coerceIn(200, 1600)
                        } else {
                            pagePreset.widthPt to pagePreset.heightPt
                        }

                        val page = doc.startPage(PdfDocument.PageInfo.Builder(pw, ph, idx + 1).create())
                        val canvas = page.canvas
                        canvas.drawColor(Color.WHITE)

                        val margin = if (pagePreset == PdfPagePreset.FIT_IMAGE) 0f else 18f
                        val availW = (pw - margin * 2).coerceAtLeast(1f)
                        val availH = (ph - margin * 2).coerceAtLeast(1f)
                        val fitScale = min(availW / compressedBmp.width, availH / compressedBmp.height)
                        val drawW = compressedBmp.width * fitScale
                        val drawH = compressedBmp.height * fitScale
                        val left = (pw - drawW) / 2f
                        val top = (ph - drawH) / 2f
                        val matrix = Matrix().apply {
                            postScale(fitScale, fitScale)
                            postTranslate(left, top)
                        }
                        canvas.drawBitmap(compressedBmp, matrix, null)
                        doc.finishPage(page)

                        if (compressedBmp !== raw && compressedBmp !== scaled) compressedBmp.recycle()
                        if (scaled !== raw) scaled.recycle()
                    }
                    FileOutputStream(outFile).use { doc.writeTo(it) }
                } finally {
                    doc.close()
                }
                finalSize = outFile.length()
                usedQuality = q
                if (targetBytes == null || finalSize <= targetBytes) break@outer
            }

            ConvertedPdfResult(
                file = outFile,
                sizeBytes = finalSize,
                pageCount = bitmaps.size,
                qualityUsed = usedQuality
            )
        }
    }

    /**
     * Renders PDF pages to JPEG/PNG/WebP images honoring maxSidePx and optional per-image maxKb.
     */
    suspend fun pdfToImages(
        context: Context,
        pdfUri: Uri,
        startPageOneBased: Int,
        endPageOneBased: Int,
        maxSidePx: Int,
        maxKbPerImage: Int?,
        format: OutputImageFormat
    ): Result<List<PdfImagePageResult>> = withContext(Dispatchers.IO) {
        runCatching {
            val out = mutableListOf<PdfImagePageResult>()
            val pfd = context.contentResolver.openFileDescriptor(pdfUri, "r")
                ?: throw IllegalStateException("Cannot open selected PDF file.")
            pfd.use { descriptor ->
                PdfRenderer(descriptor).use { renderer ->
                    val total = renderer.pageCount
                    if (total <= 0) throw IllegalStateException("PDF has no readable pages.")
                    val startIdx = (startPageOneBased - 1).coerceIn(0, total - 1)
                    val endIdx = (endPageOneBased - 1).coerceIn(startIdx, min(total - 1, startIdx + 19))

                    for (i in startIdx..endIdx) {
                        renderer.openPage(i).use { page ->
                            val scale = (maxSidePx.toFloat() / max(page.width, page.height).coerceAtLeast(1)).coerceIn(0.4f, 3.0f)
                            val w = (page.width * scale).roundToInt().coerceAtLeast(1)
                            val h = (page.height * scale).roundToInt().coerceAtLeast(1)
                            val rendered = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
                            rendered.eraseColor(Color.WHITE)
                            page.render(rendered, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)

                            val (bytes, meta) = compressBitmapToTarget(
                                source = rendered,
                                targetWidthPx = w,
                                targetHeightPx = h,
                                lockAspectRatio = true,
                                maxKb = maxKbPerImage,
                                format = format,
                                initialQuality = 90
                            )
                            val file = File(exportsDir(context), "pdf_page_${i + 1}_${System.currentTimeMillis()}.${format.extension}")
                            FileOutputStream(file).use { it.write(bytes) }
                            val preview = BitmapFactory.decodeByteArray(bytes, 0, bytes.size) ?: rendered
                            if (preview !== rendered) rendered.recycle()
                            out.add(
                                PdfImagePageResult(
                                    pageNumber = i + 1,
                                    file = file,
                                    previewBitmap = preview,
                                    widthPx = meta.first,
                                    heightPx = meta.second,
                                    sizeBytes = bytes.size.toLong(),
                                    qualityUsed = meta.third,
                                    format = format
                                )
                            )
                        }
                    }
                }
            }
            out
        }
    }

    fun shareFile(context: Context, file: File, mimeType: String, chooserTitle: String) {
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = mimeType
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        runCatching { context.startActivity(Intent.createChooser(intent, chooserTitle)) }
    }

    fun shareMultipleFiles(context: Context, files: List<File>, mimeType: String, chooserTitle: String) {
        if (files.isEmpty()) return
        val uris = ArrayList(files.map { FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", it) })
        val intent = Intent(Intent.ACTION_SEND_MULTIPLE).apply {
            type = mimeType
            putParcelableArrayListExtra(Intent.EXTRA_STREAM, uris)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        runCatching { context.startActivity(Intent.createChooser(intent, chooserTitle)) }
    }

    fun copyFileToUri(context: Context, source: File, destUri: Uri): Result<Unit> = runCatching {
        context.contentResolver.openOutputStream(destUri)?.use { out ->
            source.inputStream().use { input -> input.copyTo(out) }
        } ?: throw IllegalStateException("Could not open save destination.")
    }
}
