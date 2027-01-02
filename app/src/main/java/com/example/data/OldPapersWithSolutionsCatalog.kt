package com.example.data

enum class OldPaperTrack(val label: String) {
    CET("RSSB CET & Sub-Exams"),
    PGDCA("VGU Online & VMOU PGDCA"),
    BLIS("VMOU Kota BLIS")
}

data class SolvedOldPaperQuestion(
    val num: Int,
    val sectionTag: String, // e.g., "MCQ", "Statement", "Sec A (Very Short)", "Sec B (Short)", "Sec C (Long)", "Practical"
    val questionEn: String,
    val questionHi: String,
    val optionsEn: List<String> = emptyList(),
    val optionsHi: List<String> = emptyList(),
    val correctIndex: Int = -1, // -1 for descriptive/model-answer questions
    val solutionEn: String,
    val solutionHi: String,
    val shortTrickEn: String = "",
    val shortTrickHi: String = "",
    val codeSnippet: String = ""
) {
    val isMcq: Boolean get() = optionsEn.isNotEmpty() && correctIndex in optionsEn.indices
}

data class SolvedOldPaper(
    val id: String,
    val track: OldPaperTrack,
    val examGroup: String, // e.g., "CET 10+2", "CET Graduation", "RSSB Sub-Exams", "Sem 1", "Sem 2", "Theory", "Practical"
    val titleEn: String,
    val titleHi: String,
    val yearAndShift: String,
    val durationAndMarks: String,
    val negativeMarking: String,
    val positiveMarks: Float = 2f,
    val negativeMarksFloat: Float = 0.67f,
    val noteEn: String = "Memory-based & syllabus-aligned solved archive paper.",
    val noteHi: String = "स्मृति-आधारित एवं पाठ्यक्रम-अनुरूप हल किया गया पूर्व प्रश्न पत्र।",
    val questions: List<SolvedOldPaperQuestion>
)

object OldPapersWithSolutionsCatalog {

    val allPapers: List<SolvedOldPaper> by lazy {
        cetOldPapers +
            PgdcaBlisOldPapersCatalog.pgdcaOldPapers +
            VmouVguExtendedOldPapersCatalog.vmouPgdcaOldPapers +
            VmouVguExtendedOldPapersCatalog.vguPgdcaExtraOldPapers +
            PgdcaBlisOldPapersCatalog.blisOldPapers +
            VmouVguExtendedOldPapersCatalog.vmouBlisExtraOldPapers
    }

    fun papersFor(track: OldPaperTrack): List<SolvedOldPaper> = when (track) {
        OldPaperTrack.CET -> cetOldPapers
        OldPaperTrack.PGDCA -> PgdcaBlisOldPapersCatalog.pgdcaOldPapers +
            VmouVguExtendedOldPapersCatalog.vmouPgdcaOldPapers +
            VmouVguExtendedOldPapersCatalog.vguPgdcaExtraOldPapers
        OldPaperTrack.BLIS -> PgdcaBlisOldPapersCatalog.blisOldPapers +
            VmouVguExtendedOldPapersCatalog.vmouBlisExtraOldPapers
    }

    val cetOldPapers: List<SolvedOldPaper> = listOf(
        // ==================== CET 10+2 (3 PAPERS) ====================
        SolvedOldPaper(
            id = "old_cet12_2024_s1",
            track = OldPaperTrack.CET,
            examGroup = "CET 10+2",
            titleEn = "RSSB CET Senior Secondary (10+2) — Paper I",
            titleHi = "RSSB CET सीनियर सेकेंडरी (10+2) — प्रश्न पत्र I",
            yearAndShift = "Oct 2024 • Shift-I",
            durationAndMarks = "150 Qs • 300 Marks • 3 Hrs",
            negativeMarking = "No negative marking (5th Option E mandatory)",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(
                    1, "MCQ • Rajasthan Geo",
                    "Which canal is known as the 'Lifeline of Western Rajasthan'?",
                    "किस नहर को 'पश्चिमी राजस्थान की जीवनरेखा' कहा जाता है?",
                    listOf("Gang Canal", "Indira Gandhi Nahar (IGNP)", "Chambal Canal", "Narmada Canal"),
                    listOf("गंग नहर", "इंदिरा गांधी नहर (IGNP)", "चम्बल नहर", "नर्मदा नहर"),
                    1,
                    "IGNP originates from Harike Barrage (Punjab) at the confluence of Satluj and Beas and irrigates arid western Rajasthan.",
                    "इंदिरा गांधी नहर हरिके बैराज (सतलज-ब्यास संगम, पंजाब) से निकलती है और पश्चिमी राजस्थान के मरुस्थलीय जिलों को सिंचित करती है।",
                    "IGNP = Harike Barrage → Desert Lifeline.",
                    "IGNP = हरिके बैराज → मरुस्थल की जीवनरेखा।"
                ),
                SolvedOldPaperQuestion(
                    2, "MCQ • Rajasthan History",
                    "The Bijolia Peasant Movement (1897–1941) was led during its crucial phase by which leader?",
                    "बिजौलिया किसान आंदोलन (1897–1941) का प्रमुख चरण किस नेता के नेतृत्व में चला?",
                    listOf("Motilal Tejawat", "Vijay Singh Pathik", "Govind Guru", "Kesari Singh Barhath"),
                    listOf("मोतीलाल तेजावत", "विजय सिंह पथिक", "गोविन्द गुरु", "केसरी सिंह बारहठ"),
                    1,
                    "Vijay Singh Pathik (Bhup Singh) transformed Bijolia into India's longest non-violent peasant movement and launched Rajasthan Kesari / Naveen Rajasthan.",
                    "विजय सिंह पथिक (भूप सिंह) ने बिजौलिया को भारत का सबसे लंबा अहिंसक किसान आंदोलन बनाया और 'राजस्थान केसरी' पत्र चलाया।",
                    "Bijolia (44 yrs) = Vijay Singh Pathik (1916 entry).",
                    "बिजौलिया (44 वर्ष) = विजय सिंह पथिक।"
                ),
                SolvedOldPaperQuestion(
                    3, "MCQ • State Polity",
                    "Who was the first Governor of Rajasthan appointed on 1 November 1956?",
                    "1 नवंबर 1956 को राजस्थान के प्रथम राज्यपाल कौन नियुक्त हुए थे?",
                    listOf("Dr. Sampurnanand", "Gurumukh Nihal Singh", "Sardar Hukum Singh", "Mohanlal Sukhadia"),
                    listOf("डॉ. संपूर्णानंद", "गुरुमुख निहाल सिंह", "सरदार हुकम सिंह", "मोहनलाल सुखाड़िया"),
                    1,
                    "Sardar Gurumukh Nihal Singh became Rajasthan's first Governor when the post replaced Rajpramukh (Sawai Man Singh II) in Nov 1956.",
                    "नवंबर 1956 में राजप्रमुख पद समाप्त होने पर सरदार गुरुमुख निहाल सिंह राजस्थान के प्रथम राज्यपाल बने।",
                    "1st Governor = Gurumukh Nihal Singh (1956).",
                    "प्रथम राज्यपाल = गुरुमुख निहाल सिंह (1956)।"
                ),
                SolvedOldPaperQuestion(
                    4, "MCQ • General Science",
                    "Which metal is present at the center of the Haemoglobin molecule?",
                    "हीमोग्लोबिन अणु के केंद्र में कौन-सी धातु उपस्थित होती है?",
                    listOf("Magnesium (Mg)", "Iron (Fe)", "Copper (Cu)", "Zinc (Zn)"),
                    listOf("मैग्नीशियम (Mg)", "लोहा (Fe)", "ताँबा (Cu)", "जस्ता (Zn)"),
                    1,
                    "Iron (Fe²⁺) in Haemoglobin binds oxygen for transport; Magnesium (Mg) sits at the center of Chlorophyll.",
                    "हीमोग्लोबिन में लोहा (Fe) ऑक्सीजन बाँधता है; जबकि क्लोरोफिल के केंद्र में मैग्नीशियम (Mg) होता है।",
                    "Blood = Fe | Plant Leaf = Mg.",
                    "रक्त = Fe | पत्ती = Mg।"
                ),
                SolvedOldPaperQuestion(
                    5, "MCQ • Computer",
                    "Which protocol is used for secure encrypted web browsing on TCP port 443?",
                    "TCP पोर्ट 443 पर सुरक्षित एन्क्रिप्टेड वेब ब्राउज़िंग के लिए कौन-सा प्रोटोकॉल प्रयुक्त होता है?",
                    listOf("HTTP", "FTP", "HTTPS", "SMTP"),
                    listOf("HTTP", "FTP", "HTTPS", "SMTP"),
                    2,
                    "HTTPS uses TLS/SSL encryption on port 443. HTTP uses port 80; SMTP sends mail on port 25/587.",
                    "HTTPS पोर्ट 443 पर TLS/SSL एन्क्रिप्शन का उपयोग करता है। HTTP पोर्ट 80 पर चलता है।",
                    "HTTP=80, HTTPS=443, FTP=21.",
                    "HTTP=80, HTTPS=443, FTP=21।"
                ),
                SolvedOldPaperQuestion(
                    6, "MCQ • Quantitative",
                    "A train 180 m long passes a telegraph pole in 18 seconds. What is its speed in km/h?",
                    "180 मी लंबी रेलगाड़ी एक खंभे को 18 सेकंड में पार करती है। उसकी चाल (किमी/घंटा) क्या है?",
                    listOf("24 km/h", "36 km/h", "45 km/h", "54 km/h"),
                    listOf("24 किमी/घंटा", "36 किमी/घंटा", "45 किमी/घंटा", "54 किमी/घंटा"),
                    1,
                    "Speed = Distance / Time = 180 / 18 = 10 m/s. Multiply by 18/5: 10 × 18/5 = 36 km/h.",
                    "चाल = दूरी/समय = 180/18 = 10 मी/सेकंड। किमी/घंटा में: 10 × 18/5 = 36 किमी/घंटा।",
                    "m/s → km/h: multiply by 18/5.",
                    "मी/से → किमी/घं: 18/5 से गुणा।"
                ),
                SolvedOldPaperQuestion(
                    7, "MCQ • Hindi Grammar",
                    "'परोपकार' शब्द में कौन-सी संधि है?",
                    "'परोपकार' शब्द में कौन-सी संधि है?",
                    listOf("दीर्घ संधि", "गुण संधि", "वृद्धि संधि", "यण संधि"),
                    listOf("दीर्घ संधि", "गुण संधि", "वृद्धि संधि", "यण संधि"),
                    1,
                    "पर + उपकार = परोपकार। यहाँ अ + उ = ओ (गुण स्वर संधि)।",
                    "पर + उपकार = परोपकार (अ + उ = ओ) — यह गुण स्वर संधि का उदाहरण है।",
                    "अ/आ + इ/ई = ए | अ/आ + उ/ऊ = ओ (गुण)।",
                    "ए/ओ/अर् की मात्रा = गुण संधि।"
                ),
                SolvedOldPaperQuestion(
                    8, "MCQ • Reasoning",
                    "Find the angle between the hour and minute hands of a clock at 4:20.",
                    "घड़ी में 4:20 बजे घंटे और मिनट की सुइयों के बीच का कोण ज्ञात कीजिए।",
                    listOf("0°", "10°", "20°", "30°"),
                    listOf("0°", "10°", "20°", "30°"),
                    1,
                    "Angle = |30H − 5.5M| = |30(4) − 5.5(20)| = |120 − 110| = 10°.",
                    "कोण = |30H − 5.5M| = |30×4 − 5.5×20| = |120 − 110| = 10°।",
                    "Clock formula: |30H − 5.5M|.",
                    "घड़ी सूत्र: |30H − 5.5M|।"
                )
            )
        ),
        SolvedOldPaper(
            id = "old_cet12_2024_s2",
            track = OldPaperTrack.CET,
            examGroup = "CET 10+2",
            titleEn = "RSSB CET Senior Secondary (10+2) — Paper II",
            titleHi = "RSSB CET सीनियर सेकेंडरी (10+2) — प्रश्न पत्र II",
            yearAndShift = "Oct 2024 • Shift-II",
            durationAndMarks = "150 Qs • 300 Marks • 3 Hrs",
            negativeMarking = "No negative marking (5th Option E mandatory)",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(
                    1, "MCQ • Rajasthan Art",
                    "Bani-Thani painting belongs to which famous painting school of Rajasthan?",
                    "बनी-ठनी चित्रकला राजस्थान की किस प्रसिद्ध चित्रशैली से संबंधित है?",
                    listOf("Bundi School", "Kishangarh School", "Mewar School", "Alwar School"),
                    listOf("बूंदी शैली", "किशनगढ़ शैली", "मेवाड़ शैली", "अलवर शैली"),
                    1,
                    "Painted by Nihal Chand under Sawant Singh (Nagari Das); called the 'Mona Lisa of India' by Eric Dickinson.",
                    "निहालचंद द्वारा सावंत सिंह (नागरीदास) के समय निर्मित; एरिक डिकिंसन ने इसे 'भारत की मोनालिसा' कहा।",
                    "Bani-Thani = Kishangarh + Nihal Chand.",
                    "बनी-ठनी = किशनगढ़ + निहालचंद।"
                ),
                SolvedOldPaperQuestion(
                    2, "MCQ • Rajasthan Economy",
                    "Which city in Rajasthan is famous for its Zinc-Lead mines at Zawar?",
                    "राजस्थान का कौन-सा क्षेत्र जावर की सीसा-जस्ता खानों के लिए प्रसिद्ध है?",
                    listOf("Udaipur", "Jaisalmer", "Barmer", "Alwar"),
                    listOf("उदयपुर", "जैसलमेर", "बाड़मेर", "अलवर"),
                    0,
                    "Zawar (Udaipur) is one of the world's oldest zinc-lead mining sites, dating back to the reign of Rana Lakha.",
                    "जावर (उदयपुर) विश्व की प्राचीनतम सीसा-जस्ता खानों में से है, जिसकी खोज राणा लाखा के समय हुई।",
                    "Zawar = Udaipur (Zinc/Lead).",
                    "जावर = उदयपुर (सीसा-जस्ता)।"
                ),
                SolvedOldPaperQuestion(
                    3, "MCQ • General Science",
                    "What is the chemical formula of Bleaching Powder?",
                    "विरंजक चूर्ण (Bleaching Powder) का रासायनिक सूत्र क्या है?",
                    listOf("NaHCO₃", "CaOCl₂", "Na₂CO₃", "CaSO₄·½H₂O"),
                    listOf("NaHCO₃", "CaOCl₂", "Na₂CO₃", "CaSO₄·½H₂O"),
                    1,
                    "Calcium oxychloride (CaOCl₂) is formed by passing chlorine gas over dry slaked lime Ca(OH)₂.",
                    "शुष्क बुझे चूने पर क्लोरीन गैस प्रवाहित करने पर CaOCl₂ (कैल्शियम ऑक्सीक्लोराइड) बनता है।",
                    "Bleach = CaOCl₂ | POP = CaSO₄·½H₂O.",
                    "विरंजक चूर्ण = CaOCl₂।"
                ),
                SolvedOldPaperQuestion(
                    4, "MCQ • Computer",
                    "Which Excel function searches a value in the first column and returns a corresponding value from another column?",
                    "Excel में प्रथम कॉलम में मान खोजकर अन्य कॉलम से परिणाम लौटाने वाला फ़ंक्शन कौन-सा है?",
                    listOf("COUNTIF()", "VLOOKUP()", "CONCAT()", "AVERAGE()"),
                    listOf("COUNTIF()", "VLOOKUP()", "CONCAT()", "AVERAGE()"),
                    1,
                    "VLOOKUP (Vertical Lookup) searches vertically down the leftmost column of a table array.",
                    "VLOOKUP (वर्टिकल लुकअप) तालिका के पहले कॉलम में लंबवत खोज करता है।",
                    "V = Vertical column lookup.",
                    "V = लंबवत (कॉलम) खोज।"
                ),
                SolvedOldPaperQuestion(
                    5, "MCQ • English",
                    "Choose the correct Hindi administrative term for 'Endorsement'.",
                    "'Endorsement' के लिए सही हिंदी पारिभाषिक शब्द चुनिए।",
                    listOf("अधिसूचना", "पृष्ठांकन", "परिपत्र", "अनुस्मारक"),
                    listOf("अधिसूचना", "पृष्ठांकन", "परिपत्र", "अनुस्मारक"),
                    1,
                    "Endorsement = पृष्ठांकन, Notification = अधिसूचना, Circular = परिपत्र, Reminder = अनुस्मारक।",
                    "Endorsement = पृष्ठांकन, Notification = अधिसूचना, Circular = परिपत्र।",
                    "Endorse = Back page (पृष्ठ) mark.",
                    "Endorsement = पृष्ठ (पीछे) अंकन।"
                ),
                SolvedOldPaperQuestion(
                    6, "MCQ • Maths",
                    "If the Cost Price is 80% of the Selling Price, find the profit percentage.",
                    "यदि क्रय मूल्य, विक्रय मूल्य का 80% हो, तो लाभ प्रतिशत ज्ञात कीजिए।",
                    listOf("20%", "25%", "30%", "40%"),
                    listOf("20%", "25%", "30%", "40%"),
                    1,
                    "Let SP = 100, CP = 80. Profit = 20. Profit % = (20/80) × 100 = 25%.",
                    "SP = 100, CP = 80 ⇒ लाभ = 20। लाभ% = (20/80)×100 = 25%।",
                    "Always divide profit by CP, not SP.",
                    "लाभ% सदैव क्रय मूल्य (CP) पर निकलता है।"
                )
            )
        ),
        SolvedOldPaper(
            id = "old_cet12_2023_s1",
            track = OldPaperTrack.CET,
            examGroup = "CET 10+2",
            titleEn = "RSSB CET Senior Secondary (10+2) — 2023 Solved",
            titleHi = "RSSB CET सीनियर सेकेंडरी (10+2) — 2023 हल प्रश्न पत्र",
            yearAndShift = "Feb 2023 • Shift-I",
            durationAndMarks = "150 Qs • 300 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(
                    1, "MCQ • Rajasthan Polity",
                    "Under which Article can the Governor reserve a bill for the consideration of the President?",
                    "राज्यपाल किस अनुच्छेद के अंतर्गत किसी विधेयक को राष्ट्रपति के विचारार्थ आरक्षित रख सकता है?",
                    listOf("Article 161", "Article 200", "Article 213", "Article 356"),
                    listOf("अनुच्छेद 161", "अनुच्छेद 200", "अनुच्छेद 213", "अनुच्छेद 356"),
                    1,
                    "Article 200 deals with Governor's assent and reservation of State bills for the President. Article 213 is Governor's ordinance power.",
                    "अनुच्छेद 200 राज्यपाल द्वारा विधेयक पर स्वीकृति या राष्ट्रपति हेतु आरक्षित करने से संबंधित है।",
                    "Art 200 = Reserve Bill | Art 213 = Ordinance.",
                    "अनु. 200 = विधेयक आरक्षित | अनु. 213 = अध्यादेश।"
                ),
                SolvedOldPaperQuestion(
                    2, "MCQ • Rajasthan Geo",
                    "Which salt lake of Rajasthan contributes around 8.7% of India's total salt production?",
                    "राजस्थान की कौन-सी खारे पानी की झील भारत के कुल नमक उत्पादन का लगभग 8.7% योगदान देती है?",
                    listOf("Didwana", "Pachpadra", "Sambhar", "Lunkaransar"),
                    listOf("डीडवाना", "पचपदरा", "सांभर", "लूणकरणसर"),
                    2,
                    "Sambhar Lake (Jaipur/Didwana-Kuchaman/Ajmer boundary) is India's largest inland salt lake and a Ramsar wetland.",
                    "सांभर झील भारत की सबसे बड़ी अंतःस्थलीय खारे पानी की झील व रामसर आर्द्रभूमि है।",
                    "Sambhar = Largest inland salt lake + Ramsar.",
                    "सांभर = सबसे बड़ी खारी झील व रामसर स्थल।"
                ),
                SolvedOldPaperQuestion(
                    3, "MCQ • Science",
                    "Which defect of human vision is corrected using a convex lens?",
                    "मानव नेत्र के किस दोष को उत्तल लेंस द्वारा दूर किया जाता है?",
                    listOf("Myopia", "Hypermetropia", "Astigmatism", "Cataract"),
                    listOf("निकट दृष्टि दोष", "दूर दृष्टि दोष", "अबिंदुकता", "मोतियाबिंद"),
                    1,
                    "Hypermetropia (far-sightedness) is corrected with a converging convex lens; Myopia uses a concave lens.",
                    "दूर दृष्टि दोष (हाइपरमेट्रोपिया) में उत्तल लेंस व निकट दृष्टि दोष (मायोपिया) में अवतल लेंस प्रयुक्त होता है।",
                    "Myopia = Concave | Hypermetropia = Convex.",
                    "निकट = अवतल | दूर = उत्तल।"
                ),
                SolvedOldPaperQuestion(
                    4, "MCQ • Hindi",
                    "'नीलकमल' शब्द में कौन-सा समास है?",
                    "'नीलकमल' शब्द में कौन-सा समास है?",
                    listOf("तत्पुरुष", "कर्मधारय", "द्वंद्व", "द्विगु"),
                    listOf("तत्पुरुष", "कर्मधारय", "द्वंद्व", "द्विगु"),
                    1,
                    "नीला है जो कमल — विशेषण-विशेष्य संबंध के कारण यहाँ कर्मधारय समास है।",
                    "नीला (विशेषण) + कमल (विशेष्य) = कर्मधारय समास।",
                    "'है जो' / 'के समान' विग्रह = कर्मधारय।",
                    "'है जो' का भाव = कर्मधारय समास।"
                ),
                SolvedOldPaperQuestion(
                    5, "MCQ • Reasoning",
                    "Complete the series: 3, 8, 15, 24, 35, ?",
                    "श्रृंखला पूर्ण कीजिए: 3, 8, 15, 24, 35, ?",
                    listOf("44", "46", "48", "50"),
                    listOf("44", "46", "48", "50"),
                    2,
                    "Pattern is n² − 1: 2²−1=3, 3²−1=8, 4²−1=15, 5²−1=24, 6²−1=35, 7²−1=48.",
                    "नियम n² − 1: 2²−1=3, 3²−1=8, ..., 7²−1 = 48।",
                    "Differences: +5, +7, +9, +11, +13.",
                    "अंतर: +5, +7, +9, +11, +13।"
                )
            )
        ),

        // ==================== CET GRADUATION (2 PAPERS) ====================
        SolvedOldPaper(
            id = "old_cet_grad_2024_s1",
            track = OldPaperTrack.CET,
            examGroup = "CET Graduation",
            titleEn = "RSSB CET Graduation Level — 2024 Solved",
            titleHi = "RSSB CET स्नातक स्तर — 2024 हल प्रश्न पत्र",
            yearAndShift = "Sep 2024 • Shift-I",
            durationAndMarks = "150 Qs • 300 Marks • 3 Hrs",
            negativeMarking = "No negative marking (5th Option E mandatory)",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(
                    1, "Statement • RJ History",
                    "Who was the British Political Agent killed at Auwa during the Revolt of 1857?",
                    "1857 की क्रांति में आउवा (पाली) में किस ब्रिटिश पॉलिटिकल एजेंट का वध किया गया?",
                    listOf("Major Burton", "Captain Monk Mason", "Colonel Holmes", "Major Showers"),
                    listOf("मेजर बर्टन", "कैप्टन मॉक मेसन", "कर्नल होम्स", "मेजर शॉवर्स"),
                    1,
                    "During the Battle of Chelawas (18 Sep 1857), Thakur Kushal Singh's revolutionaries killed Jodhpur PA Monk Mason. Major Burton was killed in Kota.",
                    "चेलावास के युद्ध (18 सितंबर 1857) में जोधपुर PA मॉक मेसन मारा गया; मेजर बर्टन कोटा में मारा गया।",
                    "Auwa = Monk Mason | Kota = Burton.",
                    "आउवा = मॉक मेसन | कोटा = बर्टन।"
                ),
                SolvedOldPaperQuestion(
                    2, "MCQ • Census 2011",
                    "As per Census 2011, what was the overall literacy rate of Rajasthan?",
                    "जनगणना 2011 के अनुसार राजस्थान की कुल साक्षरता दर कितनी थी?",
                    listOf("61.1%", "66.1%", "70.4%", "74.0%"),
                    listOf("61.1%", "66.1%", "70.4%", "74.0%"),
                    1,
                    "Rajasthan literacy = 66.1% (Male: 79.2%, Female: 52.1%). Highest district: Kota (76.6%), lowest: Jalore (54.9%).",
                    "राजस्थान साक्षरता = 66.1% (पुरुष 79.2%, महिला 52.1%)। सर्वाधिक: कोटा (76.6%), न्यूनतम: जालौर (54.9%)।",
                    "RJ Literacy: 66.1% (M 79.2 / F 52.1).",
                    "राजस्थान: 66.1% (कोटा सर्वोच्च)।"
                ),
                SolvedOldPaperQuestion(
                    3, "MCQ • Indian Polity",
                    "Which Constitutional Amendment introduced the 11th Fundamental Duty (education for children aged 6–14)?",
                    "किस संविधान संशोधन द्वारा 11वाँ मौलिक कर्तव्य (6–14 वर्ष शिक्षा) जोड़ा गया?",
                    listOf("42nd Amendment", "44th Amendment", "86th Amendment", "91st Amendment"),
                    listOf("42वाँ संशोधन", "44वाँ संशोधन", "86वाँ संशोधन", "91वाँ संशोधन"),
                    2,
                    "86th Amendment Act (2002) added Article 21A and the 11th Fundamental Duty under Article 51A(k).",
                    "86वाँ संविधान संशोधन (2002) द्वारा अनुच्छेद 21A तथा 11वाँ मौलिक कर्तव्य 51A(k) जोड़ा गया।",
                    "86th (2002) = Art 21A + 11th Duty.",
                    "86वाँ (2002) = शिक्षा का अधिकार + 11वाँ कर्तव्य।"
                ),
                SolvedOldPaperQuestion(
                    4, "MCQ • Indian Economy",
                    "Which organization publishes the 'World Economic Outlook' report?",
                    "'वर्ल्ड इकोनॉमिक आउटलुक' रिपोर्ट किस संस्था द्वारा प्रकाशित की जाती है?",
                    listOf("World Bank", "IMF", "WTO", "UNCTAD"),
                    listOf("विश्व बैंक", "अंतर्राष्ट्रीय मुद्रा कोष (IMF)", "WTO", "अंकटाड"),
                    1,
                    "International Monetary Fund (IMF) publishes the World Economic Outlook twice a year (April & October).",
                    "IMF प्रतिवर्ष दो बार (अप्रैल एवं अक्टूबर में) वर्ल्ड इकोनॉमिक आउटलुक जारी करता है।",
                    "IMF = WEO (Outlook).",
                    "IMF = वर्ल्ड इकोनॉमिक आउटलुक।"
                ),
                SolvedOldPaperQuestion(
                    5, "MCQ • Tech & Space",
                    "Which ISRO mission is India's first solar observatory positioned at Lagrange Point L1?",
                    "लैग्रेंज पॉइंट L1 पर स्थित भारत की प्रथम सौर वेधशाला कौन-सा इसरो मिशन है?",
                    listOf("Chandrayaan-3", "Aditya-L1", "XPoSat", "Mangalyaan"),
                    listOf("चंद्रयान-3", "आदित्य-L1", "XPoSat", "मंगलयान"),
                    1,
                    "Aditya-L1 launched via PSLV-C57 on 2 September 2023 to study the Sun's corona and solar winds.",
                    "आदित्य-L1 का प्रक्षेपण 2 सितंबर 2023 को PSLV-C57 द्वारा सूर्य के अध्ययन हेतु किया गया।",
                    "Aditya = Sun (L1 halo orbit).",
                    "आदित्य = सूर्य (L1 बिंदु)।"
                ),
                SolvedOldPaperQuestion(
                    6, "MCQ • RJ Economic Review",
                    "RIICO (Rajasthan State Industrial Development & Investment Corp) was established in:",
                    "रीको (RIICO) की स्थापना किस वर्ष की गई थी?",
                    listOf("1955", "1969", "1980", "1991"),
                    listOf("1955", "1969", "1980", "1991"),
                    2,
                    "Originally RIMDC (1969), it was split into RSMDC & RIICO in January 1980 to develop industrial areas across Rajasthan.",
                    "जनवरी 1980 में स्वतंत्र रूप से रीको (RIICO) की स्थापना औद्योगिक विकास हेतु हुई।",
                    "RIICO = Jan 1980 | RFC = 1955.",
                    "RIICO = 1980 | RFC = 1955।"
                )
            )
        ),
        SolvedOldPaper(
            id = "old_cet_grad_2023_s1",
            track = OldPaperTrack.CET,
            examGroup = "CET Graduation",
            titleEn = "RSSB CET Graduation Level — 2023 Solved",
            titleHi = "RSSB CET स्नातक स्तर — 2023 हल प्रश्न पत्र",
            yearAndShift = "Jan 2023 • Shift-I",
            durationAndMarks = "150 Qs • 300 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(
                    1, "MCQ • Modern History",
                    "In which session of the Indian National Congress (1929) was 'Purna Swaraj' declared?",
                    "भारतीय राष्ट्रीय कांग्रेस के किस अधिवेशन (1929) में 'पूर्ण स्वराज' का प्रस्ताव पारित हुआ?",
                    listOf("Calcutta", "Lahore", "Karachi", "Surat"),
                    listOf("कलकत्ता", "लाहौर", "कराची", "सूरत"),
                    1,
                    "Chaired by Jawaharlal Nehru on the banks of the Ravi river in Lahore (Dec 1929); 26 Jan 1930 marked as Independence Day.",
                    "लाहौर अधिवेशन (दिसंबर 1929, अध्यक्ष पं. नेहरू) में पूर्ण स्वराज का प्रस्ताव पारित हुआ।",
                    "1929 Lahore = Nehru = Purna Swaraj.",
                    "1929 लाहौर = पूर्ण स्वराज।"
                ),
                SolvedOldPaperQuestion(
                    2, "MCQ • RJ Geography",
                    "Which river of Rajasthan is known as 'Van Ki Asha' (Hope of the Forest)?",
                    "राजस्थान की किस नदी को 'वन की आशा' कहा जाता है?",
                    listOf("Luni", "Banas", "Mahi", "Sabarmati"),
                    listOf("लूणी", "बनास", "माही", "साबरमती"),
                    1,
                    "Banas originates in the Khamnor hills (Rajsamand) and is the longest river flowing entirely within Rajasthan.",
                    "बनास खमनोर की पहाड़ियों (राजसमंद) से निकलती है और पूर्णतः राजस्थान में बहने वाली सबसे लंबी नदी है।",
                    "Banas = Van Ki Asha (Khamnor).",
                    "बनास = वन की आशा।"
                ),
                SolvedOldPaperQuestion(
                    3, "MCQ • Science & Tech",
                    "What is the unit of electric resistance?",
                    "विद्युत प्रतिरोध का SI मात्रक क्या है?",
                    listOf("Watt", "Ohm", "Ampere", "Coulomb"),
                    listOf("वाट", "ओम", "एम्पीयर", "कूलॉम"),
                    1,
                    "From Ohm's law (V = IR), Resistance R = V/I measured in Ohms (Ω).",
                    "ओम के नियम (V = IR) से प्रतिरोध का मात्रक ओम (Ω) है।",
                    "V=Volt, I=Amp, R=Ohm, P=Watt.",
                    "R = ओम (Ω)।"
                ),
                SolvedOldPaperQuestion(
                    4, "MCQ • Paribhashik Shabdavali",
                    "What is the official Hindi equivalent of 'Gazette'?",
                    "'Gazette' का आधिकारिक हिंदी पारिभाषिक शब्द क्या है?",
                    listOf("अधिसूचना", "राजपत्र", "कार्यवृत्त", "गणपूर्ति"),
                    listOf("अधिसूचना", "राजपत्र", "कार्यवृत्त", "गणपूर्ति"),
                    1,
                    "Gazette = राजपत्र, Quorum = गणपूर्ति, Minutes = कार्यवृत्त, Notification = अधिसूचना।",
                    "Gazette = राजपत्र, Quorum = गणपूर्ति, Minutes = कार्यवृत्त।",
                    "Gazette = Rajpatra.",
                    "Gazette = राजपत्र।"
                ),
                SolvedOldPaperQuestion(
                    5, "MCQ • Data / Quant",
                    "Find Simple Interest on ₹5,000 at 8% p.a. for 3 years.",
                    "₹5,000 पर 8% वार्षिक दर से 3 वर्ष का साधारण ब्याज ज्ञात कीजिए।",
                    listOf("₹1,000", "₹1,200", "₹1,400", "₹1,600"),
                    listOf("₹1,000", "₹1,200", "₹1,400", "₹1,600"),
                    1,
                    "SI = (P × R × T) / 100 = (5000 × 8 × 3) / 100 = ₹1,200.",
                    "SI = (5000 × 8 × 3) / 100 = ₹1,200।",
                    "8% × 3 = 24% of 5000 = 1200.",
                    "24% × 5000 = ₹1,200।"
                )
            )
        ),

        // ==================== ALL 13 RSSB SUB-EXAMS ====================
        SolvedOldPaper(
            id = "old_rssb_patwari_2021",
            track = OldPaperTrack.CET,
            examGroup = "RSSB Sub-Exams",
            titleEn = "RSSB Patwari — Solved Old Paper",
            titleHi = "RSSB पटवारी — हल किया गया पूर्व प्रश्न पत्र",
            yearAndShift = "Oct 2021 • Shift-I",
            durationAndMarks = "150 Qs • 300 Marks • 3 Hrs",
            negativeMarking = "−1/3 Negative Marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0.67f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Revenue", "Where is the headquarters of the Rajasthan Board of Revenue located?", "राजस्थान राजस्व मंडल का मुख्यालय कहाँ है?", listOf("Jaipur", "Jodhpur", "Ajmer", "Bikaner"), listOf("जयपुर", "जोधपुर", "अजमेर", "बीकानेर"), 2, "Established in 1949 at Ajmer; administers land revenue appeals under the 1956 Act.", "1949 में अजमेर में स्थापित।", "Revenue Board = Ajmer.", "राजस्व मंडल = अजमेर।"),
                SolvedOldPaperQuestion(2, "MCQ • Revenue", "1 Hectare equals how many square metres?", "1 हेक्टेयर कितने वर्ग मीटर के बराबर होता है?", listOf("1,000 sq m", "10,000 sq m", "4,840 sq m", "2,529 sq m"), listOf("1,000 वर्ग मी", "10,000 वर्ग मी", "4,840 वर्ग मी", "2,529 वर्ग मी"), 1, "1 Hectare = 100m × 100m = 10,000 sq m ≈ 2.47 Acres.", "1 हेक्टेयर = 100×100 = 10,000 वर्ग मी ≈ 2.47 एकड़।", "1 ha = 10⁴ m².", "1 हे. = 10,000 वर्ग मी।"),
                SolvedOldPaperQuestion(3, "MCQ • Computer", "Which shortcut key inserts a new slide in MS PowerPoint?", "MS PowerPoint में नई स्लाइड जोड़ने की शॉर्टकट कुंजी क्या है?", listOf("Ctrl + N", "Ctrl + M", "Ctrl + Shift + N", "Ctrl + S"), listOf("Ctrl + N", "Ctrl + M", "Ctrl + Shift + N", "Ctrl + S"), 1, "Ctrl + M adds a new slide; Ctrl + N creates a brand-new presentation.", "Ctrl + M से नई स्लाइड जुड़ती है; Ctrl + N से नया प्रेजेंटेशन बनता है।", "M = More slide, N = New file.", "M = नई स्लाइड, N = नई फ़ाइल।"),
                SolvedOldPaperQuestion(4, "MCQ • RJ History", "In which district is the Harappan site 'Kalibangan' located?", "हड़प्पा कालीन स्थल 'कालीबंगा' किस जिले में है?", listOf("Sri Ganganagar", "Hanumangarh", "Bikaner", "Churu"), listOf("श्रीगंगानगर", "हनुमानगढ़", "बीकानेर", "चूरू"), 1, "Located on the banks of the ancient Ghaggar river in Hanumangarh; famous for ploughed fields & fire altars.", "हनुमानगढ़ में घग्घर नदी तट पर स्थित; जुते हुए खेतों हेतु प्रसिद्ध।", "Kalibangan = Hanumangarh.", "कालीबंगा = हनुमानगढ़।")
            )
        ),
        SolvedOldPaper(
            id = "old_rssb_vdo_2022",
            track = OldPaperTrack.CET,
            examGroup = "RSSB Sub-Exams",
            titleEn = "RSSB VDO (Gram Vikas Adhikari) — Mains Solved",
            titleHi = "RSSB ग्राम विकास अधिकारी (VDO) — मुख्य परीक्षा हल",
            yearAndShift = "July 2022 • Mains",
            durationAndMarks = "160 Qs • 200 Marks • 3 Hrs",
            negativeMarking = "−1/3 Negative Marking",
            positiveMarks = 1.25f,
            negativeMarksFloat = 0.42f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Panchayati Raj", "Where was India's first three-tier Panchayati Raj inaugurated on 2 Oct 1959?", "2 अक्टूबर 1959 को भारत में प्रथम त्रि-स्तरीय पंचायती राज कहाँ शुरू हुआ?", listOf("Ajmer", "Bagdari (Nagaur)", "Pushkar", "Sanganer"), listOf("अजमेर", "बगदरी (नागौर)", "पुष्कर", "सांगानेर"), 1, "Inaugurated by PM Jawaharlal Nehru following the Balwant Rai Mehta Committee (1957).", "बलवंत राय मेहता समिति की सिफारिश पर नागौर के बगदरी गाँव में उद्घाटन हुआ।", "1959 = Nagaur (RJ).", "1959 = नागौर (राजस्थान)।"),
                SolvedOldPaperQuestion(2, "MCQ • Rural Dev", "Minimum quorum for a Gram Sabha meeting in Rajasthan is:", "राजस्थान में ग्राम सभा बैठक की न्यूनतम गणपूर्ति कितनी है?", listOf("1/5", "1/10", "1/4", "1/3"), listOf("1/5", "1/10", "1/4", "1/3"), 1, "10% (1/10th) of total registered voters in the Gram Sabha.", "कुल पंजीकृत मतदाताओं का 1/10 भाग।", "Quorum = 1/10.", "गणपूर्ति = 1/10।"),
                SolvedOldPaperQuestion(3, "MCQ • RJ Geo", "Which mountain pass connects Rajsamand to Pali?", "कौन-सा दर्रा राजसमंद को पाली से जोड़ता है?", listOf("Desuri / Hathiguda", "Goram Ghat", "Both A & B", "Jilwa ki Nal"), listOf("देसूरी / हाथीगुड़ा", "गोरम घाट", "दोनों A व B", "जिलवा की नाल"), 2, "Desuri ki Nal and Goram Ghat (famous metre-gauge rail route) connect Marwar (Pali) with Mewar (Rajsamand).", "देसूरी की नाल व गोरम घाट मेवाड़-मारवाड़ संपर्क मार्ग हैं।")
            )
        ),
        SolvedOldPaper(
            id = "old_rssb_jr_acc_2024",
            track = OldPaperTrack.CET,
            examGroup = "RSSB Sub-Exams",
            titleEn = "RSSB Junior Accountant & TRA — Solved Archive",
            titleHi = "RSSB कनिष्ठ लेखाकार एवं TRA — हल प्रश्न पत्र",
            yearAndShift = "Feb 2024 • Paper I & II",
            durationAndMarks = "150+150 Qs • 900 Marks",
            negativeMarking = "−1/3 Negative Marking",
            positiveMarks = 3f,
            negativeMarksFloat = 1f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Accounting", "Who is known as the Father of Double Entry Book-Keeping?", "दोहरा लेखा प्रणाली के जनक कौन माने जाते हैं?", listOf("Adam Smith", "Luca Pacioli", "Henri Fayol", "F.W. Taylor"), listOf("एडम स्मिथ", "लुका पैसियोली", "हेनरी फेयोल", "एफ.डब्ल्यू. टेलर"), 1, "Italian mathematician Luca Pacioli published 'Summa de Arithmetica' in 1494.", "इटली के गणितज्ञ लुका पैसियोली ने 1494 में यह प्रणाली दी।", "1494 = Luca Pacioli.", "1494 = लुका पैसियोली।"),
                SolvedOldPaperQuestion(2, "MCQ • RSR / GF&AR", "Rajasthan Service Rules (RSR) Vol-I came into force on:", "राजस्थान सेवा नियम (RSR) भाग-I कब लागू हुआ?", listOf("1 April 1951", "26 Jan 1950", "1 Nov 1956", "1 April 1956"), listOf("1 अप्रैल 1951", "26 जनवरी 1950", "1 नवंबर 1956", "1 अप्रैल 1956"), 0, "RSR Vol-I governs service conditions, pay, leave & suspension since 1 April 1951.", "RSR भाग-I 1 अप्रैल 1951 से प्रभावी है।", "RSR = 1 April 1951.", "RSR = 1 अप्रैल 1951।"),
                SolvedOldPaperQuestion(3, "MCQ • Commerce", "Trial Balance primarily verifies:", "तलपट (Trial Balance) मुख्य रूप से क्या जाँचता है?", listOf("Net Profit", "Arithmetic accuracy of ledger", "Cash in hand", "Goodwill"), listOf("शुद्ध लाभ", "खाताबही की गणितीय शुद्धता", "नकद शेष", "ख्याति"), 1, "Ensures total debits equal total credits in double-entry posting.", "डेबिट और क्रेडिट योग की समानता जाँचता है।")
            )
        ),
        SolvedOldPaper(
            id = "old_rssb_ldc_2024",
            track = OldPaperTrack.CET,
            examGroup = "RSSB Sub-Exams",
            titleEn = "RSSB LDC / Clerk Grade-II — Solved Old Paper",
            titleHi = "RSSB LDC / लिपिक ग्रेड-II — हल प्रश्न पत्र",
            yearAndShift = "Aug 2024 • Phase-I",
            durationAndMarks = "150+150 Qs • 200 Marks",
            negativeMarking = "−1/3 Negative Marking",
            positiveMarks = 0.67f,
            negativeMarksFloat = 0.22f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Hindi Official", "कार्यालय आदेश के संबंध में निम्न में से कौन-सा कथन सही है?", "कार्यालय आदेश के संबंध में निम्न में से कौन-सा कथन सही है?", listOf("उत्तम पुरुष शैली", "अन्य पुरुष शैली व आंतरिक निर्देश", "बाह्य निविदा हेतु", "समाचार पत्र विज्ञप्ति"), listOf("उत्तम पुरुष शैली", "अन्य पुरुष शैली व आंतरिक निर्देश", "बाह्य निविदा हेतु", "समाचार पत्र विज्ञप्ति"), 1, "Office Order (कार्यालय आदेश) is written in 3rd-person style for internal administrative instructions.", "कार्यालय आदेश आंतरिक प्रशासन हेतु अन्य पुरुष शैली में जारी होता है।"),
                SolvedOldPaperQuestion(2, "MCQ • English", "Change to Passive Voice: 'The clerk typed the letter.'", "'The clerk typed the letter.' का Passive Voice होगा:", listOf("The letter is typed by the clerk.", "The letter was typed by the clerk.", "The letter has been typed.", "The letter had typed."), listOf("The letter is typed by the clerk.", "The letter was typed by the clerk.", "The letter has been typed.", "The letter had typed."), 1, "Simple Past active (V2) converts to 'was/were + V3'.", "Past Indefinite में was/were + V3 प्रयुक्त होता है।"),
                SolvedOldPaperQuestion(3, "MCQ • Science", "SI unit of Force is:", "बल (Force) का SI मात्रक क्या है?", listOf("Joule", "Newton", "Pascal", "Watt"), listOf("जूल", "न्यूटन", "पास्कल", "वाट"), 1, "Force = mass × acceleration (kg·m/s²) = Newton (N).", "F = m×a ⇒ न्यूटन (N)।")
            )
        ),
        SolvedOldPaper(
            id = "old_rssb_constable_2023",
            track = OldPaperTrack.CET,
            examGroup = "RSSB Sub-Exams",
            titleEn = "Rajasthan Police Constable — Solved Old Paper",
            titleHi = "राजस्थान पुलिस कांस्टेबल — हल प्रश्न पत्र",
            yearAndShift = "CBT Archive 2023–24",
            durationAndMarks = "150 Qs • 150 Marks • 2 Hrs",
            negativeMarking = "−0.25 Negative Marking",
            positiveMarks = 1f,
            negativeMarksFloat = 0.25f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Women & Child Law", "Which IPC/BNS-era statute specifically protects children from sexual offences?", "बच्चों को यौन अपराधों से संरक्षण देने वाला विशिष्ट अधिनियम कौन-सा है?", listOf("POCSO Act, 2012", "RTI Act, 2005", "FEMA, 1999", "Consumer Act"), listOf("पोक्सो अधिनियम, 2012", "सूचना का अधिकार, 2005", "फेमा, 1999", "उपभोक्ता अधिनियम"), 0, "Protection of Children from Sexual Offences (POCSO) Act, 2012 protects minors under 18 years.", "पोक्सो अधिनियम 2012 (18 वर्ष से कम आयु के बालकों हेतु) 14 नवंबर 2012 से लागू।"),
                SolvedOldPaperQuestion(2, "MCQ • RJ Geography", "Keoladeo National Park (Bharatpur) is globally renowned for:", "केवलादेव राष्ट्रीय उद्यान (भरतपुर) किसके लिए विश्व प्रसिद्ध है?", listOf("Tigers", "Migratory Birds (Siberian Crane)", "Desert Fox", "Wild Ass"), listOf("बाघ", "प्रवासी पक्षी (साइबेरियन सारस)", "मरु लोमड़ी", "जंगली गधा"), 1, "UNESCO World Heritage Site & Ramsar wetland in Bharatpur.", "यूनेस्को विश्व धरोहर एवं रामसर आर्द्रभूमि।"),
                SolvedOldPaperQuestion(3, "MCQ • Computer", "Which memory is permanently programmed during manufacturing?", "निर्माण के समय स्थायी रूप से प्रोग्राम की जाने वाली मेमोरी कौन-सी है?", listOf("RAM", "Cache", "ROM", "Registers"), listOf("RAM", "Cache", "ROM", "Registers"), 2, "Read-Only Memory (ROM) is non-volatile and stores BIOS/boot firmware.", "ROM स्थायी (non-volatile) होती है और BIOS रखती है।")
            )
        ),
        SolvedOldPaper(
            id = "old_rssb_vanpal_2022",
            track = OldPaperTrack.CET,
            examGroup = "RSSB Sub-Exams",
            titleEn = "RSSB Forester (Vanpal) — Solved Old Paper",
            titleHi = "RSSB वनपाल (Forester) — हल प्रश्न पत्र",
            yearAndShift = "Nov 2022 • Shift-I",
            durationAndMarks = "100 Qs • 100 Marks • 2 Hrs",
            negativeMarking = "−1/3 Negative Marking",
            positiveMarks = 1f,
            negativeMarksFloat = 0.33f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Environment", "Khejri (Prosopis cineraria) was declared Rajasthan's State Tree in:", "खेजड़ी को राजस्थान का राज्य वृक्ष कब घोषित किया गया?", listOf("1973", "1981", "1983", "1991"), listOf("1973", "1981", "1983", "1991"), 2, "Declared State Tree on 31 Oct 1983; also called 'Kalpavriksha of Thar'.", "31 अक्टूबर 1983 को राज्य वृक्ष घोषित।"),
                SolvedOldPaperQuestion(2, "MCQ • Wildlife", "Project Tiger in India was launched in which year?", "भारत में प्रोजेक्ट टाइगर किस वर्ष प्रारंभ हुआ?", listOf("1972", "1973", "1980", "1986"), listOf("1972", "1973", "1980", "1986"), 1, "Wildlife Protection Act = 1972; Project Tiger = 1973 (Ranthambore joined in 1973).", "वन्यजीव संरक्षण अधिनियम 1972; प्रोजेक्ट टाइगर 1973।")
            )
        ),
        SolvedOldPaper(
            id = "old_rssb_supervisor_2024",
            track = OldPaperTrack.CET,
            examGroup = "RSSB Sub-Exams",
            titleEn = "RSSB Supervisor (Women Empowerment) — Solved",
            titleHi = "RSSB महिला पर्यवेक्षक (अधिकारिता) — हल प्रश्न पत्र",
            yearAndShift = "Sep 2024 • Archive",
            durationAndMarks = "150 Qs • 300 Marks • 3 Hrs",
            negativeMarking = "−1/3 Negative Marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0.67f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Nutrition", "Deficiency of which vitamin causes Night Blindness?", "किस विटामिन की कमी से रतौंधी होती है?", listOf("Vitamin A", "Vitamin B1", "Vitamin C", "Vitamin D"), listOf("विटामिन A", "विटामिन B1", "विटामिन C", "विटामिन D"), 0, "Retinol (Vitamin A) deficiency impairs rhodopsin synthesis in retina.", "रेटिनॉल (विटामिन A) की कमी से रतौंधी होती है।"),
                SolvedOldPaperQuestion(2, "MCQ • Women Welfare", "Indira Mahila Shakti / ICDS Anganwadi services target:", "ICDS (एकीकृत बाल विकास सेवा) का मुख्य लाभार्थी वर्ग कौन है?", listOf("Only Senior Citizens", "Children 0–6 yrs & Pregnant/Lactating Mothers", "Only College Students", "Factory Workers"), listOf("केवल वरिष्ठ नागरिक", "0–6 वर्ष बच्चे एवं गर्भवती/धात्री महिलाएँ", "कॉलेज छात्र", "कारखाना श्रमिक"), 1, "ICDS launched 2 Oct 1975 delivers nutrition, immunization & pre-school education.", "ICDS (1975) पोषण, टीकाकरण एवं पूर्व-स्कूली शिक्षा देता है।")
            )
        ),
        SolvedOldPaper(
            id = "old_rssb_platoon_2024",
            track = OldPaperTrack.CET,
            examGroup = "RSSB Sub-Exams",
            titleEn = "Platoon Commander (RAC) — Solved Practice Paper",
            titleHi = "प्लाटून कमांडर (RAC) — हल प्रश्न पत्र",
            yearAndShift = "2023–2024 Pattern",
            durationAndMarks = "100 Qs • 200 Marks • 2 Hrs",
            negativeMarking = "−1/3 Negative Marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0.67f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Defence/RJ", "Which historic fort of Rajasthan is known as 'Sonar Quila'?", "राजस्थान के किस दुर्ग को 'सोनार किला' कहा जाता है?", listOf("Mehrangarh", "Jaisalmer Fort", "Amber Fort", "Chittorgarh"), listOf("मेहरानगढ़", "जैसलमेर दुर्ग", "आमेर दुर्ग", "चित्तौड़गढ़"), 1, "Built by Rawal Jaisal in 1156 CE using yellow sandstone that glows golden in sunlight.", "राव जैसल द्वारा 1156 ई. में पीले बलुआ पत्थर से निर्मित।"),
                SolvedOldPaperQuestion(2, "MCQ • Polity", "Which writ commands a public official to perform a statutory duty?", "कौन-सी रिट सार्वजनिक अधिकारी को अपना वैधानिक कर्तव्य निभाने का आदेश देती है?", listOf("Habeas Corpus", "Mandamus", "Certiorari", "Quo Warranto"), listOf("बंदी प्रत्यक्षीकरण", "परमादेश", "उत्प्रेषण", "अधिकार पृच्छा"), 1, "Mandamus literally means 'We Command'.", "परमादेश (Mandamus) का अर्थ है 'हम आदेश देते हैं'।")
            )
        ),
        SolvedOldPaper(
            id = "old_rssb_jailor_hs2_2024",
            track = OldPaperTrack.CET,
            examGroup = "RSSB Sub-Exams",
            titleEn = "Jailor / Hostel Superintendent Gr-II — Solved",
            titleHi = "जेलर / छात्रावास अधीक्षक ग्रेड-II — हल प्रश्न पत्र",
            yearAndShift = "2024 Archive",
            durationAndMarks = "150 Qs • 300 Marks • 3 Hrs",
            negativeMarking = "No negative marking (CET path)",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Social Justice", "Which Article of the Constitution abolishes Untouchability?", "संविधान का कौन-सा अनुच्छेद अस्पृश्यता का अंत करता है?", listOf("Article 15", "Article 16", "Article 17", "Article 18"), listOf("अनुच्छेद 15", "अनुच्छेद 16", "अनुच्छेद 17", "अनुच्छेद 18"), 2, "Article 17 abolishes untouchability and forbids its practice in any form.", "अनुच्छेद 17 अस्पृश्यता को पूर्णतः प्रतिबंधित करता है।"),
                SolvedOldPaperQuestion(2, "MCQ • RJ History", "Who founded the 'Samp Sabha' (1883) for Bhil awakening?", "भील जनजागरण हेतु 'सम्प सभा' (1883) की स्थापना किसने की?", listOf("Motilal Tejawat", "Govind Guru", "Sagarmal Gopa", "Arjunlal Sethi"), listOf("मोतीलाल तेजावत", "गोविन्द गुरु", "सागरमल गोपा", "अर्जुनलाल सेठी"), 1, "Govind Guru founded Samp Sabha (1883) leading to the Mangarh Dham movement (1913).", "गोविन्द गुरु ने 1883 में सम्प सभा की स्थापना की।")
            )
        ),
        SolvedOldPaper(
            id = "old_rssb_zilledar_2024",
            track = OldPaperTrack.CET,
            examGroup = "RSSB Sub-Exams",
            titleEn = "Zilledar (Irrigation Dept) — Solved Archive",
            titleHi = "जिलेदार (सिंचाई विभाग) — हल प्रश्न पत्र",
            yearAndShift = "2023–2024 Pattern",
            durationAndMarks = "150 Qs • 300 Marks • 3 Hrs",
            negativeMarking = "−1/3 Negative Marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0.67f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Irrigation", "Gang Canal (1927), India's first lined canal, was built by:", "भारत की पहली पक्की नहर 'गंग नहर' (1927) किसने बनवाई?", listOf("Maharaja Ganga Singh", "Maharaja Bhupal Singh", "Sawai Jai Singh", "Rao Jodha"), listOf("महाराजा गंगा सिंह", "महाराजा भूपाल सिंह", "सवाई जयसिंह", "राव जोधा"), 0, "Maharaja Ganga Singh of Bikaner brought Satluj water to Sri Ganganagar (1927).", "बीकानेर के महाराजा गंगा सिंह को 'राजस्थान का भागीरथ' कहा जाता है।"),
                SolvedOldPaperQuestion(2, "MCQ • Dams", "Bisalpur Dam (Tonk) is constructed across which river?", "बीसलपुर बाँध (टोंक) किस नदी पर निर्मित है?", listOf("Chambal", "Banas", "Luni", "Mahi"), listOf("चम्बल", "बनास", "लूणी", "माही"), 1, "Supplies drinking water to Jaipur, Ajmer, and Tonk across the Banas river.", "बनास नदी पर निर्मित; जयपुर-अजमेर-टोंक की प्रमुख पेयजल परियोजना।")
            )
        ),
        SolvedOldPaper(
            id = "old_rssb_hs3_2024",
            track = OldPaperTrack.CET,
            examGroup = "RSSB Sub-Exams",
            titleEn = "Hostel Superintendent Gr-III — Solved Archive",
            titleHi = "छात्रावास अधीक्षक ग्रेड-III — हल प्रश्न पत्र",
            yearAndShift = "Aug 2024 • CBT",
            durationAndMarks = "100 Qs • 100 Marks • 2 Hrs",
            negativeMarking = "−1/3 Negative Marking",
            positiveMarks = 1f,
            negativeMarksFloat = 0.33f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Ethics/Child", "Right to Free & Compulsory Education (6–14 yrs) falls under:", "निःशुल्क एवं अनिवार्य शिक्षा अधिकार (6–14 वर्ष) किस अनुच्छेद में है?", listOf("Article 19", "Article 21A", "Article 24", "Article 32"), listOf("अनुच्छेद 19", "अनुच्छेद 21A", "अनुच्छेद 24", "अनुच्छेद 32"), 1, "RTE Act 2009 implements Article 21A inserted by the 86th Amendment.", "86वें संशोधन से जोड़ा गया अनुच्छेद 21A।"),
                SolvedOldPaperQuestion(2, "MCQ • Rajasthan GK", "Which city is famously called the 'Blue City' of Rajasthan?", "राजस्थान का कौन-सा शहर 'नीला शहर' कहलाता है?", listOf("Jaipur", "Jodhpur", "Udaipur", "Jaisalmer"), listOf("जयपुर", "जोधपुर", "उदयपुर", "जैसलमेर"), 1, "Jaipur = Pink, Jodhpur = Blue/Sun, Udaipur = White/Lakes, Jaisalmer = Golden.", "जोधपुर = नीला/सूर्य नगरी।")
            )
        ),
        SolvedOldPaper(
            id = "old_rssb_jamadar_2024",
            track = OldPaperTrack.CET,
            examGroup = "RSSB Sub-Exams",
            titleEn = "Jamadar Grade-II (Municipal) — Solved Archive",
            titleHi = "जमादार ग्रेड-II (नगरपालिका) — हल प्रश्न पत्र",
            yearAndShift = "2023–2024 Pattern",
            durationAndMarks = "100 Qs • 100 Marks • 2 Hrs",
            negativeMarking = "−1/3 Negative Marking",
            positiveMarks = 1f,
            negativeMarksFloat = 0.33f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Civic Bodies", "Which Constitutional Amendment gave constitutional status to Urban Local Bodies?", "किस संविधान संशोधन ने नगरीय निकायों को संवैधानिक दर्जा दिया?", listOf("73rd Amendment", "74th Amendment", "42nd Amendment", "61st Amendment"), listOf("73वाँ संशोधन", "74वाँ संशोधन", "42वाँ संशोधन", "61वाँ संशोधन"), 1, "74th Amendment Act (1992) added Part IX-A and the 12th Schedule (18 subjects).", "74वें संशोधन (1992) द्वारा भाग IX-A एवं 12वीं अनुसूची (18 विषय) जोड़े गए।"),
                SolvedOldPaperQuestion(2, "MCQ • Sanitation", "Indore and Jaipur/Udaipur waste segregation uses Green bins for:", "कचरा पृथक्करण में हरे रंग का डस्टबिन किस कचरे हेतु प्रयुक्त होता है?", listOf("Dry Plastic", "Biodegradable Wet Waste", "E-Waste", "Medical Waste"), listOf("सूखा प्लास्टिक", "गीला जैव-अपघटनीय कचरा", "ई-कचरा", "चिकित्सा कचरा"), 1, "Green = Wet/organic waste; Blue = Dry recyclable waste.", "हरा = गीला कचरा | नीला = सूखा कचरा।")
            )
        ),
        SolvedOldPaper(
            id = "old_rssb_jr_asst_2024",
            track = OldPaperTrack.CET,
            examGroup = "RSSB Sub-Exams",
            titleEn = "Junior Assistant (Secretariat / Board) — Solved",
            titleHi = "कनिष्ठ सहायक (सचिवालय / बोर्ड) — हल प्रश्न पत्र",
            yearAndShift = "Aug 2024 • Archive",
            durationAndMarks = "150 Qs • 100 Marks • 3 Hrs",
            negativeMarking = "−1/3 Negative Marking",
            positiveMarks = 0.67f,
            negativeMarksFloat = 0.22f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Rajasthan GK", "Rajasthan Secretariat (Shasan Sachivalaya) is situated in:", "राजस्थान शासन सचिवालय किस शहर में स्थित है?", listOf("Ajmer", "Jaipur", "Jodhpur", "Udaipur"), listOf("अजमेर", "जयपुर", "जोधपुर", "उदयपुर"), 1, "Jaipur hosts the Secretariat and Vidhan Sabha; Jodhpur hosts the principal bench of the High Court.", "जयपुर में सचिवालय एवं विधानसभा है; उच्च न्यायालय की मुख्य पीठ जोधपुर में है।"),
                SolvedOldPaperQuestion(2, "MCQ • Computer/Typing", "What is the standard home-row key position for the left hand in touch typing?", "टच टाइपिंग में बाएँ हाथ की उँगलियाँ किन 'होम-रो' कुंजियों पर रहती हैं?", listOf("Q W E R", "A S D F", "Z X C V", "J K L ;"), listOf("Q W E R", "A S D F", "Z X C V", "J K L ;"), 1, "Left hand: A S D F | Right hand: J K L ; | Thumbs on Spacebar.", "बायाँ हाथ: A S D F | दायाँ हाथ: J K L ;।")
            )
        )
    )
}
