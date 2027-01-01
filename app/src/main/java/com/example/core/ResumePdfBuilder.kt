package com.example.core

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

enum class ResumeTemplate(val labelEn: String, val labelHi: String, val accentHex: String) {
    CLASSIC("Classic Academic", "औपचारिक", "#1F4E5F"),
    MODERN("Modern Accent", "आधुनिक", "#2E5A3E"),
    GOVT_BIODATA("Govt Bio-Data", "सरकारी बायोडाटा", "#6B3A2A")
}

data class ResumeDraft(
    val fullName: String = "",
    val headline: String = "",
    val email: String = "",
    val phone: String = "",
    val address: String = "",
    val objective: String = "",
    val education: String = "",
    val skills: String = "",
    val experience: String = "",
    val certifications: String = "",
    val languages: String = "Hindi, English",
    val declaration: String = "I hereby declare that all information stated above is true to the best of my knowledge and belief."
)

object ResumePdfBuilder {

    /**
     * Offline heuristic parser extracting email, phone, name, education, skills, and experience
     * lines from uploaded TXT/DOCX/notes text when offline or as a baseline before AI refinement.
     */
    fun parseTextIntoDraft(rawText: String): ResumeDraft {
        val text = rawText.replace("\r\n", "\n").trim()
        if (text.isBlank()) return ResumeDraft()

        val lines = text.lines().map { it.trim() }.filter { it.isNotBlank() }
        val email = Regex("[A-Za-z0-9._%+\\-]+@[A-Za-z0-9.\\-]+\\.[A-Za-z]{2,}").find(text)?.value.orEmpty()
        val phone = Regex("(?:\\+91[\\s\\-]?)?[6-9]\\d{9}").find(text)?.value.orEmpty()

        val firstNonContact = lines.firstOrNull { l ->
            !l.contains("@") && l.length in 3..42 && l.count(Char::isDigit) < 4
        }.orEmpty()

        val eduLines = lines.filter { l ->
            val low = l.lowercase()
            low.contains("b.a") || low.contains("b.sc") || low.contains("b.com") ||
                low.contains("b.tech") || low.contains("m.a") || low.contains("m.sc") ||
                low.contains("pgdca") || low.contains("blis") || low.contains("10th") ||
                low.contains("12th") || low.contains("university") || low.contains("board") ||
                low.contains("degree") || low.contains("diploma") || low.contains("school") ||
                low.contains("college") || low.contains("cgpa") || low.contains("%")
        }.distinct().take(8)

        val skillLines = lines.filter { l ->
            val low = l.lowercase()
            low.contains("skill") || low.contains("ms office") || low.contains("excel") ||
                low.contains("sql") || low.contains("python") || low.contains("java") ||
                low.contains("typing") || low.contains("tally") || low.contains("html") ||
                low.contains("computer") || low.contains("rscit") || low.contains("communication")
        }.distinct().take(6)

        val expLines = lines.filter { l ->
            val low = l.lowercase()
            low.contains("experience") || low.contains("intern") || low.contains("worked") ||
                low.contains("assistant") || low.contains("project") || low.contains("officer") ||
                low.contains("clerk") || low.contains("developer") || low.contains("manager") ||
                low.contains("teacher") || low.contains("trainee")
        }.distinct().take(8)

        val certLines = lines.filter { l ->
            val low = l.lowercase()
            low.contains("certif") || low.contains("award") || low.contains("ncc") ||
                low.contains("nss") || low.contains("workshop") || low.contains("rank")
        }.distinct().take(6)

        val addressLine = lines.firstOrNull { l ->
            val low = l.lowercase()
            low.contains("rajasthan") || low.contains("jaipur") || low.contains("jodhpur") ||
                low.contains("udaipur") || low.contains("kota") || low.contains("address") ||
                low.contains("dist") || low.contains("pin") || low.contains("india")
        }.orEmpty()

        return ResumeDraft(
            fullName = firstNonContact,
            email = email,
            phone = phone,
            address = addressLine.removePrefix("Address:").removePrefix("address:").trim(),
            objective = "Dedicated and detail-oriented candidate seeking a responsible role to contribute strong analytical, computer, and communication skills.",
            education = eduLines.joinToString("\n"),
            skills = skillLines.joinToString(", "),
            experience = expLines.joinToString("\n"),
            certifications = certLines.joinToString("\n")
        )
    }

    suspend fun exportResumePdf(
        context: Context,
        draft: ResumeDraft,
        template: ResumeTemplate,
        photo: Bitmap? = null
    ): Result<File> = withContext(Dispatchers.IO) {
        runCatching {
            val pageW = 595
            val pageH = 842
            val margin = 40
            val contentW = pageW - margin * 2
            val accent = Color.parseColor(template.accentHex)

            val doc = PdfDocument()
            var pageNo = 1
            var page = doc.startPage(PdfDocument.PageInfo.Builder(pageW, pageH, pageNo).create())
            var canvas = page.canvas
            canvas.drawColor(Color.WHITE)

            val accentPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = accent }
            val linePaint = Paint().apply {
                color = Color.parseColor("#D5D5D0")
                strokeWidth = 1f
            }
            val namePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = if (template == ResumeTemplate.MODERN) Color.WHITE else accent
                textSize = 22f
                typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
            }
            val subHeaderPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = if (template == ResumeTemplate.MODERN) Color.parseColor("#EAF2EE") else Color.parseColor("#444440")
                textSize = 10.5f
                typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
            }
            val sectionTitlePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = accent
                textSize = 11.5f
                typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            }
            val bodyPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#1D1E1B")
                textSize = 10.2f
                typeface = Typeface.create(Typeface.SERIF, Typeface.NORMAL)
            }

            var y = 0f
            val nameText = draft.fullName.ifBlank { "Candidate Name" }
            val contactParts = listOfNotNull(
                draft.phone.takeIf { it.isNotBlank() }?.let { "Ph: $it" },
                draft.email.takeIf { it.isNotBlank() },
                draft.address.takeIf { it.isNotBlank() }
            ).joinToString("  |  ")

            if (template == ResumeTemplate.MODERN) {
                canvas.drawRect(0f, 0f, pageW.toFloat(), 110f, accentPaint)
                val textRightReserve = if (photo != null) 88 else 0
                canvas.drawText(nameText, margin.toFloat(), 44f, namePaint)
                if (draft.headline.isNotBlank()) {
                    canvas.drawText(draft.headline.take(70), margin.toFloat(), 65f, subHeaderPaint)
                }
                if (contactParts.isNotBlank()) {
                    val cl = StaticLayout.Builder.obtain(contactParts, 0, contactParts.length, subHeaderPaint, contentW - textRightReserve).build()
                    canvas.save()
                    canvas.translate(margin.toFloat(), 74f)
                    cl.draw(canvas)
                    canvas.restore()
                }
                if (photo != null) {
                    val dst = RectF((pageW - margin - 68).toFloat(), 20f, (pageW - margin).toFloat(), 90f)
                    canvas.drawBitmap(photo, null, dst, null)
                }
                y = 128f
            } else {
                canvas.drawRect(0f, 0f, pageW.toFloat(), 10f, accentPaint)
                y = 34f
                val textRightReserve = if (photo != null) 88 else 0
                val titleLabel = if (template == ResumeTemplate.GOVT_BIODATA) "BIO-DATA / CURRICULUM VITAE" else ""
                if (titleLabel.isNotBlank()) {
                    canvas.drawText(titleLabel, margin.toFloat(), y, sectionTitlePaint)
                    y += 18f
                }
                val nl = StaticLayout.Builder.obtain(nameText, 0, nameText.length, namePaint, contentW - textRightReserve).build()
                canvas.save()
                canvas.translate(margin.toFloat(), y)
                nl.draw(canvas)
                canvas.restore()
                var headerBottom = y + nl.height + 4f

                if (draft.headline.isNotBlank()) {
                    val hl = StaticLayout.Builder.obtain(draft.headline, 0, draft.headline.length, subHeaderPaint, contentW - textRightReserve).build()
                    canvas.save()
                    canvas.translate(margin.toFloat(), headerBottom)
                    hl.draw(canvas)
                    canvas.restore()
                    headerBottom += hl.height + 4f
                }
                if (contactParts.isNotBlank()) {
                    val cl = StaticLayout.Builder.obtain(contactParts, 0, contactParts.length, subHeaderPaint, contentW - textRightReserve).build()
                    canvas.save()
                    canvas.translate(margin.toFloat(), headerBottom)
                    cl.draw(canvas)
                    canvas.restore()
                    headerBottom += cl.height + 4f
                }
                if (photo != null) {
                    val dst = RectF((pageW - margin - 72).toFloat(), y - 6f, (pageW - margin).toFloat(), y + 84f)
                    val border = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = accent
                        style = Paint.Style.STROKE
                        strokeWidth = 1.2f
                    }
                    canvas.drawBitmap(photo, null, dst, null)
                    canvas.drawRect(dst, border)
                    headerBottom = maxOf(headerBottom, y + 92f)
                }
                y = headerBottom + 8f
                canvas.drawLine(margin.toFloat(), y, (pageW - margin).toFloat(), y, linePaint)
                y += 16f
            }

            fun newPageIfNeeded(neededHeight: Float) {
                if (y + neededHeight > pageH - margin) {
                    doc.finishPage(page)
                    pageNo++
                    page = doc.startPage(PdfDocument.PageInfo.Builder(pageW, pageH, pageNo).create())
                    canvas = page.canvas
                    canvas.drawColor(Color.WHITE)
                    y = margin.toFloat()
                }
            }

            fun drawSection(heading: String, rawBody: String) {
                val body = rawBody.trim()
                if (body.isBlank()) return
                newPageIfNeeded(48f)
                canvas.drawText(heading.uppercase(), margin.toFloat(), y, sectionTitlePaint)
                y += 5f
                canvas.drawLine(margin.toFloat(), y, (pageW - margin).toFloat(), y, accentPaint.apply { strokeWidth = 1.2f })
                y += 11f
                body.lines().map { it.trim() }.filter { it.isNotBlank() }.forEach { line ->
                    val layout = StaticLayout.Builder.obtain(line, 0, line.length, bodyPaint, contentW)
                        .setAlignment(Layout.Alignment.ALIGN_NORMAL)
                        .setLineSpacing(2.5f, 1.12f)
                        .build()
                    newPageIfNeeded(layout.height + 6f)
                    canvas.save()
                    canvas.translate(margin.toFloat(), y)
                    layout.draw(canvas)
                    canvas.restore()
                    y += layout.height + 4.5f
                }
                y += 10f
            }

            drawSection("Career Objective / उद्देश्य", draft.objective)
            drawSection("Education / शैक्षणिक योग्यता", draft.education)
            drawSection("Skills & Computer / कौशल व कंप्यूटर", draft.skills)
            drawSection("Experience & Projects / अनुभव व प्रोजेक्ट", draft.experience)
            drawSection("Certifications & Achievements / प्रमाण-पत्र", draft.certifications)
            drawSection("Languages Known / भाषा ज्ञान", draft.languages)
            if (template == ResumeTemplate.GOVT_BIODATA && draft.declaration.isNotBlank()) {
                drawSection("Declaration / घोषणा", draft.declaration)
                newPageIfNeeded(38f)
                y += 16f
                canvas.drawText("Date: ____________", margin.toFloat(), y, bodyPaint)
                canvas.drawText("Signature: ______________________", (pageW - margin - 180).toFloat(), y, bodyPaint)
            }

            doc.finishPage(page)

            val safeName = nameText.replace(Regex("[^a-zA-Z0-9_\\- ]"), "").replace(Regex("\\s+"), "_").take(36).ifBlank { "Candidate" }
            val outFile = File(DocumentPhotoToolsEngine.exportsDir(context), "Resume_${safeName}_${System.currentTimeMillis()}.pdf")
            FileOutputStream(outFile).use { doc.writeTo(it) }
            doc.close()
            outFile
        }
    }
}
