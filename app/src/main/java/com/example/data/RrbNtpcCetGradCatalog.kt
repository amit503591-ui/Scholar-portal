package com.example.data

import com.example.data.model.ExamFactTopic

object RrbNtpcCetGradCatalog {
    val topics: List<ExamFactTopic> = listOf(
        // --- RRB NTPC (6 TOPICS) ---
        ExamFactTopic(
            id = "rrb_ntpc_railways_gk",
            subject = "Static GK",
            topic = "RRB NTPC: Indian Railways Zones, Gauges & Milestones",
            level = "National",
            examTags = listOf("RRB", "NTPC", "RRB NTPC", "RRB ALP", "Group D"),
            facts = listOf(
                "First Passenger Train: 16 April 1853 from Bori Bunder (Bombay) to Thane (34 km), hauled by locomotives Sahib, Sindh, and Sultan.",
                "Track Gauges: Broad Gauge (1.676 m — standard across India), Metre Gauge (1.000 m), Narrow Gauge (0.762 m & 0.610 m — hill railways).",
                "Total Railway Zones: 18 zones (plus Kolkata Metro); major HQs include Northern (New Delhi), Western (Mumbai Churchgate), Central (Mumbai CSMT), Southern (Chennai), Eastern (Kolkata), North Western (Jaipur), South Coast (Visakhapatnam).",
                "UNESCO Mountain Railways: Darjeeling Himalayan Railway (1999), Nilgiri Mountain Railway (2005), Kalka–Shimla Railway (2008), plus CSMT Mumbai (2004).",
                "Production Units: Chittaranjan Locomotive Works (WB), Banaras Locomotive Works (Varanasi), Integral Coach Factory (Perambur, Chennai — Vande Bharat), Rail Coach Factory (Kapurthala), Rail Wheel Factory (Bengaluru).",
                "Dedicated Freight Corridors: Eastern DFC (Ludhiana–Sonnagar) and Western DFC (Dadri–JNPT). Kavach is India's indigenous Automatic Train Protection (ATP) system."
            )
        ),
        ExamFactTopic(
            id = "rrb_ntpc_quant_formulas",
            subject = "Quant & Reasoning",
            topic = "RRB NTPC Maths: Arithmetic, Algebra & Mensuration Formulas",
            level = "National",
            examTags = listOf("RRB", "NTPC", "RRB NTPC", "SSC", "CET"),
            facts = listOf(
                "Percentage & Profit-Loss: Successive % change = a + b + (ab/100). Discount% = (MP − SP)/MP × 100. False weight Profit% = (Error / True − Error) × 100.",
                "SI & CI Shortcuts: SI = (P×R×T)/100. CI Amount = P(1 + R/100)^n. For 2 yrs, CI − SI = P(R/100)². For 3 yrs, CI − SI = P(R/100)²(3 + R/100).",
                "Time, Speed & Trains: Average speed (equal distance) = 2xy/(x+y). km/h → m/s multiply by 5/18; m/s → km/h multiply by 18/5. Relative speed: same dir (u − v), opposite (u + v).",
                "Work & Pipes: If A takes x days and B takes y days, together = xy/(x+y) days. LCM method avoids fractions under time pressure.",
                "Algebra & Trigonometry: (a+b)³ = a³+b³+3ab(a+b); a³+b³+c³−3abc = 0 if a+b+c = 0. sin²θ + cos²θ = 1; 1 + tan²θ = sec²θ; 1 + cot²θ = cosec²θ.",
                "Mensuration: Cylinder Vol = πr²h; Cone Vol = (1/3)πr²h; Sphere Vol = (4/3)πr³, Surface = 4πr²; Hemisphere TSA = 3πr²."
            )
        ),
        ExamFactTopic(
            id = "rrb_ntpc_reasoning_tricks",
            subject = "Quant & Reasoning",
            topic = "RRB NTPC Reasoning: Clocks, Calendars, Syllogism & Coding",
            level = "National",
            examTags = listOf("RRB", "NTPC", "RRB NTPC", "CET", "RSSB", "SSC"),
            facts = listOf(
                "Clock Angle Formula: Angle = |30H − (11/2)M|. Hands coincide 11 times in 12 hrs (22 in 24 hrs); opposite 11 times in 12 hrs; right-angle (90°) 22 times in 12 hrs (44 in 24 hrs).",
                "Calendar Odd Days: Ordinary year (365 days) = 1 odd day; Leap year (366 days) = 2 odd days. Century odd days: 100 yrs → 5, 200 → 3, 300 → 1, 400 → 0. Century year is leap ONLY if divisible by 400.",
                "Syllogism Quick Rules: 'All A are B' converts to 'Some B are A'. 'No A is B' converts to 'No B is A'. 'Either-Or' holds when both conclusions are individually false, share terms, and one is positive while the other is negative (Some + No / Some + Some not).",
                "Alphabet Positions: Remember EJOTY (5, 10, 15, 20, 25). Reverse letter pair sum ALWAYS equals 27 (A↔Z, B↔Y, M↔N).",
                "Dice Rule: If two views share one common face, read clockwise from the common face to map opposite faces. Standard die opposite faces sum to 7.",
                "Mirror & Water Images: Mirror flips Left ↔ Right (clock time: subtract from 11:60 or 23:60). Water flips Top ↔ Bottom (clock time: subtract from 18:30 or 17:90)."
            )
        ),
        ExamFactTopic(
            id = "rrb_ntpc_physics_chem",
            subject = "Science & Tech",
            topic = "RRB NTPC Science: Electricity, Optics, Periodic Table & Acids",
            level = "National",
            examTags = listOf("RRB", "NTPC", "RRB NTPC", "RRB ALP", "Group D"),
            facts = listOf(
                "Electricity & Power: Ohm's Law V = IR. Series: R = R₁+R₂; Parallel: 1/R = 1/R₁+1/R₂. Power P = VI = I²R = V²/R. 1 kWh (commercial unit) = 3.6 × 10⁶ Joules.",
                "Optics & Eye Defects: Myopia (near-sighted) corrected by Concave lens; Hypermetropia (far-sighted) by Convex lens; Presbyopia by Bifocal lens; Astigmatism by Cylindrical lens. Lens power P = 1/f(m) in Dioptre.",
                "Motion & Work: KE = ½mv², PE = mgh, Momentum p = mv. Work = F·d·cosθ (zero when force ⊥ displacement). 1 Horsepower (HP) = 746 Watts.",
                "Periodic Table Trends: Left → Right across a period: atomic radius decreases, electronegativity & ionization energy increase. Top → Bottom in a group: atomic radius increases, metallic character increases.",
                "Common Chemical Names: Baking Soda (NaHCO₃), Washing Soda (Na₂CO₃·10H₂O), Bleaching Powder (CaOCl₂), Quicklime (CaO), Slaked Lime (Ca(OH)₂), Laughing Gas (N₂O), Dry Ice (solid CO₂).",
                "Natural Acids & pH: Vinegar (Acetic), Lemon/Orange (Citric), Ant/Nettle sting (Formic/Methanoic), Tamarind/Grapes (Tartaric), Curd (Lactic), Tomato (Oxalic). Stomach acid pH ~1.5–2; Pure water pH 7."
            )
        ),
        ExamFactTopic(
            id = "rrb_ntpc_bio_env",
            subject = "Science & Tech",
            topic = "RRB NTPC Science: Human Systems, Genetics, Diseases & Ecology",
            level = "National",
            examTags = listOf("RRB", "NTPC", "RRB NTPC", "CET", "SSC"),
            facts = listOf(
                "Digestive & Respiratory Basics: Digestion of starch starts in mouth (salivary amylase); proteins in stomach (pepsin); absorption completes in small intestine (villi). Lungs gas exchange occurs in alveoli.",
                "Circulatory & Excretory: Normal BP = 120/80 mmHg. RBC lifespan ~120 days (graveyard: spleen). Nephron is the structural/functional unit of the kidney; Neuron of the nervous system.",
                "Endocrine Hormones: Thyroxine (thyroid, iodine), Adrenaline (adrenal, fight-or-flight), Insulin/Glucagon (pancreas), Growth Hormone (pituitary), Estrogen/Testosterone (gonads).",
                "Disease Causes: Viral (Polio, Measles, Dengue, Rabies, HIV/AIDS, Hepatitis); Bacterial (TB, Cholera, Typhoid, Tetanus, Diphtheria); Protozoan (Malaria, Kala-azar, Amoebiasis); Fungal (Ringworm, Athlete's foot).",
                "Plant Biology: Xylem transports water/minerals upward; Phloem transports food bidirectionally. Photosynthesis occurs in chloroplasts (chlorophyll contains Magnesium; haemoglobin contains Iron).",
                "Ecology Protocols: Montreal Protocol (1987 — Ozone/CFCs), Kyoto (1997 — GHGs), Paris Agreement (2015 — limit warming <2°C / 1.5°C), Ramsar (1971 — wetlands), CITES (wildlife trade)."
            )
        ),
        ExamFactTopic(
            id = "rrb_ntpc_static_intl",
            subject = "Static GK",
            topic = "RRB NTPC Static GK: Awards, Sports, UN Agencies & Firsts",
            level = "National",
            examTags = listOf("RRB", "NTPC", "RRB NTPC", "SSC", "IBPS"),
            facts = listOf(
                "Major UN Agency HQs: UN (New York), WHO / ILO / WTO / WMO / WIPO (Geneva), UNESCO (Paris), IMF / World Bank (Washington D.C.), FAO (Rome), IAEA / OPEC (Vienna), ICJ (The Hague), UNICEF (New York).",
                "Global Blocs: BRICS (Brazil, Russia, India, China, South Africa + new members), ASEAN (10 SE Asian nations, HQ Jakarta), SAARC (HQ Kathmandu), BIMSTEC (HQ Dhaka), NATO (HQ Brussels).",
                "Highest Awards: Bharat Ratna (1954 — first: C. Rajagopalachari, S. Radhakrishnan, C.V. Raman); Nobel Prize (1901 — 6 fields, Peace in Oslo); Jnanpith (literature); Dronacharya (sports coaches); Major Dhyan Chand Khel Ratna.",
                "Sports Cups & Terms: Cricket (Ranji, Irani, Deodhar), Football (Santosh, Durand, Subroto), Hockey (Aga Khan, Sultan Azlan Shah), Badminton (Thomas Cup men, Uber Cup women), Tennis Grand Slams (Australian, French, Wimbledon, US).",
                "Important Days: 12 Jan (National Youth Day), 28 Feb (National Science Day), 22 Mar (World Water Day), 22 Apr (Earth Day), 5 Jun (World Environment Day), 21 Jun (Yoga Day), 23 Aug (National Space Day), 16 Sep (Ozone Day), 26 Nov (Constitution Day).",
                "Superlatives of India: Longest bridge (Dhola–Sadiya / Atal Setu sea bridge), Highest waterfall (Kunchikal), Largest desert (Thar), Largest state by area (Rajasthan), Highest population (UP)."
            )
        ),

        // --- RSSB CET GRADUATION LEVEL (6 TOPICS) ---
        ExamFactTopic(
            id = "cet_grad_rj_economy_schemes",
            subject = "State Special",
            topic = "RSSB CET Grad: Rajasthan Economy, Sectors & Welfare Schemes",
            level = "State",
            examTags = listOf("RSSB", "CET", "CET Grad", "RPSC", "Patwari", "VDO"),
            facts = listOf(
                "State GSDP Structure: Services sector holds the largest share (~44–46%), followed by Industry (~27–28%) and Agriculture & Allied (~26–27%). Verify exact current Economic Review % before each exam.",
                "Industrial Corridors & Parks: DMIC (Delhi–Mumbai Industrial Corridor — ~38% passes through Rajasthan; Neemrana Japanese Zone, Bhiwadi); Pachpadra Refinery & Petrochemical Hub (HPCL 74% : Rajasthan 26%).",
                "Energy Mix: Rajasthan ranks #1 nationally in installed Solar Power capacity (Bhadla, Fatehgarh, Nokh, Pugal parks) alongside strong wind & thermal generation (Suratgarh, Chhabra, Kalisindh).",
                "Key Flagship Schemes: Chiranjeevi / Mukhyamantri Ayushman Arogya Yojana (health cover), Indira Rasoi / Annapurna Rasoi (subsidized meals), Jan Aadhaar Card (single family identity & DBT), Palanhar Yojana (orphan/vulnerable child support), Anuprati Coaching Yojana.",
                "Rural & Water Missions: Jal Jeevan Mission (tap water connections), Rajiv Gandhi Jal Sanchay Yojana, Eastern Rajasthan Canal Project (ERCP — modified PKC link with MP), MGNREGA (guaranteed wage employment).",
                "Tourism & Policy Highlights: Rajasthan Tourism slogan 'Padharo Mhare Desh'; RTDC handles heritage/palace tourism (Palace on Wheels); Eco-Tourism & Handicraft policies boost MSME exports."
            )
        ),
        ExamFactTopic(
            id = "cet_grad_rj_literature_dialects",
            subject = "State Special",
            topic = "RSSB CET Grad: Rajasthani Literature, Dialects & Tribal Heritage",
            level = "State",
            examTags = listOf("RSSB", "CET", "CET Grad", "RPSC", "REET", "Patwari"),
            facts = listOf(
                "Major Rajasthani Dialects (G.A. Grierson classification): Marwari (western, largest), Mewari (Udaipur), Dhundhari (Jaipur/Tonk), Hadoti (Kota-Bundi-Baran-Jhalawar), Mewati (Alwar-Bharatpur), Shekhawati (Sikar-Churu-Jhunjhunu), Wagdi (Dungarpur-Banswara), Malvi.",
                "Famous Classics & Authors: Prithviraj Raso (Chand Bardai), Prithviraj Vijay (Jayanak), Hammir Raso (Jodhraj/Sarangdhar), Kanhadade Prabandh (Padmanabha), Veli Krisan Rukmani Ri (Prithviraj Rathore — '5th Veda, 19th Purana'), Vansha Bhaskar (Suryamal Mishran).",
                "Modern Literary Icons: Vijaydan Detha ('Batan Ri Phulwari', 'Bijji'), Kanhaiyalal Sethia ('Patal aur Pithal', 'Dharti Dhora Ri'), Komal Kothari (folklore preservation, Padma Bhushan).",
                "Literary Forms: Dingal (heroic western Rajasthani poetry) vs Pingal (eastern literary Braj-influenced style); Khyat (chronicle, e.g., Muhnot Nainsi Ri Khyat), Varta/Bat (prose tale), Raso (martial epic).",
                "Major Tribes & Dances: Bhil (Gavari, Gair, Neja — southern RJ), Garasia (Walar, Mandal, Kud — Sirohi/Pali), Sahariya (Baran — only PVTG in Rajasthan, Indrapari/Shikari), Meena (largest tribe by population), Damor (Dungarpur), Kathodi (Udaipur)."
            )
        ),
        ExamFactTopic(
            id = "cet_grad_rj_history_deep",
            subject = "State Special",
            topic = "RSSB CET Grad: Ancient Sites, Admin Systems & Freedom Struggle",
            level = "State",
            examTags = listOf("RSSB", "CET", "CET Grad", "RPSC", "VDO", "Patwari"),
            facts = listOf(
                "Key Archaeological Sites: Kalibangan (Hanumangarh — ploughed field, black bangles), Ahar (Udaipur — red-black pottery, rice), Bairat/Viratnagar (Jaipur — Ashokan edict, painted rock shelters), Balathal (Udaipur — 11-room structure), Bagor (Bhilwara — oldest animal domestication evidence in India).",
                "Major Rajput Dynasties: Guhila/Sisodia (Mewar), Rathore (Marwar & Bikaner), Kachhwaha (Amber/Jaipur), Chauhan (Shakambhari/Ajmer/Ranthambore/Jalore — Prithviraj III, Hammir Dev), Bhati (Jaisalmer), Hada (Bundi/Kota), Jat (Bharatpur/Dholpur).",
                "Medieval Revenue & Admin: 'Batai' (crop sharing), 'Kankut' (crop estimation), 'Latai' (measurement); 'Jagirdar', 'Pradhan', 'Diwan', 'Bakshi' (army paymaster).",
                "Revolutionary Martyrs & Papers: Arjun Lal Sethi (Jaipur), Kesari Singh Barhat ('Chetavni Ra Chungatya'), Pratap Singh Barhat, Rao Gopal Singh Kharwa; Newspapers: Rajasthan Kesari (Wardha), Naveen Rajasthan / Tarun Rajasthan (Ajmer), Pratap (Ganesh Shankar Vidyarthi — championed Bijolia).",
                "Peasant & Women Leaders: Anjana Devi Choudhary, Ratan Shastri, Janaki Devi Bajaj, Narayani Devi Verma, Kali Bai (Rastapal, Dungarpur — sacrificed life saving teacher Sengabhai)."
            )
        ),
        ExamFactTopic(
            id = "cet_grad_rj_geo_agro_climate",
            subject = "State Special",
            topic = "RSSB CET Grad: Agro-Climatic Zones, Soils, Drainage & Minerals",
            level = "State",
            examTags = listOf("RSSB", "CET", "CET Grad", "RPSC", "Patwari", "Forester"),
            facts = listOf(
                "10 Agro-Climatic Zones: Rajasthan is divided into 10 zones (IA Arid Western Plain to V Humid South-Eastern Plain); Zone IC (Hyper Arid Partially Irrigated) is the largest, Zone IVB (Humid Southern Plain) is the smallest.",
                "Major Soil Types (USDA & Traditional): Aridisols/Entisols (Thar sandy soils), Inceptisols (Aravalli foothills), Alfisols (Eastern alluvial plains), Vertisols (Hadoti black cotton soil — Kota/Bundi/Baran/Jhalawar).",
                "3 Drainage Systems: Inland drainage (~60% — Luni, Ghaggar, Kantli, Sabi, Ruparel), Arabian Sea (~17% — Mahi, Sabarmati, West Banas), Bay of Bengal (~23% — Chambal, Banas, Gambhir, Banganga).",
                "Koppen Climate Classification: BWhw (Thar arid — Jaisalmer/Bikaner/Ganganagar), BShw (Semi-arid steppe — Jodhpur/Nagaur/Sikar/Jalore), Cwg (Humid/Sub-humid eastern plains — Jaipur/Alwar/Bharatpur), Aw (Tropical wet-dry — Dungarpur/Banswara/Jhalawar/Hadoti).",
                "Forests & Regions: Dry Tropical Teak (Southern RJ), Dhok / Anogeissus pendula (most widespread tree in RJ), Tropical Thorn (Thar — Khejri, Rohida, Ker, Phog). Grasslands: 'Sevan' grass (Lasiurus sindicus, Jaisalmer — protein-rich, Godawan habitat)."
            )
        ),
        ExamFactTopic(
            id = "cet_grad_english_hindi",
            subject = "English & Laws",
            topic = "RSSB CET Grad: Official Hindi Terms & Advanced English Rules",
            level = "State",
            examTags = listOf("RSSB", "CET", "CET Grad", "LDC", "Junior Accountant"),
            facts = listOf(
                "High-Frequency Administrative Terms (English → Hindi): Gazette = राजपत्र, Memorandum = ज्ञापन, Notification = अधिसूचना, Affidavit = शपथ-पत्र, Tender = निविदा, Quorum = गणपूर्ति, Adjournment = स्थगन, Audit = लेखा-परीक्षा, Endorsement = पृष्ठांकन, Deputation = प्रतिनियुक्ति.",
                "Active → Passive Core Rules: Simple Present (is/am/are + V3), Present Continuous (is/am/are + being + V3), Present Perfect (has/have + been + V3), Simple Past (was/were + V3), Modals (modal + be + V3).",
                "Direct → Indirect Narration: Reporting verb in past shifts tense back (V1 → V2, is/are → was/were, has/have → had, will → would, can → could). Universal truths remain unchanged.",
                "Conditional Sentences: Type 1 (If + present, will + V1), Type 2 (If + past/were, would + V1), Type 3 (If + had + V3, would have + V3).",
                "Hindi Letter Formats: अर्ध-शासकीय पत्र (Demi-Official — friendly tone, written person-to-person using 'प्रिय श्री...'), परिपत्र (Circular — sent to multiple offices), अधिसूचना (Notification — published in Gazette)."
            )
        ),
        ExamFactTopic(
            id = "cet_grad_quant_di_sci",
            subject = "Quant & Reasoning",
            topic = "RSSB CET Grad: Data Interpretation, Probability, Sets & Tech",
            level = "State",
            examTags = listOf("RSSB", "CET", "CET Grad", "Patwari", "VDO", "NTPC"),
            facts = listOf(
                "Data Interpretation (DI): Pie chart 100% = 360° (so 1% = 3.6°). Always approximate ratios before long division when options are well-spaced.",
                "Permutation, Combination & Probability: nPr = n!/(n−r)! (order matters); nCr = n!/[r!(n−r)!] (selection). Probability = Favourable / Total outcomes (0 ≤ P(E) ≤ 1; P(E) + P(E') = 1).",
                "Ratio, Mixture & Alligation: Alligation rule finds mixing ratio = (Dearer − Mean) : (Mean − Cheaper). Mean proportion of a, b = √(ab); Third proportion = b²/a.",
                "Everyday Science & Tech for CET Grad: Optical fibre works on Total Internal Reflection (TIR). Biogas is primarily Methane (CH₄). LPG = Propane + Butane (smell: Ethyl mercaptan). Acid rain = SO₂ + NOₓ.",
                "Space, Biotech & Computing: CRISPR-Cas9 (gene editing), mRNA vaccines, 5G frequency bands (sub-6 GHz & mmWave), Cloud models (IaaS, PaaS, SaaS), Blockchain (distributed immutable ledger)."
            )
        )
    )

    val papers: List<PastQuestionPaper> = listOf(
        PastQuestionPaper(
            id = "rrb_ntpc_cbt_grad_pyq",
            examName = "RRB NTPC (CBT-1 & CBT-2) Practice Archive",
            year = "2021–2024",
            scope = "National",
            subject = "Railways GK, Science, Quant & Reasoning",
            positiveMarks = 1f,
            negativeMarks = 0.33f,
            questions = listOf(
                PastPaperQuestion(1, "India's first passenger train (16 April 1853) ran between which two stations?", listOf("Howrah to Hooghly", "Bori Bunder to Thane", "Madras to Arcot", "Delhi to Agra"), 1, "It covered 34 km from Bori Bunder (Bombay) to Thane with 400 passengers."),
                PastPaperQuestion(2, "What is the track width of Indian Broad Gauge railways?", listOf("1.000 m", "1.435 m", "1.676 m", "0.762 m"), 2, "Indian Broad Gauge is 1.676 m (5 ft 6 in); Standard Metro Gauge is 1.435 m."),
                PastPaperQuestion(3, "If the cost of 12 articles equals the selling price of 10 articles, what is the profit percentage?", listOf("16.67%", "20%", "25%", "30%"), 1, "Profit% = (12 − 10)/10 × 100 = 20%."),
                PastPaperQuestion(4, "Which eye defect is corrected using a Concave (diverging) lens?", listOf("Hypermetropia", "Myopia", "Presbyopia", "Cataract"), 1, "Myopia (near-sightedness) focuses images in front of the retina; concave lens pushes focus back onto the retina."),
                PastPaperQuestion(5, "What is the angle between the hour hand and minute hand of a clock at 3:30?", listOf("60°", "75°", "85°", "90°"), 1, "Angle = |30(3) − 5.5(30)| = |90 − 165| = 75°."),
                PastPaperQuestion(6, "Which UN specialized agency has its headquarters in Paris, France?", listOf("WHO", "UNESCO", "FAO", "IMF"), 1, "UNESCO (education, science & culture) is headquartered in Paris."),
                PastPaperQuestion(7, "1 kilowatt-hour (kWh) of electrical energy equals how many Joules?", listOf("3.6 × 10³ J", "3.6 × 10⁵ J", "3.6 × 10⁶ J", "1.0 × 10⁶ J"), 2, "1000 W × 3600 s = 3,600,000 J = 3.6 × 10⁶ J."),
                PastPaperQuestion(8, "Which chemical compound is commonly known as 'Baking Soda'?", listOf("Na₂CO₃", "NaHCO₃", "CaOCl₂", "NaOH"), 1, "Sodium bicarbonate / hydrogen carbonate (NaHCO₃) is Baking Soda."),
                PastPaperQuestion(9, "Which indigenous Automatic Train Protection (ATP) system was developed by Indian Railways?", listOf("Tejas", "Kavach", "Netra", "Gati"), 1, "Kavach prevents collisions and signal passing at danger (SPAD)."),
                PastPaperQuestion(10, "In a leap year, how many 'odd days' exist beyond complete weeks?", listOf("0", "1", "2", "3"), 2, "366 = 52 weeks × 7 + 2 odd days.")
            )
        ),
        PastQuestionPaper(
            id = "rssb_cet_grad_level_pyq",
            examName = "RSSB CET (Graduation Level) Full Practice Paper",
            year = "2023–2024",
            scope = "State",
            subject = "Rajasthan Economy, Literature, Geo & Official Terms",
            positiveMarks = 2f,
            negativeMarks = 0f,
            questions = listOf(
                PastPaperQuestion(1, "Into how many Agro-Climatic Zones is Rajasthan officially divided?", listOf("6", "8", "10", "12"), 2, "Rajasthan has 10 Agro-Climatic Zones ranging from arid Zone IA to humid Zone V."),
                PastPaperQuestion(2, "Which literary work by Prithviraj Rathore was praised by Dursa Adha as the '5th Veda and 19th Purana'?", listOf("Prithviraj Raso", "Veli Krisan Rukmani Ri", "Vansha Bhaskar", "Kanhadade Prabandh"), 1, "Written in Dingal style by Prithviraj Rathore of Bikaner during Akbar's court."),
                PastPaperQuestion(3, "Which is the ONLY tribe of Rajasthan included in the Particularly Vulnerable Tribal Group (PVTG) list?", listOf("Bhil", "Garasia", "Sahariya", "Damor"), 2, "The Sahariya tribe (concentrated in Shahbad/Kishanganj of Baran district) is Rajasthan's sole PVTG."),
                PastPaperQuestion(4, "In Rajasthan's official Hindi terminology, what is the equivalent of 'Notification'?", listOf("ज्ञापन", "परिपत्र", "अधिसूचना", "पृष्ठांकन"), 2, "Notification = अधिसूचना; Circular = परिपत्र; Memorandum = ज्ञापन; Endorsement = पृष्ठांकन."),
                PastPaperQuestion(5, "In Koppen's climate classification, 'BWhw' represents which region of Rajasthan?", listOf("Hadoti Plateau", "Eastern Plains", "Thar Arid Desert (Jaisalmer/Bikaner)", "Southern Dungarpur–Banswara"), 2, "BWhw represents hot arid desert climate; Aw represents tropical wet-dry south."),
                PastPaperQuestion(6, "Who is the celebrated author of 'Batan Ri Phulwari' (folk tales collection of Rajasthan)?", listOf("Chand Bardai", "Vijaydan Detha", "Kanhaiyalal Sethia", "Suryamal Mishran"), 1, "Padma Shri Vijaydan Detha ('Bijji') from Borunda authored Batan Ri Phulwari."),
                PastPaperQuestion(7, "Optical fibre communication works on the physical principle of:", listOf("Dispersion", "Refraction only", "Total Internal Reflection (TIR)", "Diffraction"), 2, "Light stays trapped inside the high-refractive-index core via repeated Total Internal Reflection."),
                PastPaperQuestion(8, "In a pie chart representing 100%, what central angle corresponds to a 15% budget share?", listOf("36°", "45°", "54°", "60°"), 2, "1% = 3.6° ⇒ 15% × 3.6° = 54°."),
                PastPaperQuestion(9, "Which grass of western Rajasthan (Jaisalmer) is protein-rich and provides habitat for the Godawan?", listOf("Khas", "Sevan", "Bans", "Doob"), 1, "Sevan grass (Lasiurus sindicus) thrives in arid sandy tracts of Jaisalmer."),
                PastPaperQuestion(10, "In the Pachpadra Refinery joint venture, what is the equity share of HPCL vs Government of Rajasthan?", listOf("50% : 50%", "60% : 40%", "74% : 26%", "80% : 20%"), 2, "HPCL holds 74% equity and the Rajasthan State Government holds 26%.")
            )
        )
    )

    val expectedSets: List<ExpectedExamSet> = listOf(
        ExpectedExamSet(
            id = "exp_rrb_ntpc_dedicated",
            examName = "RRB NTPC (CBT-1 & CBT-2) Dedicated Set",
            category = "National",
            targetCycle = "Next Paper 2025–26",
            positiveMarks = 1f,
            negativeMarks = 0.33f,
            trendSummary = "High weightage on Railways modernization (Vande Bharat/Kavach/DFC), CI–SI & Mensuration, Clocks/Syllogism, Periodic trends, and UN agency HQs.",
            highYieldTopics = listOf("Railways GK & Kavach", "CI/SI & Trains", "Clocks & Calendars", "Optics & Acids", "UN Agencies & Days"),
            questions = listOf(
                ExpectedQuestionItem(1, "Railways GK", "VERY HIGH", "Where is the Integral Coach Factory (ICF), manufacturer of Vande Bharat Express trains, located?", listOf("Kapurthala", "Perambur (Chennai)", "Varanasi", "Raebareli"), 1, "ICF Perambur in Chennai builds India's flagship Vande Bharat semi-high-speed trainsets."),
                ExpectedQuestionItem(2, "Quant", "VERY HIGH", "A train 150 m long passes a pole in 10 seconds. What is its speed in km/h?", listOf("45 km/h", "54 km/h", "60 km/h", "72 km/h"), 1, "Speed = 150/10 = 15 m/s; multiply by 18/5 = 54 km/h."),
                ExpectedQuestionItem(3, "Physics", "HIGH", "Which unit equals 1 Horsepower (HP)?", listOf("546 Watts", "646 Watts", "746 Watts", "1000 Watts"), 2, "1 mechanical horsepower (HP) = 746 Watts."),
                ExpectedQuestionItem(4, "Chemistry", "HIGH", "Which acid is present in an ant sting or nettle leaf sting?", listOf("Acetic acid", "Citric acid", "Formic (Methanoic) acid", "Tartaric acid"), 2, "Formic/methanoic acid (HCOOH) causes the burning sensation; neutralized with baking soda."),
                ExpectedQuestionItem(5, "Reasoning", "VERY HIGH", "How many times do the hands of a clock form a right angle (90°) in a full 24-hour day?", listOf("22 times", "24 times", "44 times", "48 times"), 2, "22 times in 12 hours, therefore 44 times in 24 hours."),
                ExpectedQuestionItem(6, "Biology", "HIGH", "Which metal atom sits at the centre of a Chlorophyll molecule?", listOf("Iron", "Copper", "Magnesium", "Zinc"), 2, "Magnesium (Mg) is central in chlorophyll; Iron (Fe) is central in haemoglobin."),
                ExpectedQuestionItem(7, "Static GK", "HIGH", "The headquarters of the Food and Agriculture Organization (FAO) is located in:", listOf("Geneva", "Paris", "Rome", "Vienna"), 2, "FAO is headquartered in Rome, Italy."),
                ExpectedQuestionItem(8, "Quant", "HIGH", "For a sum of ₹10,000 at 10% p.a. for 2 years, what is the difference between Compound Interest and Simple Interest?", listOf("₹50", "₹100", "₹150", "₹200"), 1, "CI − SI = P(R/100)² = 10,000 × (10/100)² = ₹100.")
            )
        ),
        ExpectedExamSet(
            id = "exp_rssb_cet_grad_dedicated",
            examName = "RSSB CET (Graduation Level) Dedicated Set",
            category = "RSSB Rajasthan",
            targetCycle = "Next Paper 2025–26",
            positiveMarks = 2f,
            negativeMarks = 0f,
            trendSummary = "Graduation-level CET emphasizes Rajasthan Economic Review, Koppen zones, Agro-climatic divisions, Dingal/Rajasthani classics, administrative Hindi terms, and DI.",
            highYieldTopics = listOf("Economic Review", "Agro-Climatic & Koppen", "Literature & Tribes", "Official Hindi Terms", "DI & Tech"),
            questions = listOf(
                ExpectedQuestionItem(1, "Rajasthan Polity/Econ", "VERY HIGH", "Which sector contributes the LARGEST share to Rajasthan's Gross State Value Added (GSVA)?", listOf("Agriculture", "Industry", "Services", "Mining alone"), 2, "The Services sector consistently accounts for the largest share (~44–46%), followed by Industry and Agriculture."),
                ExpectedQuestionItem(2, "Geography", "VERY HIGH", "Under Koppen's climate classification, 'Aw' characterizes which part of Rajasthan?", listOf("Western Thar Desert", "Eastern Plains", "Southern Dungarpur, Banswara & Hadoti", "Shekhawati region"), 2, "Aw denotes tropical wet-dry savanna climate found in southern & south-eastern Rajasthan."),
                ExpectedQuestionItem(3, "Literature", "HIGH", "Which heroic poem written in 1903 by Kesari Singh Barhat discouraged Maharana Fateh Singh from attending the Delhi Durbar?", listOf("Prithviraj Raso", "Chetavni Ra Chungatya", "Vansha Bhaskar", "Hammir Raso"), 1, "13 fiery couplets (Sorthas) titled 'Chetavni Ra Chungatya' awakened Mewar's self-respect."),
                ExpectedQuestionItem(4, "Official Hindi", "VERY HIGH", "What is the standard official Hindi translation of 'Affidavit'?", listOf("निविदा", "शपथ-पत्र", "स्थगन", "गणपूर्ति"), 1, "Affidavit = शपथ-पत्र; Tender = निविदा; Adjournment = स्थगन; Quorum = गणपूर्ति."),
                ExpectedQuestionItem(5, "Geography", "HIGH", "Approximately what percentage of Rajasthan's river drainage belongs to the 'Inland Drainage' system?", listOf("17%", "23%", "40%", "60%"), 3, "Roughly 60% of Rajasthan's drainage is inland (e.g., Ghaggar, Kantli, Sabi, Ruparel)."),
                ExpectedQuestionItem(6, "English Grammar", "HIGH", "Identify the correct conditional form: 'If he ___ harder, he would have cleared the exam.'", listOf("studied", "has studied", "had studied", "studies"), 2, "Type 3 conditional uses: If + had + V3, ... would have + V3."),
                ExpectedQuestionItem(7, "History", "HIGH", "Which archaeological site in Bhilwara district yielded the oldest evidence of animal domestication in Rajasthan?", listOf("Ahar", "Bagor", "Bairat", "Balathal"), 1, "Bagor (on the Kothari river, Bhilwara) is India's premier Mesolithic domestication site."),
                ExpectedQuestionItem(8, "Tech & Science", "TRENDING", "Which gene-editing tool is widely referred to as 'molecular scissors'?", listOf("mRNA-2", "CRISPR-Cas9", "PCR-Tag", "Bluetooth Mesh"), 1, "CRISPR-Cas9 allows precise editing of DNA sequences in living cells.")
            )
        )
    )
}
