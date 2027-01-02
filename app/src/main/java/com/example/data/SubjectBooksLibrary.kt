package com.example.data

data class StudyBook(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val group: String, // "CET Core", "RSSB Exams", "VGU PGDCA", "PDF Blueprints"
    val chapterCount: Int,
    val estimatedPages: Int,
    val descriptionEn: String,
    val descriptionHi: String,
    private val builder: (ContentLanguage) -> String
) {
    fun buildFullText(lang: ContentLanguage): String = builder(lang)
}

object SubjectBooksLibrary {

    private fun formatSyllabusBook(m: CetSyllabusModule, qaCat: CetQaCategory?, includeQaCount: Int, lang: ContentLanguage): String = buildString {
        appendLine("CHAPTER 1 — SYLLABUS OVERVIEW & MASTER TRICK")
        appendLine("Level: ${m.levelBadge}  |  Weightage: ${m.weightageHint}")
        if (lang != ContentLanguage.HINDI) appendLine("Master Trick (EN): ${m.trickEn}")
        if (lang != ContentLanguage.ENGLISH) appendLine("शॉर्ट ट्रिक (HI): ${m.trickHi}")
        appendLine()
        appendLine("CHAPTER 2 — COMPLETE TOPIC-BY-TOPIC NOTES (${m.points.size} TOPICS)")
        appendLine("----------------------------------------------------------------")
        m.points.forEachIndexed { i, p ->
            if (lang != ContentLanguage.HINDI) {
                appendLine("${i + 1}. ${p.subTopicEn}")
                appendLine("   ${p.notesEn}")
            }
            if (lang != ContentLanguage.ENGLISH) {
                appendLine("${if (lang == ContentLanguage.HINDI) "${i + 1}. " else "   "}${p.subTopicHi}")
                appendLine("   ${p.notesHi}")
            }
            appendLine()
        }
        val extraTopics = ExamFactsCatalog.allTopics.filter { t ->
            t.subject.contains(m.subjectEn.substringBefore(" "), true) ||
                m.subjectEn.contains(t.subject, true)
        }.take(8)
        if (extraTopics.isNotEmpty()) {
            appendLine("CHAPTER 3 — HIGH-YIELD REVISION FACTS")
            appendLine("----------------------------------------------------------------")
            extraTopics.forEachIndexed { idx, t ->
                appendLine("3.${idx + 1} ${t.topic}")
                t.facts.forEach { f -> appendLine("   • $f") }
                appendLine()
            }
        }
        if (qaCat != null && includeQaCount > 0) {
            val letters = listOf("A", "B", "C", "D")
            val takeN = minOf(includeQaCount, qaCat.count)
            appendLine("CHAPTER 4 — SOLVED PRACTICE QUESTION BANK ($takeN Q&As)")
            appendLine("----------------------------------------------------------------")
            for (i in 0 until takeN) {
                val qa = Cet5000QaBankEngine.buildItem(qaCat, i)
                if (lang != ContentLanguage.HINDI) appendLine("Q${i + 1}. [${qa.formatTag}] ${qa.question}")
                if (lang != ContentLanguage.ENGLISH) {
                    val hi = CetQaBilingualHelper.toHindiText(qa.question).let { if (it != qa.question) it else qa.hindiHint }
                    if (hi.isNotBlank()) appendLine("   प्र.${i + 1}. $hi")
                }
                qa.options.forEachIndexed { oIdx, opt ->
                    val oHi = CetQaBilingualHelper.optionToHindi(opt)
                    val optLine = when (lang) {
                        ContentLanguage.ENGLISH -> opt
                        ContentLanguage.HINDI -> oHi
                        ContentLanguage.BOTH -> if (oHi != opt) "$opt / $oHi" else opt
                    }
                    appendLine("   (${letters.getOrElse(oIdx) { "?" }}) $optLine")
                }
                appendLine("   Ans: (${letters.getOrElse(qa.correctIndex) { "?" }}) ${qa.explanation}")
                if (lang != ContentLanguage.ENGLISH && qa.hindiHint.isNotBlank()) {
                    appendLine("   उत्तर: ${qa.hindiHint}")
                }
                appendLine()
            }
        }
    }

    val books: List<StudyBook> by lazy {
        val coreBooks = CetCompleteSyllabusCatalog.modules.map { m ->
            StudyBook(
                id = "book_${m.id}",
                titleEn = "${m.subjectEn} — Complete Book",
                titleHi = "${m.subjectHi} — संपूर्ण पुस्तक",
                group = "CET Core",
                chapterCount = 4,
                estimatedPages = 14 + (m.points.size * 2),
                descriptionEn = "Full syllabus notes, revision facts, master tricks & 40 solved bilingual Q&As.",
                descriptionHi = "संपूर्ण पाठ्यक्रम नोट्स, पुनरावृत्ति तथ्य, ट्रिक्स व 40 हल प्रश्नोत्तर।",
                builder = { lang -> formatSyllabusBook(m, m.linkedQaCategory, 40, lang) }
            )
        }

        val rssbSubBook = StudyBook(
            id = "book_rssb_all_13",
            titleEn = "All 13 RSSB Exams Under CET — Compendium",
            titleHi = "CET अंतर्गत सभी 13 RSSB परीक्षाएँ — संपूर्ण संकलन",
            group = "RSSB Exams",
            chapterCount = RssbCetSubExamsCatalog.exams.size,
            estimatedPages = 22,
            descriptionEn = "Patwari, VDO, Jr Accountant, Supervisor, RAC, Jailor, Zilledar, Forester, LDC, Constable & more.",
            descriptionHi = "पटवारी, VDO, कनिष्ठ लेखाकार, पर्यवेक्षक, RAC, जेलर, वनपाल, LDC, कांस्टेबल आदि।",
            builder = { lang ->
                buildString {
                    val letters = listOf("A", "B", "C", "D")
                    RssbCetSubExamsCatalog.exams.forEachIndexed { idx, e ->
                        appendLine("CHAPTER ${idx + 1} — ${e.nameEn} (${e.cetLevel})")
                        appendLine("परीक्षा: ${e.nameHi}  |  ${e.patternHint}")
                        appendLine("----------------------------------------------------------------")
                        if (lang != ContentLanguage.HINDI) appendLine("Key Subjects: ${e.keySubjectsEn}")
                        if (lang != ContentLanguage.ENGLISH) appendLine("प्रमुख विषय: ${e.keySubjectsHi}")
                        if (lang != ContentLanguage.HINDI) appendLine("Trick: ${e.trickEn}")
                        if (lang != ContentLanguage.ENGLISH) appendLine("ट्रिक: ${e.trickHi}")
                        appendLine()
                        e.notes.forEachIndexed { nIdx, (en, hi) ->
                            if (lang != ContentLanguage.HINDI) appendLine("${nIdx + 1}. $en")
                            if (lang != ContentLanguage.ENGLISH) appendLine("   हिंदी: $hi")
                        }
                        appendLine()
                        e.qas.forEachIndexed { qIdx, qa ->
                            if (lang != ContentLanguage.HINDI) appendLine("Q${qIdx + 1}. ${qa.qEn}")
                            if (lang != ContentLanguage.ENGLISH) appendLine("प्र.${qIdx + 1}. ${qa.qHi}")
                            qa.optionsEn.forEachIndexed { oIdx, opt ->
                                val oHi = qa.optionsHi.getOrElse(oIdx) { opt }
                                val txt = when (lang) {
                                    ContentLanguage.ENGLISH -> opt
                                    ContentLanguage.HINDI -> oHi
                                    ContentLanguage.BOTH -> if (oHi != opt) "$opt / $oHi" else opt
                                }
                                appendLine("   (${letters.getOrElse(oIdx) { "?" }}) $txt")
                            }
                            if (lang != ContentLanguage.HINDI) appendLine("   Ans: (${letters.getOrElse(qa.correctIndex) { "?" }}) ${qa.ansEn}")
                            if (lang != ContentLanguage.ENGLISH) appendLine("   उत्तर: ${qa.ansHi}")
                            appendLine()
                        }
                        appendLine()
                    }
                }
            }
        )

        val vguPgdcaBook = StudyBook(
            id = "book_vgu_pgdca",
            titleEn = "VGU Jaipur Online PGDCA — Full Diploma Book",
            titleHi = "VGU जयपुर ऑनलाइन PGDCA — संपूर्ण डिप्लोमा पुस्तक",
            group = "VGU PGDCA",
            chapterCount = VguPgdcaCatalog.modules.size,
            estimatedPages = 24,
            descriptionEn = "Sem 1 & Sem 2 complete theory notes, C/SQL/Java/HTML/JS code templates, lab viva & project report guide.",
            descriptionHi = "सेमेस्टर 1 व 2 संपूर्ण नोट्स, C/SQL/Java/HTML/JS कोड, लैब मौखिकी व प्रोजेक्ट रिपोर्ट गाइड।",
            builder = { lang ->
                buildString {
                    val letters = listOf("A", "B", "C", "D")
                    appendLine(VguPgdcaCatalog.UNIVERSITY_TITLE)
                    appendLine(VguPgdcaCatalog.PROGRAM_NOTE)
                    appendLine()
                    VguPgdcaCatalog.modules.forEachIndexed { idx, m ->
                        appendLine("CHAPTER ${idx + 1} [SEM ${m.semester}] — ${m.titleEn}")
                        appendLine("विषय: ${m.titleHi}  |  ${m.codeHint}")
                        appendLine("----------------------------------------------------------------")
                        m.notes.forEachIndexed { nIdx, (en, hi) ->
                            if (lang != ContentLanguage.HINDI) appendLine("${nIdx + 1}. $en")
                            if (lang != ContentLanguage.ENGLISH) appendLine("   हिंदी: $hi")
                        }
                        if (m.snippet.isNotBlank()) {
                            appendLine()
                            appendLine("[${m.snippetTitle}]")
                            appendLine(m.snippet)
                        }
                        if (m.qas.isNotEmpty()) {
                            appendLine()
                            m.qas.forEachIndexed { qIdx, qa ->
                                if (lang != ContentLanguage.HINDI) appendLine("Q${qIdx + 1}. ${qa.qEn}")
                                if (lang != ContentLanguage.ENGLISH) appendLine("प्र.${qIdx + 1}. ${qa.qHi}")
                                qa.options.forEachIndexed { oIdx, opt -> appendLine("   (${letters.getOrElse(oIdx) { "?" }}) $opt") }
                                if (lang != ContentLanguage.HINDI) appendLine("   Ans: (${letters.getOrElse(qa.correctIndex) { "?" }}) ${qa.ansEn}")
                                if (lang != ContentLanguage.ENGLISH) appendLine("   उत्तर: ${qa.ansHi}")
                            }
                        }
                        appendLine()
                        appendLine()
                    }
                }
            }
        )

        val cetPdfBlueprintsBook = StudyBook(
            id = "book_cet_pdf_blueprints",
            titleEn = "RSSB CET 10+2 & Grad Blueprints (176 Solved Q&As)",
            titleHi = "RSSB CET 10+2 व स्नातक ब्लूप्रिंट (176 हल प्रश्नोत्तर)",
            group = "PDF Blueprints",
            chapterCount = RssbCet12PdfCatalog.clusters.size + RssbCetGradPdfCatalog.clusters.size,
            estimatedPages = 36,
            descriptionEn = "All 8 Senior Secondary + 9 Graduation high-frequency PDF clusters with solutions & Option (E) rules.",
            descriptionHi = "10+2 (96 Q&A) व स्नातक (80 Q&A) सभी उच्च-आवृत्ति प्रश्न व शॉर्ट ट्रिक्स।",
            builder = { lang ->
                buildString {
                    val letters = listOf("A", "B", "C", "D")
                    val allPacks = listOf("SENIOR SECONDARY (10+2) — 96 Q&As" to RssbCet12PdfCatalog.clusters, "GRADUATION LEVEL — 80 Q&As" to RssbCetGradPdfCatalog.clusters)
                    allPacks.forEach { (heading, clusters) ->
                        appendLine("================================================================")
                        appendLine(heading)
                        appendLine("================================================================")
                        clusters.forEach { pack ->
                            appendLine()
                            appendLine("${pack.title}  /  ${pack.hindiTitle}")
                            appendLine("Subject: ${pack.subjectArea} | Booklets: ${pack.booklets}")
                            if (lang != ContentLanguage.HINDI) appendLine("Trick: ${pack.masterTrickEn}")
                            if (lang != ContentLanguage.ENGLISH) appendLine("ट्रिक: ${pack.masterTrickHi}")
                            pack.keyFacts.forEach { f -> appendLine(" • $f") }
                            appendLine()
                            pack.questions.forEach { qa ->
                                if (lang != ContentLanguage.HINDI) appendLine("Q${qa.num}. [${qa.formatTag}] ${qa.question}")
                                if (lang != ContentLanguage.ENGLISH) appendLine("प्र.${qa.num}. ${CetQaBilingualHelper.curatedQaHindiPrompt(qa)}")
                                qa.options.forEachIndexed { oIdx, opt ->
                                    appendLine("   (${letters.getOrElse(oIdx) { "?" }}) $opt")
                                }
                                appendLine("   Ans: (${letters.getOrElse(qa.correctIndex) { "?" }}) ${qa.solution}")
                                appendLine("   Trick: ${qa.shortTrick}")
                                appendLine()
                            }
                        }
                    }
                }
            }
        )

        val vmouBlisBook = StudyBook(
            id = "book_vmou_blis",
            titleEn = "VMOU Kota BLIS — Complete Diploma Book (01–08)",
            titleHi = "VMOU कोटा BLIS — संपूर्ण पुस्तक (BLIS-01 से 08)",
            group = "VMOU BLIS",
            chapterCount = VmouBlisCatalog.papers.size,
            estimatedPages = 22,
            descriptionEn = "All 8 theory & practical papers: Five Laws, PMEST, CC/DDC, CCC/AACR-2R, POSDCORB, CAS/SDI & KOHA/SOUL.",
            descriptionHi = "सभी 8 प्रश्नपत्र: पाँच सूत्र, PMEST, CC/DDC, सूचीकरण, प्रबंधन, संदर्भ सेवाएँ व कंप्यूटर।",
            builder = { lang ->
                buildString {
                    val letters = listOf("A", "B", "C", "D")
                    appendLine(VmouBlisCatalog.UNIVERSITY_TITLE)
                    appendLine(VmouBlisCatalog.PROGRAM_NOTE)
                    appendLine()
                    VmouBlisCatalog.papers.forEachIndexed { idx, p ->
                        appendLine("CHAPTER ${idx + 1} [${p.code} • ${p.type}] — ${p.titleEn}")
                        appendLine("विषय: ${p.titleHi}")
                        appendLine("----------------------------------------------------------------")
                        p.notes.forEachIndexed { nIdx, (en, hi) ->
                            if (lang != ContentLanguage.HINDI) appendLine("${nIdx + 1}. $en")
                            if (lang != ContentLanguage.ENGLISH) appendLine("   हिंदी: $hi")
                        }
                        if (p.snippet.isNotBlank()) {
                            appendLine()
                            appendLine("[${p.snippetTitle}]")
                            appendLine(p.snippet)
                        }
                        if (p.qas.isNotEmpty()) {
                            appendLine()
                            p.qas.forEachIndexed { qIdx, qa ->
                                if (lang != ContentLanguage.HINDI) appendLine("Q${qIdx + 1}. ${qa.qEn}")
                                if (lang != ContentLanguage.ENGLISH) appendLine("प्र.${qIdx + 1}. ${qa.qHi}")
                                qa.options.forEachIndexed { oIdx, opt -> appendLine("   (${letters.getOrElse(oIdx) { "?" }}) $opt") }
                                if (lang != ContentLanguage.HINDI) appendLine("   Ans: (${letters.getOrElse(qa.correctIndex) { "?" }}) ${qa.ansEn}")
                                if (lang != ContentLanguage.ENGLISH) appendLine("   उत्तर: ${qa.ansHi}")
                            }
                        }
                        appendLine()
                        appendLine()
                    }
                }
            }
        )

        coreBooks + CbseBooksCatalog.allBooks + rssbSubBook + vguPgdcaBook + vmouBlisBook + cetPdfBlueprintsBook
    }
}
