package com.example.data

enum class CapsuleTrack(val label: String) {
    GOVT_GENERAL("Indian Govt & General"),
    CET_RSSB("RSSB CET & Rajasthan"),
    PGDCA("VGU PGDCA"),
    BLIS("VMOU BLIS")
}

enum class CapsuleKind(val label: String) {
    REVISION_SHEET("Revision Sheet"),
    DAILY_DIGEST("Daily Digest"),
    TOPIC_DIGEST("Topic Digest"),
    FORMULA_MNEMONIC("Formula & Mnemonic")
}

data class CapsuleRecallQa(
    val qEn: String,
    val qHi: String,
    val ansEn: String,
    val ansHi: String
)

data class SyllabusCapsule(
    val id: String,
    val track: CapsuleTrack,
    val kind: CapsuleKind,
    val syllabusRef: String, // Exact syllabus module / unit tag
    val dateLabel: String,
    val titleEn: String,
    val titleHi: String,
    val summaryEn: String,
    val summaryHi: String,
    val keyPointersEn: List<String>,
    val keyPointersHi: List<String>,
    val examTrapsEn: String,
    val examTrapsHi: String,
    val mnemonicEn: String,
    val mnemonicHi: String,
    val recallQas: List<CapsuleRecallQa>
)

object SyllabusCapsulesCatalog {

    val capsules: List<SyllabusCapsule> = listOf(
        // ==================== INDIAN GOVT & GENERAL EXAMS (6) ====================
        SyllabusCapsule(
            id = "cap_gov_polity_sheet",
            track = CapsuleTrack.GOVT_GENERAL,
            kind = CapsuleKind.REVISION_SHEET,
            syllabusRef = "UPSC / SSC / RRB • Indian Polity",
            dateLabel = "Core Sheet • 2026",
            titleEn = "Constitution Articles, Amendments & Schedules Capsule",
            titleHi = "संविधान अनुच्छेद, संशोधन व अनुसूचियाँ कैप्सूल",
            summaryEn = "One-page master sheet of high-yield Articles, key Amendments, 12 Schedules & Constitutional bodies.",
            summaryHi = "प्रमुख अनुच्छेद, महत्वपूर्ण संशोधन, 12 अनुसूचियाँ और संवैधानिक निकायों की एक-पृष्ठ पुनरावृत्ति शीट।",
            keyPointersEn = listOf(
                "Fundamental Rights: Art 12–35 (Art 17 Untouchability, Art 21 Life, Art 21A Education 6–14 yrs, Art 32 Writs).",
                "DPSP: Art 36–51 (Art 40 Panchayats, Art 44 UCC, Art 50 Separation of Judiciary & Executive).",
                "Key Amendments: 42nd (1976 Mini-Const.), 44th (1978 Property→Legal), 61st (1988 Voting 21→18), 73rd/74th (1992 Local Bodies), 86th (2002 RTE), 101st (GST), 106th (Women's Reservation).",
                "Emergency: Art 352 (National), Art 356 (President's Rule), Art 360 (Financial — never used in India)."
            ),
            keyPointersHi = listOf(
                "मौलिक अधिकार: अनु. 12–35 (17 अस्पृश्यता, 21 जीवन, 21A शिक्षा, 32 रिट)।",
                "नीति निर्देशक तत्व: अनु. 36–51 (40 पंचायत, 44 समान नागरिक संहिता, 50 न्यायपालिका पृथक्करण)।",
                "प्रमुख संशोधन: 42वाँ (1976), 44वाँ (1978), 61वाँ (मतदान 18 वर्ष), 73/74वाँ (स्थानीय निकाय), 86वाँ (शिक्षा), 101वाँ (GST), 106वाँ (नारी शक्ति वंदन)।",
                "आपातकाल: अनु. 352 (राष्ट्रीय), 356 (राष्ट्रपति शासन), 360 (वित्तीय — कभी लागू नहीं)।"
            ),
            examTrapsEn = "President's Ordinance = Art 123 | Governor's Ordinance = Art 213. Money Bill = Art 110 (certified by Lok Sabha Speaker).",
            examTrapsHi = "राष्ट्रपति अध्यादेश = अनु. 123 | राज्यपाल = अनु. 213। धन विधेयक = अनु. 110 (लोकसभा अध्यक्ष)।",
            mnemonicEn = "Schedules: TEARS OF OLD PM (Territories, Emoluments, Affirmations, RS seats, Scheduled areas, Other tribal, Federal lists, Official languages, Land reforms, Defection, Panchayats, Municipalities).",
            mnemonicHi = "12 अनुसूचियाँ: TEARS OF OLD PM ट्रिक से क्रमशः याद रखें।",
            recallQas = listOf(
                CapsuleRecallQa("Which Amendment added the 11th Fundamental Duty?", "11वाँ मौलिक कर्तव्य किस संशोधन से जोड़ा गया?", "86th Amendment Act, 2002 — Art 51A(k).", "86वाँ संशोधन अधिनियम, 2002 — अनु. 51A(k)।"),
                CapsuleRecallQa("Which writ releases an illegally detained person?", "अवैध हिरासत से मुक्ति हेतु कौन-सी रिट जारी होती है?", "Habeas Corpus (बंदी प्रत्यक्षीकरण).", "बंदी प्रत्यक्षीकरण (Habeas Corpus)।")
            )
        ),
        SyllabusCapsule(
            id = "cap_gov_daily_dec30",
            track = CapsuleTrack.GOVT_GENERAL,
            kind = CapsuleKind.DAILY_DIGEST,
            syllabusRef = "Daily CA Digest • Dec 2026",
            dateLabel = "30 Dec 2026",
            titleEn = "Daily Current Affairs Digest — National & Governance",
            titleHi = "दैनिक समसामयिकी डाइजेस्ट — राष्ट्रीय एवं शासन",
            summaryEn = "Compact morning digest covering Dec 2026 governance milestones, RBI policy terms, ISRO missions & important days.",
            summaryHi = "दिसंबर 2026 के प्रमुख शासन बिंदु, RBI नीति, ISRO मिशन व महत्वपूर्ण दिवसों का संक्षिप्त सार।",
            keyPointersEn = listOf(
                "25 Dec — Good Governance Day (Atal Bihari Vajpayee birth anniversary) | 24 Dec — National Consumer Rights Day (CPA 1986/2019).",
                "22 Dec — National Mathematics Day (Srinivasa Ramanujan) | 23 Dec — Kisan Diwas (Chaudhary Charan Singh).",
                "RBI MPC (6 members: 3 RBI + 3 Govt) targets CPI inflation at 4% ± 2% via the Repo Rate anchor.",
                "Railways Safety: Indigenous ATP 'Kavach' (developed by RDSO) prevents head-on collisions and SPAD events."
            ),
            keyPointersHi = listOf(
                "25 दिसं. — सुशासन दिवस (अटल बिहारी वाजपेयी) | 24 दिसं. — राष्ट्रीय उपभोक्ता अधिकार दिवस।",
                "22 दिसं. — राष्ट्रीय गणित दिवस (रामानुजन) | 23 दिसं. — किसान दिवस (चौ. चरण सिंह)।",
                "RBI मौद्रिक नीति समिति (6 सदस्य) CPI मुद्रास्फीति लक्ष्य 4% ± 2% रखती है।",
                "रेल सुरक्षा: स्वदेशी ATP प्रणाली 'कवच' (RDSO निर्मित) टकराव रोकती है।"
            ),
            examTrapsEn = "Consumer Rights: National = 24 Dec | World = 15 Mar. Space Day = 23 Aug (Chandrayaan-3 South Pole landing).",
            examTrapsHi = "उपभोक्ता दिवस: राष्ट्रीय = 24 दिसंबर | विश्व = 15 मार्च। अंतरिक्ष दिवस = 23 अगस्त।",
            mnemonicEn = "Dec Days Ladder: 4 Navy → 5 Soil → 10 Human Rights → 14 Energy → 16 Vijay → 19 Goa → 22 Maths → 23 Kisan → 24 Consumer → 25 Governance.",
            mnemonicHi = "दिसंबर दिवस क्रम: 4 नौसेना, 10 मानवाधिकार, 16 विजय, 22 गणित, 23 किसान, 24 उपभोक्ता, 25 सुशासन।",
            recallQas = listOf(
                CapsuleRecallQa("Who developed India's 'Kavach' train protection system?", "'कवच' ट्रेन सुरक्षा प्रणाली किसने विकसित की?", "RDSO (Research Designs and Standards Organisation).", "RDSO (अनुसंधान अभिकल्प एवं मानक संगठन)।")
            )
        ),
        SyllabusCapsule(
            id = "cap_gov_economy_topic",
            track = CapsuleTrack.GOVT_GENERAL,
            kind = CapsuleKind.TOPIC_DIGEST,
            syllabusRef = "Topic Digest • Economy, RBI & Banking",
            dateLabel = "Updated Q4 2026",
            titleEn = "Topic-Wise Digest: RBI Policy, Budget, GST & Schemes",
            titleHi = "विषय-वार डाइजेस्ट: RBI नीति, बजट, GST एवं योजनाएँ",
            summaryEn = "Concise briefing on Repo/CRR/SLR, Fiscal Deficit, GST Council, Priority Sector Lending & flagship welfare schemes.",
            summaryHi = "रेपो/CRR/SLR, राजकोषीय घाटा, GST परिषद, PSL लक्ष्य एवं प्रमुख योजनाओं का संक्षिप्त सार।",
            keyPointersEn = listOf(
                "Monetary Tools: Repo (RBI lends short-term), CRR (cash held with RBI, no interest), SLR (liquid assets held by bank itself).",
                "Institutions: NABARD (12 July 1982, Sivaraman Comm.), SEBI (statutory 1992), IRDAI (Hyderabad), PFRDA (NPS regulator).",
                "GST Council (Art 279A): Chaired by Union Finance Minister; introduced via 101st Amendment (effective 1 July 2017).",
                "Priority Sector Lending (PSL): 40% of ANBC for domestic commercial banks (18% Agriculture, 7.5% Micro Enterprises)."
            ),
            keyPointersHi = listOf(
                "मौद्रिक उपकरण: रेपो दर (RBI ऋण), CRR (RBI पास नकद), SLR (बैंक पास तरल परिसंपत्ति)।",
                "संस्थान: NABARD (1982), SEBI (1992 वैधानिक), IRDAI (हैदराबाद), PFRDA (NPS)।",
                "GST परिषद (अनु. 279A): केंद्रीय वित्त मंत्री अध्यक्ष; 1 जुलाई 2017 से लागू।",
                "प्राथमिक क्षेत्र ऋण (PSL): 40% ANBC (18% कृषि, 7.5% सूक्ष्म उद्यम)।"
            ),
            examTrapsEn = "Higher Repo Rate = curbs inflation (tightens liquidity). Direct tax = Income/Corp Tax; Indirect = GST/Customs.",
            examTrapsHi = "बढ़ी हुई रेपो दर = मुद्रास्फीति नियंत्रण। प्रत्यक्ष कर = आयकर; अप्रत्यक्ष कर = GST।",
            mnemonicEn = "NABARD = 1982 | SEBI Act = 1992 | FRBM Act = 2003 | RTI = 2005 | GST = 2017.",
            mnemonicHi = "वर्ष क्रम: NABARD 1982 → SEBI 1992 → FRBM 2003 → GST 2017।",
            recallQas = listOf(
                CapsuleRecallQa("Under which Article is the GST Council constituted?", "GST परिषद किस अनुच्छेद में गठित है?", "Article 279A (101st Amendment Act, 2016).", "अनुच्छेद 279A (101वाँ संशोधन)।")
            )
        ),
        SyllabusCapsule(
            id = "cap_gov_science_space",
            track = CapsuleTrack.GOVT_GENERAL,
            kind = CapsuleKind.TOPIC_DIGEST,
            syllabusRef = "Topic Digest • Science, Space & Defence",
            dateLabel = "Updated Q4 2026",
            titleEn = "Topic-Wise Digest: ISRO Missions, Missiles & Core Science",
            titleHi = "विषय-वार डाइजेस्ट: ISRO मिशन, मिसाइल व सामान्य विज्ञान",
            summaryEn = "Exam-focused capsule on Chandrayaan-3, Aditya-L1, Gaganyaan, IGMDP missiles, vitamins & chemical formulas.",
            summaryHi = "चंद्रयान-3, आदित्य-L1, गगनयान, IGMDP मिसाइल, विटामिन व रासायनिक सूत्रों का सार।",
            keyPointersEn = listOf(
                "ISRO: Chandrayaan-3 (Shiv Shakti Point, 23 Aug 2023), Aditya-L1 (PSLV-C57, Sun halo orbit), XPoSat (X-ray polarization).",
                "IGMDP Missiles ('PATNA'): Prithvi (S-S), Agni (Ballistic), Trishul (S-A), Nag (Anti-tank), Akash (S-A).",
                "Key Chemicals: Baking Soda (NaHCO₃), Washing Soda (Na₂CO₃·10H₂O), Bleaching Powder (CaOCl₂), POP (CaSO₄·½H₂O).",
                "Vitamins: A (Night Blindness), B1 (Beriberi), C (Scurvy), D (Rickets), K (Blood Clotting)."
            ),
            keyPointersHi = listOf(
                "ISRO: चंद्रयान-3 (शिव शक्ति बिंदु, 23 अग. 2023), आदित्य-L1 (सूर्य मिशन, PSLV-C57), XPoSat।",
                "IGMDP मिसाइल ('PATNA'): पृथ्वी, अग्नि, त्रिशूल, नाग (एंटी-टैंक), आकाश।",
                "रासायनिक सूत्र: बेकिंग सोडा (NaHCO₃), विरंजक चूर्ण (CaOCl₂), POP (CaSO₄·½H₂O)।",
                "विटामिन कमी: A (रतौंधी), B1 (बेरी-बेरी), C (स्कर्वी), D (रिकेट्स), K (रक्त थक्का)।"
            ),
            examTrapsEn = "Liquid Metal = Mercury (Hg) | Liquid Non-Metal = Bromine (Br). Brass = Cu+Zn | Bronze = Cu+Sn.",
            examTrapsHi = "द्रव धातु = पारा (Hg) | द्रव अधातु = ब्रोमीन (Br)। पीतल = Cu+Zn | काँसा = Cu+Sn।",
            mnemonicEn = "Chlorophyll = Mg (Green) | Haemoglobin = Fe (Red). Ozone = Stratosphere (Montreal 1987).",
            mnemonicHi = "क्लोरोफिल = Mg | हीमोग्लोबिन = Fe | ओज़ोन = समताप मंडल।",
            recallQas = listOf(
                CapsuleRecallQa("Where is Aditya-L1 positioned?", "आदित्य-L1 कहाँ स्थित है?", "Sun-Earth Lagrange Point L1 (~1.5 million km from Earth).", "लैग्रेंज बिंदु L1 (~15 लाख किमी दूरी)।")
            )
        ),
        SyllabusCapsule(
            id = "cap_gov_env_indices",
            track = CapsuleTrack.GOVT_GENERAL,
            kind = CapsuleKind.TOPIC_DIGEST,
            syllabusRef = "Topic Digest • Environment & Protocols",
            dateLabel = "Updated Q4 2026",
            titleEn = "Environment Conventions, Tiger Reserves & Ramsar Digest",
            titleHi = "पर्यावरण समझौते, टाइगर रिजर्व व रामसर स्थल डाइजेस्ट",
            summaryEn = "Concise map-free recall table of climate treaties, UNESCO/Ramsar wetlands, and Indian environmental Acts.",
            summaryHi = "जलवायु समझौतों, पर्यावरण अधिनियमों और राष्ट्रीय उद्यानों की संक्षिप्त सारणी।",
            keyPointersEn = listOf(
                "Indian Acts: Wildlife Protection (1972), Project Tiger (1973), Forest Conservation (1980), Environment Protection (1986), Biodiversity (2002).",
                "Global Treaties: Ramsar Wetlands (1971), Stockholm (1972), Montreal/CFCs (1987), Rio Earth Summit (1992), Kyoto/GHG (1997), Paris (2015).",
                "Unique Habitats: Gir (Asiatic Lion), Kaziranga (One-horned Rhino), Loktak/Keibul Lamjao (Floating Park, Sangai deer)."
            ),
            keyPointersHi = listOf(
                "भारतीय अधिनियम: वन्यजीव (1972), प्रोजेक्ट टाइगर (1973), वन संरक्षण (1980), पर्यावरण संरक्षण (1986), जैव विविधता (2002)।",
                "अंतर्राष्ट्रीय समझौते: रामसर (1971), मॉन्ट्रियल/CFC (1987), रियो (1992), क्योटो (1997), पेरिस (2015)।",
                "विशेष स्थल: गिर (एशियाई शेर), काजीरंगा (एक सींग वाला गैंडा), लोकतक (तैरता उद्यान)।"
            ),
            examTrapsEn = "Montreal Protocol = Ozone (CFCs) | Kyoto & Paris = Greenhouse Gases / Climate Change.",
            examTrapsHi = "मॉन्ट्रियल = ओज़ोन (CFC) | क्योटो/पेरिस = ग्रीनहाउस गैसें / जलवायु।",
            mnemonicEn = "R-M-K-P = Ramsar (71) → Montreal (87) → Kyoto (97) → Paris (15).",
            mnemonicHi = "क्रम: रामसर(71) → मॉन्ट्रियल(87) → क्योटो(97) → पेरिस(15)।",
            recallQas = listOf(
                CapsuleRecallQa("Which protocol phases out ozone-depleting CFCs?", "ओज़ोन क्षरणकारी CFC रोकने का प्रोटोकॉल?", "Montreal Protocol, 1987.", "मॉन्ट्रियल प्रोटोकॉल, 1987।")
            )
        ),
        SyllabusCapsule(
            id = "cap_gov_quant_formulas",
            track = CapsuleTrack.GOVT_GENERAL,
            kind = CapsuleKind.FORMULA_MNEMONIC,
            syllabusRef = "SSC / RRB / CET • Quant & Reasoning",
            dateLabel = "Formula Sheet • 2026",
            titleEn = "Quant, DI & Reasoning One-Page Formula Capsule",
            titleHi = "गणित, DI एवं रीजनिंग एक-पृष्ठ सूत्र कैप्सूल",
            summaryEn = "Zero-fluff rapid formula sheet for Percentage, Profit/Loss, SI/CI, Speed-Time, Clocks & Calendars.",
            summaryHi = "प्रतिशत, लाभ-हानि, ब्याज, चाल-समय, घड़ी एवं कैलेंडर के तुरंत याद करने योग्य सूत्र।",
            keyPointersEn = listOf(
                "2-Yr CI − SI = P(R/100)²  |  3-Yr CI − SI = P(R/100)²(3 + R/100).",
                "Speed Unit: km/h × (5/18) = m/s  |  m/s × (18/5) = km/h.",
                "Average Speed (equal distance): 2ab / (a + b).",
                "Clock Angle: θ = |30H − 5.5M|°  |  Profit % = [(SP − CP)/CP] × 100."
            ),
            keyPointersHi = listOf(
                "2 वर्ष CI − SI = P(R/100)²  |  किमी/घं × 5/18 = मी/से।",
                "समान दूरी की औसत चाल = 2ab / (a + b)।",
                "घड़ी की सुइयों का कोण = |30H − 5.5M|°।",
                "लाभ% = [(विक्रय − क्रय)/क्रय] × 100।"
            ),
            examTrapsEn = "Never calculate % growth or profit on the NEW/SP value — always divide by the OLD/CP base.",
            examTrapsHi = "वृद्धि% या लाभ% सदैव प्रारंभिक/क्रय मूल्य पर निकालें।",
            mnemonicEn = "Large→Small (km/h→m/s): multiply by SMALL fraction (5/18). Small→Large: 18/5.",
            mnemonicHi = "छोटी इकाई चाहिए तो छोटा भिन्न (5/18); बड़ी के लिए 18/5।",
            recallQas = listOf(
                CapsuleRecallQa("What is 72 km/h in m/s?", "72 किमी/घंटा कितने मी/सेकंड है?", "72 × 5/18 = 20 m/s.", "72 × 5/18 = 20 मी/से।")
            )
        ),

        // ==================== RSSB CET & RAJASTHAN (4) ====================
        SyllabusCapsule(
            id = "cap_cet_rj_geo_sheet",
            track = CapsuleTrack.CET_RSSB,
            kind = CapsuleKind.REVISION_SHEET,
            syllabusRef = "CET Modules 1–3 • Rajasthan Geo & Economy",
            dateLabel = "Syllabus Sheet • 2026",
            titleEn = "Rajasthan Rivers, Dams, Lakes, Minerals & Census 2011",
            titleHi = "राजस्थान नदियाँ, बाँध, झीलें, खनिज व जनगणना 2011",
            summaryEn = "Tightly compressed CET 10+2 & Graduation sheet covering Rajasthan's highest-weightage geography & economic review facts.",
            summaryHi = "CET 10+2 एवं स्नातक हेतु राजस्थान भूगोल और आर्थिक समीक्षा के सर्वाधिक पूछे जाने वाले तथ्य।",
            keyPointersEn = listOf(
                "Rivers: Banas (Van Ki Asha, Khamnor), Chambal (Perennial, 4 dams: Gandhi Sagar → Rana Pratap → Jawahar → Kota Barrage), Mahi (crosses Tropic of Cancer twice).",
                "Minerals: Zawar/Udaipur (Zinc-Lead), Khetri/Jhunjhunu (Copper), Makrana (White Marble), Degana (Tungsten), Barmer (Petroleum).",
                "Census 2011 (RJ): Literacy 66.1% (Kota max 76.6%, Jalore min 54.9%) | Sex Ratio 928 | Child Sex Ratio 888 | Density 200.",
                "Energy & Parks: Bhadla (Jodhpur, Solar Park), Jaisalmer (Wind), Rawatbhata (Chittorgarh, PHWR Nuclear), 5 Tiger Reserves (newest: Dholpur-Karauli)."
            ),
            keyPointersHi = listOf(
                "नदियाँ: बनास (वन की आशा), चम्बल (4 बाँध), माही (कर्क रेखा को 2 बार काटती है)।",
                "खनिज: जावर (सीसा-जस्ता), खेतड़ी (ताँबा), मकराना (संगमरमर), डेगाना (टंगस्टन), बाड़मेर (तेल)।",
                "जनगणना 2011: साक्षरता 66.1% (कोटा अधिकतम, जालौर न्यूनतम) | लिंगानुपात 928 | घनत्व 200।",
                "ऊर्जा: भड़ला (सौर पार्क), रावतभाटा (PHWR परमाणु), 5 टाइगर रिजर्व (नवीनतम: धौलपुर-करौली)।"
            ),
            examTrapsEn = "Sambhar = largest inland salt lake (~8.7% India salt). Dhebar/Jaisamand = largest artificial freshwater lake (RJ).",
            examTrapsHi = "सांभर = सबसे बड़ी खारी झील (~8.7% नमक)। जयसमंद = सबसे बड़ी कृत्रिम मीठे पानी की झील।",
            mnemonicEn = "Chambal Dams N→S reverse: Kota Barrage → Jawahar Sagar → Rana Pratap Sagar → Gandhi Sagar (MP).",
            mnemonicHi = "चम्बल बाँध (उ→द): कोटा → जवाहर → राणा प्रताप → गांधी सागर (म.प्र.)।",
            recallQas = listOf(
                CapsuleRecallQa("Rajasthan's 5th Tiger Reserve?", "राजस्थान का 5वाँ टाइगर रिजर्व?", "Dholpur–Karauli Tiger Reserve.", "धौलपुर–करौली टाइगर रिजर्व।")
            )
        ),
        SyllabusCapsule(
            id = "cap_cet_rj_history_culture",
            track = CapsuleTrack.CET_RSSB,
            kind = CapsuleKind.REVISION_SHEET,
            syllabusRef = "CET Modules 4–5 • RJ History, Art & Integration",
            dateLabel = "Syllabus Sheet • 2026",
            titleEn = "1857 Revolt, Peasant Movements, 7 Integration Stages & Forts",
            titleHi = "1857 क्रांति, किसान आंदोलन, 7 चरण एकीकरण व दुर्ग",
            summaryEn = "Exam-ready timeline of Rajasthan's freedom struggle, integration dates, folk deities & painting schools.",
            summaryHi = "राजस्थान स्वतंत्रता संग्राम, एकीकरण की 7 तिथियाँ, लोकदेवता एवं चित्रशैलियों का सार।",
            keyPointersEn = listOf(
                "1857 Centers & Agents: Auwa/Pali (Kushal Singh vs Monk Mason), Kota (Jai Dayal/Mehrab Khan vs Major Burton), Nasirabad (15th Bengal NI, 28 May 1857).",
                "Peasant Movements: Bijolia (1897–1941, Vijay Singh Pathik), Begun (Ramnarayan Choudhary), Samp Sabha (1883, Govind Guru — Mangarh 1913).",
                "Integration (7 Stages): 1st Matsya (18 Mar 1948) → 4th Greater RJ (30 Mar 1949, Rajasthan Day) → 7th Reorganisation (1 Nov 1956, 1st Gov Gurumukh Nihal Singh).",
                "Paintings: Bani-Thani (Kishangarh — Nihal Chand), Phad (Shahpura — Joshi), Pichwai (Nathdwara), Thewa Art (Pratapgarh)."
            ),
            keyPointersHi = listOf(
                "1857 क्रांति: आउवा (कुशाल सिंह बनाम मॉक मेसन), कोटा (बर्टन), नसीराबाद (28 मई 1857)।",
                "किसान आंदोलन: बिजौलिया (विजय सिंह पथिक), बेंगू (रामनारायण), सम्प सभा (गोविन्द गुरु 1883)।",
                "एकीकरण: प्रथम मत्स्य (18 मार्च 1948) → चतुर्थ वृहत राजस्थान (30 मार्च 1949) → सप्तम (1 नवंबर 1956)।",
                "कला: बनी-ठनी (किशनगढ़), फड़ (शाहपुरा), पिछवाई (नादद्वारा), थेवा कला (प्रतापगढ़)।"
            ),
            examTrapsEn = "Do NOT confuse Monk Mason (killed at Auwa) with Major Burton (killed at Kota). Rajasthan Day = 30 Mar; Foundation Day = 1 Nov.",
            examTrapsHi = "मॉक मेसन = आउवा | मेजर बर्टन = कोटा। राजस्थान दिवस = 30 मार्च | स्थापना दिवस = 1 नवंबर।",
            mnemonicEn = "Integration Years: 48-48-48 (3 stages) → 49-49 (2 stages) → 50 (1 stage) → 56 (Final).",
            mnemonicHi = "एकीकरण वर्ष: 1948 (3), 1949 (2), 1950 (1), 1956 (1)।",
            recallQas = listOf(
                CapsuleRecallQa("Where is 'Thewa Art' (gold on glass) famous?", "'थेवा कला' कहाँ की प्रसिद्ध है?", "Pratapgarh (Soni family).", "प्रतापगढ़ (सोनी परिवार)।")
            )
        ),
        SyllabusCapsule(
            id = "cap_cet_hindi_paribhashik",
            track = CapsuleTrack.CET_RSSB,
            kind = CapsuleKind.FORMULA_MNEMONIC,
            syllabusRef = "CET Modules 9–10 • Hindi & Administrative Terms",
            dateLabel = "High-Yield Sheet",
            titleEn = "Paribhashik Shabdavali, Sandhi, Samas & Official Letters",
            titleHi = "पारिभाषिक शब्दावली, संधि, समास व कार्यालयी पत्र",
            summaryEn = "Top 20 recurring RSSB administrative English-Hindi translations & grammar shortcuts.",
            summaryHi = "RSSB में सर्वाधिक पूछे जाने वाले अंग्रेजी-हिंदी प्रशासनिक शब्द एवं व्याकरण शॉर्टकट।",
            keyPointersEn = listOf(
                "Gazette=राजपत्र | Quorum=गणपूर्ति | Agenda=कार्यसूची | Minutes=कार्यवृत्त | Endorsement=पृष्ठांकन.",
                "Notification=अधिसूचना | Circular=परिपत्र | Reminder=अनुस्मारक | Tender=निविदा | Affidavit=शपथ-पत्र.",
                "Sandhi quick check: ए/ओ/अर् = गुण | ऐ/औ = वृद्धि | य्/व् के पहले आधा वर्ण = यण।",
                "Samas quick check: ज=कमल (जलज) | द=बादल (जलद) | धि=समुद्र (जलधि) | अन्य अर्थ = बहुव्रीहि।"
            ),
            keyPointersHi = listOf(
                "Gazette=राजपत्र, Quorum=गणपूर्ति, Agenda=कार्यसूची, Minutes=कार्यवृत्त, Endorsement=पृष्ठांकन।",
                "Notification=अधिसूचना, Circular=परिपत्र, Reminder=अनुस्मारक, Tender=निविदा।",
                "संधि ट्रिक: ए/ओ = गुण | ऐ/औ = वृद्धि | य्/व् पूर्व आधा अक्षर = यण।",
                "पर्यायवाची ट्रिक: ज=कमल, द=बादल, धि=समुद्र।"
            ),
            examTrapsEn = "Agenda (before meeting) = कार्यसूची; Minutes (after meeting) = कार्यवृत्त.",
            examTrapsHi = "बैठक से पूर्व = कार्यसूची (Agenda) | बैठक बाद = कार्यवृत्त (Minutes)।",
            mnemonicEn = "Office Order = 3rd-person internal instruction (अन्य पुरुष शैली).",
            mnemonicHi = "कार्यालय आदेश सदैव अन्य पुरुष शैली में होता है।",
            recallQas = listOf(
                CapsuleRecallQa("Hindi term for 'Quorum'?", "'Quorum' का हिंदी शब्द?", "गणपूर्ति।", "गणपूर्ति।")
            )
        ),
        SyllabusCapsule(
            id = "cap_cet_daily_rj",
            track = CapsuleTrack.CET_RSSB,
            kind = CapsuleKind.DAILY_DIGEST,
            syllabusRef = "Rajasthan CA Digest • Dec 2026",
            dateLabel = "30 Dec 2026",
            titleEn = "Rajasthan Current Affairs & Flagship Schemes Digest",
            titleHi = "राजस्थान समसामयिकी व प्रमुख योजनाएँ डाइजेस्ट",
            summaryEn = "Focused digest covering solar leadership, tiger reserves, RIICO/MGNREGA & e-Governance portals.",
            summaryHi = "सौर ऊर्जा, टाइगर रिजर्व, RIICO/मनरेगा एवं ई-गवर्नेंस पोर्टल का संक्षिप्त डाइजेस्ट।",
            keyPointersEn = listOf(
                "Rajasthan leads India in installed solar capacity (Bhadla, Fatehgarh, Nokh solar parks).",
                "e-Mitra, Jan Aadhaar & Sampark Portal anchor Rajasthan's G2C digital delivery.",
                "MGNREGA in Rajasthan guarantees 100 central days + additional state-funded days for rural households."
            ),
            keyPointersHi = listOf(
                "राजस्थान भारत में सौर ऊर्जा क्षमता में शीर्ष पर है (भड़ला, फतेहगढ़, नोख)।",
                "ई-मित्र, जन आधार व राजस्थान संपर्क प्रमुख G2C डिजिटल सेवाएँ हैं।",
                "मनरेगा के अंतर्गत राजस्थान में 100 + अतिरिक्त राज्य दिवस का रोजगार।"
            ),
            examTrapsEn = "RIICO founded Jan 1980 | RFC founded 1955 | Revenue Board HQ = Ajmer (1949).",
            examTrapsHi = "RIICO = 1980 | RFC = 1955 | राजस्व मंडल = अजमेर (1949)।",
            mnemonicEn = "RJ Wetlands (Ramsar): Keoladeo + Sambhar.",
            mnemonicHi = "राजस्थान रामसर स्थल: केवलादेव + सांभर।",
            recallQas = listOf(
                CapsuleRecallQa("Which city hosts Rajasthan's Revenue Board HQ?", "राजस्व मंडल का मुख्यालय?", "Ajmer.", "अजमेर।")
            )
        ),

        // ==================== VGU PGDCA (3) ====================
        SyllabusCapsule(
            id = "cap_pgdca_sem1_sheet",
            track = CapsuleTrack.PGDCA,
            kind = CapsuleKind.REVISION_SHEET,
            syllabusRef = "VGU PGDCA • Sem-1 Core Capsule",
            dateLabel = "Sem-1 Quick Sheet",
            titleEn = "Sem-1 One-Page Capsule: IT, C Language, Office & DBMS/SQL",
            titleHi = "सेम-1 एक-पृष्ठ कैप्सूल: IT, C भाषा, ऑफिस व DBMS/SQL",
            summaryEn = "Ultra-concise viva & end-term sheet covering pointers, memory hierarchy, Mail Merge, Normalization & ACID.",
            summaryHi = "पॉइंटर, मेमोरी क्रम, मेल मर्ज, नॉर्मलाइजेशन एवं ACID गुणों की त्वरित रिवीज़न शीट।",
            keyPointersEn = listOf(
                "Memory Speed: Registers > Cache > RAM (volatile) > SSD/HDD > Tape.",
                "C Essentials: 32 keywords; do-while runs ≥1 time; struct sums member sizes, union shares max member size; free() deallocates malloc/calloc.",
                "Normalization: 1NF (atomic) → 2NF (no partial dep.) → 3NF (no transitive dep.).",
                "ACID: Atomicity, Consistency, Isolation, Durability. SQL: DDL (CREATE/DROP), DML (INSERT/SELECT), DCL (GRANT/REVOKE)."
            ),
            keyPointersHi = listOf(
                "मेमोरी गति: रजिस्टर > कैश > RAM > SSD/HDD।",
                "C मुख्य बातें: do-while कम-से-कम 1 बार चलता है; union साझा मेमोरी लेता है; free() हीप मेमोरी छोड़ता है।",
                "नॉर्मलाइजेशन: 1NF (परमाणु) → 2NF (आंशिक नहीं) → 3NF (संक्रामक नहीं)।",
                "ACID: Atomicity, Consistency, Isolation, Durability।"
            ),
            examTrapsEn = "DELETE can be rolled back (DML); TRUNCATE/DROP are DDL (faster, remove structure or reset table).",
            examTrapsHi = "DELETE (DML) रोलबैक हो सकता है; TRUNCATE/DROP (DDL) हैं।",
            mnemonicEn = "DDL = CAD (Create/Alter/Drop) | DML = SIUD (Select/Insert/Update/Delete).",
            mnemonicHi = "DDL = Create/Alter/Drop | DML = Select/Insert/Update/Delete।",
            recallQas = listOf(
                CapsuleRecallQa("Which normal form eliminates transitive dependency?", "संक्रामक निर्भरता कौन हटाता है?", "3NF (Third Normal Form).", "3NF (तृतीय नॉर्मल फॉर्म)।")
            )
        ),
        SyllabusCapsule(
            id = "cap_pgdca_sem2_sheet",
            track = CapsuleTrack.PGDCA,
            kind = CapsuleKind.REVISION_SHEET,
            syllabusRef = "VGU PGDCA • Sem-2 Core Capsule",
            dateLabel = "Sem-2 Quick Sheet",
            titleEn = "Sem-2 One-Page Capsule: OOP, DSA, Web & Networks",
            titleHi = "सेम-2 एक-पृष्ठ कैप्सूल: OOP, DSA, वेब एवं नेटवर्क",
            summaryEn = "Quick revision of OOP pillars, Big-O complexities, CSS Box Model, OSI 7 layers & IPv4/IPv6.",
            summaryHi = "OOP स्तंभ, Big-O जटिलता, CSS बॉक्स मॉडल, OSI 7 लेयर व IPv4/IPv6 का सार।",
            keyPointersEn = listOf(
                "OOP 4 Pillars: Encapsulation, Inheritance, Polymorphism (overload=compile, override=runtime), Abstraction.",
                "DSA Big-O: Array index O(1), Binary Search O(log n), Linear Search O(n), Merge/Quick avg O(n log n).",
                "CSS Box Model (inner→outer): Content → Padding → Border → Margin.",
                "OSI Layers: Physical(1), DataLink/Switch(2), Network/Router-IP(3), Transport/TCP-UDP(4), Session(5), Presentation(6), Application/HTTP(7)."
            ),
            keyPointersHi = listOf(
                "OOP स्तंभ: Encapsulation, Inheritance, Polymorphism, Abstraction।",
                "DSA समय जटिलता: बाइनरी सर्च O(log n), मर्ज सॉर्ट O(n log n)।",
                "CSS बॉक्स मॉडल: Content → Padding → Border → Margin।",
                "OSI लेयर: 2=Switch(MAC), 3=Router(IP), 4=TCP/UDP, 7=HTTP/HTTPS।"
            ),
            examTrapsEn = "IPv4 = 32-bit | MAC = 48-bit | IPv6 = 128-bit. TCP = reliable/connection-oriented; UDP = fast/connectionless.",
            examTrapsHi = "IPv4 = 32-बिट | MAC = 48-बिट | IPv6 = 128-बिट।",
            mnemonicEn = "OSI 1→7: Please Do Not Throw Sausage Pizza Away.",
            mnemonicHi = "OSI 1→7: Please Do Not Throw Sausage Pizza Away।",
            recallQas = listOf(
                CapsuleRecallQa("Time complexity of Binary Search?", "बाइनरी सर्च की समय जटिलता?", "O(log n).", "O(log n)।")
            )
        ),
        SyllabusCapsule(
            id = "cap_pgdca_tech_digest",
            track = CapsuleTrack.PGDCA,
            kind = CapsuleKind.DAILY_DIGEST,
            syllabusRef = "PGDCA • Digital Tech & Cyber Digest",
            dateLabel = "Dec 2026 Digest",
            titleEn = "Cyber Security, Cloud & Open-Source Tech Capsule",
            titleHi = "साइबर सुरक्षा, क्लाउड एवं ओपन-सोर्स तकनीक कैप्सूल",
            summaryEn = "Concise digest for viva questions on HTTPS/TLS, Ransomware, SQL Injection, Cloud models & UPI.",
            summaryHi = "HTTPS/TLS, रैनसमवेयर, SQL इंजेक्शन एवं क्लाउड मॉडल (IaaS/PaaS/SaaS) पर वाइवा डाइजेस्ट।",
            keyPointersEn = listOf(
                "Cloud Models: IaaS (AWS EC2), PaaS (Firebase/App Engine), SaaS (Google Docs/Gmail).",
                "Cyber Attacks: Phishing (fake links), Ransomware (encrypts files for ransom), SQL Injection (prevent via Prepared Statements).",
                "Secure Ports: HTTP 80, HTTPS 443, SSH 22, FTP 21, DNS 53, SMTP 25/587."
            ),
            keyPointersHi = listOf(
                "क्लाउड: IaaS, PaaS, SaaS (Gmail/Docs)।",
                "साइबर हमले: फ़िशिंग, रैनसमवेयर, SQL इंजेक्शन (Prepared Statement से बचाव)।",
                "पोर्ट: HTTP 80, HTTPS 443, SSH 22, DNS 53।"
            ),
            examTrapsEn = "Hashing (SHA-256) is one-way (for passwords); Encryption (AES/RSA) is reversible with a key.",
            examTrapsHi = "हैशिंग (SHA-256) एक-दिशात्मक है; एन्क्रिप्शन कुंजी से वापस खुलता है।",
            mnemonicEn = "IaaS = Hardware | PaaS = Platform | SaaS = Ready App.",
            mnemonicHi = "IaaS = हार्डवेयर | PaaS = प्लेटफॉर्म | SaaS = तैयार ऐप।",
            recallQas = listOf(
                CapsuleRecallQa("How to prevent SQL Injection?", "SQL इंजेक्शन कैसे रोकें?", "Use parameterized queries / prepared statements.", "पैरामीटराइज्ड क्वेरी / Prepared Statement से।")
            )
        ),

        // ==================== VMOU KOTA BLIS (3) ====================
        SyllabusCapsule(
            id = "cap_blis_laws_assoc",
            track = CapsuleTrack.BLIS,
            kind = CapsuleKind.REVISION_SHEET,
            syllabusRef = "VMOU BLIS-01 & 05 • Core Sheet",
            dateLabel = "TEE Revision Sheet",
            titleEn = "Five Laws, Library Acts, Associations & Management Capsule",
            titleHi = "पाँच सूत्र, पुस्तकालय अधिनियम, संघ एवं प्रबंधन कैप्सूल",
            summaryEn = "Complete quick sheet for BLIS-01 & BLIS-05 covering Ranganathan's laws, legislation years, ILA/IFLA/RRRLF & POSDCORB.",
            summaryHi = "BLIS-01 व 05 हेतु रंगनाथन के पाँच सूत्र, अधिनियम वर्ष, संघ व POSDCORB का सार।",
            keyPointersEn = listOf(
                "Five Laws (1931): Use → Reader his book → Book its reader → Save time → Growing organism.",
                "Acts: Madras Public Libraries Act (1948, 1st in India) | Delivery of Books Act (1954, amended 1956) | Rajasthan Public Libraries Act (2006).",
                "Bodies: IFLA (1927, The Hague), ILA (1933, New Delhi), IASLIC (1955, Kolkata), RRRLF (1972, Kolkata).",
                "Management: POSDCORB (Luther Gulick), Browne vs Newark circulation, Library Budget (Line-item, PPBS, Zero-Based Budgeting)."
            ),
            keyPointersHi = listOf(
                "पाँच सूत्र (1931): उपयोग → पाठक को पुस्तक → पुस्तक को पाठक → समय बचाएँ → वर्धनशील संस्था।",
                "अधिनियम: मद्रास (1948, प्रथम), पुस्तक वितरण (1954), राजस्थान सार्वजनिक पुस्तकालय (2006)।",
                "संस्थाएँ: IFLA (1927), ILA (1933), IASLIC (1955), RRRLF (1972)।",
                "प्रबंधन: POSDCORB, ब्राउन व नेवार्क प्रणाली, शून्य-आधारित बजट (ZBB)।"
            ),
            examTrapsEn = "1st State Library Act = Madras (1948), NOT Rajasthan (2006). Zero-Based Budgeting = Peter Pyhrr (1970).",
            examTrapsHi = "प्रथम अधिनियम = मद्रास (1948), राजस्थान = 2006।",
            mnemonicEn = "Associations timeline: IFLA 27 → ILA 33 → IASLIC 55 → RRRLF 72.",
            mnemonicHi = "क्रम: IFLA(27) → ILA(33) → IASLIC(55) → RRRLF(72)।",
            recallQas = listOf(
                CapsuleRecallQa("HQ of RRRLF?", "RRRLF का मुख्यालय?", "Kolkata (founded 1972).", "कोलकाता (स्थापना 1972)।")
            )
        ),
        SyllabusCapsule(
            id = "cap_blis_pmest_aacr",
            track = CapsuleTrack.BLIS,
            kind = CapsuleKind.FORMULA_MNEMONIC,
            syllabusRef = "VMOU BLIS-02, 03 & 04 • Practical Capsule",
            dateLabel = "Practical Cheat Sheet",
            titleEn = "PMEST Symbols, CC 6th Steps, DDC Tables & AACR-II Sheet",
            titleHi = "PMEST चिह्न, CC 6th चरण, DDC तालिकाएँ एवं AACR-II",
            summaryEn = "Exam-hall precision sheet for BLIS-03 Classification & BLIS-04 Cataloguing practical papers.",
            summaryHi = "BLIS-03 (वर्गीकरण) एवं BLIS-04 (सूचीकरण) प्रायोगिक परीक्षा की त्वरित शीट।",
            keyPointersEn = listOf(
                "PMEST Connecting Symbols: P ( , ) | M ( ; ) | E ( : ) | S ( . ) | T ( ' ).",
                "CC 6th ACI (Anteriorising): a=Bibliography, k=Encyclopedia, m=Periodical, n=Serial.",
                "DDC 19th Main 000–900: 020 Library Science, 100 Philosophy, 300 Social Sci, 500 Pure Sci, 800 Literature, 954 History of India.",
                "AACR-II Punctuation: Title : subtitle / responsibility. — Edition. — Place : Publisher, Year."
            ),
            keyPointersHi = listOf(
                "PMEST चिह्न: व्यक्तित्व ( , ), पदार्थ ( ; ), ऊर्जा ( : ), स्थान ( . ), समय ( ' )।",
                "CC सामान्य एकल (ACI): a=ग्रंथसूची, k=विश्वकोश, m=पत्रिका।",
                "DDC 19th: 020 पुस्तकालय विज्ञान, 954 भारत का इतिहास।",
                "AACR-II विराम चिह्न: शीर्षक : उपशीर्षक / लेखक. — संस्करण. — स्थान : प्रकाशक, वर्ष।"
            ),
            examTrapsEn = "In DDC 19th, minimum base class number MUST be 3 digits (write 020, never 20).",
            examTrapsHi = "DDC में न्यूनतम 3 अंक अनिवार्य हैं (020 लिखें, 20 नहीं)।",
            mnemonicEn = "PMEST = Comma, Semicolon, Colon, Dot, Quote (, ; : . ').",
            mnemonicHi = "PMEST क्रम: कॉमा, अर्धविराम, कोलन, बिंदु, उद्धरण चिह्न।",
            recallQas = listOf(
                CapsuleRecallQa("What is CC 6th class number for Encyclopedia of Physics?", "भौतिकी विश्वकोश का CC वर्गांक?", "Ck (C=Physics + k=Encyclopedia).", "Ck।")
            )
        ),
        SyllabusCapsule(
            id = "cap_blis_sources_it",
            track = CapsuleTrack.BLIS,
            kind = CapsuleKind.TOPIC_DIGEST,
            syllabusRef = "VMOU BLIS-06, 07 & 08 • Sources & Automation",
            dateLabel = "TEE Digest • 2026",
            titleEn = "Information Sources, CAS/SDI, MARC-21, SOUL & Koha Digest",
            titleHi = "सूचना स्रोत, CAS/SDI, MARC-21, SOUL एवं Koha डाइजेस्ट",
            summaryEn = "Quick revision of Primary/Secondary/Tertiary sources, reference services & library automation standards.",
            summaryHi = "प्राथमिक/द्वितीयक/तृतीयक स्रोत, संदर्भ सेवाएँ और पुस्तकालय ऑटोमेशन मानक।",
            keyPointersEn = listOf(
                "Sources: Primary (Theses, Patents, Diaries), Secondary (Encyclopedias, Abstracts, Indexes), Tertiary (Directories, Bibliography of Bibliographies).",
                "Services: CAS (Current Awareness — general arrivals), SDI (H.P. Luhn 1958 — profile-matched alerts).",
                "Automation: SOUL (INFLIBNET), Koha (Open-source ILMS), DSpace (Digital Repository), MARC-21 (100=Author, 245=Title), Z39.50, RFID."
            ),
            keyPointersHi = listOf(
                "स्रोत: प्राथमिक (शोधग्रंथ, पेटेंट), द्वितीयक (विश्वकोश, सार), तृतीयक (निर्देशिका)।",
                "सेवाएँ: CAS (नवीन आगमन), SDI (एच.पी. लुहन 1958 — व्यक्तिगत प्रोफाइल)।",
                "सॉफ्टवेयर: SOUL (INFLIBNET), Koha (ओपन-सोर्स), DSpace, MARC-21 (टैग 100/245), RFID।"
            ),
            examTrapsEn = "MARC-21 Tag 100 = Main Entry Personal Author | Tag 245 = Title Statement | Tag 020 = ISBN.",
            examTrapsHi = "MARC-21 टैग: 020=ISBN, 100=लेखक, 245=शीर्षक।",
            mnemonicEn = "SDI = Luhn (1958) | Library Five Laws = Ranganathan (1931).",
            mnemonicHi = "SDI = लुहन (1958) | पाँच सूत्र = रंगनाथन (1931)।",
            recallQas = listOf(
                CapsuleRecallQa("MARC-21 tag for Title Statement?", "शीर्षक के लिए MARC-21 टैग?", "Tag 245.", "टैग 245।")
            )
        )
    )

    fun capsulesFor(allowedTracks: List<CapsuleTrack>?): List<SyllabusCapsule> =
        if (allowedTracks == null) capsules else capsules.filter { it.track in allowedTracks }
}
