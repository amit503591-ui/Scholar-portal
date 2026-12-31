package com.example.data

import com.example.data.model.ExamFactTopic

val FACT_SUBJECTS = listOf(
    "All",
    "Polity",
    "History",
    "Geography",
    "Economy",
    "Science & Tech",
    "Quant & Reasoning",
    "Static GK",
    "English & Laws",
    "Computer & IT",
    "Pedagogy",
    "State Special"
)

val FACT_LEVELS = listOf("All", "National", "State")

object ExamFactsCatalog {
    val allTopics: List<ExamFactTopic> = listOf(
        // --- POLITY & CONSTITUTION ---
        ExamFactTopic(
            id = "pol_articles",
            subject = "Polity",
            topic = "Must-Know Constitutional Articles",
            level = "Both",
            examTags = listOf("UPSC", "SSC CGL", "State PSC", "CDS", "RRB"),
            facts = listOf(
                "Article 14: Equality before the law and equal protection of the laws.",
                "Article 17: Abolition of untouchability and prohibition of its practice.",
                "Article 19: Six freedoms (speech, assembly, association, movement, residence, profession).",
                "Article 21: Protection of life and personal liberty; Article 21A mandates free education (6–14 yrs).",
                "Article 32: Right to Constitutional Remedies — called 'Heart and Soul' by Dr. B.R. Ambedkar (5 writs).",
                "Article 40: Organization of Village Panchayats (DPSP); Article 44: Uniform Civil Code.",
                "Article 51A: Fundamental Duties (added by 42nd Amendment, 1976; 11th added by 86th Amendment).",
                "Article 110: Definition of Money Bill; Article 112: Annual Financial Statement (Union Budget).",
                "Article 280: Finance Commission; Article 324: Election Commission of India.",
                "Article 352 (National Emergency), Article 356 (President's Rule), Article 360 (Financial Emergency).",
                "Article 368: Power of Parliament to amend the Constitution."
            )
        ),
        ExamFactTopic(
            id = "pol_amendments",
            subject = "Polity",
            topic = "Landmark Constitutional Amendments & Schedules",
            level = "National",
            examTags = listOf("UPSC CSE", "SSC", "NDA/CDS", "State PSC"),
            facts = listOf(
                "42nd Amendment (1976, 'Mini Constitution'): Added Socialist, Secular, Integrity & Fundamental Duties.",
                "44th Amendment (1978): Made Right to Property a legal right (Art. 300A) instead of fundamental.",
                "52nd Amendment (1985): Added 10th Schedule (Anti-Defection Law).",
                "61st Amendment (1989): Lowered voting age from 21 years to 18 years.",
                "73rd & 74th Amendments (1992): Panchayati Raj (11th Schedule, 29 items) & Municipalities (12th Schedule, 18 items).",
                "86th Amendment (2002): Inserted Art. 21A (Right to Education).",
                "101st Amendment (2016): Introduced Goods and Services Tax (GST).",
                "106th Amendment (2023): Nari Shakti Vandan Adhiniyam — 33% reservation for women in Lok Sabha & State Assemblies.",
                "8th Schedule: Lists 22 officially recognized languages; 7th Schedule: Union, State & Concurrent Lists."
            )
        ),
        ExamFactTopic(
            id = "pol_bodies",
            subject = "Polity",
            topic = "Constitutional vs Statutory Bodies",
            level = "Both",
            examTags = listOf("UPSC", "IBPS", "UPPSC", "BPSC", "MPSC"),
            facts = listOf(
                "Constitutional: Election Commission (Art. 324), CAG (Art. 148), UPSC/SPSC (Art. 315), Finance Commission (Art. 280), Attorney General (Art. 76).",
                "Statutory: NHRC, CVC, Lokpal, SEBI, TRAI, RBI (RBI Act, 1934), Competition Commission of India.",
                "Non-Constitutional / Executive: NITI Aayog (formed 1 Jan 2015, replaced Planning Commission).",
                "Lok Sabha max strength (current elected): 543; Rajya Sabha max strength: 250 (12 nominated by President).",
                "Minimum age: 25 yrs (LS/Vidhan Sabha), 30 yrs (RS/Vidhan Parishad), 35 yrs (President/Governor/VP)."
            )
        ),

        // --- HISTORY & CULTURE ---
        ExamFactTopic(
            id = "his_ancient",
            subject = "History",
            topic = "Ancient India & Indus Valley to Guptas",
            level = "Both",
            examTags = listOf("UPSC", "SSC", "RRB NTPC", "State PSC"),
            facts = listOf(
                "Indus Valley major sites: Harappa (Ravi, Daya Ram Sahni 1921), Mohenjodaro (Indus, R.D. Banerji 1922), Lothal (dockyard, Gujarat), Dholavira (water conservation).",
                "Four Buddhist Councils: 1st Rajgriha (Ajatashatru), 2nd Vaishali (Kalashoka), 3rd Pataliputra (Ashoka), 4th Kashmir (Kanishka).",
                "Mauryan Empire: Chandragupta Maurya (mentor Chanakya/Kautilya, Arthashastra); Ashoka's Kalinga War (261 BCE, Rock Edict XIII).",
                "Gupta Period ('Golden Age'): Aryabhata (zero & Earth's rotation), Kalidasa, Sushruta (surgery), Samudragupta ('Napoleon of India').",
                "Sangam Literature (Tamil Nadu): Chera, Chola, Pandya dynasties; Tolkappiyam (oldest Tamil grammar)."
            )
        ),
        ExamFactTopic(
            id = "his_modern",
            subject = "History",
            topic = "Indian Freedom Struggle Timeline (1857–1947)",
            level = "Both",
            examTags = listOf("UPSC", "SSC", "NDA/CDS", "TET", "State PSC"),
            facts = listOf(
                "1857 Revolt: Started at Meerut (10 May); leaders included Rani Lakshmibai (Jhansi), Nana Saheb (Kanpur), Kunwar Singh (Bihar), Begum Hazrat Mahal (Awadh).",
                "1885: Indian National Congress founded in Bombay by A.O. Hume; first President W.C. Bonnerjee.",
                "1905: Partition of Bengal (Lord Curzon) & Swadeshi Movement; 1906: Muslim League formed at Dhaka.",
                "1917: Champaran Satyagraha (Gandhi's first civil disobedience in India); 1919: Jallianwala Bagh Massacre & Rowlatt Act.",
                "1920: Non-Cooperation Movement; 1930: Dandi March / Salt Satyagraha (Civil Disobedience).",
                "1942: Quit India Movement ('Do or Die'); 1946: Cabinet Mission Plan; 1947: Indian Independence Act."
            )
        ),
        ExamFactTopic(
            id = "his_medieval",
            subject = "History",
            topic = "Medieval India, Bhakti & Architecture",
            level = "Both",
            examTags = listOf("SSC", "State PSC", "CUET", "Railways"),
            facts = listOf(
                "Delhi Sultanate dynasties (order): Slave (Mamluk) → Khilji → Tughlaq → Sayyid → Lodi.",
                "Battles of Panipat: 1st (1526, Babur vs Ibrahim Lodi), 2nd (1556, Akbar vs Hemu), 3rd (1761, Ahmad Shah Abdali vs Marathas).",
                "Battle of Plassey (1757) & Battle of Buxar (1764) laid the foundation of British rule in India.",
                "Chola Empire: Brihadeeswarar Temple (Thanjavur, Rajaraja I), famous for bronze Nataraja & local village self-governance.",
                "Major Bhakti saints: Kabir, Guru Nanak, Mirabai, Tulsidas, Ramanuja, Shankaracharya (Advaita Vedanta)."
            )
        ),

        // --- GEOGRAPHY & ENVIRONMENT ---
        ExamFactTopic(
            id = "geo_rivers",
            subject = "Geography",
            topic = "Indian Rivers, Passes & Physiography",
            level = "Both",
            examTags = listOf("UPSC", "SSC", "RRB", "State PSC"),
            facts = listOf(
                "Himalayan rivers: Indus, Ganga (longest in India, ~2,525 km), Brahmaputra (called Tsangpo in Tibet, Jamuna in Bangladesh).",
                "Peninsular East-flowing rivers: Godavari ('Dakshin Ganga'), Krishna, Kaveri, Mahanadi (form deltas in Bay of Bengal).",
                "West-flowing rivers forming estuaries: Narmada & Tapi (flow through rift valleys into Arabian Sea).",
                "Important Mountain Passes: Zoji La (Ladakh), Rohtang & Shipki La (Himachal), Nathu La & Jelep La (Sikkim), Lipulekh (Uttarakhand).",
                "Tropic of Cancer (23°30'N) passes through 8 Indian states: Gujarat, Rajasthan, MP, Chhattisgarh, Jharkhand, West Bengal, Tripura, Mizoram.",
                "Standard Meridian of India: 82°30'E passes near Mirzapur (UP) — IST is UTC +5:30."
            )
        ),
        ExamFactTopic(
            id = "geo_env",
            subject = "Geography",
            topic = "Environment, National Parks & Climate Treaties",
            level = "National",
            examTags = listOf("UPSC CSE", "IFoS", "State PSC", "NET"),
            facts = listOf(
                "Ramsar Convention (1971, Iran): Wetland conservation; Montreux Record tracks threatened sites.",
                "Montreal Protocol (1987): Phasing out ozone-depleting substances (CFCs); Kyoto Protocol (1997): GHG cuts.",
                "Paris Agreement (2015, COP21): Limit global warming well below 2°C (aiming for 1.5°C).",
                "Notable National Parks: Jim Corbett (first, UK), Kaziranga (one-horned rhino, Assam), Gir (Asiatic lion, Gujarat), Sundarbans (WB), Keibul Lamjao (only floating park, Manipur).",
                "Project Tiger launched in 1973; Project Elephant in 1992; Wildlife Protection Act enacted in 1972."
            )
        ),

        // --- ECONOMY & BANKING ---
        ExamFactTopic(
            id = "eco_rbi",
            subject = "Economy",
            topic = "RBI Monetary Policy, Inflation & GDP Terms",
            level = "National",
            examTags = listOf("IBPS PO/Clerk", "SBI", "RBI Grade B", "UPSC", "SSC"),
            facts = listOf(
                "RBI established on 1 April 1935 (Hilton Young Commission); nationalized in 1949; HQ Mumbai.",
                "Repo Rate: Rate at which RBI lends short-term funds to banks; Reverse Repo/SDF absorbs excess liquidity.",
                "CRR (Cash Reserve Ratio): Mandatory cash kept by banks with RBI (no interest). SLR: Liquid assets kept by bank itself.",
                "Monetary Policy Committee (MPC): 6 members (3 RBI + 3 Govt), headed by RBI Governor; inflation target 4% ± 2% (CPI).",
                "GDP = C + I + G + (X − M); GNP = GDP + Net Factor Income from Abroad (NFIA).",
                "Fiscal Deficit = Total Expenditure − Total Receipts (excluding borrowings); FRBM Act targets fiscal discipline."
            )
        ),
        ExamFactTopic(
            id = "eco_schemes",
            subject = "Economy",
            topic = "Banking Committees, Budgets & Global Bodies",
            level = "National",
            examTags = listOf("Banking", "SSC", "UPSC", "EPFO"),
            facts = listOf(
                "Bretton Woods Twins (1944): IMF (balance of payments stability) & World Bank (long-term development).",
                "WTO (est. 1995, Marrakesh Agreement, HQ Geneva) replaced GATT.",
                "Direct Taxes: Income Tax, Corporate Tax, Capital Gains. Indirect Tax: GST (CGST, SGST, IGST).",
                "Basel III norms: International banking standards for capital adequacy (CAR/CRAR) & liquidity risk.",
                "Key Committees: Narasimham (Banking reforms), Urjit Patel (MPC framework), Kelkar (FRBM/Tax), Sarkaria (Centre-State)."
            )
        ),

        // --- GENERAL SCIENCE & TECH ---
        ExamFactTopic(
            id = "sci_physics",
            subject = "Science & Tech",
            topic = "Physics SI Units, Laws & Optics",
            level = "Both",
            examTags = listOf("RRB ALP/NTPC", "SSC", "NEET", "NDA", "State PSC"),
            facts = listOf(
                "SI Units: Force (Newton), Work/Energy (Joule), Power (Watt), Pressure (Pascal), Frequency (Hertz), Electric Charge (Coulomb), Resistance (Ohm).",
                "Newton's Laws: 1st = Inertia, 2nd = F = ma, 3rd = Equal & opposite reaction.",
                "Ohm's Law: V = IR; Power P = VI = I²R = V²/R.",
                "Myopia (nearsightedness) corrected by concave lens; Hypermetropia (farsightedness) by convex lens.",
                "Speed of light in vacuum: ~3 × 10⁸ m/s; Sound cannot travel in vacuum (fastest in solids)."
            )
        ),
        ExamFactTopic(
            id = "sci_bio_chem",
            subject = "Science & Tech",
            topic = "Biology Vitamins, Blood Groups & Chemistry Essentials",
            level = "Both",
            examTags = listOf("SSC", "RRB", "NEET", "CDS", "State Police/TET"),
            facts = listOf(
                "Fat-soluble vitamins: A, D, E, K. Water-soluble vitamins: B-complex & C.",
                "Deficiencies: Vit A (Night blindness), B1 (Beriberi), C (Scurvy), D (Rickets), K (Delayed clotting), Iron (Anemia), Iodine (Goitre).",
                "Universal blood donor: O negative; Universal recipient: AB positive. Normal human blood pH: 7.35–7.45.",
                "Cell organelles: Mitochondria ('powerhouse', ATP), Ribosomes (protein synthesis), Lysosomes ('suicidal bags').",
                "Common formulas: Baking soda (NaHCO₃), Washing soda (Na₂CO₃), Bleaching powder (CaOCl₂), Plaster of Paris (CaSO₄·½H₂O).",
                "ISRO HQ: Bengaluru (est. 1969). Chandrayaan-3 landed near Moon's south pole (23 Aug 2023 — National Space Day)."
            )
        ),

        // --- QUANT & REASONING ---
        ExamFactTopic(
            id = "quant_core",
            subject = "Quant & Reasoning",
            topic = "High-Speed Quantitative Aptitude Formulas",
            level = "Both",
            examTags = listOf("SSC CGL/CHSL", "IBPS", "RRB", "CSAT", "CAT/Placement"),
            facts = listOf(
                "Percentage ↔ Fraction: 1/6 = 16.67%, 1/7 = 14.28%, 1/8 = 12.5%, 1/9 = 11.11%, 1/11 = 9.09%, 1/12 = 8.33%.",
                "CI − SI for 2 years = P(r/100)²; Successive % change = a + b + (ab/100).",
                "Average speed for equal distances at x & y = 2xy / (x + y).",
                "Algebra: (a + b)² = a² + b² + 2ab; a³ + b³ = (a + b)(a² − ab + b²); a³+b³+c³−3abc = 0 when a+b+c = 0.",
                "Trigonometry: sin²θ + cos²θ = 1; 1 + tan²θ = sec²θ; 1 + cot²θ = cosec²θ.",
                "Clock angle between hands: |30H − 5.5M| degrees. Boats: Downstream = B + S, Upstream = B − S."
            )
        ),

        // --- STATIC GK & AWARDS ---
        ExamFactTopic(
            id = "gk_orgs",
            subject = "Static GK",
            topic = "International Organizations, Awards & Sports",
            level = "National",
            examTags = listOf("SSC", "RRB", "Banking", "Defence", "CUET"),
            facts = listOf(
                "UN HQ: New York (6 principal organs; ICJ is in The Hague, Netherlands). UN Day: 24 October.",
                "WHO, ILO, WTO, WIPO, ITU: Geneva; UNESCO, OECD: Paris; FAO, WFP: Rome; IAEA: Vienna.",
                "Bharat Ratna (est. 1954): Highest civilian award; Param Vir Chakra: Highest wartime gallantry award.",
                "Nobel Prizes (since 1901): Physics, Chemistry, Medicine, Literature, Economics (Stockholm); Peace (Oslo).",
                "Classical Dances of India (8): Bharatanatyam (TN), Kathak (North), Kathakali & Mohiniyattam (Kerala), Kuchipudi (AP), Odissi (Odisha), Manipuri (Manipur), Sattriya (Assam)."
            )
        ),

        // --- ENGLISH & LEGAL ---
        ExamFactTopic(
            id = "eng_grammar",
            subject = "English & Laws",
            topic = "High-Frequency Grammar Rules & Legal Maxims",
            level = "National",
            examTags = listOf("SSC", "IBPS", "NDA/CDS", "CLAT", "Judiciary"),
            facts = listOf(
                "Subject-Verb: 'Neither...nor' / 'Either...or' agree with the NEAREST subject; 'Each/Every/None' take singular verbs.",
                "Since = exact point in time (since 2020); For = duration (for 3 years).",
                "Key Legal Maxims: Audi alteram partem (hear the other side), Habeas corpus (produce the body), Ignorantia juris non excusat (ignorance of law is no excuse).",
                "Indian criminal law overhaul (2024): BNS replaced IPC, BNSS replaced CrPC, BSA replaced Indian Evidence Act."
            )
        ),

        // --- STATE-SPECIFIC EXAMS ---
        ExamFactTopic(
            id = "st_north",
            subject = "State Special",
            topic = "UP, Bihar, MP & Rajasthan State PSC Quick Facts",
            level = "State",
            examTags = listOf("UPPSC", "BPSC", "MPPSC", "RPSC", "State Police"),
            facts = listOf(
                "Uttar Pradesh (UPPSC): Capital Lucknow; High Court Prayagraj (bench Lucknow); Dudhwa National Park; highest Lok Sabha seats (80); major rivers Ganga, Yamuna, Gomti, Ghaghara.",
                "Bihar (BPSC): Capital Patna; High Court Patna; Valmiki Tiger Reserve; ancient Nalanda & Vikramshila universities; river Kosi ('Sorrow of Bihar'), Son, Gandak.",
                "Madhya Pradesh (MPPSC): Capital Bhopal; High Court Jabalpur; 'Tiger State' (Kanha, Bandhavgarh, Pench, Panna); Narmada & Chambal rivers; Khajuraho & Sanchi Stupa (UNESCO).",
                "Rajasthan (RPSC): Capital Jaipur; High Court Jodhpur; largest Indian state by area; Aravalli range (Guru Shikhar), Thar Desert, Keoladeo & Ranthambore parks."
            )
        ),
        ExamFactTopic(
            id = "st_west_east",
            subject = "State Special",
            topic = "Maharashtra, West Bengal, Gujarat & Odisha State Facts",
            level = "State",
            examTags = listOf("MPSC", "WBCS", "GPSC", "OPSC", "State TET"),
            facts = listOf(
                "Maharashtra (MPSC): Capital Mumbai (winter Nagpur); High Court Bombay; Ajanta, Ellora & Elephanta Caves (UNESCO); Godavari originates at Trimbakeshwar; Lonar crater lake.",
                "West Bengal (WBCS): Capital Kolkata; High Court Calcutta (oldest, 1862); Sundarbans delta, Darjeeling hills, Shantiniketan; river Damodar ('Sorrow of Bengal').",
                "Gujarat (GPSC): Longest coastline in India; Gir National Park, Rann of Kutch, Statue of Unity (Narmada), Lothal & Dholavira (Indus sites).",
                "Odisha (OPSC): Capital Bhubaneswar; High Court Cuttack; Konark Sun Temple, Jagannath Puri, Chilika Lake (largest brackish lagoon), Hirakud Dam (Mahanadi)."
            )
        ),
        ExamFactTopic(
            id = "st_south",
            subject = "State Special",
            topic = "Tamil Nadu, Karnataka, Kerala, Telangana & AP Facts",
            level = "State",
            examTags = listOf("TNPSC", "KPSC", "Kerala PSC", "TSPSC", "APPSC"),
            facts = listOf(
                "Tamil Nadu (TNPSC): Capital Chennai; Sangam heritage, Mahabalipuram & Great Living Chola Temples (UNESCO), Nilgiri Biosphere, Kaveri delta, Kudankulam.",
                "Karnataka (KPSC): Capital Bengaluru; High Court Bengaluru; Hampi & Pattadakal (UNESCO), Western Ghats, Jog Falls (Sharavathi), Bandipur & Nagarhole reserves.",
                "Kerala (Kerala PSC): Capital Thiruvananthapuram; High Court Ernakulam; highest literacy rate historically, Periyar & Silent Valley parks, Vembanad backwaters, Kathakali.",
                "Telangana (TSPSC) & AP (APPSC): Formed 2014 (AP Reorganisation Act); Hyderabad (Charminar, Golconda), Amaravati/Visakhapatnam, Godavari & Krishna basins, Araku Valley, Sriharikota (SHAR)."
            )
        ),
        ExamFactTopic(
            id = "st_himalaya_ne",
            subject = "State Special",
            topic = "Punjab, Haryana, J&K, Uttarakhand & North-East Exams",
            level = "State",
            examTags = listOf("PPSC", "HPSC", "JKPSC", "UKPSC", "APSC"),
            facts = listOf(
                "Punjab & Haryana (PPSC/HPSC): Shared capital Chandigarh & shared High Court; 'Land of Five Rivers' (Sutlej, Beas, Ravi, Chenab, Jhelum); Sultanpur National Park, Kurukshetra.",
                "Uttarakhand (UKPSC) & Himachal (HPPSC): Jim Corbett, Valley of Flowers, Nanda Devi, Tehri Dam (Bhagirathi); Great Himalayan National Park & Rohtang/Atal Tunnel.",
                "Assam & North-East (APSC/NPSC/MPSC): Kaziranga & Manas (Assam), Majuli (largest river island), Loktak Lake (Manipur), Hornbill Festival (Nagaland), Living Root Bridges (Meghalaya)."
            )
        ),

        // --- EXPANDED NATIONAL & STATE PACKS ---
        ExamFactTopic(
            id = "comp_it_basics",
            subject = "Computer & IT",
            topic = "Computer Architecture, Networking & Cyber Shortcuts",
            level = "Both",
            examTags = listOf("SSC CGL Tier II", "IBPS RRB/PO", "KVS/NVS", "State Exams"),
            facts = listOf(
                "Memory hierarchy (fastest → slowest): CPU Registers → L1/L2/L3 Cache → RAM (volatile) → SSD/HDD (non-volatile).",
                "OSI Model (7 layers): Physical, Data Link, Network (IP/Router), Transport (TCP/UDP), Session, Presentation, Application (HTTP/FTP/SMTP).",
                "Common Ports: HTTP (80), HTTPS (443), FTP (21), SSH (22), SMTP (25), DNS (53), POP3 (110).",
                "1 Byte = 8 bits; 1 KB = 1024 Bytes; 1 MB = 1024 KB; 1 GB = 1024 MB; 1 TB = 1024 GB.",
                "Key Shortcuts: Ctrl+Shift+Esc (Task Manager), Ctrl+Z (Undo), Ctrl+Y (Redo), Ctrl+H (Find & Replace), Win+L (Lock screen).",
                "Cybersecurity: Phishing (fake links), Ransomware (encrypts data for ransom), DDoS (traffic flood), Firewall (packet filter)."
            )
        ),
        ExamFactTopic(
            id = "pedagogy_tet",
            subject = "Pedagogy",
            topic = "Child Development, Learning Theories & NEP 2020",
            level = "Both",
            examTags = listOf("CTET", "UPTET", "REET", "STET", "KVS/DSSSB"),
            facts = listOf(
                "Jean Piaget's 4 Cognitive Stages: Sensorimotor (0–2), Preoperational (2–7), Concrete Operational (7–11), Formal Operational (11+).",
                "Lev Vygotsky: Zone of Proximal Development (ZPD), Scaffolding, and More Knowledgeable Other (MKO).",
                "Lawrence Kohlberg: 3 levels of moral development — Pre-conventional, Conventional, Post-conventional.",
                "Howard Gardner: Theory of Multiple Intelligences (linguistic, logical, spatial, musical, kinesthetic, interpersonal, intrapersonal, naturalistic).",
                "Bloom's Taxonomy (revised): Remember → Understand → Apply → Analyze → Evaluate → Create.",
                "NEP 2020 school structure: 5+3+3+4 (Foundational, Preparatory, Middle, Secondary); RTE Act 2009 guarantees free schooling ages 6–14."
            )
        ),
        ExamFactTopic(
            id = "pol_sc_cases",
            subject = "Polity",
            topic = "Landmark Supreme Court Judgments",
            level = "National",
            examTags = listOf("UPSC CSE", "CLAT", "Judiciary", "State PSC"),
            facts = listOf(
                "Kesavananda Bharati Case (1973): Established the Basic Structure Doctrine — Parliament cannot destroy core constitutional identity.",
                "Maneka Gandhi Case (1978): Expanded Article 21 ('procedure established by law' must be fair, just, and reasonable).",
                "S.R. Bommai Case (1994): Curbed misuse of Article 356 (President's Rule) and affirmed federalism & secularism.",
                "K.S. Puttaswamy Case (2017): Declared Right to Privacy a Fundamental Right under Article 21.",
                "Indra Sawhney Case (1992): Upheld 27% OBC reservation, introduced creamy layer rule, and capped total reservation at 50%.",
                "Vishaka Case (1997): Laid down guidelines against workplace sexual harassment (later codified in POSH Act 2013)."
            )
        ),
        ExamFactTopic(
            id = "sci_space_def",
            subject = "Science & Tech",
            topic = "Space Missions, Defence & Nobel Discoveries",
            level = "National",
            examTags = listOf("UPSC", "CDS/AFCAT", "NDA", "RRB", "SSC"),
            facts = listOf(
                "ISRO Launch Vehicles: PSLV ('Workhorse'), GSLV Mk-III / LVM3 (heavy lift), SSLV (small satellites).",
                "Aditya-L1: India's first solar observatory mission placed at Lagrange Point L1 (~1.5 million km from Earth).",
                "Indian Missile Programme (IGMDP): Prithvi (surface-to-surface), Agni (ballistic), Trishul & Akash (surface-to-air), Nag (anti-tank).",
                "DNA double helix: Watson & Crick (1953, with Rosalind Franklin's X-ray data). Penicillin: Alexander Fleming (1928).",
                "Periodic Table basics: Lightest metal Lithium (Li); liquid metal Mercury (Hg); liquid non-metal Bromine (Br); hardest natural substance Diamond."
            )
        ),
        ExamFactTopic(
            id = "geo_world",
            subject = "Geography",
            topic = "World Straits, Ocean Currents & Climate Zones",
            level = "National",
            examTags = listOf("UPSC", "NDA/CDS", "CUET", "State PSC"),
            facts = listOf(
                "Key Straits: Strait of Malacca (Indian ↔ South China Sea), Strait of Hormuz (Persian Gulf ↔ Arabian Sea), Bab-el-Mandeb (Red Sea ↔ Gulf of Aden), Palk Strait (India ↔ Sri Lanka).",
                "Warm Currents: Gulf Stream, Kuroshio, Brazil Current. Cold Currents: Humboldt/Peru, Labrador, Benguela, Oyashio.",
                "Atmospheric Layers (ground up): Troposphere (weather) → Stratosphere (ozone layer) → Mesosphere → Thermosphere (auroras) → Exosphere.",
                "Longest Mountain Chain: Andes (South America). Highest Peak: Mt. Everest (8,848.86 m). Deepest Trench: Mariana Trench.",
                "Equator passes through 13 countries across South America, Africa, and Asia (including Ecuador, Kenya, Indonesia)."
            )
        ),
        ExamFactTopic(
            id = "eco_agri_ins",
            subject = "Economy",
            topic = "Agriculture, Insurance & Five-Year Plan Highlights",
            level = "Both",
            examTags = listOf("NABARD", "IBPS AFO", "LIC AAO", "UPSC", "State PSC"),
            facts = listOf(
                "Cropping Seasons: Kharif (monsoon — rice, cotton, maize), Rabi (winter — wheat, mustard, gram), Zaid (summer — watermelon, cucumber).",
                "Green Revolution (1960s, wheat/rice): Norman Borlaug (global), M.S. Swaminathan (India). White Revolution (milk): Verghese Kurien.",
                "IRDAI (HQ Hyderabad) regulates insurance; PFRDA regulates pensions (NPS); SEBI (HQ Mumbai) regulates stock markets.",
                "NABARD established 12 July 1982 (B. Sivaraman Committee) for rural & agricultural refinance.",
                "Priority Sector Lending (PSL) target for domestic commercial banks: 40% of ANBC (18% agriculture, 7.5% micro enterprises)."
            )
        ),
        ExamFactTopic(
            id = "eng_idioms_ows",
            subject = "English & Laws",
            topic = "Top Exam Idioms & One-Word Substitutions",
            level = "Both",
            examTags = listOf("SSC CGL/CHSL", "IBPS", "NDA/CDS", "State Police"),
            facts = listOf(
                "Burn the midnight oil: Work or study late into the night.",
                "A blessing in disguise: Something good that initially seemed bad.",
                "Cut corners: Do something carelessly to save time or money.",
                "One-word — Altruist: One who loves and helps mankind; Misanthrope: One who dislikes mankind.",
                "One-word — Panacea: Cure for all diseases; Ephemeral: Lasting for a very short time; Ubiquitous: Present everywhere."
            )
        ),
        ExamFactTopic(
            id = "st_central_ut",
            subject = "State Special",
            topic = "Chhattisgarh, Jharkhand, Goa & All 8 Union Territories",
            level = "State",
            examTags = listOf("CGPSC", "JPSC", "GPSC", "DSSSB", "JKSSB"),
            facts = listOf(
                "Chhattisgarh (CGPSC): Capital Raipur; Chitrakote Falls (Indravati); Indravati & Kanger Valley National Parks; Bhilai Steel Plant.",
                "Jharkhand (JPSC): Capital Ranchi; Betla National Park; rich mineral belt (coal, iron ore, mica); Subarnarekha & Damodar rivers.",
                "Goa (Goa PSC): Smallest state by area; Capital Panaji (Mandovi river); Dudhsagar Falls; Mollem National Park.",
                "8 Union Territories: Delhi (NCT), Puducherry, J&K (legislatures), Ladakh, Chandigarh, Lakshadweep, Andaman & Nicobar Islands, Dadra & Nagar Haveli and Daman & Diu.",
                "Andaman & Nicobar: Barren Island (India's only active volcano), Cellular Jail, Ten Degree Channel separates Andaman from Nicobar."
            )
        ),
        ExamFactTopic(
            id = "gk_dates_days",
            subject = "Static GK",
            topic = "Important National & International Observance Days",
            level = "Both",
            examTags = listOf("SSC", "RRB", "Banking", "State Exams", "Defence"),
            facts = listOf(
                "Jan 12 (National Youth Day), Jan 25 (National Voters' Day), Jan 26 (Republic Day), Feb 28 (National Science Day — Raman Effect).",
                "Mar 8 (Women's Day), Mar 22 (World Water Day), Apr 7 (World Health Day), Apr 22 (Earth Day), May 1 (Labour Day).",
                "Jun 5 (World Environment Day), Jun 21 (International Yoga Day), Aug 23 (National Space Day), Sep 5 (Teachers' Day).",
                "Oct 2 (Gandhi Jayanti / Non-Violence), Oct 24 (UN Day), Nov 14 (Children's Day), Nov 26 (Constitution Day), Dec 10 (Human Rights Day)."
            )
        ),
        ExamFactTopic(
            id = "hist_acts_gg",
            subject = "History",
            topic = "Key British Acts, Governor-Generals & Viceroys",
            level = "Both",
            examTags = listOf("UPSC", "State PSC", "SSC CGL", "CDS/NDA"),
            facts = listOf(
                "Regulating Act 1773: Created Governor-General of Bengal (Warren Hastings) & Supreme Court at Calcutta (1774).",
                "Charter Act 1833: Made Lord William Bentinck first Governor-General of India; abolished East India Company's trade monopoly.",
                "Government of India Act 1858: Ended Company rule; Lord Canning became first Viceroy of India under the Crown.",
                "Morley-Minto Reforms (1909): Introduced separate electorates for Muslims. Montagu-Chelmsford Reforms (1919): Introduced Dyarchy in provinces.",
                "Government of India Act 1935: Provided Federal Court, RBI framework, provincial autonomy & abolished provincial dyarchy.",
                "Lord Ripon (1880–84): Father of Local Self-Government in India; repealed Vernacular Press Act (1882)."
            )
        ),
        ExamFactTopic(
            id = "pol_parts_sched",
            subject = "Polity",
            topic = "Constitution Schedules (1–12) & Key Parts",
            level = "Both",
            examTags = listOf("UPSC", "SSC", "RRB", "State PSC", "Police"),
            facts = listOf(
                "1st Schedule: States & UTs | 2nd: Salaries/Emoluments | 3rd: Oaths & Affirmations | 4th: Rajya Sabha seats allocation.",
                "5th Schedule: Scheduled Areas | 6th: Tribal areas of Assam, Meghalaya, Tripura, Mizoram (AMTM).",
                "7th Schedule: Union, State & Concurrent Lists | 8th: 22 Official Languages | 9th: Land reforms (1st Amendment, 1951).",
                "10th Schedule: Anti-Defection Law (52nd Amendment, 1985) | 11th: Panchayats (73rd, 1992) | 12th: Municipalities (74th, 1992).",
                "Key Parts: Part II Citizenship, III Fundamental Rights, IV DPSP, IV-A Duties, IX Panchayats, XV Elections, XVIII Emergency, XX Amendment."
            )
        ),
        ExamFactTopic(
            id = "geo_dams_lakes",
            subject = "Geography",
            topic = "Major Dams, Lakes, Waterfalls & Passes of India",
            level = "Both",
            examTags = listOf("SSC", "RRB NTPC", "State PSC", "NDA/CDS"),
            facts = listOf(
                "Highest Dam: Tehri Dam (Uttarakhand, Bhagirathi). Longest Dam: Hirakud Dam (Odisha, Mahanadi). Largest Gravity Dam: Bhakra Nangal (Sutlej).",
                "Key Lakes: Chilika (Odisha, largest brackish), Wular (J&K, largest freshwater), Loktak (Manipur, floating Keibul Lamjao park), Lonar (Maharashtra, crater lake).",
                "Mountain Passes: Nathu La & Jelep La (Sikkim), Rohtang & Baralacha La (Himachal), Zoji La & Banihal (J&K/Ladakh), Lipulekh (Uttarakhand).",
                "Major Waterfalls: Kunchikal & Jog Falls (Karnataka), Dudhsagar (Goa), Dhuandhar (MP, Narmada), Chitrakote (Chhattisgarh, Indravati)."
            )
        ),
        ExamFactTopic(
            id = "gk_books_authors",
            subject = "Static GK",
            topic = "Classic Books, Authors & Historical Treatises",
            level = "Both",
            examTags = listOf("SSC", "Banking", "CUET", "State Exams", "UPSC"),
            facts = listOf(
                "Ancient Classics: Arthashastra (Kautilya), Indica (Megasthenes), Rajatarangini (Kalhana), Ashtadhyayi (Panini), Harshacharita (Banabhatta).",
                "Freedom Era Books: Discovery of India (J.L. Nehru), Hind Swaraj & My Experiments with Truth (Mahatma Gandhi), Annihilation of Caste (B.R. Ambedkar).",
                "Literary Classics: Gitanjali (Rabindranath Tagore — 1913 Nobel), Anandamath (Bankim Chandra Chattopadhyay — Vande Mataram), Godaan (Munshi Premchand).",
                "Modern Polity/Econ: Poverty and Un-British Rule in India (Dadabhai Naoroji), India Wins Freedom (Maulana Abul Kalam Azad), Wings of Fire (A.P.J. Abdul Kalam)."
            )
        )
    ) + ExtraStudyMaterialCatalog.topics + RssbRajasthanCatalog.topics + BasicComputerInstructorCatalog.topics + RrbNtpcCetGradCatalog.topics + AdvancedStudyPacksCatalog.topics + NtpcGradPdfCatalog.asExamFactTopics + MegaFactsExpansionCatalog.topics + FullSyllabusMasterCatalog.topics + RssbCet12PdfCatalog.asExamFactTopics + RssbCetGradPdfCatalog.asExamFactTopics + CetCompleteSyllabusCatalog.asExamFactTopics + RssbCetSubExamsCatalog.asExamFactTopics + VguPgdcaCatalog.asExamFactTopics + VmouBlisCatalog.asExamFactTopics
}
