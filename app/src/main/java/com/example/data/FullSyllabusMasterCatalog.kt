package com.example.data

import com.example.data.model.ExamFactTopic

object FullSyllabusMasterCatalog {
    val topics: List<ExamFactTopic> = listOf(
        ExamFactTopic(
            id = "syl_world_history",
            subject = "History",
            topic = "World History, Revolutions & UNESCO Heritage (Full Syllabus)",
            level = "National",
            examTags = listOf("UPSC", "RAS", "CDS", "CUET", "SSC", "NET"),
            facts = listOf(
                "Renaissance (14th–16th c.): Started in Italy; Da Vinci, Michelangelo, Galileo, Copernicus, Gutenberg printing press (1440).",
                "Industrial Revolution (1760s): Began in Britain (textiles, steam engine by James Watt, railways).",
                "American Revolution (1775–83): 'No taxation without representation'; Declaration of Independence (4 July 1776, Thomas Jefferson).",
                "French Revolution (1789): Fall of Bastille (14 July 1789); slogan 'Liberty, Equality, Fraternity'; Napoleon Bonaparte rise (1799).",
                "Russian Revolution (1917): Bolsheviks led by Vladimir Lenin; ended Romanov Tsar rule; formed USSR (1922).",
                "World War I (1914–18): Treaty of Versailles (1919); League of Nations formed (1920).",
                "World War II (1939–45): Axis (Germany, Italy, Japan) vs Allies; UN founded 24 Oct 1945 (San Francisco Charter).",
                "Cold War (1947–91): NATO (1949) vs Warsaw Pact (1955); Berlin Wall fell (1989); USSR dissolved (1991).",
                "Decolonization & NAM: Non-Aligned Movement (1961, Belgrade) — Nehru, Tito, Nasser, Sukarno, Nkrumah.",
                "Indian UNESCO Heritage milestones: Ajanta, Ellora, Agra Fort, Taj Mahal (first 4, 1983); Dholavira (2021); Santiniketan & Hoysala Temples (2023); Moidams (Assam, 2024)."
            )
        ),
        ExamFactTopic(
            id = "syl_agri_env",
            subject = "Geography",
            topic = "Agriculture, Crops, Irrigation & Ecology Acts (Full Syllabus)",
            level = "Both",
            examTags = listOf("UPSC", "NABARD", "RSSB CET", "Patwari", "SSC", "RRB NTPC", "RPSC"),
            facts = listOf(
                "Major Crop Revolutions: Green (foodgrains), White (milk), Blue (fish), Yellow (oilseeds), Pink (onion/prawn), Golden (honey/horticulture), Silver (eggs), Grey (fertilizer), Black (petroleum), Round (potato).",
                "Top producing states (traditional benchmarks): Rice (WB/UP), Wheat (UP/MP), Sugarcane (UP), Cotton (Gujarat/MH), Jute (WB), Coffee (Karnataka), Tea (Assam), Spices (Kerala/MP).",
                "Irrigation types in India: Tube wells & wells (~62%), Canals (~24%), Tanks (~3% — prominent in South India).",
                "Soil types of India (8 ICAR groups): Alluvial (largest ~40%), Black (Regur), Red & Yellow, Laterite, Arid, Saline/Alkaline, Peaty/Marshy, Forest.",
                "Ecological hierarchy: Organism → Population → Community → Ecosystem → Biome → Biosphere.",
                "10% Energy Law (Lindeman, 1942): Only ~10% energy transfers to the next trophic level in a food chain.",
                "Key Environmental Acts: Wildlife Protection Act (1972), Water Act (1974), Forest Conservation Act (1980), Air Act (1981), Environment Protection Act (1986), Biodiversity Act (2002), Forest Rights Act (2006).",
                "Conservation terminology: In-situ (inside habitat: NP, Sanctuary, Biosphere) vs Ex-situ (Zoo, Botanical Garden, Seed Bank, Cryopreservation).",
                "Air Quality Index (AQI) tracks 8 pollutants: PM10, PM2.5, NO₂, SO₂, CO, O₃, NH₃, Pb.",
                "Biodiversity Hotspots in India (4): Himalaya, Indo-Burma, Sundaland (Nicobar), Western Ghats."
            )
        ),
        ExamFactTopic(
            id = "syl_ethics_gov",
            subject = "Polity",
            topic = "Ethics, Governance, RTI, Lokpal & Committees (Full Syllabus)",
            level = "Both",
            examTags = listOf("UPSC Mains/Pre", "RAS", "State PSC", "Judiciary", "SSC"),
            facts = listOf(
                "Nolan Committee's 7 Principles of Public Life: Selflessness, Integrity, Objectivity, Accountability, Openness, Honesty, Leadership.",
                "RTI Act 2005: Information within 30 days (48 hours if life & liberty); Section 8 covers exemptions.",
                "Citizen's Charter (UK 1991, India 1997): Sets service standards, time limits & grievance redressal.",
                "Lokpal & Lokayuktas Act 2013: Anti-corruption ombudsman (first Lokpal: Justice P.C. Ghose).",
                "Central Vigilance Commission (CVC): Santhanam Committee (1964); statutory status (2003).",
                "Constitutional Finance & Centre-State Committees: Sarkaria (1983), Punchhi (2007), Rajamannar (1969), Balwant Rai Mehta (1957 — 3-tier PRI), Ashok Mehta (1977 — 2-tier), L.M. Singhvi (1986 — constitutional status).",
                "Election Reform Committees: Dinesh Goswami (1990), Indrajit Gupta (1998), Tarkunde (1974).",
                "Anti-Defection (10th Schedule): Speaker decides disqualification; Kihoto Hollohan (1992) made it subject to judicial review.",
                "Money Bill (Art 110): Speaker's decision is final; Rajya Sabha can delay max 14 days; no joint sitting.",
                "Constitutional Amendment Bill (Art 368): No prior President recommendation, no joint sitting, President MUST give assent (24th Amend, 1971)."
            )
        ),
        ExamFactTopic(
            id = "syl_reasoning_master",
            subject = "Quant & Reasoning",
            topic = "Complete Reasoning Syllabus Blueprint (All Topics & Tricks)",
            level = "Both",
            examTags = listOf("RRB NTPC", "SSC CGL/CHSL", "RSSB CET", "IBPS", "CSAT", "Police"),
            facts = listOf(
                "Alphabet position (EJOTY): E=5, J=10, O=15, T=20, Y=25. Opposite pair sum = 27 (A↔Z, B↔Y, C↔X, D↔W, M↔N).",
                "Clock angle = |30H − 5.5M|°. Hands coincide 11 times in 12 hrs (22/day), opposite 11 times, right angle 22 times (44/day).",
                "Calendar odd days: Ordinary year = 1 odd day, Leap year = 2. Century odd days: 100→5, 200→3, 300→1, 400→0.",
                "Dice rule: If 2 faces are common between 2 views, the remaining 3rd faces are opposite. If 1 face is common, rotate clockwise to map pairs.",
                "Cube painting (cut into n³ small cubes): 3-face painted = 8 (always corners); 2-face = 12(n−2); 1-face = 6(n−2)²; 0-face = (n−2)³.",
                "Ranking formula: Total = (Left + Right) − 1. Between = |Pos1 − Pos2| − 1 (non-overlapping).",
                "Syllogism (100/50 method): All (100,50), No (100,100), Some (50,50), Some Not (50,100). Common term needs ≥100 once to connect.",
                "Mirror image swaps Left ↔ Right (Time trick: subtract from 11:60 or 23:60). Water image swaps Top ↔ Bottom (subtract from 18:30 or 17:90).",
                "Counting triangles in n-section grid from vertex = n(n+1)/2. Squares in n×n grid = n(n+1)(2n+1)/6.",
                "Direction turns: Right = +90° CW, Left = −90° CCW. Shortest distance uses Pythagoras √(Δx² + Δy²)."
            )
        ),
        ExamFactTopic(
            id = "syl_hindi_vyakaran_deep",
            subject = "English & Laws",
            topic = "हिंदी व्याकरण पूर्ण पाठ्यक्रम (संधि, समास, अलंकार, रस, छंद)",
            level = "State",
            examTags = listOf("RSSB CET", "Patwari", "VDO", "LDC", "REET", "RPSC", "UP Police"),
            facts = listOf(
                "स्वर संधि के 5 भेद: दीर्घ (आ/ई/ऊ), गुण (ए/ओ/अर्), वृद्धि (ऐ/औ), यण् (य्/व्/र्), अयादि (अय्/आय्/अव्/आव्)।",
                "समास के 6 भेद: अव्ययीभाव (प्रथम प्रधान), तत्पुरुष (द्वितीय प्रधान, कारक लोप), कर्मधारय (विशेषण-विशेष्य), द्विगु (प्रथम संख्यावाची), द्वंद्व (दोनों प्रधान), बहुव्रीहि (अन्य प्रधान)।",
                "शब्दालंकार: अनुप्रास (वर्ण आवृत्ति), यमक (शब्द भिन्न अर्थ), श्लेष (एक शब्द अनेक अर्थ)।",
                "अर्थालंकार: उपमा (सा/सी/सम), रूपक (अभेद आरोप), उत्प्रेक्षा (मानो/जनु/मनु), अतिशयोक्ति, विरोधाभास।",
                "नवरस व स्थायी भाव: शृंगार (रति), हास्य (हास), करुण (शोक), रौद्र (क्रोध), वीर (उत्साह), भयानक (भय), वीभत्स (जुगुप्सा), अद्भुत (विस्मय), शांत (निर्वेद)।",
                "मात्रिक छंद: दोहा (13-11), सोरठा (11-13, दोहा का उल्टा), चौपाई (16 प्रत्येक चरण), रोला (24 मात्रा)।",
                "तत्सम-तद्भव पहचान ट्रिक: क्ष→ख/छ, त्र→त, श्र→स, व→ब, ष→ख/श वाले शब्द प्रायः तत्सम होते हैं।",
                "कारक (8 भेद): कर्ता (ने), कर्म (को), करण (से/द्वारा), संप्रदान (को/के लिए), अपादान (से अलग), संबंध (का/के/की), अधिकरण (में/पर), संबोधन (हे/अरे)।",
                "अक्सर पूछे जाने वाले शुद्ध शब्द: कवयित्री, उज्ज्वल, आशीर्वाद, शृंगार, वाल्मीकि, कनिष्ठ, संन्यासी, अनुगृहीत।",
                "वाक्य के भेद (रचना अनुसार): सरल, संयुक्त (और/किंतु/परंतु), मिश्र (कि/जो/यदि...तो)।"
            )
        ),
        ExamFactTopic(
            id = "syl_english_master",
            subject = "English & Laws",
            topic = "English Grammar Complete Syllabus (Voice, Narration, Tenses, Modals)",
            level = "Both",
            examTags = listOf("SSC CGL/CHSL", "IBPS", "SBI", "RSSB CET", "NDA/CDS", "CTET"),
            facts = listOf(
                "Active → Passive core rule: ALWAYS uses 'be-form + V3'. Continuous adds 'being'; Perfect adds 'been'; Modals add 'be'.",
                "Direct → Indirect tense backshift (when reporting verb is past): V1→V2, V2→had+V3, is/am/are→was/were, will→would, can→could, may→might.",
                "Indirect time/place shifts: today→that day, tomorrow→the next day, yesterday→the previous day, here→there, now→then, this→that.",
                "Articles: Use 'an' by vowel SOUND (an hour, an honest man, an M.A., a university, a European).",
                "Prepositions of time: AT (exact time: at 6 PM), ON (days/dates: on Monday, on 5 May), IN (months/years/seasons: in July, in 2026).",
                "Fixed prepositions: Senior/Junior/Superior/Inferior/Prefer + TO (never 'than'); Die OF disease, Die FROM cause; Good AT maths; Fond OF music.",
                "Inversion rule: Sentences starting with Hardly, Seldom, Never, No sooner, Not only place the auxiliary verb BEFORE the subject.",
                "Subjunctive mood: 'I wish I were rich'; 'It is high time we started' (takes V2 past form).",
                "Question Tags: Positive statement → Negative tag ('She works, doesn't she?'); Negative → Positive tag ('He isn't here, is he?').",
                "Subject-Verb tricky rules: 'A number of' + plural verb; 'The number of' + singular verb; 'Many a' + singular noun + singular verb."
            )
        ),
        ExamFactTopic(
            id = "syl_scitech_frontier",
            subject = "Science & Tech",
            topic = "Emerging Tech, Space, Nuclear, Biotech & Cyber Laws",
            level = "National",
            examTags = listOf("UPSC", "RRB NTPC", "SSC CGL", "BCI", "State PSC", "Defence"),
            facts = listOf(
                "Artificial Intelligence vs ML vs DL: AI (broad goal) ⊃ ML (learns from data) ⊃ Deep Learning (multi-layer neural nets / transformers).",
                "Quantum computing uses Qubits (superposition + entanglement); India's National Quantum Mission approved (2023–31).",
                "Wireless generations: 1G (analog voice), 2G (SMS/GSM), 3G (mobile web), 4G (LTE/VoLTE), 5G (ultra-low latency, mmWave), 6G (THz, target ~2030).",
                "CRISPR-Cas9: Molecular scissors for precise DNA gene editing (Nobel 2020: Emmanuelle Charpentier & Jennifer Doudna).",
                "mRNA vaccines (Pfizer/Moderna) instruct cells to make spike protein; Covaxin = inactivated virus; Covishield = viral vector.",
                "India's 3-Stage Nuclear Programme (Dr. Homi Bhabha): Stage 1 PHWR (Natural U) → Stage 2 FBR (Pu) → Stage 3 Thorium (U-233).",
                "Nuclear Power Plants: Tarapur (1st, MH), Rawatbhata (RJ), Kudankulam & Kalpakkam (TN), Kakrapar (GJ), Narora (UP), Kaiga (KA).",
                "IT Act 2000 (amended 2008): Governs cybercrime, digital signatures & e-commerce; DPDP Act 2023 governs personal data privacy.",
                "Blockchain: Decentralized immutable ledger linked by cryptographic hashes (SHA-256); underpins CBDC (e-Rupee).",
                "Supercomputers of India: PARAM 8000 (1st, C-DAC), PARAM Siddhi-AI, Pratyush, Mihir, AIRAWAT (National Supercomputing Mission)."
            )
        ),
        ExamFactTopic(
            id = "syl_cs_programming_ds",
            subject = "Computer & IT",
            topic = "Data Structures, Complexity, OOP, C/Python/Java & Web Syllabus",
            level = "Both",
            examTags = listOf("BCI", "IA", "SSC CGL Tier II", "GATE Basics", "RRB NTPC", "RSSB CET"),
            facts = listOf(
                "Time complexities: Binary Search O(log n), Linear Search O(n), Merge/Heap Sort O(n log n), Quick Sort avg O(n log n) / worst O(n²), Bubble/Insertion O(n²).",
                "Stack = LIFO (push/pop; recursion, undo, balanced parentheses). Queue = FIFO (enqueue/dequeue; CPU scheduling, BFS).",
                "Tree Traversals: Inorder (L-N-R — sorted for BST!), Preorder (N-L-R), Postorder (L-R-N).",
                "Graph Traversals: BFS uses Queue (shortest unweighted path); DFS uses Stack/Recursion.",
                "4 OOP Pillars: Encapsulation (data hiding), Abstraction (hide details), Inheritance (reuse), Polymorphism (overloading/overriding).",
                "C / Java basics: sizeof/pointers/malloc/free (C); JVM bytecode WORA, garbage collection, no multiple class inheritance (Java).",
                "Python basics: Dynamically typed, mutable (list, dict, set) vs immutable (int, str, tuple, frozenset); list comprehension.",
                "Web basics: HTML (structure), CSS (style), JS (behaviour), HTTP methods (GET/POST/PUT/PATCH/DELETE), status 200 OK / 301 Redirect / 401 Unauth / 403 Forbidden / 404 Not Found / 500 Server Error.",
                "Encryption: Symmetric (same key: AES, DES — fast) vs Asymmetric (public/private pair: RSA, ECC — key exchange/signatures).",
                "Spreadsheet (Excel) top formulas: SUM, AVERAGE, COUNT/COUNTA, IF, VLOOKUP/XLOOKUP, CONCAT, INDEX-MATCH; absolute ref uses \$A\$1."
            )
        ),
        ExamFactTopic(
            id = "syl_schemes_committees",
            subject = "Economy",
            topic = "Flagship Government Schemes, Missions & Ministries (Full List)",
            level = "Both",
            examTags = listOf("UPSC", "SSC", "RRB NTPC", "IBPS", "RSSB CET", "State PSC"),
            facts = listOf(
                "PM Jan Dhan Yojana (Aug 2014): Financial inclusion zero-balance accounts (Finance Ministry).",
                "Swachh Bharat Mission (2 Oct 2014): Sanitation & ODF+ (MoHUA urban / Jal Shakti rural).",
                "PM-KISAN (2019): ₹6,000/yr direct income support in 3 installments to eligible farmers.",
                "Ayushman Bharat PM-JAY (2018): ₹5 lakh/family/yr cashless secondary & tertiary health cover.",
                "PM Ujjwala Yojana (2016): Free LPG connections to BPL women households (Petroleum Ministry).",
                "PM Awas Yojana (2015): 'Housing for All' (Urban & Gramin).",
                "Skill India / PMKVY & Make in India (2014) / Startup India (2016) / Digital India (2015).",
                "PM Vishwakarma (2023): Collateral-free credit, toolkit & training for traditional artisans.",
                "PM Surya Ghar: Muft Bijli Yojana (2024): Rooftop solar subsidy up to 300 free units/month.",
                "Atal Pension Yojana (2015): Guaranteed ₹1,000–₹5,000 monthly pension for unorganised sector (18–40 yrs)."
            )
        )
    )
}
