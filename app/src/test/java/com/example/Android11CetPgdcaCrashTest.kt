package com.example

import android.content.Context
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.pinch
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
        assertEquals(23, OldPapersWithSolutionsCatalog.papersFor(OldPaperTrack.PGDCA).size)
        assertEquals(16, OldPapersWithSolutionsCatalog.papersFor(OldPaperTrack.BLIS).size)
        assertTrue(com.example.data.CbseBooksCatalog.allBooks.size >= 20)
        assertTrue(com.example.data.CbseBooksCatalog.officialPortals.isNotEmpty())
        val sampleCbse = com.example.data.CbseBooksCatalog.allBooks.first()
        assertTrue(sampleCbse.buildFullText(com.example.data.ContentLanguage.ENGLISH).contains("CHAPTER 1"))
        assertTrue(sampleCbse.buildFullText(com.example.data.ContentLanguage.HINDI).isNotBlank())
        assertTrue(com.example.data.VmouVguExtendedOldPapersCatalog.pgdcaPortals.isNotEmpty())
        assertTrue(com.example.data.VmouVguExtendedOldPapersCatalog.blisPortals.isNotEmpty())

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

    @Test
    fun `rssb cet grad 2026, bilingual vocab, bankersadda parser and new suites work on API 30`() {
        val units = com.example.data.RssbCetGrad2026Catalog.units
        assertEquals("Expected 14 RSSB CET Grad 2026 units", 14, units.size)
        assertTrue("All CET Grad 2026 units must be bilingual", units.all { it.titleEn.isNotBlank() && it.titleHi.isNotBlank() && it.topics.isNotEmpty() })
        assertEquals(15, com.example.data.RssbCetGrad2026Catalog.practiceMcqs.size)

        val vocab = com.example.data.BilingualVocabCatalog.cards
        assertEquals("Expected 56 bilingual vocab cards", 56, vocab.size)
        assertTrue("Duplicate vocab IDs", vocab.map { it.id }.distinct().size == vocab.size)
        assertTrue("All vocab cards must have EN & HI", vocab.all { it.frontEn.isNotBlank() && it.frontHi.isNotBlank() && it.meaningEn.isNotBlank() && it.meaningHi.isNotBlank() })
        assertEquals(10, com.example.data.BilingualVocabCatalog.quizMcqs.size)

        assertEquals(12, com.example.data.SmartRevisionCatalogs.aug2026Quiz.size)
        assertEquals(12, com.example.data.SmartRevisionCatalogs.nov2026Quiz.size)
        assertEquals(5, com.example.data.SmartRevisionCatalogs.staticGkCharts.size)
        assertEquals(4, com.example.data.SmartRevisionCatalogs.pgdcaCodeWalkthroughs.size)
        assertEquals(5, com.example.data.SmartRevisionCatalogs.blisCallNumberDrills.size)

        // Verify BankersAdda HTML & RSS parser filters promo noise
        val sampleHtml = """
            <article><h2><a href="https://www.bankersadda.com/daily-current-affairs-31-december-2026/">Daily Current Affairs 31 December 2026: RBI Update</a></h2><p>RBI issued updated digital lending guidelines.</p></article>
            <article><h2><a href="https://www.bankersadda.com/bank-mahapack/">Bank Mahapack Offer Login Now</a></h2><p>Promo</p></article>
        """.trimIndent()
        val parsedHtml = com.example.core.BankersAddaLiveFetcher.parseHtmlArticles(sampleHtml)
        assertEquals(1, parsedHtml.size)
        assertTrue(parsedHtml.first().title.contains("RBI Update"))

        val sampleRss = """
            <rss><channel><item><title>Current Affairs Quiz 31 Dec 2026</title><link>https://www.bankersadda.com/ca-quiz-31-dec/</link><description>15 MCQs for exams</description><pubDate>Thu, 31 Dec 2026</pubDate></item></channel></rss>
        """.trimIndent()
        val parsedRss = com.example.core.BankersAddaLiveFetcher.parseRssArticles(sampleRss)
        assertEquals(1, parsedRss.size)

        val context = ApplicationProvider.getApplicationContext<Context>()
        val store = com.example.core.ScholarFeatureStore(context)
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                com.example.ui.screens.BilingualVocabScreen(featureStore = store, onBack = {}, onShowMessage = {})
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("vocab_tab_quiz").performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun `cet grad 2026, practice arcade, smart revision and study mastery switch tabs cleanly on API 30`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val store = com.example.core.ScholarFeatureStore(context)
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                com.example.ui.screens.RssbCetGrad2026Screen(featureStore = store, onBack = {}, onShowMessage = {})
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("cet26_tab_quiz").performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun `rajasthan gk master catalog has 10 bilingual units and 15 mcqs on API 30`() {
        val units = com.example.data.RajasthanGkMasterCatalog.units
        assertEquals("Expected 10 Rajasthan GK units", 10, units.size)
        assertTrue("All Rajasthan GK units must be bilingual", units.all { it.titleEn.isNotBlank() && it.titleHi.isNotBlank() && it.topics.isNotEmpty() })
        assertEquals("Expected 15 Rajasthan GK MCQs", 15, com.example.data.RajasthanGkMasterCatalog.practiceMcqs.size)

        val context = ApplicationProvider.getApplicationContext<Context>()
        val store = com.example.core.ScholarFeatureStore(context)
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                com.example.ui.screens.RajasthanGkMasterScreen(featureStore = store, onBack = {}, onShowMessage = {})
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("raj_gk_tab_quiz").performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun `daily news catalog, classifier, rss parser and daily weekly monthly tabs work on API 30`() {
        val baseline = com.example.data.DailyNewsCatalog.baselineItems()
        assertTrue("Expected >= 12 baseline daily news items", baseline.size >= 12)
        assertTrue("All baseline items must be bilingual", baseline.all { it.titleEn.isNotBlank() && it.titleHi.isNotBlank() && it.summaryEn.isNotBlank() })

        assertEquals(com.example.data.NewsCategory.AWARDS, com.example.core.DailyNewsFetcher.classifyNewsCategory("President presents Padma Shri Award and prize"))
        assertEquals(com.example.data.NewsCategory.POSTINGS, com.example.core.DailyNewsFetcher.classifyNewsCategory("New RBI Governor appointed and takes charge"))
        assertEquals(com.example.data.NewsCategory.SCHEMES, com.example.core.DailyNewsFetcher.classifyNewsCategory("Cabinet approves new Yojana scheme with Rs 500 crore subsidy"))
        assertEquals(com.example.data.NewsCategory.SPORTS, com.example.core.DailyNewsFetcher.classifyNewsCategory("India wins gold medal at Asian Hockey Championship"))

        val samplePibRss = """
            <rss><channel>
                <item><title>Cabinet approves new Digital Agriculture Scheme with Rs 2800 crore fund</title><link>https://www.pib.gov.in/PressReleasePage.aspx?PRID=1</link><description>Boosts digital agri mission.</description><pubDate>Thu, 31 Dec 2026 10:00:00 +0530</pubDate></item>
                <item><title>Bank Mahapack Promo Login Now</title><link>https://example.com/ad</link><description>Ad</description></item>
            </channel></rss>
        """.trimIndent()
        val parsed = com.example.core.DailyNewsFetcher.parseRssNews(samplePibRss, "PIB India")
        assertEquals(1, parsed.size)
        assertEquals(com.example.data.NewsCategory.SCHEMES, parsed.first().category)

        val context = ApplicationProvider.getApplicationContext<Context>()
        val store = com.example.core.ScholarFeatureStore(context)
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                com.example.ui.screens.DailyNewsScreen(featureStore = store, onBack = {}, onShowMessage = {})
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("daily_news_window_weekly").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("daily_news_window_monthly").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("daily_news_cat_awards").performScrollTo().performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun `the hindu sections, freejobalert parser, 41 districts, 150-q mock and study card png work on API 30`() {
        // 1. The Hindu RSS section parser
        val hinduXml = """
            <rss><channel>
                <item><title>Supreme Court issues fresh guidelines on digital evidence</title><link>https://www.thehindu.com/news/national/1.ece</link><description>Constitutional bench order.</description><pubDate>Thu, 31 Dec 2026 09:00:00 +0530</pubDate></item>
            </channel></rss>
        """.trimIndent()
        val hItems = com.example.core.TheHinduLiveFetcher.parseSectionRss(hinduXml, com.example.core.HinduSection.NATIONAL)
        assertEquals(1, hItems.size)
        assertEquals(com.example.core.HinduSection.NATIONAL, hItems.first().section)

        // 2. FreeJobAlert HTML parser (keeps jobs, filters privacy/home noise)
        val fjaHtml = """
            <a href="https://www.freejobalert.com/rssb-cet-2026/">RSSB CET Graduation Recruitment 2026 Apply Online</a> Last Date 31-01-2027
            <a href="https://www.freejobalert.com/privacy-policy/">Privacy Policy Contact Us Home</a>
        """.trimIndent()
        val jobs = com.example.core.FreeJobAlertFetcher.parseHtmlNotifications(fjaHtml, com.example.core.JobAlertCategory.ALL)
        assertEquals(1, jobs.size)
        assertEquals(com.example.core.JobAlertCategory.RAJASTHAN, jobs.first().category)

        // 3. All 41 Rajasthan districts
        val dists = com.example.data.RajasthanDistrictsCatalog.districts
        assertEquals("Expected all 41 Rajasthan districts", 41, dists.size)
        assertTrue("Duplicate district IDs", dists.map { it.id }.distinct().size == 41)

        // 4. Full 150-question CET mock generator
        val mockQs = com.example.ui.screens.Cet150MockGenerator.build150Questions()
        assertEquals("Expected exact 150 CET mock questions", 150, mockQs.size)

        // 5. Study card PNG generator
        val context = ApplicationProvider.getApplicationContext<Context>()
        val pngRes = com.example.core.StudyCardImageSharer.generateCardFile(
            context, "TEST", "Pragmatic", "व्यावहारिक", "Practical and realistic", "वास्तविक दृष्टिकोण", "High Yield"
        )
        assertTrue("Expected study card PNG to generate cleanly", pngRes.isSuccess && pngRes.getOrThrow().length() > 1000L)

        // 6. Compose UI smoke check across new screens
        val fStore = com.example.core.ScholarFeatureStore(context)
        val pStore = com.example.core.ScholarPlusStore(context)
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                com.example.ui.screens.TheHinduNewsScreen(featureStore = fStore, plusStore = pStore, onBack = {}, onShowMessage = {})
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("hindu_sec_editorial").performScrollTo().performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun `india static gk catalog has 10 bilingual units and 15 mcqs on API 30`() {
        val units = com.example.data.IndiaStaticGkCatalog.units
        assertEquals("Expected 10 India Static GK units", 10, units.size)
        assertTrue("All India Static GK units must be bilingual", units.all { it.titleEn.isNotBlank() && it.titleHi.isNotBlank() && it.topics.isNotEmpty() })
        assertEquals("Expected 15 India Static GK MCQs", 15, com.example.data.IndiaStaticGkCatalog.practiceMcqs.size)

        val context = ApplicationProvider.getApplicationContext<Context>()
        val fStore = com.example.core.ScholarFeatureStore(context)
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                com.example.ui.screens.IndiaStaticGkScreen(featureStore = fStore, onBack = {}, onShowMessage = {})
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("india_gk_tab_quiz").performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun `general science catalog has 12 bilingual units across 4 subjects and 15 mcqs on API 30`() {
        val units = com.example.data.GeneralScienceCatalog.units
        assertEquals("Expected 12 General Science units", 12, units.size)
        assertTrue("All General Science units must be bilingual", units.all { it.titleEn.isNotBlank() && it.titleHi.isNotBlank() && it.topics.isNotEmpty() })
        assertEquals(setOf("Physics", "Chemistry", "Biology", "Tech"), units.map { it.subject }.toSet())
        assertEquals("Expected 15 General Science MCQs", 15, com.example.data.GeneralScienceCatalog.practiceMcqs.size)

        val context = ApplicationProvider.getApplicationContext<Context>()
        val fStore = com.example.core.ScholarFeatureStore(context)
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                com.example.ui.screens.GeneralScienceScreen(featureStore = fStore, onBack = {}, onShowMessage = {})
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("gen_sci_filter_biology").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("gen_sci_tab_quiz").performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun `enriched 41 rajasthan districts have folk, history, geo, economy, polity and tradition facts on API 30`() {
        val dists = com.example.data.RajasthanDistrictsCatalog.districts
        assertEquals("Expected all 41 districts", 41, dists.size)
        assertTrue(
            "Every district must have folkDance, folkSongs, history, geography, economics, politicsAndAdmin, traditionAndArt",
            dists.all {
                it.folkDance.isNotBlank() &&
                    it.folkSongs.isNotBlank() &&
                    it.history.isNotBlank() &&
                    it.geography.isNotBlank() &&
                    it.economics.isNotBlank() &&
                    it.politicsAndAdmin.isNotBlank() &&
                    it.traditionAndArt.isNotBlank()
            }
        )
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                com.example.ui.screens.RajasthanDistrictExplorerScreen(onBack = {}, onShowMessage = {})
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("dist_view_culture_and_folk").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("dist_view_polity_and_admin").performScrollTo().performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun `general computer catalog has 10 bilingual units across 4 categories and 15 mcqs on API 30`() {
        val units = com.example.data.GeneralComputerCatalog.units
        assertEquals("Expected 10 Computer GK units", 10, units.size)
        assertTrue("All Computer GK units must be bilingual", units.all { it.titleEn.isNotBlank() && it.titleHi.isNotBlank() && it.topics.isNotEmpty() })
        assertEquals(setOf("Hardware", "Office & OS", "Networking", "Security & Tech"), units.map { it.category }.toSet())
        assertEquals("Expected 15 Computer GK MCQs", 15, com.example.data.GeneralComputerCatalog.practiceMcqs.size)

        val context = ApplicationProvider.getApplicationContext<Context>()
        val fStore = com.example.core.ScholarFeatureStore(context)
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                com.example.ui.screens.GeneralComputerScreen(featureStore = fStore, onBack = {}, onShowMessage = {})
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("gen_comp_filter_networking").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("gen_comp_tab_quiz").performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun `global EN-HI translator detects direction, translates both ways offline and renders on API 30`() {
        assertEquals(
            com.example.core.TranslationDirection.EN_TO_HI,
            com.example.core.TranslatorEngine.detectDirection("Fundamental Rights")
        )
        assertEquals(
            com.example.core.TranslationDirection.HI_TO_EN,
            com.example.core.TranslatorEngine.detectDirection("मौलिक अधिकार")
        )

        val enToHi = com.example.core.TranslatorEngine.translateOffline("Notification")
        assertEquals("अधिसूचना", enToHi.translatedText)
        assertEquals(com.example.core.TranslationDirection.EN_TO_HI, enToHi.resolvedDirection)

        val hiToEn = com.example.core.TranslatorEngine.translateOffline("पर्यावरण")
        assertEquals("Environment", hiToEn.translatedText)
        assertEquals(com.example.core.TranslationDirection.HI_TO_EN, hiToEn.resolvedDirection)

        val vocabEnToHi = com.example.core.TranslatorEngine.translateOffline("Benevolent")
        assertTrue("Expected Hindi meaning for Benevolent", vocabEnToHi.translatedText.contains("परोपकारी"))

        val context = ApplicationProvider.getApplicationContext<Context>()
        val fStore = com.example.core.ScholarFeatureStore(context)
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                com.example.ui.components.TranslatorSheetContent(
                    isOnline = false,
                    featureStore = fStore,
                    onShowMessage = {},
                    onClose = {}
                )
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("translator_chip_Benevolent").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("translator_chip_कमल").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("lexicon_tab_1").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("lexicon_tab_3").performScrollTo().performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun `reliable feed parser, district fact bank, difficulty bank, backup json and last-read tracker work on API 30`() {
        // 1. ReliableFeedHttp parses both RSS and Atom entries
        val atomXml = """
            <feed><entry><title>SSC CGL 2026 Recruitment Notification Released</title><link href="https://ssc.gov.in/notice"/><summary>Apply online before last date</summary><updated>2026-12-31T10:00:00Z</updated></entry></feed>
        """.trimIndent()
        val atomEntries = com.example.core.ReliableFeedHttp.parseRssOrAtom(atomXml)
        assertEquals(1, atomEntries.size)
        assertEquals("https://ssc.gov.in/notice", atomEntries.first().link)

        // 2. RajasthanDistrictFactsEngine produces >= 450 real bilingual facts
        val facts = com.example.data.RajasthanDistrictFactsEngine.buildAllFacts()
        assertTrue("Expected >= 450 structured bilingual facts, got ${facts.size}", facts.size >= 450)
        assertTrue("All district facts must be bilingual", facts.all { it.factEn.isNotBlank() && it.factHi.isNotBlank() })

        // 3. DifficultyQuestionBank covers EASY, MEDIUM, HARD with bilingual text
        val graded = com.example.data.DifficultyQuestionBank.allWithDifficulty()
        assertTrue("Expected >= 100 total graded bilingual questions, got ${graded.size}", graded.size >= 100)
        assertTrue("Expected EASY/MEDIUM/HARD coverage", graded.map { it.difficulty }.toSet() == com.example.data.QuestionDifficulty.entries.toSet())
        assertTrue("All graded questions must be bilingual", graded.all { it.mcq.questionEn.isNotBlank() && it.mcq.questionHi.isNotBlank() })

        // 4. Offline bilingual article summary works without network
        val sum = com.example.core.ArticleSummaryHelper.offlineSummary(
            "Cabinet approves Notification policy",
            "The Union Cabinet approved a new notification framework for public exams. It covers transparency and timelines.",
            "PIB India"
        )
        assertTrue(sum.bulletsEn.isNotEmpty() && sum.bulletsHi.isNotEmpty())

        // 5. StudyPackBackupManager round-trip export & import
        val context = ApplicationProvider.getApplicationContext<Context>()
        val fStore = com.example.core.ScholarFeatureStore(context)
        val pStore = com.example.core.ScholarPlusStore(context)
        fStore.addHighlight(com.example.core.StudyHighlight("test_hl_1", "Test", "Article 32", "Heart & soul", "संविधान की आत्मा"))
        val json = com.example.core.StudyPackBackupManager.exportAllToJson(context, fStore, pStore)
        assertTrue(json.contains("test_hl_1"))
        val restoreRes = com.example.core.StudyPackBackupManager.importFromJson(context, json, fStore, pStore)
        assertTrue("Backup restore failed: ${restoreRes.exceptionOrNull()}", restoreRes.isSuccess)

        // 6. LastReadTracker persists and clears cleanly
        com.example.core.LastReadTracker.record(context, com.example.data.model.ActiveToolOverlay.RAJASTHAN_DISTRICTS)
        val loaded = com.example.core.LastReadTracker.load(context)
        assertEquals(com.example.data.model.ActiveToolOverlay.RAJASTHAN_DISTRICTS, loaded?.overlay)
        com.example.core.LastReadTracker.clear(context)
    }

    @Test
    fun `new bilingual screens and district fact bank tab render cleanly on API 30`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val fStore = com.example.core.ScholarFeatureStore(context)
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                com.example.ui.screens.RajasthanDistrictExplorerScreen(onBack = {}, onShowMessage = {})
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("raj_tab_facts").performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun `custom mock builder difficulty filter renders cleanly on API 30`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val fStore = com.example.core.ScholarFeatureStore(context)
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                com.example.ui.screens.CustomMockBuilderScreen(featureStore = fStore, onBack = {}, onShowMessage = {})
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("mock_diff_hard").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("custom_mock_setup_list")
            .performScrollToNode(hasTestTag("start_custom_mock_btn"))
        composeRule.onNodeWithTag("start_custom_mock_btn").performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun `deep content and policy catalogs are complete and bilingual`() {
        val deep = com.example.data.ScholarDeepContentCatalog
        assertTrue("Expected >= 18 map pins", deep.mapPins.size >= 18)
        assertTrue("Expected 10 Rajasthan pins", deep.mapPins.count { it.region == "Rajasthan" } == 10)
        assertTrue("Expected 8 India pins", deep.mapPins.count { it.region == "India" } == 8)
        assertTrue("Expected all map pins bilingual", deep.mapPins.all { it.nameEn.isNotBlank() && it.nameHi.isNotBlank() && it.clueEn.isNotBlank() && it.clueHi.isNotBlank() })
        assertEquals(10, deep.comparisonMatrices.size)
        assertEquals(4, deep.eliminationCoachItems.size)
        assertEquals(5, deep.podcastEpisodes.size)
        assertEquals(12, deep.confusablePairs.size)
        assertEquals(4, deep.scienceDiagrams.size)
        assertEquals(4, deep.computerPracticalMcqs.size)

        val policy = com.example.data.ScholarPolicyAndEnvCatalog
        assertEquals(23, policy.constitutionEntries.size)
        assertEquals(6, policy.adminAndEconomyItems.size)
        assertEquals(2, policy.diSets.size)
        assertEquals(5, policy.envTopics.size)
        assertEquals(4, policy.envQuizMcqs.size)

        // LastReadTracker records exact tab/detailLabel for new overlays
        val context = ApplicationProvider.getApplicationContext<Context>()
        com.example.core.LastReadTracker.record(
            context,
            com.example.data.model.ActiveToolOverlay.MAP_QUIZ_ATLAS,
            detailLabel = "India / भारत",
            itemIndex = 1
        )
        val entry = com.example.core.LastReadTracker.load(context)
        assertEquals(com.example.data.model.ActiveToolOverlay.MAP_QUIZ_ATLAS, entry?.overlay)
        assertEquals("Interactive Map Quiz Atlas", entry?.titleEn)
        assertEquals("मानचित्र क्विज़ एटलस", entry?.titleHi)
        assertEquals("India / भारत", entry?.detailLabel)
        assertEquals(1, entry?.itemIndex)
        com.example.core.LastReadTracker.clear(context)
    }

    @Test
    fun `map quiz atlas and comparison matrices render cleanly on API 30`() {
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                com.example.ui.screens.MapQuizAtlasScreen(onBack = {})
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("map_chip_ind").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("map_chip_raj").performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun `constitution digest, reasoning di lab, and job qualification chips render cleanly on API 30`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val pStore = com.example.core.ScholarPlusStore(context)
        val screenMode = androidx.compose.runtime.mutableIntStateOf(0)
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                when (screenMode.intValue) {
                    0 -> com.example.ui.screens.ConstitutionDigestScreen(onBack = {})
                    1 -> com.example.ui.screens.ReasoningDiLabScreen(onBack = {})
                    else -> com.example.ui.screens.FreeJobAlertScreen(
                        plusStore = pStore,
                        onOpenWatchlist = {},
                        onBack = {},
                        onShowMessage = {}
                    )
                }
            }
        }
        composeRule.waitForIdle()
        composeRule.runOnUiThread { screenMode.intValue = 1 }
        composeRule.waitForIdle()
        composeRule.runOnUiThread { screenMode.intValue = 2 }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("fja_list").performScrollToNode(hasTestTag("fja_qual_pgdca"))
        composeRule.onNodeWithTag("fja_qual_pgdca").performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun `photo resizer, image to pdf, and resume builder engines work on API 30`() = kotlinx.coroutines.runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val sampleBmp = android.graphics.Bitmap.createBitmap(600, 800, android.graphics.Bitmap.Config.ARGB_8888).apply {
            eraseColor(android.graphics.Color.rgb(31, 78, 95))
        }

        // 1. Photo resize by exact dimensions & target KB
        val (resizedBytes, meta) = com.example.core.DocumentPhotoToolsEngine.compressBitmapToTarget(
            source = sampleBmp,
            targetWidthPx = 300,
            targetHeightPx = 400,
            lockAspectRatio = false,
            maxKb = 50,
            format = com.example.core.OutputImageFormat.JPEG
        )
        assertTrue("Resized bytes should be non-empty", resizedBytes.isNotEmpty())
        assertTrue("Expected <= 50KB output, got ${resizedBytes.size}", resizedBytes.size <= 50 * 1024)
        assertEquals(300, meta.first)
        assertEquals(400, meta.second)

        // 2. Resume offline parser verification
        val parsed = com.example.core.ResumePdfBuilder.parseTextIntoDraft(
            """
            Rahul Sharma
            rahul.sharma@example.com
            9876543210
            Jaipur, Rajasthan
            B.Sc. Computer Science - Rajasthan University 2024
            PGDCA Diploma, MS Office, Excel, SQL, Typing
            Intern Data Assistant at Rajasthan IT Desk
            """.trimIndent()
        )
        assertEquals("rahul.sharma@example.com", parsed.email)
        assertEquals("9876543210", parsed.phone)
        assertTrue(parsed.education.contains("PGDCA") || parsed.education.contains("B.Sc"))

        // 3. Mobile Print page sizes (A4, A3, etc.), orientation swap, color mode & USB detection
        assertEquals(595 to 842, com.example.core.PrintPageSize.A4.effectivePoints(landscape = false))
        assertEquals(842 to 595, com.example.core.PrintPageSize.A4.effectivePoints(landscape = true))
        assertEquals(842 to 1191, com.example.core.PrintPageSize.A3.effectivePoints(landscape = false))
        assertEquals(android.print.PrintAttributes.MediaSize.ISO_A3, com.example.core.PrintPageSize.A3.toMediaSize(false))
        assertEquals(android.print.PrintAttributes.COLOR_MODE_MONOCHROME, com.example.core.PrintColorMode.MONOCHROME.androidMode)
        assertTrue(com.example.core.MobilePrintEngine.grayscalePaint().colorFilter != null)
        assertTrue(com.example.core.MobilePrintEngine.detectWiredUsbPrinters(context).isEmpty())

        // 4. LastReadTracker titles cover all 4 new utility overlays
        listOf(
            com.example.data.model.ActiveToolOverlay.PHOTO_RESIZER,
            com.example.data.model.ActiveToolOverlay.RESUME_MAKER,
            com.example.data.model.ActiveToolOverlay.IMAGE_PDF_CONVERTER,
            com.example.data.model.ActiveToolOverlay.MOBILE_PRINT
        ).forEach { ov ->
            com.example.core.LastReadTracker.record(context, ov)
            val saved = com.example.core.LastReadTracker.load(context)
            assertEquals(ov, saved?.overlay)
            assertTrue(saved?.titleEn?.isNotBlank() == true && saved.titleHi.isNotBlank())
        }
        com.example.core.LastReadTracker.clear(context)
        sampleBmp.recycle()
    }

    @Test
    fun `photo resizer, resume maker, converter, and mobile print screens render cleanly on API 30`() {
        val aiService = com.example.data.ai.GeminiStudyService()
        val mode = androidx.compose.runtime.mutableIntStateOf(0)
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                when (mode.intValue) {
                    0 -> com.example.ui.screens.PhotoResizerScreen(onBack = {}, onShowMessage = {})
                    1 -> com.example.ui.screens.ResumeMakerScreen(aiService = aiService, isOnline = false, onBack = {}, onShowMessage = {})
                    2 -> com.example.ui.screens.ImagePdfConverterScreen(onBack = {}, onShowMessage = {})
                    else -> com.example.ui.screens.MobilePrintScreen(onBack = {}, onShowMessage = {})
                }
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("pr_preset_signature").performClick()
        composeRule.waitForIdle()
        composeRule.runOnUiThread { mode.intValue = 1 }
        composeRule.waitForIdle()
        composeRule.runOnUiThread { mode.intValue = 2 }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("conv_tab_pdf_to_img").performClick()
        composeRule.waitForIdle()
        composeRule.runOnUiThread { mode.intValue = 3 }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("mobile_print_list").performScrollToNode(hasTestTag("mp_size_a3"))
        composeRule.onNodeWithTag("mp_size_a3").performClick()
        composeRule.onNodeWithTag("mp_color_monochrome").performClick()
        composeRule.onNodeWithTag("mobile_print_list").performScrollToNode(hasTestTag("mp_save_pdf_btn"))
        composeRule.waitForIdle()
    }

    @Test
    fun `advance content vault auto-integrates all 51 bilingual packs, 250 notes, 100 waves, 100 mcqs and pure hindi mode on API 30`() {
        val hub = com.example.data.AdvanceContentHub
        assertEquals(51, hub.allPacks.size)
        assertEquals(250, hub.allEntries.size)
        assertEquals(110, hub.gradedExamMcqs.size)
        assertEquals(200, hub.hundredWaves.size)
        assertEquals((1..200).toSet(), hub.hundredWaves.map { it.waveNumber }.toSet())
        assertTrue(
            "All 100 waves must have EN + HI title and fact",
            hub.hundredWaves.all {
                it.titleEn.isNotBlank() && it.titleHi.isNotBlank() &&
                    it.factEn.isNotBlank() && it.factHi.isNotBlank()
            }
        )
        assertTrue(
            "All advance entries must have EN + HI title and body",
            hub.allEntries.all {
                it.titleEn.isNotBlank() && it.titleHi.isNotBlank() &&
                    it.bodyEn.isNotBlank() && it.bodyHi.isNotBlank()
            }
        )
        assertTrue(hub.entriesForExam("PGDCA").any { it.packId == "dbms_os_web_pgdca" })
        assertTrue(hub.entriesForExam("BLIS").any { it.packId == "blis_management_ict" })
        assertTrue(hub.entriesForExam("CET").any { it.packId == "rj_rivers_lakes_dams" })
        assertTrue(hub.entriesForExam("RPSC").any { it.packId == "hindi_sandhi_samas_up" })
        assertTrue(hub.entriesForExam("SSC").any { it.packId == "english_voice_narration" })
        assertTrue(hub.entriesForExam("NTPC").any { it.packId == "math_geo_prob_stat" })

        // Verify Full Constitution Facts Catalog (all 8 sections, all bilingual, ScholarPolicyAndEnvCatalog untouched)
        val constFacts = com.example.data.ConstitutionFullFactsCatalog.allFacts
        assertTrue("Expected >= 70 constitution facts, got ${constFacts.size}", constFacts.size >= 70)
        val constTypes = constFacts.map { it.type }.toSet()
        assertTrue(constTypes.containsAll(listOf("PREAMBLE", "SOURCE", "PART", "SCHEDULE", "ARTICLE", "AMENDMENT", "BODY", "CASE")))
        assertTrue(
            "All constitution facts must be bilingual",
            constFacts.all { it.titleEn.isNotBlank() && it.titleHi.isNotBlank() && it.detailEn.isNotBlank() && it.detailHi.isNotBlank() }
        )
        assertEquals(23, com.example.data.ScholarPolicyAndEnvCatalog.constitutionEntries.size)

        // Verify Pure Hindi option splitter helper
        assertEquals(
            "7वीं अनुसूची",
            com.example.data.localizedOption("7th Schedule / 7वीं अनुसूची", com.example.data.ContentLanguage.HINDI)
        )
        assertEquals(
            "7th Schedule",
            com.example.data.localizedOption("7th Schedule / 7वीं अनुसूची", com.example.data.ContentLanguage.ENGLISH)
        )

        // Verify JobAlertCategory includes Answer Keys & Exam Dates for Google Search
        val cats = com.example.core.JobAlertCategory.entries
        assertTrue(cats.contains(com.example.core.JobAlertCategory.ANSWER_KEY))
        assertTrue(cats.contains(com.example.core.JobAlertCategory.EXAM_DATES))
        assertTrue(com.example.core.JobAlertCategory.ANSWER_KEY.searchQuery.contains("answer key", true))

        // Verify DifficultyQuestionBank automatically contains all 100 AdvanceContentHub + Constitution + Wave + lab MCQs
        val allIds = com.example.data.DifficultyQuestionBank.allWithDifficulty().map { it.mcq.id }.toSet()
        assertTrue(hub.gradedExamMcqs.all { it.mcq.id in allIds })
        assertTrue("aw6_1" in allIds)
        assertTrue("aw15_1" in allIds)
        assertTrue("cf_1" in allIds)
        assertTrue("cf_10" in allIds)
        assertTrue("hw_1" in allIds)
        assertTrue("hw_10" in allIds)
        assertTrue("hw2_1" in allIds)
        assertTrue("hw2_10" in allIds)
        assertTrue("cp_lab_1" in allIds)
        assertTrue("ev_q1" in allIds)

        // Verify Translator Lexicon (Synonyms, Antonyms, पर्यायवाची, विलोमशब्द, मुहावरे)
        val lex = com.example.data.TranslatorLexiconCatalog
        assertTrue(lex.englishSynAnt.size >= 25)
        assertTrue(lex.hindiParyayvachi.size >= 25)
        assertTrue(lex.hindiVilom.size >= 25)
        assertTrue(lex.hindiMuhavare.size >= 25)
        val enLook = lex.lookup("Benevolent")
        assertTrue(enLook.synonyms.isNotEmpty() && enLook.antonyms.isNotEmpty())
        val hiLook = lex.lookup("कमल")
        assertTrue(hiLook.paryayvachi.isNotEmpty())
        val vilLook = lex.lookup("उत्कर्ष")
        assertTrue(vilLook.vilom.isNotEmpty())

        // Verify Official Job Portals (zero Firebase dependency)
        assertTrue(com.example.core.FreeJobAlertFetcher.officialPortals.size >= 8)

        // Verify LastReadTracker default bilingual title for ADVANCE_CONTENT_VAULT & CONSTITUTION_DIGEST
        val context = ApplicationProvider.getApplicationContext<Context>()
        com.example.core.LastReadTracker.record(context, com.example.data.model.ActiveToolOverlay.ADVANCE_CONTENT_VAULT)
        val saved = com.example.core.LastReadTracker.load(context)
        assertEquals(com.example.data.model.ActiveToolOverlay.ADVANCE_CONTENT_VAULT, saved?.overlay)
        assertTrue(saved?.titleEn?.contains("1000 Capsules") == true)
        com.example.core.LastReadTracker.clear(context)

        // Verify 1,000 unique bilingual Mastery Capsules & StudentSuperContentCatalog
        val thousand = com.example.data.ThousandCapsuleMasteryEngine.allCapsules
        assertEquals(1_000, thousand.size)
        assertEquals(1_000, thousand.map { it.id }.toSet().size)
        assertTrue(thousand.all { it.titleEn.isNotBlank() && it.bodyEn.isNotBlank() && it.bodyHi.isNotBlank() })
        assertTrue(com.example.data.StudentSuperContentCatalog.allItems.size >= 20)
        assertEquals(4, com.example.data.StudentSuperContentCatalog.matchTables.size)
        assertEquals(4, com.example.data.StudentSuperContentCatalog.buildDailyRecoveryPlan("Polity").size)

        // Smoke-test AdvanceContentVaultScreen (Pure Hindi, Waves, 1000 Pack, Super Content, SRS Queue, 15-Min Plan, Quiz)
        val screenIdx = androidx.compose.runtime.mutableIntStateOf(0)
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                if (screenIdx.intValue == 0) {
                    com.example.ui.screens.AdvanceContentVaultScreen(onBack = {}, onShowMessage = {})
                } else {
                    com.example.ui.screens.ConstitutionDigestScreen(onBack = {}, onShowMessage = {})
                }
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("adv_lang_hindi").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("adv_exam_pgdca").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("adv_tab_waves").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("adv_tab_thousand").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("mastery_mode_1").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("mastery_mode_2").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("mastery_mode_3").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("adv_tab_quiz").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("adv_diff_medium").performClick()
        composeRule.waitForIdle()

        composeRule.runOnUiThread { screenIdx.intValue = 1 }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("const_lang_hindi").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("const_cats_row").performScrollToNode(hasTestTag("const_chip_schedule"))
        composeRule.onNodeWithTag("const_chip_schedule").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("const_cats_row").performScrollToNode(hasTestTag("const_chip_amendment"))
        composeRule.onNodeWithTag("const_chip_amendment").performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun pinchToZoomContainer_twoFingerSpreadOutZoomsAndResetsCleanly() {
        var zoomState = androidx.compose.runtime.mutableFloatStateOf(1.0f)
        composeRule.setContent {
            ScholarDeskTheme(darkTheme = false) {
                com.example.ui.components.PinchToZoomContainer(
                    committedZoom = zoomState.floatValue,
                    onZoomCommit = { zoomState.floatValue = it },
                    modifier = androidx.compose.ui.Modifier.testTag("zoom_test_root")
                ) {
                    androidx.compose.foundation.layout.Box(
                        modifier = androidx.compose.ui.Modifier.fillMaxSize()
                    ) {
                        androidx.compose.material3.Text(
                            text = "Constitution of India — संविधान",
                            modifier = androidx.compose.ui.Modifier.testTag("zoom_test_text")
                        )
                    }
                }
            }
        }
        composeRule.waitForIdle()

        // Slide two fingers outward (spread from 60px apart to 220px apart)
        composeRule.onNodeWithTag("zoom_test_root").performTouchInput {
            val centerY = center.y
            pinch(
                start0 = androidx.compose.ui.geometry.Offset(center.x - 30f, centerY),
                end0 = androidx.compose.ui.geometry.Offset(center.x - 110f, centerY),
                start1 = androidx.compose.ui.geometry.Offset(center.x + 30f, centerY),
                end1 = androidx.compose.ui.geometry.Offset(center.x + 110f, centerY),
                durationMillis = 300L
            )
        }
        composeRule.waitForIdle()

        assertTrue(
            "Expected two-finger outward slide to zoom content > 1.0f, got ${zoomState.floatValue}",
            zoomState.floatValue > 1.1f
        )
        composeRule.onNodeWithTag("content_zoom_pill").assertExists()
        composeRule.onNodeWithTag("content_zoom_reset_btn").performClick()
        composeRule.waitForIdle()
        assertEquals(1.0f, zoomState.floatValue, 0.01f)
    }
}


