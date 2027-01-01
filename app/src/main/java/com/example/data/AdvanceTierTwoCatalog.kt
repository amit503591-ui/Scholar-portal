package com.example.data

/**
 * Tier-2 advanced bilingual content catalog (8 new packs, 45 rich EN + हिंदी entries)
 * plus 16 graded bilingual MCQs covering Rajasthan Schemes, Ancient/Medieval India,
 * Indian Geography, Polity Matrix, Non-Verbal Reasoning, Hindi Précis/Letters,
 * Typing/Shortcuts, and Printable A4/A3 Exam-Day Formula Posters.
 */
object AdvanceTierTwoCatalog {

    val packs: List<AdvancePackMeta> = listOf(
        AdvancePackMeta(
            "rj_schemes_budget",
            AdvancePackDomain.RAJASTHAN,
            "Rajasthan Schemes & Budget",
            "राजस्थान योजनाएँ व बजट",
            "Flagship welfare schemes, portals, eligibility & water projects",
            "प्रमुख जन-कल्याण योजनाएँ, पोर्टल, पात्रता व जल परियोजनाएँ"
        ),
        AdvancePackMeta(
            "in_ancient_medieval",
            AdvancePackDomain.NATIONAL,
            "Ancient & Medieval Chronology",
            "प्राचीन व मध्यकालीन भारत",
            "Indus sites, councils, Maurya–Gupta–Sultanate–Mughal & travelers",
            "सिंधु स्थल, संगीतियाँ, मौर्य–गुप्त–सल्तनत–मुगल व यात्री"
        ),
        AdvancePackMeta(
            "in_geo_rivers_passes",
            AdvancePackDomain.NATIONAL,
            "Indian Rivers, Passes & Soils",
            "भारत की नदियाँ, दर्रे व मिट्टी",
            "Basins, mountain passes, dams, ICAR soils, biosphere & monsoon",
            "नदी तंत्र, दर्रे, बहुउद्देशीय परियोजनाएँ, मिट्टी व मानसून"
        ),
        AdvancePackMeta(
            "polity_articles_matrix",
            AdvancePackDomain.EXAM_REF,
            "Polity Articles & Amendments",
            "संविधान अनुच्छेद व संशोधन",
            "Articles 1–395 groups, amendments 42–106 & all 12 schedules",
            "अनुच्छेद 1–395 वर्ग, प्रमुख संशोधन व 12 अनुसूचियाँ"
        ),
        AdvancePackMeta(
            "reasoning_nonverbal",
            AdvancePackDomain.LANG_QUANT,
            "Non-Verbal & Visual Reasoning",
            "अशाब्दिक व दृश्य तर्कशक्ति",
            "Dice, painted cube cutting, paper folding & figure counting",
            "पासा, घन कटिंग, कागज़ मोड़ना व आकृति गणना"
        ),
        AdvancePackMeta(
            "hindi_precis_letter",
            AdvancePackDomain.TECH_LIBRARY,
            "Hindi Précis & Letter Mastery",
            "हिंदी संक्षेपण व पत्र लेखन",
            "Précis rules, official drafts, essays & Vakya Shuddhi traps",
            "संक्षेपण नियम, शासकीय पत्र, निबंध व वाक्य शुद्धि"
        ),
        AdvancePackMeta(
            "typing_shortcuts_drill",
            AdvancePackDomain.TECH_LIBRARY,
            "Typing & Shortcut Speed Drills",
            "टाइपिंग व शॉर्टकट अभ्यास",
            "Kruti Dev / Mangal tips, bilingual passages & Word/Win shortcuts",
            "कृतिदेव/मंगल टिप्स, अभ्यास गद्यांश व प्रमुख शॉर्टकट"
        ),
        AdvancePackMeta(
            "exam_formula_posters",
            AdvancePackDomain.EXAM_REF,
            "Exam-Day Formula Posters",
            "परीक्षा-दिवस सूत्र पोस्टर (A4/A3)",
            "Printable Mensuration, Trig, Physics, Chemistry & Quant tables",
            "क्षेत्रमिति, त्रिकोणमिति, भौतिकी, रसायन व गणित तालिकाएँ"
        )
    )

    val entries: List<AdvanceStudyEntry> = listOf(
        // 1. Rajasthan Schemes & Budget (6)
        AdvanceStudyEntry(
            "rsb_1", "rj_schemes_budget", "Health",
            "Mukhyamantri Ayushman Arogya (MAA) Yojana", "मुख्यमंत्री आयुष्मान आरोग्य योजना",
            "Expanded universal health cover offering cashless treatment up to ₹25 lakh per family per year + accidental insurance cover via Jan Aadhaar.",
            "जन आधार के माध्यम से परिवार को प्रति वर्ष ₹25 लाख तक का निःशुल्क कैशलेस उपचार व दुर्घटना बीमा।"
        ),
        AdvanceStudyEntry(
            "rsb_2", "rj_schemes_budget", "Food/Welfare",
            "Shree Annapurna Rasoi & Social Security", "श्री अन्नपूर्णा रसोई व सामाजिक सुरक्षा",
            "Subsidized hot nutritious meal scheme for urban/rural citizens; paired with Rajasthan Social Security Pension (old age, widow, specially abled) disbursed monthly via DBT.",
            "रियायती दर पर पौष्टिक भोजन योजना तथा वृद्धावस्था, विधवा व विशेष योग्यजन हेतु मासिक DBT पेंशन।"
        ),
        AdvanceStudyEntry(
            "rsb_3", "rj_schemes_budget", "Education",
            "Palanhar & Anuprati Coaching Yojana", "पालनहार व अनुप्रति कोचिंग योजना",
            "Palanhar supports orphaned/vulnerable children's schooling & upkeep. Mukhyamantri Anuprati Coaching funds free exam prep (RAS, IAS, NEET, JEE, CET) for meritorious eligible youth.",
            "पालनहार योजना अनाथ बच्चों की शिक्षा-पालन हेतु; अनुप्रति कोचिंग मेधावी छात्रों की निःशुल्क प्रतियोगी तैयारी हेतु।"
        ),
        AdvanceStudyEntry(
            "rsb_4", "rj_schemes_budget", "Women",
            "Lado Protsahan, Kali Bai & Mahila Nidhi", "लाडो प्रोत्साहन, कालीबाई व महिला निधि",
            "Lado Protsahan provides stage-wise savings bond support for girl child education. Kali Bai Bheel & Devnarayan schemes award scooters/scholarships; Rajeevika Mahila Nidhi boosts SHG credit.",
            "बालिका शिक्षा हेतु लाडो प्रोत्साहन, कालीबाई व देवनारायण स्कूटी योजना तथा महिला स्वयं सहायता समूह हेतु महिला निधि।"
        ),
        AdvanceStudyEntry(
            "rsb_5", "rj_schemes_budget", "Energy/Agri",
            "PM-KUSUM & Rajasthan Solar Leadership", "PM-KUSUM व राजस्थान सौर ऊर्जा",
            "Rajasthan leads India in installed solar capacity (Bhadla Solar Park, Jodhpur — one of world's largest). PM-KUSUM subsidizes solar irrigation pumps for farmers.",
            "भड़ला सोलर पार्क (जोधपुर) के साथ राजस्थान सौर ऊर्जा में अग्रणी; PM-KUSUM से किसानों को सौर पंप सब्सिडी।"
        ),
        AdvanceStudyEntry(
            "rsb_6", "rj_schemes_budget", "Water/Budget",
            "Modified PKC-ERCP & Budget Priorities", "संशोधित PKC-ERCP व बजट प्राथमिकताएँ",
            "Parvati–Kalisindh–Chambal (PKC) integrated with ERCP aims to supply drinking & irrigation water across 13–21 eastern Rajasthan districts, plus Yamuna water agreement for Shekhawati.",
            "पूर्वी राजस्थान के लिए PKC-ERCP नदी जोड़ो परियोजना व शेखावाटी हेतु यमुना जल समझौता।"
        ),

        // 2. Ancient & Medieval India Chronology (7)
        AdvanceStudyEntry(
            "iam_1", "in_ancient_medieval", "IVC",
            "Indus Valley Civilization Key Sites", "सिंधु घाटी सभ्यता के प्रमुख स्थल",
            "Harappa (Ravi, granaries — Daya Ram Sahni 1921); Mohenjo-daro (Indus, Great Bath — R.D. Banerji 1922); Lothal (Gujarat, dockyard); Dholavira (UNESCO, 3-part town & water reservoirs); Kalibangan (Rajasthan, ploughed field).",
            "हड़प्पा (रावी, 1921), मोहनजोदड़ो (सिंधु, 1922), लोथल (गोदीबाड़ा), धोलावीरा (UNESCO), कालीबंगा (जुते खेत)।"
        ),
        AdvanceStudyEntry(
            "iam_2", "in_ancient_medieval", "Councils",
            "4 Buddhist & 2 Jain Councils", "4 बौद्ध व 2 जैन संगीतियाँ",
            "Buddhist: 1st Rajgir (483 BC, Ajatashatru), 2nd Vaishali (Kalashoka), 3rd Pataliputra (250 BC, Ashoka), 4th Kashmir (Kanishka — Hinayana/Mahayana split). Jain: 1st Pataliputra (Sthulabhadra), 2nd Vallabhi (512 AD).",
            "बौद्ध: राजगृह, वैशाली, पाटलिपुत्र (अशोक), कुंडलवन (कनिष्क)। जैन: पाटलिपुत्र व वल्लभी (गुजरात)।"
        ),
        AdvanceStudyEntry(
            "iam_3", "in_ancient_medieval", "Maurya",
            "Maurya Empire & Ashoka's Edicts", "मौर्य साम्राज्य व अशोक के अभिलेख",
            "Founded by Chandragupta Maurya (321 BC) with Chanakya's Arthashastra. Kalinga War (261 BC) transformed Ashoka (Major Rock Edict XIII). James Prinsep deciphered Brahmi edicts in 1837.",
            "चंद्रगुप्त मौर्य (321 ई.पू.); कलिंग युद्ध (261 ई.पू. — 13वाँ शिलालेख)। जेम्स प्रिंसेप ने 1837 में ब्राह्मी लिपि पढ़ी।"
        ),
        AdvanceStudyEntry(
            "iam_4", "in_ancient_medieval", "Gupta",
            "Gupta Golden Age (319–550 AD)", "गुप्त काल — भारत का स्वर्ण युग",
            "Samudragupta ('Napoleon of India', Prayag Prashasti by Harisena). Chandragupta II (Vikramaditya, Navratnas: Kalidasa, Varahamihira, Aryabhata). Nalanda University founded by Kumaragupta I.",
            "समुद्रगुप्त (प्रयाग प्रशस्ति), चंद्रगुप्त द्वितीय (नवरत्न), कुमारगुप्त प्रथम (नालंदा विश्वविद्यालय स्थापना)।"
        ),
        AdvanceStudyEntry(
            "iam_5", "in_ancient_medieval", "Sultanate",
            "Delhi Sultanate — 5 Dynasties Order", "दिल्ली सल्तनत के 5 राजवंश क्रम",
            "Mnemonic 'Gul Khile To Saans Lo': Slave (1206–90, Qutb/Iltutmish/Balban) → Khilji (1290–1320, Alauddin market reforms) → Tughlaq (1320–1414) → Sayyid (1414–51) → Lodi (1451–1526, Sikandar founded Agra).",
            "गुलाम → खिलजी (बाज़ार नियंत्रण) → तुगलक → सैय्यद → लोदी (1526 पानीपत प्रथम युद्ध तक)।",
            "Gulam → Khilji → Tughlaq → Sayyid → Lodi"
        ),
        AdvanceStudyEntry(
            "iam_6", "in_ancient_medieval", "Mughal",
            "Mughal Empire Key Battles & Culture", "मुगल काल के प्रमुख युद्ध व स्थापत्य",
            "1st Panipat (1526: Babur vs Ibrahim Lodi); 2nd Panipat (1556: Akbar/Bairam vs Hemu); Akbar's Din-i-Ilahi (1582) & Fatehpur Sikri; Shah Jahan's Taj Mahal & Red Fort; 3rd Panipat (1761: Abdali vs Marathas).",
            "पानीपत I (1526), पानीपत II (1556), दीन-ए-इलाही (1582), ताजमहल (शाहजहाँ), पानीपत III (1761)।"
        ),
        AdvanceStudyEntry(
            "iam_7", "in_ancient_medieval", "Travelers",
            "Foreign Travelers in Indian History", "भारत आए प्रमुख विदेशी यात्री",
            "Megasthenes (Greek, Chandragupta Maurya — Indica); Fa-Hien (China, Chandragupta II); Xuanzang/Hiuen Tsang (Harshavardhana); Al-Biruni (Kitab-ul-Hind); Ibn Battuta (Morocco, Md. bin Tughlaq — Rehla).",
            "मेगास्थनीज (इंडिका), फाहियान, ह्वेनसांग (हर्षवर्धन), अल-बरूनी (किताब-उल-हिंद), इब्नबतूता (रेहला)।"
        ),

        // 3. Indian Geography: Rivers, Passes & Soils (6)
        AdvanceStudyEntry(
            "igp_1", "in_geo_rivers_passes", "Rivers",
            "Himalayan vs Peninsular River Systems", "हिमालयी बनाम प्रायद्वीपीय नदियाँ",
            "Himalayan (perennial): Indus, Ganga (Alaknanda + Bhagirathi at Devprayag), Brahmaputra (Tsangpo in Tibet). Peninsular: East-flowing (Godavari — Dakshin Ganga, Krishna, Kaveri, Mahanadi) & West-flowing rift rivers (Narmada, Tapi — form estuaries).",
            "देवप्रयाग में अलकनंदा+भागीरथी = गंगा। गोदावरी 'दक्षिण गंगा'। नर्मदा व तापी पश्चिम वाहिनी हैं।"
        ),
        AdvanceStudyEntry(
            "igp_2", "in_geo_rivers_passes", "Passes",
            "Key Mountain Passes of India", "भारत के प्रमुख पर्वतीय दर्रे",
            "Ladakh: Khardung La, Zoji La (Srinagar–Leh). Himachal: Rohtang, Shipki La, Bara-lacha La. Uttarakhand: Lipulekh, Mana, Niti. Sikkim: Nathu La, Jelep La. Arunachal: Bomdi La. Western Ghats: Thal, Bhor, Pal Ghat.",
            "ज़ोजिला (लद्दाख), शिपकीला/रोहतांग (हिमाचल), नाथूला (सिक्किम), लिपुलेख (उत्तराखंड), पालघाट (केरल-TN)।"
        ),
        AdvanceStudyEntry(
            "igp_3", "in_geo_rivers_passes", "Dams",
            "Major Multipurpose River Projects", "प्रमुख बहुउद्देशीय नदी परियोजनाएँ",
            "Bhakra-Nangal (Sutlej — highest gravity dam); Tehri (Bhagirathi, Uttarakhand — highest dam in India); Hirakud (Mahanadi, Odisha — longest dam); Sardar Sarovar (Narmada, Gujarat); Nagarjuna Sagar (Krishna).",
            "टिहरी (सबसे ऊँचा बांध — भागीरथी), हीराकुंड (सबसे लंबा — महानदी), भाखड़ा-नांगल (सतलज)।"
        ),
        AdvanceStudyEntry(
            "igp_4", "in_geo_rivers_passes", "Soils",
            "ICAR Major Indian Soil Types", "भारत की प्रमुख मिट्टियाँ (ICAR)",
            "Alluvial (~43% area — Northern Plains, richest for wheat/rice); Black/Regur (Deccan basalt — self-ploughing, ideal for cotton); Red & Yellow (iron oxide); Laterite (leached, tea/coffee/cashew); Arid/Desert & Mountain soils.",
            "जलोढ़ (सर्वाधिक क्षेत्र), काली/रेगुर (कपास हेतु सर्वोत्तम), लेटेराइट (चाय-कॉफी व काजू हेतु)।"
        ),
        AdvanceStudyEntry(
            "igp_5", "in_geo_rivers_passes", "Biosphere",
            "Biosphere Reserves & Ramsar Notes", "जैवमंडल आरक्षित क्षेत्र व रामसर स्थल",
            "India has 18 Biosphere Reserves (Nilgiri 1986 = 1st; Kutch = largest). India holds Asia's highest tally of Ramsar wetlands (Chilika & Keoladeo Ghana were India's 1st Ramsar sites, 1981).",
            "नीलगिरि (1986) प्रथम बायोस्फीयर रिज़र्व; चिल्का व केवलादेव (1981) भारत के प्रथम रामसर स्थल।"
        ),
        AdvanceStudyEntry(
            "igp_6", "in_geo_rivers_passes", "Monsoon",
            "Indian Monsoon & Jet Stream Mechanism", "भारतीय मानसून व वर्षा तंत्र",
            "SW Monsoon hits Kerala coast ~1 June (Arabian Sea & Bay of Bengal branches). Retreating NE Monsoon causes winter rain on Tamil Nadu (Coromandel coast). Western Disturbances bring Rabi rain (Mawat) to NW India/Rajasthan.",
            "दक्षिण-पश्चिम मानसून (1 जून, केरल), लौटता मानसून (तमिलनाडु), पश्चिमी विक्षोभ (राजस्थान में मावठ)।"
        ),

        // 4. Polity Articles, Amendments & Schedules Matrix (6)
        AdvanceStudyEntry(
            "pam_1", "polity_articles_matrix", "Articles",
            "Articles 1–51A Rapid Matrix", "अनुच्छेद 1–51A त्वरित सारणी",
            "Part I (1–4): Union & Territory | Part II (5–11): Citizenship | Part III (12–35): Fundamental Rights (Art. 14 Equality, 17 Untouchability, 19 Freedoms, 21 Life, 21A Education, 32 Writs) | Part IV (36–51): DPSP (Art. 40 Panchayats, 44 UCC) | Part IVA (51A): 11 Fundamental Duties.",
            "भाग III (12–35): मौलिक अधिकार (अनु. 17 अस्पृश्यता, 21A शिक्षा, 32 संवैधानिक उपचार); 51A: 11 मूल कर्तव्य।"
        ),
        AdvanceStudyEntry(
            "pam_2", "polity_articles_matrix", "Union/State",
            "Executive, Parliament & Judiciary Articles", "कार्यपालिका, संसद व न्यायपालिका अनुच्छेद",
            "President: 52–62 (Impeachment 61, Pardon 72). PM & CoM: 74–75. Parliament: 79, RS 80, LS 81, Joint Sitting 108, Money Bill 110, Budget 112. Supreme Court: 124 (PIL/Judicial Review). Governor: 153–161. High Court: 214.",
            "राष्ट्रपति (52, क्षमादान 72), संयुक्त बैठक (108), धन विधेयक (110), बजट (112), SC (124), HC (214)।"
        ),
        AdvanceStudyEntry(
            "pam_3", "polity_articles_matrix", "Amendments",
            "Key Constitutional Amendments (42–106)", "प्रमुख संविधान संशोधन (42वाँ से 106वाँ)",
            "42nd (1976 — 'Mini Constitution': Socialist, Secular, Integrity, FD); 44th (1978 — Property right → Art. 300A); 61st (1989 — Voting age 21→18); 73rd/74th (1992 — Panchayats/Municipalities); 86th (2002 — Art. 21A); 101st (GST); 103rd (10% EWS); 106th (2023 — 33% Women's Reservation).",
            "42वाँ (लघु संविधान), 44वाँ (300A), 61वाँ (आयु 18), 73वाँ/74वाँ (पंचायती/नगरीय), 101वाँ (GST), 106वाँ (नारी शक्ति वंदन)।"
        ),
        AdvanceStudyEntry(
            "pam_4", "polity_articles_matrix", "Schedules",
            "All 12 Schedules ('TEARS OF OLD PM')", "संविधान की 12 अनुसूचियाँ",
            "1. Territories | 2. Emoluments | 3. Affirmations/Oaths | 4. Rajya Sabha seats | 5. Scheduled Areas | 6. Other Tribal (AMTM: Assam, Meghalaya, Tripura, Mizoram) | 7. Federal Lists | 8. 22 Official Languages | 9. Land Reforms | 10. Defection | 11. Panchayats (29 items) | 12. Municipalities (18 items).",
            "7वीं: 3 सूचियाँ; 8वीं: 22 भाषाएँ; 10वीं: दल-बदल; 11वीं: पंचायत (29 विषय); 12वीं: नगर निकाय (18 विषय)।",
            "T-E-A-R-S  O-F  O-L-D  P-M"
        ),
        AdvanceStudyEntry(
            "pam_5", "polity_articles_matrix", "Emergency",
            "3 Emergency Types & 5 Writs", "3 आपातकाल व 5 रिट (अनुच्छेद 32/226)",
            "Emergencies: Art. 352 (National), Art. 356 (President's Rule), Art. 360 (Financial — never imposed in India). 5 Writs: Habeas Corpus, Mandamus, Prohibition, Certiorari, Quo-Warranto.",
            "राष्ट्रीय (352), राष्ट्रपति शासन (356), वित्तीय (360 — कभी नहीं लगा)। 5 रिट: बंदी प्रत्यक्षीकरण, परमादेश, प्रतिषेध, उत्प्रेषण, अधिकार-पृच्छा।"
        ),
        AdvanceStudyEntry(
            "pam_6", "polity_articles_matrix", "Committees",
            "Constituent Assembly & Reform Committees", "प्रमुख संवैधानिक समितियाँ व आयोग",
            "Drafting Comm: Dr. B.R. Ambedkar (7 members). Union Powers: J.L. Nehru. Fundamental Rights: Vallabhbhai Patel. Panchayati Raj: Balwant Rai Mehta (3-tier, 1957), Ashok Mehta (2-tier). Centre-State: Sarkaria & Punchhi Commissions.",
            "प्रारूप समिति: डॉ. भीमराव अंबेडकर; त्रि-स्तरीय पंचायती राज: बलवंत राय मेहता; केंद्र-राज्य: सरकारिया आयोग।"
        ),

        // 5. Reasoning Visual & Non-Verbal Drill (5)
        AdvanceStudyEntry(
            "rnv_1", "reasoning_nonverbal", "Dice",
            "Standard vs General Dice Opposite Rules", "मानक बनाम साधारण पासा नियम",
            "Standard Dice: Opposite faces ALWAYS sum to 7 (1↔6, 2↔5, 3↔4). General Dice (adjacent sum = 7): use One-Common-Face rule — rotate clockwise from the common face in both views to pair opposite numbers.",
            "मानक पासे में विपरीत फलकों का योग 7 होता है। साधारण पासे में उभयनिष्ठ संख्या से दक्षिणावर्त (clockwise) घूमकर जोड़े बनाएँ।",
            "Common = 3: [3→2→5] vs [3→4→6] ⇒ 2↔4, 5↔6, 3↔1"
        ),
        AdvanceStudyEntry(
            "rnv_2", "reasoning_nonverbal", "Cubes",
            "Painted Cube Cutting Formulas", "रंगे हुए घन की कटिंग सूत्र",
            "When a big cube of side N×N×N is cut into unit cubes (n = big side / small side): 3 faces painted = 8 (always corners); 2 faces = 12(n−2); 1 face = 6(n−2)²; 0 faces (inner) = (n−2)³; Total cubes = n³.",
            "3 सतह रंगीन = 8; 2 सतह = 12(n−2); 1 सतह = 6(n−2)²; रंगहीन = (n−2)³।",
            "Total = n³ | 3-face = 8 | 2-face = 12(n−2) | 1-face = 6(n−2)² | 0-face = (n−2)³"
        ),
        AdvanceStudyEntry(
            "rnv_3", "reasoning_nonverbal", "Folding",
            "Paper Folding & Cutting Unfold Rule", "कागज़ मोड़ना व काटना नियम",
            "Always unfold in exact REVERSE order of folding. Every unfold acts as a mirror reflection across the crease line, doubling the punched holes in symmetric layers.",
            "हमेशा मोड़ने के ठीक उल्टे क्रम में खोलें। प्रत्येक तह दर्पण प्रतिबिंब की तरह छिद्रों की संख्या दोगुनी करती है।"
        ),
        AdvanceStudyEntry(
            "rnv_4", "reasoning_nonverbal", "Symmetry",
            "Unchanged Letters in Mirror & Water", "दर्पण व जल प्रतिबिंब में अपरिवर्तित अक्षर",
            "Mirror (Left↔Right): 11 unchanged capitals — A, H, I, M, O, T, U, V, W, X, Y. Water (Top↔Bottom): 9 unchanged capitals — B, C, D, E, H, I, K, O, X.",
            "दर्पण में 11 अक्षर अपरिवर्तित: A,H,I,M,O,T,U,V,W,X,Y। जल में 9: B,C,D,E,H,I,K,O,X।"
        ),
        AdvanceStudyEntry(
            "rnv_5", "reasoning_nonverbal", "Counting",
            "Counting Triangles & Squares Shortcut", "त्रिभुज व वर्ग गणना ट्रिक",
            "Triangle divided into n vertical segments from apex: Total triangles = n(n+1)/2. Grid of m×n squares: if m=n, squares = 1²+2²+...+n²; rectangles = [n(n+1)/2] × [m(m+1)/2].",
            "n भागों में बंटा त्रिभुज = n(n+1)/2। n×n वर्ग ग्रिड में कुल वर्ग = Σk²।",
            "Triangles = n(n+1)/2 | Rectangles = [m(m+1)/2]·[n(n+1)/2]"
        ),

        // 6. Hindi Letter-Writing & Précis Mastery (5)
        AdvanceStudyEntry(
            "hpl_1", "hindi_precis_letter", "Précis",
            "Précis Writing (संक्षेपण) Golden Rules", "संक्षेपण के 5 स्वर्णिम नियम",
            "1. Keep length strictly ~1/3rd of original words. 2. Give a crisp, apt title (शीर्षक). 3. Use third-person indirect style (अन्य पुरुष). 4. Drop examples, quotes & repetition. 5. Never add personal opinions.",
            "मूल गद्यांश का लगभग 1/3 भाग लिखें, सटीक शीर्षक दें, अन्य पुरुष शैली रखें और उदाहरण/व्यक्तिगत विचार हटा दें।"
        ),
        AdvanceStudyEntry(
            "hpl_2", "hindi_precis_letter", "Draft",
            "Shasakiya Patra (Official Govt Letter)", "शासकीय पत्र (औपचारिक प्रारूप)",
            "Header: Govt Dept & Letter No./Date. Left: 'प्रेषक' (Sender) & 'सेवा में' (Recipient). Subject (विषय), Reference (संदर्भ), Salutation 'महोदय,', numbered concise body, closing 'भवदीय' with signature & designation, and Endorsement (प्रतिलिपि सूचनार्थ)।",
            "क्रमांक, दिनांक, प्रेषक, सेवा में, विषय, संदर्भ, महोदय, मुख्य विषय-वस्तु, भवदीय तथा पृष्ठांकन/प्रतिलिपि आवश्यक है।"
        ),
        AdvanceStudyEntry(
            "hpl_3", "hindi_precis_letter", "Circular",
            "Paripatra (Circular) vs Anusmarak (Reminder)", "परिपत्र व अनुस्मारक में अंतर",
            "Paripatra (परिपत्र): One uniform policy instruction sent simultaneously to multiple subordinate offices. Anusmarak (अनुस्मारक): Short follow-up letter quoting previous letter number/date awaiting reply.",
            "परिपत्र एक साथ कई कार्यालयों को समान सूचना हेतु; अनुस्मारक पूर्व पत्र के संदर्भ में शीघ्र उत्तर हेतु।"
        ),
        AdvanceStudyEntry(
            "hpl_4", "hindi_precis_letter", "Essay",
            "RAS / RPSC Mains Essay Framework", "प्रभावी निबंध लेखन संरचना",
            "Introduction (10–12%): Quote/data hook + thesis. Body (75%): PESTLE dimensions (Political, Economic, Social, Tech, Legal, Env) with India & Rajasthan examples. Conclusion (12%): Balanced way forward.",
            "प्रस्तावना (10–12%), मुख्य भाग (75% — सामाजिक/आर्थिक/तकनीकी/पर्यावरणीय आयाम व राजस्थान संदर्भ), उपसंहार (संतुलित समाधान)।"
        ),
        AdvanceStudyEntry(
            "hpl_5", "hindi_precis_letter", "Shuddhi",
            "Top Hindi Spelling (वर्तनी शुद्धि) Traps", "सर्वाधिक पूछे जाने वाले वर्तनी शुद्धि शब्द",
            "अशुद्ध → शुद्ध: उज्वल → उज्ज्वल | कवयत्री → कवयित्री | आशिर्वाद → आशीर्वाद | सन्यासी → संन्यासी | अनुग्रहित → अनुगृहीत | श्रंगार → शृंगार | त्यौहार → त्योहार | अतिथी → अतिथि।",
            "RPSC, CET व LDC में हर वर्ष दोहराए जाने वाले मानक वर्तनी सुधार।"
        ),

        // 7. Typing & Computer Shortcut Speed Drills (5)
        AdvanceStudyEntry(
            "tsd_1", "typing_shortcuts_drill", "Hindi Font",
            "Kruti Dev vs Mangal (InScript / Remington)", "कृतिदेव बनाम मंगल हिंदी टाइपिंग",
            "Kruti Dev 010 is legacy non-Unicode (uses Alt codes like Alt+0161 = ँ, Alt+0170 = र्, Alt+0216 = क्र). Mangal is Unicode (InScript phonetic layout or Remington Gail) now preferred in RSSB/SSC/High Court typing tests.",
            "कृतिदेव नॉन-यूनिकोड (Alt कोड आधारित); मंगल यूनिकोड (InScript/Remington Gail)। मुख्य अंगुलियाँ ASDF व JKL; पर रखें।"
        ),
        AdvanceStudyEntry(
            "tsd_2", "typing_shortcuts_drill", "Passage",
            "Bilingual 40-WPM Drill Passage", "द्विभाषी टाइपिंग गति अभ्यास गद्यांश",
            "EN: Consistent daily typing builds muscle memory faster than long erratic sessions. Focus first on ninety-eight percent accuracy, keeping your wrists neutral and eyes strictly on the source text rather than the keys.",
            "HI: नियमित टाइपिंग अभ्यास से उंगलियों में सटीक लय बनती है। प्रारंभ में गति की अपेक्षा अठानवे प्रतिशत शुद्धता पर ध्यान दें और कीबोर्ड के बजाय स्क्रीन पर रखे मूल गद्यांश को देखकर लिखें।"
        ),
        AdvanceStudyEntry(
            "tsd_3", "typing_shortcuts_drill", "MS Word",
            "Essential MS Word Shortcuts (PYQ)", "MS Word के प्रमुख शॉर्टकट",
            "Ctrl+E (Center), Ctrl+J (Justify), Ctrl+L (Left), Ctrl+R (Right), Ctrl+K (Hyperlink), Ctrl+H (Find & Replace), Ctrl+Shift+> (Increase Font), Shift+F3 (Change Case), F7 (Spell Check), Ctrl+Enter (Page Break).",
            "Ctrl+K हाइपरलिंक, Ctrl+J जस्टिफाई, Shift+F3 केस परिवर्तन, F7 स्पेल चेक, Ctrl+Enter पेज ब्रेक।"
        ),
        AdvanceStudyEntry(
            "tsd_4", "typing_shortcuts_drill", "PPT/Web",
            "PowerPoint & Browser Exam Shortcuts", "PowerPoint व ब्राउज़र शॉर्टकट",
            "PPT: Ctrl+M (New Slide), Ctrl+N (New Presentation), F5 (Start Slideshow from beginning), Shift+F5 (Current Slide), Ctrl+D (Duplicate Slide). Browser: Ctrl+Shift+T (Reopen Closed Tab), Ctrl+Shift+N (Incognito).",
            "PPT: Ctrl+M नई स्लाइड, F5 स्लाइडशो प्रारंभ, Shift+F5 वर्तमान स्लाइड से। Ctrl+Shift+T बंद टैब पुनः खोलें।"
        ),
        AdvanceStudyEntry(
            "tsd_5", "typing_shortcuts_drill", "Windows",
            "Windows 10/11 Productivity Shortcuts", "Windows व सिस्टम शॉर्टकट",
            "Win+D (Show Desktop), Win+E (File Explorer), Win+L (Lock PC), Win+V (Clipboard History), Win+Shift+S (Snipping Tool), Alt+Tab (Switch Apps), Ctrl+Shift+Esc (Task Manager), F2 (Rename Selected File).",
            "Win+L लॉक, Win+V क्लिपबोर्ड हिस्ट्री, Ctrl+Shift+Esc टास्क मैनेजर, F2 रीनेम।"
        ),

        // 8. Exam-Day Printable Formula Posters (5)
        AdvanceStudyEntry(
            "efp_1", "exam_formula_posters", "Poster",
            "Mensuration 2D & 3D Formula Sheet", "क्षेत्रमिति 2D व 3D सूत्र पोस्टर",
            "2D Area: Circle = πr², Triangle (Heron) = √[s(s−a)(s−b)(s−c)], Trapezium = ½(a+b)h, Rhombus = ½d₁d₂. 3D Volume / TSA: Cube = a³ / 6a², Cuboid = lbh / 2(lb+bh+hl), Cylinder = πr²h / 2πr(r+h), Cone = ⅓πr²h / πr(r+l), Sphere = ⁴⁄₃πr³ / 4πr².",
            "निर्यात (PDF) बटन से प्रिंट-योग्य A4/A3 पोस्टर बनाएँ।",
            "Vol: Cyl πr²h | Cone ⅓πr²h | Sphere ⁴⁄₃πr³ | Hemi ⅔πr³"
        ),
        AdvanceStudyEntry(
            "efp_2", "exam_formula_posters", "Poster",
            "Trigonometry & Algebra Identities", "त्रिकोणमिति व बीजगणित सूत्र पोस्टर",
            "sin²θ + cos²θ = 1 | 1 + tan²θ = sec²θ | 1 + cot²θ = cosec²θ. Standard values: sin(0°,30°,45°,60°,90°) = 0, ½, 1/√2, √3/2, 1. Algebra: (a+b)³ = a³+b³+3ab(a+b); a³+b³+c³−3abc = (a+b+c)(a²+b²+c²−ab−bc−ca).",
            "यदि a+b+c = 0 हो, तो a³+b³+c³ = 3abc होता है।",
            "sin²+cos²=1 | sec²−tan²=1 | a³−b³=(a−b)(a²+ab+b²)"
        ),
        AdvanceStudyEntry(
            "efp_3", "exam_formula_posters", "Poster",
            "Physics Laws & SI Constants Sheet", "भौतिकी नियम व SI स्थिरांक पोस्टर",
            "g = 9.8 m/s² | G = 6.67×10⁻¹¹ Nm²/kg² | c = 3×10⁸ m/s | Escape velocity (Earth) = 11.2 km/s | 1 HP = 746 W | 1 kWh = 3.6×10⁶ J | 0°C = 273.15 K | −40°C = −40°F.",
            "पृथ्वी पर पलायन वेग 11.2 किमी/से; −40° पर सेल्सियस व फारेनहाइट समान होते हैं।",
            "v=u+at | s=ut+½at² | v²−u²=2as | P=W/t=VI | 1/R=1/R₁+1/R₂"
        ),
        AdvanceStudyEntry(
            "efp_4", "exam_formula_posters", "Poster",
            "Chemistry Formulas, Alloys & Ores", "रसायन सूत्र, मिश्रधातु व अयस्क पोस्टर",
            "Alloys: Brass (Cu+Zn), Bronze (Cu+Sn), Solder (Pb+Sn), Stainless Steel (Fe+Cr+Ni). Ores: Bauxite (Al), Haematite (Fe), Galena (Pb), Cinnabar (Hg), Pitchblende (U). Gypsum: CaSO₄·2H₂O | POP: CaSO₄·½H₂O.",
            "पीतल (तांबा+जस्ता), कांसा (तांबा+टिन), सोल्डर (सीसा+टिन), बॉक्साइट (Al), सिनाबार (Hg)।",
            "pH < 7 Acid | pH = 7 Neutral | pH > 7 Base | Avogadro = 6.022×10²³"
        ),
        AdvanceStudyEntry(
            "efp_5", "exam_formula_posters", "Poster",
            "Fraction-to-% & Squares/Cubes Table", "प्रतिशत-भिन्न व वर्ग-घन त्वरित तालिका",
            "1/2=50%, 1/3=33.33%, 1/4=25%, 1/5=20%, 1/6=16.67%, 1/7=14.28%, 1/8=12.5%, 1/9=11.11%, 1/11=9.09%, 1/12=8.33%, 1/16=6.25%. Cubes: 6³=216, 7³=343, 8³=512, 9³=729, 11³=1331, 12³=1728, 13³=2197, 15³=3375.",
            "तेज़ प्रतिशत व CI गणना के लिए मुख्य भिन्न-प्रतिशत व 1–15 तक घन कंठस्थ रखें।",
            "1/6=16⅔% | 1/7=14²⁄₇% | 1/8=12½% | 1/11=9¹⁄₁₁%"
        )
    )

    val gradedMcqs: List<GradedBilingualMcq> = listOf(
        // 1. Rajasthan Schemes & Budget
        GradedBilingualMcq(
            BilingualMcq(
                "adv2_rsb_1", "Rajasthan GK",
                "Rajasthan's Bhadla Solar Park, one of the world's largest solar parks, is located in which district region?",
                "विश्व के सबसे बड़े सौर पार्कों में शामिल 'भड़ला सोलर पार्क' राजस्थान के किस क्षेत्र में है?",
                listOf("Udaipur / उदयपुर", "Jodhpur (Phalodi) / जोधपुर (फलोदी)", "Kota / कोटा", "Ajmer / अजमेर"),
                1,
                "Bhadla Solar Park lies in the arid Thar region of Jodhpur/Phalodi district.",
                "भड़ला सोलर पार्क थार क्षेत्र (जोधपुर/फलोदी) में स्थित है।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv2_rsb_2", "Rajasthan GK",
                "Which scheme in Rajasthan provides financial & schooling assistance specifically for orphaned/vulnerable children?",
                "राजस्थान की कौन-सी योजना अनाथ एवं वंचित बच्चों की शिक्षा व पालन-पोषण हेतु आर्थिक सहायता देती है?",
                listOf("Palanhar Yojana / पालनहार योजना", "Anuprati Yojana / अनुप्रति योजना", "Mahila Nidhi / महिला निधि", "KUSUM Yojana"),
                0,
                "Palanhar gives monthly assistance to foster families raising eligible children.",
                "पालनहार योजना के तहत पात्र बच्चों के पालन-पोषण व शिक्षा हेतु मासिक सहायता दी जाती है।"
            ),
            QuestionDifficulty.MEDIUM
        ),

        // 2. Ancient & Medieval Chronology
        GradedBilingualMcq(
            BilingualMcq(
                "adv2_iam_1", "India Static GK",
                "Which Indus Valley site is famous for a brick dockyard in Gujarat?",
                "गुजरात स्थित कौन-सा सिंधु घाटी स्थल गोदीबाड़ा (Dockyard) के लिए प्रसिद्ध है?",
                listOf("Kalibangan / कालीबंगा", "Lothal / लोथल", "Harappa / हड़प्पा", "Banawali / बनावली"),
                1,
                "Lothal on the Bhogava river featured a tidal dockyard.",
                "भोगवा नदी किनारे स्थित लोथल अपने बंदरगाह/गोदीबाड़ा के लिए प्रसिद्ध है।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv2_iam_2", "India Static GK",
                "Who deciphered Emperor Ashoka's Brahmi edicts for the first time in 1837?",
                "1837 में सम्राट अशोक के ब्राह्मी शिलालेखों को सर्वप्रथम किसने पढ़ा?",
                listOf("Alexander Cunningham", "James Prinsep / जेम्स प्रिंसेप", "John Marshall", "Max Müller"),
                1,
                "James Prinsep deciphered the Brahmi script inscriptions in 1837.",
                "जेम्स प्रिंसेप ने 1837 में ब्राह्मी लिपि के अभिलेखों का वाचन किया।"
            ),
            QuestionDifficulty.HARD
        ),

        // 3. Indian Geography: Rivers, Passes & Soils
        GradedBilingualMcq(
            BilingualMcq(
                "adv2_igp_1", "India Static GK",
                "At which confluence do the Alaknanda and Bhagirathi merge to form the Ganga?",
                "अलकनंदा व भागीरथी किस संगम स्थल पर मिलकर 'गंगा' कहलाती हैं?",
                listOf("Rudraprayag", "Devprayag / देवप्रयाग", "Karnaprayag", "Vishnuprayag"),
                1,
                "Devprayag (Uttarakhand) marks the formation of the Ganga.",
                "उत्तराखंड के देवप्रयाग में अलकनंदा व भागीरथी मिलकर गंगा बनती हैं।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv2_igp_2", "India Static GK",
                "Which mountain pass connects Srinagar with Leh?",
                "कौन-सा पर्वतीय दर्रा श्रीनगर को लेह से जोड़ता है?",
                listOf("Nathu La", "Zoji La / ज़ोजिला", "Shipki La", "Bomdi La"),
                1,
                "Zoji La lies in the Himalayas between Kashmir Valley and Ladakh.",
                "ज़ोजिला दर्रा श्रीनगर व लेह (लद्दाख) को जोड़ता है।"
            ),
            QuestionDifficulty.MEDIUM
        ),

        // 4. Polity Articles, Amendments & Schedules
        GradedBilingualMcq(
            BilingualMcq(
                "adv2_pam_1", "Polity & Economy",
                "Which Amendment lowered India's voting age from 21 years to 18 years?",
                "किस संविधान संशोधन द्वारा मतदान की आयु 21 से घटाकर 18 वर्ष की गई?",
                listOf("42nd Amendment", "44th Amendment", "61st Amendment / 61वाँ संशोधन", "73rd Amendment"),
                2,
                "The 61st Constitutional Amendment Act, 1989 amended Article 326.",
                "61वें संशोधन (1989) द्वारा अनुच्छेद 326 के तहत मतदान आयु 18 वर्ष हुई।"
            ),
            QuestionDifficulty.MEDIUM
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv2_pam_2", "Polity & Economy",
                "How many subjects are listed in the 11th Schedule (Panchayats) of the Constitution?",
                "संविधान की 11वीं अनुसूची (पंचायती राज) में कुल कितने विषय शामिल हैं?",
                listOf("18 subjects", "22 subjects", "29 subjects / 29 विषय", "12 subjects"),
                2,
                "73rd Amendment added 11th Schedule with 29 subjects; 12th Schedule has 18 subjects.",
                "11वीं अनुसूची में 29 विषय और 12वीं अनुसूची में 18 विषय हैं।"
            ),
            QuestionDifficulty.HARD
        ),

        // 5. Non-Verbal & Visual Reasoning
        GradedBilingualMcq(
            BilingualMcq(
                "adv2_rnv_1", "Maths & Reasoning",
                "A cube painted on all faces is cut into 64 equal small cubes (n = 4). How many small cubes have NO face painted?",
                "सभी ओर से रंगे घन को 64 छोटे घनों (n = 4) में काटने पर कितने घन पूरी तरह रंगहीन होंगे?",
                listOf("4", "8", "12", "16"),
                1,
                "0-face painted cubes = (n − 2)³ = (4 − 2)³ = 8.",
                "रंगहीन घन = (n−2)³ = 2³ = 8।"
            ),
            QuestionDifficulty.HARD
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv2_rnv_2", "Maths & Reasoning",
                "In a standard dice, which number lies opposite to 2?",
                "एक मानक पासे (Standard Dice) में 2 के विपरीत कौन-सी संख्या होगी?",
                listOf("3", "4", "5", "6"),
                2,
                "Opposite faces on a standard dice sum to 7 → 7 − 2 = 5.",
                "मानक पासे के विपरीत फलकों का योग 7 होता है → 7−2 = 5।"
            ),
            QuestionDifficulty.EASY
        ),

        // 6. Hindi Précis & Letter Mastery
        GradedBilingualMcq(
            BilingualMcq(
                "adv2_hpl_1", "Hindi & English",
                "संक्षेपण (Précis) की लंबाई मूल गद्यांश का लगभग कितना भाग होनी चाहिए?",
                "Roughly what fraction of the original passage should a Précis (संक्षेपण) be?",
                listOf("1/2 भाग", "1/3 भाग / One-third", "2/3 भाग", "समान लंबाई"),
                1,
                "Standard précis writing condenses the passage to roughly one-third length.",
                "मानक संक्षेपण मूल गद्यांश का लगभग एक-तिहाई (1/3) होता है।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv2_hpl_2", "Hindi & English",
                "निम्नलिखित में से वर्तनी की दृष्टि से शुद्ध शब्द कौन-सा है?",
                "Select the correctly spelled Hindi word:",
                listOf("कवयत्री", "कवयित्री", "कविइत्री", "कवियत्री"),
                1,
                "The standard correct spelling is 'कवयित्री' (poetess).",
                "शुद्ध वर्तनी 'कवयित्री' है।"
            ),
            QuestionDifficulty.MEDIUM
        ),

        // 7. Typing & Shortcuts
        GradedBilingualMcq(
            BilingualMcq(
                "adv2_tsd_1", "Computer GK",
                "Which shortcut key inserts a new slide in Microsoft PowerPoint?",
                "Microsoft PowerPoint में नई स्लाइड जोड़ने की शॉर्टकट कुंजी कौन-सी है?",
                listOf("Ctrl + N", "Ctrl + M", "Ctrl + S", "Ctrl + D"),
                1,
                "Ctrl+M adds a new slide; Ctrl+N creates a brand-new presentation file.",
                "Ctrl+M से नई स्लाइड जुड़ती है; Ctrl+N से नई प्रेज़ेंटेशन फ़ाइल बनती है।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv2_tsd_2", "Computer GK",
                "Which shortcut opens Windows Task Manager directly?",
                "Windows में सीधे Task Manager खोलने का शॉर्टकट क्या है?",
                listOf("Alt + F4", "Win + L", "Ctrl + Shift + Esc", "Ctrl + Tab"),
                2,
                "Ctrl+Shift+Esc launches Task Manager directly.",
                "Ctrl+Shift+Esc सीधे टास्क मैनेजर खोलता है।"
            ),
            QuestionDifficulty.MEDIUM
        ),

        // 8. Exam-Day Formula Posters
        GradedBilingualMcq(
            BilingualMcq(
                "adv2_efp_1", "General Science",
                "At what temperature do the Celsius (°C) and Fahrenheit (°F) scales show the exact same reading?",
                "किस तापमान पर सेल्सियस और फारेनहाइट पैमाने का मान समान होता है?",
                listOf("0°", "−32°", "−40°", "−273°"),
                2,
                "F = (9/5)C + 32 ⇒ at −40, both read −40.",
                "−40°C = −40°F।"
            ),
            QuestionDifficulty.MEDIUM
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv2_efp_2", "General Science",
                "What is the escape velocity from Earth's surface?",
                "पृथ्वी की सतह से पलायन वेग (Escape Velocity) कितना होता है?",
                listOf("7.9 km/s", "9.8 km/s", "11.2 km/s", "14.5 km/s"),
                2,
                "Earth's escape velocity is 11.2 km/s (orbital velocity near surface is ~7.9 km/s).",
                "पृथ्वी से पलायन वेग लगभग 11.2 किमी/से होता है।"
            ),
            QuestionDifficulty.HARD
        )
    )
}
