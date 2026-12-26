package com.example.data

enum class OneLinerPeriod(val label: String) {
    DAILY("Daily"),
    WEEKLY("Weekly"),
    MONTHLY("Monthly")
}

data class CurrentAffairsOneLiner(
    val id: String,
    val period: OneLinerPeriod,
    val monthKey: String, // e.g., "December 2026"
    val dateLabel: String,
    val category: String,
    val question: String,
    val answer: String,
    val hindiHint: String = ""
)

object CurrentAffairsOneLinerCatalog {
    val months = listOf("December 2026", "November 2026", "October 2026")

    val items: List<CurrentAffairsOneLiner> = listOf(
        // --- DAILY ---
        CurrentAffairsOneLiner(
            "ol_d1", OneLinerPeriod.DAILY, "December 2026", "25 Dec 2026", "Polity & Days",
            "Good Governance Day (सुशासन दिवस) is observed every year in India on 25 December to mark whose birth anniversary?",
            "Former Prime Minister Atal Bihari Vajpayee.",
            "पूर्व प्रधानमंत्री अटल बिहारी वाजपेयी की जयंती पर।"
        ),
        CurrentAffairsOneLiner(
            "ol_d2", OneLinerPeriod.DAILY, "December 2026", "24 Dec 2026", "Consumer & Laws",
            "National Consumer Rights Day is celebrated on 24 December commemorating the enactment of which Act?",
            "Consumer Protection Act, 1986 (replaced by Consumer Protection Act, 2019).",
            "उपभोक्ता संरक्षण अधिनियम, 1986।"
        ),
        CurrentAffairsOneLiner(
            "ol_d3", OneLinerPeriod.DAILY, "December 2026", "23 Dec 2026", "Agriculture",
            "Kisan Diwas (National Farmers' Day) is observed on 23 December in honour of which leader?",
            "Chaudhary Charan Singh (5th Prime Minister of India).",
            "चौधरी चरण सिंह की जयंती पर।"
        ),
        CurrentAffairsOneLiner(
            "ol_d4", OneLinerPeriod.DAILY, "December 2026", "22 Dec 2026", "Science & Maths",
            "National Mathematics Day is celebrated on 22 December to honour which legendary Indian mathematician?",
            "Srinivasa Ramanujan.",
            "श्रीनिवास रामानुजन।"
        ),
        CurrentAffairsOneLiner(
            "ol_d5", OneLinerPeriod.DAILY, "December 2026", "21 Dec 2026", "Rajasthan & Energy",
            "Which state leads India in installed grid-connected solar power capacity anchored by Bhadla, Fatehgarh & Nokh parks?",
            "Rajasthan (RSSB & RPSC recurring energy fact).",
            "राजस्थान सौर ऊर्जा क्षमता में शीर्ष पर है।"
        ),
        CurrentAffairsOneLiner(
            "ol_d6", OneLinerPeriod.DAILY, "December 2026", "20 Dec 2026", "Railways",
            "Which indigenous Automatic Train Protection (ATP) system prevents head-on collisions on Indian Railways?",
            "Kavach (developed by RDSO).",
            "कवच स्वचालित ट्रेन सुरक्षा प्रणाली।"
        ),
        CurrentAffairsOneLiner(
            "ol_d7", OneLinerPeriod.DAILY, "December 2026", "19 Dec 2026", "History & Days",
            "Goa Liberation Day is celebrated annually on 19 December to mark which 1961 military operation?",
            "Operation Vijay (1961).",
            "ऑपरेशन विजय (1961)।"
        ),
        CurrentAffairsOneLiner(
            "ol_d8", OneLinerPeriod.DAILY, "December 2026", "18 Dec 2026", "Economy & Banking",
            "Which statutory committee sets India's benchmark repo rate targeting CPI inflation of 4% ± 2%?",
            "Monetary Policy Committee (MPC) — 6 members (3 RBI + 3 Govt).",
            "मौद्रिक नीति समिति (MPC)।"
        ),

        // --- WEEKLY ---
        CurrentAffairsOneLiner(
            "ol_w1", OneLinerPeriod.WEEKLY, "December 2026", "Week 4, Dec 2026", "Environment",
            "Which two wetlands of Rajasthan hold Ramsar Site status for international biodiversity conservation?",
            "Keoladeo Ghana National Park (Bharatpur) and Sambhar Lake.",
            "केवलादेव घाना और सांभर झील।"
        ),
        CurrentAffairsOneLiner(
            "ol_w2", OneLinerPeriod.WEEKLY, "December 2026", "Week 4, Dec 2026", "Space & Science",
            "India observes National Space Day on 23 August to celebrate which historic ISRO landing?",
            "Chandrayaan-3 Vikram lander touchdown near the lunar South Pole (2023).",
            "चंद्रयान-3 की चंद्रमा के दक्षिणी ध्रुव पर लैंडिंग।"
        ),
        CurrentAffairsOneLiner(
            "ol_w3", OneLinerPeriod.WEEKLY, "December 2026", "Week 3, Dec 2026", "Defence",
            "Vijay Diwas is commemorated on 16 December each year to remember India's victory in which war?",
            "1971 Liberation War (creation of Bangladesh).",
            "1971 का युद्ध।"
        ),
        CurrentAffairsOneLiner(
            "ol_w4", OneLinerPeriod.WEEKLY, "December 2026", "Week 3, Dec 2026", "Energy & Climate",
            "National Energy Conservation Day is celebrated on which date in December by BEE?",
            "14 December.",
            "14 दिसंबर।"
        ),
        CurrentAffairsOneLiner(
            "ol_w5", OneLinerPeriod.WEEKLY, "December 2026", "Week 2, Dec 2026", "Human Rights",
            "International Human Rights Day (10 December) marks the adoption of UDHR in which year?",
            "1948 (United Nations General Assembly, Paris).",
            "1948 में मानवाधिकार घोषणा पत्र।"
        ),
        CurrentAffairsOneLiner(
            "ol_w6", OneLinerPeriod.WEEKLY, "December 2026", "Week 2, Dec 2026", "Rajasthan Polity",
            "Which was notified as Rajasthan's 5th Tiger Reserve after Ramgarh Vishdhari (4th)?",
            "Dholpur–Karauli Tiger Reserve.",
            "धौलपुर–करौली टाइगर रिजर्व।"
        ),
        CurrentAffairsOneLiner(
            "ol_w7", OneLinerPeriod.WEEKLY, "December 2026", "Week 1, Dec 2026", "Defence & Navy",
            "Indian Navy Day is observed on 4 December to recall which iconic 1971 operation on Karachi harbour?",
            "Operation Trident (1971).",
            "ऑपरेशन ट्राइडेंट (1971)।"
        ),
        CurrentAffairsOneLiner(
            "ol_w8", OneLinerPeriod.WEEKLY, "December 2026", "Week 1, Dec 2026", "Environment",
            "World Soil Day is marked on 5 December under which UN agency's flagship awareness programme?",
            "Food and Agriculture Organization (FAO, HQ Rome).",
            "खाद्य एवं कृषि संगठन (FAO)।"
        ),

        // --- MONTHLY: DECEMBER 2026 ---
        CurrentAffairsOneLiner(
            "ol_m_dec1", OneLinerPeriod.MONTHLY, "December 2026", "Dec 2026", "Constitution",
            "Which three new criminal laws replaced IPC, CrPC, and Indian Evidence Act across India?",
            "Bharatiya Nyaya Sanhita (BNS), BNSS, and Bharatiya Sakshya Adhiniyam (BSA).",
            "BNS, BNSS और BSA।"
        ),
        CurrentAffairsOneLiner(
            "ol_m_dec2", OneLinerPeriod.MONTHLY, "December 2026", "Dec 2026", "Rajasthan GI",
            "Which traditional hand-crafted gold-on-glass art of Pratapgarh holds a Rajasthan GI tag?",
            "Thewa Art (alongside Jaipur Blue Pottery, Kota Doria & Sojat Mehendi).",
            "थेवा कला (प्रतापगढ़)।"
        ),
        CurrentAffairsOneLiner(
            "ol_m_dec3", OneLinerPeriod.MONTHLY, "December 2026", "Dec 2026", "Railways",
            "Which production unit in Chennai manufactures India's Vande Bharat Express trainsets?",
            "Integral Coach Factory (ICF), Perambur.",
            "इंटीग्रल कोच फैक्ट्री (ICF), चेन्नई।"
        ),
        CurrentAffairsOneLiner(
            "ol_m_dec4", OneLinerPeriod.MONTHLY, "December 2026", "Dec 2026", "Digital India",
            "Which free national MOOC portal provides school-to-university online courses under Ministry of Education?",
            "SWAYAM (Study Webs of Active-Learning for Young Aspiring Minds).",
            "स्वयं (SWAYAM) पोर्टल।"
        ),
        CurrentAffairsOneLiner(
            "ol_m_dec5", OneLinerPeriod.MONTHLY, "December 2026", "Dec 2026", "Cyber Security",
            "Which Indian legislation grants legal recognition to digital signatures and penalizes identity theft?",
            "Information Technology (IT) Act, 2000 (amended 2008).",
            "सूचना प्रौद्योगिकी अधिनियम, 2000।"
        ),
        CurrentAffairsOneLiner(
            "ol_m_dec6", OneLinerPeriod.MONTHLY, "December 2026", "Dec 2026", "World Affairs",
            "Where is the permanent seat of the International Court of Justice (ICJ)?",
            "Peace Palace, The Hague (Netherlands).",
            "हेग (नीदरलैंड)।"
        ),
        CurrentAffairsOneLiner(
            "ol_m_dec7", OneLinerPeriod.MONTHLY, "December 2026", "Dec 2026", "Awards",
            "Which Nobel Prize category is presented in Oslo, Norway rather than Stockholm, Sweden?",
            "Nobel Peace Prize.",
            "नोबेल शांति पुरस्कार (ओस्लो)।"
        ),
        CurrentAffairsOneLiner(
            "ol_m_dec8", OneLinerPeriod.MONTHLY, "December 2026", "Dec 2026", "Economy",
            "What is the formula for Primary Deficit used in the Union & State Budgets?",
            "Primary Deficit = Fiscal Deficit − Interest Payments.",
            "प्राथमिक घाटा = राजकोषीय घाटा − ब्याज भुगतान।"
        ),

        // --- MONTHLY: NOVEMBER 2026 ---
        CurrentAffairsOneLiner(
            "ol_m_nov1", OneLinerPeriod.MONTHLY, "November 2026", "Nov 2026", "Polity",
            "Constitution Day (Samvidhan Diwas) is observed on which date every year?",
            "26 November (adoption of Constitution in 1949).",
            "26 नवंबर (संविधान अंगीकरण 1949)।"
        ),
        CurrentAffairsOneLiner(
            "ol_m_nov2", OneLinerPeriod.MONTHLY, "November 2026", "Nov 2026", "Dairy & Agri",
            "National Milk Day (26 November) celebrates the birth anniversary of which pioneer?",
            "Dr. Verghese Kurien ('Father of the White Revolution').",
            "डॉ. वर्गीज कुरियन।"
        ),
        CurrentAffairsOneLiner(
            "ol_m_nov3", OneLinerPeriod.MONTHLY, "November 2026", "Nov 2026", "Rajasthan Fairs",
            "On which lunar day is the world-famous Pushkar Camel & Cultural Fair held in Ajmer?",
            "Kartik Purnima.",
            "कार्तिक पूर्णिमा।"
        ),
        CurrentAffairsOneLiner(
            "ol_m_nov4", OneLinerPeriod.MONTHLY, "November 2026", "Nov 2026", "History",
            "When did Rajasthan complete its 7-stage political integration into the modern state?",
            "1 November 1956 (first Governor: Gurmukh Nihal Singh).",
            "1 नवंबर 1956।"
        ),
        CurrentAffairsOneLiner(
            "ol_m_nov5", OneLinerPeriod.MONTHLY, "November 2026", "Nov 2026", "Science",
            "World Science Day for Peace and Development is observed annually on which date?",
            "10 November.",
            "10 नवंबर।"
        ),
        CurrentAffairsOneLiner(
            "ol_m_nov6", OneLinerPeriod.MONTHLY, "November 2026", "Nov 2026", "Education",
            "National Education Day (11 November) honours which first Education Minister of India?",
            "Maulana Abul Kalam Azad.",
            "मौलाना अबुल कलाम आज़ाद।"
        ),

        // --- MONTHLY: OCTOBER 2026 ---
        CurrentAffairsOneLiner(
            "ol_m_oct1", OneLinerPeriod.MONTHLY, "October 2026", "Oct 2026", "Panchayati Raj",
            "India's first three-tier Panchayati Raj system started on 2 October 1959 in which Rajasthan district?",
            "Nagaur (Bagdari village).",
            "नागौर (बगदरी गांव)।"
        ),
        CurrentAffairsOneLiner(
            "ol_m_oct2", OneLinerPeriod.MONTHLY, "October 2026", "Oct 2026", "Defence",
            "Indian Air Force Day is celebrated every year on which date in October?",
            "8 October (founded 1932).",
            "8 अक्टूबर।"
        ),
        CurrentAffairsOneLiner(
            "ol_m_oct3", OneLinerPeriod.MONTHLY, "October 2026", "Oct 2026", "National Unity",
            "Rashtriya Ekta Diwas (31 October) marks the birth anniversary of which statesman?",
            "Sardar Vallabhbhai Patel.",
            "सरदार वल्लभभाई पटेल।"
        ),
        CurrentAffairsOneLiner(
            "ol_m_oct4", OneLinerPeriod.MONTHLY, "October 2026", "Oct 2026", "United Nations",
            "United Nations Day is celebrated worldwide on 24 October commemorating the UN Charter of which year?",
            "1945.",
            "1945।"
        ),
        CurrentAffairsOneLiner(
            "ol_m_oct5", OneLinerPeriod.MONTHLY, "October 2026", "Oct 2026", "Space & Tech",
            "Which mission is India's first dedicated solar observatory placed at Lagrange Point L1?",
            "Aditya-L1 (ISRO).",
            "आदित्य-L1।"
        ),
        CurrentAffairsOneLiner(
            "ol_m_oct6", OneLinerPeriod.MONTHLY, "October 2026", "Oct 2026", "Economy",
            "What is the Priority Sector Lending (PSL) target for domestic commercial banks in India?",
            "40% of Adjusted Net Bank Credit (ANBC) — 18% agriculture.",
            "ANBC का 40%।"
        )
    )

    fun forPeriod(period: OneLinerPeriod, monthFilter: String? = null): List<CurrentAffairsOneLiner> {
        return items.filter { item ->
            val periodMatch = when (period) {
                OneLinerPeriod.DAILY -> item.period == OneLinerPeriod.DAILY
                OneLinerPeriod.WEEKLY -> item.period == OneLinerPeriod.WEEKLY
                OneLinerPeriod.MONTHLY -> true // Monthly compilation includes all month Q&As for full PDF download!
            }
            val monthMatch = monthFilter == null || monthFilter == "All" || item.monthKey == monthFilter
            periodMatch && monthMatch
        }
    }
}
