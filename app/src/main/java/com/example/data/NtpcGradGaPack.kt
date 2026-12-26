package com.example.data

object NtpcGradGaPack {
    val topics: List<NtpcPdfTopicPack> = listOf(
        NtpcPdfTopicPack(
            id = "ntpc_pdf_g1_polity",
            section = "General Awareness",
            title = "Indian Polity: Amendments & DPSP",
            hindiTitle = "भारतीय राजव्यवस्था: संविधान संशोधन एवं नीति निदेशक तत्व",
            frequency = "Every Shift (2–3 Qs)",
            patternSummary = "Statement-based questions on 42nd, 69th, 71st, 74th, 86th, 92nd, 97th, 104th–106th Amendments; Art 32, 37, 39, 39A, 40, 43B, 51A, 239AA, 243Q, CAA & SC rulings.",
            masterTrickEn = "Pair Amendment Year with Keyword: 42(Mini), 69(Delhi), 71(KoMaNe), 86(RTE), 92(BDMS), 97(Co-op), 104(Anglo-Indian end), 106(33% Women).",
            masterTrickHi = "भाषा संशोधन ट्रिक: 21वां (सिंधी), 71वां (को-म-ने: कोंकणी, मणिपुरी, नेपाली), 92वां (BDMS: बोडो, डोगरी, मैथिली, संथाली)।",
            keyFacts = listOf(
                "42nd Amendment (1976): Added Socialist, Secular, Integrity, Part IV-A (51A), and Art 39A (Free Legal Aid).",
                "Article 37 declares DPSPs are non-justiciable yet fundamental in governance.",
                "Articles 5–11 cover Citizenship; Citizenship Act 1955 governs acquisition/loss (amended by CAA 2019)."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "Which amendment gave Delhi the status of NCT with Art 239AA?", "69th Constitutional Amendment Act, 1991.", "69 = Delhi NCT (1991)."),
                NtpcWorkedExample(2, "Which 3 languages were added to 8th Schedule by 71st Amendment (1992)?", "Konkani, Manipuri, Nepali.", "Mnemonic: Ko-Ma-Ne (salt in Hindi: Na-Ma-K)."),
                NtpcWorkedExample(3, "Which 4 languages were added by 92nd Amendment (2003)?", "Bodo, Dogri, Maithili, Santhali.", "Mnemonic: BDMS (21+71 = 92!)."),
                NtpcWorkedExample(4, "Which article mandates Free Legal Aid & Equal Justice?", "Article 39A (inserted by 42nd Amendment, 1976).", "39A = Aid for poor."),
                NtpcWorkedExample(5, "Which amendment gave constitutional status to Cooperative Societies & added Art 43B?", "97th Amendment Act, 2011.", "97 = Co-op = 43B."),
                NtpcWorkedExample(6, "What does Article 243Q classify?", "3 types of Municipalities (Nagar Panchayat, Municipal Council, Municipal Corporation) via 74th Amendment.", "74th = Urban (12th Schedule, 243P–ZG)."),
                NtpcWorkedExample(7, "Which amendment ended Anglo-Indian nomination in Lok Sabha & State Assemblies?", "104th Amendment Act, 2019 (extended SC/ST quota 10 yrs).", "104 = SC/ST yes, Anglo-Indian no."),
                NtpcWorkedExample(8, "Which amendment restored States' power to maintain their own OBC lists?", "105th Amendment Act, 2021.", "105 = State OBC list."),
                NtpcWorkedExample(9, "106th Amendment Act (2023) is also called?", "Nari Shakti Vandan Adhiniyam — 33% reservation for women in Lok Sabha & State Assemblies.", "106 = 33% Women Power."),
                NtpcWorkedExample(10, "How many Fundamental Duties exist today in Article 51A?", "11 Duties (10 added by 42nd, 1976; 11th by 86th, 2002).", "86th = Education trio (21A, 45, 51A(k))."),
                NtpcWorkedExample(11, "Which Article lets Supreme Court issue 5 writs?", "Article 32 (High Courts use Article 226).", "32 = SC, 226 = HC."),
                NtpcWorkedExample(12, "Which writ asks 'by what authority' a person holds a public office?", "Quo Warranto.", "Quo = Query the authority."),
                NtpcWorkedExample(13, "Which article directs Village Panchayats organization?", "Article 40 (Gandhian DPSP).", "40 = Gram Panchayat."),
                NtpcWorkedExample(14, "Which SC ruling introduced the Basic Structure Doctrine?", "Kesavananda Bharati v. State of Kerala (1973, 13-judge bench).", "1973 = Basic Structure (7–6 verdict)."),
                NtpcWorkedExample(15, "Which SC ruling declared Right to Privacy a Fundamental Right under Art 21?", "K.S. Puttaswamy v. Union of India (2017).", "Puttaswamy = Privacy (9-judge bench).")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_g2_history_revolts",
            section = "General Awareness",
            title = "Modern History: Tribal & Peasant Revolts",
            hindiTitle = "आधुनिक इतिहास: जनजातीय एवं किसान विद्रोह",
            frequency = "Every Shift (1–2 Qs)",
            patternSummary = "Leaders, regions, and years of Paika (1817), Santhal (1855), Bhil (1818), Chuar (1798), Rampa, Koya, Kol, Fakir-Sanyasi & Tamar.",
            masterTrickEn = "Chronology anchor: Fakir-Sanyasi(1763) → Tamar(1789) → Chuar(1798) → Paika(1817) → Bhil(1818) → Kol(1831) → Santhal(1855) → Rampa(1922).",
            masterTrickHi = "प्रमुख नेता: पाइका-बक्शी जगबंधु, संथाल-सिधू-कान्हू, कोया/रंपा-अल्लूरी सीताराम राजू, कोल-बुद्ध भगत।",
            keyFacts = listOf(
                "Santhal Hul (1855–56) triggered the Santhal Parganas Tenancy Act.",
                "Anandamath by Bankim Chandra Chattopadhyay is set against the Sanyasi Rebellion.",
                "Paika Rebellion (Odisha, 1817) is widely cited as an early armed uprising against British rule."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "Leader of the Paika Rebellion (1817, Odisha)?", "Bakshi Jagabandhu Bidyadhar.", "Paika = Khurda, Odisha (1817)."),
                NtpcWorkedExample(2, "Main leaders of Santhal Rebellion (1855–56)?", "Sidhu and Kanhu Murmu (with Chand & Bhairav).", "Damin-i-Koh / Rajmahal hills (Jharkhand)."),
                NtpcWorkedExample(3, "Who led the Rampa Rebellion (1922–24, Andhra Pradesh)?", "Alluri Sitarama Raju.", "Rampa = Raju (Manyam Veerudu)."),
                NtpcWorkedExample(4, "Region of the Chuar Rebellion (1798–99)?", "Midnapore / Jungle Mahal (West Bengal).", "Chuar = Durjan Singh, Midnapore."),
                NtpcWorkedExample(5, "Kol Uprising (1831–32) occurred in which region & under whom?", "Chotanagpur plateau; led by Buddhu Bhagat.", "Kol = Chotanagpur."),
                NtpcWorkedExample(6, "Bhil Uprising (1818–31) took place primarily in?", "Khandesh / Western Ghats (Maharashtra & Rajasthan).", "Sewaram / Govind Guru (later 1913)."),
                NtpcWorkedExample(7, "Leader of the Munda Ulgulan (1899–1900)?", "Birsa Munda ('Dharti Aaba').", "Nov 15 = Janjatiya Gaurav Diwas."),
                NtpcWorkedExample(8, "Which novel depicts the Fakir-Sanyasi Rebellion (1763–1800)?", "Anandamath by Bankim Chandra Chattopadhyay.", "Source of 'Vande Mataram'."),
                NtpcWorkedExample(9, "Tamar Revolt (1789–1832) occurred among which tribe/area?", "Oraon/Munda tribes of Chotanagpur (Jharkhand).", "Bhola Nath Sahay led 1798 phase."),
                NtpcWorkedExample(10, "Koya Rebellion (1879–80) took place in?", "Rampa / Godavari agency region (AP/Odisha border); Tomma Dora.", "Koya = Tomma Dora & Godavari hills."),
                NtpcWorkedExample(11, "Indigo Revolt (1859–60) occurred in which state?", "Bengal (Digambar & Bishnu Biswas); play 'Nil Darpan'.", "Nil Darpan by Dinabandhu Mitra."),
                NtpcWorkedExample(12, "Moplah (Mappila) Rebellion (1921) took place in?", "Malabar region of Kerala.", "1921 = Malabar agrarian + Khilafat."),
                NtpcWorkedExample(13, "Who led the Bardoli Satyagraha (1928)?", "Vallabhbhai Patel (earned title 'Sardar').", "Women of Bardoli gave 'Sardar' title."),
                NtpcWorkedExample(14, "Who started the Kuka (Namdhari) Movement in Punjab?", "Baba Ram Singh.", "Swadeshi & non-cooperation precursor."),
                NtpcWorkedExample(15, "Tana Bhagat Movement (1914) was started by?", "Jatra Bhagat (Oraon tribe, Jharkhand).", "Non-violent Gandhian-style tribal revolt.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_g3_ancient_medieval",
            section = "General Awareness",
            title = "Ancient & Medieval Inscriptions / Dynasties",
            hindiTitle = "प्राचीन एवं मध्यकालीन अभिलेख एवं राजवंश",
            frequency = "Every Shift (1–2 Qs)",
            patternSummary = "Prayag Prashasti, Gupta land grants (Agrahara, Bhukti), Rajatarangini, Sangam, Iltutmish, Alauddin Khalji & Harappan sites.",
            masterTrickEn = "Inscription → Poet → King: Prayag=Harisena=Samudragupta; Aihole=Ravikirti=Pulakeshin II; Junagarh=Rudradaman I.",
            masterTrickHi = "प्रयाग प्रशस्ति (हरिषेण-समुद्रगुप्त), ऐहोल (रविकीर्ति-पुलकेशिन II), राजतरंगिणी (कल्हण-कश्मीर का इतिहास)।",
            keyFacts = listOf(
                "Gupta provincial hierarchy: Empire → Bhukti (Uparika) → Vishaya (Vishayapati) → Grama.",
                "Lothal = Gujarat (dockyard); Rakhigarhi = Haryana (largest Indian IVC site).",
                "Iltutmish introduced silver Tanka, copper Jital & Iqta system; Alauddin Khalji began Dagh & Chehra."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "Who composed the Prayag Prashasti (Allahabad Pillar Inscription)?", "Harisena (court poet of Samudragupta).", "Sanskrit Champu style praising conquests."),
                NtpcWorkedExample(2, "What was an 'Agrahara' in Gupta administration?", "Tax-free land grant given to Brahmanas/educational institutions.", "Agrahara = tax-free grant."),
                NtpcWorkedExample(3, "What was a 'Bhukti' in the Gupta Empire?", "A province (headed by Uparika).", "Bhukti = Province, Vishaya = District."),
                NtpcWorkedExample(4, "Who wrote Rajatarangini (History of Kashmir)?", "Kalhana (12th century, Sanskrit).", "Literally 'River of Kings'."),
                NtpcWorkedExample(5, "Which three dynasties dominate Sangam Literature?", "Chera, Chola, and Pandya.", "Muvendar = Three Crowned Kings."),
                NtpcWorkedExample(6, "Oldest Tamil grammar work from Sangam age?", "Tolkappiyam (by Tolkappiyar).", "2nd Sangam surviving treatise."),
                NtpcWorkedExample(7, "Which Harappan site is famous for its tidal dockyard?", "Lothal (Bhogava river, Gujarat).", "Lothal = Lorry/Dockyard of IVC."),
                NtpcWorkedExample(8, "Which is the largest Indus Valley site in India?", "Rakhigarhi (Hisar district, Haryana).", "Larger than Mohenjodaro estimates."),
                NtpcWorkedExample(9, "Which Sultan introduced Iqta system, Tanka & Jital, and Chalisa?", "Iltutmish (Slave/Mamluk Dynasty).", "Real consolidator of Delhi Sultanate."),
                NtpcWorkedExample(10, "Which Sultan introduced Dagh (horse branding) & Chehra (descriptive roll)?", "Alauddin Khalji.", "Also set up Market Control (Diwan-i-Riyasat)."),
                NtpcWorkedExample(11, "Who built the Brihadeeswarar Temple at Thanjavur?", "Rajaraja Chola I (1010 CE, Dravidian style).", "UNESCO Great Living Chola Temple."),
                NtpcWorkedExample(12, "Who wrote Aihole Inscription praising defeat of Harshavardhana?", "Ravikirti (for Pulakeshin II, Chalukya).", "River Narmada boundary."),
                NtpcWorkedExample(13, "Which Harappan site had a unique 3-part town plan & rainwater harvesting?", "Dholavira (Kutch, Gujarat — UNESCO 2021).", "Dholavira = 3 parts (Citadel, Middle, Lower)."),
                NtpcWorkedExample(14, "Junagarh Rock Inscription (first long Sanskrit inscription) belongs to?", "Rudradaman I (Saka ruler, mentions Sudarshana Lake).", "First chaste Sanskrit inscription."),
                NtpcWorkedExample(15, "Who was the founder of the Satavahana Dynasty?", "Simuka (greatest ruler: Gautamiputra Satakarni).", "Issued lead & potin coins.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_g4_geography",
            section = "General Awareness",
            title = "Indian Geography: Physiography & Rivers",
            hindiTitle = "भारतीय भूगोल: भौतिक विभाजन, तट, मृदा एवं नदियाँ",
            frequency = "Every Shift (2 Qs)",
            patternSummary = "Coastal plains (Utkal, Konkan, Malabar, emergent/submerged), Himalayan divisions, soils (Black, Khadar/Bhangar), and river basins.",
            masterTrickEn = "West coast = SUBMERGED (narrow, natural harbours). East coast = EMERGENT (wide deltas). Alluvial: Khadar = New fertile, Bhangar = Old.",
            masterTrickHi = "पश्चिमी तट = निमज्जित (कोंकण→कन्नड़→मालाबार)। पूर्वी तट = उभरा (उत्कल→आंध्र→कोरोमंडल)। खादर = नई जलोढ़, भांगर = पुरानी।",
            keyFacts = listOf(
                "Tethys/Himalayan rivers divide West→East by rivers: Punjab (Indus–Sutlej), Kumaon (Sutlej–Kali), Nepal (Kali–Teesta), Assam (Teesta–Dihang).",
                "Black soil (Regur) retains moisture, rich in clay/iron, ideal for cotton (Deccan Trap).",
                "Chilika Lake lies along Utkal coast; Vembanad Kayal lies along Malabar coast."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "Which coastal plain lies along Odisha?", "Utkal Coast (East Coast, emergent type).", "Between Subarnarekha & Rushikulya."),
                NtpcWorkedExample(2, "Which coast stretches from Daman to Goa?", "Konkan Coast (West Coast, submerged).", "Order N→S: Konkan, Kannad, Malabar."),
                NtpcWorkedExample(3, "Why are natural harbours abundant on West Coast?", "It is a submerged coast (narrow continental shelf, estuaries).", "Submerged = deep water harbours (Mumbai, Kochi)."),
                NtpcWorkedExample(4, "Difference between Khadar and Bhangar alluvial soils?", "Khadar = newer, finer, more fertile floodplains; Bhangar = older, terrace soil with kankar nodules.", "Khadar sounds 'fresh/khaas' → New."),
                NtpcWorkedExample(5, "Black Soil (Regur) is best suited for which crop?", "Cotton (self-ploughing clay cracks when dry).", "Also called Black Cotton Soil."),
                NtpcWorkedExample(6, "Which Himalayan division lies between Kali and Teesta rivers?", "Nepal Himalayas (holds Everest & Kanchenjunga).", "I–S–K–T–D → P–K–N–A."),
                NtpcWorkedExample(7, "Which river is called 'Dakshin Ganga' (longest Peninsular river)?", "Godavari (origin: Trimbakeshwar, Maharashtra).", "2nd longest river in India after Ganga."),
                NtpcWorkedExample(8, "Which two major Peninsular rivers flow West in rift valleys?", "Narmada and Tapi (form estuaries, not deltas).", "Between Vindhya–Satpura–Ajanta."),
                NtpcWorkedExample(9, "Which east coast receives most rainfall from retreating (NE) monsoon?", "Coromandel Coast (Tamil Nadu).", "Winter rains Oct–Dec."),
                NtpcWorkedExample(10, "What are 'Kayals' (backwaters) of Kerala?", "Shallow lagoons separated by sandbars along Malabar Coast (e.g., Vembanad).", "Home to Nehru Trophy Boat Race."),
                NtpcWorkedExample(11, "Which river is known as 'Sorrow of Bihar' due to shifting course?", "Kosi River.", "Damodar = Bengal; Kosi = Bihar."),
                NtpcWorkedExample(12, "Which soils form due to intense leaching in heavy rainfall areas?", "Laterite Soil (ideal for tea, coffee, cashew).", "Leaching → Laterite."),
                NtpcWorkedExample(13, "Where do Alaknanda and Bhagirathi merge to form the Ganga?", "Devprayag (Uttarakhand).", "Deva = Ganga born!"),
                NtpcWorkedExample(14, "Which Indian plateau is separated from Chotanagpur by the Malda Gap?", "Meghalaya / Karbi-Anglong Plateau (Garo-Khasi-Jaintia).", "Extension of Peninsular block."),
                NtpcWorkedExample(15, "Which pass connects Srinagar to Leh?", "Zoji La (Ladakh/J&K).", "Atal Tunnel is under Rohtang Pass (HP).")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_g5_computer",
            section = "General Awareness",
            title = "Computer Awareness (OS, Shortcuts, Memory)",
            hindiTitle = "कंप्यूटर जागरूकता (OS, शॉर्टकट, मेमोरी, एक्सटेंशन)",
            frequency = "Every Shift (4–5 Qs)",
            patternSummary = "Shortcuts (Alt+Tab, Ctrl+Y, Ctrl+H, Ctrl+Spacebar, Shift+Del, Ins), Windows Kernel/BIOS/Drivers, Cache vs Virtual Memory, extensions & Slide Master.",
            masterTrickEn = "Speed order: Registers > L1/L2 Cache > RAM > SSD/HDD. Permanent delete = Shift+Del. PowerPoint global layout = Slide Master.",
            masterTrickHi = "मेमोरी गति: रजिस्टर > कैश > RAM > SSD/HDD। स्थायी डिलीट = Shift+Del। वर्ड में फॉर्मेट हटाएँ = Ctrl+Spacebar।",
            keyFacts = listOf(
                "4–5 guaranteed marks per shift in CEN 05/2024 & 06/2025!",
                ".msi = Windows Installer; .dll = Dynamic Link Library; .csv = Comma-Separated Values.",
                "BIOS lives in ROM/Flash; runs POST before handing control to OS Bootloader → Kernel."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "Shortcut to switch between open apps in Windows?", "Alt + Tab.", "Alt + F4 closes active app."),
                NtpcWorkedExample(2, "Shortcut for Redo (repeat last undone action)?", "Ctrl + Y (Undo is Ctrl + Z).", "Ctrl+Z = Undo, Ctrl+Y = Redo."),
                NtpcWorkedExample(3, "Shortcut for Find and Replace dialog?", "Ctrl + H (Find only = Ctrl + F).", "H = replace Hub."),
                NtpcWorkedExample(4, "Shortcut to clear direct character formatting in MS Word?", "Ctrl + Spacebar.", "Resets text to default style font/size."),
                NtpcWorkedExample(5, "Shortcut to permanently delete a file (bypassing Recycle Bin)?", "Shift + Delete.", "No recovery from Recycle Bin."),
                NtpcWorkedExample(6, "What does the 'Ins' (Insert) key toggle?", "Insert vs Overtype (Overwrite) text mode.", "Watch cursor width change."),
                NtpcWorkedExample(7, "What is a '.msi' file extension?", "Microsoft/Windows Installer package file.", "Used to install/uninstall Windows programs."),
                NtpcWorkedExample(8, "What is a '.dll' file extension?", "Dynamic Link Library (shared code used by multiple Windows apps).", "Dynamic code reuse."),
                NtpcWorkedExample(9, "What is a '.csv' file extension?", "Comma-Separated Values (plain-text tabular data).", "Opens easily in Excel & databases."),
                NtpcWorkedExample(10, "Core component of OS that manages CPU, RAM & hardware?", "Kernel.", "Runs in privileged kernel mode."),
                NtpcWorkedExample(11, "First firmware program run at boot to perform POST?", "BIOS (or modern UEFI).", "POST = Power-On Self Test."),
                NtpcWorkedExample(12, "What is a Device Driver?", "Translator software allowing the OS to communicate with specific hardware (e.g., printer, GPU).", "OS ↔ Driver ↔ Hardware."),
                NtpcWorkedExample(13, "Cache Memory vs Virtual Memory — key difference?", "Cache = ultra-fast SRAM near CPU; Virtual Memory = HDD/SSD space acting as overflow RAM (paging/swap).", "Cache speeds CPU; Virtual extends RAM."),
                NtpcWorkedExample(14, "Feature in PowerPoint to change font/logo on ALL slides at once?", "Slide Master (View → Slide Master).", "Edit once, apply deck-wide."),
                NtpcWorkedExample(15, "Shortcut to open Windows Task Manager directly?", "Ctrl + Shift + Esc.", "Skips the Lock/Sign-out screen.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_g6_economy",
            section = "General Awareness",
            title = "Economy: 1991 Reforms, Budget & Indices",
            hindiTitle = "अर्थव्यवस्था: 1991 LPG सुधार, बजट एवं सूचकांक",
            frequency = "Every Shift (2–3 Qs)",
            patternSummary = "1991 LPG reforms, Five-Year Plans, Union Budget Capex & Insurance FDI (100%), NITI Aayog SDG/FHI, PLFS/NFHS, PMMSY, ELI.",
            masterTrickEn = "1991 Trio: L=License Raj end, P=Disinvestment, G=Tariff cuts. Budget FY25–26 highlight: 100% FDI in Insurance + ₹11.21 lakh cr Capex push.",
            masterTrickHi = "1991 LPG सुधार (पी.वी. नरसिम्हा राव व डॉ. मनमोहन सिंह)। बीमा क्षेत्र में FDI सीमा बढ़ाकर 100% (केंद्रीय बजट)।",
            keyFacts = listOf(
                "PLFS (Periodic Labour Force Survey) is released by NSO (MoSPI); NFHS by MoHFW.",
                "NITI Aayog replaced Planning Commission on 1 January 2015 (Chairperson: PM).",
                "PMMSY = Pradhan Mantri Matsya Sampada Yojana (Blue Revolution / Fisheries)."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "Who was Finance Minister during the 1991 LPG Economic Reforms?", "Dr. Manmohan Singh (under PM P.V. Narasimha Rao).", "Triggered by BoP crisis."),
                NtpcWorkedExample(2, "What does LPG stand for in India's 1991 New Economic Policy?", "Liberalisation, Privatisation, Globalisation.", "Deregulate → Disinvest → Open trade."),
                NtpcWorkedExample(3, "New FDI limit announced for the Insurance sector in Union Budget 2025?", "100% (up from 74%, for firms investing full premium in India).", "74% → 100% Insurance FDI."),
                NtpcWorkedExample(4, "What does 'Capex' mean in the Union Budget?", "Capital Expenditure (long-term asset creation: roads, rail, ports; multiplier effect).", "Assets ↑ or Liabilities ↓ = Capex."),
                NtpcWorkedExample(5, "Which body publishes the SDG India Index?", "NITI Aayog.", "Tracks state progress on 17 UN SDGs."),
                NtpcWorkedExample(6, "Which body launched the Fiscal Health Index (FHI) of Indian States?", "NITI Aayog (released 2025).", "Scores debt sustainability & quality of expenditure."),
                NtpcWorkedExample(7, "Which agency releases the PLFS (unemployment/LFPR data)?", "NSO (National Statistical Office, under MoSPI).", "LFPR = Labour Force Participation Rate."),
                NtpcWorkedExample(8, "NFHS (National Family Health Survey) is conducted under which Ministry?", "Ministry of Health and Family Welfare (MoHFW).", "Measures TFR, IMR, stunting, anaemia."),
                NtpcWorkedExample(9, "Focus of PMMSY scheme?", "Sustainable fisheries & aquaculture ('Blue Revolution').", "Matsya = Fish."),
                NtpcWorkedExample(10, "What does ELI stand for in recent Union Budgets?", "Employment Linked Incentive schemes (boosting formal job creation).", "Linked to EPFO first-time enrollees."),
                NtpcWorkedExample(11, "Which Five-Year Plan adopted the Mahalanobis heavy-industry model?", "2nd Five-Year Plan (1956–61).", "1st = Harrod-Domar (Agri); 2nd = Mahalanobis (Industry)."),
                NtpcWorkedExample(12, "Which Five-Year Plan introduced the slogan 'Garibi Hatao'?", "5th Five-Year Plan (1974–78, ended a year early).", "5th = Poverty eradication."),
                NtpcWorkedExample(13, "What is Fiscal Deficit?", "Total Expenditure − Total Receipts (excluding borrowings).", "Measures total govt borrowing need."),
                NtpcWorkedExample(14, "Which committee recommended GST/Tax & FRBM reforms?", "Vijay Kelkar Committee (GST/FRBM); Narasimham (Banking).", "Kelkar = Tax/FRBM."),
                NtpcWorkedExample(15, "Which plan period was replaced by NITI Aayog after 2017?", "12th Five-Year Plan (2012–17 — final FYP).", "12th = 'Faster, More Inclusive & Sustainable Growth'.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_g7_culture",
            section = "General Awareness",
            title = "Art, Culture, Dances & Tribal Paintings",
            hindiTitle = "कला, संस्कृति, लोक नृत्य एवं जनजातीय चित्रकला",
            frequency = "Every Shift (1–2 Qs)",
            patternSummary = "Gond (Chhui clay, Likhani brush), Warli (Lipane), Saura, Cheriyal scroll; Chhau, Raut Nacha, Jat-Jatin, Giddha.",
            masterTrickEn = "Painting → State: Gond=MP, Warli=MH, Saura=Odisha, Cheriyal=Telangana, Madhubani=Bihar, Pattachitra=Odisha/WB, Phad=Rajasthan.",
            masterTrickHi = "गोंड (MP-छुई मिट्टी व लिखनी), वारली (महाराष्ट्र), सौरा (ओडिशा), चेरियल स्क्रॉल (तेलंगाना), छऊ (झारखंड/बंगाल/ओडिशा)।",
            keyFacts = listOf(
                "Chhau has 3 styles: Seraikela (Jharkhand), Purulia (WB), Mayurbhanj (Odisha — no masks!).",
                "Sangeet Natak Akademi recognizes 8 classical dances + Chhau as semi-classical.",
                "Gond painting uses dots/lines ('Digna' patterns) with bamboo/twig brush (Likhani)."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "Gond tribal painting belongs to which state & uses which clay/brush?", "Madhya Pradesh; Chhui white clay background & Likhani brush.", "Gond = MP + Chhui + Likhani."),
                NtpcWorkedExample(2, "Warli painting belongs to which state & what is 'Lipane'?", "Maharashtra; Lipane = mud/cow-dung plaster base painted with white rice paste.", "Warli = rice paste on Lipane."),
                NtpcWorkedExample(3, "Saura tribal painting belongs to which state?", "Odisha (walls called 'Italons' depicting life & deities).", "Saura = Odisha walls."),
                NtpcWorkedExample(4, "Cheriyal Scroll Painting belongs to which state?", "Telangana (narrative khadi-cloth scrolls).", "Cheriyal = Telangana."),
                NtpcWorkedExample(5, "Which 3 states share the Chhau dance tradition?", "Jharkhand (Seraikela), West Bengal (Purulia), Odisha (Mayurbhanj).", "Mayurbhanj Chhau does NOT use masks."),
                NtpcWorkedExample(6, "Raut Nacha is the traditional folk dance of which state?", "Chhattisgarh (Yadava community, post-Diwali).", "Raut Nacha = CG."),
                NtpcWorkedExample(7, "Jat-Jatin folk dance belongs to which state?", "Bihar (Mithila/Kosi region, monsoon nights).", "Jat-Jatin = Bihar."),
                NtpcWorkedExample(8, "Giddha is the famous energetic women's folk dance of?", "Punjab (accompanies Bhangra).", "Giddha = women; Bhangra = men."),
                NtpcWorkedExample(9, "Phad scroll painting is famous in which state?", "Rajasthan (Bhilwara/Shahpura; Joshi family, Pabuji/Devnarayan stories).", "Phad = Rajasthan."),
                NtpcWorkedExample(10, "Pattachitra cloth painting is native to?", "Odisha (Raghurajpur) and West Bengal (Kalighat/Patua).", "Lord Jagannath themes."),
                NtpcWorkedExample(11, "Which classical dance is native to Assam & revived by Srimanta Sankardeva?", "Sattriya (recognized 2000).", "Latest 8th classical dance."),
                NtpcWorkedExample(12, "Bihu and Bagurumba are folk dances of?", "Assam (Bagurumba = Bodo 'butterfly dance').", "Assam = Sattriya + Bihu."),
                NtpcWorkedExample(13, "Lavani and Tamasha belong to which state?", "Maharashtra.", "Dholki beat folk theatre."),
                NtpcWorkedExample(14, "Kalamkari natural-dye painting comes from?", "Andhra Pradesh (Srikalahasti & Machilipatnam).", "Kalam = bamboo pen."),
                NtpcWorkedExample(15, "Yakshagana dance-drama belongs to?", "Karnataka (coastal/Malnad).", "Elaborate headgear + live percussion.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_g8_science",
            section = "General Awareness",
            title = "General Science (Everyday Chemistry & Bio)",
            hindiTitle = "सामान्य विज्ञान (दैनिक रसायन, परमाणु मॉडल एवं जीव विज्ञान)",
            frequency = "Every Shift (2–3 Qs)",
            patternSummary = "Acids/Bases in daily life (antacids, toothpaste, Venus atmosphere), Dalton/Rutherford/Thomson models, Xylem/Trichomes, Mendel/Punnett square.",
            masterTrickEn = "Acid pH < 7, Base > 7. Tooth decay < 5.5. Atomic timeline: Dalton (sphere) → Thomson (plum pudding) → Rutherford (nucleus) → Bohr (shells).",
            masterTrickHi = "अम्ल pH<7, क्षार pH>7। दाँत क्षय pH<5.5। परमाणु क्रम: डाल्टन → थॉमसन → रदरफोर्ड (नाभिक) → बोहर (कक्ष)।",
            keyFacts = listOf(
                "Venus has thick white/yellowish clouds of Sulphuric Acid (H₂SO₄) — hottest planet.",
                "Xylem = dead water-conducting tissue (unidirectional ↑); Phloem = food (bidirectional ↕).",
                "Mendel's monohybrid F2 phenotype = 3:1; genotype = 1:2:1; dihybrid phenotype = 9:3:3:1."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "Which mild base is used in Milk of Magnesia (antacid)?", "Magnesium Hydroxide — Mg(OH)₂.", "Neutralizes excess stomach HCl."),
                NtpcWorkedExample(2, "Why is toothpaste slightly basic (alkaline)?", "To neutralize acids produced by mouth bacteria when pH drops below 5.5.", "Prevents enamel (calcium hydroxyapatite) decay."),
                NtpcWorkedExample(3, "Venus's dense atmosphere is mainly composed of clouds of?", "Sulphuric Acid (H₂SO₄) above CO₂ air.", "Strong runaway greenhouse effect."),
                NtpcWorkedExample(4, "Who proposed the 'Plum Pudding' atomic model?", "J.J. Thomson (after discovering electron, 1897).", "Positive sphere with embedded electrons."),
                NtpcWorkedExample(5, "Who discovered the dense positive nucleus via gold-foil scattering?", "Ernest Rutherford (1911, alpha-particle experiment).", "Most space inside atom is empty."),
                NtpcWorkedExample(6, "Who gave the Billiard Ball / indivisible atom theory (1808)?", "John Dalton.", "1st modern atomic theory."),
                NtpcWorkedExample(7, "Which plant tissue transports water & minerals from roots upward?", "Xylem (tracheids & vessels).", "Xylem = X-tra water ↑."),
                NtpcWorkedExample(8, "What are Trichomes in plants?", "Tiny hair-like epidermal outgrowths protecting against water loss, heat & herbivores.", "Trichomes = stem/leaf hair."),
                NtpcWorkedExample(9, "In a Punnett square cross Tt × Tt, what is the probability of 'tt' (dwarf)?", "1/4 = 25% (genotypes: 1 TT : 2 Tt : 1 tt).", "Tall phenotype = 75% (3:1)."),
                NtpcWorkedExample(10, "Chemical formula of Baking Soda vs Washing Soda?", "Baking: NaHCO₃; Washing: Na₂CO₃·10H₂O.", "H in NaHCO₃ = Heat/Bake."),
                NtpcWorkedExample(11, "Which acid is present in ant stings & nettle leaves?", "Methanoic (Formic) acid — HCOOH (soothed by baking soda).", "Formica = ant."),
                NtpcWorkedExample(12, "What is the pH range of normal human blood?", "7.35 – 7.45 (slightly basic).", "Stomach HCl ≈ 1.2–2.0."),
                NtpcWorkedExample(13, "Which gas turns limewater milky?", "Carbon Dioxide (CO₂ → forms insoluble CaCO₃).", "Excess CO₂ makes it clear again."),
                NtpcWorkedExample(14, "Mendel's dihybrid F2 phenotypic ratio?", "9 : 3 : 3 : 1.", "Monohybrid = 3:1; Dihybrid = 9:3:3:1."),
                NtpcWorkedExample(15, "Which organelle makes proteins & which produces ATP?", "Ribosome = Protein; Mitochondria = ATP (Powerhouse).", "Ribo = repair/protein; Mito = motor/ATP.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_g9_current_affairs",
            section = "General Awareness",
            title = "Current Affairs: Defence, Space & Schemes",
            hindiTitle = "समसामयिकी: रक्षा, अंतरिक्ष, अभ्यास एवं प्रमुख पुरस्कार",
            frequency = "Every Shift (4–5 Qs)",
            patternSummary = "DRDO DEW Mk-II(A) laser, ISRO Gaganyaan/Vikas/3rd Launch Pad, Jal Jeevan, Digital Agri, CYCLONE, Agni Warrior, Talisman Sabre, Padma/Booker/Sports.",
            masterTrickEn = "Exercise pair: CYCLONE = India–Egypt; Agni Warrior = India–Singapore; Talisman Sabre = US–Australia (+India observer/join); Mitra Shakti = India–Sri Lanka.",
            masterTrickHi = "युद्धाभ्यास ट्रिक: चक्रवात (भारत-मिस्र), अग्नि वारियर (भारत-सिंगापुर), मित्र शक्ति (भारत-श्रीलंका), वज्र प्रहार (भारत-अमेरिका)।",
            keyFacts = listOf(
                "Current Affairs + Static Defence/Space carries 4–5 Qs in every CBT-1 shift.",
                "ISRO's 3rd Launch Pad is approved at Sriharikota (SHAR) to support NGLV & human spaceflight.",
                "Jal Jeevan Mission targets Functional Household Tap Connections (FHTC) across rural India."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "DRDO's 30 kW laser-based Directed Energy Weapon tested in April 2025?", "Mk-II(A) Laser-DEW (neutralizes drones & swarms).", "Developed by CHESS, Hyderabad."),
                NtpcWorkedExample(2, "Where is ISRO's newly approved 3rd Launch Pad being built?", "Satish Dhawan Space Centre, Sriharikota (Andhra Pradesh).", "Supports Next Gen Launch Vehicle (NGLV)."),
                NtpcWorkedExample(3, "Which liquid engine powers core stages of PSLV/GSLV/Gaganyaan LVM3?", "Vikas Engine (liquid hypergolic propellants).", "Named after Vikram Ambalal Sarabhai."),
                NtpcWorkedExample(4, "Exercise CYCLONE is conducted between India and which country?", "Egypt (Special Forces exercise).", "India–Egypt = CYCLONE."),
                NtpcWorkedExample(5, "Exercise Agni Warrior is held between India and?", "Singapore (artillery exercise, Devlali).", "Agni Warrior = India–Singapore."),
                NtpcWorkedExample(6, "Talisman Sabre is a major multinational military exercise hosted primarily by?", "Australia and the United States (biennial Indo-Pacific).", "Largest AU–US joint drill."),
                NtpcWorkedExample(7, "Objective of India's Digital Agriculture Mission?", "Create AgriStack (Farmer IDs, digital crop survey & land registries) for smart farming.", "Digital DPI for agriculture."),
                NtpcWorkedExample(8, "Target of Jal Jeevan Mission (launched 2019)?", "Safe tap water (55 LPCD) to every rural household ('Har Ghar Jal').", "Ministry of Jal Shakti."),
                NtpcWorkedExample(9, "India's National Space Day is celebrated every year on?", "23 August (Chandrayaan-3 Shiv Shakti Point landing, 2023).", "South polar region of Moon."),
                NtpcWorkedExample(10, "India's first solar observatory mission at Lagrange Point L1?", "Aditya-L1 (launched by PSLV-C57).", "1.5 million km sunward."),
                NtpcWorkedExample(11, "Gaganyaan aims to send Indian astronauts ('Gaganyatris') to what orbit?", "Low Earth Orbit (~400 km) for 3 days.", "Human-rated LVM3 (HLVM3)."),
                NtpcWorkedExample(12, "What is India's highest civilian award vs 2nd highest?", "1st: Bharat Ratna; 2nd: Padma Vibhushan (then Padma Bhushan, Padma Shri).", "Announced every Republic Day Eve."),
                NtpcWorkedExample(13, "Which Indian writer won the International Booker Prize (2022) for Tomb of Sand?", "Geetanjali Shree (translated by Daisy Rockwell).", "First Hindi novel to win."),
                NtpcWorkedExample(14, "Which Indian company / team is associated with Mission Shakti ASAT?", "DRDO & ISRO (anti-satellite missile hit low-orbit satellite, 2019).", "India became 4th nation with ASAT."),
                NtpcWorkedExample(15, "Key bilateral India–Japan air/army/navy exercises?", "Dharma Guardian (Army), Veer Guardian (Air), JIMEX (Navy).", "Guardian = Japan.")
            )
        )
    )
}
