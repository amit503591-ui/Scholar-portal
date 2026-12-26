package com.example.data

data class ExamCutoffEntry(
    val id: String,
    val examName: String,
    val scope: String, // "National" or "State"
    val maxMarks: Int,
    val stage: String,
    val cutoffsPct: Map<String, Pair<Int, Int>>, // Category -> (minPct, safePct)
    val note: String
)

object ExamCutoffCatalog {

    val categories = listOf("General", "OBC", "EWS", "SC", "ST")

    val entries: List<ExamCutoffEntry> = listOf(
        ExamCutoffEntry(
            id = "upsc_cse_pre",
            examName = "UPSC CSE Prelims (GS-I)",
            scope = "National",
            maxMarks = 200,
            stage = "Prelims",
            cutoffsPct = mapOf(
                "General" to (44 to 53),
                "OBC" to (42 to 51),
                "EWS" to (41 to 50),
                "SC" to (37 to 46),
                "ST" to (35 to 44)
            ),
            note = "Reference band from recent cycles (varies with paper difficulty; CSAT is qualifying at 33%)."
        ),
        ExamCutoffEntry(
            id = "ssc_cgl_t1",
            examName = "SSC CGL Tier-I",
            scope = "National",
            maxMarks = 200,
            stage = "Tier-I",
            cutoffsPct = mapOf(
                "General" to (73 to 82),
                "OBC" to (69 to 78),
                "EWS" to (67 to 76),
                "SC" to (61 to 70),
                "ST" to (56 to 66)
            ),
            note = "Normalized target band across shifts; aim for 82%+ raw/normalized for top posts."
        ),
        ExamCutoffEntry(
            id = "ssc_chsl_t1",
            examName = "SSC CHSL Tier-I",
            scope = "National",
            maxMarks = 200,
            stage = "Tier-I",
            cutoffsPct = mapOf(
                "General" to (75 to 84),
                "OBC" to (72 to 81),
                "EWS" to (70 to 79),
                "SC" to (64 to 73),
                "ST" to (59 to 68)
            ),
            note = "High accuracy in English + Reasoning helps clear negative marking comfortably."
        ),
        ExamCutoffEntry(
            id = "ibps_po_pre",
            examName = "IBPS PO Prelims",
            scope = "National",
            maxMarks = 100,
            stage = "Prelims",
            cutoffsPct = mapOf(
                "General" to (54 to 64),
                "OBC" to (51 to 61),
                "EWS" to (50 to 60),
                "SC" to (45 to 55),
                "ST" to (40 to 50)
            ),
            note = "Remember to clear sectional cutoffs in Quant, Reasoning, and English separately."
        ),
        ExamCutoffEntry(
            id = "sbi_clerk_pre",
            examName = "SBI Clerk Prelims",
            scope = "National",
            maxMarks = 100,
            stage = "Prelims",
            cutoffsPct = mapOf(
                "General" to (72 to 83),
                "OBC" to (68 to 79),
                "EWS" to (68 to 78),
                "SC" to (62 to 73),
                "ST" to (57 to 68)
            ),
            note = "State-wise vacancies cause wide spread; high speed (80+ attempts at 92%+ accuracy) is safer."
        ),
        ExamCutoffEntry(
            id = "rrb_ntpc_cbt1",
            examName = "RRB NTPC CBT-I",
            scope = "National",
            maxMarks = 100,
            stage = "CBT-I",
            cutoffsPct = mapOf(
                "General" to (68 to 80),
                "OBC" to (64 to 76),
                "EWS" to (60 to 73),
                "SC" to (56 to 68),
                "ST" to (50 to 62)
            ),
            note = "Varies by Railway zone and post level; −1/3 negative marking penalizes blind guessing."
        ),
        ExamCutoffEntry(
            id = "nda_written",
            examName = "NDA / NA Written",
            scope = "National",
            maxMarks = 900,
            stage = "Written",
            cutoffsPct = mapOf(
                "General" to (36 to 45),
                "OBC" to (36 to 45),
                "EWS" to (36 to 45),
                "SC" to (36 to 45),
                "ST" to (36 to 45)
            ),
            note = "Defence exams have no category cutoff relaxation; minimum 25% per paper + overall target."
        ),
        ExamCutoffEntry(
            id = "neet_ug",
            examName = "NEET UG (Govt Seat Band)",
            scope = "National",
            maxMarks = 720,
            stage = "Single CBT/OMR",
            cutoffsPct = mapOf(
                "General" to (84 to 91),
                "OBC" to (83 to 90),
                "EWS" to (83 to 90),
                "SC" to (70 to 80),
                "ST" to (64 to 75)
            ),
            note = "Target percentages reflect competitive Govt MBBS seat safety, not bare qualifying percentile."
        ),
        ExamCutoffEntry(
            id = "jee_main",
            examName = "JEE Main (NIT Safe Band)",
            scope = "National",
            maxMarks = 300,
            stage = "CBT",
            cutoffsPct = mapOf(
                "General" to (56 to 68),
                "OBC" to (48 to 60),
                "EWS" to (49 to 61),
                "SC" to (36 to 48),
                "ST" to (30 to 42)
            ),
            note = "Raw score equivalent varies per shift; 180+/300 generally secures strong percentile bands."
        ),
        ExamCutoffEntry(
            id = "uppsc_pcs",
            examName = "UPPSC PCS Prelims",
            scope = "State",
            maxMarks = 200,
            stage = "Prelims",
            cutoffsPct = mapOf(
                "General" to (58 to 67),
                "OBC" to (57 to 66),
                "EWS" to (56 to 65),
                "SC" to (50 to 59),
                "ST" to (44 to 53)
            ),
            note = "UP Special GK & Current Affairs typically account for 25–30% of questions."
        ),
        ExamCutoffEntry(
            id = "bpsc_cce",
            examName = "BPSC CCE Prelims",
            scope = "State",
            maxMarks = 150,
            stage = "Prelims",
            cutoffsPct = mapOf(
                "General" to (60 to 70),
                "OBC" to (57 to 66),
                "EWS" to (56 to 65),
                "SC" to (50 to 60),
                "ST" to (49 to 58)
            ),
            note = "Modern History, Science, and Bihar Special dominate weightage under −1/3 negative marking."
        ),
        ExamCutoffEntry(
            id = "mpsc_rajya",
            examName = "MPSC Rajyaseva Prelims",
            scope = "State",
            maxMarks = 200,
            stage = "Prelims",
            cutoffsPct = mapOf(
                "General" to (53 to 63),
                "OBC" to (51 to 60),
                "EWS" to (50 to 59),
                "SC" to (47 to 56),
                "ST" to (42 to 51)
            ),
            note = "Maharashtra Geography, Social Reformers, and Polity carry high recurring value."
        ),
        ExamCutoffEntry(
            id = "rpsc_ras",
            examName = "RPSC RAS Prelims",
            scope = "State",
            maxMarks = 200,
            stage = "Prelims",
            cutoffsPct = mapOf(
                "General" to (45 to 55),
                "OBC" to (44 to 54),
                "EWS" to (44 to 54),
                "SC" to (38 to 48),
                "ST" to (37 to 47)
            ),
            note = "Rajasthan Art, Culture, History & Economic Review heavily boost safe margin."
        ),
        ExamCutoffEntry(
            id = "tnpsc_g2",
            examName = "TNPSC Group II / IV",
            scope = "State",
            maxMarks = 300,
            stage = "Prelims",
            cutoffsPct = mapOf(
                "General" to (76 to 86),
                "OBC" to (74 to 84),
                "EWS" to (74 to 84),
                "SC" to (69 to 79),
                "ST" to (63 to 74)
            ),
            note = "High weightage for General Tamil/English + Unit 8/9 Tamil Nadu heritage."
        ),
        ExamCutoffEntry(
            id = "wbcs_pre",
            examName = "WBCS Prelims",
            scope = "State",
            maxMarks = 200,
            stage = "Prelims",
            cutoffsPct = mapOf(
                "General" to (58 to 68),
                "OBC" to (55 to 64),
                "EWS" to (54 to 63),
                "SC" to (51 to 60),
                "ST" to (45 to 54)
            ),
            note = "Focus on Indian National Movement, Bengal Renaissance, and English composition."
        ),
        ExamCutoffEntry(
            id = "kpsc_kas",
            examName = "KPSC KAS Prelims",
            scope = "State",
            maxMarks = 200,
            stage = "Prelims",
            cutoffsPct = mapOf(
                "General" to (55 to 65),
                "OBC" to (52 to 62),
                "EWS" to (51 to 61),
                "SC" to (47 to 57),
                "ST" to (44 to 54)
            ),
            note = "Reference band only — verify official commission cutoffs after each cycle."
        ),
        ExamCutoffEntry(
            id = "rssb_cet_rj",
            examName = "RSSB CET (Grad & 12th Level)",
            scope = "State",
            maxMarks = 300,
            stage = "Prelims",
            cutoffsPct = mapOf(
                "General" to (58 to 68),
                "OBC" to (56 to 66),
                "EWS" to (55 to 64),
                "SC" to (48 to 58),
                "ST" to (45 to 55)
            ),
            note = "Qualifying score / 15× shortlist depends on vacancy count; Rajasthan GK, Hindi & Computer are high-yield."
        ),
        ExamCutoffEntry(
            id = "rssb_patwari_vdo",
            examName = "RSSB Patwari / VDO",
            scope = "State",
            maxMarks = 300,
            stage = "Mains",
            cutoffsPct = mapOf(
                "General" to (68 to 76),
                "OBC" to (66 to 74),
                "EWS" to (64 to 72),
                "SC" to (58 to 66),
                "ST" to (56 to 64)
            ),
            note = "Reference band only — verify official RSSB normalization & final cutoffs."
        ),
        ExamCutoffEntry(
            id = "rssb_ldc_pashu",
            examName = "RSSB LDC / Pashu Parichar",
            scope = "State",
            maxMarks = 150,
            stage = "Written",
            cutoffsPct = mapOf(
                "General" to (65 to 74),
                "OBC" to (63 to 72),
                "EWS" to (61 to 70),
                "SC" to (55 to 64),
                "ST" to (52 to 62)
            ),
            note = "Reference band only — check category-wise TSP/Non-TSP cutoffs on the official RSSB portal."
        ),
        ExamCutoffEntry(
            id = "rssb_bci",
            examName = "RSSB Basic Computer Instructor (BCI)",
            scope = "State",
            maxMarks = 200,
            stage = "Paper I + II",
            cutoffsPct = mapOf(
                "General" to (50 to 58),
                "OBC" to (47 to 55),
                "EWS" to (46 to 54),
                "SC" to (38 to 45),
                "ST" to (36 to 43)
            ),
            note = "Requires minimum 40% in each paper (35% for SC/ST) per RSSB rules; Paper-II CS fundamentals decide merit."
        )
    )
}
