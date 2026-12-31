package com.example.data

/**
 * Arranges Current Affairs & Static Study Material in the exact 16-section
 * Monthly Review PDF structure (Cover Highlights -> Table of Contents ->
 * Section Banner Bars -> Bordered Tables -> Static Takeaways), strictly
 * bilingual (English + हिंदी) with clean ScholarDesk branding.
 */
data class CoverHighlight(
    val number: Int,
    val titleEn: String,
    val titleHi: String,
    val targetSectionId: String
)

data class CapsuleTable(
    val captionEn: String,
    val captionHi: String,
    val headers: List<String>,
    val rows: List<List<String>>
)

data class CapsuleBullet(
    val headingEn: String,
    val headingHi: String,
    val bodyEn: String,
    val bodyHi: String
)

data class MonthlyCapsuleSection(
    val id: String,
    val index: Int,
    val pageRef: Int,
    val titleEn: String,
    val titleHi: String,
    val subBannerEn: String = "",
    val subBannerHi: String = "",
    val bullets: List<CapsuleBullet> = emptyList(),
    val tables: List<CapsuleTable> = emptyList()
)

object MonthlyCapsuleCatalog {

    const val ISSUE_TITLE_EN = "Current Affairs Monthly Capsule"
    const val ISSUE_TITLE_HI = "समसामयिक घटनाक्रम मासिक कैप्सूल (संपूर्ण सार)"
    const val ISSUE_MONTH = "August 2026 • Reference Digest"

    val coverHighlights: List<CoverHighlight> = listOf(
        CoverHighlight(1, "Commonwealth Games 2026 Medal Tally", "राष्ट्रमंडल खेल 2026 पदक तालिका", "sec_top_ca"),
        CoverHighlight(2, "Women Leaders List 2026 Highlights", "प्रमुख महिला नेतृत्व सूची 2026", "sec_top_ca"),
        CoverHighlight(3, "80th Independence Day & Viksit Bharat 2047", "80वाँ स्वतंत्रता दिवस एवं विकसित भारत 2047", "sec_top_ca"),
        CoverHighlight(4, "Sangeet Natak Akademi Awards 2024–25", "संगीत नाटक अकादमी पुरस्कार 2024–25", "sec_awards"),
        CoverHighlight(5, "Gallantry Medals & Armed Forces Honours", "वीरता पदक एवं रक्षा सम्मान 2026", "sec_awards"),
        CoverHighlight(6, "National Teachers' Awards 2026", "राष्ट्रीय शिक्षक पुरस्कार 2026", "sec_awards"),
        CoverHighlight(7, "UPI Completes 10 Years Milestone", "UPI के 10 वर्ष पूर्ण", "sec_banking"),
        CoverHighlight(8, "e-Shram Portal Completes 5 Years", "ई-श्रम पोर्टल के 5 वर्ष पूर्ण", "sec_schemes"),
        CoverHighlight(9, "PM Jan Dhan Yojana Completes 12 Years", "पीएम जन धन योजना के 12 वर्ष पूर्ण", "sec_schemes")
    )

    val sections: List<MonthlyCapsuleSection> = listOf(
        // 1. Most Important Current Affairs
        MonthlyCapsuleSection(
            id = "sec_top_ca", index = 1, pageRef = 3,
            titleEn = "Most Important Current Affairs of the Month",
            titleHi = "माह की सबसे महत्वपूर्ण समसामयिक घटनाएँ",
            subBannerEn = "Key Milestones, Medal Tallies & National Address",
            subBannerHi = "प्रमुख उपलब्धियाँ, पदक तालिका एवं स्वतंत्रता दिवस उद्बोधन",
            bullets = listOf(
                CapsuleBullet(
                    "Independence Day 2026 — Saptadhara & Viksit Bharat 2047",
                    "स्वतंत्रता दिवस 2026 — सप्तधारा एवं विकसित भारत 2047",
                    "80th Independence Day marked 150 years of Vande Mataram. Key pillars highlighted: Saptadhara (7 streams: Manufacturing, Farming, Tech & Innovation, Gati Shakti, Raksha Shakti, Green/Blue Economy, Soft Power), 100 GW nuclear energy goal by 2047, 1 crore youth AI training, and ₹85,000 cr Samudra Manthan deep-sea mission.",
                    "80वें स्वतंत्रता दिवस पर वंदे मातरम् के 150 वर्ष पूरे हुए। मुख्य लक्ष्य: सप्तधारा (7 विकास धाराएँ), 2047 तक 100 GW परमाणु ऊर्जा, 1 करोड़ युवाओं को AI प्रशिक्षण तथा ₹85,000 करोड़ समुद्र मंथन गहन-सागर मिशन।"
                ),
                CapsuleBullet(
                    "Digital Financial Inclusion Trio",
                    "डिजिटल वित्तीय समावेशन के तीन स्तंभ",
                    "UPI crossed 10 years (launched 25 Aug 2016 by NPCI under RBI; operating in 11 countries, ~84% of India's digital payments). e-Shram completed 5 years (26 Aug 2021, 12-digit UAN). PMJDY completed 12 years (28 Aug 2014, 59.09 cr accounts, ₹3.17 lakh cr deposits).",
                    "UPI को 10 वर्ष (25 अगस्त 2016, NPCI द्वारा संचालित, 11 देशों में सक्रिय)। ई-श्रम को 5 वर्ष (26 अगस्त 2021, 12-अंकीय UAN)। पीएम जन धन योजना को 12 वर्ष (28 अगस्त 2014, 59.09 करोड़ खाते)।"
                )
            ),
            tables = listOf(
                CapsuleTable(
                    "India's Medal Tally Breakdown (Reference Table)",
                    "भारत की पदक तालिका (खेल-वार संदर्भ तालिका)",
                    listOf("Sport / खेल", "Gold", "Silver", "Bronze", "Total"),
                    listOf(
                        listOf("Boxing / मुक्केबाजी", "7", "3", "0", "10"),
                        listOf("Athletics / एथलेटिक्स", "0", "5", "5", "10"),
                        listOf("Weightlifting / भारोत्तोलन", "1", "6", "1", "8"),
                        listOf("Para Athletics / पैरा एथलेटिक्स", "3", "2", "1", "6"),
                        listOf("Judo / जूडो", "2", "1", "1", "4"),
                        listOf("Para Powerlifting", "0", "0", "1", "1"),
                        listOf("Total (Rank 4)", "13", "17", "9", "39")
                    )
                ),
                CapsuleTable(
                    "Featured Key Highlights (Top Achievers)",
                    "प्रमुख उपलब्धियाँ (खिलाड़ी व विशेष रिकॉर्ड)",
                    listOf("Category / श्रेणी", "Highlight / मुख्य उपलब्धि"),
                    listOf(
                        listOf("Overall Finish", "4th Place — 39 Medals (13G, 17S, 9B) | कुल 39 पदक"),
                        listOf("Mirabai Chanu", "First Indian woman to win 3 consecutive CWG golds | लगातार 3 स्वर्ण"),
                        listOf("Asmita Dey", "India's first CWG Judo Champion | भारत का पहला जूडो स्वर्ण"),
                        listOf("Gulveer Singh", "First Indian track athlete with 2 medals at one CWG | एक ही खेल में 2 पदक"),
                        listOf("Neeraj Chopra", "Silver in Men's Javelin Throw | पुरुष भाला फेंक में रजत")
                    )
                )
            )
        ),

        // 2. National News
        MonthlyCapsuleSection(
            id = "sec_national", index = 2, pageRef = 21,
            titleEn = "National News",
            titleHi = "राष्ट्रीय समाचार (कैबिनेट मंजूरी एवं राज्य-वार सार)",
            subBannerEn = "Cabinet Approvals • State-wise Highlights • Launches",
            subBannerHi = "केंद्रीय कैबिनेट निर्णय • प्रमुख राज्य अपडेट • नई पहलें",
            bullets = listOf(
                CapsuleBullet(
                    "Cabinet Infrastructure & Energy Approvals",
                    "कैबिनेट अवसंरचना एवं ऊर्जा मंजूरी",
                    "Approved ₹84,084 cr 'Samudra Manthan' National Offshore Exploration Scheme (FY 2030–31), ₹23,731 cr GOBARdhan National Circular Bioenergy Scheme (FY 2026–36), ₹8,970.20 cr Guwahati–Tezpur NH-15 corridor, ₹3,590.73 cr NH-22 Bihar project, and ₹9,450 cr for 4 railway multitracking projects (~410 km).",
                    "₹84,084 करोड़ समुद्र मंथन योजना, ₹23,731 करोड़ गोबरधन सर्कुलर बायोएनर्जी योजना, ₹8,970 करोड़ गुवाहाटी-तेजपुर कॉरिडोर व ₹9,450 करोड़ की 4 रेलवे मल्टीट्रैकिंग परियोजनाओं को मंजूरी।"
                ),
                CapsuleBullet(
                    "Rajasthan & State Highlights",
                    "राजस्थान एवं अन्य राज्यों के मुख्य निर्णय",
                    "Rajasthan: ₹12,500 cr school infrastructure modernisation roadmap across all 41 districts (3,587 buildings, 83,783 classrooms). Arunachal Pradesh: Glaw Lake became India's 101st Ramsar Site (first in state). UP: 140-year-old Parichha Weir (Betwa river, Jhansi) named World Heritage Irrigation Structure.",
                    "राजस्थान: सभी 41 जिलों में ₹12,500 करोड़ स्कूल आधुनिकीकरण रोडमैप। अरुणाचल प्रदेश: ग्लाव झील भारत की 101वीं रामसर साइट बनी। उत्तर प्रदेश: झांसी का परीछा वियर (बेतवा नदी) विश्व धरोहर सिंचाई संरचना घोषित।"
                ),
                CapsuleBullet(
                    "Governance, Health & Digital Launches",
                    "सुशासन, स्वास्थ्य एवं डिजिटल लॉन्च",
                    "India's installed non-fossil power crossed 300.50 GW (>54% capacity). NTA introduced 4-tier question-paper verification. NOTTO launched real-time Organ Transplant Portal. India Post upgraded Dak MITRA & Dak Sewa across 23 languages. Supreme Court strength bill raised judges from 34 to 38.",
                    "भारत की गैर-जीवाश्म विद्युत क्षमता 300.50 GW के पार (>54%)। NTA ने 4-स्तरीय प्रश्नपत्र जांच शुरू की। NOTTO ने रियल-टाइम अंग प्रत्यारोपण पोर्टल लॉन्च किया। डाक सेवा 23 भाषाओं में अपग्रेड।"
                )
            )
        ),

        // 3. Govt Schemes
        MonthlyCapsuleSection(
            id = "sec_schemes", index = 3, pageRef = 38,
            titleEn = "Government Schemes",
            titleHi = "प्रमुख सरकारी योजनाएँ (केंद्र एवं राज्य)",
            subBannerEn = "Central & State Welfare Schemes Matrix",
            subBannerHi = "केंद्र एवं राज्य सरकार की प्रमुख योजनाएँ तालिका",
            tables = listOf(
                CapsuleTable(
                    "Central & State Schemes Summary",
                    "सरकारी योजनाएँ — मंत्रालय/राज्य, वर्ष एवं उद्देश्य",
                    listOf("Scheme / योजना", "Ministry / State", "Year", "Purpose / उद्देश्य"),
                    listOf(
                        listOf("GOBARdhan Bioenergy", "Union Govt", "2026", "₹23,731 cr CBG expansion from agri/organic waste | बायोगैस उत्पादन 10 गुना बढ़ाना"),
                        listOf("Vetri Vaanmagal", "Tamil Nadu", "2026", "Agri-drone training & 50% subsidy for rural women | महिला ड्रोन प्रशिक्षण योजना"),
                        listOf("Nijut Moina / Nijut Babu", "Assam", "2026", "Higher-education support for girls & boys | उच्च शिक्षा छात्रवृत्ति सहायता"),
                        listOf("Delhi Lakshmi Yojana", "Delhi", "2026", "₹2,500/month financial support for eligible women | महिलाओं को मासिक सहायता"),
                        listOf("PM Jan Dhan (PMJDY)", "Union / Finance", "2014", "12 yrs • Zero-balance bank accounts, ₹10k OD, RuPay | वित्तीय समावेशन"),
                        listOf("e-Shram Portal", "Labour & Emp.", "2021", "5 yrs • 12-digit UAN database for unorganised workers | असंगठित श्रमिक डेटाबेस"),
                        listOf("UP Yuva Swarojgar", "Uttar Pradesh", "2018", "Loans up to ₹25L (mfg) / ₹10L (service), 25% margin | स्वरोजगार सहायता")
                    )
                )
            )
        ),

        // 4. International Affairs
        MonthlyCapsuleSection(
            id = "sec_intl", index = 4, pageRef = 39,
            titleEn = "International Affairs",
            titleHi = "अंतर्राष्ट्रीय घटनाक्रम एवं वैश्विक मंच",
            bullets = listOf(
                CapsuleBullet(
                    "BRICS 2026 India Chairship Meetings",
                    "भारत की अध्यक्षता में BRICS 2026 बैठकें",
                    "Lucknow hosted BRICS Heads of National Statistical Offices; Hyderabad hosted the 2nd BRICS Anti-Corruption Working Group; Bhubaneswar hosted 13th BRICS Education Ministers' Meeting; Jaipur adopted the Jaipur Declaration on Tourism; Pune hosted BRICS ICT Track.",
                    "लखनऊ (सांख्यिकी कार्यालय बैठक), हैदराबाद (भ्रष्टाचार-रोधी समूह), भुवनेश्वर (शिक्षा मंत्री बैठक), जयपुर (पर्यटन घोषणापत्र) और पुणे (ICT ट्रैक) में भारत की अध्यक्षता में बैठकें आयोजित।"
                ),
                CapsuleBullet(
                    "Bilateral Relations, Global Renamings & Reports",
                    "द्विपक्षीय संबंध, वैश्विक बदलाव एवं रिपोर्ट",
                    "Republic of Naoero (formerly Nauru) restored indigenous name (code NRO). India–Uzbekistan set $3B bilateral trade goal in 3 years. FAO Food Price Index rose to 131.1 pts. India & Nepal agreed on 3-year UAV border mapping (1,880 km boundary). India sent 10 tonnes relief to flood-hit Nepal.",
                    "नाउरू ने मूल नाम 'रिपब्लिक ऑफ नाओएरो' (NRO) अपनाया। भारत-उज़्बेकिस्तान का $3 बिलियन व्यापार लक्ष्य। FAO खाद्य मूल्य सूचकांक 131.1। भारत-नेपाल 3 वर्ष में ड्रोन सीमा मानचित्रण पर सहमत।"
                )
            )
        ),

        // 5. Banking & Finance
        MonthlyCapsuleSection(
            id = "sec_banking", index = 5, pageRef = 46,
            titleEn = "Banking & Finance News",
            titleHi = "बैंकिंग एवं वित्त समाचार",
            tables = listOf(
                CapsuleTable(
                    "Key RBI, SEBI & Banking Highlights",
                    "RBI, SEBI एवं प्रमुख बैंकिंग निर्णय तालिका",
                    listOf("No.", "Headline / शीर्षक", "Exam Takeaway / मुख्य तथ्य"),
                    listOf(
                        listOf("1", "99.92% Banking Coverage", "6,00,868 of 6,01,328 inhabited villages covered within 5 km | 5 किमी में बैंकिंग सुविधा"),
                        listOf("2", "Unified Pension Scheme (UPS)", "Over 1.18 lakh central employees enrolled; 50% avg basic pay after 25 yrs | सुनिश्चित पेंशन"),
                        listOf("3", "Bankers' Books Evidence Bill", "Replaces 1891 Act; gives legal validity to digital/cloud banking records | डिजिटल रिकॉर्ड मान्य"),
                        listOf("4", "RBI Loan Recovery Rules", "Calls/visits restricted to 8 AM–7 PM; 1 day notice before visit | ऋण वसूली नियम"),
                        listOf("5", "Forex Reserves Record", "Touched record $729.3 billion; covers 11+ months imports | विदेशी मुद्रा भंडार रिकॉर्ड"),
                        listOf("6", "UPI 10-Year Milestone", "741 banks live, ~66 cr txns/day, 11 countries, ₹29.88 lakh cr monthly peak | UPI रिकॉर्ड"),
                        listOf("7", "RRBs All-Time High Profit", "28 RRBs posted ₹10,176 cr net profit in FY26; Gross NPA 5.3% | क्षेत्रीय ग्रामीण बैंक लाभ")
                    )
                )
            )
        ),

        // 6. Economy & Business
        MonthlyCapsuleSection(
            id = "sec_economy", index = 6, pageRef = 50,
            titleEn = "Economy & Business News",
            titleHi = "अर्थव्यवस्था एवं व्यापार समाचार",
            tables = listOf(
                CapsuleTable(
                    "Macro Indicators & Corporate Updates",
                    "प्रमुख आर्थिक संकेतक एवं उद्योग समाचार",
                    listOf("No.", "Topic / विषय", "Key Figure / तथ्य"),
                    listOf(
                        listOf("1", "HSBC Manufacturing PMI", "53.5 in July (above 50 = expansion) | विनिर्माण विस्तार जारी"),
                        listOf("2", "HSBC Services & Composite PMI", "Services 53.3 • Composite 54.3 | सेवा क्षेत्र सुदृढ़"),
                        listOf("3", "Retail Inflation (CPI)", "4.45% (new base year 2024 CPI series) | खुदरा मुद्रास्फीति"),
                        listOf("4", "Industrial Output (IIP)", "6.7% YoY growth (Electricity +8.7%, Mfg +7.3%) | औद्योगिक उत्पादन"),
                        listOf("5", "Ind-Ra FY27 GDP Forecast", "Raised to 6.8% (from 6.7%) | GDP वृद्धि अनुमान"),
                        listOf("6", "DGFT EOR Framework", "Exporter-on-Record model for cross-border e-commerce | ई-कॉमर्स निर्यात नीति"),
                        listOf("7", "Microsoft 4th Cloud Region", "India South Central launched in Hyderabad | हैदराबाद क्लाउड रीजन")
                    )
                )
            )
        ),

        // 7. MoUs & Agreements
        MonthlyCapsuleSection(
            id = "sec_mou", index = 7, pageRef = 54,
            titleEn = "MoUs & Agreements",
            titleHi = "समझौता ज्ञापन (MoU) एवं प्रमुख संधियाँ",
            bullets = listOf(
                CapsuleBullet(
                    "Defence & Aerospace Partnerships",
                    "रक्षा एवं एयरोस्पेस समझौते",
                    "DRDO NSTL transferred Submarine Fired Decoy (SFD) tech to BDL. HAL & France's Safran (SAFHAL) signed Aravalli helicopter engine JV (3,500–4,000 shp) at Tumakuru. India–Japan signed Maritime Security Cooperation MoA. India–Armenia signed defence R&D MoU.",
                    "DRDO-NSTL ने BDL को पनडुब्बी डिकॉय तकनीक हस्तांतरित की। HAL–Safran का अरावली हेलीकॉप्टर इंजन समझौता। भारत-जापान समुद्री सुरक्षा एवं भारत-आर्मेनिया रक्षा समझौते।"
                ),
                CapsuleBullet(
                    "Tech, Space & Trade MoUs",
                    "तकनीक, अंतरिक्ष एवं व्यापार समझौते",
                    "PhonePe & MeitY integrated PulsePro with PM GatiShakti. Skyroot Aerospace signed multi-launch pact with HEX20 (Vikram-1). India–Brazil signed 5G/6G/IoT telecom MoU. India–Mauritius signed 5-year fuel supply pact via IOC. Ministry of Culture partnered Netflix India ('As Seen on Netflix').",
                    "PhonePe–MeitY का PM गतिशक्ति एकीकरण। Skyroot–HEX20 प्रक्षेपण समझौता। भारत-ब्राज़ील टेलीकॉम MoU। भारत-मॉरीशस 5-वर्षीय ईंधन समझौता।"
                )
            )
        ),

        // 8. Appointments & Resignations
        MonthlyCapsuleSection(
            id = "sec_appointments", index = 8, pageRef = 56,
            titleEn = "Appointments & Resignations",
            titleHi = "प्रमुख नियुक्तियाँ एवं त्यागपत्र",
            tables = listOf(
                CapsuleTable(
                    "Important Appointments (One-Glance Revision)",
                    "प्रमुख नियुक्तियाँ — एक नज़र में",
                    listOf("Person / व्यक्ति", "New Position / पद"),
                    listOf(
                        listOf("T.V. Somanathan", "Cabinet Secretary (1-yr extension) | कैबिनेट सचिव"),
                        listOf("Govind Mohan", "Union Home Secretary (1-yr extension) | केंद्रीय गृह सचिव"),
                        listOf("Rahul Navin", "Director, Enforcement Directorate (ED) | प्रवर्तन निदेशालय प्रमुख"),
                        listOf("Dr. Srinivasa K. Tummala", "Secretary, Ministry of Earth Sciences | पृथ्वी विज्ञान सचिव"),
                        listOf("Deepti Gaur Mukerjee", "Secretary, Higher Education | उच्च शिक्षा सचिव"),
                        listOf("Monisha Chakraborty", "Executive Director, RBI | कार्यकारी निदेशक, RBI"),
                        listOf("Willie Walsh / Tewolde G.", "CEOs: IndiGo / Air India | इंडिगो / एयर इंडिया CEO"),
                        listOf("Anurag Jain", "CEO, NITI Aayog | नीति आयोग CEO")
                    )
                )
            )
        ),

        // 9. Awards & Honours
        MonthlyCapsuleSection(
            id = "sec_awards", index = 9, pageRef = 57,
            titleEn = "Awards & Honours",
            titleHi = "पुरस्कार एवं सम्मान",
            tables = listOf(
                CapsuleTable(
                    "Gallantry Awards 2026 Breakdown",
                    "वीरता पुरस्कार 2026 (कुल 78 + 89 मेंशन-इन-डिस्पैच)",
                    listOf("Award / पुरस्कार", "Count / संख्या", "Posthumous / मरणोपरांत"),
                    listOf(
                        listOf("Kirti Chakra / कीर्ति चक्र", "9", "7"),
                        listOf("Bar to Shaurya Chakra", "1", "0"),
                        listOf("Shaurya Chakra / शौर्य चक्र", "19", "1"),
                        listOf("Bar to Sena Medal (G)", "5", "0"),
                        listOf("Sena Medal (Gallantry)", "36", "5"),
                        listOf("Nao Sena Medal (G)", "3", "0"),
                        listOf("Vayu Sena Medal (G)", "5", "0"),
                        listOf("Total Gallantry Awards", "78", "13")
                    )
                )
            ),
            bullets = listOf(
                CapsuleBullet(
                    "Science, Arts & Sports Awards",
                    "विज्ञान, कला एवं खेल पुरस्कार",
                    "Dr. Annapurni Subramaniam received COSPAR Vikram Sarabhai Medal 2026 (first Indian woman scientist). Physicist Deepak Dhar won the 2026 Dirac Medal (ICTP). National Teachers' Awards 2026 honoured 48 teachers (incl. 2 from Rajasthan: Dr. Divyendu Sen & Dr. Vartika Gulati). 17 sportspersons received Arjuna Awards (incl. Divya Deshmukh, Vidit Gujrathi, Tejaswin Shankar). Miss Universe India 2026: Kaziah Liz Mejo (Kerala).",
                    "डॉ. अन्नपूर्णि सुब्रमण्यम को COSPAR विक्रम साराभाई पदक (प्रथम भारतीय महिला)। प्रो. दीपक धर को डिराक पदक। 48 शिक्षकों को राष्ट्रीय शिक्षक पुरस्कार (राजस्थान से 2)। 17 खिलाड़ियों को अर्जुन पुरस्कार।"
                )
            )
        ),

        // 10. Defence
        MonthlyCapsuleSection(
            id = "sec_defence", index = 10, pageRef = 59,
            titleEn = "Defence News",
            titleHi = "रक्षा एवं सैन्य अभ्यास",
            bullets = listOf(
                CapsuleBullet(
                    "Missiles, Aircraft & Naval Inductions",
                    "मिसाइल, विमान एवं नौसेना समावेश",
                    "Agni-4 ballistic missile test-fired at Chandipur (Odisha). Sqn Ldr Bhawana Kanth became first woman fighter pilot to complete Fighter Combat Leader course (TACDE, Gwalior). Navy inducted ASW-SWC 'Mangrol' (3rd of 8, Cochin Shipyard), Diving Support Vessel 'Nipun', and Multi-Purpose Vessel 'Samarthak'. IRRPL test-fired indigenous AK-203 'Sher' rifle at Amethi.",
                    "अग्नि-4 मिसाइल का चांदीपुर से सफल परीक्षण। स्क्वाड्रन लीडर भावना कंठ फाइटर कॉम्बैट लीडर कोर्स पूरा करने वाली प्रथम महिला। नौसेना को 'मंगरोल', 'निपुण' व 'समर्थक' पोत मिले। अमेठी में AK-203 'शेर' राइफल का परीक्षण।"
                ),
                CapsuleBullet(
                    "Major Joint Exercises",
                    "प्रमुख संयुक्त सैन्य अभ्यास",
                    "Ex ROTOR CLAP III (IAF counter-drone at Pokhran, Rajasthan) • Ex Udara Shakti 2026 (India–Malaysia Air Forces) • Ex MAITREE-XV (India–Thailand Army) • 8th India–US Navy EOD Exercise (Kochi) • Ex SAHYOG-HOPTAC (India–Vietnam Coast Guards).",
                    "रोटर क्लैप III (पोखरण, राजस्थान) • उदार शक्ति (भारत-मलेशिया) • मैत्री-XV (भारत-थाईलैंड) • भारत-अमेरिका EOD अभ्यास (कोच्चि) • सहयोग-हॉपटैक (भारत-वियतनाम तटरक्षक)।"
                )
            )
        ),

        // 11. Science & Technology
        MonthlyCapsuleSection(
            id = "sec_scitech", index = 11, pageRef = 63,
            titleEn = "Science & Technology",
            titleHi = "विज्ञान एवं प्रौद्योगिकी",
            bullets = listOf(
                CapsuleBullet(
                    "Space & Supercomputing",
                    "अंतरिक्ष एवं सुपरकंप्यूटिंग",
                    "ISRO targets Bharatiya Antariksha Station (BAS) by 2035 and Gaganyaan uncrewed flight with Vyommitra humanoid. PM inaugurated 'Param Pragya' AI supercomputer at IIT Delhi (Sonipat). Indian-origin NASA astronaut Anil Menon completed maiden ISS spacewalk (US Spacewalk 96). China launched Chang'e-7 lunar mission; LandSpace recovered Zhuque-3 booster.",
                    "ISRO का 2035 तक भारतीय अंतरिक्ष स्टेशन (BAS) लक्ष्य। IIT दिल्ली में 'परम प्रज्ञा' सुपरकंप्यूटर का उद्घाटन। NASA अंतरिक्ष यात्री अनिल मेनन ने प्रथम स्पेसवॉक किया।"
                ),
                CapsuleBullet(
                    "Biotech, AI & Public Digital Goods",
                    "जैव प्रौद्योगिकी, AI एवं डिजिटल प्लेटफॉर्म",
                    "ICAR developed India's first indigenous African Swine Fever vaccine & pigeonpea 'Asha' reference genome. IISc Bengaluru launched 'SraVaani' (open-source speech-to-text across 65 Indian languages). IIT Guwahati created 'E-Eye' low-cost water toxicant sensor. Revamped India Code Portal supports 22 scheduled languages.",
                    "ICAR द्वारा प्रथम स्वदेशी अफ्रीकन स्वाइन फीवर टीका। IISc बेंगलुरु ने 65 भाषाओं का 'श्रवाणी' मॉडल लॉन्च किया। India Code पोर्टल 22 भाषाओं में उपलब्ध।"
                )
            )
        ),

        // 12. Sports
        MonthlyCapsuleSection(
            id = "sec_sports", index = 12, pageRef = 66,
            titleEn = "Sports News",
            titleHi = "खेल समाचार",
            bullets = listOf(
                CapsuleBullet(
                    "Cricket, Chess & Athletics Records",
                    "क्रिकेट, शतरंज एवं एथलेटिक्स रिकॉर्ड",
                    "Ravindra Jadeja became 4th cricketer to reach 4,000 Test runs + 350 wickets (and first Asian to play 50 WTC Tests). Rishabh Pant became fastest to 100 Test sixes (89 innings). Mitchell Starc became leading WTC wicket-taker. R Praggnanandhaa won Saint Louis Rapid & Blitz + Grand Chess Tour! Ahmedabad named host of 2030 Commonwealth Games.",
                    "रवींद्र जडेजा: 4,000 रन + 350 विकेट लेने वाले चौथे क्रिकेटर। ऋषभ पंत: सबसे तेज 100 टेस्ट छक्के (89 पारियाँ)। आर प्रज्ञानानंदा ने ग्रैंड शतरंज टूर जीता। अहमदाबाद 2030 राष्ट्रमंडल खेलों की मेजबानी करेगा।"
                ),
                CapsuleBullet(
                    "Other Global & Domestic Titles",
                    "अन्य प्रमुख खेल खिताब",
                    "East Bengal won record-equalling 17th Durand Cup (beat Mohun Bagan 4–1). Basant Kumar Meghwal (Anupgarh, Rajasthan) won Silver in High Jump (2.21m) & Ashish Yadav won Javelin Silver at World U20 Athletics. Suraj Kumar Chand won India's first FISU World University Squash title. Ashmita Chaliha won Korea Masters BWF title.",
                    "ईस्ट बंगाल ने 17वाँ डूरंड कप जीता। राजस्थान के बसंत कुमार मेघवाल ने वर्ल्ड U20 हाई जंप में रजत जीता। अश्मिता चालिहा ने कोरिया मास्टर्स जीता।"
                )
            )
        ),

        // 13. Books & Authors
        MonthlyCapsuleSection(
            id = "sec_books", index = 13, pageRef = 70,
            titleEn = "Books & Authors",
            titleHi = "प्रमुख पुस्तकें एवं लेखक",
            tables = listOf(
                CapsuleTable(
                    "Newly Released Books",
                    "चर्चित पुस्तकें एवं उनके लेखक",
                    listOf("Book Title / पुस्तक", "Author / लेखक"),
                    listOf(
                        listOf("Triumph of the Indian Republic: My Life, My Struggles", "Former President Ram Nath Kovind | पूर्व राष्ट्रपति रामनाथ कोविंद"),
                        listOf("Kaho Kalidasa!", "Yugul Joshi (Manjul Publishing) | युगल जोशी"),
                        listOf("Africa Before America", "Arindam Chaudhuri | अरिंदम चौधरी"),
                        listOf("Bringing the Cheetah Back to India", "Prashant Agrawal (IFS) | प्रशांत अग्रवाल")
                    )
                )
            )
        ),

        // 14. Obituary
        MonthlyCapsuleSection(
            id = "sec_obituary", index = 14, pageRef = 71,
            titleEn = "Obituary",
            titleHi = "प्रमुख निधन (व्यक्तित्व एवं योगदान)",
            bullets = listOf(
                CapsuleBullet(
                    "Notable National & Global Personalities",
                    "राष्ट्रीय एवं अंतर्राष्ट्रीय प्रमुख व्यक्तित्व",
                    "Justice M.S. Liberhan (headed Liberhan Commission) • Dr. D.Y. Patil (former Governor & educationist) • Sumit Sarkar (historian, Modern India 1885–1947) • M.P. Parameswaran (nuclear scientist & Kerala Sastra Sahitya Parishad) • Sowcar Janaki (veteran actress, Padma Shri 2022) • Nirmal 'Nims' Purja (mountaineer, Project Possible) • Dolly Parton (11× Grammy singer) • Yayoi Kusama (Japanese artist).",
                    "न्यायमूर्ति एम.एस. लिबरहान • डॉ. डी.वाई. पाटिल • इतिहासकार सुमित सरकार • वैज्ञानिक एम.पी. परमेश्वरन • अभिनेत्री साओकार जानकी • पर्वतारोही निर्मल पुर्जा • गायिका डॉली पार्टन • कलाकार यायोई कुसामा।"
                )
            )
        ),

        // 15. Important Days
        MonthlyCapsuleSection(
            id = "sec_days", index = 15, pageRef = 73,
            titleEn = "Important Days & Themes",
            titleHi = "महत्वपूर्ण दिवस एवं थीम",
            tables = listOf(
                CapsuleTable(
                    "August Important Days Quick Table",
                    "अगस्त माह के प्रमुख दिवस एवं थीम तालिका",
                    listOf("Date / तिथि", "Observance / दिवस", "Theme / Key Fact (मुख्य तथ्य)"),
                    listOf(
                        listOf("Aug 1–7", "World Breastfeeding Week", "Strengthen What Works • POSHAN Abhiyaan"),
                        listOf("Aug 6", "Hiroshima Day", "81st anniv. • 'Little Boy' bomb (1945)"),
                        listOf("Aug 7", "National Handloom Day", "Marks 1905 Swadeshi Movement | स्वदेशी आंदोलन"),
                        listOf("Aug 9", "Nagasaki Day / Indigenous Peoples", "Fat Man bomb (1945) • Honouring Indigenous Midwives"),
                        listOf("Aug 10", "World Lion Day", "India: only wild Asiatic lions (Gir) | गिर शेर"),
                        listOf("Aug 12", "Intl Youth Day & Elephant Day", "Different Contexts, Common Aspirations • 60% wild elephants"),
                        listOf("Aug 14", "Partition Horrors Remembrance", "Vibhajan Vibhishika Smriti Diwas (1947)"),
                        listOf("Aug 20", "Sadbhavana / Akshay Urja / Mosquito", "Rajiv Gandhi birth anniv. • Renewable Energy • Ronald Ross"),
                        listOf("Aug 23", "National Space Day", "Chandrayaan-3 landing (2023) | विक्रम लैंडर"),
                        listOf("Aug 27", "World Lake Day", "UN Resolution 79/142 (2024) | झील संरक्षण"),
                        listOf("Aug 29", "National Sports Day", "Major Dhyan Chand • 'Tribute, Play, and Move' | हॉकी जादूगर")
                    )
                )
            )
        ),

        // 16. Static Takeaways (Facts verified accurately!)
        MonthlyCapsuleSection(
            id = "sec_static", index = 16, pageRef = 80,
            titleEn = "Static Takeaways",
            titleHi = "स्टैटिक टेकअवे (त्वरित संशोधन तालिका)",
            tables = listOf(
                CapsuleTable(
                    "States, Capitals & Constitutional Heads (Verified)",
                    "प्रमुख राज्य, राजधानी एवं संवैधानिक प्रमुख",
                    listOf("State / Org", "Leader / Chief", "Governor / Role", "Capital / Fact"),
                    listOf(
                        listOf("Rajasthan / राजस्थान", "Bhajanlal Sharma (CM)", "Haribhau Bagade", "Jaipur / जयपुर"),
                        listOf("Uttar Pradesh", "Yogi Adityanath (CM)", "Anandiben Patel", "Lucknow / लखनऊ"),
                        listOf("Uttarakhand", "Pushkar Dhami (CM)", "Lt Gen Gurmit Singh", "Dehradun (Winter)"),
                        listOf("Gujarat / गुजरात", "Bhupendra Patel (CM)", "Acharya Devvrat", "Gandhinagar"),
                        listOf("Assam / असम", "Himanta Biswa Sarma (CM)", "Lakshman Prasad Acharya", "Dispur / दिसपुर"),
                        listOf("Maharashtra", "Devendra Fadnavis (CM)", "Governor", "Mumbai / मुंबई"),
                        listOf("Chhattisgarh", "Mohan Majhi (CM)", "Ramen Deka", "Raipur / रायपुर"),
                        listOf("Andhra Pradesh", "N. Chandrababu Naidu (CM)", "S. Abdul Nazeer", "Amaravati"),
                        listOf("RBI", "Sanjay Malhotra", "26th Governor", "Mumbai HQ"),
                        listOf("ICC", "Jay Shah", "Chairman", "Dubai HQ"),
                        listOf("Glaw Lake", "101st Ramsar Site", "Arunachal Pradesh", "1st in State"),
                        listOf("Union Cabinet", "Amit Shah / N. Sitharaman", "Home / Finance", "New Delhi")
                    )
                )
            )
        )
    )
}
