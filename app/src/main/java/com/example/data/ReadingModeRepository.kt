package com.example.data

import com.example.data.model.ExamFactTopic

enum class ReadingSource(val label: String, val shortLabel: String) {
    ALL_NOTES("All Study Notes", "Notes"),
    NTPC_PDF("NTPC Grad PDF (405 Ex)", "NTPC PDF"),
    CURRENT_AFFAIRS("Current Affairs One-Liners", "CA Q&A"),
    PAST_PAPERS("Old Question Papers", "Papers"),
    EXPECTED("Expected Next Paper", "Expected"),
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
    val bookmarkId: String = id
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
            ReadingSource.CURRENT_AFFAIRS -> currentAffairsChapters()
            ReadingSource.PAST_PAPERS -> pastPaperChapters(livePapers)
            ReadingSource.EXPECTED -> expectedChapters()
            ReadingSource.SAVED -> {
                val all = ntpcPdfChapters() +
                    notesChapters(liveTopics) +
                    currentAffairsChapters() +
                    pastPaperChapters(livePapers) +
                    expectedChapters()
                all.filter { it.bookmarkId in bookmarkedIds || it.id in bookmarkedIds }
                    .distinctBy { it.id }
            }
        }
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

    fun buildSpeechText(chapter: ReadingChapter, showAnswers: Boolean, lang: ContentLanguage): String = buildString {
        if (lang != ContentLanguage.HINDI) append("${chapter.titleEn}. ")
        else if (chapter.titleHi.isNotBlank()) append("${chapter.titleHi}. ")
        if (chapter.trickEn.isNotBlank() && lang != ContentLanguage.HINDI) append("Short trick: ${chapter.trickEn}. ")
        chapter.blocks.take(20).forEach { block ->
            append("${block.label}: ${block.textEn}. ")
            if (showAnswers && block.answerText.isNotBlank()) append("Answer: ${block.answerText}. ")
            if (showAnswers && block.trickText.isNotBlank()) append("Trick: ${block.trickText}. ")
        }
    }
}
