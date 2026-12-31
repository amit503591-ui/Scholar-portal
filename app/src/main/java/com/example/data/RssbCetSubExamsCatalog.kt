package com.example.data

import com.example.data.model.ExamFactTopic

data class RssbSubExamQa(
    val qEn: String,
    val qHi: String,
    val optionsEn: List<String>,
    val optionsHi: List<String>,
    val correctIndex: Int,
    val ansEn: String,
    val ansHi: String
)

data class RssbSubExamPack(
    val id: String,
    val nameEn: String,
    val nameHi: String,
    val cetLevel: String, // "Graduation" or "10+2"
    val patternHint: String,
    val keySubjectsEn: String,
    val keySubjectsHi: String,
    val trickEn: String,
    val trickHi: String,
    val notes: List<Pair<String, String>>, // (English, Hindi)
    val qas: List<RssbSubExamQa>
)

object RssbCetSubExamsCatalog {

    val exams: List<RssbSubExamPack> = listOf(
        // === GRADUATION LEVEL EXAMS UNDER CET (7) ===
        RssbSubExamPack(
            id = "rssb_sub_patwari",
            nameEn = "Patwari (Revenue)",
            nameHi = "पटवारी (राजस्व विभाग)",
            cetLevel = "Graduation",
            patternHint = "150 Qs / 300 Marks • 3 Hrs • −1/3 negative",
            keySubjectsEn = "Land Records, Revenue Terms, MS Office, Rajasthan GK, Maths & Hindi/Eng",
            keySubjectsHi = "भू-राजस्व शब्दावली, खसरा-जमाबंदी, कंप्यूटर, राजस्थान GK, गणित व हिंदी/अंग्रेजी",
            trickEn = "1 Pakka Bigha = 20 Biswa = 2,529.3 sq m (approx 0.2529 ha). Khasra = plot map number; Jamabandi = ownership record.",
            trickHi = "1 पक्का बीघा = 20 बिस्वा (लगभग 0.25 हेक्टेयर)। खसरा = खेत नक्शा संख्या; जमाबंदी = स्वामित्व अभिलेख।",
            notes = listOf(
                "Land Records: Girdawari (crop inspection twice a year — Kharif & Rabi), Jamabandi (updated every 4 years), Mutation / Namantaran (ownership transfer), Khasra & Khatauni." to "भू-अभिलेख: गिरदावरी (वर्ष में 2 बार फसल जाँच), जमाबंदी (प्रत्येक 4 वर्ष में), नामांतरण (स्वामित्व परिवर्तन), खसरा व खतौनी।",
                "Rajasthan Land Revenue Act, 1956: Revenue Board HQ at Ajmer (established 1949); Tehsildar → Naib Tehsildar → Girdawar (Kanungo) → Patwari." to "राजस्थान भू-राजस्व अधिनियम 1956: राजस्व मंडल मुख्यालय अजमेर (1949); तहसीलदार → गिरदावर → पटवारी।",
                "Units: 1 Hectare = 10,000 sq m = 2.47 Acres. 1 Acre = 4,840 sq yards. 1 Jarib (Gunter) = 66 feet (100 links)." to "इकाइयाँ: 1 हेक्टेयर = 10,000 वर्ग मी = 2.47 एकड़। 1 जरीब = 66 फीट (100 कड़ी)।"
            ),
            qas = listOf(
                RssbSubExamQa(
                    "Where is the headquarters of the Rajasthan Revenue Board located?",
                    "राजस्थान राजस्व मंडल का मुख्यालय कहाँ स्थित है?",
                    listOf("Jaipur", "Jodhpur", "Ajmer", "Udaipur"),
                    listOf("जयपुर", "जोधपुर", "अजमेर", "उदयपुर"), 2,
                    "Established in 1949 with its principal headquarters at Ajmer.",
                    "1949 में स्थापित राजस्थान राजस्व मंडल का मुख्यालय अजमेर में है।"
                ),
                RssbSubExamQa(
                    "What is 'Girdawari' in Rajasthan land administration?",
                    "राजस्थान भू-प्रशासन में 'गिरदावरी' क्या है?",
                    listOf("Court fee", "Periodic crop inspection record", "Water tax", "Forest map"),
                    listOf("न्यायालय शुल्क", "सामयिक फसल निरीक्षण अभिलेख", "जल कर", "वन नक्शा"), 1,
                    "Patwari conducts Girdawari for Kharif and Rabi crops every agricultural year.",
                    "पटवारी प्रत्येक कृषि वर्ष में खरीफ और रबी फसलों का निरीक्षण (गिरदावरी) करता है।"
                )
            )
        ),
        RssbSubExamPack(
            id = "rssb_sub_vdo",
            nameEn = "Village Development Officer (VDO)",
            nameHi = "ग्राम विकास अधिकारी (VDO)",
            cetLevel = "Graduation",
            patternHint = "Mains: 160 Qs / 200 Marks • −1/3 negative",
            keySubjectsEn = "Panchayati Raj Act 1994, Gram Sabha, Rural Schemes, Rajasthan Geo & Current",
            keySubjectsHi = "पंचायती राज अधिनियम 1994, ग्राम सभा, ग्रामीण योजनाएँ एवं राजस्थान भूगोल",
            trickEn = "3-Tier RJ: Gram Panchayat (Sarpanch), Panchayat Samiti (Pradhan), Zila Parishad (Zila Pramukh). Min age to contest = 21 yrs.",
            trickHi = "त्रि-स्तरीय व्यवस्था: ग्राम पंचायत (सरपंच), पंचायत समिति (प्रधान), जिला परिषद (जिला प्रमुख)। न्यूनतम आयु = 21 वर्ष।",
            notes = listOf(
                "Rajasthan Panchayati Raj Act 1994: Implements 73rd Amendment (11th Schedule, 29 subjects); State Finance Commission every 5 yrs (Art 243I)." to "राजस्थान पंचायती राज अधिनियम 1994: 73वाँ संशोधन (11वीं अनुसूची, 29 विषय); राज्य वित्त आयोग (अनु. 243I)।",
                "Gram Sabha: All registered adult voters of a village; minimum 4 meetings/year (26 Jan, 1 May, 15 Aug, 2 Oct); Quorum = 1/10 of voters." to "ग्राम सभा: गाँव के सभी पंजीकृत मतदाता; वर्ष में 4 अनिवार्य बैठकें; गणपूर्ति = कुल मतदाताओं का 1/10 भाग।",
                "Key Rural Schemes: MGNREGA (100+25 RJ days), PM Awas Gramin, Swachh Bharat Mission (G), Rajeevika (SHGs), MPLADS & MLALADS." to "प्रमुख ग्रामीण योजनाएँ: मनरेगा (100+25 दिन), पीएम आवास ग्रामीण, स्वच्छ भारत (ग्रामीण), राजीविका (SHG)।"
            ),
            qas = listOf(
                RssbSubExamQa(
                    "In which district was India's first Panchayati Raj system inaugurated on 2 October 1959?",
                    "2 अक्टूबर 1959 को भारत की प्रथम पंचायती राज व्यवस्था किस जिले में प्रारंभ हुई?",
                    listOf("Ajmer", "Nagaur (Bagdari)", "Bikaner", "Jaipur"),
                    listOf("अजमेर", "नागौर (बगदरी)", "बीकानेर", "जयपुर"), 1,
                    "PM Jawaharlal Nehru inaugurated it at Bagdari village, Nagaur district.",
                    "पं. जवाहरलाल नेहरू ने नागौर जिले के बगदरी गाँव में इसका उद्घाटन किया।"
                ),
                RssbSubExamQa(
                    "What is the minimum quorum required for a Gram Sabha meeting in Rajasthan?",
                    "राजस्थान में ग्राम सभा की बैठक के लिए न्यूनतम गणपूर्ति (Quorum) कितनी होती है?",
                    listOf("1/5 of voters", "1/10 of voters", "1/3 of voters", "1/2 of voters"),
                    listOf("1/5 मतदाता", "1/10 मतदाता", "1/3 मतदाता", "1/2 मतदाता"), 1,
                    "One-tenth (10%) of total registered voters in the Gram Sabha.",
                    "कुल पंजीकृत मतदाताओं का दसवाँ भाग (1/10) अनिवार्य है।"
                )
            )
        ),
        RssbSubExamPack(
            id = "rssb_sub_jr_acc",
            nameEn = "Junior Accountant & TRA",
            nameHi = "कनिष्ठ लेखाकार एवं तह. रा. ले. (TRA)",
            cetLevel = "Graduation",
            patternHint = "Paper-I (150 Qs) + Paper-II (150 Qs Commerce/Rules)",
            keySubjectsEn = "Book-keeping, Auditing, Business Methods, Indian Econ, GF&AR & RSR Vol-I",
            keySubjectsHi = "बहीखाता, अंकेक्षण, व्यवसाय पद्धति, अर्थशास्त्र, GF&AR एवं RSR भाग-I",
            trickEn = "Golden Rules: Personal (Dr receiver/Cr giver), Real (Dr comes in/Cr goes out), Nominal (Dr expenses/Cr incomes).",
            trickHi = "स्वर्णिम नियम: व्यक्तिगत (पाने वाला नाम), वास्तविक (आने वाली नाम), नाममात्र (व्यय नाम / आय जमा)।",
            notes = listOf(
                "Book-Keeping & Accounting: Double Entry System (Luca Pacioli, 1494); Accounting Equation: Assets = Liabilities + Capital; Trial Balance checks arithmetic accuracy." to "बहीखाता: दोहरा लेखा प्रणाली (लुका पैसियोली, 1494); समीकरण: संपत्ति = दायित्व + पूँजी; तलपट गणितीय शुद्धता जाँचता है।",
                "GF&AR (General Financial & Accounting Rules): Controls govt receipts, treasury deposits, sanctions, and audit compliance (Rules 1–17 cover financial propriety)." to "GF&AR (सामान्य वित्तीय एवं लेखा नियम): सरकारी प्राप्तियों, कोषागार जमा एवं वित्तीय औचित्य पर नियंत्रण।",
                "RSR Vol-I (Rajasthan Service Rules): Governs pay, joining time, leave (CL, EL, HPL, Maternity), suspension & deputation (effective 1951)." to "RSR भाग-I (राजस्थान सेवा नियम, 1951): वेतन, कार्यग्रहण काल, अवकाश (CL/EL/HPL), निलंबन एवं प्रतिनियुक्ति।"
            ),
            qas = listOf(
                RssbSubExamQa(
                    "Who is regarded as the father of Double Entry Book-Keeping (1494)?",
                    "दोहरा लेखा प्रणाली (1494) का जनक किसे माना जाता है?",
                    listOf("Adam Smith", "Luca Pacioli", "J.M. Keynes", "Henri Fayol"),
                    listOf("एडम स्मिथ", "लुका पैसियोली", "जे.एम. कीन्स", "हेनरी फेयोल"), 1,
                    "Luca Pacioli published 'Summa de arithmetica' in Venice (1494).",
                    "लुका पैसियोली ने 1494 में वेनिस में दोहरा लेखा पद्धति का विवरण प्रकाशित किया।"
                )
            )
        ),
        RssbSubExamPack(
            id = "rssb_sub_supervisor",
            nameEn = "Supervisor (Women Empowerment / Anganwadi)",
            nameHi = "पर्यवेक्षक (महिला अधिकारिता एवं आँगनबाड़ी)",
            cetLevel = "Graduation",
            patternHint = "150 Qs / 300 Marks • 3 Hrs • Child/Women focus",
            keySubjectsEn = "ICDS, Nutrition, Immunization, POCSO, DV Act 2005, PCPNDT, Beti Bachao",
            keySubjectsHi = "ICDS, पोषण, टीकाकरण, POCSO, घरेलू हिंसा अधिनियम 2005, PCPNDT",
            trickEn = "ICDS launched 2 Oct 1975. POCSO Act = 2012 (children <18). DV Act = 2005. PCPNDT = 1994 (stops sex determination).",
            trickHi = "ICDS = 2 अक्टूबर 1975। POCSO = 2012 (<18 वर्ष)। घरेलू हिंसा अधिनियम = 2005। PCPNDT = 1994।",
            notes = listOf(
                "ICDS 6 Core Services: Supplementary nutrition, Preschool non-formal education, Nutrition & health education, Immunization, Health check-up, Referral services." to "ICDS की 6 सेवाएँ: पूरक पोषण, अनौपचारिक पूर्व-स्कूली शिक्षा, स्वास्थ्य शिक्षा, टीकाकरण, स्वास्थ्य जाँच व संदर्भ सेवाएँ।",
                "Key Women & Child Laws: Dowry Prohibition Act (1961), PCPNDT (1994), Domestic Violence Act (2005), Prohibition of Child Marriage Act (2006), POCSO (2012), POSH Act (2013)." to "महिला/बाल कानून: दहेज निषेध (1961), PCPNDT (1994), घरेलू हिंसा (2005), बाल विवाह निषेध (2006), POCSO (2012), POSH (2013)।"
            ),
            qas = listOf(
                RssbSubExamQa(
                    "In which year was the Integrated Child Development Services (ICDS) scheme launched?",
                    "एकीकृत बाल विकास सेवा (ICDS) योजना किस वर्ष शुरू की गई थी?",
                    listOf("1970", "1975", "1982", "1995"),
                    listOf("1970", "1975", "1982", "1995"), 1,
                    "Launched on 2 October 1975 targeting children (0–6 yrs) and pregnant/lactating mothers.",
                    "2 अक्टूबर 1975 को 0–6 वर्ष के बच्चों तथा गर्भवती/धात्री माताओं हेतु प्रारंभ।"
                )
            )
        ),
        RssbSubExamPack(
            id = "rssb_sub_platoon",
            nameEn = "Platoon Commander (RAC)",
            nameHi = "प्लाटून कमांडर (RAC)",
            cetLevel = "Graduation",
            patternHint = "Written + Physical Efficiency (PET/PST)",
            keySubjectsEn = "Internal Security, Constitution, Rajasthan Heritage, Hindi Grammar & Physical Norms",
            keySubjectsHi = "आंतरिक सुरक्षा, संविधान, राजस्थान विरासत, हिंदी व्याकरण एवं शारीरिक मानक",
            trickEn = "RAC = Rajasthan Armed Constabulary (est. 1950). BNS 2023 replaced IPC; BNSS replaced CrPC; BSA replaced Evidence Act.",
            trickHi = "RAC = राजस्थान आर्म्ड कॉन्स्टेबुलरी। नए कानून: BNS (IPC के स्थान पर), BNSS (CrPC), BSA (साक्ष्य अधिनियम)।",
            notes = listOf(
                "Internal Security Basics: Disaster Management Act 2005 (NDMA chaired by PM, SDMA by CM, DDMA by Collector); Human Rights Protection Act 1993." to "आपदा प्रबंधन अधिनियम 2005 (NDMA अध्यक्ष PM, SDMA अध्यक्ष CM, DDMA अध्यक्ष कलेक्टर); मानवाधिकार अधिनियम 1993।",
                "Leadership & Drill: Command hierarchy, Constitution Fundamental Duties (Art 51A), Rajasthan border districts (Jaisalmer, Barmer, Bikaner, Ganganagar, Anupgarh/Phalodi)." to "मौलिक कर्तव्य (अनु. 51A), अंतर्राष्ट्रीय सीमा (रेडक्लिफ 1070 किमी) व पुलिस प्रशासन।"
            ),
            qas = listOf(
                RssbSubExamQa(
                    "Who serves as the ex-officio Chairperson of the State Disaster Management Authority (SDMA)?",
                    "राज्य आपदा प्रबंधन प्राधिकरण (SDMA) का पदेन अध्यक्ष कौन होता है?",
                    listOf("Governor", "Chief Minister", "Chief Secretary", "Home Minister"),
                    listOf("राज्यपाल", "मुख्यमंत्री", "मुख्य सचिव", "गृह मंत्री"), 1,
                    "Under the Disaster Management Act 2005, CM chairs SDMA and PM chairs NDMA.",
                    "आपदा प्रबंधन अधिनियम 2005 के तहत मुख्यमंत्री SDMA के पदेन अध्यक्ष होते हैं।"
                )
            )
        ),
        RssbSubExamPack(
            id = "rssb_sub_jailor_hs2",
            nameEn = "Jailor / Hostel Superintendent Gr-II",
            nameHi = "जेलर / छात्रावास अधीक्षक ग्रेड-II",
            cetLevel = "Graduation",
            patternHint = "150 Qs / 300 Marks • Social Justice & GK",
            keySubjectsEn = "Prison/Hostel Welfare Rules, Tribal Rights, SC/ST Schemes & Rajasthan GK",
            keySubjectsHi = "कारागार व छात्रावास नियम, जनजातीय कल्याण, SC/ST योजनाएँ व राजस्थान GK",
            trickEn = "TAD = Tribal Area Development (HQ Udaipur). Scheduled Tribes of RJ: Meena > Bhil > Garasia > Sahariya.",
            trickHi = "जनजाति क्रम (जनसंख्या): मीणा > भील > गरासिया > सहरिया (बारां में आदिम जनजाति)।",
            notes = listOf(
                "Tribal Welfare in Rajasthan: TAD Dept (HQ Udaipur); Sahariya is Rajasthan's only PVTG (Baran: Shahabad & Kishanganj). Constitutional Arts 330/332/338/338A." to "जनजातीय कल्याण: सहरिया एकमात्र आदिम जनजाति (बारां)। संवैधानिक अनु. 330, 332, 338, 338A।",
                "Correctional & Hostel Rules: Palanhar Yojana, Post-Matric Scholarships, Juvenile Justice Act 2015, RTE Act 2009 hostel safety compliance." to "पालनहार योजना, उत्तर-मैट्रिक छात्रवृत्ति, किशोर न्याय अधिनियम 2015 व सुरक्षा मानक।"
            ),
            qas = listOf(
                RssbSubExamQa(
                    "Which tribe of Rajasthan is the ONLY one classified as a Particularly Vulnerable Tribal Group (PVTG)?",
                    "राजस्थान की कौन-सी एकमात्र जनजाति आदिम जनजाति समूह (PVTG) में शामिल है?",
                    listOf("Bhil", "Meena", "Sahariya", "Garasia"),
                    listOf("भील", "मीणा", "सहरिया", "गरासिया"), 2,
                    "Sahariya community resides primarily in Shahabad & Kishanganj tehsils of Baran.",
                    "सहरिया जनजाति मुख्यतः बारां जिले की शाहाबाद व किशनगंज तहसीलों में निवास करती है।"
                )
            )
        ),
        RssbSubExamPack(
            id = "rssb_sub_zilledar",
            nameEn = "Zilledar (Irrigation Dept)",
            nameHi = "जिलेदार (सिंचाई विभाग)",
            cetLevel = "Graduation",
            patternHint = "CET Grad Shortlist • Canal & Revenue Focus",
            keySubjectsEn = "Canal Administration, IGNP/Chambal/Mahi, Water Tax & Rajasthan Geography",
            keySubjectsHi = "नहर प्रशासन, IGNP/चंबल/माही, सिंचाई कर एवं राजस्थान भूगोल",
            trickEn = "Irrigation sources in RJ: Tube-wells/Wells > Canals > Tanks (Bhilwara leads tanks!).",
            trickHi = "सिंचाई स्रोत: नलकूप/कुएँ (सर्वाधिक) > नहरें (गंगानगर) > तालाब (भीलवाड़ा)।",
            notes = listOf(
                "Canal Hierarchy: Main Canal → Branch Canal → Distributary → Minor → Watercourse (Khala). Warabandi = rotational water supply schedule for farmers." to "नहर क्रम: मुख्य नहर → शाखा → वितरिका → माइनर → खाला। वाराबंदी = बारी-बारी जल वितरण प्रणाली।",
                "Key Irrigation Dams: Gang Canal (1927, Maharaja Ganga Singh — first in India), IGNP (Kanwar Sen), Bisalpur, Mahi Bajaj Sagar, Chambal 4 dams." to "गंग नहर (1927, महाराजा गंगा सिंह), IGNP (कँवर सेन), बीसलपुर, माही व चंबल बाँध।"
            ),
            qas = listOf(
                RssbSubExamQa(
                    "Who conceptualized and built the Gang Canal (1927), bringing water from Sutlej to Ganganagar?",
                    "1927 में सतलज का जल गंगानगर लाने वाली गंग नहर का निर्माण किसने करवाया?",
                    listOf("Maharaja Ganga Singh", "Sawai Jai Singh", "Rao Jodha", "Maharana Fateh Singh"),
                    listOf("महाराजा गंगा सिंह", "सवाई जय सिंह", "राव जोधा", "महाराणा फतह सिंह"), 0,
                    "Known as 'Bhagirath of Rajasthan' for transforming arid Ganganagar into a granary.",
                    "गंगानगर को अन्न का कटोरा बनाने हेतु इन्हें 'राजस्थान का भागीरथ' कहा जाता है।"
                )
            )
        ),

        // === SENIOR SECONDARY (10+2) LEVEL EXAMS UNDER CET (6) ===
        RssbSubExamPack(
            id = "rssb_sub_vanpal",
            nameEn = "Forester (Vanpal)",
            nameHi = "वनपाल (वन विभाग)",
            cetLevel = "10+2",
            patternHint = "Written + Physical Walk (25 km M / 16 km F)",
            keySubjectsEn = "Forest Acts, Wildlife Sanctuaries, Tiger Reserves, Ecology & Everyday Science",
            keySubjectsHi = "वन अधिनियम, अभयारण्य, बाघ रिजर्व, पारिस्थितिकी व दैनिक विज्ञान",
            trickEn = "ISFR Forest Types in RJ: Dry Teak (South), Dhok (most common ~58%), Tropical Thorn (Thar). Acts: Forest 1927, Wildlife 1972, EPA 1986.",
            trickHi = "सर्वाधिक वन प्रकार: धोक वन (~58%)। अधिनियम: वन 1927, वन्यजीव 1972, पर्यावरण संरक्षण 1986।",
            notes = listOf(
                "3 Protected Categories: Reserved Forests (strictest), Protected Forests (limited rights), Unclassified Forests. Van Vigyan Kendras & Amrita Devi Bishnoi Award (1994, Khejarli 1730 sacrifice)." to "वन श्रेणियाँ: आरक्षित (सर्वाधिक कठोर), रक्षित, अवर्गीकृत। अमृता देवी पुरस्कार (1994, खेजड़ली 1730)।",
                "Biodiversity: Project Tiger (1973), Project Elephant (1992), Forest Conservation Act (1980), Biological Diversity Act (2002)." to "प्रोजेक्ट टाइगर (1973), वन संरक्षण अधिनियम (1980), जैव विविधता अधिनियम (2002)।"
            ),
            qas = listOf(
                RssbSubExamQa(
                    "In which year did the historic Khejarli sacrifice led by Amrita Devi Bishnoi occur?",
                    "अमृता देवी विश्नोई के नेतृत्व में ऐतिहासिक खेजड़ली बलिदान किस वर्ष हुआ?",
                    listOf("1630", "1730", "1830", "1930"),
                    listOf("1630", "1730", "1830", "1930"), 1,
                    "363 Bishnois sacrificed their lives protecting Khejri trees during Abhay Singh's reign (1730 CE).",
                    "1730 ई. में अभय सिंह के काल में 363 विश्नोइयों ने खेजड़ी वृक्षों की रक्षा हेतु बलिदान दिया।"
                )
            )
        ),
        RssbSubExamPack(
            id = "rssb_sub_ldc",
            nameEn = "LDC / Clerk Grade-II",
            nameHi = "लिपिक ग्रेड-II (LDC)",
            cetLevel = "10+2",
            patternHint = "Phase-I Written + Phase-II Typing & Efficiency",
            keySubjectsEn = "Hindi & English Typing (25 WPM), Word/Excel Efficiency, Sandhi/Samas & Science",
            keySubjectsHi = "हिंदी/अंग्रेजी टाइपिंग, वर्ड-एक्सेल दक्षता, संधि-समास व विज्ञान",
            trickEn = "Phase-II = 100 marks (Hindi Speed 25 + Eff 25 + English Speed 25 + Eff 25). Krutidev 010 / Devlys 010 for Hindi typing!",
            trickHi = "फेज़-II: 100 अंक (हिंदी/अंग्रेजी गति 25-25 + दक्षता 25-25)। हिंदी फॉन्ट: कृतिदेव 010 / देवलीस 010।",
            notes = listOf(
                "Typing & Efficiency Rules: Minimum 36% qualifying marks per paper (relaxation for SC/ST). Efficiency tests formatting in MS Word: Header/Footer, Bold/Italic, Margins, Mail Merge, Table alignment." to "न्यूनतम 36% उत्तीर्णांक। MS Word दक्षता में हेडर-फ़ुटर, तालिका, संरेखण, मार्जिन व मेल मर्ज पूछा जाता है।",
                "Core Written Boosters: Hindi Vyakaran (Sandhi/Samas/Pratyay/Shuddhi/Paribhashik) + English (Voice/Narration/Tenses) + Everyday Science & Maths." to "हिंदी व्याकरण, अंग्रेजी (Voice/Narration), विज्ञान व गणित में उच्च स्कोर संभव।"
            ),
            qas = listOf(
                RssbSubExamQa(
                    "Which shortcut applies Justify alignment to a selected paragraph in MS Word efficiency tests?",
                    "MS Word दक्षता परीक्षा में पैराग्राफ को Justify करने की शॉर्टकट कुंजी क्या है?",
                    listOf("Ctrl + E", "Ctrl + L", "Ctrl + R", "Ctrl + J"),
                    listOf("Ctrl + E", "Ctrl + L", "Ctrl + R", "Ctrl + J"), 3,
                    "Ctrl+J = Justify, Ctrl+E = Center, Ctrl+L = Left, Ctrl+R = Right.",
                    "Ctrl+J (Justify), Ctrl+E (Center), Ctrl+L (Left), Ctrl+R (Right)।"
                )
            )
        ),
        RssbSubExamPack(
            id = "rssb_sub_constable",
            nameEn = "Rajasthan Police Constable",
            nameHi = "राजस्थान पुलिस कांस्टेबल",
            cetLevel = "10+2",
            patternHint = "150 Qs / 150 Marks • 2 Hrs • PET/PST",
            keySubjectsEn = "Reasoning, Computer, Women & Child Laws (BNS/POCSO), Rajasthan GK",
            keySubjectsHi = "रीजनिंग, कंप्यूटर, महिला व बाल अपराध कानून एवं राजस्थान GK",
            trickEn = "Bharatiya Nyaya Sanhita (BNS 2023) replaced IPC from 1 July 2024. Child helpline = 1098; Women helpline = 181 / 1090.",
            trickHi = "1 जुलाई 2024 से IPC के स्थान पर BNS 2023 लागू। चाइल्ड हेल्पलाइन = 1098; महिला = 181/1090।",
            notes = listOf(
                "Criminal Laws Update: BNS 2023 (358 sections), BNSS 2023 (procedural), BSA 2023 (evidence). Women/Child: POCSO 2012, Child Labour Amendment 2016 (<14 prohibited), DV Act 2005." to "आपराधिक कानून: BNS 2023 (358 धाराएँ), BNSS व BSA। POCSO 2012, बाल श्रम निषेध (<14 वर्ष)।",
                "High-scoring Part-A: Computer (30 Qs) + Reasoning (30 Qs) = 40% of total paper!" to "भाग-अ: रीजनिंग व कंप्यूटर अकेले लगभग 40% अंक तय करते हैं।"
            ),
            qas = listOf(
                RssbSubExamQa(
                    "What is the nationwide 24x7 emergency toll-free Child Helpline number in India?",
                    "भारत में बच्चों के लिए 24x7 टोल-फ्री चाइल्ड हेल्पलाइन नंबर क्या है?",
                    listOf("100", "108", "1098", "112"),
                    listOf("100", "108", "1098", "112"), 2,
                    "1098 is Childline; 108 is Ambulance; 112 is ERSS unified emergency.",
                    "1098 चाइल्डलाइन, 108 एम्बुलेंस एवं 112 एकीकृत आपातकालीन सेवा है।"
                )
            )
        ),
        RssbSubExamPack(
            id = "rssb_sub_hs3",
            nameEn = "Hostel Superintendent Gr-III",
            nameHi = "छात्रावास अधीक्षक ग्रेड-III",
            cetLevel = "10+2",
            patternHint = "CET 10+2 Shortlist • Child & Hostel Welfare",
            keySubjectsEn = "Minority/Social Justice Schemes, Child Rights, Computer & Rajasthan GK",
            keySubjectsHi = "अल्पसंख्यक/सामाजिक न्याय योजनाएँ, बाल अधिकार, कंप्यूटर व राजस्थान GK",
            trickEn = "NCPCR (National Commission for Protection of Child Rights) est. 2007 under CPCR Act 2005.",
            trickHi = "राष्ट्रीय बाल अधिकार संरक्षण आयोग (NCPCR) — स्थापना मार्च 2007।",
            notes = listOf(
                "Child & Student Welfare: RTE Act 2009 (ages 6–14), Pre-Matric & Post-Matric Scholarships, Anuprati Coaching Scheme, Kali Bai Bheel Scooty Scheme." to "शिक्षा कल्याण: RTE 2009, अनुप्रति कोचिंग योजना, कालीबाई भील मेधावी स्कूटी योजना।"
            ),
            qas = listOf(
                RssbSubExamQa(
                    "Under the RTE Act 2009, free and compulsory education is guaranteed for ages:",
                    "RTE अधिनियम 2009 के अंतर्गत निःशुल्क एवं अनिवार्य शिक्षा किस आयु वर्ग के लिए है?",
                    listOf("3–10 years", "6–14 years", "5–16 years", "6–18 years"),
                    listOf("3–10 वर्ष", "6–14 वर्ष", "5–16 वर्ष", "6–18 वर्ष"), 1,
                    "Backed by Article 21A inserted via the 86th Constitutional Amendment Act, 2002.",
                    "86वें संविधान संशोधन (2002) द्वारा अनुच्छेद 21A में इसे जोड़ा गया।"
                )
            )
        ),
        RssbSubExamPack(
            id = "rssb_sub_jamadar",
            nameEn = "Jamadar Grade-II (Municipal)",
            nameHi = "जमादार ग्रेड-II (स्वायत्त शासन)",
            cetLevel = "10+2",
            patternHint = "CET 10+2 • Local Bodies & Sanitation",
            keySubjectsEn = "Municipal Act 2009, Solid Waste Segregation, Swachh Bharat & Basic GK",
            keySubjectsHi = "नगरपालिका अधिनियम 2009, ठोस कचरा प्रबंधन, स्वच्छ भारत व GK",
            trickEn = "Dustbin Color Code: Green = Wet/Organic, Blue = Dry/Recyclable, Red/Black = Hazardous/Sanitary.",
            trickHi = "कचरा पात्र रंग: हरा = गीला/जैविक, नीला = सूखा/पुनर्चक्रण, लाल/काला = खतरनाक।",
            notes = listOf(
                "Solid Waste Management Rules 2016: Source segregation (Wet/Dry/Domestic Hazardous), composting, Swachh Survekshan, Rajasthan Municipalities Act 2009." to "ठोस कचरा नियम 2016: स्रोत पर पृथक्करण, कम्पोस्टिंग, स्वच्छ सर्वेक्षण व नगरपालिका अधिनियम 2009।"
            ),
            qas = listOf(
                RssbSubExamQa(
                    "Which colour dustbin is designated for wet biodegradable kitchen waste?",
                    "गीले जैव-अपघटनीय (बायोडिग्रेडेबल) कचरे के लिए किस रंग के कूड़ेदान का उपयोग होता है?",
                    listOf("Blue", "Green", "Red", "Yellow"),
                    listOf("नीला", "हरा", "लाल", "पीला"), 1,
                    "Green = Wet/Organic; Blue = Dry recyclable (paper/plastic/metal).",
                    "हरा = गीला कचरा; नीला = सूखा पुनर्चक्रण योग्य कचरा।"
                )
            )
        ),
        RssbSubExamPack(
            id = "rssb_sub_jr_asst",
            nameEn = "Junior Assistant (Secretariat/Board)",
            nameHi = "कनिष्ठ सहायक (सचिवालय / बोर्ड)",
            cetLevel = "10+2",
            patternHint = "Same Dual-Stage Format as LDC",
            keySubjectsEn = "Office Drafting, Noting, Filing, MS Office Shortcuts, Hindi/English Grammar",
            keySubjectsHi = "कार्यालयी प्रारूपण, टिप्पण, संचिका प्रबंधन, MS ऑफिस एवं भाषा व्याकरण",
            trickEn = "Official Letter Closing: 'भवदीय' = Yours faithfully. 'परिपत्र' (Circular) goes to multiple offices simultaneously.",
            trickHi = "अधोलेख: 'भवदीय' (Yours faithfully)। 'परिपत्र' अनेक कार्यालयों को एक साथ भेजा जाता है।",
            notes = listOf(
                "Secretariat Procedures: Noting (टिप्पण) = concise factual summary on green/left sheet; Drafting (प्रारूपण) = final letter draft; Endorsement (पृष्ठांकन) = forwarding copy to concerned officers." to "सचिवालय प्रक्रिया: टिप्पण (संक्षिप्त तथ्य), प्रारूपण (अंतिम पत्र) व पृष्ठांकन (प्रतिलिपि अग्रेषण)।"
            ),
            qas = listOf(
                RssbSubExamQa(
                    "Which official document is issued to communicate identical instructions to several offices at once?",
                    "अनेक कार्यालयों को एक साथ समान निर्देश भेजने हेतु कौन-सा सरकारी पत्र जारी किया जाता है?",
                    listOf("Affidavit", "Circular (परिपत्र)", "Tender", "Memo"),
                    listOf("शपथ-पत्र", "परिपत्र (Circular)", "निविदा", "ज्ञापन"), 1,
                    "A Circular (परिपत्र) distributes uniform instructions/orders across multiple departments.",
                    "परिपत्र अनेक विभागों या अधीनस्थ कार्यालयों को एक साथ समान सूचना देने हेतु प्रयुक्त होता है।"
                )
            )
        )
    )

    val asExamFactTopics: List<ExamFactTopic> by lazy {
        exams.map { e ->
            ExamFactTopic(
                id = e.id,
                subject = "State Special",
                topic = "RSSB CET Exam (${e.cetLevel}): ${e.nameEn}",
                level = "State",
                examTags = listOf("RSSB", "CET", e.cetLevel, e.nameEn.substringBefore(" ")),
                facts = listOf("Pattern: ${e.patternHint}", "Trick: ${e.trickEn} | ट्रिक: ${e.trickHi}") +
                    e.notes.map { (en, hi) -> "$en | हिंदी: $hi" }
            )
        }
    }
}
