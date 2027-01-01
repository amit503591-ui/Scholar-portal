package com.example.data

data class ExamTopicTrend(
    val topicEn: String,
    val topicHi: String,
    val weightPct: Int,
    val freqLabelEn: String,
    val freqLabelHi: String,
    val hotSubtopicsEn: String,
    val hotSubtopicsHi: String
)

data class ExamTrendProfile(
    val id: String,
    val examNameEn: String,
    val examNameHi: String,
    val totalQs: Int,
    val topics: List<ExamTopicTrend>
)

data class MnemonicCardItem(
    val id: String,
    val subjectEn: String,
    val subjectHi: String,
    val titleEn: String,
    val titleHi: String,
    val trickEn: String,
    val trickHi: String,
    val expansionEn: String,
    val expansionHi: String
)

data class OfficialLetterTemplate(
    val id: String,
    val typeEn: String,
    val typeHi: String,
    val keyRuleEn: String,
    val keyRuleHi: String,
    val formatEn: String,
    val formatHi: String
)

data class RapidFireItem(
    val id: String,
    val subjectEn: String,
    val subjectHi: String,
    val frontEn: String,
    val frontHi: String,
    val backEn: String,
    val backHi: String
)

object ScholarAdvancedCatalogs {

    val trendProfiles: List<ExamTrendProfile> = listOf(
        ExamTrendProfile(
            id = "rssb_cet",
            examNameEn = "RSSB CET (Grad / 10+2)",
            examNameHi = "RSSB CET (स्नातक / 10+2)",
            totalQs = 150,
            topics = listOf(
                ExamTopicTrend("Rajasthan History, Art & Culture", "राजस्थान इतिहास, कला व संस्कृति", 22, "Very High • ~33 Qs", "अत्यधिक • ~33 प्रश्न", "Forts, Peasant Movements, 1857, Fairs, Folk Dances, Integration 7 Stages", "दुर्ग, किसान आंदोलन, 1857 क्रांति, मेले, लोकनृत्य, एकीकरण के 7 चरण"),
                ExamTopicTrend("Rajasthan & India Geography", "राजस्थान व भारत भूगोल", 16, "High • ~24 Qs", "उच्च • ~24 प्रश्न", "Rivers, Lakes, Aravalli peaks, Minerals, Soils, Monsoon, Wildlife", "नदियाँ, झीलें, अरावली चोटियाँ, खनिज, मिट्टी, मानसून, वन्यजीव"),
                ExamTopicTrend("Polity & Economy (Raj + India)", "राजव्यवस्था व अर्थव्यवस्था", 15, "High • ~22 Qs", "उच्च • ~22 प्रश्न", "Articles 12–51, Panchayati Raj, Budget, Schemes, RBI, NITI Aayog", "अनुच्छेद 12–51, पंचायती राज, बजट, योजनाएँ, RBI, नीति आयोग"),
                ExamTopicTrend("Reasoning & Quantitative Aptitude", "तर्कशक्ति व गणित", 20, "Very High • ~30 Qs", "अत्यधिक • ~30 प्रश्न", "Percentage, SI/CI, Profit-Loss, Ratio, Blood Relation, Syllogism, Coding", "प्रतिशत, ब्याज, लाभ-हानि, अनुपात, रक्त संबंध, न्याय निगमन"),
                ExamTopicTrend("General Science & Computer", "सामान्य विज्ञान व कंप्यूटर", 14, "High • ~21 Qs", "उच्च • ~21 प्रश्न", "Vitamins, Diseases, Optics, Acids, MS Excel formulas, Shortcuts, Networking", "विटामिन, रोग, प्रकाशिकी, अम्ल, Excel सूत्र, शॉर्टकट, नेटवर्किंग"),
                ExamTopicTrend("Hindi & English Language", "हिंदी एवं अंग्रेज़ी व्याकरण", 13, "Medium-High • ~20 Qs", "मध्यम-उच्च • ~20 प्रश्न", "Sandhi, Samas, Official Letters, Tenses, Active/Passive, Idioms", "संधि, समास, पत्र लेखन, काल, वाच्य, मुहावरे")
            )
        ),
        ExamTrendProfile(
            id = "patwar_vdo",
            examNameEn = "Rajasthan Patwar / VDO",
            examNameHi = "राजस्थान पटवार / ग्राम विकास अधिकारी",
            totalQs = 150,
            topics = listOf(
                ExamTopicTrend("Rajasthan GK & Rural Dev", "राजस्थान जीके व ग्रामीण विकास", 28, "Very High", "अत्यधिक", "Panchayati Raj, Land revenue terms, Tribes, Dialects, Folk art", "पंचायती राज, भू-राजस्व शब्दावली, जनजातियाँ, बोलियाँ, लोककला"),
                ExamTopicTrend("Math & Reasoning", "गणित व तर्कशक्ति", 27, "Very High", "अत्यधिक", "Mensuration, Average, Percentage, Data Interpretation, Series", "क्षेत्रमिति, औसत, प्रतिशत, डेटा व्याख्या, श्रेणी"),
                ExamTopicTrend("Hindi & English", "हिंदी व अंग्रेज़ी", 17, "High", "उच्च", "Shuddh-Ashuddh, Vilom, Paryayvachi, Prepositions, Narration", "शुद्ध-अशुद्ध, विलोम, पर्यायवाची, अव्यय, कथन"),
                ExamTopicTrend("India GK & Science", "भारत जीके व विज्ञान", 18, "High", "उच्च", "Modern History, Constitution, Human Body, Space/ISRO", "आधुनिक इतिहास, संविधान, मानव शरीर, इसरो"),
                ExamTopicTrend("Basic Computer", "बेसिक कंप्यूटर", 10, "Scoring", "स्कोरिंग", "OS, MS Word/Excel/PPT, RAM/ROM, Cyber threats", "ऑपरेटिंग सिस्टम, MS ऑफिस, मेमोरी, साइबर सुरक्षा")
            )
        ),
        ExamTrendProfile(
            id = "ssc_cgl",
            examNameEn = "SSC CGL / CHSL",
            examNameHi = "SSC CGL / CHSL",
            totalQs = 100,
            topics = listOf(
                ExamTopicTrend("Quantitative Aptitude", "गणित", 25, "25% Fixed", "25% निश्चित", "Trigonometry, Geometry, Algebra, Ratio, Time-Work, Profit-Loss", "त्रिकोणमिति, ज्यामिति, बीजगणित, अनुपात, समय-कार्य"),
                ExamTopicTrend("English Comprehension", "अंग्रेज़ी बोध", 25, "25% Fixed", "25% निश्चित", "Cloze test, Error spotting, Vocab, Idioms, Active/Passive", "क्लोज़ टेस्ट, त्रुटि, शब्दावली, मुहावरे, वाच्य"),
                ExamTopicTrend("General Intelligence", "सामान्य बुद्धिमत्ता", 25, "25% Fixed", "25% निश्चित", "Analogy, Number series, Mirror image, Venn diagram, Syllogism", "सादृश्यता, संख्या श्रेणी, दर्पण प्रतिबिंब, वेन आरेख"),
                ExamTopicTrend("General Awareness & Static GK", "सामान्य जागरूकता व स्टैटिक जीके", 25, "25% Fixed", "25% निश्चित", "Dances, Festivals, Articles, Budgets, Current Awards, Science", "नृत्य, त्योहार, अनुच्छेद, बजट, पुरस्कार, विज्ञान")
            )
        ),
        ExamTrendProfile(
            id = "rrb_ntpc",
            examNameEn = "RRB NTPC Graduate",
            examNameHi = "RRB NTPC स्नातक",
            totalQs = 100,
            topics = listOf(
                ExamTopicTrend("General Awareness & Current Affairs", "सामान्य जागरूकता व समसामयिकी", 40, "40% Highest", "40% सर्वाधिक", "Railways, ISRO, Schemes, History, Polity, Computer, Static GK", "रेलवे, इसरो, योजनाएँ, इतिहास, राजव्यवस्था, कंप्यूटर"),
                ExamTopicTrend("Mathematics", "गणित", 30, "30% Fixed", "30% निश्चित", "Number System, LCM/HCF, CI/SI, Train/Speed, Statistics", "संख्या पद्धति, ल.स./म.स., ब्याज, रेलगाड़ी/चाल, सांख्यिकी"),
                ExamTopicTrend("General Intelligence & Reasoning", "तर्कशक्ति", 30, "30% Fixed", "30% निश्चित", "Statement-Conclusion, Puzzles, Seating, Coding-Decoding", "कथन-निष्कर्ष, पहेली, बैठक व्यवस्था, कोडिंग-डिकोडिंग")
            )
        )
    )

    val statementDrillMcqs: List<BilingualMcq> = listOf(
        BilingualMcq(
            "stmt_1", "Assertion–Reason / कथन-कारण",
            "Assertion (A): Article 32 is called the 'Heart and Soul' of the Indian Constitution.\nReason (R): It empowers citizens to move the Supreme Court directly for enforcement of Fundamental Rights.",
            "अभिकथन (A): अनुच्छेद 32 को भारतीय संविधान की 'आत्मा और हृदय' कहा जाता है।\nकारण (R): यह नागरिकों को मौलिक अधिकारों के प्रवर्तन हेतु सीधे सर्वोच्च न्यायालय जाने का अधिकार देता है।",
            listOf("Both A & R true; R explains A / दोनों सही, R सही व्याख्या", "Both true; R does not explain A / दोनों सही, व्याख्या नहीं", "A true, R false / A सही, R गलत", "A false, R true / A गलत, R सही"),
            0,
            "Dr. B.R. Ambedkar called Art. 32 the heart & soul because it directly guarantees enforcement of Fundamental Rights.",
            "डॉ. आंबेडकर ने अनुच्छेद 32 को संविधान की आत्मा कहा क्योंकि यह सीधे मौलिक अधिकारों की रक्षा की गारंटी देता है।"
        ),
        BilingualMcq(
            "stmt_2", "Statement I & II / कथन I व II",
            "Statement I: Kumbhalgarh Fort wall is roughly 36 km long.\nStatement II: It is located in Pali district of Rajasthan.",
            "कथन I: कुंभलगढ़ दुर्ग की दीवार लगभग 36 किमी लंबी है।\nकथन II: यह राजस्थान के पाली जिले में स्थित है।",
            listOf("Both I & II true / दोनों सत्य", "I true, II false / I सत्य, II असत्य", "I false, II true / I असत्य, II सत्य", "Both false / दोनों असत्य"),
            1,
            "Kumbhalgarh Fort is in Rajsamand district (not Pali). Its 36 km wall is the second longest after the Great Wall of China.",
            "कुंभलगढ़ दुर्ग राजसमंद जिले में स्थित है (पाली में नहीं)। इसकी 36 किमी दीवार विश्व की दूसरी सबसे लंबी दीवार है।"
        ),
        BilingualMcq(
            "stmt_3", "Match the Following / सुमेलित करें",
            "Match List-I (Vitamins) with List-II (Deficiency):\nA. Vitamin A  B. Vitamin B1  C. Vitamin C  D. Vitamin D\n1. Scurvy  2. Rickets  3. Night Blindness  4. Beriberi",
            "सूची-I (विटामिन) को सूची-II (कमी रोग) से सुमेलित करें:\nA. विटामिन A  B. विटामिन B1  C. विटामिन C  D. विटामिन D\n1. स्कर्वी  2. रिकेट्स  3. रतौंधी  4. बेरी-बेरी",
            listOf("A-3, B-4, C-1, D-2", "A-4, B-3, C-2, D-1", "A-3, B-1, C-4, D-2", "A-2, B-4, C-1, D-3"),
            0,
            "A → Night Blindness (3), B1 → Beriberi (4), C → Scurvy (1), D → Rickets (2).",
            "A → रतौंधी (3), B1 → बेरी-बेरी (4), C → स्कर्वी (1), D → रिकेट्स (2)।"
        ),
        BilingualMcq(
            "stmt_4", "Assertion–Reason / कथन-कारण",
            "Assertion (A): Luni River turns saline after Balotra.\nReason (R): High salt deposits in western Thar basin dissolve into the river water.",
            "अभिकथन (A): लूनी नदी बालोतरा के बाद खारी हो जाती है।\nकारण (R): पश्चिमी थार के लवणीय जमाव नदी के पानी में घुल जाते हैं।",
            listOf("Both A & R true; R explains A / दोनों सही, R सही व्याख्या", "Both true; R does not explain A", "A true, R false", "A false, R true"),
            0,
            "Originating in Nag Pahar (Ajmer), Luni is sweet up to Balotra and saline thereafter due to desert salinity.",
            "नाग पहाड़ (अजमेर) से निकलने वाली लूनी बालोतरा तक मीठी और आगे मरुस्थलीय लवणता के कारण खारी हो जाती है।"
        ),
        BilingualMcq(
            "stmt_5", "Statement I & II / कथन I व II",
            "Statement I: RAM is non-volatile memory.\nStatement II: ROM stores the BIOS/boot instructions permanently.",
            "कथन I: RAM एक गैर-वाष्पशील (Non-volatile) मेमोरी है।\nकथन II: ROM स्थायी रूप से BIOS/बूट निर्देशों को संग्रहित करती है।",
            listOf("Both true / दोनों सत्य", "I true, II false", "I false, II true / I असत्य, II सत्य", "Both false / दोनों असत्य"),
            2,
            "RAM is volatile (loses data on power-off); ROM is non-volatile and keeps boot instructions.",
            "RAM वाष्पशील (volatile) मेमोरी है; बिजली बंद होने पर डेटा मिट जाता है। ROM स्थायी है।"
        ),
        BilingualMcq(
            "stmt_6", "Match the Following / सुमेलित करें",
            "Match Rajasthan Folk Dances with Regions:\nA. Ghoomar  B. Kalbeliya  C. Fire Dance (Agni)  D. Bhavai\n1. Bikaner (Jasnatis)  2. Udaipur/Mewar  3. State Dance  4. UNESCO 2010",
            "राजस्थान के लोकनृत्यों को सुमेलित करें:\nA. घूमर  B. कालबेलिया  C. अग्नि नृत्य  D. भवाई\n1. बीकानेर (जसनाथी)  2. मेवाड़/उदयपुर  3. राज्य नृत्य  4. UNESCO 2010",
            listOf("A-3, B-4, C-1, D-2", "A-1, B-2, C-3, D-4", "A-3, B-2, C-4, D-1", "A-4, B-3, C-1, D-2"),
            0,
            "Ghoomar is Rajasthan's state dance; Kalbeliya got UNESCO Intangible Heritage status in 2010; Agni dance is performed by Jasnathis of Bikaner.",
            "घूमर राज्य नृत्य है; कालबेलिया 2010 में UNESCO में शामिल हुआ; अग्नि नृत्य बीकानेर के जसनाथी सिद्धों द्वारा किया जाता है।"
        ),
        BilingualMcq(
            "stmt_7", "Statement I & II / कथन I व II",
            "Statement I: The Tropic of Cancer passes through 8 Indian states.\nStatement II: In Rajasthan, it crosses Banswara and the southern tip of Dungarpur.",
            "कथन I: कर्क रेखा भारत के 8 राज्यों से गुजरती है।\nकथन II: राजस्थान में यह बांसवाड़ा एवं डूंगरपुर के दक्षिणी छोर से गुजरती है।",
            listOf("Both I & II true / दोनों सत्य", "I true, II false", "I false, II true", "Both false"),
            0,
            "States: Gujarat, Rajasthan, MP, Chhattisgarh, Jharkhand, West Bengal, Tripura, Mizoram (8 total).",
            "8 राज्य: गुजरात, राजस्थान, मध्य प्रदेश, छत्तीसगढ़, झारखंड, प. बंगाल, त्रिपुरा, मिज़ोरम।"
        ),
        BilingualMcq(
            "stmt_8", "Assertion–Reason / कथन-कारण",
            "Assertion (A): Concave mirrors are used in car headlights.\nReason (R): A bulb at the focus produces a strong parallel beam of light.",
            "अभिकथन (A): वाहनों की हेडलाइट में अवतल दर्पण प्रयुक्त होता है।\nकारण (R): फोकस पर स्थित बल्ब प्रकाश की समानांतर किरण पुंज उत्पन्न करता है।",
            listOf("Both A & R true; R explains A / दोनों सही, R सही व्याख्या", "Both true; R does not explain A", "A true, R false", "A false, R true"),
            0,
            "Concave mirrors reflect rays from focus parallel to the principal axis, giving long-range illumination.",
            "अवतल दर्पण फोकस से आने वाली किरणों को समानांतर परावर्तित करता है।"
        ),
        BilingualMcq(
            "stmt_9", "Match the Following / सुमेलित करें",
            "Match Constitutional Amendments:\nA. 42nd (1976)  B. 44th (1978)  C. 61st (1988)  D. 73rd (1992)\n1. Panchayati Raj  2. Voting age 21→18  3. Mini-Constitution  4. Right to Property moved to 300A",
            "संवैधानिक संशोधनों को सुमेलित करें:\nA. 42वाँ  B. 44वाँ  C. 61वाँ  D. 73वाँ\n1. पंचायती राज  2. मतदान आयु 21→18  3. लघु संविधान  4. संपत्ति अधिकार 300A",
            listOf("A-3, B-4, C-2, D-1", "A-1, B-2, C-3, D-4", "A-3, B-2, C-4, D-1", "A-4, B-3, C-1, D-2"),
            0,
            "42nd = Mini-Constitution, 44th = Property Art 300A, 61st = Voting age 18, 73rd = Panchayati Raj.",
            "42वाँ = लघु संविधान, 44वाँ = संपत्ति अधिकार 300A, 61वाँ = आयु 18, 73वाँ = पंचायती राज।"
        ),
        BilingualMcq(
            "stmt_10", "Statement I & II / कथन I व II",
            "Statement I: Phishing uses fake emails/links to steal passwords.\nStatement II: HTTPS uses TLS/SSL encryption for secure transfer.",
            "कथन I: फ़िशिंग पासवर्ड चुराने हेतु नकली ईमेल/लिंक का उपयोग करती है।\nकथन II: HTTPS सुरक्षित डेटा ट्रांसफर के लिए TLS/SSL एन्क्रिप्शन का उपयोग करता है।",
            listOf("Both I & II true / दोनों सत्य", "I true, II false", "I false, II true", "Both false"),
            0,
            "Always verify HTTPS lock and sender domains to prevent phishing.",
            "फ़िशिंग से बचने हेतु हमेशा HTTPS एवं प्रेषक का डोमेन जांचें।"
        )
    )

    val mnemonics: List<MnemonicCardItem> = listOf(
        MnemonicCardItem("mn_1", "Polity", "राजव्यवस्था", "Tropic of Cancer States (8)", "कर्क रेखा के 8 राज्य", "MITR PAR GAMCHA JHAR", "मित्र पर गमछा झार", "Mizoram, Tripura, WB, Rajasthan, Gujarat, MP, Chhattisgarh, Jharkhand", "मिज़ोरम, त्रिपुरा, पं. बंगाल, राजस्थान, गुजरात, मध्य प्रदेश, छत्तीसगढ़, झारखंड"),
        MnemonicCardItem("mn_2", "Polity", "राजव्यवस्था", "8th Schedule Languages (Early + New)", "8वीं अनुसूची में जोड़ी गई भाषाएँ", "21-Sindhi, 71-NaMaK, 92-BDMS", "21-सिंधी, 71-नमक, 92-बोडमास", "71st: Nepali, Manipuri, Konkani • 92nd: Bodo, Dogri, Maithili, Santhali", "71वाँ: नेपाली, मणिपुरी, कोंकणी • 92वाँ: बोडो, डोगरी, मैथिली, संथाली"),
        MnemonicCardItem("mn_3", "Polity", "राजव्यवस्था", "Schedules of Constitution (12)", "संविधान की 12 अनुसूचियाँ", "TEARS OF OLD PM", "टीयर्स ऑफ ओल्ड पी.एम.", "Territory, Emoluments, Affirmations, Rajya Sabha, Scheduled Areas, Other Tribal, Federal, Official Lang, Land Reform, Defection, Panchayats, Municipalities", "राज्य क्षेत्र, वेतन, शपथ, राज्यसभा, अनुसूचित क्षेत्र, अन्य जनजाति, संघ सूची, भाषाएँ, भूमि सुधार, दल-बदल, पंचायत, नगरपालिका"),
        MnemonicCardItem("mn_4", "Science", "विज्ञान", "Fat vs Water Soluble Vitamins", "वसा व जल में घुलनशील विटामिन", "KEDA is Fat • BC is Water", "कीड़ा (KEDA) वसा में • BC पानी में", "Vitamins K, E, D, A dissolve in fat; Vitamins B-complex & C dissolve in water.", "विटामिन K, E, D, A वसा में और B, C जल में घुलते हैं।"),
        MnemonicCardItem("mn_5", "Science", "विज्ञान", "Colours of Rainbow (Order)", "इंद्रधनुष के रंगों का क्रम", "VIBGYOR", "बैजानीहपीनाला", "Violet, Indigo, Blue, Green, Yellow, Orange, Red (Red has max wavelength).", "बैंगनी, जामुनी, नीला, हरा, पीला, नारंगी, लाल (लाल की तरंगदैर्ध्य सर्वाधिक)।"),
        MnemonicCardItem("mn_6", "Science", "विज्ञान", "Reactivity Series (Top metals)", "सक्रियता श्रेणी (शीर्ष धातुएँ)", "Kedar Nath Ka Mali Aloo Zara Feeka", "केदार नाथ का माली आलू ज़रा फीका", "K > Na > Ca > Mg > Al > Zn > Fe > Pb > Cu > Ag > Au", "पोटैशियम सबसे अधिक क्रियाशील; सोना सबसे कम।"),
        MnemonicCardItem("mn_7", "Rajasthan", "राजस्थान", "7 Stages of Rajasthan Integration", "राजस्थान एकीकरण के 7 चरण", "MP Se Bajar Chala Rajasthan", "म.प. से बाजार चला राजस्थान", "Matsya (18 Mar 48), Purv Raj, Sanyukt, Brihat, Sanyukt-Brihat, Raj Sangh, Final (1 Nov 56)", "मत्स्य संघ, पूर्व राजस्थान, संयुक्त, वृहत, संयुक्त-वृहत, राजस्थान संघ, अंतिम पुनर्गठन (1 नवंबर 1956)"),
        MnemonicCardItem("mn_8", "Rajasthan", "राजस्थान", "Districts with NO Perennial River", "बिना बारहमासी नदी वाले जिले", "Bi-Chu-Pha", "बी-चू-फ", "Bikaner, Churu, and Phalodi arid belt have no perennial rivers.", "बीकानेर, चूरू और फलौदी क्षेत्र में कोई बारहमासी नदी नहीं बहती।"),
        MnemonicCardItem("mn_9", "Rajasthan", "राजस्थान", "Major Saline Lakes", "प्रमुख खारे पानी की झीलें", "Sari Ka Pallu Kutta Phade Re", "साड़ी का पल्लू कुत्ता फाड़े रे", "Sambhar, Didwana, Pachpadra, Lunkaransar, Kuchaman, Tal Chhapar, Phalodi, Rewasa", "सांभर, डीडवाना, पचपदरा, लूणकरणसर, कुचामन, ताल छापर, फलौदी, रेवासा।"),
        MnemonicCardItem("mn_10", "Geography", "भूगोल", "Planets from the Sun", "सूर्य से ग्रहों का क्रम", "My Very Educated Mother Just Served Us Noodles", "बुध-शुक्र-पृथ्वी-मंगल-बृहस्पति-शनि-अरुण-वरुण", "Mercury, Venus, Earth, Mars, Jupiter, Saturn, Uranus, Neptune.", "सूर्य के सबसे निकट बुध, सबसे गर्म शुक्र, सबसे बड़ा बृहस्पति।"),
        MnemonicCardItem("mn_11", "History", "इतिहास", "Mughal Emperors Order", "मुगल बादशाहों का क्रम", "BHAJSA", "भाजसा", "Babur → Humayun → Akbar → Jahangir → Shah Jahan → Aurangzeb", "बाबर → हुमायूँ → अकबर → जहाँगीर → शाहजहाँ → औरंगज़ेब"),
        MnemonicCardItem("mn_12", "History", "इतिहास", "Delhi Sultanate Dynasties", "दिल्ली सल्तनत के वंश", "Gul Khile To Saans Lo", "गुल खिले तो साँस लो", "Slave (Ghulam) → Khilji → Tughlaq → Sayyid → Lodi", "गुलाम → खिलजी → तुगलक → सैय्यद → लोदी"),
        MnemonicCardItem("mn_13", "Computer", "कंप्यूटर", "OSI Model 7 Layers (Bottom→Top)", "OSI मॉडल की 7 परतें", "Please Do Not Throw Sausage Pizza Away", "पी.डी.एन.टी.एस.पी.ए.", "Physical, Data Link, Network, Transport, Session, Presentation, Application", "भौतिक, डेटा लिंक, नेटवर्क, ट्रांसपोर्ट, सत्र, प्रस्तुति, अनुप्रयोग"),
        MnemonicCardItem("mn_14", "Computer", "कंप्यूटर", "Key MS Excel Shortcuts", "MS Excel मुख्य शॉर्टकट", "F2 Edit • F4 Lock • Ctrl+; Date", "F2 संपादन • F4 लॉक • Ctrl+; तिथि", "Use F4 to toggle \$A\$1 absolute reference; Alt+= for AutoSum.", "F4 से \$A\$1 निरपेक्ष संदर्भ; Alt+= से स्वतः योग (AutoSum)।"),
        MnemonicCardItem("mn_15", "Geography", "भूगोल", "Bordering Nations of India (Length)", "भारत की सीमा से लगे देश (लंबाई क्रम)", "BACHPAN Mein MBA", "बचपन में एमबीए", "Bangladesh > China > Pakistan > Nepal > Myanmar > Bhutan > Afghanistan", "बांग्लादेश (4,096 किमी) सर्वाधिक; अफ़ग़ानिस्तान (106 किमी) न्यूनतम।"),
        MnemonicCardItem("mn_16", "Polity", "राजव्यवस्था", "5 Supreme Court Writs (Art 32)", "सर्वोच्च न्यायालय की 5 रिट", "CPM Has Queen", "बं-प-प्र-उ-अ", "Habeas Corpus, Mandamus, Prohibition, Certiorari, Quo Warranto", "बंदी प्रत्यक्षीकरण, परमादेश, प्रतिषेध, उत्प्रेषण, अधिकार पृच्छा")
    )

    val officialLetterTemplates: List<OfficialLetterTemplate> = listOf(
        OfficialLetterTemplate(
            "lt_official", "Official Letter", "शासकीय पत्र (कार्यालय पत्र)",
            "Formal tone, 3rd person/passive style, carries file no., date, subject, salutation (Sir/महोदय), 'Yours faithfully/भवदीय'.",
            "औपचारिक शैली, पत्र क्रमांक, दिनांक, विषय, संबोधन 'महोदय' व स्वनिर्देश 'भवदीय'।",
            "No. F.12(4)/Edu/2026/1045\nGovt. of Rajasthan, Jaipur | Date: DD/MM/2026\nFrom: Secretary...\nTo: Director...\nSubject: ...\nSir,\nI am directed to refer to...\nYours faithfully,\n(Signature & Designation)",
            "क्रमांक: एफ.12(4)/शिक्षा/2026/1045\nराजस्थान सरकार, जयपुर | दिनांक: __/__/2026\nप्रेषक: शासन सचिव...\nप्रेषिति: निदेशक...\nविषय: ...\nमहोदय,\nउपर्युक्त विषयांतर्गत निर्देशानुसार...\nभवदीय,\n(हस्ताक्षर एवं पदनाम)"
        ),
        OfficialLetterTemplate(
            "lt_do", "Demi-Official (D.O.) Letter", "अर्द्ध-शासकीय (अ.शा.) पत्र",
            "Written between officers of near-equal rank for urgent/personal attention. Starts with 'Dear Shri...' and ends with 'Yours sincerely / आपका सद्भावी'.",
            "समान स्तर के अधिकारियों के बीच त्वरित कार्यवाही हेतु। संबोधन 'प्रिय श्री...' व अंत 'आपका/भवनिष्ठ'।",
            "D.O. No. 18/Admin/2026\nName & Designation\nDate: DD/MM/2026\nDear Shri Sharma,\nMay I draw your kind attention to...\nWith regards, Yours sincerely,\n(Signature)\nTo: Name, Designation, Address (bottom-left)",
            "अ.शा. पत्र क्रमांक: 18/प्रशा./2026\nनाम व पदनाम | दिनांक: __/__/2026\nप्रिय श्री शर्मा,\nमैं आपका ध्यान इस महत्वपूर्ण मामले की ओर...\nसादर आपका,\n(हस्ताक्षर)\nप्रतिलिपि/नाम व पता (नीचे बाईं ओर)"
        ),
        OfficialLetterTemplate(
            "lt_circular", "Circular", "परिपत्र",
            "One single order/policy information circulated simultaneously to MULTIPLE offices or departments. No single salutation.",
            "एक ही सूचना/निर्देश अनेक कार्यालयों या विभागों को एक साथ भेजने हेतु। कोई एकल संबोधन नहीं।",
            "CIRCULAR\nNo. Cir/Fin/2026/210 | Date: DD/MM/2026\nSubject: Submission of annual budget estimates.\nAll Heads of Departments are hereby requested to...\n(Authority Signature)\nCopy to: All Secretaries / HODs",
            "परिपत्र\nक्रमांक: परि/वित्त/2026/210 | दिनांक: __/__/2026\nविषय: वार्षिक बजट अनुमान प्रस्तुत करने बाबत।\nसमस्त विभागाध्यक्षों को निर्देशित किया जाता है कि...\n(सक्षम अधिकारी के हस्ताक्षर)"
        ),
        OfficialLetterTemplate(
            "lt_order", "Office Order", "कार्यालय आदेश",
            "Internal office matters: leave, transfer, charge handover, work allocation. Written in 3rd person; NO salutation or 'Yours faithfully'.",
            "कार्यालय के आंतरिक कार्य (अवकाश, पदस्थापन, कार्य-विभाजन) हेतु। अन्य पुरुष में; संबोधन व स्वनिर्देश नहीं।",
            "OFFICE ORDER\nNo. OO/Estt/2026/89 | Date: DD/MM/2026\nShri/Smt. ___ is hereby granted 5 days earned leave from ___ to ___.\n(Signature & Designation)\nCopy to: Concerned Officer / Accounts",
            "कार्यालय आदेश\nक्रमांक: का.आ./स्था./2026/89 | दिनांक: __/__/2026\nश्री/श्रीमती ___ को दिनांक ___ से ___ तक 5 दिन का उपार्जित अवकाश स्वीकृत किया जाता है।\n(हस्ताक्षर व पदनाम)"
        ),
        OfficialLetterTemplate(
            "lt_notif", "Notification", "अधिसूचना",
            "Published in the Official Gazette (राजपत्र) for statutory rules, acts, appointments of gazetted officers, or election dates.",
            "राजपत्र (Gazette) में प्रकाशन हेतु — नियम, अधिनियम, राजपत्रित अधिकारियों की नियुक्ति व निर्वाचन तिथियों के लिए।",
            "To be published in Gazette Part-IV(C)\nNOTIFICATION\nNo. F.1(2)/DOP/2026 | Date: DD/MM/2026\nIn exercise of the powers conferred by...\nBy Order of the Governor,\n(Secretary)",
            "राजपत्र भाग-4(ग) में प्रकाशनार्थ\nअधिसूचना\nक्रमांक: एफ.1(2)/कार्मिक/2026 | दिनांक: __/__/2026\nप्रदत्त शक्तियों का प्रयोग करते हुए राज्यपाल महोदय...\nराज्यपाल की आज्ञा से,\n(शासन सचिव)"
        ),
        OfficialLetterTemplate(
            "lt_tender", "Tender Notice (NIT)", "निविदा सूचना",
            "Invites competitive sealed/e-bids for public procurement/works. Lists estimated cost, EMD, tender fee, last date & opening time.",
            "सरकारी कार्य या सामग्री क्रय हेतु मुहरबंद/ई-बोलियाँ आमंत्रित करने के लिए। अनुमानित राशि, धरोहर राशि (EMD) व अंतिम तिथि अनिवार्य।",
            "NOTICE INVITING TENDER (NIT)\nNo. NIT/PWD/2026-27/14\nEst. Cost: ₹__ Lakh | EMD: 2%\nSale End: DD/MM | Opening: DD/MM at 3 PM\nPortal: eproc.rajasthan.gov.in",
            "निविदा सूचना (NIT)\nक्रमांक: नि./लो.नि.वि./2026-27/14\nअनुमानित लागत: ₹__ लाख | धरोहर राशि: 2%\nअंतिम तिथि: __/__ | खुलने का समय: __ बजे\nवेबसाइट: eproc.rajasthan.gov.in"
        ),
        OfficialLetterTemplate(
            "lt_press", "Press Release / Communiqué", "प्रेस विज्ञप्ति",
            "Official information sent to newspapers/media for public awareness. Embargo date/time at top if scheduled.",
            "आम जनता के सूचनार्थ समाचार-पत्रों को भेजी जाने वाली आधिकारिक सूचना। शीर्ष पर प्रकाशन तिथि अंकित होती है।",
            "PRESS RELEASE (For Immediate Publication)\nDept. of Information & PR, Jaipur | DD/MM/2026\nHeadline: ...\nBrief factual body in 3rd person.\nIssued by: PRO",
            "प्रेस विज्ञप्ति (तत्काल प्रकाशनार्थ)\nसूचना एवं जनसंपर्क विभाग, जयपुर | दिनांक: __/__/2026\nशीर्षक: ...\nतथ्यात्मक विवरण (अन्य पुरुष शैली में)।\nजारीकर्ता: जनसंपर्क अधिकारी"
        )
    )

    val officialLetterMcqs: List<BilingualMcq> = listOf(
        BilingualMcq("lm_1", "Official Letters / पत्र लेखन", "Which letter is published in the Official Gazette (Rajpatra)?", "कौन-सा पत्र सरकारी राजपत्र (गज़ट) में प्रकाशित किया जाता है?", listOf("Office Order", "Notification / अधिसूचना", "Demi-Official Letter", "Reminder"), 1, "Statutory rules and gazetted appointments are notified in the Gazette via Notification.", "नियम व राजपत्रित नियुक्तियाँ अधिसूचना के रूप में राजपत्र में प्रकाशित होती हैं।"),
        BilingualMcq("lm_2", "Official Letters / पत्र लेखन", "In a Demi-Official (D.O.) letter, where is the addressee's name & address written?", "अर्द्ध-शासकीय पत्र में प्रेषिती (पाने वाले) का नाम-पता कहाँ लिखा जाता है?", listOf("Top right", "Center header", "Bottom-left / नीचे बाईं ओर", "Not written"), 2, "In D.O. letters, the addressee's name/designation is placed at the bottom-left corner.", "अ.शा. पत्र में प्रेषिती का नाम व पता नीचे बाईं ओर लिखा जाता है।"),
        BilingualMcq("lm_3", "Official Letters / पत्र लेखन", "Which closing is used in a standard Official Letter?", "शासकीय पत्र में कौन-सा स्वनिर्देश प्रयुक्त होता है?", listOf("Your loving friend", "Yours faithfully / भवदीय", "With love", "See you soon"), 1, "Formal official letters close with 'Yours faithfully / भवदीय'.", "औपचारिक शासकीय पत्र 'भवदीय / Yours faithfully' के साथ समाप्त होते हैं।"),
        BilingualMcq("lm_4", "Official Letters / पत्र लेखन", "Which format sends identical instructions to many offices at once?", "एक ही निर्देश को अनेक कार्यालयों में एक साथ भेजने हेतु क्या जारी किया जाता है?", listOf("Circular / परिपत्र", "D.O. Letter", "Memo", "Application"), 0, "A Circular broadcasts uniform policy/orders to multiple departments simultaneously.", "परिपत्र अनेक विभागों को एक समान निर्देश भेजने हेतु प्रयुक्त होता है।"),
        BilingualMcq("lm_5", "Official Letters / पत्र लेखन", "In an Office Order, which element is NOT used?", "कार्यालय आदेश में निम्न में से किसका प्रयोग नहीं होता?", listOf("File number", "Date", "Salutation (Sir / महोदय)", "Designation of authority"), 2, "Office orders are internal commands and omit salutations & complimentary closes.", "कार्यालय आदेश में संबोधन (महोदय) व स्वनिर्देश (भवदीय) नहीं लिखे जाते।"),
        BilingualMcq("lm_6", "Official Letters / पत्र लेखन", "What does EMD stand for in a Tender Notice?", "निविदा सूचना में EMD का पूर्ण रूप क्या होता है?", listOf("Extra Mail Date", "Earnest Money Deposit / धरोहर राशि", "Electronic Main Doc", "Estimated Market Duty"), 1, "EMD (Earnest Money Deposit) ensures serious bidding in government tenders.", "EMD अर्थात धरोहर राशि (Earnest Money Deposit)।")
    )

    fun buildRapidFireDeck(): List<RapidFireItem> {
        val out = mutableListOf<RapidFireItem>()
        IndiaStaticGkCatalog.units.take(6).forEach { unit ->
            unit.topics.take(2).forEachIndexed { idx, t ->
                out += RapidFireItem(
                    id = "rf_in_${unit.id}_$idx",
                    subjectEn = "India Static GK",
                    subjectHi = "भारत स्टैटिक जीके",
                    frontEn = "${unit.titleEn}: ${t.titleEn}",
                    frontHi = "${unit.titleHi}: ${t.titleHi}",
                    backEn = t.pointsEn.take(2).joinToString(" • "),
                    backHi = t.pointsHi.take(2).joinToString(" • ")
                )
            }
        }
        RajasthanGkMasterCatalog.units.take(6).forEach { unit ->
            unit.topics.take(2).forEachIndexed { idx, t ->
                out += RapidFireItem(
                    id = "rf_rj_${unit.id}_$idx",
                    subjectEn = "Rajasthan GK",
                    subjectHi = "राजस्थान जीके",
                    frontEn = "${unit.titleEn}: ${t.titleEn}",
                    frontHi = "${unit.titleHi}: ${t.titleHi}",
                    backEn = t.pointsEn.take(2).joinToString(" • "),
                    backHi = t.pointsHi.take(2).joinToString(" • ")
                )
            }
        }
        GeneralScienceCatalog.units.take(6).forEach { unit ->
            unit.topics.take(2).forEachIndexed { idx, t ->
                out += RapidFireItem(
                    id = "rf_sc_${unit.id}_$idx",
                    subjectEn = "General Science (${unit.subject})",
                    subjectHi = "सामान्य विज्ञान",
                    frontEn = t.titleEn,
                    frontHi = t.titleHi,
                    backEn = t.pointsEn.take(2).joinToString(" • "),
                    backHi = t.pointsHi.take(2).joinToString(" • ")
                )
            }
        }
        GeneralComputerCatalog.units.take(5).forEach { unit ->
            unit.topics.take(2).forEachIndexed { idx, t ->
                out += RapidFireItem(
                    id = "rf_cp_${unit.id}_$idx",
                    subjectEn = "Computer GK",
                    subjectHi = "कंप्यूटर ज्ञान",
                    frontEn = t.titleEn,
                    frontHi = t.titleHi,
                    backEn = t.pointsEn.take(2).joinToString(" • "),
                    backHi = t.pointsHi.take(2).joinToString(" • ")
                )
            }
        }
        return out
    }
}
