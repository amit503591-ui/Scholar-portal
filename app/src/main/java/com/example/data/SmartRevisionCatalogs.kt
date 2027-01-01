package com.example.data

data class StaticGkPoster(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val headers: List<String>,
    val rows: List<List<String>>
)

data class VocabDeckCard(
    val id: String,
    val category: String, // "Synonym/Antonym", "Idiom", "One-Word", "Glossary", "मुहावरे/लोकोक्तियाँ", "विलोम/पर्यायवाची"
    val frontEn: String,
    val frontHi: String,
    val meaningEn: String,
    val meaningHi: String,
    val example: String
)

data class CodeWalkthroughCard(
    val id: String,
    val language: String, // "C", "Python", "HTML/CSS", "SQL"
    val titleEn: String,
    val titleHi: String,
    val code: String,
    val expectedOutput: String,
    val keyPointsEn: String,
    val vivaHintHi: String
)

data class CallNumberDrillItem(
    val id: String,
    val scheme: String, // "DDC" or "CC"
    val titleEn: String,
    val titleHi: String,
    val prompt: String,
    val steps: List<String>,
    val answer: String,
    val noteHi: String
)

object SmartRevisionCatalogs {

    val aug2026Quiz: List<BilingualMcq> = listOf(
        BilingualMcq("aug_q1", "CWG 2026", "Where did India finish on the Commonwealth Games 2026 medal tally in Glasgow?", "ग्लासगो कॉमनवेल्थ गेम्स 2026 पदक तालिका में भारत का स्थान क्या रहा?", listOf("2nd (45 medals)", "3rd (41 medals)", "4th (39 medals)", "5th (35 medals)"), 2, "India finished 4th with 39 medals (13G, 17S, 9B), matching Scotland's total with more silvers.", "भारत 13 स्वर्ण, 17 रजत, 9 कांस्य (कुल 39 पदक) के साथ चौथे स्थान पर रहा।"),
        BilingualMcq("aug_q2", "CWG 2026", "Which sport brought India the highest number of gold medals at CWG 2026?", "CWG 2026 में भारत को सर्वाधिक स्वर्ण पदक किस खेल से मिले?", listOf("Weightlifting", "Boxing (7 Gold)", "Athletics", "Judo"), 1, "Boxing topped with 10 total medals including 7 Golds.", "बॉक्सिंग में भारत को सर्वाधिक 7 स्वर्ण (कुल 10 पदक) मिले।"),
        BilingualMcq("aug_q3", "Digital Payments", "In August 2026, UPI completed how many years since its 2016 launch?", "अगस्त 2026 में UPI ने अपने शुभारंभ के कितने वर्ष पूर्ण किए?", listOf("8 years", "9 years", "10 years", "12 years"), 2, "Launched on 25 Aug 2016 by NPCI, UPI crossed 2,366 cr monthly txns in July 2026.", "25 अगस्त 2016 को लॉन्च हुए UPI ने 10 वर्ष पूरे किए।"),
        BilingualMcq("aug_q4", "Govt Schemes", "Which portal provides a 12-digit UAN to unorganised workers and completed 5 years in Aug 2026?", "किस पोर्टल ने अगस्त 2026 में 5 वर्ष पूरे किए जो 12-अंकीय UAN देता है?", listOf("UMANG", "e-Shram Portal", "DigiLocker", "SWAYAM"), 1, "Launched 26 Aug 2021 by Ministry of Labour, with 31.89 cr+ registrations.", "ई-श्रम पोर्टल (26 अगस्त 2021) ने 5 वर्ष पूर्ण किए।"),
        BilingualMcq("aug_q5", "Financial Inclusion", "PM Jan Dhan Yojana (PMJDY) completed how many years on 28 August 2026?", "28 अगस्त 2026 को पीएम जन धन योजना ने कितने वर्ष पूरे किए?", listOf("10 years", "11 years", "12 years", "14 years"), 2, "Launched 28 Aug 2014; crossed 59.09 cr accounts & ₹3.17 lakh cr deposits.", "28 अगस्त 2014 को शुरू PMJDY ने 12 वर्ष पूरे किए।"),
        BilingualMcq("aug_q6", "National", "India's Independence Day 2026 celebrated which anniversary of 'Vande Mataram'?", "स्वतंत्रता दिवस 2026 पर 'वंदे मातरम्' की कौन-सी वर्षगाँठ मनाई गई?", listOf("125th", "150th", "100th", "75th"), 1, "The 80th Independence Day also marked 150 years of Vande Mataram.", "80वें स्वतंत्रता दिवस पर वंदे मातरम् के 150 वर्ष पूरे हुए।"),
        BilingualMcq("aug_q7", "Cabinet", "How much outlay was approved for the 'Samudra Manthan' offshore exploration scheme?", "समुद्र मंथन अपतटीय अन्वेषण योजना के लिए कितनी राशि मंजूर हुई?", listOf("₹23,731 crore", "₹50,000 crore", "₹84,084 crore", "₹1,00,000 crore"), 2, "Union Cabinet cleared ₹84,084 crore for offshore oil & gas exploration till FY31.", "केंद्रीय कैबिनेट ने ₹84,084 करोड़ मंजूर किए।"),
        BilingualMcq("aug_q8", "States", "Which state was officially renamed 'Keralam' in August 2026?", "अगस्त 2026 में किस राज्य का नाम आधिकारिक रूप से 'केरलम' किया गया?", listOf("Karnataka", "Kerala", "Tamil Nadu", "Andhra Pradesh"), 1, "Implemented under Article 3 after Parliamentary passage & Presidential assent on 25 Aug 2026.", "अनुच्छेद 3 के तहत केरल का नाम बदलकर 'केरलम' किया गया।"),
        BilingualMcq("aug_q9", "Environment", "Glaw Lake became India's 101st Ramsar Site; which state is it in?", "ग्लाव झील भारत की 101वीं रामसर साइट बनी; यह किस राज्य में है?", listOf("Assam", "Manipur", "Arunachal Pradesh", "Sikkim"), 2, "Located in Kamlang Tiger Reserve, it is Arunachal Pradesh's first Ramsar site.", "यह अरुणाचल प्रदेश का पहला रामसर स्थल है।"),
        BilingualMcq("aug_q10", "Banking", "India's foreign exchange reserves reached a record high near what figure in August 2026?", "अगस्त 2026 में भारत का विदेशी मुद्रा भंडार किस रिकॉर्ड स्तर पर पहुँचा?", listOf("$612 billion", "$650 billion", "$729.3 billion", "$800 billion"), 2, "Forex jumped to $729.3 billion in the week ended 21 August 2026.", "21 अगस्त 2026 को भंडार $729.3 बिलियन के रिकॉर्ड स्तर पर था।"),
        BilingualMcq("aug_q11", "International", "Which country abolished the death penalty in August 2026, becoming the first Middle Eastern nation to do so?", "अगस्त 2026 में मृत्युदंड समाप्त करने वाला पहला मध्य-पूर्वी देश कौन बना?", listOf("Jordan", "Lebanon", "Oman", "Kuwait"), 1, "Lebanon's Parliament replaced capital punishment with life imprisonment.", "लेबनान ने मृत्युदंड समाप्त किया।"),
        BilingualMcq("aug_q12", "Awards", "Who became the first Indian woman scientist to receive the COSPAR Vikram Sarabhai Medal 2026?", "COSPAR विक्रम साराभाई मेडल 2026 पाने वाली पहली भारतीय महिला वैज्ञानिक कौन हैं?", listOf("Tessy Thomas", "Dr. Annapurni Subramaniam", "Ritu Karidhal", "Gagandeep Kang"), 1, "Director of Indian Institute of Astrophysics, Bengaluru.", "बेंगलुरु की डॉ. अन्नपूर्णी सुब्रमण्यम को यह सम्मान मिला।")
    )

    val nov2026Quiz: List<BilingualMcq> = listOf(
        BilingualMcq("nov_q1", "Indices", "What is India's rank in the Climate Change Performance Index (CCPI) 2027?", "जलवायु परिवर्तन प्रदर्शन सूचकांक (CCPI) 2027 में भारत की रैंक क्या है?", listOf("10th", "23rd", "28th", "38th"), 2, "India slipped from 23rd (2026) to 28th (2027) with 60.85 pts; top 3 remained vacant.", "भारत 28वें स्थान पर रहा (2026 में 23वाँ था)।"),
        BilingualMcq("nov_q2", "Indices", "In CCPI 2027, what weightage is assigned to GHG Emissions?", "CCPI 2027 मूल्यांकन में ग्रीनहाउस गैस उत्सर्जन का भार कितना है?", listOf("20%", "30%", "40%", "50%"), 2, "GHG = 40%, Renewables = 20%, Energy Use = 20%, Climate Policy = 20%.", "GHG 40%, नवीकरणीय ऊर्जा 20%, ऊर्जा उपयोग 20%, नीति 20%।"),
        BilingualMcq("nov_q3", "Cabinet", "What is the outlay of the MoSPI VISTAR Scheme (2026–31)?", "विस्तार (VISTAR) योजना 2026–31 का कुल बजट कितना है?", listOf("₹1,856.67 cr", "₹3,230 cr", "₹4,371.10 cr", "₹5,000 cr"), 2, "VISTAR expands national statistical surveys from 43 to 59 including the 8th Economic Census.", "कुल ₹4,371.10 करोड़ स्वीकृत हुए।"),
        BilingualMcq("nov_q4", "Rankings", "Which Indian institute topped India in QS Asia University Rankings 2027?", "QS एशिया यूनिवर्सिटी रैंकिंग 2027 में भारत से शीर्ष संस्थान कौन रहा?", listOf("IISc Bengaluru", "IIT Bombay", "IIT Delhi (#66)", "IIT Madras"), 2, "IIT Delhi led India at #66, followed by IISc (#79) & IIT Bombay (#83).", "IIT दिल्ली (66वाँ) भारत में प्रथम रहा।"),
        BilingualMcq("nov_q5", "Swachh Awards", "Which city topped the Super Swachh League in Swachh Survekshan 2025–26?", "स्वच्छ सर्वेक्षण 2025–26 की सुपर स्वच्छ लीग में कौन-सा शहर शीर्ष पर रहा?", listOf("Indore", "Navi Mumbai", "Surat", "Vijayawada"), 1, "Navi Mumbai ranked #1, followed by Surat (#2) and Vijayawada (#3).", "नवी मुंबई प्रथम, सूरत द्वितीय व विजयवाड़ा तृतीय रहे।"),
        BilingualMcq("nov_q6", "Global Prize", "Which Indian winner received the Earthshot Prize 2026 in 'Clean Our Air'?", "'क्लीन अवर एयर' श्रेणी में अर्थशॉट पुरस्कार 2026 किस भारतीय को मिला?", listOf("Skyroot Aerospace", "Mahindra Last Mile Mobility", "Tata Power", "Ather Energy"), 1, "Won £1 million for electric 3-wheeler clean transport.", "महिंद्रा लास्ट माइल मोबिलिटी को £1 मिलियन पुरस्कार मिला।"),
        BilingualMcq("nov_q7", "Banking", "Which country became the 11th nation to activate India's UPI?", "भारत का UPI सक्रिय करने वाला 11वाँ देश कौन बना?", listOf("Qatar", "Uzbekistan", "Oman", "Kenya"), 1, "Uzbekistan became the 11th live international UPI country.", "उज़्बेकिस्तान 11वाँ सक्रिय देश बना।"),
        BilingualMcq("nov_q8", "Banking", "October 2026 gross GST collections crossed what milestone?", "अक्टूबर 2026 में सकल GST संग्रह किस स्तर के पार रहा?", listOf("₹1.82 lakh cr", "₹2.03 lakh cr", "₹2.31 lakh cr", "₹2.65 lakh cr"), 2, "Gross GST hit ₹2.31 lakh cr (+22.9% YoY), second highest ever.", "सकल GST ₹2.31 लाख करोड़ रहा।"),
        BilingualMcq("nov_q9", "Environment", "Where was COP31 held in November 2026?", "नवंबर 2026 में COP31 का आयोजन कहाँ हुआ?", listOf("Belém, Brazil", "Antalya, Türkiye", "Baku, Azerbaijan", "Nairobi, Kenya"), 1, "COP31 took place in Antalya, Türkiye (9–21 Nov 2026).", "COP31 अंताल्या (तुर्की) में आयोजित हुआ।"),
        BilingualMcq("nov_q10", "Awards", "Who won the Booker Prize 2026?", "बुकर पुरस्कार 2026 के विजेता कौन हैं?", listOf("Banu Mushtaq", "M. John Harrison", "Samantha Harvey", "Shehan Karunatilaka"), 1, "M. John Harrison won for 'The End of Everything'.", "एम. जॉन हैरिसन ने 'द एंड ऑफ एवरीथिंग' के लिए जीता।"),
        BilingualMcq("nov_q11", "Space", "ISRO launched which navigation satellite via GSLV-F18 to restore NavIC?", "ISRO ने NavIC बहाली हेतु GSLV-F18 से कौन-सा उपग्रह प्रक्षेपित किया?", listOf("NVS-01", "NVS-02", "NVS-03", "EOS-09"), 2, "NVS-03 restored the 4-satellite minimum NavIC constellation.", "NVS-03 प्रक्षेपित किया गया।"),
        BilingualMcq("nov_q12", "Sports", "Who became India's 100th Chess Grandmaster in November 2026?", "नवंबर 2026 में भारत के 100वें शतरंज ग्रैंडमास्टर कौन बने?", listOf("Pranesh M", "Anuj Shrivatri", "Vignesh Vermula", "Divya Deshmukh"), 1, "Anuj Shrivatri achieved the historic 100th GM title for India.", "अनुज श्रीवात्री भारत के 100वें ग्रैंडमास्टर बने।")
    )

    val lightningDrillBank: List<BilingualMcq> = (aug2026Quiz.take(5) + nov2026Quiz.take(5) + RssbCetGrad2026Catalog.practiceMcqs.take(10))

    val staticGkCharts: List<StaticGkPoster> = listOf(
        StaticGkPoster(
            "sgk_articles",
            "Must-Know Constitutional Articles",
            "भारतीय संविधान के अति-महत्वपूर्ण अनुच्छेद",
            listOf("Article", "Provision (EN)", "प्रावधान (हिंदी)"),
            listOf(
                listOf("Art 14", "Equality before Law", "विधि के समक्ष समता"),
                listOf("Art 17", "Abolition of Untouchability", "अस्पृश्यता का अंत"),
                listOf("Art 21 / 21A", "Right to Life / Education (6–14)", "प्राण एवं दैहिक स्वतंत्रता / शिक्षा अधिकार"),
                listOf("Art 32", "Constitutional Remedies (Heart & Soul)", "संवैधानिक उपचारों का अधिकार"),
                listOf("Art 40", "Organisation of Village Panchayats", "ग्राम पंचायतों का गठन"),
                listOf("Art 44", "Uniform Civil Code", "समान नागरिक संहिता"),
                listOf("Art 51A", "11 Fundamental Duties", "11 मूल कर्तव्य"),
                listOf("Art 110", "Money Bill", "धन विधेयक"),
                listOf("Art 280", "Finance Commission", "वित्त आयोग"),
                listOf("Art 324", "Election Commission of India", "भारत निर्वाचन आयोग"),
                listOf("Art 343", "Official Language Hindi (Devanagari)", "संघ की राजभाषा हिंदी"),
                listOf("Art 368", "Constitutional Amendment", "संविधान संशोधन शक्ति")
            )
        ),
        StaticGkPoster(
            "sgk_rivers",
            "Major Rivers & Iconic Dams (India & RJ)",
            "प्रमुख नदियाँ एवं बांध (भारत व राजस्थान)",
            listOf("Dam / Project", "River", "State / Key Fact"),
            listOf(
                listOf("Tehri Dam", "Bhagirathi", "Uttarakhand (Highest — 260.5 m)"),
                listOf("Hirakud Dam", "Mahanadi", "Odisha (Longest major dam)"),
                listOf("Bhakra Nangal", "Sutlej", "HP / Punjab (Gobind Sagar lake)"),
                listOf("Sardar Sarovar", "Narmada", "Gujarat (MP/MH/RJ share)"),
                listOf("Bisalpur Dam", "Banas", "Tonk, RJ (Jaipur-Ajmer drinking water)"),
                listOf("Rana Pratap Sagar", "Chambal", "Rawatbhata, RJ (Largest storage RJ)"),
                listOf("Mahi Bajaj Sagar", "Mahi", "Banswara, RJ (Longest dam in RJ)"),
                listOf("Jawai Dam", "Jawai", "Pali, RJ ('Amrit Sarovar' of Marwar)")
            )
        ),
        StaticGkPoster(
            "sgk_parks",
            "National Parks, Tiger Reserves & Ramsar Sites",
            "राष्ट्रीय उद्यान, बाघ अभयारण्य एवं रामसर स्थल",
            listOf("Site Name", "State", "Key Exam Tag"),
            listOf(
                listOf("Ranthambore", "Rajasthan", "Tiger Reserve • Trinetra Ganesh"),
                listOf("Keoladeo Ghana", "Rajasthan", "UNESCO + Ramsar • Siberian Crane"),
                listOf("Sambhar Lake", "Rajasthan", "Ramsar • Largest inland saline lake"),
                listOf("Desert NP", "Rajasthan", "Godawan (Great Indian Bustard)"),
                listOf("Glaw Lake", "Arunachal Pradesh", "101st Ramsar Site (Aug 2026)"),
                listOf("Kaziranga", "Assam", "UNESCO • One-horned Rhino"),
                listOf("Keibul Lamjao", "Manipur", "Only floating NP • Sangai deer"),
                listOf("Gir National Park", "Gujarat", "Only wild Asiatic Lions (891)")
            )
        ),
        StaticGkPoster(
            "sgk_dances",
            "Classical & Folk Dances (India & Rajasthan)",
            "शास्त्रीय एवं प्रमुख लोक नृत्य",
            listOf("Dance Form", "Region", "Exam Specialty"),
            listOf(
                listOf("Bharatanatyam", "Tamil Nadu", "Oldest classical form"),
                listOf("Kathak", "North India / UP", "Jaipur & Lucknow gharanas"),
                listOf("Kathakali / Mohiniyattam", "Kerala", "Expressive classical styles"),
                listOf("Sattriya", "Assam", "Srimanta Sankardeva (newest classical)"),
                listOf("Ghoomar", "Rajasthan", "State dance • Swai/Aath taali"),
                listOf("Kalbelia", "Rajasthan", "UNESCO Intangible Heritage (2010)"),
                listOf("Terah Taali", "Rajasthan", "Kamad community • Ramdevra fair"),
                listOf("Gair / Gavari", "Rajasthan", "Bhil community • Mewar region")
            )
        ),
        StaticGkPoster(
            "sgk_commissions",
            "Major Constitutional & Statutory Bodies",
            "प्रमुख संवैधानिक एवं वैधानिक आयोग",
            listOf("Body", "Type / Article", "Tenure / Note"),
            listOf(
                listOf("Election Commission", "Constitutional (324)", "6 yrs or 65 yrs age"),
                listOf("CAG of India", "Constitutional (148)", "Guardian of Public Purse"),
                listOf("Finance Commission", "Constitutional (280)", "16th FC headed by Arvind Panagariya"),
                listOf("UPSC / RPSC", "Constitutional (315)", "RPSC HQ: Ajmer (1949)"),
                listOf("NITI Aayog", "Executive (1 Jan 2015)", "PM is Chairperson"),
                listOf("NHRC / SHRC", "Statutory (1993 Act)", "Human rights protection"),
                listOf("Lokpal / Lokayukta", "Statutory (2013 / RJ 1973)", "Anti-corruption ombudsman")
            )
        )
    )

    val dailyVocabDeck: List<VocabDeckCard> = listOf(
        VocabDeckCard("vc1", "Synonym/Antonym", "Ubiquitous", "सर्वव्यापी", "Syn: Omnipresent, Pervasive • Ant: Rare, Scarce", "सब जगह पाया जाने वाला", "Smartphones have become ubiquitous in modern classrooms."),
        VocabDeckCard("vc2", "Synonym/Antonym", "Pragmatic", "व्यावहारिक", "Syn: Practical, Realistic • Ant: Idealistic, Impractical", "तथ्यों और व्यवहार पर आधारित", "A pragmatic study plan beats unrealistic 16-hour schedules."),
        VocabDeckCard("vc3", "Synonym/Antonym", "Ephemeral", "क्षणभंगुर", "Syn: Transient, Short-lived • Ant: Eternal, Permanent", "बहुत कम समय रहने वाला", "Social media fame is often ephemeral."),
        VocabDeckCard("vc4", "Synonym/Antonym", "Meticulous", "अति सूक्ष्म / सावधान", "Syn: Thorough, Careful • Ant: Careless, Sloppy", "हर बारीकी पर ध्यान देने वाला", "Meticulous revision ensures zero silly mistakes."),
        VocabDeckCard("vc5", "Idiom", "Burn the midnight oil", "रात-दिन मेहनत करना", "To study or work late into the night", "देर रात तक परिश्रम करना", "She burned the midnight oil to clear CET."),
        VocabDeckCard("vc6", "Idiom", "A blessing in disguise", "अप्रत्यक्ष वरदान", "Something good that initially seemed bad", "जो पहले बुरा लगे पर बाद में लाभदायक हो", "The extra month before the exam was a blessing in disguise."),
        VocabDeckCard("vc7", "Idiom", "Break the ice", "चुप्पी तोड़ना", "To initiate conversation in an awkward setting", "असहज माहौल में बातचीत शुरू करना", "A short warm-up quiz broke the ice in the group."),
        VocabDeckCard("vc8", "Idiom", "Once in a blue moon", "ईद का चाँद होना", "Very rarely", "कभी-कभार, अत्यंत दुर्लभ", "He visits his hometown once in a blue moon."),
        VocabDeckCard("vc9", "One-Word", "Omniscient", "सर्वज्ञ", "One who knows everything", "जो सब कुछ जानता हो", "No exam requires you to be omniscient, just consistent."),
        VocabDeckCard("vc10", "One-Word", "Altruist", "परोपकारी", "One who works selflessly for others' welfare", "निःस्वार्थ दूसरों का भला करने वाला", "The altruist donated books to rural libraries."),
        VocabDeckCard("vc11", "One-Word", "Fatalist", "भाग्यवादी", "One who believes all events are predetermined", "सब कुछ भाग्य पर छोड़ने वाला", "A serious aspirant trusts effort, not a fatalist mindset."),
        VocabDeckCard("vc12", "One-Word", "Infallible", "अचूक", "Incapable of making mistakes", "जिससे कभी भूल न हो", "Even top rankers admit no memory is infallible without revision."),
        VocabDeckCard("vc13", "Glossary", "Affidavit", "शपथ-पत्र", "Official written statement confirmed by oath", "न्यायालय या अधिकारी हेतु शपथ सहित लिखित कथन", "Attach a notarized affidavit with the application."),
        VocabDeckCard("vc14", "Glossary", "Gazette", "राजपत्र", "Official government publication of notifications & acts", "सरकारी अधिसूचनाएँ प्रकाशित करने वाला पत्र", "The rule enters force once published in the Gazette."),
        VocabDeckCard("vc15", "Glossary", "Quorum", "गणपूर्ति", "Minimum members required for a valid meeting", "बैठक वैध होने हेतु न्यूनतम सदस्य संख्या", "Lok Sabha quorum is 1/10th of total strength."),
        VocabDeckCard("vc16", "Glossary", "Endorsement", "पृष्ठांकन", "Official copy sent to concerned departments / approval note", "आदेश की प्रतिलिपि या पृष्ठ पर समर्थन टिप्पणी", "Send copies via endorsement to all district collectors."),
        VocabDeckCard("vc17", "Glossary", "Honorarium", "मानदेय", "Payment given for a professional service without fixed salary", "सम्मानजनक कार्य हेतु दिया जाने वाला पारिश्रमिक", "Guest faculty received an honorarium for the seminar."),
        VocabDeckCard("vc18", "Glossary", "Deputation", "प्रतिनियुक्ति", "Temporary assignment to another department or post", "एक विभाग से दूसरे विभाग में अस्थायी नियुक्ति", "He joined the commission on a 3-year deputation."),
        VocabDeckCard("vc19", "मुहावरे/लोकोक्तियाँ", "नौ दो ग्यारह होना", "Flee away quickly", "अर्थ: तुरंत भाग जाना", "प्रयोग: पुलिस को देखते ही चोर नौ दो ग्यारह हो गए।", "Exam trap: हमेशा वाक्य प्रयोग व सटीक अर्थ चुनें।"),
        VocabDeckCard("vc20", "मुहावरे/लोकोक्तियाँ", "आँख का तारा", "Very dear / beloved", "अर्थ: अत्यधिक प्रिय होना", "प्रयोग: रमेश अपने माता-पिता की आँख का तारा है।", "अति सामान्य RSSB/पटवारी प्रश्न।"),
        VocabDeckCard("vc21", "मुहावरे/लोकोक्तियाँ", "अधजल गगरी छलकत जाए", "Empty vessels make much noise", "अर्थ: ओछा आदमी अधिक दिखावा करता है", "प्रयोग: कम ज्ञान वाला व्यक्ति अधिक बोलता है।", "लोकोक्ति पूर्ण वाक्य होती है, मुहावरा वाक्यांश।"),
        VocabDeckCard("vc22", "मुहावरे/लोकोक्तियाँ", "काला अक्षर भैंस बराबर", "Totally illiterate", "अर्थ: बिल्कुल अनपढ़ व्यक्ति", "प्रयोग: उसके लिए तो यह पुस्तक काला अक्षर भैंस बराबर है।", "लोकोक्ति (Proverb)"),
        VocabDeckCard("vc23", "विलोम/पर्यायवाची", "जंगम × स्थावर", "Movable × Immovable", "विलोम युग्म (अति महत्वपूर्ण)", "जंगम = चल, स्थावर = अचल/स्थिर", "अक्सर CET व SI में पूछा जाता है।"),
        VocabDeckCard("vc24", "विलोम/पर्यायवाची", "कमल के पर्यायवाची", "Lotus synonyms", "पंकज, नीरज, जलज, सरोज, राजीव, अरविंद", "जल (ज) प्रत्यय = कमल; (द) = बादल; (धि) = समुद्र", "ट्रिक: जलज=कमल, जलद=बादल, जलधि=समुद्र।")
    )

    val pgdcaCodeWalkthroughs: List<CodeWalkthroughCard> = listOf(
        CodeWalkthroughCard(
            "pg_c_pal", "C",
            "Palindrome Number Check (C Practical)",
            "पैलिनड्रोम संख्या जाँच (C प्रोग्राम)",
            """#include <stdio.h>
int main() {
    int n = 121, orig = n, rev = 0, rem;
    while (n != 0) {
        rem = n % 10;          // Extract last digit
        rev = rev * 10 + rem;  // Build reversed number
        n = n / 10;            // Drop last digit
    }
    if (orig == rev) printf("%d is Palindrome", orig);
    else printf("%d is Not Palindrome", orig);
    return 0;
}""",
            "121 is Palindrome",
            "Stores original value in `orig` before the loop destroys `n`. `%` extracts remainder; integer `/` removes the last digit.",
            "वाइवा प्रश्न: मूल मान `orig` में क्यों बचाते हैं? क्योंकि लूप अंत में `n` को 0 कर देता है।"
        ),
        CodeWalkthroughCard(
            "pg_py_freq", "Python",
            "Word Frequency Counter (Dictionary)",
            "शब्द आवृत्ति गणक (Python)",
            """text = "sql python sql data python sql"
counts = {}
for word in text.split():
    counts[word] = counts.get(word, 0) + 1
for k, v in counts.items():
    print(f"{k}: {v}")""",
            "sql: 3\npython: 2\ndata: 1",
            "`split()` tokenizes on whitespace; `dict.get(key, 0)` avoids KeyError on first appearance.",
            "वाइवा प्रश्न: `get()` न हो तो क्या त्रुटि आएगी? KeyError।"
        ),
        CodeWalkthroughCard(
            "pg_sql_grp", "SQL",
            "Department Salary Report (GROUP BY + HAVING)",
            "विभागवार वेतन रिपोर्ट (SQL)",
            """SELECT dept_name, COUNT(*) AS emp_cnt,
       ROUND(AVG(salary), 2) AS avg_sal
FROM employees
GROUP BY dept_name
HAVING AVG(salary) > 35000
ORDER BY avg_sal DESC;""",
            "IT | 12 | 52400.00\nFinance | 6 | 41800.00",
            "`WHERE` filters rows BEFORE grouping; `HAVING` filters grouped aggregates AFTER `GROUP BY`.",
            "वाइवा प्रश्न: WHERE और HAVING में अंतर? HAVING समूह (aggregate) पर लगता है।"
        ),
        CodeWalkthroughCard(
            "pg_html_tbl", "HTML/CSS",
            "Semantic Responsive Table Layout",
            "HTML/CSS तालिका एवं स्टाइलिंग",
            """<style>
  table { border-collapse: collapse; width: 100%; }
  th, td { border: 1px solid #888; padding: 8px; }
  th { background: #1e3a5f; color: #fff; }
</style>
<table>
  <tr><th>Roll</th><th>Name</th><th>Marks</th></tr>
  <tr><td>101</td><td>Aarav</td><td>88</td></tr>
</table>""",
            "Clean bordered 3-column table with navy header row.",
            "`border-collapse: collapse` merges double borders into crisp single grid lines.",
            "वाइवा प्रश्न: `<th>` और `<td>` में अंतर? `<th>` हेडर (बोल्ड व केंद्रित) है।"
        )
    )

    val blisCallNumberDrills: List<CallNumberDrillItem> = listOf(
        CallNumberDrillItem(
            "blis_ddc_1", "DDC",
            "History of India (DDC 19th/23rd Ed.)",
            "भारत का इतिहास (DDC वर्गीकरण)",
            "Build the DDC class number for 'History of India'.",
            listOf("Main Class 900 = History & Geography", "950 = History of Asia", "Area Table T2 — 54 = India → add to 950"),
            "954",
            "900 इतिहास, 950 एशिया, 954 भारत।"
        ),
        CallNumberDrillItem(
            "blis_ddc_2", "DDC",
            "Dictionary of Physics (DDC Standard Subdivisions)",
            "भौतिकी का शब्दकोश (DDC मानक उपविभाग)",
            "Combine Physics base number with Dictionary subdivision (-03).",
            listOf("530 = Physics", "Table 1 Standard Subdivision -03 = Dictionaries/Encyclopedias", "Remove trailing zero before adding -03"),
            "530.3",
            "530 (भौतिकी) + -03 (शब्दकोश) = 530.3।"
        ),
        CallNumberDrillItem(
            "blis_ddc_3", "DDC",
            "Library Science in India",
            "भारत में पुस्तकालय विज्ञान (DDC)",
            "Build DDC number for Library & Information Science in India.",
            listOf("020 = Library & Information Sciences", "Standard Subdivision -09 = Historical & Geographic treatment", "T2 Area for India = 54"),
            "020.954",
            "020 + .9 (भौगोलिक) + 54 (भारत) = 020.954।"
        ),
        CallNumberDrillItem(
            "blis_cc_1", "CC",
            "Agriculture of Rice in India, 2026 (Colon Classification)",
            "भारत में धान की कृषि, 2026 (CC 6th Ed.)",
            "Apply PMEST formula: Main Class J (Agriculture) + [P] Crop 381 (Rice) + [S] India 44 + [T] 2026 (Q26).",
            listOf("Main Class = J (Agriculture)", "[P] Personality = 381 (Rice)", "[S] Space = .44 (India, dot connector)", "[T] Time = 'Q26 (single inverted comma)"),
            "J381.44'Q26",
            "PMEST योजक चिह्न: [P] सीधे, [M] ; , [E] : , [S] . , [T] ' ।"
        ),
        CallNumberDrillItem(
            "blis_cc_2", "CC",
            "Classification in University Libraries (Colon Classification)",
            "विश्वविद्यालय पुस्तकालयों में वर्गीकरण (CC 6th Ed.)",
            "Main Class 2 (Library Science) + [P] 34 (University) + [E] :51 (Classification).",
            listOf("Main Class = 2 (Library Science)", "[P] University Library = 34", "[E] Energy facet Classification = :51"),
            "234:51",
            "पुस्तकालय विज्ञान (2), विश्वविद्यालय (34), वर्गीकरण ऊर्जा पक्ष (:51)।"
        )
    )
}
