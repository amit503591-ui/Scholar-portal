package com.example.core

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

object DocumentExporter {

    private fun exportsDir(context: Context): File =
        File(context.cacheDir, "exports").apply { mkdirs() }

    private fun sanitizeFileName(title: String): String =
        title.trim()
            .replace(Regex("[^a-zA-Z0-9_\\- ]"), "")
            .replace(Regex("\\s+"), "_")
            .take(48)
            .ifBlank { "ScholarDesk_Export" }

    fun exportPdfAndShare(
        context: Context,
        title: String,
        subtitle: String,
        body: String
    ): Result<Unit> = runCatching {
        val pageWidth = 595 // A4 width pt
        val pageHeight = 842 // A4 height pt
        val margin = 44
        val contentWidth = pageWidth - margin * 2

        val document = PdfDocument()
        val titlePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#1F4E5F")
            textSize = 20f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        val subtitlePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#5C5951")
            textSize = 11f
            typeface = Typeface.create(Typeface.SERIF, Typeface.ITALIC)
        }
        val bodyPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#1B1C19")
            textSize = 11.5f
            typeface = Typeface.create(Typeface.SERIF, Typeface.NORMAL)
        }
        val linePaint = Paint().apply {
            color = Color.parseColor("#D5CEC1")
            strokeWidth = 1f
        }

        val fullLines = body.replace("\r\n", "\n").split("\n")
        val paragraphs = mutableListOf<String>()
        fullLines.forEach { line -> paragraphs.add(line) }

        var pageNumber = 1
        var pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create()
        var page = document.startPage(pageInfo)
        var canvas = page.canvas
        var y = margin.toFloat()

        // Title header on page 1
        val titleLayout = StaticLayout.Builder.obtain(title, 0, title.length, titlePaint, contentWidth)
            .setAlignment(Layout.Alignment.ALIGN_NORMAL)
            .build()
        canvas.save()
        canvas.translate(margin.toFloat(), y)
        titleLayout.draw(canvas)
        canvas.restore()
        y += titleLayout.height + 6f

        if (subtitle.isNotBlank()) {
            canvas.drawText(subtitle, margin.toFloat(), y + 10f, subtitlePaint)
            y += 22f
        }
        canvas.drawLine(margin.toFloat(), y, (pageWidth - margin).toFloat(), y, linePaint)
        y += 18f

        paragraphs.forEach { para ->
            if (para.isBlank()) {
                y += 10f
                return@forEach
            }
            val layout = StaticLayout.Builder.obtain(para, 0, para.length, bodyPaint, contentWidth)
                .setLineSpacing(4f, 1.15f)
                .build()

            if (y + layout.height > pageHeight - margin) {
                drawFooter(canvas, pageWidth, pageHeight, margin, pageNumber, subtitlePaint)
                document.finishPage(page)
                pageNumber++
                pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create()
                page = document.startPage(pageInfo)
                canvas = page.canvas
                y = margin.toFloat()
            }

            canvas.save()
            canvas.translate(margin.toFloat(), y)
            layout.draw(canvas)
            canvas.restore()
            y += layout.height + 7f
        }

        drawFooter(canvas, pageWidth, pageHeight, margin, pageNumber, subtitlePaint)
        document.finishPage(page)

        val outFile = File(exportsDir(context), "${sanitizeFileName(title)}.pdf")
        FileOutputStream(outFile).use { stream -> document.writeTo(stream) }
        document.close()

        shareFile(context, outFile, "application/pdf", "Share PDF")
    }

    private fun drawFooter(
        canvas: android.graphics.Canvas,
        pageWidth: Int,
        pageHeight: Int,
        margin: Int,
        pageNumber: Int,
        paint: TextPaint
    ) {
        canvas.drawText("ScholarDesk Study Export", margin.toFloat(), (pageHeight - 20).toFloat(), paint)
        canvas.drawText("Page $pageNumber", (pageWidth - margin - 40).toFloat(), (pageHeight - 20).toFloat(), paint)
    }

    fun exportDocxAndShare(
        context: Context,
        title: String,
        subtitle: String,
        body: String
    ): Result<Unit> = runCatching {
        val outFile = File(exportsDir(context), "${sanitizeFileName(title)}.docx")
        val escapedTitle = xmlEscape(title)
        val escapedSub = xmlEscape(subtitle)
        val paragraphXml = buildString {
            append("<w:p><w:pPr><w:spacing w:after=\"120\"/></w:pPr><w:r><w:rPr><w:rFonts w:ascii=\"Times New Roman\" w:hAnsi=\"Times New Roman\"/><w:b/><w:sz w:val=\"36\"/><w:color w:val=\"1F4E5F\"/></w:rPr><w:t>$escapedTitle</w:t></w:r></w:p>")
            if (subtitle.isNotBlank()) {
                append("<w:p><w:pPr><w:spacing w:after=\"200\"/></w:pPr><w:r><w:rPr><w:rFonts w:ascii=\"Times New Roman\" w:hAnsi=\"Times New Roman\"/><w:i/><w:sz w:val=\"20\"/><w:color w:val=\"5C5951\"/></w:rPr><w:t>$escapedSub</w:t></w:r></w:p>")
            }
            body.replace("\r\n", "\n").split("\n").forEach { line ->
                val text = xmlEscape(line)
                if (text.isBlank()) {
                    append("<w:p/>")
                } else {
                    append("<w:p><w:pPr><w:spacing w:after=\"100\"/></w:pPr><w:r><w:rPr><w:rFonts w:ascii=\"Times New Roman\" w:hAnsi=\"Times New Roman\"/><w:sz w:val=\"22\"/></w:rPr><w:t xml:space=\"preserve\">$text</w:t></w:r></w:p>")
                }
            }
        }

        val contentTypes = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Types xmlns="http://schemas.openxmlformats.org/package/2006/content-types">
  <Default Extension="rels" ContentType="application/vnd.openxmlformats-package.relationships+xml"/>
  <Default Extension="xml" ContentType="application/xml"/>
  <Override PartName="/word/document.xml" ContentType="application/vnd.openxmlformats-officedocument.wordprocessingml.document.main+xml"/>
</Types>"""

        val rels = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
  <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument" Target="word/document.xml"/>
</Relationships>"""

        val documentXml = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<w:document xmlns:w="http://schemas.openxmlformats.org/wordprocessingml/2006/main">
  <w:body>
    $paragraphXml
    <w:sectPr><w:pgSz w:w="11906" w:h="16838"/><w:pgMar w:top="1080" w:right="1080" w:bottom="1080" w:left="1080"/></w:sectPr>
  </w:body>
</w:document>"""

        ZipOutputStream(FileOutputStream(outFile)).use { zip ->
            writeZipEntry(zip, "[Content_Types].xml", contentTypes)
            writeZipEntry(zip, "_rels/.rels", rels)
            writeZipEntry(zip, "word/document.xml", documentXml)
        }

        shareFile(
            context,
            outFile,
            "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
            "Share DOCX"
        )
    }

    private fun writeZipEntry(zip: ZipOutputStream, name: String, content: String) {
        zip.putNextEntry(ZipEntry(name))
        zip.write(content.toByteArray(Charsets.UTF_8))
        zip.closeEntry()
    }

    private fun xmlEscape(input: String): String = input
        .replace("&", "&amp;")
        .replace("<", "&lt;")
        .replace(">", "&gt;")
        .replace("\"", "&quot;")
        .replace("'", "&apos;")

    fun exportBlankOmrPdfAndShare(
        context: Context,
        title: String,
        totalQuestions: Int
    ): Result<Unit> = runCatching {
        val count = totalQuestions.coerceIn(20, 200)
        val pageWidth = 595 // A4 pt
        val pageHeight = 842
        val margin = 28
        val document = PdfDocument()

        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#1B1C19")
            textSize = 15f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#1B1C19")
            textSize = 8.5f
            typeface = Typeface.create(Typeface.SERIF, Typeface.NORMAL)
        }
        val smallBoldPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#1F4E5F")
            textSize = 8f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        val numPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#1B1C19")
            textSize = 8.2f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
            textAlign = Paint.Align.RIGHT
        }
        val bubblePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#1B1C19")
            style = Paint.Style.STROKE
            strokeWidth = 0.8f
        }
        val bubbleTextPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#3E3D37")
            textSize = 6.2f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }
        val boxPaint = Paint().apply {
            color = Color.parseColor("#444440")
            style = Paint.Style.STROKE
            strokeWidth = 0.9f
        }
        val markerPaint = Paint().apply {
            color = Color.BLACK
            style = Paint.Style.FILL
        }

        val perPage = 100
        val cols = 4
        val rowsPerCol = 25
        val totalPages = (count + perPage - 1) / perPage
        val options = listOf("A", "B", "C", "D")

        for (p in 0 until totalPages) {
            val startQ = p * perPage + 1
            val endQ = minOf(count, startQ + perPage - 1)
            val pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, p + 1).create()
            val page = document.startPage(pageInfo)
            val c = page.canvas

            // Corner optical alignment squares
            val mk = 12f
            c.drawRect(12f, 12f, 12f + mk, 12f + mk, markerPaint)
            c.drawRect(pageWidth - 12f - mk, 12f, pageWidth - 12f, 12f + mk, markerPaint)
            c.drawRect(12f, pageHeight - 12f - mk, 12f + mk, pageHeight - 12f, markerPaint)
            c.drawRect(pageWidth - 12f - mk, pageHeight - 12f - mk, pageWidth - 12f, pageHeight - 12f, markerPaint)

            var y = margin + 12f
            c.drawText(
                "$title  —  OMR ANSWER SHEET ($count Qs)",
                margin + 6f,
                y + 10f,
                titlePaint
            )
            c.drawText("Page ${p + 1} / $totalPages", (pageWidth - margin - 54).toFloat(), y + 10f, labelPaint)
            y += 22f

            // Student metadata boxes on page 1
            if (p == 0) {
                val boxH = 54f
                c.drawRect(margin.toFloat(), y, (pageWidth - margin).toFloat(), y + boxH, boxPaint)
                c.drawText("CANDIDATE NAME: ________________________________________", margin + 10f, y + 16f, labelPaint)
                c.drawText("DATE: ____ / ____ / ______", margin + 350f, y + 16f, labelPaint)
                c.drawText("ROLL NO: ___________________", margin + 10f, y + 36f, labelPaint)
                c.drawText("SET / SERIES:  (A)  (B)  (C)  (D)", margin + 185f, y + 36f, labelPaint)
                c.drawText("SUBJECT: ___________________", margin + 350f, y + 36f, labelPaint)
                c.drawText(
                    "Instructions: Darken ONE bubble completely with blue/black ballpoint pen. Do not fold or make stray marks.",
                    margin + 10f,
                    y + 49f,
                    smallBoldPaint
                )
                y += boxH + 16f
            } else {
                y += 10f
            }

            // Grid dimensions
            val gridTop = y
            val gridBottom = pageHeight - 54f
            val availableW = (pageWidth - margin * 2).toFloat()
            val colGap = 10f
            val colW = (availableW - colGap * (cols - 1)) / cols
            val headerH = 18f
            val rowH = ((gridBottom - gridTop - headerH) / rowsPerCol).coerceIn(18f, 26f)
            val bubbleR = 6.2f

            for (col in 0 until cols) {
                val colStartQ = startQ + col * rowsPerCol
                if (colStartQ > endQ) break
                val colX = margin + col * (colW + colGap)
                c.drawRect(colX, gridTop, colX + colW, gridTop + headerH + rowsPerCol * rowH, boxPaint)
                c.drawLine(colX, gridTop + headerH, colX + colW, gridTop + headerH, boxPaint)
                c.drawText("Q#", colX + 18f, gridTop + 12f, smallBoldPaint)
                val optStartX = colX + 36f
                val optStep = (colW - 42f) / 4f
                options.forEachIndexed { i, opt ->
                    c.drawText(opt, optStartX + i * optStep + optStep / 2f, gridTop + 12f, bubbleTextPaint)
                }

                for (r in 0 until rowsPerCol) {
                    val qNo = colStartQ + r
                    if (qNo > endQ) break
                    val rowCenterY = gridTop + headerH + r * rowH + rowH / 2f
                    c.drawText("$qNo", colX + 24f, rowCenterY + 3f, numPaint)
                    options.forEachIndexed { i, opt ->
                        val bx = optStartX + i * optStep + optStep / 2f
                        c.drawCircle(bx, rowCenterY, bubbleR, bubblePaint)
                        c.drawText(opt, bx, rowCenterY + 2.2f, bubbleTextPaint)
                    }
                    if (r > 0 && r % 5 == 0) {
                        val lineY = gridTop + headerH + r * rowH
                        val sepPaint = Paint().apply {
                            color = Color.parseColor("#CCCCCC")
                            strokeWidth = 0.5f
                        }
                        c.drawLine(colX, lineY, colX + colW, lineY, sepPaint)
                    }
                }
            }

            c.drawText(
                "ScholarDesk Printable OMR Sheet  •  Scan in OMR Evaluator with your Answer Key",
                margin.toFloat(),
                (pageHeight - 26).toFloat(),
                labelPaint
            )
            document.finishPage(page)
        }

        val outFile = File(exportsDir(context), "${sanitizeFileName(title)}_OMR_${count}Q.pdf")
        FileOutputStream(outFile).use { stream -> document.writeTo(stream) }
        document.close()

        shareFile(context, outFile, "application/pdf", "Print / Share Blank OMR Sheet")
    }

    fun exportCsvAndShare(
        context: Context,
        title: String,
        headers: List<String>,
        rows: List<List<String>>
    ): Result<Unit> = runCatching {
        val outFile = File(exportsDir(context), "${sanitizeFileName(title)}.csv")
        val content = buildString {
            append('\uFEFF') // UTF-8 BOM for Microsoft Excel
            appendLine(headers.joinToString(",") { csvEscape(it) })
            rows.forEach { row ->
                appendLine(row.joinToString(",") { csvEscape(it) })
            }
        }
        outFile.writeText(content, Charsets.UTF_8)
        shareFile(context, outFile, "text/csv", "Share CSV / Excel")
    }

    fun exportTextAndShare(
        context: Context,
        title: String,
        subtitle: String,
        body: String
    ): Result<Unit> = runCatching {
        val outFile = File(exportsDir(context), "${sanitizeFileName(title)}.txt")
        val content = buildString {
            append('\uFEFF') // UTF-8 BOM so Hindi/Devanagari displays properly everywhere
            appendLine(title)
            if (subtitle.isNotBlank()) appendLine(subtitle)
            appendLine("=".repeat(64))
            appendLine()
            append(body)
        }
        outFile.writeText(content, Charsets.UTF_8)
        shareFile(context, outFile, "text/plain", "Save / Share Book (.txt)")
    }

    private fun csvEscape(value: String): String {
        val neutralized = if (value.firstOrNull() in listOf('=', '+', '-', '@')) "'$value" else value
        return if (neutralized.any { it == ',' || it == '"' || it == '\n' || it == '\r' }) {
            "\"${neutralized.replace("\"", "\"\"")}\""
        } else {
            neutralized
        }
    }

    private fun shareFile(context: Context, file: File, mimeType: String, chooserTitle: String) {
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = mimeType
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, file.nameWithoutExtension)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, chooserTitle))
    }
}
