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

/**
 * Generates clean, print-ready 2-column A4 revision cheat sheets and
 * cut-out flashcard grid PDFs completely offline via Android PdfDocument.
 */
object PrintableSheetExporter {

    private fun exportsDir(context: Context): File =
        File(context.cacheDir, "exports").apply { mkdirs() }

    private fun sanitize(title: String): String = title.trim()
        .replace(Regex("[^a-zA-Z0-9_\\- ]"), "")
        .replace(Regex("\\s+"), "_")
        .take(44)
        .ifBlank { "ScholarDesk_Sheet" }

    fun exportTwoColumnCheatSheet(
        context: Context,
        title: String,
        subtitle: String,
        entries: List<Pair<String, String>>
    ): Result<Unit> = runCatching {
        val pageWidth = 595
        val pageHeight = 842
        val margin = 28f
        val colGap = 16f
        val colWidth = ((pageWidth - margin * 2 - colGap) / 2f).toInt()
        val bottomLimit = pageHeight - 38f

        val doc = PdfDocument()
        val titlePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#1F4E5F")
            textSize = 15f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        val subPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#5C5951")
            textSize = 8.5f
            typeface = Typeface.create(Typeface.SERIF, Typeface.ITALIC)
        }
        val headPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#1F4E5F")
            textSize = 9.5f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        val bodyPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#1B1C19")
            textSize = 8.5f
            typeface = Typeface.create(Typeface.SERIF, Typeface.NORMAL)
        }
        val rulePaint = Paint().apply {
            color = Color.parseColor("#C9C1B4")
            strokeWidth = 0.7f
        }

        var pageNum = 1
        var page = doc.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNum).create())
        var c = page.canvas
        var col = 0
        var y = margin + 40f

        fun drawHeader() {
            c.drawText(title, margin, margin + 12f, titlePaint)
            c.drawText(subtitle, margin, margin + 25f, subPaint)
            c.drawLine(margin, margin + 32f, pageWidth - margin, margin + 32f, rulePaint)
            val midX = margin + colWidth + colGap / 2f
            c.drawLine(midX, margin + 38f, midX, bottomLimit, rulePaint)
        }

        fun drawFooter() {
            c.drawText("ScholarDesk Printable 2-Column A4 Cheat Sheet", margin, pageHeight - 16f, subPaint)
            c.drawText("Page $pageNum", pageWidth - margin - 34f, pageHeight - 16f, subPaint)
        }

        drawHeader()

        entries.forEach { (heading, body) ->
            val hLayout = StaticLayout.Builder.obtain(heading, 0, heading.length, headPaint, colWidth).build()
            val bLayout = StaticLayout.Builder.obtain(body, 0, body.length, bodyPaint, colWidth)
                .setLineSpacing(1.5f, 1.1f)
                .build()
            val needed = hLayout.height + bLayout.height + 12f

            if (y + needed > bottomLimit) {
                if (col == 0) {
                    col = 1
                    y = margin + 40f
                } else {
                    drawFooter()
                    doc.finishPage(page)
                    pageNum++
                    page = doc.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNum).create())
                    c = page.canvas
                    col = 0
                    y = margin + 40f
                    drawHeader()
                }
            }

            val x = margin + col * (colWidth + colGap)
            c.save()
            c.translate(x, y)
            hLayout.draw(c)
            c.restore()
            y += hLayout.height + 2f

            c.save()
            c.translate(x, y)
            bLayout.draw(c)
            c.restore()
            y += bLayout.height + 6f
            c.drawLine(x, y, x + colWidth, y, rulePaint)
            y += 6f
        }

        drawFooter()
        doc.finishPage(page)

        val outFile = File(exportsDir(context), "${sanitize(title)}_2Col_A4.pdf")
        FileOutputStream(outFile).use { doc.writeTo(it) }
        doc.close()
        sharePdf(context, outFile, "Share Cheat Sheet PDF")
    }

    fun exportCutOutFlashcards(
        context: Context,
        title: String,
        cards: List<Pair<String, String>>
    ): Result<Unit> = runCatching {
        val pageWidth = 595
        val pageHeight = 842
        val margin = 26f
        val cols = 2
        val rows = 4
        val perPage = cols * rows
        val gap = 12f
        val headerH = 34f
        val cardW = (pageWidth - margin * 2 - gap) / cols
        val cardH = (pageHeight - margin * 2 - headerH - gap * (rows - 1) - 18f) / rows

        val doc = PdfDocument()
        val titlePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#1F4E5F")
            textSize = 14f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        val tagPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#7E643B")
            textSize = 7.5f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        val frontPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#1B1C19")
            textSize = 9.5f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        val backPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#3E3D37")
            textSize = 8.5f
            typeface = Typeface.create(Typeface.SERIF, Typeface.NORMAL)
        }
        val cutPaint = Paint().apply {
            color = Color.parseColor("#8D877D")
            style = Paint.Style.STROKE
            strokeWidth = 0.8f
            pathEffect = android.graphics.DashPathEffect(floatArrayOf(5f, 4f), 0f)
        }
        val dividerPaint = Paint().apply {
            color = Color.parseColor("#DCD6CC")
            strokeWidth = 0.6f
        }

        val totalPages = ((cards.size + perPage - 1) / perPage).coerceAtLeast(1)
        for (p in 0 until totalPages) {
            val page = doc.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, p + 1).create())
            val c = page.canvas
            c.drawText("$title — Cut-Out Flashcards (✂ along dashed lines)", margin, margin + 12f, titlePaint)
            c.drawText("Page ${p + 1}/$totalPages • Fold or cut each card", margin, margin + 24f, tagPaint)

            val slice = cards.drop(p * perPage).take(perPage)
            slice.forEachIndexed { idx, (front, back) ->
                val row = idx / cols
                val col = idx % cols
                val x = margin + col * (cardW + gap)
                val y = margin + headerH + row * (cardH + gap)
                c.drawRect(x, y, x + cardW, y + cardH, cutPaint)
                val pad = 10f
                val innerW = (cardW - pad * 2).toInt()
                c.drawText("CARD #${p * perPage + idx + 1} • FRONT", x + pad, y + 14f, tagPaint)

                val fLayout = StaticLayout.Builder.obtain(front.take(220), 0, front.take(220).length, frontPaint, innerW)
                    .setAlignment(Layout.Alignment.ALIGN_NORMAL)
                    .build()
                c.save()
                c.translate(x + pad, y + 22f)
                fLayout.draw(c)
                c.restore()

                val divY = y + cardH * 0.48f
                c.drawLine(x + pad, divY, x + cardW - pad, divY, dividerPaint)
                c.drawText("ANSWER", x + pad, divY + 12f, tagPaint)

                val bLayout = StaticLayout.Builder.obtain(back.take(300), 0, back.take(300).length, backPaint, innerW)
                    .setLineSpacing(1.5f, 1.08f)
                    .build()
                c.save()
                c.translate(x + pad, divY + 18f)
                bLayout.draw(c)
                c.restore()
            }
            doc.finishPage(page)
        }

        val outFile = File(exportsDir(context), "${sanitize(title)}_Flashcards.pdf")
        FileOutputStream(outFile).use { doc.writeTo(it) }
        doc.close()
        sharePdf(context, outFile, "Share Flashcards PDF")
    }

    private fun sharePdf(context: Context, file: File, chooser: String) {
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, file.nameWithoutExtension)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, chooser))
    }
}
