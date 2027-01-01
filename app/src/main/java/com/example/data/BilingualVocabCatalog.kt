package com.example.data

object BilingualVocabCatalog {

    val cards: List<VocabDeckCard> = SmartRevisionCatalogs.dailyVocabDeck + listOf(
        // Extra Synonyms & Antonyms (English + हिंदी)
        VocabDeckCard("vc25", "Synonym/Antonym", "Benevolent", "परोपकारी / दयालु", "Syn: Kind, Generous, Altruistic • Ant: Malevolent, Cruel", "दूसरों के कल्याण की इच्छा रखने वाला", "The benevolent donor funded free libraries in every village."),
        VocabDeckCard("vc26", "Synonym/Antonym", "Candid", "स्पष्टवादी / निष्कपट", "Syn: Frank, Honest, Blunt • Ant: Deceptive, Evasive", "बिना छिपाए सच बोलने वाला", "His candid feedback helped me fix my exam weaknesses."),
        VocabDeckCard("vc27", "Synonym/Antonym", "Diligent", "परिश्रमी / मेहनती", "Syn: Hardworking, Industrious • Ant: Lazy, Negligent", "लगातार मन लगाकर कार्य करने वाला", "Diligent revision beats last-minute cramming."),
        VocabDeckCard("vc28", "Synonym/Antonym", "Ambiguous", "अस्पष्ट / द्विअर्थी", "Syn: Unclear, Vague, Equivocal • Ant: Clear, Explicit", "जिसके एक से अधिक अर्थ निकलें", "Avoid ambiguous statements in official letters."),
        VocabDeckCard("vc29", "Synonym/Antonym", "Resilient", "लचीला / जुझारू", "Syn: Tough, Adaptable, Hardy • Ant: Fragile, Weak", "कठिन समय के बाद शीघ्र संभल जाने वाला", "Resilient students bounce back stronger after one mock setback."),
        VocabDeckCard("vc30", "Synonym/Antonym", "Lucid", "सरल / स्पष्ट", "Syn: Clear, Coherent, Plain • Ant: Obscure, Confusing", "आसानी से समझ में आने वाला", "Her notes explain constitutional articles in lucid language."),
        VocabDeckCard("vc31", "Synonym/Antonym", "Abundant", "प्रचुर / भरपूर", "Syn: Plentiful, Ample, Copious • Ant: Scarce, Meagre", "बहुत अधिक मात्रा में उपलब्ध", "Western Rajasthan now has abundant solar energy potential."),
        VocabDeckCard("vc32", "Synonym/Antonym", "Frugal", "मितव्ययी / कम खर्च करने वाला", "Syn: Thrifty, Economical • Ant: Extravagant, Lavish", "समझदारी से सीमित खर्च करने वाला", "Frugal living helped her save for competitive exam books."),

        // Extra Idioms & Phrases
        VocabDeckCard("vc33", "Idiom", "Hit the nail on the head", "सटीक बात कहना", "To describe exactly what is causing a situation or problem", "बिल्कुल सही और सटीक निष्कर्ष देना", "The mentor hit the nail on the head about my time management."),
        VocabDeckCard("vc34", "Idiom", "Bite the bullet", "कठिन निर्णय का सामना करना", "To endure a painful or difficult situation with courage", "मजबूरी या साहस से कठिन कार्य करना", "He bit the bullet and revised all Maths formulas in one weekend."),
        VocabDeckCard("vc35", "Idiom", "A piece of cake", "बाएँ हाथ का खेल", "Something very easy to do", "अत्यंत सरल कार्य", "After solving 50 sets, the mock test felt like a piece of cake."),
        VocabDeckCard("vc36", "Idiom", "Leave no stone unturned", "कोई कसर न छोड़ना", "To try every possible method to achieve a goal", "सफलता के लिए हर संभव प्रयास करना", "She left no stone unturned for the RSSB CET 2026 exam."),

        // Extra One-Word Substitutions
        VocabDeckCard("vc37", "One-Word", "Philanthropist", "मानवता प्रेमी / लोकोपकारी", "A person who promotes human welfare through charity", "धन व प्रयास से मानव कल्याण करने वाला", "The philanthropist built hostels for rural aspirants."),
        VocabDeckCard("vc38", "One-Word", "Anonymous", "अनाम / गुमनाम", "Without a known name or author", "जिसका नाम या पहचान ज्ञात न हो", "The office received an anonymous complaint about unfair means."),
        VocabDeckCard("vc39", "One-Word", "Stoic", "सहनशील / स्थितप्रज्ञ", "One who endures pain or hardship without complaining", "सुख-दुख में समान रहने वाला व्यक्ति", "A stoic temperament keeps exam-hall panic away."),
        VocabDeckCard("vc40", "One-Word", "Manuscript", "पांडुलिपि", "A handwritten document, book, or original text", "हाथ से लिखी हुई मूल कृति", "Ancient manuscripts are preserved in Rajasthan archives."),

        // Extra Official & Technical Glossary (RSSB CET 2026 PDF)
        VocabDeckCard("vc41", "Glossary", "Notification", "अधिसूचना", "Official public announcement published in the Government Gazette", "राजपत्र में प्रकाशित सरकारी सूचना", "The recruitment notification specifies 150 MCQs."),
        VocabDeckCard("vc42", "Glossary", "Circular", "परिपत्र", "Single official directive distributed to multiple subordinate offices", "एक साथ अनेक कार्यालयों को भेजा गया आदेश", "Issue a circular clarifying Option E OMR rules."),
        VocabDeckCard("vc43", "Glossary", "Tender", "निविदा", "Formal written bid inviting offers for supply or construction work", "वस्तु या कार्य आपूर्ति हेतु आमंत्रित सीलबंद बोली", "Open the sealed tender bids on Friday at 3 PM."),
        VocabDeckCard("vc44", "Glossary", "Memorandum", "ज्ञापन", "Internal written note or formal summary submitted to an authority", "विभागीय सूचना या अधिकारी को दिया गया लिखित पत्र", "Submit a memorandum requesting extended library hours."),
        VocabDeckCard("vc45", "Glossary", "Disbursement", "संवितरण", "Official release or payout of allocated funds/scholarships", "सरकारी धनराशि या छात्रवृत्ति का विधिवत वितरण", "Direct Benefit Transfer speeds up scholarship disbursement."),
        VocabDeckCard("vc46", "Glossary", "Statutory", "वैधानिक / संविधिक", "Created, required, or governed by an Act of Parliament/Assembly", "संसद या विधानसभा के अधिनियम द्वारा स्थापित", "NHRC is a statutory body under the 1993 Act."),

        // Extra हिंदी मुहावरे एवं लोकोक्तियाँ
        VocabDeckCard("vc47", "मुहावरे/लोकोक्तियाँ", "ऊँट के मुँह में जीरा", "A drop in the ocean", "अर्थ: आवश्यकता से बहुत कम वस्तु मिलना", "प्रयोग: सौ छात्रों के लिए केवल पाँच पुस्तकें ऊँट के मुँह में जीरा हैं।", "Exam note: अपर्याप्त मात्रा दर्शाने वाला मुहावरा।"),
        VocabDeckCard("vc48", "मुहावरे/लोकोक्तियाँ", "गागर में सागर भरना", "Say much in few words", "अर्थ: थोड़े शब्दों में बहुत बड़ा भाव कह देना", "प्रयोग: बिहारी ने अपने दोहों में गागर में सागर भर दिया।", "अति महत्वपूर्ण RSSB/SI मुहावरा।"),
        VocabDeckCard("vc49", "मुहावरे/लोकोक्तियाँ", "अंगूर खट्टे होना", "Sour grapes", "अर्थ: किसी वस्तु के न मिलने पर उसे बुरा बताना", "प्रयोग: परीक्षा में चयन न होने पर कहना कि नौकरी बेकार है — अंगूर खट्टे होना है।", "लोकोक्ति (संपूर्ण वाक्य)।"),
        VocabDeckCard("vc50", "मुहावरे/लोकोक्तियाँ", "दूध का दूध पानी का पानी", "Fair and exact justice", "अर्थ: एकदम सही और निष्पक्ष न्याय करना", "प्रयोग: न्यायाधीश ने तथ्यों से दूध का दूध पानी का पानी कर दिया।", "न्याय व सच्चाई के लिए प्रयुक्त।"),

        // Extra हिंदी विलोम, पर्यायवाची एवं अनेकार्थक
        VocabDeckCard("vc51", "विलोम/पर्यायवाची", "आर्द्र × शुष्क", "Wet / Humid × Dry", "विलोम युग्म (मौसम/भूगोल व हिंदी)", "आर्द्र = गीला/नम, शुष्क = सूखा", "शुद्ध वर्तनी ध्यान रखें: 'आर्द्र'।"),
        VocabDeckCard("vc52", "विलोम/पर्यायवाची", "अर्वाचीन × प्राचीन", "Modern × Ancient", "विलोम युग्म (अक्सर पूछा जाता है)", "अर्वाचीन = आधुनिक/नवीन, प्राचीन = पुराना", "Trap: 'अर्वाचीन' का अर्थ पुराना नहीं, नया होता है!"),
        VocabDeckCard("vc53", "विलोम/पर्यायवाची", "अग्नि के पर्यायवाची", "Fire synonyms", "अनल, पावक, दहन, हुताशन, कृशानु, वैश्वानर", "सावधानी: अनल = आग, अनिल = हवा!", "युग्म-शब्द परीक्षा में अति प्रसिद्ध।"),
        VocabDeckCard("vc54", "विलोम/पर्यायवाची", "सूर्य के पर्यायवाची", "Sun synonyms", "रवि, भानु, भास्कर, दिवाकर, दिनकर, अर्क, आदित्य", "अंशुमाली व प्रभाकर भी सूर्य के पर्यायवाची हैं।", "छंद व पर्यायवाची दोनों में उपयोगी।"),
        VocabDeckCard("vc55", "विलोम/पर्यायवाची", "अनेकार्थक: कर", "Homonym: 'Kar'", "अर्थ: हाथ, टैक्स (कर), किरण, हाथी की सूँड़", "प्रसंग के अनुसार अलग-अलग अर्थ देने वाला शब्द।", "CET 2026 पाठ्यक्रम में 'अनेकार्थक शब्द' शामिल है।"),
        VocabDeckCard("vc56", "विलोम/पर्यायवाची", "अनेकार्थक: कनक", "Homonym: 'Kanak'", "अर्थ: सोना (स्वर्ण), धतूरा, गेहूँ", "उदा: 'कनक कनक ते सौ गुनी...' (यमक अलंकार)।", "संदर्भ-आधारित बहुअर्थी शब्द।")
    )

    val quizMcqs: List<BilingualMcq> = listOf(
        BilingualMcq("vq1", "Synonym", "Choose the closest synonym of 'Pragmatic'.", "'Pragmatic' का सही समानार्थी (पर्यायवाची) शब्द चुनें।", listOf("Idealistic", "Practical", "Careless", "Rare"), 1, "Pragmatic means practical and realistic.", "Pragmatic = व्यावहारिक / यथार्थवादी।"),
        BilingualMcq("vq2", "Antonym", "Choose the antonym of 'Ephemeral'.", "'Ephemeral' (क्षणभंगुर) का विलोम शब्द क्या है?", listOf("Short-lived", "Eternal", "Fragile", "Ambiguous"), 1, "Ephemeral means short-lived; its opposite is eternal/permanent.", "क्षणभंगुर का विलोम शाश्वत (Eternal) है।"),
        BilingualMcq("vq3", "Glossary", "What is the official Hindi equivalent of 'Endorsement'?", "'Endorsement' का मानक हिंदी पारिभाषिक शब्द क्या है?", listOf("निविदा", "पृष्ठांकन", "गणपूर्ति", "मानदेय"), 1, "Endorsement = पृष्ठांकन; Tender = निविदा; Quorum = गणपूर्ति; Honorarium = मानदेय।", "Endorsement का सही कार्यालयी अर्थ 'पृष्ठांकन' है।"),
        BilingualMcq("vq4", "Glossary", "What is the official English term for 'परिपत्र'?", "'परिपत्र' के लिए मानक अंग्रेज़ी शब्द क्या है?", listOf("Gazette", "Circular", "Affidavit", "Notification"), 1, "A Circular (परिपत्र) sends the same official order to multiple offices.", "परिपत्र = Circular (अधिसूचना = Notification)।"),
        BilingualMcq("vq5", "One-Word", "One who knows everything is called:", "जो सब कुछ जानता हो, उसके लिए एक शब्द क्या है?", listOf("Altruist", "Omniscient", "Stoic", "Fatalist"), 1, "Omniscient = सर्वज्ञ; Altruist = परोपकारी।", "सब कुछ जानने वाला = सर्वज्ञ (Omniscient)।"),
        BilingualMcq("vq6", "Idiom", "What does 'Burn the midnight oil' mean?", "'Burn the midnight oil' मुहावरे का अर्थ क्या है?", listOf("Waste electricity", "Study/work late at night", "Argue loudly", "Quit early"), 1, "It means studying or working diligently late into the night.", "अर्थ: रात-दिन / देर रात तक मेहनत करना।"),
        BilingualMcq("vq7", "हिंदी विलोम", "'जंगम' शब्द का सही विलोम क्या है?", "Choose the correct antonym of 'जंगम'.", listOf("स्थावर", "चंचल", "सूक्ष्म", "नवीन"), 0, "जंगम (movable) × स्थावर (immovable).", "जंगम का सटीक विलोम 'स्थावर' है।"),
        BilingualMcq("vq8", "हिंदी विलोम", "'अर्वाचीन' का विलोम शब्द कौन-सा है?", "What is the antonym of 'अर्वाचीन' (modern)?", listOf("आधुनिक", "प्राचीन", "नवीन", "नूतन"), 1, "अर्वाचीन means modern; its opposite is प्राचीन (ancient).", "अर्वाचीन (नया) का विलोम प्राचीन (पुराना) है।"),
        BilingualMcq("vq9", "शब्द युग्म", "'अनल' और 'अनिल' का सही अर्थ युग्म कौन-सा है?", "Identify the correct meaning pair for 'अनल – अनिल'.", listOf("हवा – आग", "आग – हवा", "जल – बादल", "सूर्य – चंद्र"), 1, "अनल = आग (fire); अनिल = हवा (wind).", "अनल (आग) और अनिल (हवा) — अति प्रसिद्ध परीक्षा युग्म।"),
        BilingualMcq("vq10", "मुहावरा", "'गागर में सागर भरना' मुहावरे का सही अर्थ है:", "Choose the meaning of 'गागर में सागर भरना'.", listOf("पानी बर्बाद करना", "थोड़े शब्दों में बहुत कुछ कह देना", "बड़ा झूठ बोलना", "चुप हो जाना"), 1, "Expressing deep meaning concisely in few words.", "कम शब्दों में गहन भाव व्यक्त करना।")
    )
}
