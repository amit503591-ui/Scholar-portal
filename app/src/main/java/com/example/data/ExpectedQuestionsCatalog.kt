package com.example.data

data class ExpectedQuestionItem(
    val number: Int,
    val topicTag: String,
    val priority: String, // "VERY HIGH", "HIGH", "TRENDING"
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class ExpectedExamSet(
    val id: String,
    val examName: String,
    val category: String, // "RSSB Rajasthan", "State PSC", "National"
    val targetCycle: String,
    val positiveMarks: Float,
    val negativeMarks: Float,
    val trendSummary: String,
    val highYieldTopics: List<String>,
    val questions: List<ExpectedQuestionItem>
) {
    fun toPastQuestionPaper(): PastQuestionPaper = PastQuestionPaper(
        id = id,
        examName = "$examName — Expected Next Paper",
        year = targetCycle,
        scope = if (category == "National") "National" else "State",
        subject = highYieldTopics.take(2).joinToString(" • "),
        positiveMarks = positiveMarks,
        negativeMarks = negativeMarks,
        questions = questions.map {
            PastPaperQuestion(
                number = it.number,
                question = it.question,
                options = it.options,
                correctIndex = it.correctIndex,
                explanation = "[${it.topicTag} • ${it.priority}] ${it.explanation}"
            )
        }
    )
}

object ExpectedQuestionsCatalog {
    val categories = listOf("All", "RSSB Rajasthan", "State PSC", "National")

    val sets: List<ExpectedExamSet> = listOf(
        ExpectedExamSet(
            id = "exp_rssb_patwari_vdo",
            examName = "RSSB Patwari & VDO",
            category = "RSSB Rajasthan",
            targetCycle = "Next Paper 2025–26",
            positiveMarks = 2f,
            negativeMarks = 0.66f,
            trendSummary = "Heavy emphasis on Rajasthan Integration stages, water conservation/canals, 5th tiger reserve, and MS Excel/Networking.",
            highYieldTopics = listOf("Rajasthan Integration", "Rivers & Canals", "Tiger Reserves", "MS Excel & Cyber", "Hindi Sandhi/Samas"),
            questions = listOf(
                ExpectedQuestionItem(1, "Rajasthan History", "VERY HIGH", "In which stage of Rajasthan's integration was the 'Matsya Union' (18 March 1948) formed?", listOf("Stage I", "Stage II", "Stage III", "Stage IV"), 0, "Stage I merged Alwar, Bharatpur, Dholpur & Karauli into Matsya Union with K.M. Munshi suggesting the name."),
                ExpectedQuestionItem(2, "Rajasthan Geography", "VERY HIGH", "The Indira Gandhi Nahar Pariyojana (IGNP) draws water from the confluence of Satluj and Beas at which barrage?", listOf("Kota Barrage", "Harike Barrage", "Bhakra Dam", "Nangal Dam"), 1, "Harike Barrage (Punjab) feeds the IGNP feeder canal into Rajasthan's western arid districts."),
                ExpectedQuestionItem(3, "Wildlife & Ecology", "TRENDING", "Which tiger reserve was notified as the 4th Tiger Reserve of Rajasthan in 2022?", listOf("Sariska", "Mukundra Hills", "Ramgarh Vishdhari", "Dholpur–Karauli"), 2, "Ramgarh Vishdhari (Bundi) was Rajasthan's 4th tiger reserve (2022), followed by Dholpur–Karauli as the 5th (2023)."),
                ExpectedQuestionItem(4, "Rajasthan Art", "HIGH", "Abhaneri's famous geometric stepwell 'Chand Baori' is located in which district of Rajasthan?", listOf("Sikar", "Dausa", "Alwar", "Bundi"), 1, "Chand Baori (Dausa) is one of India's deepest and largest stepwells, built around the 9th century."),
                ExpectedQuestionItem(5, "Computer", "VERY HIGH", "In MS Excel, which function searches a value in the first column of a table and returns a corresponding value from another column?", listOf("=SUMIF()", "=VLOOKUP()", "=CONCAT()", "=COUNT()"), 1, "VLOOKUP stands for Vertical Lookup; a staple question in RSSB Patwari, VDO & CET papers."),
                ExpectedQuestionItem(6, "Hindi Grammar", "HIGH", "Select the correct Samas in the Hindi compound word 'त्रिभुज':", listOf("Dvandva Samas", "Dvigu Samas", "Avyayibhav Samas", "Karmadharaya Samas"), 1, "A compound whose first member is a numeral (त्रि = three) forming a group is Dvigu Samas.")
            )
        ),
        ExpectedExamSet(
            id = "exp_rssb_cet",
            examName = "RSSB CET (Grad & 12th Level)",
            category = "RSSB Rajasthan",
            targetCycle = "Next Paper 2025–26",
            positiveMarks = 2f,
            negativeMarks = 0f,
            trendSummary = "Balanced mix of Rajasthan polity, folk heritage, renewable energy, everyday science, and Hindi-English basics.",
            highYieldTopics = listOf("State Polity", "Solar & Wind Energy", "Folk Dances & Fairs", "Everyday Science", "Hindi Shuddhi"),
            questions = listOf(
                ExpectedQuestionItem(1, "Rajasthan Polity", "VERY HIGH", "Who was appointed as the first Governor of Rajasthan upon the state's reorganization on 1 November 1956?", listOf("Sawai Man Singh II", "Gurmukh Nihal Singh", "Sampurnanand", "Hukum Singh"), 1, "Gurmukh Nihal Singh became the first Governor after the Rajpramukh office was abolished in 1956."),
                ExpectedQuestionItem(2, "Rajasthan Economy", "TRENDING", "The Rawatbhata Atomic Power Station in Rajasthan is located along which river?", listOf("Luni", "Chambal", "Banas", "Mahi"), 1, "Rawatbhata (Chittorgarh) draws cooling water from the Rana Pratap Sagar reservoir on the Chambal River."),
                ExpectedQuestionItem(3, "Folk Heritage", "HIGH", "'Terah Tali', performed using thirteen small brass cymbals (manjeeras), is associated with which community?", listOf("Kalbelia", "Kamad", "Bhil", "Garasia"), 1, "Women of the Kamad community perform Terah Tali in honour of folk deity Ramdevji."),
                ExpectedQuestionItem(4, "Rajasthan History", "HIGH", "Which copper-age archaeological site on the Kantli river is known as the 'Mother of Copper Civilizations'?", listOf("Kalibangan", "Ahar", "Ganeshwar", "Bairat"), 2, "Ganeshwar (Neem Ka Thana/Sikar belt) supplied copper tools to Harappan cities."),
                ExpectedQuestionItem(5, "General Science", "HIGH", "Which vitamin deficiency causes Rickets in children?", listOf("Vitamin A", "Vitamin B1", "Vitamin C", "Vitamin D"), 3, "Vitamin D (calciferol) aids calcium absorption; its deficiency weakens bones in children."),
                ExpectedQuestionItem(6, "Rajasthan Geography", "VERY HIGH", "Which salt lake in Barmer/Balotra district produces salt with the highest percentage of Sodium Chloride (NaCl)?", listOf("Sambhar", "Didwana", "Pachpadra", "Lunkaransar"), 2, "Pachpadra Lake yields salt containing nearly 98% NaCl, harvested traditionally by Kharwal workers.")
            )
        ),
        ExpectedExamSet(
            id = "exp_rssb_ldc_clerk",
            examName = "RSSB LDC / Clerk Grade-II",
            category = "RSSB Rajasthan",
            targetCycle = "Next Paper 2025–26",
            positiveMarks = 1f,
            negativeMarks = 0.33f,
            trendSummary = "High scoring potential in Hindi grammar (Sandhi/Upsarg/Shabd-Yugm), Rajasthan GI crafts, and fundamental computer concepts.",
            highYieldTopics = listOf("GI Crafts & Paintings", "Hindi Sandhi/Pratyay", "English Grammar", "Office & Networking", "Modern Rajasthan"),
            questions = listOf(
                ExpectedQuestionItem(1, "Handicrafts", "VERY HIGH", "Kripal Singh Shekhawat earned the Padma Shri for reviving which iconic craft of Jaipur?", listOf("Thewa Art", "Blue Pottery", "Usta Art", "Molela Clay"), 1, "Jaipur Blue Pottery uses quartz powder, glass, and multani mitti rather than regular clay."),
                ExpectedQuestionItem(2, "Hindi Grammar", "VERY HIGH", "Which Sandhi is formed in 'निः + बल = निर्बल'?", listOf("Swar Sandhi", "Vyanjan Sandhi", "Visarg Sandhi", "Dirgha Sandhi"), 2, "Change of Visarg (ः) into 'र्' before a voiced consonant makes it Visarg Sandhi."),
                ExpectedQuestionItem(3, "Rajasthan History", "HIGH", "Which British military cantonment in Rajasthan witnessed the first outbreak of the 1857 Revolt on 28 May 1857?", listOf("Erinpura", "Neemuch", "Nasirabad", "Deoli"), 2, "The 15th Bengal Native Infantry revolted first at Nasirabad (Ajmer) on 28 May 1857."),
                ExpectedQuestionItem(4, "Computer", "HIGH", "How many bits long is a standard IPv4 address compared to an IPv6 address?", listOf("16 vs 64 bits", "32 vs 128 bits", "64 vs 256 bits", "32 vs 64 bits"), 1, "IPv4 uses 32-bit addresses (4 octets), while IPv6 uses 128-bit hexadecimal addresses."),
                ExpectedQuestionItem(5, "Rajasthan Economy", "HIGH", "Sojat (Pali district), which received a GI tag, is world-famous for cultivating:", listOf("Isabgol", "Mehendi (Henna)", "Rose", "Coriander"), 1, "Sojat Mehendi earned a Geographical Indication tag in 2021 for high lawsone dye content."),
                ExpectedQuestionItem(6, "English Grammar", "HIGH", "Choose the correct preposition: 'Neither the officer nor the clerks ___ present at the meeting.'", listOf("was", "were", "is", "has"), 1, "With 'neither...nor', the verb agrees with the nearest subject ('clerks' → plural 'were').")
            )
        ),
        ExpectedExamSet(
            id = "exp_rssb_pashu_parichar",
            examName = "RSSB Pashu Parichar (Animal Attendant)",
            category = "RSSB Rajasthan",
            targetCycle = "Next Paper 2025–26",
            positiveMarks = 1f,
            negativeMarks = 0.25f,
            trendSummary = "Part-B (Animal Husbandry) drives final selection — expect heavy focus on Rajasthan breeds, viral/bacterial diseases, and state fairs.",
            highYieldTopics = listOf("Livestock Breeds", "Animal Diseases", "Camel & Sheep Centres", "Rajasthan Cattle Fairs", "Wildlife Symbols"),
            questions = listOf(
                ExpectedQuestionItem(1, "Animal Husbandry", "VERY HIGH", "Which buffalo breed is world-renowned for highest milk yield and jet-black curled horns?", listOf("Surti", "Murrah", "Bhadawari", "Nili-Ravi"), 1, "Murrah is India's premier dairy buffalo breed with high fat percentage and spiral horns."),
                ExpectedQuestionItem(2, "Animal Husbandry", "TRENDING", "Lumpy Skin Disease (LSD) that severely impacted cattle in Rajasthan is caused by a:", listOf("Fungus", "Capripox Virus", "Bacterium", "Tapeworm"), 1, "LSD is a vector-borne viral disease caused by the Lumpy Skin Disease Virus (genus Capripoxvirus)."),
                ExpectedQuestionItem(3, "Animal Husbandry", "VERY HIGH", "Which goat breed of Rajasthan is widely reared for both milk and meat in southern districts?", listOf("Sirohi", "Jaisalmeri", "Chokla", "Sonadi"), 0, "Sirohi is the signature dual-purpose goat breed of southern and central Rajasthan."),
                ExpectedQuestionItem(4, "Rajasthan Heritage", "HIGH", "The famous 'Karni Mata Temple' (known for sacred rats / Kabas) is situated at:", listOf("Pushkar", "Deshnoke (Bikaner)", "Kolayat", "Merta"), 1, "Deshnoke in Bikaner district hosts the revered shrine of Karni Mata."),
                ExpectedQuestionItem(5, "Rajasthan Symbols", "HIGH", "Which tree is officially designated as the State Tree of Rajasthan?", listOf("Neem", "Babul", "Khejri (Prosopis cineraria)", "Rohida"), 2, "Khejri is the State Tree (declared 1983); Rohida is the State Flower."),
                ExpectedQuestionItem(6, "Animal Husbandry", "HIGH", "Which cattle breed of Rajasthan is prized for sturdy draught/ploughing strength?", listOf("Nagauri", "Gir", "Rathi", "Sahiwal"), 0, "Nagauri bullocks are celebrated for speed and endurance in agricultural work.")
            )
        ),
        ExpectedExamSet(
            id = "exp_rssb_jr_acc_reet",
            examName = "RSSB Jr. Accountant & REET (3rd Grade)",
            category = "RSSB Rajasthan",
            targetCycle = "Next Paper 2025–26",
            positiveMarks = 2f,
            negativeMarks = 0.66f,
            trendSummary = "High probability of questions on Rajasthan Economic Review bodies (RIICO/RFC), Bhakti saints, NEP 2020, and Right to Education.",
            highYieldTopics = listOf("RIICO & State Bodies", "Minerals & Energy", "Saints & Literature", "NEP 2020 & RTE", "Pedagogy Theories"),
            questions = listOf(
                ExpectedQuestionItem(1, "Rajasthan Economy", "VERY HIGH", "Which apex state agency develops industrial estates and infrastructure across Rajasthan?", listOf("RHB", "RIICO", "RAJFED", "RFC"), 1, "Rajasthan State Industrial Development and Investment Corporation (RIICO) plans and manages industrial areas."),
                ExpectedQuestionItem(2, "Bhakti Saints", "HIGH", "Sant Jambhoji founded the Bishnoi sect around how many core ecological and moral rules?", listOf("18", "24", "29", "36"), 2, "Bishnoi literally means 'twenty-nine' (Bis + Noi), emphasizing tree and wildlife conservation."),
                ExpectedQuestionItem(3, "Pedagogy", "VERY HIGH", "According to Jean Piaget, children develop logical thinking about concrete objects during which stage?", listOf("Sensorimotor (0–2 yrs)", "Preoperational (2–7 yrs)", "Concrete Operational (7–11 yrs)", "Formal Operational (11+ yrs)"), 2, "Concrete Operational stage introduces conservation, reversibility, and logical categorization."),
                ExpectedQuestionItem(4, "Education Policy", "TRENDING", "The RTE Act 2009 guarantees free and compulsory elementary education for children aged:", listOf("3–12 years", "6–14 years", "5–16 years", "6–18 years"), 1, "Backed by Article 21A (86th Constitutional Amendment Act, 2002)."),
                ExpectedQuestionItem(5, "Rajasthan Minerals", "HIGH", "The famous Zawar mines near Udaipur are historically known for producing:", listOf("Coal & Lignite", "Lead, Zinc & Silver", "Bauxite", "Gold"), 1, "Zawar is one of the world's oldest zinc-smelting complexes, rich in lead-zinc-silver ores."),
                ExpectedQuestionItem(6, "Rajasthan Polity", "HIGH", "Which city houses the principal seat of the Rajasthan High Court?", listOf("Jaipur", "Jodhpur", "Udaipur", "Ajmer"), 1, "The principal seat is at Jodhpur, with a permanent bench operating at Jaipur.")
            )
        ),
        ExpectedExamSet(
            id = "exp_rpsc_ras_psc",
            examName = "RPSC RAS & State PSC Prelims",
            category = "State PSC",
            targetCycle = "Next Paper 2025–26",
            positiveMarks = 1.33f,
            negativeMarks = 0.44f,
            trendSummary = "Statement-based questions on Constitutional bodies, Supreme Court landmark rulings, Rajasthan Praja Mandals, and Ramsar sites.",
            highYieldTopics = listOf("Constitutional Bodies", "SC Landmark Cases", "Ramsar Wetlands", "Praja Mandals", "Fiscal Indicators"),
            questions = listOf(
                ExpectedQuestionItem(1, "Polity", "VERY HIGH", "Which Article establishes the Finance Commission every five years to recommend tax devolution?", listOf("Article 265", "Article 275", "Article 280", "Article 300A"), 2, "Article 280 mandates the President to constitute the Finance Commission."),
                ExpectedQuestionItem(2, "Polity", "VERY HIGH", "In which landmark case did the Supreme Court recognize the Right to Privacy as a Fundamental Right under Article 21?", listOf("Maneka Gandhi (1978)", "S.R. Bommai (1994)", "K.S. Puttaswamy (2017)", "Indra Sawhney (1992)"), 2, "A 9-judge bench unanimously upheld privacy under Art. 21 in Puttaswamy v. Union of India."),
                ExpectedQuestionItem(3, "Modern Rajasthan", "HIGH", "Who founded the Bikaner Praja Mandal in Kolkata in 1936?", listOf("Jai Narayan Vyas", "Magharam Vaidya", "Jamnalal Bajaj", "Manikya Lal Verma"), 1, "Magharam Vaidya founded the Bikaner Praja Mandal outside the princely state in Kolkata."),
                ExpectedQuestionItem(4, "Environment", "HIGH", "Which two wetlands in Rajasthan are currently designated as Ramsar Sites of International Importance?", listOf("Pichola & Pushkar", "Keoladeo Ghana & Sambhar", "Jaisamand & Rajsamand", "Nakki & Fateh Sagar"), 1, "Keoladeo Ghana (1981) and Sambhar Lake (1990) are Rajasthan's two Ramsar wetlands."),
                ExpectedQuestionItem(5, "Economy", "HIGH", "Fiscal Deficit minus Interest Payments equals:", listOf("Revenue Deficit", "Primary Deficit", "Budget Deficit", "Monetized Deficit"), 1, "Primary Deficit reflects current-year borrowing requirement excluding past debt interest."),
                ExpectedQuestionItem(6, "History", "HIGH", "Who established the 'Satyashodhak Samaj' in Pune (1873) for social equality?", listOf("Raja Ram Mohan Roy", "Swami Dayanand Saraswati", "Jyotirao Phule", "Sir Syed Ahmad Khan"), 2, "Mahatma Jyotirao Phule authored 'Gulamgiri' and championed education for marginalized communities.")
            )
        ),
        ExpectedExamSet(
            id = "exp_ssc_cgl_chsl",
            examName = "SSC CGL / CHSL Tier-I",
            category = "National",
            targetCycle = "Next Paper 2025–26",
            positiveMarks = 2f,
            negativeMarks = 0.5f,
            trendSummary = "Repeat-pattern static GK (Writs, Governors-General, SI Units, Space Day), quick arithmetic ratios, and high-frequency vocab.",
            highYieldTopics = listOf("Writs & Articles", "Viceroys & Reforms", "Space & Physics", "Profit/Ratio Speed", "Idioms & Synonyms"),
            questions = listOf(
                ExpectedQuestionItem(1, "Polity", "VERY HIGH", "Which writ is issued to challenge the legality of a person holding a public office?", listOf("Habeas Corpus", "Mandamus", "Quo Warranto", "Prohibition"), 2, "Quo Warranto literally asks 'by what authority' a person occupies a public office."),
                ExpectedQuestionItem(2, "Space & GK", "TRENDING", "India celebrates 'National Space Day' on 23 August to mark which ISRO milestone?", listOf("Aryabhata launch", "Chandrayaan-1 launch", "Chandrayaan-3 South Pole landing", "Aditya-L1 arrival"), 2, "Vikram lander touched down near the Moon's South Pole on 23 August 2023."),
                ExpectedQuestionItem(3, "Modern History", "HIGH", "Which Governor-General introduced the 'Doctrine of Lapse' and India's first railway line (1853)?", listOf("Lord Cornwallis", "Lord William Bentinck", "Lord Dalhousie", "Lord Canning"), 2, "Lord Dalhousie (1848–56) oversaw railways, telegraph, postal reforms, and Doctrine of Lapse."),
                ExpectedQuestionItem(4, "Physics", "HIGH", "Which mirror is universally preferred as a rear-view mirror in vehicles?", listOf("Plane mirror", "Concave mirror", "Convex mirror", "Cylindrical mirror"), 2, "Convex mirrors always form erect, diminished images providing a wider field of view."),
                ExpectedQuestionItem(5, "Quant", "VERY HIGH", "If Selling Price is 125% of Cost Price, what is the profit percentage?", listOf("20%", "25%", "30%", "35%"), 1, "Profit = (125 − 100)/100 × 100 = 25%."),
                ExpectedQuestionItem(6, "English", "HIGH", "Select the one-word substitution for 'a remedy for all diseases':", listOf("Ubiquitous", "Panacea", "Ephemeral", "Altruist"), 1, "Panacea denotes a universal cure or solution for all problems.")
            )
        ),
        ExpectedExamSet(
            id = "exp_rrb_ibps_combo",
            examName = "RRB NTPC / ALP & IBPS Banking",
            category = "National",
            targetCycle = "Next Paper 2025–26",
            positiveMarks = 1f,
            negativeMarks = 0.33f,
            trendSummary = "High emphasis on RBI monetary tools (MPC/CRR/SLR), OSI/network ports, biology systems, and core SI units.",
            highYieldTopics = listOf("RBI & Monetary Policy", "Human Biology", "Physics SI Units", "Networking & Ports", "Indian Geography"),
            questions = listOf(
                ExpectedQuestionItem(1, "Banking", "VERY HIGH", "What is the official CPI inflation target range set for the RBI's Monetary Policy Committee (MPC)?", listOf("2% ± 1%", "4% ± 2%", "5% ± 2%", "6% ± 1%"), 1, "Flexible inflation targeting sets 4% with a tolerance band of 2% to 6%."),
                ExpectedQuestionItem(2, "Banking", "HIGH", "The share of NDTL that commercial banks must park in cash with the RBI (earning no interest) is:", listOf("SLR", "CRR", "Repo Rate", "Bank Rate"), 1, "Cash Reserve Ratio (CRR) is held with RBI; SLR is kept in liquid assets by the bank itself."),
                ExpectedQuestionItem(3, "Computer & IT", "VERY HIGH", "Which default TCP port is used by HTTPS for encrypted web browsing?", listOf("Port 21", "Port 25", "Port 80", "Port 443"), 3, "HTTPS runs over port 443 (TLS/SSL); HTTP uses 80, FTP uses 21, SMTP uses 25."),
                ExpectedQuestionItem(4, "Biology", "HIGH", "Which blood group is universally known as the 'Universal Donor'?", listOf("AB positive", "AB negative", "O positive", "O negative"), 3, "O-negative lacks A, B, and Rh antigens, making it compatible in emergency transfusions."),
                ExpectedQuestionItem(5, "Physics", "HIGH", "What is the SI unit of Magnetic Flux?", listOf("Tesla", "Weber", "Ohm", "Pascal"), 1, "Weber (Wb) is the SI unit of magnetic flux; Tesla measures magnetic flux density."),
                ExpectedQuestionItem(6, "Static GK", "HIGH", "Which Indian institution regulates pension funds including the National Pension System (NPS)?", listOf("IRDAI", "SEBI", "PFRDA", "NABARD"), 2, "PFRDA regulates pensions; SEBI regulates capital markets; IRDAI regulates insurance.")
            )
        )
    ) + BasicComputerInstructorCatalog.expectedSets + RrbNtpcCetGradCatalog.expectedSets + AdvancedStudyPacksCatalog.expectedSets + listOf(RssbCet12PdfCatalog.asExpectedExamSet, RssbCetGradPdfCatalog.asExpectedExamSet)
}
