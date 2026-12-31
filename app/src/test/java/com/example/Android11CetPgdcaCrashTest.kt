package com.example

import android.content.Context
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.test.core.app.ApplicationProvider
import com.example.core.CetOfflineHubStore
import com.example.core.StudyAudioPlayer
import com.example.data.CetCompleteSyllabusCatalog
import com.example.data.ContentDeduplicator
import com.example.data.ExamFactsCatalog
import com.example.data.Mega500kOfflineBankEngine
import com.example.data.MegaSubject
import com.example.data.OldPaperTrack
import com.example.data.OldPapersWithSolutionsCatalog
import com.example.data.PastPapersCatalog
import com.example.data.RssbCet12PdfCatalog
import com.example.data.RssbCetGradPdfCatalog
import com.example.data.RssbCetSubExamsCatalog
import com.example.data.SubjectBooksLibrary
import com.example.data.VguPgdcaCatalog
import com.example.data.VmouBlisCatalog
import com.example.ui.screens.RssbCet12HubScreen
import com.example.ui.screens.VguPgdcaHubScreen
import com.example.ui.screens.VmouBlisHubScreen
import com.example.ui.theme.ScholarDeskTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [30])
class Android11CetPgdcaCrashTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `catalogs initialize cleanly with no duplicate LazyColumn keys on API 30`() {
        val topics = ExamFactsCatalog.allTopics
        assertTrue("ExamFactsCatalog.allTopics should not be empty", topics.isNotEmpty())
        val dupTopicIds = topics.groupBy { it.id }.filterValues { it.size > 1 }.keys
        println("ExamFactsCatalog total=${topics.size}, dupIds=$dupTopicIds")
        assertEquals("Duplicate IDs in ExamFactsCatalog.allTopics: $dupTopicIds", emptySet<String>(), dupTopicIds)

        val syl = CetCompleteSyllabusCatalog.modules
        val dupSylIds = syl.groupBy { it.id }.filterValues { it.size > 1 }.keys
        assertEquals("Duplicate IDs in CetCompleteSyllabusCatalog: $dupSylIds", emptySet<String>(), dupSylIds)

        val cet12 = RssbCet12PdfCatalog.clusters
        val dupCet12 = cet12.groupBy { it.id }.filterValues { it.size > 1 }.keys
        assertEquals("Duplicate IDs in RssbCet12PdfCatalog: $dupCet12", emptySet<String>(), dupCet12)

        val cetGrad = RssbCetGradPdfCatalog.clusters
        val dupCetGrad = cetGrad.groupBy { it.id }.filterValues { it.size > 1 }.keys
        assertEquals("Duplicate IDs in RssbCetGradPdfCatalog: $dupCetGrad", emptySet<String>(), dupCetGrad)

        val subExams = RssbCetSubExamsCatalog.exams
        val dupSubExams = subExams.groupBy { it.id }.filterValues { it.size > 1 }.keys
        assertEquals("Duplicate IDs in RssbCetSubExamsCatalog: $dupSubExams", emptySet<String>(), dupSubExams)

        val pgdca = VguPgdcaCatalog.modules
        val dupPgdca = pgdca.groupBy { it.id }.filterValues { it.size > 1 }.keys
        assertEquals("Duplicate IDs in VguPgdcaCatalog: $dupPgdca", emptySet<String>(), dupPgdca)

        val blis = VmouBlisCatalog.papers
        val dupBlis = blis.groupBy { it.id }.filterValues { it.size > 1 }.keys
        assertEquals("Duplicate IDs in VmouBlisCatalog: $dupBlis", emptySet<String>(), dupBlis)

        val papers = PastPapersCatalog.papers
        val dupPapers = papers.groupBy { it.id }.filterValues { it.size > 1 }.keys
        assertEquals("Duplicate IDs in PastPapersCatalog: $dupPapers", emptySet<String>(), dupPapers)

        val solvedOld = OldPapersWithSolutionsCatalog.allPapers
        val dupSolvedOld = solvedOld.groupBy { it.id }.filterValues { it.size > 1 }.keys
        assertEquals("Duplicate IDs in OldPapersWithSolutionsCatalog: $dupSolvedOld", emptySet<String>(), dupSolvedOld)
        assertEquals(18, OldPapersWithSolutionsCatalog.papersFor(OldPaperTrack.CET).size)
        assertEquals(10, OldPapersWithSolutionsCatalog.papersFor(OldPaperTrack.PGDCA).size)
        assertEquals(8, OldPapersWithSolutionsCatalog.papersFor(OldPaperTrack.BLIS).size)

        val books = SubjectBooksLibrary.books
        val dupBooks = books.groupBy { it.id }.filterValues { it.size > 1 }.keys
        assertEquals("Duplicate IDs in SubjectBooksLibrary: $dupBooks", emptySet<String>(), dupBooks)

        val start = System.currentTimeMillis()
        val report = ContentDeduplicator.auditCatalogs(topics, papers)
        val elapsed = System.currentTimeMillis() - start
        println("auditCatalogs took ${elapsed}ms -> $report")

        val total = Mega500kOfflineBankEngine.totalCount
        assertEquals(9_050_000, total)
        MegaSubject.entries.forEach { subj ->
            val page = Mega500kOfflineBankEngine.loadPage(subj, 0)
            assertTrue("Mega page for $subj empty", page.isNotEmpty())
        }
    }

    @Test
    fun `hub store and audio player initialize on API 30`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val store = CetOfflineHubStore(context)
        assertTrue(store.goals.value.dailyQaGoal > 0)
        val player = StudyAudioPlayer(context)
        player.play("k1", "Test Rajasthan GK नमस्ते")
        player.release()
    }

    @Test
    fun `open RssbCet12HubScreen and switch across CET-only tabs on API 30`() {
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                RssbCet12HubScreen(onBack = {})
            }
        }
        composeRule.waitForIdle()

        val tags = listOf(
            "cet_tab_rssb_sub",
            "cet_tab_old_papers",
            "cet_tab_10_plus_2",
            "cet_tab_graduation",
            "cet_tab_6000_bank",
            "cet_tab_150_mock",
            "cet_tab_maps",
            "cet_tab_speed_queue",
            "cet_tab_pro_typing",
            "cet_tab_books_pdf",
            "cet_tab_study_lab",
            "cet_tab_doc_reader",
            "cet_tab_cet_bank",
            "cet_tab_memory_ai",
            "cet_tab_capsules"
        )
        tags.forEach { tag ->
            println("Clicking CET tab: $tag")
            composeRule.onNodeWithTag(tag).performScrollTo().performClick()
            composeRule.waitForIdle()
            if (tag == "cet_tab_old_papers") {
                composeRule.onNodeWithTag("old_papers_list")
                    .performScrollToNode(hasTestTag("open_old_paper_old_cet12_2024_s1"))
                composeRule.onNodeWithTag("open_old_paper_old_cet12_2024_s1").performClick()
                composeRule.waitForIdle()
                composeRule.onNodeWithTag("old_paper_mode_quiz").performClick()
                composeRule.waitForIdle()
                composeRule.onNodeWithTag("old_paper_back_to_list").performClick()
                composeRule.waitForIdle()
            }
        }
    }

    @Test
    fun `open VguPgdcaHubScreen and switch across all PGDCA tabs and modes on API 30`() {
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                VguPgdcaHubScreen(onBack = {})
            }
        }
        composeRule.waitForIdle()

        listOf("pgdca_mode_tracer", "pgdca_mode_viva", "pgdca_mode_synopsis", "pgdca_mode_modules").forEach { modeTag ->
            composeRule.onNodeWithTag(modeTag).performScrollTo().performClick()
            composeRule.waitForIdle()
        }
        listOf(
            "pgdca_tab_old_papers",
            "pgdca_tab_capsules",
            "pgdca_tab_sqlite",
            "pgdca_tab_books",
            "pgdca_tab_bank",
            "pgdca_tab_reader",
            "pgdca_tab_memory"
        ).forEach { tag ->
            composeRule.onNodeWithTag(tag).performScrollTo().performClick()
            composeRule.waitForIdle()
            if (tag == "pgdca_tab_old_papers") {
                composeRule.onNodeWithTag("old_papers_list")
                    .performScrollToNode(hasTestTag("open_old_paper_old_pgdca_s1_it"))
                composeRule.onNodeWithTag("open_old_paper_old_pgdca_s1_it").performClick()
                composeRule.waitForIdle()
                composeRule.onNodeWithTag("old_paper_back_to_list").performClick()
                composeRule.waitForIdle()
            }
        }
    }

    @Test
    fun `open VmouBlisHubScreen and switch across all BLIS tabs on API 30`() {
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                VmouBlisHubScreen(onBack = {})
            }
        }
        composeRule.waitForIdle()

        listOf(
            "blis_tab_old_papers",
            "blis_tab_capsules",
            "blis_tab_cards",
            "blis_tab_books",
            "blis_tab_bank",
            "blis_tab_reader",
            "blis_tab_memory"
        ).forEach { tag ->
            composeRule.onNodeWithTag(tag).performScrollTo().performClick()
            composeRule.waitForIdle()
            if (tag == "blis_tab_old_papers") {
                composeRule.onNodeWithTag("old_papers_list")
                    .performScrollToNode(hasTestTag("open_old_paper_old_blis_01_tee"))
                composeRule.onNodeWithTag("open_old_paper_old_blis_01_tee").performClick()
                composeRule.waitForIdle()
                composeRule.onNodeWithTag("old_paper_back_to_list").performClick()
                composeRule.waitForIdle()
            }
        }
    }

    @Test
    fun `test series and apk version helpers work on API 30`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val ver = com.example.core.GitHubAppUpdater.installedVersionName(context)
        val code = com.example.core.GitHubAppUpdater.installedVersionCode(context)
        assertTrue("Version should not be blank", ver.isNotBlank())
        assertTrue("Version code should be >= 11", code >= 11L)

        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                com.example.ui.screens.SubjectTestSeriesScreen(onBack = {})
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("start_ts_ts_polity").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("cbt_submit_btn").performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun `bilingual grammar, detailed study catalog, toolkit, audio quiz and tracker work on API 30`() {
        val grammarTopics = com.example.data.GrammarMasterCatalog.topics
        assertTrue("Expected 28 grammar topics", grammarTopics.size == 28)
        assertTrue("Duplicate grammar IDs", grammarTopics.map { it.id }.distinct().size == grammarTopics.size)
        assertTrue("All grammar topics must have EN and HI titles", grammarTopics.all { it.titleEn.isNotBlank() && it.titleHi.isNotBlank() })

        val studyModules = com.example.data.DetailedExamStudyCatalog.modules
        assertTrue("Expected >= 10 detailed modules", studyModules.size >= 10)
        assertTrue("Duplicate study IDs", studyModules.map { it.id }.distinct().size == studyModules.size)
        assertTrue("All detailed modules must have EN and HI notes", studyModules.all { it.keyPointsEn.isNotEmpty() && it.keyPointsHi.isNotEmpty() })

        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                com.example.ui.screens.GrammarMasterScreen(onBack = {}, onShowMessage = {})
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("grammar_filter_hindi").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("grammar_filter_english").performScrollTo().performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun `student toolkit, audio challenge and tracker screens render cleanly on API 30`() {
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                com.example.ui.screens.StudentToolkitScreen(
                    targetExamName = "RSSB CET 10+2",
                    targetExamDateIso = "2027-02-20",
                    onSaveTargetExam = { _, _ -> },
                    onBack = {},
                    onShowMessage = {}
                )
            }
        }
        composeRule.waitForIdle()
        listOf("toolkit_tab_plan", "toolkit_tab_pdf", "toolkit_tab_viva", "toolkit_tab_srs").forEach { tag ->
            composeRule.onNodeWithTag(tag).performScrollTo().performClick()
            composeRule.waitForIdle()
        }
    }

    @Test
    fun `audio challenge and tracker screens switch tabs cleanly on API 30`() {
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                com.example.ui.screens.AudioChallengeScreen(onBack = {}, onShowMessage = {})
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("tab_peer_challenge").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("generate_challenge_code_btn").performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun `monthly review capsule pdf layout has 16 bilingual sections and jumps cleanly on API 30`() {
        val sections = com.example.data.MonthlyCapsuleCatalog.sections
        assertTrue("Expected 16 PDF sections", sections.size == 16)
        assertTrue("Duplicate section IDs", sections.map { it.id }.distinct().size == 16)
        assertTrue("All sections must be bilingual EN+HI", sections.all { it.titleEn.isNotBlank() && it.titleHi.isNotBlank() })

        val novInfo = com.example.data.NovemberCapsuleCatalog.infographics
        val novNews = com.example.data.NovemberCapsuleCatalog.newsItems
        val novDays = com.example.data.NovemberCapsuleCatalog.importantDays
        assertEquals("Expected 5 November infographics", 5, novInfo.size)
        assertEquals("Expected 26 November news items", 26, novNews.size)
        assertEquals("Expected 14 November important days", 14, novDays.size)
        assertTrue("All Nov infographics must be bilingual", novInfo.all { it.titleEn.isNotBlank() && it.titleHi.isNotBlank() && it.bulletsEn.isNotEmpty() && it.bulletsHi.isNotEmpty() })
        assertTrue("CCPI infographic should include 4 donut slices summing to 100", novInfo.first().chartSlices.sumOf { it.percent.toDouble() } == 100.0)
        assertTrue("All Nov news must be bilingual", novNews.all { it.titleEn.isNotBlank() && it.titleHi.isNotBlank() && it.summaryEn.isNotBlank() && it.summaryHi.isNotBlank() })
        assertTrue("All Nov important days must be bilingual", novDays.all { it.titleEn.isNotBlank() && it.titleHi.isNotBlank() && it.factEn.isNotBlank() && it.factHi.isNotBlank() })

        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                com.example.ui.screens.MonthlyCapsuleReaderScreen(onBack = {}, onShowMessage = {})
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("monthly_capsule_list")
            .performScrollToNode(hasTestTag("toc_jump_sec_static"))
        composeRule.onNodeWithTag("toc_jump_sec_static").performClick()
        composeRule.waitForIdle()

        // Switch to November 2026 visual edition and filter Banking category
        composeRule.onNodeWithTag("monthly_capsule_list")
            .performScrollToNode(hasTestTag("issue_tab_nov"))
        composeRule.onNodeWithTag("issue_tab_nov").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("monthly_capsule_list")
            .performScrollToNode(hasTestTag("nov_ccpi_donut_chart"))
        composeRule.onNodeWithTag("monthly_capsule_list")
            .performScrollToNode(hasTestTag("nov_cat_filter_bar"))
        composeRule.onNodeWithTag("nov_cat_banking").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("monthly_capsule_list")
            .performScrollToNode(hasTestTag("nov_day_26"))
        composeRule.waitForIdle()
    }
}

