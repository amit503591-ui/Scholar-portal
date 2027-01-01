package com.example.data

import java.util.concurrent.TimeUnit

enum class NewsWindow(val labelEn: String, val labelHi: String, val maxAgeDays: Int) {
    DAILY("Daily", "दैनिक", 2),
    WEEKLY("Weekly", "साप्ताहिक", 7),
    MONTHLY("Monthly", "मासिक", 35)
}

enum class NewsCategory(val labelEn: String, val labelHi: String) {
    ALL("All", "सभी"),
    AWARDS("Awards & Prizes", "पुरस्कार / सम्मान"),
    POSTINGS("Postings & Appts", "नियुक्तियाँ"),
    SCHEMES("Govt Schemes", "सरकारी योजनाएँ"),
    SPORTS("Sports Events", "खेल समाचार"),
    NATIONAL("National & Global", "राष्ट्रीय / विश्व")
}

data class DailyNewsItem(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val summaryEn: String,
    val summaryHi: String,
    val category: NewsCategory,
    val dateLabel: String,
    val ageDaysHint: Int, // used for offline curated items & fallback sorting
    val timestampMs: Long,
    val sourceName: String,
    val url: String = "",
    val keyFact: String = "",
    val isLiveFetched: Boolean = false
)

object DailyNewsCatalog {

    private fun daysAgoMs(days: Int): Long =
        System.currentTimeMillis() - TimeUnit.DAYS.toMillis(days.toLong())

    /**
     * Curated bilingual (English + हिंदी) baseline digest across Daily, Weekly & Monthly windows.
     * Live fetched items from HTTPS feeds automatically merge ahead of these items.
     */
    fun baselineItems(): List<DailyNewsItem> = listOf(
        // --- DAILY (ageDaysHint 0..1) ---
        DailyNewsItem(
            id = "dn_d1",
            titleEn = "RBI Expands Digital Lending & UPI Fraud-Control Norms for Regulated Entities",
            titleHi = "आरबीआई ने विनियमित संस्थाओं के लिए डिजिटल ऋण और यूपीआई धोखाधड़ी-रोधी नियम बढ़ाए",
            summaryEn = "Updated framework strengthens borrower consent logs, key fact statements (KFS), and real-time mule-account alerts across commercial banks and NBFCs.",
            summaryHi = "नए ढाँचे में उधारकर्ता की सहमति लॉग, मुख्य तथ्य विवरण (KFS) और बैंकों व एनबीएफसी में रीयल-टाइम म्यूल खाता अलर्ट को अनिवार्य किया गया है।",
            category = NewsCategory.SCHEMES,
            dateLabel = "31 Dec 2026",
            ageDaysHint = 0,
            timestampMs = daysAgoMs(0),
            sourceName = "ScholarDesk Digest",
            keyFact = "KFS mandatory • RBI Act / PSS Act framework"
        ),
        DailyNewsItem(
            id = "dn_d2",
            titleEn = "National Sports & Bravery Honours: New Screening Committee Notified",
            titleHi = "राष्ट्रीय खेल एवं वीरता सम्मान: नई चयन समिति अधिसूचित",
            summaryEn = "Ministry of Youth Affairs & Sports streamlined transparent point-based evaluation for Arjuna, Dronacharya, and Khel Ratna nominations ahead of the 2027 cycle.",
            summaryHi = "युवा मामले और खेल मंत्रालय ने 2027 चक्र से पहले अर्जुन, द्रोणाचार्य और खेल रत्न नामांकन के लिए पारदर्शी अंक-आधारित मूल्यांकन लागू किया।",
            category = NewsCategory.AWARDS,
            dateLabel = "31 Dec 2026",
            ageDaysHint = 0,
            timestampMs = daysAgoMs(0),
            sourceName = "ScholarDesk Digest",
            keyFact = "Categories: Khel Ratna • Arjuna • Dronacharya"
        ),
        DailyNewsItem(
            id = "dn_d3",
            titleEn = "Senior Diplomatic & Central PSU Postings Approved by ACC",
            titleHi = "कैबिनेट की नियुक्ति समिति (ACC) द्वारा वरिष्ठ राजनयिक और केंद्रीय पीएसयू नियुक्तियाँ मंजूर",
            summaryEn = "Appointments Committee of the Cabinet approved fresh postings across Ministry of External Affairs missions and major energy/banking public sector undertakings.",
            summaryHi = "ACC ने विदेश मंत्रालय के मिशनों और प्रमुख ऊर्जा एवं बैंकिंग सार्वजनिक उपक्रमों में नई नियुक्तियों को मंजूरी दी।",
            category = NewsCategory.POSTINGS,
            dateLabel = "30 Dec 2026",
            ageDaysHint = 1,
            timestampMs = daysAgoMs(1),
            sourceName = "ScholarDesk Digest",
            keyFact = "ACC headed by Prime Minister of India"
        ),
        DailyNewsItem(
            id = "dn_d4",
            titleEn = "Year-End Grandmaster Chess & Athletics Circuit: Indian Youth Shine",
            titleHi = "वर्षांत ग्रैंडमास्टर शतरंज व एथलेटिक्स सर्किट: भारतीय युवाओं का शानदार प्रदर्शन",
            summaryEn = "Indian teen chess players and junior track athletes finished top-3 in international year-end circuits, boosting preparations toward the 2028/2030 multisport calendar.",
            summaryHi = "भारतीय युवा शतरंज खिलाड़ियों और जूनियर ट्रैक एथलीटों ने अंतर्राष्ट्रीय वर्षांत प्रतियोगिताओं में शीर्ष-3 स्थान हासिल किया।",
            category = NewsCategory.SPORTS,
            dateLabel = "30 Dec 2026",
            ageDaysHint = 1,
            timestampMs = daysAgoMs(1),
            sourceName = "ScholarDesk Digest",
            keyFact = "Focus: 2030 Commonwealth Games (Ahmedabad host)"
        ),
        DailyNewsItem(
            id = "dn_d5",
            titleEn = "VB-G RAM G Rural Livelihood & Employment Guarantee Implementation Review",
            titleHi = "वीबी-जी राम जी ग्रामीण आजीविका एवं रोजगार गारंटी योजना की कार्यान्वयन समीक्षा",
            summaryEn = "States including Rajasthan reviewed digital attendance, DBT wage timelines, and asset geotagging benchmarks linking MGNREGA transition milestones.",
            summaryHi = "राजस्थान सहित राज्यों ने मनरेगा संक्रमण मानकों से जुड़ती डिजिटल उपस्थिति, DBT मजदूरी समय-सीमा और एसेट जियोटैगिंग की समीक्षा की।",
            category = NewsCategory.SCHEMES,
            dateLabel = "31 Dec 2026",
            ageDaysHint = 0,
            timestampMs = daysAgoMs(0),
            sourceName = "ScholarDesk Digest",
            keyFact = "Key RSSB CET Grad 2026 Syllabus topic"
        ),

        // --- WEEKLY (ageDaysHint 2..6) ---
        DailyNewsItem(
            id = "dn_w1",
            titleEn = "Sangeet Natak Akademi Honours & Performing Arts Fellowship Spotlight",
            titleHi = "संगीत नाटक अकादमी सम्मान एवं प्रदर्शन कला फेलोशिप विशेष",
            summaryEn = "Classical vocalists, dancers, and folk artists—including Rajasthan's Kalbeliya and Mand traditions—highlighted in the national awards roll.",
            summaryHi = "शास्त्रीय गायक, नर्तक और राजस्थान की कालबेलिया व मांड परंपरा सहित लोक कलाकार राष्ट्रीय सम्मान सूची में शामिल।",
            category = NewsCategory.AWARDS,
            dateLabel = "27 Dec 2026",
            ageDaysHint = 4,
            timestampMs = daysAgoMs(4),
            sourceName = "ScholarDesk Digest",
            keyFact = "Akademi Ratna = Highest fellowship"
        ),
        DailyNewsItem(
            id = "dn_w2",
            titleEn = "PM-KISAN & Agri-Drone Women Livelihood Subsidy Expanded",
            titleHi = "पीएम-किसान व कृषि-ड्रोन महिला आजीविका सब्सिडी का विस्तार",
            summaryEn = "Enhanced state-level matching subsidies target Self-Help Group (SHG) drone pilots to improve precision spraying and rural income.",
            summaryHi = "बढ़ी हुई राज्य स्तरीय सब्सिडी स्वयं सहायता समूह (SHG) की महिला ड्रोन पायलटों और सटीक कृषि को बढ़ावा देगी।",
            category = NewsCategory.SCHEMES,
            dateLabel = "26 Dec 2026",
            ageDaysHint = 5,
            timestampMs = daysAgoMs(5),
            sourceName = "ScholarDesk Digest",
            keyFact = "SHG target: Lakhpati Didi mission"
        ),
        DailyNewsItem(
            id = "dn_w3",
            titleEn = "RBI Central Board & Financial Regulator Leadership Updates",
            titleHi = "आरबीआई केंद्रीय बोर्ड एवं वित्तीय नियामक नेतृत्व अद्यतन",
            summaryEn = "Part-time non-official directors and executive leadership teams oversee foreign exchange, fintech resilience, and cooperative bank licensing via PRAVAAH portal.",
            summaryHi = "गैर-आधिकारिक निदेशक और कार्यकारी नेतृत्व विदेशी मुद्रा, फिनटेक सुरक्षा और प्रवाह (PRAVAAH) पोर्टल से लाइसेंसिंग की निगरानी करते हैं।",
            category = NewsCategory.POSTINGS,
            dateLabel = "25 Dec 2026",
            ageDaysHint = 6,
            timestampMs = daysAgoMs(6),
            sourceName = "ScholarDesk Digest",
            keyFact = "RBI Act 1934 • Section 8(1)(c) board terms"
        ),
        DailyNewsItem(
            id = "dn_w4",
            titleEn = "Good Governance Day (25 Dec) & National Consumer Day (24 Dec) Observances",
            titleHi = "सुशासन दिवस (25 दिसंबर) एवं राष्ट्रीय उपभोक्ता दिवस (24 दिसंबर) का आयोजन",
            summaryEn = "Digital grievance redressal (CPGRAMS 21-day target) and Consumer Protection Act 2019 awareness campaigns conducted nationwide.",
            summaryHi = "देशभर में डिजिटल शिकायत निवारण (CPGRAMS 21-दिन लक्ष्य) और उपभोक्ता संरक्षण अधिनियम 2019 के जागरूकता अभियान चलाए गए।",
            category = NewsCategory.NATIONAL,
            dateLabel = "25 Dec 2026",
            ageDaysHint = 6,
            timestampMs = daysAgoMs(6),
            sourceName = "ScholarDesk Digest",
            keyFact = "25 Dec: Atal Bihari Vajpayee birth anniversary"
        ),
        DailyNewsItem(
            id = "dn_w5",
            titleEn = "Indian Hockey & Badminton Domestic Rankings Released for 2027 Season",
            titleHi = "2027 सत्र के लिए भारतीय हॉकी व बैडमिंटन घरेलू रैंकिंग जारी",
            summaryEn = "Junior and senior squad selections finalized alongside Khelo India talent scouting camps for ages 5–15.",
            summaryHi = "5–15 वर्ष के खिलाड़ियों के लिए खेलो इंडिया प्रतिभा खोज शिविरों के साथ जूनियर व सीनियर टीमों का चयन अंतिम रूप में पहुँचा।",
            category = NewsCategory.SPORTS,
            dateLabel = "28 Dec 2026",
            ageDaysHint = 3,
            timestampMs = daysAgoMs(3),
            sourceName = "ScholarDesk Digest",
            keyFact = "National Youth Talent Hunt (5–15 yrs)"
        ),

        // --- MONTHLY (ageDaysHint 8..30) ---
        DailyNewsItem(
            id = "dn_m1",
            titleEn = "CCPI 2027 Climate Index & COP31 Global Renewable Energy Pledges",
            titleHi = "CCPI 2027 जलवायु सूचकांक एवं COP31 वैश्विक नवीकरणीय ऊर्जा संकल्प",
            summaryEn = "India crossed 300+ GW non-fossil power capacity while retaining strong performance in per-capita emissions and renewable rollout categories.",
            summaryHi = "भारत ने 300+ GW गैर-जीवाश्म बिजली क्षमता पार की और प्रति व्यक्ति उत्सर्जन व नवीकरणीय ऊर्जा विस्तार में मजबूत प्रदर्शन किया।",
            category = NewsCategory.NATIONAL,
            dateLabel = "18 Dec 2026",
            ageDaysHint = 13,
            timestampMs = daysAgoMs(13),
            sourceName = "ScholarDesk Digest",
            keyFact = "500 GW non-fossil target by 2030"
        ),
        DailyNewsItem(
            id = "dn_m2",
            titleEn = "GOBARdhan Circular Bioenergy & Samudra Manthan Deep-Sea Outlays",
            titleHi = "गोबरधन सर्कुलर बायोएनर्जी एवं समुद्र मंथन डीप-सी मिशन आवंटन",
            summaryEn = "Cabinet cleared ₹23,731 crore GOBARdhan CBG expansion and ₹84,084 crore Samudra Manthan offshore exploration to cut import dependence.",
            summaryHi = "आयात निर्भरता घटाने के लिए ₹23,731 करोड़ की गोबरधन CBG योजना और ₹84,084 करोड़ का समुद्र मंथन ऑफशोर अन्वेषण स्वीकृत।",
            category = NewsCategory.SCHEMES,
            dateLabel = "12 Dec 2026",
            ageDaysHint = 19,
            timestampMs = daysAgoMs(19),
            sourceName = "ScholarDesk Digest",
            keyFact = "CBG capped price: ₹2,110 / MMBTU"
        ),
        DailyNewsItem(
            id = "dn_m3",
            titleEn = "Sarala Puraskar, Dirac Medal & COSPAR Vikram Sarabhai Science Prizes",
            titleHi = "सरला पुरस्कार, डिराक मेडल एवं COSPAR विक्रम साराभाई विज्ञान पुरस्कार",
            summaryEn = "Major literary and scientific honours spotlighted Indian astrophysics (Dr. Annapurni Subramaniam), theoretical physics (Deepak Dhar), and Odia poetry.",
            summaryHi = "भारतीय खगोल भौतिकी (डॉ. अन्नपूर्णी सुब्रमण्यम), सैद्धांतिक भौतिकी (दीपक धर) और ओड़िया साहित्य में प्रमुख सम्मान घोषित।",
            category = NewsCategory.AWARDS,
            dateLabel = "10 Dec 2026",
            ageDaysHint = 21,
            timestampMs = daysAgoMs(21),
            sourceName = "ScholarDesk Digest",
            keyFact = "COSPAR Medal: 1st Indian woman scientist"
        ),
        DailyNewsItem(
            id = "dn_m4",
            titleEn = "Major Corporate & Regulatory Appointments: Aviation, Payments Bank & NITI Aayog",
            titleHi = "प्रमुख कॉर्पोरेट व नियामक नियुक्तियाँ: विमानन, पेमेंट्स बैंक एवं नीति आयोग",
            summaryEn = "Key leadership transitions across IndiGo, Air India, Airtel Payments Bank, NITI Aayog CEO, and High Court Chief Justice collegium recommendations.",
            summaryHi = "इंडिगो, एयर इंडिया, एयरटेल पेमेंट्स बैंक, नीति आयोग सीईओ और उच्च न्यायालय मुख्य न्यायाधीशों की कॉलेजियम सिफारिशें।",
            category = NewsCategory.POSTINGS,
            dateLabel = "08 Dec 2026",
            ageDaysHint = 23,
            timestampMs = daysAgoMs(23),
            sourceName = "ScholarDesk Digest",
            keyFact = "Check Static GK table for updated names"
        ),
        DailyNewsItem(
            id = "dn_m5",
            titleEn = "Rajasthan School Modernisation (₹12,500 Cr) & Health Mission Rollout",
            titleHi = "राजस्थान स्कूल आधुनिकीकरण (₹12,500 करोड़) एवं स्वास्थ्य मिशन विस्तार",
            summaryEn = "Statewide roadmap covers new buildings, classrooms, toilets, and drinking-water facilities across all 41 districts of Rajasthan.",
            summaryHi = "राजस्थान के सभी 41 जिलों में नए भवन, कक्षाएँ, शौचालय और पेयजल सुविधाएँ विकसित करने का व्यापक रोडमैप।",
            category = NewsCategory.SCHEMES,
            dateLabel = "05 Dec 2026",
            ageDaysHint = 26,
            timestampMs = daysAgoMs(26),
            sourceName = "ScholarDesk Digest",
            keyFact = "41 districts covered • 83,783 classrooms"
        ),
        DailyNewsItem(
            id = "dn_m6",
            titleEn = "Commonwealth Games 2026 Recap: India 4th With 39 Medals (13G, 17S, 9B)",
            titleHi = "राष्ट्रमंडल खेल 2026 समीक्षा: भारत 39 पदकों (13 स्वर्ण, 17 रजत, 9 कांस्य) के साथ चौथे स्थान पर",
            summaryEn = "Boxing led India's tally (10 medals, 7 gold), Mirabai Chanu won her 3rd straight CWG gold, and Ahmedabad received the 2030 centenary Games flag.",
            summaryHi = "मुक्केबाजी शीर्ष पर (10 पदक, 7 स्वर्ण), मीराबाई चानू का लगातार तीसरा स्वर्ण और अहमदाबाद को 2030 खेलों की मेजबानी का ध्वज मिला।",
            category = NewsCategory.SPORTS,
            dateLabel = "03 Dec 2026",
            ageDaysHint = 28,
            timestampMs = daysAgoMs(28),
            sourceName = "ScholarDesk Digest",
            keyFact = "India matched Scotland (39) — ahead on silvers"
        )
    )
}
