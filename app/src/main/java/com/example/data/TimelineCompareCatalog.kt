package com.example.data

data class CompareEntry(
    val id: String,
    val category: String, // Schemes, Postings, Laws, Sports, Economy
    val topicEn: String,
    val topicHi: String,
    val oldLabel: String,
    val oldDetail: String,
    val newLabel: String,
    val newDetail: String,
    val examTip: String
)

data class TimelineEvent(
    val dateLabel: String,
    val category: String,
    val titleEn: String,
    val titleHi: String,
    val keyNumber: String
)

object TimelineCompareCatalog {
    val comparisons: List<CompareEntry> = listOf(
        CompareEntry(
            "cmp_1", "Schemes",
            "Rural Employment Guarantee Transition", "ग्रामीण रोजगार गारंटी संक्रमण",
            "MGNREGA (2005)", "100 days guaranteed wage employment; rural manual labour focus; demand-driven.",
            "VB-G RAM G (2026 Syllabus Focus)", "Viksit Bharat Guarantee for Rozgar & Aajeevika Mission (Gramin) — livelihood convergence, digital attendance, DBT asset tagging.",
            "High-probability RSSB CET Graduation 2026 direct question."
        ),
        CompareEntry(
            "cmp_2", "Laws",
            "Digital Banking Evidence Law", "बैंकिंग साक्ष्य कानून",
            "Bankers' Books Evidence Act, 1891", "Paper-era ledgers and certified physical copies.",
            "Bankers' Books Evidence Bill, 2026", "Technology-neutral legal recognition for cloud, digital, UPI & DR electronic bank records.",
            "Cleared Parliament August 2026; protects bank staff from unnecessary summons."
        ),
        CompareEntry(
            "cmp_3", "Laws",
            "Supreme Court Judge Strength", "उच्चतम न्यायालय न्यायाधीश संख्या",
            "34 Judges (incl. CJI)", "Previous cap amended in 2019.",
            "38 Judges (incl. CJI)", "SC (Number of Judges) Amendment Bill, 2026 passed by Lok Sabha to clear case backlog.",
            "Verify final enactment note in Monthly Capsule."
        ),
        CompareEntry(
            "cmp_4", "Geography / Polity",
            "State Renaming (Article 3)", "राज्य नाम परिवर्तन (अनुच्छेद 3)",
            "Kerala", "Original English entry in First Schedule.",
            "Keralam", "Kerala (Alteration of Name) Act, 2026 — effective 25 August 2026 after Presidential assent.",
            "Changes First Schedule entry under Article 3."
        ),
        CompareEntry(
            "cmp_5", "Postings",
            "RBI Central Board & Aviation CEOs", "प्रमुख नियुक्तियाँ (पुराने बनाम नए)",
            "Earlier Heads", "IndiGo: Pieter Elbers | Air India: Campbell Wilson | Airtel PB: Sunil Mittal",
            "New Leadership (2026)", "IndiGo: Willie Walsh | Air India: Tewolde Gebremariam | Airtel PB: Shabnam Sinha | NITI CEO: Anurag Jain",
            "Also note RBI Board expanded from 11 to 14 directors."
        ),
        CompareEntry(
            "cmp_6", "Sports",
            "Commonwealth Games India Performance", "राष्ट्रमंडल खेल भारत प्रदर्शन",
            "Birmingham 2022", "61 medals (with wrestling, shooting, hockey, badminton included).",
            "Glasgow 2026", "39 medals (13G, 17S, 9B — 4th rank) despite several core events dropped; Ahmedabad hosts 2030!",
            "Boxing topped 2026 medal tally (10 medals, 7 gold)."
        ),
        CompareEntry(
            "cmp_7", "Economy",
            "Pension Scheme Choice for Govt Staff", "पेंशन योजना तुलना",
            "NPS (Market-linked)", "Contribution-based pension dependent on annuity returns.",
            "UPS (from 1 Apr 2025)", "Assured 50% of avg basic pay (25 yrs service); min ₹10,000/month (10 yrs service).",
            "1.18+ lakh Central Govt staff opted by mid-2026."
        ),
        CompareEntry(
            "cmp_8", "Environment",
            "India's Non-Fossil Power Capacity", "भारत की गैर-जीवाश्म ऊर्जा क्षमता",
            "Baseline 2015–2020", "Rapid solar/wind buildup under Paris NDCs.",
            "July 2026 Milestone", "Crossed 300.50 GW (54.18% of 548.86 GW total); Solar leads at 164.59 GW.",
            "2030 target: 500 GW non-fossil; 2047 nuclear target: 100 GW."
        )
    )

    val timeline: List<TimelineEvent> = listOf(
        TimelineEvent("31 Dec 2026", "Schemes", "RBI Digital Lending & UPI Mule-Account Framework", "आरबीआई डिजिटल ऋण एवं म्यूल खाता दिशा-निर्देश", "KFS Mandatory"),
        TimelineEvent("25 Dec 2026", "Governance", "Good Governance Day & CPGRAMS Review", "सुशासन दिवस एवं जन-शिकायत निवारण समीक्षा", "21-day SLA"),
        TimelineEvent("18 Dec 2026", "Environment", "CCPI 2027 Index & Renewable Push", "CCPI 2027 जलवायु प्रदर्शन सूचकांक", "300+ GW"),
        TimelineEvent("25 Aug 2026", "Banking", "UPI Completes 10 Years & Keralam Name Change", "UPI के 10 वर्ष एवं केरलम नाम लागू", "2,366 Cr txns/mo"),
        TimelineEvent("26 Aug 2026", "Schemes", "e-Shram Completes 5 Years", "ई-श्रम पोर्टल के 5 वर्ष पूर्ण", "31.89 Cr workers"),
        TimelineEvent("19 Aug 2026", "Finance", "PM Jan Dhan Yojana Completes 12 Years", "प्रधानमंत्री जन धन योजना के 12 वर्ष", "59.09 Cr a/c"),
        TimelineEvent("15 Aug 2026", "National", "80th Independence Day & 150 Yrs of Vande Mataram", "80वाँ स्वतंत्रता दिवस — सप्तधारा", "100 GW Nuclear"),
        TimelineEvent("03 Aug 2026", "Environment", "Glaw Lake (Arunachal) — India's 101st Ramsar Site", "ग्लाव झील भारत की 101वीं रामसर साइट", "101st Site"),
        TimelineEvent("Jul–Aug 2026", "Sports", "Commonwealth Games 2026 Glasgow", "राष्ट्रमंडल खेल 2026 ग्लासगो", "India: 39 Medals")
    )
}
