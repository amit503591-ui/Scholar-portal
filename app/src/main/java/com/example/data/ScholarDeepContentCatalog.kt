package com.example.data

data class MapPinQuizItem(
    val id: String,
    val region: String, // "Rajasthan" or "India"
    val xFrac: Float,   // 0f..1f schematic position
    val yFrac: Float,
    val nameEn: String,
    val nameHi: String,
    val clueEn: String,
    val clueHi: String,
    val categoryEn: String,
    val categoryHi: String
)

data class ComparisonMatrix(
    val id: String,
    val subjectEn: String,
    val subjectHi: String,
    val leftHeaderEn: String,
    val leftHeaderHi: String,
    val rightHeaderEn: String,
    val rightHeaderHi: String,
    val rows: List<Triple<String, String, String>> // (Aspect EN/HI, Left EN/HI, Right EN/HI)
)

data class EliminationCoachItem(
    val id: String,
    val subjectEn: String,
    val questionEn: String,
    val questionHi: String,
    val options: List<String>,
    val correctIndex: Int,
    val trapReasonsEn: List<String>,
    val trapReasonsHi: List<String>,
    val takeawayEn: String,
    val takeawayHi: String
)

data class PodcastEpisode(
    val id: String,
    val categoryEn: String,
    val categoryHi: String,
    val titleEn: String,
    val titleHi: String,
    val scriptEn: String,
    val scriptHi: String
)

data class ConfusablePairItem(
    val id: String,
    val groupEn: String,
    val groupHi: String,
    val termA: String,
    val meaningAEn: String,
    val meaningAHi: String,
    val termB: String,
    val meaningBEn: String,
    val meaningBHi: String
)

data class ScienceDiagramCard(
    val id: String,
    val kind: String, // "EYE_MYOPIA", "HEART_FLOW", "OHMS_CIRCUIT", "CELL_CORE"
    val titleEn: String,
    val titleHi: String,
    val labelsEn: List<String>,
    val labelsHi: List<String>,
    val examPointsEn: String,
    val examPointsHi: String
)

object ScholarDeepContentCatalog {

    val mapPins: List<MapPinQuizItem> = listOf(
        // Rajasthan schematic positions
        MapPinQuizItem("rj_m1", "Rajasthan", 0.17f, 0.44f, "Jaisalmer", "जैसलमेर", "Largest district by area; Golden Fort (Sonar Qila) & Desert National Park.", "क्षेत्रफल में सबसे बड़ा जिला; सोनार किला व राष्ट्रीय मरु उद्यान।", "Area / Fort", "क्षेत्रफल/दुर्ग"),
        MapPinQuizItem("rj_m2", "Rajasthan", 0.36f, 0.20f, "Sri Ganganagar", "श्रीगंगानगर", "Northernmost district; Food Basket of Rajasthan via Gang Canal.", "सबसे उत्तरी जिला; गंग नहर से 'अन्न का कटोरा'।", "Geography", "भूगोल"),
        MapPinQuizItem("rj_m3", "Rajasthan", 0.62f, 0.38f, "Jaipur", "जयपुर", "Capital since 1949; UNESCO Walled City & Jantar Mantar.", "1949 से राजधानी; UNESCO परकोटा व जंतर-मंतर।", "Capital", "राजधानी"),
        MapPinQuizItem("rj_m4", "Rajasthan", 0.37f, 0.50f, "Jodhpur", "जोधपुर", "Principal seat of Rajasthan High Court & Mehrangarh Fort.", "राजस्थान उच्च न्यायालय की मुख्य पीठ व मेहरानगढ़ दुर्ग।", "Judiciary", "न्यायपालिका"),
        MapPinQuizItem("rj_m5", "Rajasthan", 0.46f, 0.72f, "Udaipur", "उदयपुर", "City of Lakes (Pichola, Fateh Sagar); Mewar heritage hub.", "झीलों की नगरी (पिछोला, फतेह सागर); मेवाड़ केंद्र।", "Lakes", "झीलें"),
        MapPinQuizItem("rj_m6", "Rajasthan", 0.42f, 0.86f, "Banswara", "बांसवाड़ा", "City of Hundred Islands; Tropic of Cancer passes through Kushalgarh.", "सौ द्वीपों का शहर; कर्क रेखा कुशलगढ़ से गुजरती है।", "Latitude", "अक्षांश"),
        MapPinQuizItem("rj_m7", "Rajasthan", 0.88f, 0.44f, "Dholpur", "धौलपुर", "Easternmost district; sees the first sunrise in Rajasthan.", "सबसे पूर्वी जिला; सर्वप्रथम सूर्योदय।", "Extreme Point", "सीमा बिंदु"),
        MapPinQuizItem("rj_m8", "Rajasthan", 0.74f, 0.66f, "Kota", "कोटा", "Chambal Industrial & Education Hub; Chambal River Valley dams.", "चंबल नदी पर औद्योगिक व शिक्षा नगरी।", "River", "नदी"),
        MapPinQuizItem("rj_m9", "Rajasthan", 0.48f, 0.43f, "Nagaur", "नागौर", "Cradle of 3-tier Panchayati Raj (Bagdari, 2 Oct 1959).", "त्रि-स्तरीय पंचायती राज की जन्मभूमि (2 अक्टूबर 1959)।", "Polity", "राजव्यवस्था"),
        MapPinQuizItem("rj_m10", "Rajasthan", 0.34f, 0.74f, "Sirohi", "सिरोही", "Mount Abu & Guru Shikhar (1,722 m), highest Aravalli peak.", "माउंट आबू व गुरु शिखर (1,722 मी.), सर्वोच्च चोटी।", "Peak", "चोटी"),
        // India schematic positions
        MapPinQuizItem("in_m1", "India", 0.36f, 0.14f, "Jammu & Kashmir", "जम्मू-कश्मीर", "Wular Lake (largest freshwater lake) & Zoji La Pass.", "वुलर झील (सबसे बड़ी मीठे पानी की झील) व जोजिला दर्रा।", "Lake/Pass", "झील/दर्रा"),
        MapPinQuizItem("in_m2", "India", 0.25f, 0.34f, "Rajasthan", "राजस्थान", "Largest Indian state by area; Thar Desert & Aravalli Range.", "क्षेत्रफल में भारत का सबसे बड़ा राज्य; थार मरुस्थल।", "State", "राज्य"),
        MapPinQuizItem("in_m3", "India", 0.20f, 0.49f, "Gujarat", "गुजरात", "Longest coastline among Indian states; Gir Asiatic Lions.", "सर्वाधिक लंबी तटरेखा; गिर एशियाई शेर।", "Coast/Park", "तट/उद्यान"),
        MapPinQuizItem("in_m4", "India", 0.80f, 0.34f, "Assam", "असम", "Kaziranga (One-horned Rhino) & Sattriya classical dance.", "काजीरंगा (एक सींग वाला गैंडा) व सत्रिया नृत्य।", "Park/Dance", "उद्यान/नृत्य"),
        MapPinQuizItem("in_m5", "India", 0.63f, 0.54f, "Odisha", "ओडिशा", "Chilika Lagoon (largest brackish lake) & Konark Sun Temple.", "चिल्का लैगून (खारे पानी की झील) व कोणार्क सूर्य मंदिर।", "Lagoon", "लैगून"),
        MapPinQuizItem("in_m6", "India", 0.40f, 0.84f, "Kerala", "केरल", "Silent Valley, Vembanad Lake & Kathakali/Mohiniyattam.", "साइलेंट वैली, वेम्बनाड झील व कथकली/मोहिनीअट्टम।", "Dance/Lake", "नृत्य/झील"),
        MapPinQuizItem("in_m7", "India", 0.50f, 0.86f, "Tamil Nadu", "तमिलनाडु", "Kanyakumari (mainland southern tip) & Bharatanatyam.", "कन्याकुमारी (मुख्य भूमि का दक्षिणतम बिंदु) व भरतनाट्यम।", "Extreme Point", "सीमा बिंदु"),
        MapPinQuizItem("in_m8", "India", 0.56f, 0.36f, "Madhya Pradesh", "मध्य प्रदेश", "Tiger State of India; Kanha, Bandhavgarh & Sanchi Stupa.", "भारत का टाइगर स्टेट; कान्हा, बांधवगढ़ व साँची स्तूप।", "Wildlife", "वन्यजीव")
    )

    val comparisonMatrices: List<ComparisonMatrix> = listOf(
        ComparisonMatrix(
            "cm_1", "Polity", "राजव्यवस्था", "President / राष्ट्रपति", "President", "Governor / राज्यपाल", "Governor",
            listOf(
                Triple("Ordinance / अध्यादेश", "Art. 123 / अनु. 123", "Art. 213 / अनु. 213"),
                Triple("Pardon Power / क्षमादान", "Art. 72 (incl. Death)", "Art. 161 (no Death pardon)"),
                Triple("Joint Sitting / संयुक्त बैठक", "Can summon (Art. 108)", "No provision / प्रावधान नहीं"),
                Triple("Oath / शपथ", "Chief Justice of India", "Chief Justice of High Court"),
                Triple("Min Age / न्यूनतम आयु", "35 Years / 35 वर्ष", "35 Years / 35 वर्ष")
            )
        ),
        ComparisonMatrix(
            "cm_2", "Polity", "राजव्यवस्था", "Lok Sabha / लोकसभा", "Lok Sabha", "Rajya Sabha / राज्यसभा", "Rajya Sabha",
            listOf(
                Triple("Article / अनुच्छेद", "Art. 81 (Lower House)", "Art. 80 (Upper House)"),
                Triple("Term / कार्यकाल", "5 yrs (dissolvable)", "Permanent (1/3 retire / 2 yrs)"),
                Triple("Min Age / न्यूनतम आयु", "25 Years / 25 वर्ष", "30 Years / 30 वर्ष"),
                Triple("Money Bill / धन विधेयक", "Introduced here only", "Max 14 days delay / 14 दिन"),
                Triple("Presiding Officer", "Speaker / अध्यक्ष", "Vice President / उपराष्ट्रपति")
            )
        ),
        ComparisonMatrix(
            "cm_3", "Science", "विज्ञान", "Mitosis / समसूत्री", "Mitosis", "Meiosis / अर्धसूत्री", "Meiosis",
            listOf(
                Triple("Where / कहाँ होता है", "Somatic (body) cells", "Germ (gamete) cells"),
                Triple("Daughter Cells / संतति", "2 identical diploid (2n)", "4 unique haploid (n)"),
                Triple("Crossing Over / विनिमय", "Absent / नहीं", "Present (Prophase-I)"),
                Triple("Role / मुख्य कार्य", "Growth & Repair / वृद्धि", "Reproduction / प्रजनन")
            )
        ),
        ComparisonMatrix(
            "cm_4", "Science", "विज्ञान", "Concave Mirror / अवतल", "Concave", "Convex Mirror / उत्तल", "Convex",
            listOf(
                Triple("Image / प्रतिबिंब", "Usually real & inverted", "Always virtual, erect, small"),
                Triple("Focus / फोकस", "Real (negative f)", "Virtual (positive f)"),
                Triple("Uses / उपयोग", "Headlights, dentist, solar", "Rear-view vehicle mirrors, street")
            )
        ),
        ComparisonMatrix(
            "cm_5", "Science", "विज्ञान", "Myopia / निकट दृष्टि", "Myopia", "Hypermetropia / दूर दृष्टि", "Hypermetropia",
            listOf(
                Triple("Sees clearly / स्पष्ट", "Near objects / निकट वस्तु", "Far objects / दूर वस्तु"),
                Triple("Image forms / प्रतिबिंब", "Before retina / रेटिना के आगे", "Behind retina / रेटिना के पीछे"),
                Triple("Correction Lens / लेंस", "Concave (−D) / अवतल", "Convex (+D) / उत्तल")
            )
        ),
        ComparisonMatrix(
            "cm_6", "Computer", "कंप्यूटर", "RAM (रैम)", "RAM", "ROM (रोम)", "ROM",
            listOf(
                Triple("Nature / प्रकृति", "Volatile (power-off erases)", "Non-volatile (permanent)"),
                Triple("Speed / गति", "Very fast read/write", "Slower, mostly read-only"),
                Triple("Use / उपयोग", "Active OS & running apps", "BIOS / UEFI boot firmware")
            )
        ),
        ComparisonMatrix(
            "cm_7", "Computer", "कंप्यूटर", "IPv4", "IPv4", "IPv6", "IPv6",
            listOf(
                Triple("Bit Length / लंबाई", "32 bits (4 octets)", "128 bits (8 groups)"),
                Triple("Notation / प्रारूप", "Decimal (192.168.1.1)", "Hexadecimal (2001:db8::1)"),
                Triple("Address Space", "~4.3 Billion", "3.4 × 10³⁸ (huge)")
            )
        ),
        ComparisonMatrix(
            "cm_8", "Grammar", "व्याकरण", "संधि (Sandhi)", "Sandhi", "समास (Samas)", "Samas",
            listOf(
                Triple("Join of / मेल", "वर्णों (letters/sounds) का मेल", "शब्दों/पदों (words) का मेल"),
                Triple("Example / उदाहरण", "विद्या + आलय = विद्यालय", "राजा का पुत्र = राजपुत्र"),
                Triple("Types / भेद", "स्वर, व्यंजन, विसर्ग (3)", "अव्ययीभाव, तत्पुरुष, द्वंद्व आदि (6)")
            )
        ),
        ComparisonMatrix(
            "cm_9", "Rajasthan", "राजस्थान", "Sweet Lakes / मीठी झीलें", "Sweet", "Salt Lakes / खारी झीलें", "Salt",
            listOf(
                Triple("Origin / उत्पत्ति", "Aravalli / Rain-fed", "Tethys Sea remnants"),
                Triple("Examples / उदाहरण", "Pichola, Pushkar, Nakki, Jaisamand", "Sambhar, Pachpadra, Didwana"),
                Triple("Economy / उपयोग", "Drinking, irrigation, tourism", "NaCl salt production (Sambhar ~8.7% India)")
            )
        ),
        ComparisonMatrix(
            "cm_10", "Polity", "राजव्यवस्था", "Fundamental Rights / मौलिक अधिकार", "FR", "DPSP / नीति निर्देशक तत्व", "DPSP",
            listOf(
                Triple("Part & Art / भाग", "Part III (Art. 12–35)", "Part IV (Art. 36–51)"),
                Triple("Borrowed / स्रोत", "USA Constitution", "Ireland Constitution"),
                Triple("Enforceability / न्याययोग्य", "Justiciable (Courts)", "Non-justiciable (Welfare guide)")
            )
        )
    )

    val eliminationCoachItems: List<EliminationCoachItem> = listOf(
        EliminationCoachItem(
            "el_1", "Polity / राजव्यवस्था",
            "Which Constitutional Amendment lowered the voting age from 21 to 18?",
            "किस संविधान संशोधन द्वारा मतदान आयु 21 से घटाकर 18 वर्ष की गई?",
            listOf("42nd (1976)", "44th (1978)", "61st (1988)", "73rd (1992)"),
            2,
            listOf("Trap: 42nd is Mini-Constitution (Socialist/Secular).", "Trap: 44th moved Property Right to Art. 300A.", "Correct! 61st Amendment (1988, came into force 1989).", "Trap: 73rd is Panchayati Raj."),
            listOf("फंसाव: 42वाँ लघु संविधान है।", "फंसाव: 44वें में संपत्ति का अधिकार हटा।", "सही! 61वाँ संशोधन (1988/1989)।", "फंसाव: 73वाँ पंचायती राज से संबंधित है।"),
            "Memorize 42/44 (Emergency era), 61 (Voting), 73/74 (Local bodies).",
            "42/44 (आपातकाल), 61 (मतदान), 73/74 (स्थानीय निकाय) का क्रम याद रखें।"
        ),
        EliminationCoachItem(
            "el_2", "Rajasthan / राजस्थान",
            "Which fort of Rajasthan is built completely on the Trikuta hill of golden sandstone?",
            "राजस्थान का कौन-सा दुर्ग त्रिकूट पहाड़ी पर पीले बलुआ पत्थर से निर्मित है?",
            listOf("Mehrangarh / मेहरानगढ़", "Sonar Qila (Jaisalmer) / सोनार किला", "Chittorgarh / चित्तौड़गढ़", "Ranthambore / रणथंभौर"),
            1,
            listOf("Trap: Mehrangarh stands on Chidiya Tuk hill (Jodhpur).", "Correct! Jaisalmer Fort rises on Trikuta Hill.", "Trap: Chittorgarh sits on Mesa Plateau.", "Trap: Ranthambore lies amid Vindhya-Aravalli hills."),
            listOf("फंसाव: मेहरानगढ़ चिड़ियाटूक पहाड़ी (जोधपुर) पर है।", "सही! जैसलमेर दुर्ग त्रिकूट पहाड़ी पर है।", "फंसाव: चित्तौड़गढ़ मेसा पठार पर है।", "फंसाव: रणथंभौर अरावली-विंध्य संगम पर है।"),
            "Match hill names: Trikuta → Jaisalmer, Chidiya Tuk → Jodhpur, Mesa → Chittorgarh.",
            "पहाड़ी मिलान: त्रिकूट → जैसलमेर, चिड़ियाटूक → जोधपुर, मेसा → चित्तौड़।"
        ),
        EliminationCoachItem(
            "el_3", "Science / विज्ञान",
            "Which vitamin deficiency leads to poor blood clotting (excessive bleeding)?",
            "किस विटामिन की कमी से रक्त का थक्का नहीं जमता?",
            listOf("Vitamin A", "Vitamin C", "Vitamin D", "Vitamin K"),
            3,
            listOf("Trap: Vit A deficiency causes Night Blindness.", "Trap: Vit C causes Scurvy.", "Trap: Vit D causes Rickets.", "Correct! Vitamin K (Phylloquinone) drives prothrombin clotting."),
            listOf("फंसाव: A से रतौंधी।", "फंसाव: C से स्कर्वी।", "फंसाव: D से रिकेट्स।", "सही! विटामिन K रक्त स्कंदन हेतु आवश्यक है।"),
            "K = Klotting (phonetic anchor!).",
            "K = क्लॉटिंग (थक्का जमना)।"
        ),
        EliminationCoachItem(
            "el_4", "Computer / कंप्यूटर",
            "Which protocol is used for sending outgoing emails?",
            "ईमेल भेजने (Outgoing) के लिए कौन-सा प्रोटोकॉल प्रयुक्त होता है?",
            listOf("POP3", "IMAP", "SMTP", "FTP"),
            2,
            listOf("Trap: POP3 downloads/receives mail.", "Trap: IMAP syncs/receives mail.", "Correct! SMTP (Simple Mail Transfer Protocol) sends email (Port 25/587).", "Trap: FTP transfers files."),
            listOf("फंसाव: POP3 ईमेल प्राप्त करता है।", "फंसाव: IMAP ईमेल सिंक/प्राप्त करता है।", "सही! SMTP ईमेल भेजता है।", "फंसाव: FTP फाइल ट्रांसफर के लिए है।"),
            "S in SMTP = Send!",
            "SMTP का 'S' = Send (भेजना)।"
        )
    )

    val podcastEpisodes: List<PodcastEpisode> = listOf(
        PodcastEpisode("pod_1", "Rajasthan", "राजस्थान", "7 Stages of Rajasthan Integration", "राजस्थान एकीकरण के 7 चरण", "Rajasthan unified across 7 stages from 18 March 1948 Matsya Union to 1 November 1956 when Ajmer-Merwara merged.", "राजस्थान का एकीकरण 18 मार्च 1948 (मत्स्य संघ) से प्रारंभ होकर 1 नवंबर 1956 (अजमेर विलय) को 7वें चरण में पूर्ण हुआ।"),
        PodcastEpisode("pod_2", "Polity", "राजव्यवस्था", "High-Yield Constitutional Writs", "सर्वोच्च न्यायालय की 5 रिट", "Under Article 32, five writs protect citizens: Habeas Corpus, Mandamus, Prohibition, Certiorari, and Quo Warranto.", "अनुच्छेद 32 के तहत 5 रिट हैं: बंदी प्रत्यक्षीकरण, परमादेश, प्रतिषेध, उत्प्रेषण और अधिकार पृच्छा।"),
        PodcastEpisode("pod_3", "Science", "विज्ञान", "SI Units Rapid Audio Drill", "SI मात्रक त्वरित पुनरावृत्ति", "Force is measured in Newton, Pressure in Pascal, Current in Ampere, Resistance in Ohm, Power in Watt, and Energy in Joule.", "बल का मात्रक न्यूटन, दाब का पास्कल, धारा का एम्पियर, प्रतिरोध का ओम, शक्ति का वॉट और ऊर्जा का जूल है।"),
        PodcastEpisode("pod_4", "Computer", "कंप्यूटर", "Key Shortcut & Port Recap", "प्रमुख शॉर्टकट व नेटवर्क पोर्ट", "F2 edits Excel cells, F4 locks absolute references. HTTP uses port 80, HTTPS port 443, FTP port 21, and SMTP port 25.", "Excel में F2 संपादन व F4 लॉक करता है। HTTP पोर्ट 80, HTTPS पोर्ट 443, FTP 21 तथा SMTP 25 का उपयोग करता है।"),
        PodcastEpisode("pod_5", "Environment", "पर्यावरण", "Ramsar Wetlands & Project Tiger", "रामसर स्थल व प्रोजेक्ट टाइगर", "Project Tiger launched in 1973. The Ramsar Convention of 1971 protects wetlands globally; World Wetlands Day is 2 February.", "प्रोजेक्ट टाइगर 1973 में शुरू हुआ। 1971 का रामसर समझौता आर्द्रभूमि संरक्षण हेतु है; विश्व आर्द्रभूमि दिवस 2 फरवरी।")
    )

    val confusablePairs: List<ConfusablePairItem> = listOf(
        ConfusablePairItem("cf_1", "Hindi शब्द-युग्म", "शब्द-युग्म", "अनल", "Fire / आग", "अग्नि", "अनिल", "Wind / हवा", "वायु"),
        ConfusablePairItem("cf_2", "Hindi शब्द-युग्म", "शब्द-युग्म", "कुल", "Lineage / Total", "वंश / योग", "कूल", "Shore / Bank", "किनारा"),
        ConfusablePairItem("cf_3", "Hindi शब्द-युग्म", "शब्द-युग्म", "जलद", "Cloud / बादल", "मेघ", "जलज", "Lotus / कमल", "कमल"),
        ConfusablePairItem("cf_4", "Hindi शब्द-युग्म", "शब्द-युग्म", "अवधि", "Time period / समय", "समय-सीमा", "अवधी", "Awadhi dialect", "बोली"),
        ConfusablePairItem("cf_5", "Hindi तत्सम–तद्भव", "तत्सम-तद्भव", "अग्नि (तत्सम)", "Sanskrit root word", "अग्नि", "आग (तद्भव)", "Common Hindi form", "आग"),
        ConfusablePairItem("cf_6", "Hindi तत्सम–तद्भव", "तत्सम-तद्भव", "कर्पूर (तत्सम)", "Camphor", "कर्पूर", "कपूर (तद्भव)", "Camphor (common)", "कपूर"),
        ConfusablePairItem("cf_7", "Hindi तत्सम–तद्भव", "तत्सम-तद्भव", "दुग्ध (तत्सम)", "Milk", "दुग्ध", "दूध (तद्भव)", "Milk (common)", "दूध"),
        ConfusablePairItem("cf_8", "English Confusables", "अंग्रेज़ी शब्द-युग्म", "Affect (verb)", "To influence something", "प्रभावित करना", "Effect (noun)", "A result/outcome", "प्रभाव / परिणाम"),
        ConfusablePairItem("cf_9", "English Confusables", "अंग्रेज़ी शब्द-युग्म", "Principal", "Head of school / main", "प्रधानाचार्य / मुख्य", "Principle", "Fundamental rule/law", "सिद्धांत"),
        ConfusablePairItem("cf_10", "English Confusables", "अंग्रेज़ी शब्द-युग्म", "Stationary", "Not moving / still", "स्थिर", "Stationery", "Writing supplies", "लेखन सामग्री"),
        ConfusablePairItem("cf_11", "English Confusables", "अंग्रेज़ी शब्द-युग्म", "Accept", "To receive willingly", "स्वीकार करना", "Except", "To exclude / apart from", "को छोड़कर"),
        ConfusablePairItem("cf_12", "English Confusables", "अंग्रेज़ी शब्द-युग्म", "Compliment", "Praise / admire", "प्रशंसा", "Complement", "Completes or matches well", "पूरक")
    )

    val scienceDiagrams: List<ScienceDiagramCard> = listOf(
        ScienceDiagramCard("sd_eye", "EYE_MYOPIA", "Eye Defects: Myopia & Correction", "दृष्टि दोष: निकट दृष्टि व निवारण", listOf("Cornea", "Lens", "Focus in front of Retina", "Concave Lens corrects"), listOf("कॉर्निया", "लेंस", "रेटिना से पहले प्रतिबिंब", "अवतल लेंस से निवारण"), "Myopia (nearsightedness) → concave lens (−ve power). Hypermetropia → convex lens (+ve power).", "निकट दृष्टि दोष → अवतल लेंस; दूर दृष्टि दोष → उत्तल लेंस।"),
        ScienceDiagramCard("sd_heart", "HEART_FLOW", "Human Heart: 4-Chamber Circulation", "मानव हृदय: चार कोष्ठीय परिसंचरण", listOf("Right Atrium", "Right Ventricle → Lungs", "Left Atrium ← O₂ Blood", "Left Ventricle → Aorta"), listOf("दायाँ आलिंद", "दायाँ निलय → फेफड़े", "बायाँ आलिंद ← शुद्ध रक्त", "बायाँ निलय → महाधमनी"), "Pulmonary artery carries deoxygenated blood; Pulmonary vein carries oxygenated blood.", "फुफ्फुस धमनी अशुद्ध रक्त और फुफ्फुस शिरा शुद्ध रक्त ले जाती है।"),
        ScienceDiagramCard("sd_ohm", "OHMS_CIRCUIT", "Ohm's Law & Series/Parallel", "ओम का नियम व परिपथ संयोजन", listOf("V = I × R", "Series: R = R₁ + R₂", "Parallel: 1/R = 1/R₁ + 1/R₂"), listOf("विभवांतर = धारा × प्रतिरोध", "श्रेणी: R = R₁ + R₂", "समानांतर: 1/R = 1/R₁ + 1/R₂"), "Household wiring is connected in parallel so every appliance receives equal voltage (220 V).", "घरेलू विद्युत संयोजन समानांतर क्रम में होता है ताकि सभी उपकरणों को समान वोल्टेज मिले।"),
        ScienceDiagramCard("sd_cell", "CELL_CORE", "Plant vs Animal Cell Organelles", "पादप व जंतु कोशिकांग", listOf("Nucleus (Control)", "Mitochondria (ATP)", "Ribosome (Protein)", "Cell Wall (Plants only)"), listOf("केंद्रक (नियंत्रण)", "माइटोकॉन्ड्रिया (ऊर्जा)", "राइबोसोम (प्रोटीन)", "कोशिका भित्ति (केवल पादप)"), "Chloroplast & large central vacuole are present in plants; lysosomes are prominent in animals.", "हरितलवक व कोशिका भित्ति केवल पादप कोशिका में पाए जाते हैं।")
    )

    val computerPracticalMcqs: List<BilingualMcq> = listOf(
        BilingualMcq("cp_lab_1", "SQL / डेटाबेस", "Which SQL command removes all rows from a table WITHOUT deleting the table structure?", "कौन-सी SQL कमांड तालिका की संरचना हटाए बिना सभी पंक्तियाँ मिटाती है?", listOf("DROP TABLE", "TRUNCATE TABLE", "ALTER TABLE", "CREATE TABLE"), 1, "TRUNCATE deletes all rows fast while keeping columns/schema; DROP deletes the table itself.", "TRUNCATE संरचना रखकर केवल डेटा हटाता है; DROP पूरी तालिका मिटाता है।"),
        BilingualMcq("cp_lab_2", "IT Act / साइबर कानून", "In which year was India's Information Technology (IT) Act enacted?", "भारत का सूचना प्रौद्योगिकी (IT) अधिनियम किस वर्ष पारित हुआ?", listOf("1998", "2000", "2005", "2008"), 1, "IT Act 2000 governs cybercrime & e-commerce; major amendment passed in 2008.", "IT अधिनियम 2000 (प्रमुख संशोधन 2008) साइबर कानून का आधार है।"),
        BilingualMcq("cp_lab_3", "Python / प्रोग्रामिंग", "What is the output of print(7 // 2) in Python 3?", "Python 3 में print(7 // 2) का आउटपुट क्या होगा?", listOf("3.5", "3", "4", "Error"), 1, "// is integer (floor) division in Python 3, yielding 3.", "// फ्लोर डिवीज़न ऑपरेटर है जो पूर्णांक भागफल 3 देता है।"),
        BilingualMcq("cp_lab_4", "Excel / स्प्रेडशीट", "Which Excel formula pulls a value from Column 2 matching A2 exactly?", "Excel में A2 का सटीक मिलान कर कॉलम 2 से मान लाने वाला सूत्र कौन-सा है?", listOf("=SUM(A2:B10)", "=VLOOKUP(A2,A1:C10,2,FALSE)", "=COUNT(A1:C10)", "=LEN(A2)"), 1, "FALSE as the 4th argument enforces exact match in VLOOKUP.", "चौथा तर्क FALSE सटीक मिलान (Exact Match) सुनिश्चित करता है।")
    )
}
