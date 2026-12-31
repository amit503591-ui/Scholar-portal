package com.example.data

enum class StudyTrack(val label: String, val badge: String) {
    ALL("All Exams", "ALL"),
    CET_RSSB("CET & RSSB", "CET"),
    RRB_NTPC("RRB NTPC", "RRB"),
    VGU_PGDCA("VGU PGDCA", "PGDCA"),
    VMOU_BLIS("VMOU BLIS", "BLIS"),
    SSC_UPSC("SSC & UPSC", "GOVT")
}

data class StudyRecallQa(
    val qEn: String,
    val qHi: String,
    val ansEn: String,
    val ansHi: String
)

data class DetailedStudyModule(
    val id: String,
    val track: StudyTrack,
    val subject: String,
    val titleEn: String,
    val titleHi: String,
    val readTimeMin: Int,
    val weightage: String,
    val overviewEn: String,
    val overviewHi: String,
    val keyPointsEn: List<String>,
    val keyPointsHi: List<String>,
    val formulasOrTables: List<String>,
    val examTraps: List<String>,
    val recallQas: List<StudyRecallQa>
)

object DetailedExamStudyCatalog {

    val modules: List<DetailedStudyModule> = listOf(
        // === CET & RSSB ===
        DetailedStudyModule(
            id = "dsm_cet_raj_history",
            track = StudyTrack.CET_RSSB,
            subject = "Rajasthan History & Culture",
            titleEn = "Major Dynasties, Forts, Fairs & 1857 Integration",
            titleHi = "प्रमुख राजवंश, दुर्ग, मेले एवं 1857 का एकीकरण",
            readTimeMin = 12,
            weightage = "High (14–18 Marks)",
            overviewEn = "Complete revision guide covering Mewar, Marwar, Amber, Chauhan dynasties, UNESCO hill forts, folk deities, and the 7-stage Integration of Rajasthan (1948–1956).",
            overviewHi = "मेवाड़, मारवाड़, आमेर, चौहान वंश, यूनेस्को दुर्ग, लोक देवता एवं राजस्थान के 7 चरणों के एकीकरण (1948–1956) का संपूर्ण सार।",
            keyPointsEn = listOf(
                "UNESCO Hill Forts (2013, mnemonic: 'Chiku Gajar Aam'): Chittorgarh, Kumbhalgarh, Gagron, Jaisalmer, Ranthambore, Amber.",
                "Seven Stages of Integration: Matsya Sangh (18 Mar 1948) → Rajasthan Union (25 Mar 1948) → United Rajasthan (18 Apr 1948) → Greater Rajasthan (30 Mar 1949, celebrated as Rajasthan Day) → United Greater Rajasthan (15 May 1949) → Rajasthan Sangh (26 Jan 1950) → Present Rajasthan (1 Nov 1956).",
                "Battle of Haldighati (18 June 1576): Maharana Pratap vs. Man Singh I (Akbar's army). Battle of Khanwa (17 Mar 1527): Rana Sanga vs. Babur.",
                "Panch Pir of Rajasthan: Pabuji, Gogaji, Ramdevji, Harbhuji, Mehaji Mangaliya (Tejaji is a major folk deity but NOT one of the Panch Pir).",
                "Key Paintings: Bani Thani (Kishangarh school, Nihal Chand), Pichwai (Nathdwara), Phad (Shahpura, Joshi family)."
            ),
            keyPointsHi = listOf(
                "यूनेस्को पहाड़ी दुर्ग (2013, ट्रिक: 'चीकू गाजर आम'): चित्तौड़गढ़, कुंभलगढ़, गागरोन, जैसलमेर, रणथंभौर, आमेर।",
                "राजस्थान एकीकरण के 7 चरण: मत्स्य संघ (18 मार्च 1948) से प्रारंभ होकर वृहत् राजस्थान (30 मार्च 1949 — राजस्थान दिवस) तथा वर्तमान स्वरूप (1 नवंबर 1956)।",
                "हल्दीघाटी युद्ध (18 जून 1576): महाराणा प्रताप बनाम मानसिंह प्रथम। खानवा युद्ध (17 मार्च 1527): राणा सांगा बनाम बाबर।",
                "पंच पीर: पाबूजी, गोगाजी, रामदेवजी, हड़बूजी, मेहाजी मांगलिया (तेजाजी पंच पीर में शामिल नहीं हैं)।",
                "चित्रकला: बनी-ठनी (किशनगढ़, निहालचंद), पिछवाई (नाथद्वारा), फड़ चित्रण (शाहपुरा, जोशी परिवार)।"
            ),
            formulasOrTables = listOf(
                "1857 Cantonments (6): Nasirabad, Neemuch, Erinpura, Deoli, Kherwara, Beawar (Kherwara & Beawar did NOT revolt).",
                "Praja Mandal Founders: Jaipur (Karpoor Chand Patni, 1931), Mewar (Manikya Lal Verma, 1938), Marwar (Jai Narayan Vyas, 1934)."
            ),
            examTraps = listOf(
                "Tejaji is frequently asked in 'Which is NOT a Panch Pir?' — remember only 'Pa-Go-Ra-Ha-Me'.",
                "Kumbhalgarh's wall is 36 km long (often called the Great Wall of India), built by Rana Kumbha."
            ),
            recallQas = listOf(
                StudyRecallQa(
                    "On which date was the 4th stage (Greater Rajasthan) formed?",
                    "चौथा चरण (वृहत् राजस्थान) किस तिथि को बना?",
                    "30 March 1949 (Rajasthan Day).",
                    "30 मार्च 1949 (राजस्थान दिवस)।"
                ),
                StudyRecallQa(
                    "Which two 1857 military cantonments in Rajputana did not participate in the revolt?",
                    "राजपूताना की किन दो छावनियों ने 1857 के विद्रोह में भाग नहीं लिया?",
                    "Kherwara and Beawar.",
                    "खेरवाड़ा और ब्यावर।"
                )
            )
        ),
        DetailedStudyModule(
            id = "dsm_cet_raj_geo",
            track = StudyTrack.CET_RSSB,
            subject = "Rajasthan Geography & Economy",
            titleEn = "Physiographic Divisions, Rivers, Lakes & Minerals",
            titleHi = "भौतिक प्रदेश, नदियाँ, झीलें एवं प्रमुख खनिज",
            readTimeMin = 10,
            weightage = "High (15–20 Marks)",
            overviewEn = "Fast-track notes on Rajasthan's 4 physical divisions, drainage basins (Arabian Sea, Bay of Bengal, Inland), Indira Gandhi Canal, and mineral monopoly.",
            overviewHi = "राजस्थान के 4 भौतिक प्रदेश, अपवाह तंत्र (अरब सागर, बंगाल की खाड़ी, आंतरिक), इंदिरा गांधी नहर एवं खनिज एकाधिकार के नोट्स।",
            keyPointsEn = listOf(
                "4 Physiographic Divisions: Western Sandy Plains (61.11% area, 40% pop), Aravalli Range (9% area, 10% pop, highest peak Guru Shikhar 1,722 m), Eastern Plains (23% area, 39% pop), Hadoti Plateau (6.89% area, 11% pop).",
                "Chambal is the only perennial river of Rajasthan entering via Chaurasigarh (Chittorgarh). Luni is saline after Balotra.",
                "Indira Gandhi Canal (Rajasthan Canal): Originates at Harike Barrage (Punjab), lifelines Western Thar districts.",
                "Saline Lakes: Sambhar (largest inland saltwater lake in India), Didwana, Pachpadra. Freshwater: Jaisamand (Dhebar), Pichola, Rajsamand, Pushkar, Nakki.",
                "Mineral Monopoly: Wollastonite, Jasper, Lead-Zinc (Zawar mines, Udaipur), Gypsum, Rock Phosphate (Jhamarkotra)."
            ),
            keyPointsHi = listOf(
                "4 भौतिक प्रदेश: मरुस्थल (61.11% क्षेत्र, 40% जनसंख्या), अरावली (9%, गुरु शिखर 1,722 मी.), पूर्वी मैदान (23%), हाड़ौती पठार (6.89%)।",
                "चंबल राज्य की एकमात्र बारहमासी नदी है जो चौरासीगढ़ (चित्तौड़गढ़) से प्रवेश करती है। लूणी नदी बालोतरा के बाद खारी हो जाती है।",
                "इंदिरा गांधी नहर: हरिके बैराज (पंजाब) से निकलती है।",
                "खारे पानी की झीलें: सांभर, डीडवाना, पंचपदरा। मीठे पानी की झीलें: जयसमंद, पिछोला, राजसमंद, पुष्कर, नक्की।",
                "खनिज एकाधिकार: वोलेस्टोनाइट, जैस्पर, सीसा-जस्ता (जावर), जिप्सम, रॉक फॉस्फेट (झामरकोटड़ा)।"
            ),
            formulasOrTables = listOf(
                "Aravalli Peak Order (Top 4): Guru Shikhar (1722m) > Ser (1597m) > Dilwara (1442m) > Jarga (1431m).",
                "Ramsar Sites in Rajasthan: Keoladeo National Park (Bharatpur) & Sambhar Lake (Jaipur/Ajmer/Nagaur)."
            ),
            examTraps = listOf(
                "Aravalli average height is ~930 m; it runs SW to NE (Gujarat Palanpur to Delhi Raisina Hill), total 692 km (550 km in Rajasthan)."
            ),
            recallQas = listOf(
                StudyRecallQa(
                    "After which town does the Luni river turn saline?",
                    "लूणी नदी किस स्थान के बाद खारी हो जाती है?",
                    "Balotra.",
                    "बालोतरा।"
                )
            )
        ),
        DetailedStudyModule(
            id = "dsm_cet_hindi_eng",
            track = StudyTrack.CET_RSSB,
            subject = "Hindi & English Grammar",
            titleEn = "Sandhi, Samas, Tenses, Active-Passive & Narration",
            titleHi = "संधि, समास, काल, वाच्य एवं इंग्लिश ग्रामर नियम",
            readTimeMin = 11,
            weightage = "High (20–24 Marks)",
            overviewEn = "Scoring grammar rules for RSSB CET 10+2 and Graduation combining core Hindi Vyakaran with essential English transformation patterns.",
            overviewHi = "CET 10+2 एवं स्नातक स्तर के लिए हिंदी व्याकरण और इंग्लिश ग्रामर के सर्वाधिक अंक देने वाले नियम।",
            keyPointsEn = listOf(
                "Hindi Sandhi types: Swar (Dirgha, Guna, Vriddhi, Yan, Ayadi), Vyanjan, and Visarga Sandhi.",
                "Samas identification: Avyayibhav (first word indeclinable: यथाशक्ति), Tatpurush (vibhakti dropped: राजपुत्र), Karmadharaya (adjective-noun: नीलकमल), Dvigu (number: चौराहा), Dvandva (both equal: माता-पिता), Bahuvrihi (third meaning: पीताम्बर).",
                "Passive Voice golden rule: Always uses BE-form + V3 (past participle). Tense never changes, only form adapts (is/am/are/was/were/been/being + V3).",
                "Indirect Speech pronoun shift: SON rule — 1st person → Subject, 2nd person → Object, 3rd person → No change.",
                "Subject-Verb Agreement: 'Neither…nor / Either…or' agrees with the NEARER subject; 'As well as / Along with' agrees with the FIRST subject."
            ),
            keyPointsHi = listOf(
                "संधि भेद: स्वर (दीर्घ, गुण, वृद्धि, यण, अयादि), व्यंजन एवं विसर्ग संधि।",
                "समास: अव्ययीभाव (यथाशक्ति), तत्पुरुष (राजपुत्र), कर्मधारय (नीलकमल), द्विगु (चौराहा), द्वंद्व (माता-पिता), बहुव्रीहि (पीताम्बर)।",
                "Passive Voice नियम: सदैव BE-form + V3 का प्रयोग करें; काल (Tense) कभी नहीं बदलता।",
                "Narration (SON नियम): 1st person कर्ता के अनुसार, 2nd person कर्म के अनुसार, 3rd person अपरिवर्तित।",
                "Subject-Verb: 'Neither...nor' में पास वाले कर्ता के अनुसार और 'as well as' में पहले कर्ता के अनुसार क्रिया।"
            ),
            formulasOrTables = listOf(
                "Conditional Types: Zero (If+V1 → V1) | First (If+V1 → will+V1) | Second (If+V2 → would+V1) | Third (If+had+V3 → would have+V3).",
                "Time Shifts: now → then | today → that day | yesterday → the previous day | tomorrow → the next day."
            ),
            examTraps = listOf(
                "'The committee are divided' (plural when acting individually) vs 'The committee is unanimous' (singular as one body)."
            ),
            recallQas = listOf(
                StudyRecallQa(
                    "Identify the Samas in 'चौराहा' (Chauraha).",
                    "'चौराहा' में कौन सा समास है?",
                    "Dvigu Samas (first word is a numeral: चार राहों का समूह).",
                    "द्विगु समास (पहला पद संख्यावाचक)।"
                )
            )
        ),

        // === RRB NTPC ===
        DetailedStudyModule(
            id = "dsm_rrb_quant",
            track = StudyTrack.RRB_NTPC,
            subject = "Quantitative Aptitude",
            titleEn = "Arithmetic & Advance Maths Master Formula Pack",
            titleHi = "अंकगणित एवं एडवांस मैथ्स मास्टर फॉर्मूला पैक",
            readTimeMin = 12,
            weightage = "Very High (30 Marks)",
            overviewEn = "Fast shortcut formulas for RRB NTPC CBT-1 & CBT-2 covering Percentages, CI/SI, Time-Work, Speed-Distance, Mensuration, and Trigonometry.",
            overviewHi = "RRB NTPC CBT-1 और CBT-2 के लिए प्रतिशत, चक्रवृद्धि ब्याज, समय-कार्य, चाल-दूरी, क्षेत्रमिति व त्रिकोणमिति के शॉर्टकट सूत्र।",
            keyPointsEn = listOf(
                "Successive % change: a + b + (ab / 100). If price increases by r%, reduce consumption by [r / (100 + r)] × 100%.",
                "Difference between CI & SI for 2 years = P × (R / 100)². For 3 years = P(R/100)² × (300 + R)/100.",
                "Average speed for equal distances at x & y km/h = 2xy / (x + y).",
                "Trains crossing: Same direction relative speed = |S1 − S2|; Opposite direction = S1 + S2; Time = (L1 + L2) / Rel. Speed.",
                "Boat & Stream: Downstream D = B + W, Upstream U = B − W ⇒ Still water B = (D+U)/2, Stream W = (D−U)/2."
            ),
            keyPointsHi = listOf(
                "क्रमिक प्रतिशत परिवर्तन: a + b + (ab/100)। मूल्य r% बढ़े तो खपत में कमी = [r/(100+r)]×100%।",
                "2 वर्ष का CI − SI = P(R/100)²। 3 वर्ष = P(R/100)² × (300+R)/100।",
                "समान दूरी की औसत चाल = 2xy / (x + y)।",
                "ट्रेन: विपरीत दिशा में चाल = S1 + S2, समान दिशा में = |S1 − S2|।",
                "नाव और धारा: शांत जल में चाल B = (D+U)/2, धारा की चाल W = (D−U)/2।"
            ),
            formulasOrTables = listOf(
                "Trig Identities: sin²θ + cos²θ = 1 | 1 + tan²θ = sec²θ | 1 + cot²θ = cosec²θ.",
                "Mensuration: Cylinder Vol = πr²h | Cone Vol = ⅓πr²h | Sphere Vol = ⁴⁄₃πr³ | Hemisphere TSA = 3πr²."
            ),
            examTraps = listOf(
                "Convert km/h → m/s by multiplying × 5/18; convert m/s → km/h by multiplying × 18/5. Never mix meters and km/h!"
            ),
            recallQas = listOf(
                StudyRecallQa(
                    "What is the CI − SI difference for ₹10,000 at 10% p.a. for 2 years?",
                    "₹10,000 पर 10% वार्षिक दर से 2 वर्ष का CI − SI अंतर क्या होगा?",
                    "10000 × (10/100)² = ₹100.",
                    "10000 × (10/100)² = ₹100।"
                )
            )
        ),
        DetailedStudyModule(
            id = "dsm_rrb_science",
            track = StudyTrack.RRB_NTPC,
            subject = "General Science (Physics, Chem, Bio)",
            titleEn = "Laws of Motion, Periodic Table, Vitamins & Human Systems",
            titleHi = "गति के नियम, आवर्त सारणी, विटामिन एवं मानव तंत्र",
            readTimeMin = 11,
            weightage = "High (14–16 Marks)",
            overviewEn = "NCERT Class 9–10 distilled notes most frequently repeated across Railway NTPC, Group D, and ALP CBT exams.",
            overviewHi = "रेलवे NTPC, ग्रुप D व ALP परीक्षाओं में बार-बार पूछे जाने वाले NCERT कक्षा 9–10 विज्ञान के मुख्य तथ्य।",
            keyPointsEn = listOf(
                "SI Units: Force (Newton), Power (Watt), Pressure (Pascal), Electric Charge (Coulomb), Capacitance (Farad), Frequency (Hertz), Luminous Intensity (Candela).",
                "Ohms Law: V = IR. Series R = R1 + R2; Parallel 1/R = 1/R1 + 1/R2. Electrical Power P = VI = I²R = V²/R.",
                "Mirrors & Lenses: Concave mirror forms real/inverted images (except within focus — dentist/shaving mirror). Convex mirror always forms virtual/erect/diminished (rear-view mirror).",
                "Common Chemical Names: Baking Soda (NaHCO3), Washing Soda (Na2CO3·10H2O), Bleaching Powder (CaOCl2), Plaster of Paris (CaSO4·½H2O), Gypsum (CaSO4·2H2O).",
                "Deficiency Diseases: Vit A (Night blindness), B1 (Beriberi), C (Scurvy), D (Rickets), K (Delayed clotting), Iodine (Goitre), Iron (Anaemia)."
            ),
            keyPointsHi = listOf(
                "SI मात्रक: बल (न्यूटन), शक्ति (वाट), दाब (पास्कल), आवेश (कूलम्ब), आवृत्ति (हर्ट्ज़), ज्योति तीव्रता (कैण्डेला)।",
                "ओम का नियम: V = IR। श्रेणीक्रम R = R1+R2; समानांतर 1/R = 1/R1+1/R2।",
                "दर्पण: अवतल (दंत चिकित्सक/सोलर कुकर), उत्तल (वाहनों का पश्च-दृश्य दर्पण)।",
                "रासायनिक सूत्र: बेकिंग सोडा (NaHCO3), धोवन सोडा (Na2CO3·10H2O), विरंजक चूर्ण (CaOCl2), प्लास्टर ऑफ पेरिस (CaSO4·½H2O)।",
                "कमी से रोग: Vit A (रतौंधी), B1 (बेरी-बेरी), C (स्कर्वी), D (रिकेट्स), K (रक्त का थक्का न जमना), आयोडीन (घेंघा)।"
            ),
            formulasOrTables = listOf(
                "Fat-soluble vitamins: A, D, E, K ('KEDA'). Water-soluble vitamins: B-complex and C.",
                "pH Scale: Gastric juice ~1.2 | Lemon ~2.2 | Milk ~6.5 | Pure Water 7.0 | Blood ~7.4 | Baking Soda ~8.3."
            ),
            examTraps = listOf(
                "Image on human retina is REAL and INVERTED; power of lens is measured in Dioptre (D = 1/f in meters)."
            ),
            recallQas = listOf(
                StudyRecallQa(
                    "Which gas is filled inside electric bulbs and what is the filament made of?",
                    "विद्युत बल्ब में कौन सी गैस भरी जाती है और तंतु किस धातु का होता है?",
                    "Argon/Nitrogen (inert gas) and Tungsten filament.",
                    "आर्गन/नाइट्रोजन गैस तथा टंगस्टन तंतु।"
                )
            )
        ),

        // === VGU PGDCA ===
        DetailedStudyModule(
            id = "dsm_pgdca_dbms",
            track = StudyTrack.VGU_PGDCA,
            subject = "DBMS & SQL",
            titleEn = "Normalization (1NF–BCNF), ACID Transactions & SQL Joins",
            titleHi = "नॉर्मलाइज़ेशन (1NF–BCNF), ACID गुण एवं SQL Joins",
            readTimeMin = 12,
            weightage = "Core Semester Paper",
            overviewEn = "Complete VGU Online PGDCA unit notes for writing crisp long answers, SQL query syntax, and acing practical viva questions.",
            overviewHi = "VGU ऑनलाइन PGDCA सेमेस्टर परीक्षा और प्रैक्टिकल वाइवा के लिए DBMS नॉर्मलाइज़ेशन, ACID और SQL के पूर्ण नोट्स।",
            keyPointsEn = listOf(
                "1NF: Atomic (indivisible) values in every column, no repeating groups.",
                "2NF: In 1NF + No Partial Dependency (every non-prime attribute depends on the full candidate key).",
                "3NF: In 2NF + No Transitive Dependency (no non-prime attribute depends on another non-prime attribute).",
                "BCNF: Stricter 3NF — for every functional dependency X → Y, X must be a Super Key.",
                "ACID Properties: Atomicity (all or nothing), Consistency (valid state), Isolation (independent concurrency), Durability (persisted after commit)."
            ),
            keyPointsHi = listOf(
                "1NF: प्रत्येक कॉलम में अभाज्य (Atomic) मान हों।",
                "2NF: 1NF में हो और आंशिक निर्भरता (Partial Dependency) न हो।",
                "3NF: 2NF में हो और सकर्मक निर्भरता (Transitive Dependency) न हो।",
                "BCNF: प्रत्येक X → Y में X अनिवार्यतः Super Key होना चाहिए।",
                "ACID: Atomicity, Consistency, Isolation और Durability।"
            ),
            formulasOrTables = listOf(
                "SQL Sub-languages: DDL (CREATE, ALTER, DROP, TRUNCATE) | DML (SELECT, INSERT, UPDATE, DELETE) | DCL (GRANT, REVOKE) | TCL (COMMIT, ROLLBACK, SAVEPOINT).",
                "Join Order: INNER (matching) | LEFT (all left + matching right) | RIGHT (all right + matching left) | FULL OUTER (all rows)."
            ),
            examTraps = listOf(
                "DELETE is DML (supports WHERE & ROLLBACK); TRUNCATE is DDL (removes all rows fast, resets identity, cannot use WHERE)."
            ),
            recallQas = listOf(
                StudyRecallQa(
                    "Which SQL clause filters grouped aggregate results (like COUNT > 5)?",
                    "समूहबद्ध (GROUP BY) परिणामों को फ़िल्टर करने के लिए किस SQL क्लॉज़ का उपयोग होता है?",
                    "HAVING clause (WHERE filters rows before grouping).",
                    "HAVING क्लॉज़ (WHERE ग्रुपिंग से पहले काम करता है)।"
                )
            )
        ),
        DetailedStudyModule(
            id = "dsm_pgdca_os_net",
            track = StudyTrack.VGU_PGDCA,
            subject = "Operating Systems & Networks",
            titleEn = "CPU Scheduling, Deadlocks, OSI 7 Layers & TCP/UDP",
            titleHi = "CPU शेड्यूलिंग, डेडलॉक, OSI 7 लेयर एवं TCP/UDP",
            readTimeMin = 12,
            weightage = "Core Semester Paper",
            overviewEn = "Exam-ready theory notes covering FCFS/SJF/Round-Robin scheduling, Coffman deadlock conditions, OSI vs TCP/IP mapping, and port numbers.",
            overviewHi = "FCFS/SJF/Round-Robin शेड्यूलिंग, डेडलॉक की 4 शर्तें, OSI 7 लेयर मॉडल व प्रमुख पोर्ट नंबर।",
            keyPointsEn = listOf(
                "4 Necessary Deadlock Conditions (Coffman): Mutual Exclusion, Hold & Wait, No Preemption, Circular Wait. Break any one to prevent deadlock.",
                "CPU Scheduling: FCFS (convoy effect), SJF (minimum avg waiting time, risk of starvation), Round-Robin (time quantum, best for time-sharing).",
                "OSI 7 Layers (Bottom→Top, 'Please Do Not Throw Sausage Pizza Away'): Physical, Data Link, Network, Transport, Session, Presentation, Application.",
                "TCP vs UDP: TCP is connection-oriented, reliable, ordered (HTTP/FTP/SMTP). UDP is connectionless, faster, low overhead (DNS/Video Streaming/VoIP)."
            ),
            keyPointsHi = listOf(
                "डेडलॉक की 4 शर्तें: Mutual Exclusion, Hold & Wait, No Preemption, Circular Wait।",
                "CPU शेड्यूलिंग: FCFS, SJF (न्यूनतम औसत प्रतीक्षा समय), Round-Robin (टाइम क्वांटम आधारित)।",
                "OSI 7 लेयर: Physical, Data Link, Network, Transport, Session, Presentation, Application।",
                "TCP विश्वसनीय एवं कनेक्शन-उन्मुख है जबकि UDP तेज़ एवं कनेक्शन-रहित प्रोटोकॉल है।"
            ),
            formulasOrTables = listOf(
                "Key Ports: FTP 20/21 | SSH 22 | Telnet 23 | SMTP 25 | DNS 53 | HTTP 80 | POP3 110 | IMAP 143 | HTTPS 443.",
                "Memory Paging: Turnaround Time = Completion − Arrival | Waiting Time = Turnaround − Burst."
            ),
            examTraps = listOf(
                "Router operates at Layer 3 (Network, IP address); Switch operates at Layer 2 (Data Link, MAC address); Hub/Repeater at Layer 1."
            ),
            recallQas = listOf(
                StudyRecallQa(
                    "At which OSI layer does a Network Switch operate?",
                    "नेटवर्क स्विच किस OSI लेयर पर कार्य करता है?",
                    "Layer 2 — Data Link Layer (using MAC addresses).",
                    "लेयर 2 — डेटा लिंक लेयर (MAC एड्रेस के आधार पर)।"
                )
            )
        ),

        // === VMOU BLIS ===
        DetailedStudyModule(
            id = "dsm_blis_laws_cc",
            track = StudyTrack.VMOU_BLIS,
            subject = "BLIS-01/03: Laws & Classification",
            titleEn = "Five Laws, DDC 19/22 & Colon Classification (PMEST)",
            titleHi = "पाँच सूत्र, DDC 19/22 एवं कोलन वर्गीकरण (PMEST)",
            readTimeMin = 12,
            weightage = "Core TEE + Practical",
            overviewEn = "Essential VMOU Kota BLIS study guide on Dr. S.R. Ranganathan's Five Laws, Colon Classification 6th Edition facet formula, and DDC Main Classes.",
            overviewHi = "डॉ. एस.आर. रंगनाथन के पाँच सूत्र, कोलन वर्गीकरण (CC6) के PMEST सूत्र और DDC मुख्य वर्गों का पूर्ण सार।",
            keyPointsEn = listOf(
                "Five Laws of Library Science (1931): 1. Books are for use | 2. Every reader his/her book | 3. Every book its reader | 4. Save the time of the reader | 5. The library is a growing organism.",
                "Colon Classification (CC6) Fundamental Categories & Connecting Symbols: Personality [,] | Matter [;] | Energy [:] | Space [.] | Time ['] (apostrophe).",
                "APUPA Pattern: Alien → Penumbral → Umbral (core topic) → Penumbral → Alien arrangement on shelves.",
                "DDC 10 Main Classes: 000 CS/Generalities, 100 Philosophy, 200 Religion, 300 Social Sciences, 400 Language, 500 Science, 600 Technology, 700 Arts, 800 Literature, 900 History & Geography."
            ),
            keyPointsHi = listOf(
                "पुस्तकालय विज्ञान के पाँच सूत्र (1931): 1. पुस्तकें उपयोग के लिए हैं | 2. प्रत्येक पाठक को उसकी पुस्तक | 3. प्रत्येक पुस्तक को उसका पाठक | 4. पाठक का समय बचाएं | 5. पुस्तकालय एक वर्धनशील संस्था है।",
                "CC6 PMEST योजक चिह्न: व्यक्तित्व [,] | पदार्थ [;] | ऊर्जा [:] | स्थान [.] | समय [']।",
                "APUPA पैटर्न: Alien → Penumbral → Umbral → Penumbral → Alien।",
                "DDC मुख्य वर्ग: 000 सामान्य, 100 दर्शन, 200 धर्म, 300 सामाजिक विज्ञान, 400 भाषा, 500 विज्ञान, 600 प्रौद्योगिकी, 700 कला, 800 साहित्य, 900 इतिहास व भूगोल।"
            ),
            formulasOrTables = listOf(
                "Call Number = Class Number + Book Number + Collection Number.",
                "Book Number in CC6: [L][F][Y][A].[V]−[S];[C]:[Cr] (Language, Form, Year, Accession)."
            ),
            examTraps = listOf(
                "Time facet connecting symbol changed from dot (.) in earlier editions to SINGLE INVERTED COMMA (') in CC 6th Revised Edition!"
            ),
            recallQas = listOf(
                StudyRecallQa(
                    "What is the connecting symbol for Energy [E] and Time [T] in CC 6th Edition?",
                    "CC 6वें संस्करण में ऊर्जा [E] और समय [T] के योजक चिह्न क्या हैं?",
                    "Energy = Colon ( : ) and Time = Apostrophe ( ' ).",
                    "ऊर्जा = कोलन ( : ) तथा समय = अपॉस्ट्रॉफी ( ' )।"
                )
            )
        ),
        DetailedStudyModule(
            id = "dsm_blis_cat_mgmt",
            track = StudyTrack.VMOU_BLIS,
            subject = "BLIS-02/04/07: Cataloguing & IT",
            titleEn = "CCC, AACR-2R, POSDCORB, MARC-21 & KOHA",
            titleHi = "CCC, AACR-2R, POSDCORB, MARC-21 एवं KOHA",
            readTimeMin = 11,
            weightage = "Core TEE + Practical",
            overviewEn = "Quick revision guide covering CCC Main Entry sections, AACR-2R 8 areas of description, library automation standards, and POSDCORB management.",
            overviewHi = "CCC मुख्य प्रविष्टि अनुभाग, AACR-2R के 8 क्षेत्र, पुस्तकालय स्वचालन मानक व POSDCORB प्रबंधन सिद्धांत।",
            keyPointsEn = listOf(
                "CCC (Classified Catalogue Code) Main Entry has 6 sections: Leading, Heading, Title, Note, Accession Number, and Tracing (on back of card).",
                "AACR-2R ISBD 8 Areas: 1. Title & Statement of Responsibility | 2. Edition | 3. Material Specific | 4. Publication/Distribution | 5. Physical Description | 6. Series | 7. Note | 8. Standard Number (ISBN/ISSN).",
                "POSDCORB (Luther Gulick): Planning, Organising, Staffing, Directing, Coordinating, Reporting, Budgeting.",
                "Library Standards & Software: MARC-21 (bibliographic exchange), Z39.50 (information retrieval), Dublin Core (15 metadata elements), KOHA (open-source ILS), SOUL (INFLIBNET), DSpace (digital repository)."
            ),
            keyPointsHi = listOf(
                "CCC मुख्य प्रविष्टि के 6 अनुभाग: अग्र, शीर्षक, आख्या, टिप्पणी, परिग्रहण संख्या व संकेत (पीछे)।",
                "AACR-2R (ISBD) के 8 विवरण क्षेत्र एवं विराम चिह्न नियम।",
                "POSDCORB (लूथर गुलिक): नियोजन, संगठन, नियुक्ति, निर्देशन, समन्वय, प्रतिवेदन, बजट।",
                "मानक व सॉफ्टवेयर: MARC-21, Z39.50, Dublin Core (15 तत्व), KOHA (ओपन सोर्स), SOUL (INFLIBNET), DSpace।"
            ),
            formulasOrTables = listOf(
                "MARC-21 Tags: 020 ISBN | 100 Main Author | 245 Title | 260/264 Publication | 300 Physical Desc | 650 Subject.",
                "Circulation Systems: Browne Charging System (pocket + ticket) & Newark Charging System (signature)."
            ),
            examTraps = listOf(
                "Chain Procedure for deriving Subject Headings was invented by Dr. S.R. Ranganathan; Sears List & LCSH are used with AACR-2R."
            ),
            recallQas = listOf(
                StudyRecallQa(
                    "Which MARC-21 tag represents the Title Statement?",
                    "MARC-21 में Title Statement के लिए कौन सा टैग प्रयुक्त होता है?",
                    "Tag 245 (Tag 100 is Main Entry — Personal Name Author).",
                    "टैग 245 (टैग 100 मुख्य लेखक का है)।"
                )
            )
        ),

        // === SSC & UPSC ===
        DetailedStudyModule(
            id = "dsm_govt_polity",
            track = StudyTrack.SSC_UPSC,
            subject = "Indian Polity & Constitution",
            titleEn = "Articles, Amendments, Writs & Constitutional Bodies",
            titleHi = "महत्वपूर्ण अनुच्छेद, संशोधन, रिट एवं संवैधानिक निकाय",
            readTimeMin = 13,
            weightage = "Very High (All Govt Exams)",
            overviewEn = "Ultra-high-yield Indian Constitution sheet covering Fundamental Rights, DPSPs, Emergency Provisions, landmark amendments, and statutory vs. constitutional bodies.",
            overviewHi = "मौलिक अधिकार, नीति निदेशक तत्व, आपातकाल, प्रमुख संशोधन व संवैधानिक निकायों का उच्च-उपयोगी सार।",
            keyPointsEn = listOf(
                "Fundamental Rights (Part III, Art 12–35, borrowed from USA): Equality (14–18), Freedom (19–22), Against Exploitation (23–24), Religion (25–28), Cultural/Educational (29–30), Constitutional Remedies (32 — Heart & Soul per Dr. Ambedkar).",
                "5 Writs (Art 32 SC / Art 226 HC): Habeas Corpus, Mandamus, Prohibition, Certiorari, Quo Warranto.",
                "Landmark Amendments: 42nd (1976, Mini-Constitution: Socialist, Secular, Integrity + Fundamental Duties Art 51A), 44th (1978, Right to Property → Art 300A), 73rd/74th (Panchayats/Municipalities), 86th (Right to Education Art 21A), 101st (GST), 106th (Nari Shakti Vandan Adhiniyam).",
                "Constitutional Bodies: ECI (Art 324), UPSC (315), Finance Commission (280), CAG (148), Attorney General (76), GST Council (279A)."
            ),
            keyPointsHi = listOf(
                "मौलिक अधिकार (भाग 3, अनुच्छेद 12–35): समता (14–18), स्वतंत्रता (19–22), शोषण के विरुद्ध (23–24), धर्म (25–28), संस्कृति/शिक्षा (29–30), संवैधानिक उपचार (32)।",
                "5 रिट: बंदी प्रत्यक्षीकरण, परमादेश, प्रतिषेध, उत्प्रेषण, अधिकार पृच्छा।",
                "प्रमुख संशोधन: 42वाँ (1976, लघु संविधान), 44वाँ (1978, संपत्ति का अधिकार अनु. 300A), 73वाँ/74वाँ (पंचायत/नगरपालिका), 86वाँ (शिक्षा का अधिकार 21A), 101वाँ (GST), 106वाँ (महिला आरक्षण)।",
                "संवैधानिक निकाय: चुनाव आयोग (324), UPSC (315), वित्त आयोग (280), CAG (148), महान्यायवादी (76)।"
            ),
            formulasOrTables = listOf(
                "Emergency Articles: 352 (National) | 356 (President's Rule) | 360 (Financial — never imposed in India).",
                "Money Bill: Art 110 (certified by Lok Sabha Speaker; Rajya Sabha can hold max 14 days)."
            ),
            examTraps = listOf(
                "NITI Aayog, NHRC, CVC, and Lokpal are NON-constitutional (executive or statutory) bodies — frequently used in UPSC/SSC eliminations!"
            ),
            recallQas = listOf(
                StudyRecallQa(
                    "Under which Article is the Finance Commission constituted?",
                    "वित्त आयोग का गठन किस अनुच्छेद के अंतर्गत किया जाता है?",
                    "Article 280.",
                    "अनुच्छेद 280।"
                )
            )
        ),
        DetailedStudyModule(
            id = "dsm_govt_modern_hist",
            track = StudyTrack.SSC_UPSC,
            subject = "Modern Indian History",
            titleEn = "1857–1947 Chronology, Movements & Viceroys",
            titleHi = "1857–1947 कालक्रम, प्रमुख आंदोलन एवं वायसराय",
            readTimeMin = 12,
            weightage = "High (SSC/UPSC/State PSC)",
            overviewEn = "Crisp timeline from the Revolt of 1857 through Gandhian Era movements to the Cabinet Mission and Indian Independence Act 1947.",
            overviewHi = "1857 की क्रांति से गांधी युग के प्रमुख आंदोलनों तथा भारतीय स्वतंत्रता अधिनियम 1947 तक का स्पष्ट कालक्रम।",
            keyPointsEn = listOf(
                "1885: INC founded by A.O. Hume (first president W.C. Bonnerjee, Bombay).",
                "1905: Partition of Bengal (Lord Curzon) → Swadeshi Movement. 1907: Surat Split. 1909: Morley-Minto Reforms (separate electorate).",
                "1915: Gandhi returns to India. 1917: Champaran | 1918: Ahmedabad Mill & Kheda | 1919: Rowlatt Act, Jallianwala Bagh (13 Apr), Montagu-Chelmsford.",
                "1920–22: Non-Cooperation Movement (ended after Chauri Chaura). 1930: Dandi March (12 Mar–6 Apr) & Civil Disobedience. 1931: Gandhi-Irwin Pact.",
                "1942: Cripps Mission & Quit India Movement (8 Aug, 'Do or Die'). 1946: Cabinet Mission. 1947: Mountbatten Plan & Independence (15 Aug)."
            ),
            keyPointsHi = listOf(
                "1885: भारतीय राष्ट्रीय कांग्रेस की स्थापना (ए.ओ. ह्यूम; प्रथम अध्यक्ष डब्ल्यू.सी. बनर्जी)।",
                "1905: बंगाल विभाजन (लॉर्ड कर्ज़न)। 1907: सूरत विभाजन। 1909: मार्ले-मिंटो सुधार।",
                "1917: चंपारण | 1918: अहमदाबाद व खेड़ा | 1919: जलियाँवाला बाग (13 अप्रैल)।",
                "1920–22: असहयोग आंदोलन। 1930: दांडी मार्च एवं सविनय अवज्ञा। 1931: गांधी-इर्विन समझौता।",
                "1942: भारत छोड़ो आंदोलन ('करो या मरो')। 1946: कैबिनेट मिशन। 1947: माउंटबेटन योजना।"
            ),
            formulasOrTables = listOf(
                "Key Viceroys: Canning (1857/First Viceroy) | Ripon (Local Self-Govt, 1882) | Curzon (1905) | Irwin (1931) | Mountbatten (1947)."
            ),
            examTraps = listOf(
                "Poona Pact (1932) was signed between Mahatma Gandhi and Dr. B.R. Ambedkar in Yerwada Jail (NOT in London)."
            ),
            recallQas = listOf(
                StudyRecallQa(
                    "In which year was the Quit India Resolution passed?",
                    "भारत छोड़ो आंदोलन का प्रस्ताव किस वर्ष पारित हुआ?",
                    "8 August 1942 (Bombay, Gowalia Tank Maidan).",
                    "8 अगस्त 1942 (बम्बई, ग्वालिया टैंक मैदान)।"
                )
            )
        )
    )
}
