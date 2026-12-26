package com.example.data

import com.example.data.model.ExamFactTopic

object AdvancedStudyPacksCatalog {
    val topics: List<ExamFactTopic> = listOf(
        // 1. Rajasthan Budget & Economic Review Highlights
        ExamFactTopic(
            id = "pack_rj_budget_econ_review",
            subject = "State Special",
            topic = "Rajasthan Budget & Economic Review: Key Indicators & Schemes",
            level = "State",
            examTags = listOf("RSSB", "CET", "RPSC", "Patwari", "VDO", "Junior Accountant"),
            facts = listOf(
                "GSVA Sectoral Composition (Constant & Current trend): Services (~44–46%) leads, Industry (~27–28%) ranks second, Agriculture & Allied (~26–27%) ranks third. Always cross-check latest Budget PDF for decimal precision.",
                "Renewable Energy Push: Rajasthan leads India in solar capacity (Bhadla, Fatehgarh, Nokh, Pugal parks) and actively expands Green Hydrogen & Hybrid Wind-Solar zones.",
                "Water & Irrigation Priorities: Modified PKC–ERCP (Eastern Rajasthan Canal Project) targets drinking water and irrigation across eastern districts; Indira Gandhi Canal & Jal Jeevan Mission remain priority capital spends.",
                "Social Security & Education: Mukhyamantri Ayushman Arogya Yojana, Palanhar Yojana, Anuprati Coaching Yojana, Indira/Annapurna Rasoi, and Ladli/Lakhpati Didi SHG initiatives.",
                "Infrastructure & Tourism: Greenfield expressway corridors, Jaipur Metro expansion, Rajasthan Mandapam/Tourism Circuits, and MSME/Export Promotion Policy."
            )
        ),
        // 2. Senior Computer Instructor & IA (Paper-II Deep Pack)
        ExamFactTopic(
            id = "pack_sci_ia_compiler_toc_cg",
            subject = "Computer & IT",
            topic = "SCI & IA Notes: Compiler Design, TOC, Graphics & Subnetting",
            level = "State",
            examTags = listOf("RSSB", "BCI", "SCI", "IA", "Computer Anudeshak"),
            facts = listOf(
                "Compiler Phases (Front → Back): Lexical Analysis (Tokens/DFA) → Syntax Analysis (Parse Tree/CFG) → Semantic Analysis (Type Check) → Intermediate Code (3-Address Code) → Optimization → Target Code Generation.",
                "Chomsky Hierarchy (TOC): Type-3 Regular (DFA/NFA, Regex) ⊂ Type-2 Context-Free (PDA, CFG) ⊂ Type-1 Context-Sensitive (LBA) ⊂ Type-0 Recursively Enumerable (Turing Machine).",
                "Computer Graphics Algorithms: DDA & Bresenham's Line Drawing (Bresenham uses fast integer arithmetic only!), Midpoint Circle Algorithm, Cohen–Sutherland Line Clipping (region outcodes TBRL).",
                "IPv4 Subnetting Cheat: /24 = 256 IPs (254 usable), /25 = 128 (126), /26 = 64 (62), /27 = 32 (30), /28 = 16 (14), /29 = 8 (6), /30 = 4 (2 — point-to-point link).",
                "Python Output Trap: Mutable default args persist across calls! List slicing a[1:4:2] takes index 1 up to <4 step 2. 'is' checks identity (memory address); '==' checks value equality.",
                "SQL Query Execution Order: FROM / JOIN → WHERE → GROUP BY → HAVING → SELECT → DISTINCT → ORDER BY → LIMIT (why aliases from SELECT cannot be used in WHERE!)."
            )
        ),
        // 3. Full Hindi Vyakaran Practice Pack
        ExamFactTopic(
            id = "pack_hindi_vyakaran_complete",
            subject = "State Special",
            topic = "Hindi Vyakaran Master Pack (संधि, समास, शब्द-युग्म, शुद्धि)",
            level = "State",
            examTags = listOf("RSSB", "CET", "LDC", "Patwari", "VDO", "REET", "Junior Accountant"),
            facts = listOf(
                "Swar Sandhi Quick Keys: Dirgha (अ+अ = आ, विद्या+आलय = विद्यालय); Guna (अ+इ = ए, महा+ईश = महेश); Vriddhi (अ+ए = ऐ, सदा+एव = सदैव); Yan (इ+अ = य, प्रति+एक = प्रत्येक); Ayadi (ए+अ = अय, ने+अन = नयन).",
                "High-Frequency Shabd-Yugm (शब्द-युग्म): अलि (भ्रमर) / आलि (सखी); अनल (आग) / अनिल (हवा); अवधि (समय) / अवधी (भाषा); तरि (नौका) / तरणि (सूर्य); प्रसाद (कृपा) / प्रासाद (महल).",
                "Common Vakya/Shabd Shuddhi: 'कवयित्री' (correct, NOT कवियत्री), 'आशीर्वाद' (correct), 'उज्ज्वल' (double आधा ज्), 'ज्योत्स्ना', 'श्रृंगार' (शृंगार), 'प्रज्वलित'.",
                "Upsarg vs Pratyay Spotter: 'अति+अंत = अत्यंत' (अति उपसर्ग); 'अप+मान = अपमान'; 'सप्ताह+इक = साप्ताहिक' (इक प्रत्यय transforms first vowel: अ→आ, इ/ए→ऐ, उ/ओ→औ).",
                "Top Idioms (मुहावरे): ईद का चाँद होना (बहुत दिनों बाद दिखना), नाकों चने चबाना (बहुत परेशान करना), ऊँट के मुँह में जीरा (आवश्यकता से बहुत कम), गागर में सागर भरना (थोड़े शब्दों में बड़ी बात)।"
            )
        ),
        // 4. Rajasthan District Profiles (Quick One-Pagers)
        ExamFactTopic(
            id = "pack_rj_district_profiles",
            subject = "State Special",
            topic = "Rajasthan District Profiles: Heritage, Minerals & Nicknames",
            level = "State",
            examTags = listOf("RSSB", "CET", "Patwari", "VDO", "LDC", "RPSC"),
            facts = listOf(
                "Jaipur ('Pink City' / 'Paris of India'): Hawa Mahal, Amber Fort, Jantar Mantar, Nahargarh, Jaigarh, Sanganeri/Bagru block print, Blue Pottery, Sambhar salt border.",
                "Jodhpur ('Blue City' / 'Sun City'): Mehrangarh Fort, Umaid Bhawan, Jaswant Thada, Mandore Gardens, Khejarli heritage (1730), Rajasthan High Court principal seat.",
                "Udaipur ('City of Lakes' / 'White City'): Pichola, Fateh Sagar, Jaisamand, City Palace, Ahar site, Zawar lead-zinc-silver mines, Jhamarkotra rock phosphate.",
                "Jaisalmer ('Golden City'): Sonar Quila, Patwon ki Haveli, Desert National Park (Godawan), Sevan grass, Akal Wood Fossil Park, Sam sand dunes, natural gas reserves.",
                "Bikaner ('Camel Country'): Junagarh Fort, Karni Mata Deshnoke, NRCC (Jorbeer), Usta Art, Rasgulla/Bhujia GI fame, Gajner sanctuary, Lignite deposits (Palana).",
                "Kota & Bundi (Hadoti): Kota ('Education City' / 'Industrial City', Chambal, Kota Doria, Mukundra); Bundi ('City of Stepwells', Taragarh, Ramgarh Vishdhari Tiger Reserve)."
            )
        ),
        // 5. RRB NTPC Railway Corridors, Puzzles & Statement-Assumption
        ExamFactTopic(
            id = "pack_rrb_puzzles_assumptions",
            subject = "Quant & Reasoning",
            topic = "RRB NTPC Reasoning: Seating Puzzles & Statement-Assumption",
            level = "National",
            examTags = listOf("RRB", "NTPC", "RRB NTPC", "SSC", "IBPS"),
            facts = listOf(
                "Circular Seating Rule: Facing CENTRE → Left is Clockwise, Right is Anti-Clockwise. Facing OUTWARD → Left is Anti-Clockwise, Right is Clockwise.",
                "Statement & Assumption Key: An assumption is ALWAYS implicit, positive/reasonable, and never contradicts or exaggerates the statement. Words like 'only', 'every', 'must', 'never' usually invalidate assumptions.",
                "Statement & Conclusion Key: Stick 100% to given facts — do NOT apply outside general knowledge unless stated. Verify cause-and-effect chronology.",
                "Data Sufficiency Hack: Never waste time solving for the exact numeric value — stop the moment you confirm whether Statement I alone, II alone, or Both together yield a UNIQUE answer.",
                "Railway Modernization Highlights: Vande Bharat Express / Sleeper, Namo Bharat Rapid Rail, Amrit Bharat Station Scheme, Kavach ATP, 100% Broad Gauge electrification drive, Dedicated Freight Corridors (EDFC & WDFC)."
            )
        ),
        // 6. Assertion-Reason & Statement-Based Strategy Pack
        ExamFactTopic(
            id = "pack_assertion_reason_strategy",
            subject = "Static GK",
            topic = "Assertion–Reason & Multi-Statement MCQ Mastery Guide",
            level = "Both",
            examTags = listOf("RPSC", "UPSC", "CET", "SSC", "RSSB"),
            facts = listOf(
                "Step-1 Test Independence: Evaluate Assertion (A) and Reason (R) strictly as separate True/False statements first. If either is False, you immediately eliminate Options A & B.",
                "Step-2 'Because' Bridge: If both A & R are True, read them as '<A> BECAUSE <R>'. If the causal link genuinely holds, pick 'R correctly explains A'; otherwise pick 'does not explain'.",
                "Extreme Word Radar: In multi-statement polity/history questions, words like 'always', 'only', 'never', 'all', 'none' are frequently intentional traps — test for one constitutional exception.",
                "Match-the-Following Hack: Anchor on the 1 pair you know with 100% certainty and eliminate options immediately before reading the harder pairs."
            )
        ),
        // 7. Last 7-Days Crash Revision Sheets
        ExamFactTopic(
            id = "pack_7day_crash_cet_patwari",
            subject = "State Special",
            topic = "Last 7-Day Crash Sheet: RSSB CET Grad, Patwari & VDO",
            level = "State",
            examTags = listOf("RSSB", "CET", "Patwari", "VDO", "LDC"),
            facts = listOf(
                "Day 1–2 (Rajasthan Geo + Economy): 4 physiographic divisions, Aravalli peaks (Guru Shikhar 1,722 m), Mahi/Luni/Chambal/Banas, IGNP, 10 Agro-Climatic Zones, Koppen (BWhw/BShw/Cwg/Aw), 5 Tiger Reserves, 2 Ramsar Sites.",
                "Day 3–4 (History + Art/Culture): Kalibangan/Ahar/Bagor, Haldighati (1576), 1857 (Nasirabad/Auwa), Bijolia (1897–1941), 7-stage integration (1948–1956), 6 UNESCO Hill Forts, Panch Pirs, Bani Thani, GI crafts.",
                "Day 5 (Polity + Official Hindi): Governor/CM/RPSC/SEC/Lokayukta, Panchayati Raj (Nagaur 1959), Sandhi/Samas, Shabd-Yugm, Official terms (Notification/Affidavit/Gazette/Tender).",
                "Day 6 (Computer + Quant/DI): MS Excel (=VLOOKUP/=IF), OSI/TCP-IP, IPv4/IPv6, Pie-chart 1%=3.6°, SI/CI difference, Probability/Alligation.",
                "Day 7 (Mocks + Mistakes): Re-attempt bookmarked Q&As, Monthly Current Affairs PDF, and Mistake Notebook only — avoid starting brand-new chapters."
            )
        ),
        ExamFactTopic(
            id = "pack_7day_crash_bci_ntpc",
            subject = "Computer & IT",
            topic = "Last 7-Day Crash Sheet: BCI Paper-II & RRB NTPC",
            level = "Both",
            examTags = listOf("RSSB", "BCI", "RRB", "NTPC"),
            facts = listOf(
                "BCI Day 1–2: Number systems, 2's complement, De Morgan, K-Map, NAND/NOR Universal gates, Flip-Flops (SR/JK/D/T), CPU registers.",
                "BCI Day 3–4: DBMS (1NF/2NF/3NF/BCNF, ACID, SQL WHERE vs HAVING, TRUNCATE vs DELETE), OS (Coffman 4 conditions, Banker's, Paging/Belady FIFO anomaly).",
                "BCI Day 5–6: DSA (BST Inorder sorted, Merge O(n log n), Stack/Queue/BFS/DFS), Networks (OSI 7 layers, Ports 21/22/25/53/80/443, Subnetting /24–/30), C pointers, OOP virtual functions, TPACK.",
                "NTPC Sprint: Railway zones (18), Broad Gauge (1.676 m), Kavach, Clock |30H−5.5M|, Odd days, CI−SI=P(R/100)², 1 kWh=3.6×10⁶ J, 1 HP=746 W, UN HQs, National Space Day (23 Aug)."
            )
        )
    )

    val papers: List<PastQuestionPaper> = listOf(
        PastQuestionPaper(
            id = "pack_hindi_vyakaran_pyq",
            examName = "Hindi Vyakaran Full Practice Bank (RSSB/CET/LDC)",
            year = "2022–2025",
            scope = "State",
            subject = "संधि, समास, शब्द-युग्म, शुद्धि & पारिभाषिक शब्द",
            positiveMarks = 1f,
            negativeMarks = 0.33f,
            questions = listOf(
                PastPaperQuestion(1, "'सदैव' शब्द में कौन-सी संधि है?", listOf("गुण संधि", "वृद्धि संधि", "यण संधि", "अयादि संधि"), 1, "सदा + एव = सदैव (आ + ए = ऐ) वृद्धि स्वर संधि है।"),
                PastPaperQuestion(2, "'अनल – अनिल' शब्द-युग्म का सही अर्थ क्या है?", listOf("हवा – आग", "आग – हवा", "जल – वायु", "आकाश – पाताल"), 1, "अनल का अर्थ आग (अग्नि) और अनिल का अर्थ हवा (वायु) होता है।"),
                PastPaperQuestion(3, "निम्नलिखित में से शुद्ध वर्तनी वाला शब्द चुनिए:", listOf("कवियत्री", "कवयित्री", "कवीयत्री", "कवियित्रि"), 1, "सही शुद्ध रूप 'कवयित्री' है।"),
                PastPaperQuestion(4, "'प्रत्येक' में कौन-सा उपसर्ग प्रयुक्त हुआ है?", listOf("प्र", "प्रति", "पर", "प्रा"), 1, "प्रति + एक = प्रत्येक (यण संधि)।"),
                PastPaperQuestion(5, "'सप्ताह + इक' से बना शुद्ध शब्द है:", listOf("सप्ताहिक", "साप्ताहिक", "सप्ताहीक", "साप्ताहीक"), 1, "'इक' प्रत्यय जोड़ने पर आदि स्वर 'अ' दीर्घ 'आ' में बदल जाता है → साप्ताहिक।"),
                PastPaperQuestion(6, "'ऊँट के मुँह में जीरा' मुहावरे का सही अर्थ है:", listOf("बहुत स्वादिष्ट भोजन", "आवश्यकता से बहुत कम", "अचानक डर जाना", "व्यर्थ प्रयास"), 1, "बड़े व्यक्ति/आवश्यकता को बहुत थोड़ी वस्तु मिलना।")
            )
        ),
        PastQuestionPaper(
            id = "pack_assertion_reason_pyq",
            examName = "Assertion–Reason & Multi-Statement Set (RAS/CET/SSC)",
            year = "2024–2025",
            scope = "Both".let { "State" },
            subject = "Critical Reasoning, Polity & Rajasthan GK",
            positiveMarks = 2f,
            negativeMarks = 0.66f,
            questions = listOf(
                PastPaperQuestion(1, "Assertion (A): Indira Gandhi Canal transformed Sri Ganganagar and Bikaner agriculture. Reason (R): It draws water from Harike Barrage at the Satluj–Beas confluence.", listOf("Both A & R true; R explains A", "Both A & R true; R doesn't explain A", "A true, R false", "A false, R true"), 0, "Canal irrigation directly fed from Harike Barrage transformed western Rajasthan's crop yields."),
                PastPaperQuestion(2, "Assertion (A): FIFO page replacement always gives fewer faults when more memory frames are added. Reason (R): More RAM always guarantees faster execution.", listOf("Both A & R true; R explains A", "Both A & R true; R doesn't explain A", "A false, R false/uncertain", "A true, R false"), 2, "FIFO suffers from Belady's anomaly — adding frames can INCREASE page faults."),
                PastPaperQuestion(3, "Consider: (1) Right to Privacy is under Art. 21. (2) Article 360 has been imposed once in India. Which statement(s) is/are correct?", listOf("Only 1", "Only 2", "Both 1 and 2", "Neither"), 0, "Privacy was upheld in Puttaswamy (2017); Financial Emergency (Art. 360) has NEVER been imposed."),
                PastPaperQuestion(4, "Consider: (1) Sambhar Lake is a Ramsar wetland. (2) Tejaji is traditionally counted among the 5 Panch Pirs. Which is/are correct?", listOf("Only 1", "Only 2", "Both 1 and 2", "Neither"), 0, "Sambhar is a Ramsar site (1990); Panch Pirs are Pabuji, Ramdevji, Gogaji, Mehaji & Hadbuji."),
                PastPaperQuestion(5, "Assertion (A): SQL WHERE clause cannot filter aggregate results like SUM(salary). Reason (R): SQL evaluates WHERE before GROUP BY.", listOf("Both A & R true; R explains A", "Both A & R true; R doesn't explain A", "A true, R false", "A false, R true"), 0, "Execution order runs FROM → WHERE → GROUP BY → HAVING, so aggregates require HAVING.")
            )
        )
    )

    val expectedSets: List<ExpectedExamSet> = listOf(
        ExpectedExamSet(
            id = "exp_sci_ia_next",
            examName = "RSSB Senior Computer Instructor / IA",
            category = "RSSB Rajasthan",
            targetCycle = "Next Paper 2025–26",
            positiveMarks = 1f,
            negativeMarks = 0.33f,
            trendSummary = "Deeper computer science questions: Compiler phases, Chomsky hierarchy, Bresenham/Clipping, Subnetting (/25–/30), and SQL execution order.",
            highYieldTopics = listOf("Compiler & TOC", "Subnetting CIDR", "SQL Order", "Python Tracing", "Graphics Algorithms"),
            questions = listOf(
                ExpectedQuestionItem(1, "TOC", "VERY HIGH", "Which abstract machine recognizes a Context-Free Language (Type-2)?", listOf("Finite Automaton (DFA)", "Pushdown Automaton (PDA)", "Linear Bounded Automaton", "None"), 1, "Regular → DFA/NFA; Context-Free → PDA; Context-Sensitive → LBA; RE → Turing Machine."),
                ExpectedQuestionItem(2, "Subnetting", "VERY HIGH", "How many USABLE host IP addresses are available inside a /26 IPv4 subnet?", listOf("30", "62", "64", "126"), 1, "32 − 26 = 6 host bits → 2⁶ − 2 = 62 usable addresses."),
                ExpectedQuestionItem(3, "Graphics", "HIGH", "Which line-drawing algorithm uses ONLY fast integer addition/subtraction (no floating point)?", listOf("DDA", "Bresenham's Algorithm", "Midpoint Polygon Fill", "Bezier"), 1, "Bresenham avoids floating-point rounding overhead."),
                ExpectedQuestionItem(4, "SQL", "VERY HIGH", "In standard SQL logical query processing, which clause executes FIRST?", listOf("SELECT", "WHERE", "FROM / JOIN", "GROUP BY"), 2, "FROM/JOIN builds the working row set before WHERE, GROUP BY, HAVING, and SELECT."),
                ExpectedQuestionItem(5, "Compiler", "HIGH", "Which compiler phase converts source character streams into meaningful tokens?", listOf("Syntax Analyzer", "Lexical Analyzer (Scanner)", "Semantic Analyzer", "Code Optimizer"), 1, "Lexical analysis groups characters into tokens using regex/finite automata.")
            )
        )
    )
}
