package com.example.data

import com.example.data.model.ExamFactTopic

object ExtraStudyMaterialCatalog {
    val topics: List<ExamFactTopic> = listOf(
        ExamFactTopic(
            id = "polity_constitutional_bodies",
            subject = "Polity",
            topic = "Constitutional & Statutory Bodies at a Glance",
            level = "Both",
            examTags = listOf("UPSC", "State PSC", "SSC CGL", "Banking"),
            facts = listOf(
                "Election Commission of India (Art. 324): Multi-member body conducting Parliament, State Legislature, President & Vice-President elections.",
                "UPSC & SPSC (Art. 315–323): Independent recruitment bodies; members serve 6 years or up to age 65 (UPSC) / 62 (SPSC).",
                "Finance Commission (Art. 280): Constituted every 5 years by the President to recommend vertical & horizontal tax devolution.",
                "CAG of India (Art. 148): Guardian of the public purse; audits Consolidated Funds of Union & States (6 yrs / 65 yrs).",
                "Attorney General (Art. 76) vs Advocate General (Art. 165): Highest law officers of the Union and State respectively."
            )
        ),
        ExamFactTopic(
            id = "polity_important_writs",
            subject = "Polity",
            topic = "Five Writs & Emergency Provisions",
            level = "Both",
            examTags = listOf("UPSC", "CLAT", "State SI", "SSC"),
            facts = listOf(
                "Habeas Corpus ('to have the body'): Protects personal liberty against illegal detention (private or public).",
                "Mandamus ('we command'): Directs a public official/body to perform a legal duty; not issued against President/Governor.",
                "Prohibition & Certiorari: Issued by higher courts to lower courts/tribunals — Prohibition prevents excess; Certiorari quashes orders.",
                "Quo Warranto ('by what authority'): Challenges legality of a person holding a public office.",
                "Emergencies: Art. 352 (National), Art. 356 (President's Rule), Art. 360 (Financial — never imposed in India)."
            )
        ),
        ExamFactTopic(
            id = "history_governor_generals",
            subject = "History",
            topic = "Key Governors-General, Viceroys & Reforms",
            level = "Both",
            examTags = listOf("UPSC", "BPSC", "UPPSC", "SSC", "NDA"),
            facts = listOf(
                "Warren Hastings (1773–85): First Governor-General of Bengal; Dual System ended; Supreme Court at Calcutta (1774).",
                "Lord Cornwallis (1786–93): Permanent Settlement (1793), Civil Services ('Father of Indian Civil Service').",
                "Lord William Bentinck (1828–35): Abolition of Sati (1829), English Education Act / Macaulay's Minute (1835).",
                "Lord Dalhousie (1848–56): Doctrine of Lapse, first railway (Bombay–Thane, 1853), telegraph & postal reforms.",
                "Lord Canning (1856–62): Revolt of 1857, Government of India Act 1858, first Viceroy of India."
            )
        ),
        ExamFactTopic(
            id = "history_socio_religious",
            subject = "History",
            topic = "Socio-Religious Reform Movements (19th Century)",
            level = "Both",
            examTags = listOf("UPSC", "State PSC", "CTET", "SSC"),
            facts = listOf(
                "Brahmo Samaj (1828, Calcutta): Founded by Raja Ram Mohan Roy; opposed Sati, child marriage & idol worship.",
                "Arya Samaj (1875, Bombay): Founded by Swami Dayanand Saraswati ('Go back to the Vedas', Satyarth Prakash).",
                "Ramakrishna Mission (1897): Founded by Swami Vivekananda; Chicago Parliament of Religions address (1893).",
                "Satyashodhak Samaj (1873, Pune): Founded by Jyotirao Phule; authored Gulamgiri for social equality.",
                "Aligarh Movement: Led by Sir Syed Ahmad Khan; founded MAO College (1875), later Aligarh Muslim University (1920)."
            )
        ),
        ExamFactTopic(
            id = "geo_biosphere_ramsar",
            subject = "Geography",
            topic = "Biosphere Reserves, Soil Types & Crops",
            level = "Both",
            examTags = listOf("UPSC", "State PSC", "RRB", "SSC"),
            facts = listOf(
                "First Biosphere Reserve in India: Nilgiri (1986), spanning Tamil Nadu, Kerala, and Karnataka.",
                "Alluvial Soil: Covers ~43% of India (Indo-Gangetic plain); Khadar is new fertile alluvium, Bhangar is older.",
                "Black (Regur) Soil: Basaltic lava origin in Deccan plateau; high water retention, ideal for Cotton.",
                "Cropping Seasons: Kharif (June–Oct: Rice, Maize, Cotton), Rabi (Nov–Apr: Wheat, Barley, Mustard), Zaid (Mar–June: Watermelon, Cucumber).",
                "Tropic of Cancer (23.5°N) passes through 8 Indian states: Gujarat, Rajasthan, MP, Chhattisgarh, Jharkhand, West Bengal, Tripura, Mizoram."
            )
        ),
        ExamFactTopic(
            id = "econ_monetary_fiscal",
            subject = "Economy",
            topic = "Monetary Policy Tools, Inflation & Budget Terms",
            level = "Both",
            examTags = listOf("IBPS", "SBI", "RBI", "UPSC", "SSC"),
            facts = listOf(
                "MPC (Monetary Policy Committee): 6 members (3 RBI + 3 Govt); targets CPI inflation of 4% ± 2% (2%–6%).",
                "CRR (Cash Reserve Ratio): Share of NDTL banks park with RBI in cash (earns no interest).",
                "SLR (Statutory Liquidity Ratio): Share kept in liquid assets (cash, gold, G-Secs) with the bank itself.",
                "Fiscal Deficit = Total Expenditure − Total Non-Debt Receipts (indicates total borrowing requirement).",
                "Primary Deficit = Fiscal Deficit − Interest Payments (shows borrowing excluding past debt interest)."
            )
        ),
        ExamFactTopic(
            id = "sci_physics_laws",
            subject = "Science & Tech",
            topic = "Core Physics Laws, Units & Space Milestones",
            level = "Both",
            examTags = listOf("RRB ALP", "NDA", "NEET", "SSC"),
            facts = listOf(
                "SI Units: Force = Newton, Pressure = Pascal, Energy = Joule, Power = Watt, Frequency = Hertz, Resistance = Ohm, Magnetic Flux = Weber.",
                "Newton's Laws: 1st (Inertia), 2nd (F = ma), 3rd (Action-Reaction).",
                "ISRO Milestones: Aryabhata (1975), Chandrayaan-1 (2008), Mangalyaan MOM (2013), Chandrayaan-3 South Pole landing (23 Aug 2023 — National Space Day).",
                "Scattering & Mirrors: Sky looks blue (Rayleigh scattering); Concave mirrors used in headlights/dentistry; Convex in rear-view mirrors.",
                "Sound Speed: Fastest in solids, then liquids, slowest in gases; cannot travel in vacuum."
            )
        ),
        ExamFactTopic(
            id = "sci_biology_systems",
            subject = "Science & Tech",
            topic = "Human Biology, Vitamins & Deficiency Diseases",
            level = "Both",
            examTags = listOf("NEET", "RRB Group D", "SSC", "State Exams"),
            facts = listOf(
                "Fat-soluble vitamins: A, D, E, K. Water-soluble vitamins: B-complex and C.",
                "Deficiencies: Vit A (Night blindness), B1 (Beriberi), C (Scurvy), D (Rickets), Iron (Anaemia), Iodine (Goitre).",
                "Universal Blood Donor: O-negative; Universal Recipient: AB-positive.",
                "Largest Organ: Skin; Largest Gland: Liver; Master Endocrine Gland: Pituitary; Powerhouse of Cell: Mitochondria.",
                "Insulin is secreted by Beta cells of Islets of Langerhans in the pancreas (deficiency causes Diabetes mellitus)."
            )
        ),
        ExamFactTopic(
            id = "comp_networking_shortcuts",
            subject = "Computer & IT",
            topic = "OSI Layers, Networking Ports & Cyber Terms",
            level = "Both",
            examTags = listOf("IBPS", "SSC CGL Tier-II", "GATE", "Police SI"),
            facts = listOf(
                "OSI 7 Layers (bottom to top): Physical, Data Link, Network, Transport, Session, Presentation, Application.",
                "Common Ports: HTTP (80), HTTPS (443), FTP (21), SSH (22), SMTP (25), DNS (53).",
                "Memory Speed Hierarchy: Registers > L1/L2/L3 Cache > RAM > SSD > HDD (volatile: Registers, Cache, RAM).",
                "DBMS Keys: Primary Key (unique + non-null), Foreign Key (links two tables), Candidate Key (minimal super key).",
                "Cyber Terms: Phishing (fake messages), Ransomware (encrypts files), Zero-Day (unpatched flaw), DDoS (flooding servers)."
            )
        ),
        ExamFactTopic(
            id = "eng_idioms_grammar",
            subject = "English & Laws",
            topic = "High-Frequency Idioms, Phrases & Grammar Traps",
            level = "Both",
            examTags = listOf("SSC CHSL", "IBPS", "CDS", "CLAT"),
            facts = listOf(
                "Subject-Verb Agreement: 'Neither…nor' / 'Either…or' agrees with the nearer subject; 'As well as' / 'along with' agrees with the first subject.",
                "Since vs For: 'Since' marks a specific starting point (since 2019); 'For' marks duration (for five years).",
                "Top Idioms: 'Bite the bullet' (endure hardship), 'Burn the midnight oil' (study late), 'Spill the beans' (reveal secret), 'Once in a blue moon' (very rarely).",
                "Common Confusions: Affect (verb) vs Effect (noun); Principal (head/rule) vs Principle (belief); Compliment (praise) vs Complement (complete)."
            )
        ),
        ExamFactTopic(
            id = "quant_mensuration_trigs",
            subject = "Quant & Reasoning",
            topic = "Mensuration Volumes, Percentages & Clock/Calendar",
            level = "Both",
            examTags = listOf("SSC", "RRB", "UPSSSC PET", "Bank"),
            facts = listOf(
                "Fractions to %: 1/6 = 16.67%, 1/7 = 14.28%, 1/8 = 12.5%, 1/9 = 11.11%, 1/11 = 9.09%, 1/12 = 8.33%.",
                "3D Volumes: Cylinder = πr²h; Cone = (1/3)πr²h; Sphere = (4/3)πr³; Hemisphere = (2/3)πr³; Cube = a³.",
                "Successive % change of x% and y%: Net % = x + y + (xy / 100).",
                "Clock Angle: θ = |30H − 5.5M|. Hands coincide 11 times in 12 hrs (22 times in 24 hrs).",
                "Calendar Odd Days: Ordinary year = 1 odd day; Leap year = 2 odd days; 400 years = 0 odd days."
            )
        ),
        ExamFactTopic(
            id = "pedagogy_theories",
            subject = "Pedagogy",
            topic = "Piaget, Kohlberg, Gardner & RTE Act 2009",
            level = "Both",
            examTags = listOf("CTET", "UPTET", "REET", "KVS", "UGC NET"),
            facts = listOf(
                "Piaget's 4 Cognitive Stages: Sensorimotor (0–2), Preoperational (2–7), Concrete Operational (7–11), Formal Operational (11+).",
                "Kohlberg's Moral Development: Pre-conventional, Conventional, Post-conventional (3 levels, 6 stages).",
                "RTE Act 2009 (Art. 21A — 86th Amendment): Free & compulsory education for ages 6–14; PTR 30:1 (primary), 35:1 (upper primary).",
                "Bloom's Revised Taxonomy (low to high): Remember, Understand, Apply, Analyze, Evaluate, Create."
            )
        ),
        ExamFactTopic(
            id = "state_festivals_dances",
            subject = "State Special",
            topic = "Classical Dances, Folk Arts & Major State Festivals",
            level = "State",
            examTags = listOf("UPPSC", "BPSC", "MPSC", "TNPSC", "RPSC", "WBCS"),
            facts = listOf(
                "8 Sangeet Natak Akademi Classical Dances: Bharatanatyam (TN), Kathak (UP/North), Kathakali & Mohiniyattam (Kerala), Kuchipudi (AP), Odissi (Odisha), Manipuri (Manipur), Sattriya (Assam).",
                "Major Harvest/State Festivals: Pongal (TN), Onam (Kerala), Bihu (Assam), Hornbill (Nagaland), Baisakhi (Punjab), Ugadi (AP/TG/KA), Gudi Padwa (MH), Losar (Ladakh/Sikkim).",
                "GI-Tagged Crafts: Banarasi Silk (UP), Madhubani Painting (Bihar), Darjeeling Tea (WB — first GI tag, 2004), Kanchipuram Silk (TN), Pashmina (J&K), Blue Pottery (Rajasthan)."
            )
        ),
        ExamFactTopic(
            id = "gk_int_orgs_hq",
            subject = "Static GK",
            topic = "International Organizations, Summits & Headquarters",
            level = "National",
            examTags = listOf("UPSC", "SSC", "IBPS", "CLAT", "CDS"),
            facts = listOf(
                "UN HQ (New York); ICJ (The Hague); UNESCO (Paris); WHO, WTO, ILO, WIPO (Geneva); FAO & WFP (Rome); IAEA & OPEC (Vienna).",
                "Financial Bodies: World Bank & IMF (Washington, D.C.); ADB (Manila); NDB/BRICS Bank (Shanghai); AIIB (Beijing); BIS (Basel).",
                "Regional Blocs: SAARC (Kathmandu), ASEAN (Jakarta), BIMSTEC (Dhaka), SCO (Beijing), NATO (Brussels), African Union (Addis Ababa).",
                "ISA (International Solar Alliance): Headquartered in Gurugram, India — co-launched by India and France."
            )
        )
    )
}
