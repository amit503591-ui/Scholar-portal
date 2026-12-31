package com.example.data

data class PastPaperQuestion(
    val number: Int,
    val question: String,
    val options: List<String>,
    val correctIndex: Int, // 0=A, 1=B, 2=C, 3=D
    val explanation: String
)

data class PastQuestionPaper(
    val id: String,
    val examName: String,
    val year: String,
    val scope: String, // "National" or "State"
    val subject: String,
    val positiveMarks: Float,
    val negativeMarks: Float,
    val questions: List<PastPaperQuestion>
)

object PastPapersCatalog {

    val scopes = listOf("All", "National", "State")

    val papers: List<PastQuestionPaper> = listOf(
        PastQuestionPaper(
            id = "upsc_gs1_pyq",
            examName = "UPSC CSE Prelims (GS-I) Memory Archive",
            year = "2023–2024",
            scope = "National",
            subject = "Polity, History & Geography",
            positiveMarks = 2f,
            negativeMarks = 0.67f,
            questions = listOf(
                PastPaperQuestion(1, "Which Schedule of the Constitution of India deals with the allocation of seats in the Rajya Sabha?", listOf("Third Schedule", "Fourth Schedule", "Fifth Schedule", "Sixth Schedule"), 1, "Fourth Schedule allocates Rajya Sabha seats to States and Union Territories."),
                PastPaperQuestion(2, "The 'Basic Structure Doctrine' was propounded by the Supreme Court in which landmark case?", listOf("Golaknath Case (1967)", "Kesavananda Bharati Case (1973)", "Minerva Mills Case (1980)", "Maneka Gandhi Case (1978)"), 1, "A 13-judge bench in Kesavananda Bharati (1973) held Parliament cannot alter the Constitution's basic structure."),
                PastPaperQuestion(3, "Which river originates near Trimbakeshwar in Maharashtra and is called 'Dakshin Ganga'?", listOf("Krishna", "Godavari", "Kaveri", "Mahanadi"), 1, "Godavari is the longest peninsular river (~1,465 km), originating in Nashik district."),
                PastPaperQuestion(4, "The 'Due Process of Law' interpretation entered Article 21 jurisprudence through:", listOf("A.K. Gopalan Case", "Maneka Gandhi Case", "S.R. Bommai Case", "ADM Jabalpur Case"), 1, "Maneka Gandhi (1978) ruled that law depriving life/liberty must be fair, just, and reasonable."),
                PastPaperQuestion(5, "Which Harappan site is famous for an ancient brick dockyard?", listOf("Kalibangan", "Lothal", "Rakhigarhi", "Banawali"), 1, "Lothal (Gujarat) had a tidal dockyard connected to the Sabarmati/Bhogavo channel."),
                PastPaperQuestion(6, "Which Constitutional Amendment gave constitutional status to Panchayati Raj Institutions?", listOf("42nd Amendment", "52nd Amendment", "73rd Amendment", "74th Amendment"), 2, "The 73rd Amendment Act (1992) added Part IX and the Eleventh Schedule for Panchayats."),
                PastPaperQuestion(7, "Under which Article can the President of India promulgate an ordinance?", listOf("Article 110", "Article 123", "Article 143", "Article 213"), 1, "Article 123 empowers the President; Article 213 empowers State Governors."),
                PastPaperQuestion(8, "Which strait separates India from Sri Lanka?", listOf("Strait of Malacca", "Palk Strait", "Strait of Hormuz", "Ten Degree Channel"), 1, "Palk Strait and Gulf of Mannar lie between Tamil Nadu (India) and Sri Lanka.")
            )
        ),
        PastQuestionPaper(
            id = "ssc_cgl_pyq",
            examName = "SSC CGL Tier-I Practice PYQ Set",
            year = "2023–2024",
            scope = "National",
            subject = "GK, Quant & English",
            positiveMarks = 2f,
            negativeMarks = 0.5f,
            questions = listOf(
                PastPaperQuestion(1, "If x + 1/x = 5, what is the value of x² + 1/x²?", listOf("21", "23", "25", "27"), 1, "Using (x + 1/x)² = x² + 1/x² + 2 ⇒ 25 − 2 = 23."),
                PastPaperQuestion(2, "What is the chemical formula of Baking Soda?", listOf("Na₂CO₃", "NaHCO₃", "CaOCl₂", "NaOH"), 1, "Sodium bicarbonate (NaHCO₃) is baking soda; Na₂CO₃·10H₂O is washing soda."),
                PastPaperQuestion(3, "Who wrote the treatise 'Arthashastra'?", listOf("Megasthenes", "Kautilya (Chanakya)", "Kalhana", "Banabhatta"), 1, "Kautilya authored Arthashastra on statecraft and economics during the Mauryan period."),
                PastPaperQuestion(4, "A train 150 m long passes a pole in 15 seconds. What is its speed in km/h?", listOf("24 km/h", "36 km/h", "45 km/h", "54 km/h"), 1, "Speed = 150/15 = 10 m/s = 10 × (18/5) = 36 km/h."),
                PastPaperQuestion(5, "Select the one-word substitution: 'A remedy for all diseases'.", listOf("Altruist", "Panacea", "Ephemeral", "Ubiquitous"), 1, "Panacea means universal cure; Altruist helps mankind; Ephemeral means short-lived."),
                PastPaperQuestion(6, "Which Constitutional Amendment is known as the 'Mini-Constitution'?", listOf("24th", "42nd", "44th", "86th"), 1, "42nd Amendment (1976) added Socialist, Secular, Integrity, and Fundamental Duties."),
                PastPaperQuestion(7, "Find the angle between clock hands at 3:30.", listOf("60°", "75°", "90°", "105°"), 1, "θ = |30H − 5.5M| = |30×3 − 5.5×30| = |90 − 165| = 75°."),
                PastPaperQuestion(8, "Which vitamin deficiency causes Scurvy?", listOf("Vitamin A", "Vitamin B1", "Vitamin C", "Vitamin D"), 2, "Ascorbic acid (Vitamin C) deficiency causes scurvy (bleeding gums).")
            )
        ),
        PastQuestionPaper(
            id = "ibps_banking_pyq",
            examName = "IBPS PO / SBI Clerk Archive Set",
            year = "2022–2024",
            scope = "National",
            subject = "Banking, Economy & Quant",
            positiveMarks = 1f,
            negativeMarks = 0.25f,
            questions = listOf(
                PastPaperQuestion(1, "When was NABARD established on the recommendation of the B. Sivaraman Committee?", listOf("1975", "1982", "1988", "1992"), 1, "NABARD was set up on 12 July 1982 for rural credit and agricultural refinance."),
                PastPaperQuestion(2, "What is the rate at which RBI lends short-term funds to commercial banks against securities?", listOf("Reverse Repo Rate", "Repo Rate", "CRR", "SLR"), 1, "Repo Rate is RBI's primary policy lending rate under the Monetary Policy Committee."),
                PastPaperQuestion(3, "Which body regulates insurance companies in India?", listOf("SEBI", "IRDAI", "PFRDA", "NABARD"), 1, "IRDAI (headquartered in Hyderabad) regulates insurance; SEBI regulates stock markets."),
                PastPaperQuestion(4, "A sum earns CI − SI = ₹16 at 8% p.a. in 2 years. What is the principal?", listOf("₹2,000", "₹2,500", "₹3,200", "₹4,000"), 1, "2-year CI − SI = P(R/100)² ⇒ 16 = P × 64/10000 ⇒ P = ₹2,500."),
                PastPaperQuestion(5, "What is the Priority Sector Lending (PSL) target for domestic commercial banks in India?", listOf("25% of ANBC", "33% of ANBC", "40% of ANBC", "50% of ANBC"), 2, "40% of Adjusted Net Bank Credit (including 18% agriculture)."),
                PastPaperQuestion(6, "Which Constitutional Amendment introduced the Goods and Services Tax (GST)?", listOf("99th", "100th", "101st", "103rd"), 2, "The 101st Constitutional Amendment Act (2016) introduced GST across India (effective 1 July 2017).")
            )
        ),
        PastQuestionPaper(
            id = "rrb_ntpc_pyq",
            examName = "RRB NTPC CBT-I Question Bank",
            year = "2021–2024",
            scope = "National",
            subject = "Science, Space & Static GK",
            positiveMarks = 1f,
            negativeMarks = 0.33f,
            questions = listOf(
                PastPaperQuestion(1, "India's first solar observatory mission Aditya-L1 is placed at which point?", listOf("Geostationary Orbit", "Lagrange Point L1", "Polar Sun-Synchronous Orbit", "Lunar Orbit"), 1, "L1 sits about 1.5 million km from Earth along the Sun-Earth line."),
                PastPaperQuestion(2, "Which non-metal is liquid at room temperature?", listOf("Mercury", "Bromine", "Gallium", "Iodine"), 1, "Bromine (Br) is the liquid non-metal; Mercury (Hg) is the liquid metal."),
                PastPaperQuestion(3, "Which is the longest dam in India?", listOf("Tehri Dam", "Hirakud Dam", "Bhakra Nangal Dam", "Sardar Sarovar Dam"), 1, "Hirakud Dam across the Mahanadi river in Odisha is the longest dam (~25.8 km)."),
                PastPaperQuestion(4, "National Science Day is celebrated in India on 28 February to mark:", listOf("Launch of Aryabhata", "Discovery of the Raman Effect", "C.V. Raman's Birthday", "ISRO Foundation"), 1, "Sir C.V. Raman announced the Raman Effect on 28 February 1928 (Nobel 1930)."),
                PastPaperQuestion(5, "What is the SI unit of electric power?", listOf("Joule", "Watt", "Coulomb", "Ohm"), 1, "Power = Work/Time = Joule/Second = Watt (W)."),
                PastPaperQuestion(6, "Which lake in Manipur hosts the world's only floating national park?", listOf("Chilika Lake", "Wular Lake", "Loktak Lake", "Lonar Lake"), 2, "Keibul Lamjao National Park floats on phumdis in Loktak Lake.")
            )
        ),
        PastQuestionPaper(
            id = "nda_cds_pyq",
            examName = "NDA / CDS Defence Archive",
            year = "2022–2024",
            scope = "National",
            subject = "Defence, History & Physics",
            positiveMarks = 2.5f,
            negativeMarks = 0.83f,
            questions = listOf(
                PastPaperQuestion(1, "Which missile under India's IGMDP is an anti-tank guided missile?", listOf("Prithvi", "Akash", "Nag", "Agni"), 2, "Nag is anti-tank; Prithvi is surface-to-surface; Akash is surface-to-air."),
                PastPaperQuestion(2, "Optical fibres work on the principle of:", listOf("Diffraction", "Total Internal Reflection", "Polarization", "Dispersion"), 1, "Light reflects repeatedly inside high-refractive-index glass core via TIR."),
                PastPaperQuestion(3, "The Quit India Resolution was passed in August 1942 at which city?", listOf("Calcutta", "Bombay (Gowalia Tank)", "Lahore", "Wardha"), 1, "Mahatma Gandhi gave the 'Do or Die' call on 8 August 1942 in Bombay."),
                PastPaperQuestion(4, "Which atmospheric layer contains the Earth's ozone shield?", listOf("Troposphere", "Stratosphere", "Mesosphere", "Thermosphere"), 1, "Ozone absorbs harmful UV-B radiation in the Stratosphere."),
                PastPaperQuestion(5, "Who was the first Governor-General of independent India?", listOf("C. Rajagopalachari", "Lord Mountbatten", "Lord Canning", "Dr. Rajendra Prasad"), 1, "Lord Mountbatten (1947–48); C. Rajagopalachari was the first Indian Governor-General.")
            )
        ),
        PastQuestionPaper(
            id = "state_psc_pyq",
            examName = "State PSC Combined Archive (UP/BR/MH/RJ/TN/WB)",
            year = "2022–2024",
            scope = "State",
            subject = "State Special & Modern History",
            positiveMarks = 1f,
            negativeMarks = 0.33f,
            questions = listOf(
                PastPaperQuestion(1, "Which movement was launched in 1930 with the Dandi Salt March?", listOf("Non-Cooperation", "Civil Disobedience", "Swadeshi", "Quit India"), 1, "Gandhiji marched from Sabarmati Ashram to Dandi (12 Mar – 6 Apr 1930)."),
                PastPaperQuestion(2, "Who is regarded as the 'Father of Local Self-Government' in India?", listOf("Lord Curzon", "Lord Ripon", "Lord Dalhousie", "Lord Cornwallis"), 1, "Lord Ripon issued the 1882 resolution on local self-government."),
                PastPaperQuestion(3, "Gir National Park in Gujarat is the only natural habitat of:", listOf("One-horned Rhino", "Asiatic Lion", "Snow Leopard", "Red Panda"), 1, "Gir forest protects India's Asiatic Lion population."),
                PastPaperQuestion(4, "Which social reformer founded the Satyashodhak Samaj (1873) in Maharashtra?", listOf("Raja Ram Mohan Roy", "Jyotirao Phule", "Dayanand Saraswati", "Vivekananda"), 1, "Mahatma Jyotirao Phule founded Satyashodhak Samaj in Pune for social equality."),
                PastPaperQuestion(5, "The Sundarbans mangrove forest lies in the delta of which rivers?", listOf("Krishna & Godavari", "Ganga, Brahmaputra & Meghna", "Narmada & Tapi", "Mahanadi & Baitarani"), 1, "Shared between West Bengal (India) and Bangladesh, UNESCO World Heritage site."),
                PastPaperQuestion(6, "Which Constitutional Schedule lists the 22 officially recognized languages?", listOf("Sixth Schedule", "Seventh Schedule", "Eighth Schedule", "Tenth Schedule"), 2, "Eighth Schedule covers 22 languages; Tenth Schedule is Anti-Defection Law.")
            )
        ),
        PastQuestionPaper(
            id = "ctet_pedagogy_pyq",
            examName = "CTET / State TET Pedagogy Set",
            year = "2022–2024",
            scope = "National",
            subject = "Pedagogy & NEP 2020",
            positiveMarks = 1f,
            negativeMarks = 0f,
            questions = listOf(
                PastPaperQuestion(1, "Who proposed the concept of 'Zone of Proximal Development (ZPD)'?", listOf("Jean Piaget", "Lev Vygotsky", "B.F. Skinner", "Lawrence Kohlberg"), 1, "Vygotsky's sociocultural theory defines ZPD and temporary 'scaffolding'."),
                PastPaperQuestion(2, "Under NEP 2020, the school curricular structure changed from 10+2 to:", listOf("5+3+3+4", "6+3+3+2", "4+4+4+3", "5+2+3+4"), 0, "Foundational (5) + Preparatory (3) + Middle (3) + Secondary (4)."),
                PastPaperQuestion(3, "A child having persistent difficulty with reading and spelling words likely shows signs of:", listOf("Dyscalculia", "Dyslexia", "Dysgraphia", "Aphasia"), 1, "Dyslexia affects reading; Dyscalculia affects math; Dysgraphia affects writing."),
                PastPaperQuestion(4, "Assessment conducted continuously during instruction to improve learning is called:", listOf("Summative", "Formative", "Diagnostic", "Norm-referenced"), 1, "Formative assessment is 'assessment FOR learning' using timely feedback.")
            )
        ),
        PastQuestionPaper(
            id = "neet_bio_pyq",
            examName = "NEET / Science Foundation Archive",
            year = "2022–2024",
            scope = "National",
            subject = "Biology, Physics & Chemistry",
            positiveMarks = 4f,
            negativeMarks = 1f,
            questions = listOf(
                PastPaperQuestion(1, "Which stage of aerobic cellular respiration produces the maximum ATP?", listOf("Glycolysis", "Krebs Cycle", "Oxidative Phosphorylation", "Fermentation"), 2, "Electron transport chain + chemiosmosis produces ~28–34 ATP."),
                PastPaperQuestion(2, "The normal pH of human arterial blood is approximately:", listOf("6.4", "7.0", "7.4", "8.2"), 2, "Blood is slightly alkaline around pH 7.35–7.45."),
                PastPaperQuestion(3, "Escape velocity from Earth's surface is approximately:", listOf("7.9 km/s", "9.8 km/s", "11.2 km/s", "15.0 km/s"), 2, "vₑ = √(2gR) ≈ 11.2 km/s."),
                PastPaperQuestion(4, "Which alloy is made of Copper (Cu) and Zinc (Zn)?", listOf("Bronze", "Brass", "Solder", "Duralumin"), 1, "Brass = Cu + Zn; Bronze = Cu + Sn; Solder = Pb + Sn."),
                PastPaperQuestion(5, "Aqua Regia is a freshly prepared mixture of concentrated HCl and HNO₃ in the ratio:", listOf("1 : 3", "3 : 1", "2 : 1", "1 : 1"), 1, "3 parts HCl to 1 part HNO₃ dissolves noble metals like gold and platinum.")
            )
        )
    ) + ExtraPastPapersCatalog.papers + RssbRajasthanCatalog.papers + BasicComputerInstructorCatalog.papers + RrbNtpcCetGradCatalog.papers + AdvancedStudyPacksCatalog.papers + listOf(RssbCet12PdfCatalog.asPastPaper, RssbCetGradPdfCatalog.asPastPaper)
}
