package com.example.core

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream

object StudyCardImageSharer {

    /**
     * Generates a clean portrait 1080x1350 study card PNG with ScholarDesk branding
     * inside cacheDir/exports/ and launches Android's share sheet via FileProvider.
     */
    fun generateCardFile(
        context: Context,
        badge: String,
        titleEn: String,
        titleHi: String,
        bodyEn: String,
        bodyHi: String,
        footerFact: String = ""
    ): Result<File> = runCatching {
        val width = 1080
        val height = 1350
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)

        // Clean royal navy -> indigo gradient backdrop
        val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(
                0f, 0f, width.toFloat(), height.toFloat(),
                Color.parseColor("#0F172A"),
                Color.parseColor("#1E3A8A"),
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), bgPaint)

        // Subtle inner white card panel
        val cardRect = RectF(64f, 88f, width - 64f, height - 110f)
        val cardPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#FFFFFF")
        }
        canvas.drawRoundRect(cardRect, 40f, 40f, cardPaint)

        // Accent top stripe inside card
        val stripePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.parseColor("#2563EB") }
        canvas.drawRoundRect(RectF(110f, 140f, 460f, 196f), 28f, 28f, stripePaint)

        val badgePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = 30f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        canvas.drawText(badge.take(26).uppercase(), 140f, 179f, badgePaint)

        var y = 270f
        y = drawWrappedText(canvas, titleEn, 110f, y, width - 220, 56f, "#0F172A", true) + 18f
        if (titleHi.isNotBlank()) {
            y = drawWrappedText(canvas, titleHi, 110f, y, width - 220, 42f, "#1D4ED8", true) + 28f
        }

        val divider = Paint().apply {
            color = Color.parseColor("#CBD5E1")
            strokeWidth = 3f
        }
        canvas.drawLine(110f, y, width - 110f, y, divider)
        y += 34f

        y = drawWrappedText(canvas, bodyEn, 110f, y, width - 220, 38f, "#334155", false) + 22f
        if (bodyHi.isNotBlank()) {
            y = drawWrappedText(canvas, bodyHi, 110f, y, width - 220, 36f, "#475569", false) + 26f
        }

        if (footerFact.isNotBlank() && y < height - 290f) {
            val factRect = RectF(110f, y, width - 110f, (y + 110f).coerceAtMost(height - 230f))
            val factBg = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.parseColor("#EFF6FF") }
            canvas.drawRoundRect(factRect, 20f, 20f, factBg)
            drawWrappedText(canvas, "KEY EXAM FACT: $footerFact", 136f, y + 24f, width - 272, 30f, "#1E40AF", true)
        }

        val footerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#E2E8F0")
            textSize = 30f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        canvas.drawText("ScholarDesk  •  Bilingual Study Card", 74f, height - 44f, footerPaint)

        val exportsDir = File(context.cacheDir, "exports").apply { mkdirs() }
        val file = File(exportsDir, "scholardesk_card_${System.currentTimeMillis()}.png")
        FileOutputStream(file).use { out ->
            bitmap.compress(Bitmap.CompressFormat.PNG, 95, out)
        }
        bitmap.recycle()
        file
    }

    fun shareStudyCard(
        context: Context,
        badge: String,
        titleEn: String,
        titleHi: String,
        bodyEn: String,
        bodyHi: String,
        footerFact: String = ""
    ): Result<Unit> = runCatching {
        val file = generateCardFile(context, badge, titleEn, titleHi, bodyEn, bodyHi, footerFact).getOrThrow()
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "image/png"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_TEXT, "$titleEn\n$titleHi")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, "Share Study Card"))
    }

    private fun drawWrappedText(
        canvas: Canvas,
        text: String,
        x: Float,
        y: Float,
        maxWidth: Int,
        textSizePx: Float,
        colorHex: String,
        bold: Boolean
    ): Float {
        val paint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor(colorHex)
            textSize = textSizePx
            typeface = Typeface.create(Typeface.SERIF, if (bold) Typeface.BOLD else Typeface.NORMAL)
        }
        val layout = StaticLayout.Builder.obtain(text, 0, text.length, paint, maxWidth)
            .setAlignment(Layout.Alignment.ALIGN_NORMAL)
            .setLineSpacing(4f, 1.15f)
            .setIncludePad(false)
            .build()
        canvas.save()
        canvas.translate(x, y)
        layout.draw(canvas)
        canvas.restore()
        return y + layout.height
    }
}
