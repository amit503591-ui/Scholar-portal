package com.example.data

import com.example.data.model.ExamFactTopic

enum class ReadingSource(val label: String, val shortLabel: String) {
    ALL_NOTES("All Study Notes", "Notes"),
    NTPC_PDF("NTPC Grad PDF (405 Ex)", "NTPC PDF"),
    CET12_PDF("CET 10+2 PDF (96 Q&As)", "CET 10+2"),
    CET_GRAD_PDF("CET Grad PDF (80 Q&As)", "CET Grad"),
    CURRENT_AFFAIRS("Current Affairs One-Liners", "CA Q&A"),
    PAST_PAPERS("Old Question Papers", "Papers"),
    EXPECTED("Expected Next Paper", "Expected"),
    REF_BANK_100K("510K+ Study Bank", "510K+"),
    SAVED("Bookmarked Items", "Saved")
}

data class ReadingBlock(
    val label: String,
    val textEn: String,
    val textHi: String = "",
    val answerText: String = "",
    val trickText: String = "",
    val isFormulaOrTrick: Boolean = false
)

data class ReadingChapter(
    val id: String,
    val source: ReadingSource,
    val badge: String,
    val titleEn: String,
    val titleHi: String,
    val subtitle: String,
    val trickEn: String = "",
    val trickHi: String = "",
    val blocks: List<ReadingBlock>,
    val bookmarkId: String = id,
    val refDomain: RefFactDomain? = null
)

object ReadingModeRepository {

    fun buildChapters(
        source: ReadingSource,
        liveTopics: List<ExamFactTopic> = emptyList(),
        livePapers: List<PastQuestionPaper> = emptyList(),
        bookmarkedIds: Set<String> = emptySet()
    ): List<ReadingChapter> {
        return when (source) {
            ReadingSource.ALL_NOTES -> notesChapters(liveTopics)
            ReadingSource.NTPC_PDF -> ntpcPdfChapters()
            ReadingSource.CET12_PDF -> cet12PdfChapters()
            ReadingSource.CET_GRAD_PDF -> cetGradPdfChapters()
            ReadingSource.CURRENT_AFFAIRS -> currentAffairsChapters()
            ReadingSource.PAST_PAPERS -> pastPaperChapters(livePapers)
            ReadingSource.EXPECTED -> expectedChapters()
            ReadingSource.REF_BANK_100K -> refBankChapters()
            ReadingSource.SAVED -> {
                val all = ntpcPdfChapters() +
                    cet12PdfChapters() +
                    cetGradPdfChapters() +
                    notesChapters(liveTopics) +
                    currentAffairsChapters() +
                    pastPaperChapters(livePapers) +
                    expectedChapters() +
                    refBankChapters()
                all.filter { it.bookmarkId in bookmarkedIds || it.id in bookmarkedIds }
                    .distinctBy { it.id }
            }
        }
    }

    private fun cet12PdfChapters(): List<ReadingChapter> = buildCetChapters(
        source = ReadingSource.CET12_PDF,
        overviewId = "cet12_overview",
        badge = "8-Booklet Blueprint • 150 Qs",
        titleEn = "RSMSSB CET 10+2 Pattern, Weightage & 5th Option (E) Rule",
        titleHi = "RSMSSB CET सीनियर सेकेंडरी परीक्षा पैटर्न व नियम",
        subtitle = "150 Qs / 300 Marks / 3 Hrs • Older: 131A–D (4-opt) • Newer: A11/A15/A17/B23 (5-opt, E=Not Attempted)",
        weightageRows = RssbCet12PdfCatalog.weightageRows,
        clusters = RssbCet12PdfCatalog.clusters
    )

    private fun cetGradPdfChapters(): List<ReadingChapter> = buildCetChapters(
        source = ReadingSource.CET_GRAD_PDF,
        overviewId = "cetgrad_overview",
        badge = "Graduation PDF Blueprint • 150 Qs",
        titleEn = "RSMSSB CET Graduation Level Pattern, Weightage & 5th Option (E) Rule",
        titleHi = "RSMSSB CET स्नातक स्तर परीक्षा पैटर्न व नियम",
        subtitle = "150 Qs / 300 Marks / 3 Hrs • 9 Sections • Match List, Statement I & II, Census & Economic Review",
        weightageRows = RssbCetGradPdfCatalog.weightageRows,
        clusters = RssbCetGradPdfCatalog.clusters
    )

    private fun buildCetChapters(
        source: ReadingSource,
        overviewId: String,
        badge: String,
        titleEn: String,
        titleHi: String,
        subtitle: String,
        weightageRows: List<Cet12WeightageRow>,
        clusters: List<Cet12ClusterPack>
    ): List<ReadingChapter> {
        val letters = listOf("A", "B", "C", "D")
        val overview = ReadingChapter(
            id = overviewId,
            source = source,
            badge = badge,
            titleEn = titleEn,
            titleHi = titleHi,
            subtitle = subtitle,
            trickEn = RssbCet12PdfCatalog.keyTakeaways.first(),
            trickHi = "नियम: किसी भी प्रश्न के सभी 5 गोले खाली छोड़ने पर 1/3 अंक कटेगा; 10% से अधिक खाली होने पर अयोग्य घोषित।",
            blocks = weightageRows.map { row ->
                ReadingBlock(
                    label = "${row.approxQuestions} Qs (${row.weightage})",
                    textEn = "${row.section} — ${row.coreFormats}"
                )
            } + RssbCet12PdfCatalog.keyTakeaways.mapIndexed { i, t ->
                ReadingBlock(label = "RULE ${i + 1}", textEn = t, isFormulaOrTrick = true)
            }
        )
        val packs = clusters.map { c ->
            val facts = c.keyFacts.mapIndexed { idx, f -> ReadingBlock("FACT ${idx + 1}", f) }
            val qas = c.questions.map { qa ->
                val opts = qa.options.mapIndexed { i, o -> "${letters.getOrElse(i) { "?" }}) $o" }.joinToString("   ")
                val ansL = letters.getOrElse(qa.correctIndex) { "?" }
                ReadingBlock(
                    label = "Q${qa.num} • ${qa.formatTag}",
                    textEn = "${qa.question}\n$opts",
                    answerText = "Ans: ($ansL) ${qa.options.getOrElse(qa.correctIndex) { "" }} — ${qa.solution}",
                    trickText = qa.shortTrick
                )
            }
            ReadingChapter(
                id = c.id,
                source = source,
                badge = "${c.subjectArea} • ${c.booklets}",
                titleEn = c.title,
                titleHi = c.hindiTitle,
                subtitle = c.recurringPattern,
                trickEn = c.masterTrickEn,
                trickHi = c.masterTrickHi,
                bookmarkId = c.id,
                blocks = facts + qas
            )
        }
        return listOf(overview) + packs
    }

    private fun refBankChapters(): List<ReadingChapter> = RefFactDomain.entries.map { domain ->
        ReadingChapter(
            id = domain.id,
            source = ReadingSource.REF_BANK_100K,
            badge = "${domain.count} VERIFIED FACTS",
            titleEn = domain.label,
            titleHi = domain.hindiLabel,
            subtitle = "${domain.summary} • Browse all pages or tap Play for continuous Voice Mode",
            blocks = emptyList(),
            bookmarkId = domain.id,
            refDomain = domain
        )
    }

    private fun notesChapters(liveTopics: List<ExamFactTopic>): List<ReadingChapter> {
        val combined = liveTopics + ExamFactsCatalog.allTopics
        return combined.map { topic ->
            val meta = BilingualTricksCatalog.metaFor(topic)
            ReadingChapter(
                id = "note_${topic.id}",
                source = ReadingSource.ALL_NOTES,
                badge = "${topic.subject} • ${topic.level}",
                titleEn = topic.topic,
                titleHi = meta.hindiTitle,
                subtitle = topic.examTags.joinToString(" • "),
                trickEn = meta.trickEn,
                trickHi = meta.trickHi,
                bookmarkId = topic.id,
                blocks = topic.facts.mapIndexed { idx, fact ->
                    ReadingBlock(
                        label = "FACT ${idx + 1}",
                        textEn = fact,
                        textHi = BilingualTricksCatalog.factToHindiLine(topic, idx, fact)
                    )
                }
            )
        }
    }

    private fun ntpcPdfChapters(): List<ReadingChapter> {
        val cheatSheet = ReadingChapter(
            id = "ntpc_cheat_sheet",
            source = ReadingSource.NTPC_PDF,
            badge = "Blueprint • Quick Revision",
            titleEn = "RRB NTPC Grad Cheat-Sheet (5 Recurring Formulas)",
            titleHi = "RRB NTPC स्नातक त्वरित सूत्र तालिका",
            subtitle = "CEN 05/2024 (47 shifts) & CEN 06/2025 (24 shifts) • 100 Qs / 90 min • +1 / −1/3",
            trickEn = "Mixed question order (Q.1–Q.100 random). Attempt Computer, Polity & direct formula Maths first to bank fast marks.",
            trickHi = "मिश्रित प्रश्न क्रम (Q.1–Q.100): पहले कंप्यूटर, राजव्यवस्था व सीधे सूत्र वाले प्रश्न हल करें।",
            blocks = NtpcGradPdfCatalog.cheatSheetFacts.mapIndexed { idx, f ->
                ReadingBlock(label = "FORMULA ${idx + 1}", textEn = f, isFormulaOrTrick = true)
            }
        )

        val packChapters = NtpcGradPdfCatalog.allPacks.map { pack ->
            val factBlocks = pack.keyFacts.mapIndexed { idx, fact ->
                ReadingBlock(label = "FACT ${idx + 1}", textEn = fact)
            }
            val exBlocks = pack.examples.map { ex ->
                ReadingBlock(
                    label = "EXAMPLE ${ex.num}",
                    textEn = ex.question,
                    answerText = ex.solution,
                    trickText = ex.shortTrick
                )
            }
            ReadingChapter(
                id = pack.id,
                source = ReadingSource.NTPC_PDF,
                badge = "${pack.section} • ${pack.frequency}",
                titleEn = pack.title,
                titleHi = pack.hindiTitle,
                subtitle = pack.patternSummary,
                trickEn = pack.masterTrickEn,
                trickHi = pack.masterTrickHi,
                bookmarkId = pack.id,
                blocks = factBlocks + exBlocks
            )
        }
        return listOf(cheatSheet) + packChapters
    }

    private fun currentAffairsChapters(): List<ReadingChapter> {
        val grouped = CurrentAffairsOneLinerCatalog.items.groupBy { it.period to it.monthKey }
        return grouped.entries.map { (key, list) ->
            val (period, month) = key
            ReadingChapter(
                id = "ca_${period.name.lowercase()}_${month.replace(" ", "_").lowercase()}",
                source = ReadingSource.CURRENT_AFFAIRS,
                badge = "${period.label} • ${list.size} Q&As",
                titleEn = "${period.label} Current Affairs — $month",
                titleHi = "${period.label} समसामयिकी वन-लाइनर — $month",
                subtitle = list.map { it.category }.distinct().joinToString(" • "),
                blocks = list.mapIndexed { idx, item ->
                    ReadingBlock(
                        label = "Q${idx + 1} • ${item.category} (${item.dateLabel})",
                        textEn = item.question,
                        textHi = item.hindiHint,
                        answerText = item.answer
                    )
                }
            )
        }
    }

    private fun pastPaperChapters(livePapers: List<PastQuestionPaper>): List<ReadingChapter> {
        val letters = listOf("A", "B", "C", "D")
        return (livePapers + PastPapersCatalog.papers).map { paper ->
            ReadingChapter(
                id = "paper_${paper.id}",
                source = ReadingSource.PAST_PAPERS,
                badge = "${paper.scope} • ${paper.year}",
                titleEn = paper.examName,
                titleHi = "",
                subtitle = "${paper.subject} • +${paper.positiveMarks} / −${paper.negativeMarks}",
                bookmarkId = paper.id,
                blocks = paper.questions.map { q ->
                    val opts = q.options.mapIndexed { i, opt -> "${letters.getOrElse(i) { "?" }}) $opt" }.joinToString("   ")
                    val ansLetter = letters.getOrElse(q.correctIndex) { "?" }
                    val ansText = q.options.getOrNull(q.correctIndex).orEmpty()
                    ReadingBlock(
                        label = "Q${q.number}",
                        textEn = "${q.question}\n$opts",
                        answerText = "Ans: ($ansLetter) $ansText — ${q.explanation}"
                    )
                }
            )
        }
    }

    private fun expectedChapters(): List<ReadingChapter> {
        val letters = listOf("A", "B", "C", "D")
        return ExpectedQuestionsCatalog.sets.map { set ->
            ReadingChapter(
                id = "exp_${set.id}",
                source = ReadingSource.EXPECTED,
                badge = "${set.category} • ${set.targetCycle}",
                titleEn = "${set.examName} — Expected Next Paper",
                titleHi = "",
                subtitle = set.trendSummary,
                bookmarkId = set.id,
                blocks = set.questions.map { q ->
                    val opts = q.options.mapIndexed { i, opt -> "${letters.getOrElse(i) { "?" }}) $opt" }.joinToString("   ")
                    val ansLetter = letters.getOrElse(q.correctIndex) { "?" }
                    val ansText = q.options.getOrNull(q.correctIndex).orEmpty()
                    ReadingBlock(
                        label = "Q${q.number} • ${q.topicTag} (${q.priority})",
                        textEn = "${q.question}\n$opts",
                        answerText = "Ans: ($ansLetter) $ansText — ${q.explanation}"
                    )
                }
            )
        }
    }

    fun buildBlockSpeechText(block: ReadingBlock, showAnswers: Boolean, lang: ContentLanguage): String = buildString {
        if (lang == ContentLanguage.HINDI && block.textHi.isNotBlank()) {
            append(block.textHi)
        } else {
            append(block.textEn)
            if (lang == ContentLanguage.BOTH && block.textHi.isNotBlank() && block.textHi != block.textEn) {
                append(". ").append(block.textHi)
            }
        }
        if (showAnswers && block.answerText.isNotBlank()) {
            append(". Answer: ").append(block.answerText)
        }
        if (showAnswers && block.trickText.isNotBlank()) {
            append(". Trick: ").append(block.trickText)
        }
    }

    fun buildSpeechText(chapter: ReadingChapter, showAnswers: Boolean, lang: ContentLanguage): String = buildString {
        if (lang != ContentLanguage.HINDI) append("${chapter.titleEn}. ")
        else if (chapter.titleHi.isNotBlank()) append("${chapter.titleHi}. ")
        if (chapter.trickEn.isNotBlank() && lang != ContentLanguage.HINDI) append("Short trick: ${chapter.trickEn}. ")
        chapter.blocks.take(25).forEach { block ->
            append("${block.label}: ${buildBlockSpeechText(block, showAnswers, lang)}. ")
        }
    }
}
