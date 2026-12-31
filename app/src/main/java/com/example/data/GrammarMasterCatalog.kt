package com.example.data

enum class GrammarLanguage(val label: String) {
    ALL("All (28)"),
    HINDI("हिंदी व्याकरण (14)"),
    ENGLISH("English Grammar (14)")
}

data class GrammarTopic(
    val id: String,
    val language: GrammarLanguage,
    val number: Int,
    val titleEn: String,
    val titleHi: String,
    val ruleSummaryEn: String,
    val ruleSummaryHi: String,
    val subtopics: List<String>,
    val examples: List<String>,
    val examTraps: List<String>,
    val practiceQ: String,
    val practiceQHi: String,
    val practiceOptions: List<String>,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationHi: String
)

object GrammarMasterCatalog {

    val topics: List<GrammarTopic> = listOf(
        // ==================== HINDI GRAMMAR (14 FULL TOPICS) ====================
        GrammarTopic(
            id = "hg_01", language = GrammarLanguage.HINDI, number = 1,
            titleEn = "Phonology & Place of Articulation (Varn Vichar)",
            titleHi = "वर्ण विचार एवं उच्चारण स्थान",
            ruleSummaryEn = "Hindi has 52 standard letters: 11 vowels (Swar), 33 core consonants (Vyanjan), 2 Ayogvah (अं, अः), 4 conjuncts (क्ष, त्र, ज्ञ, श्र), and 2 Utkshipt (ड़, ढ़).",
            ruleSummaryHi = "मानक हिंदी वर्णमाला में 52 वर्ण हैं: 11 स्वर, 33 मूल व्यंजन, 2 अयोगवाह (अं, अः), 4 संयुक्त व्यंजन (क्ष, त्र, ज्ञ, श्र) तथा 2 उत्क्षिप्त (ड़, ढ़)।",
            subtopics = listOf(
                "स्वर भेद: ह्रस्व (अ, इ, उ, ऋ), दीर्घ (आ, ई, ऊ, ए, ऐ, ओ, औ), प्लुत (ओ३म्)।",
                "उच्चारण स्थान (Place): कंठ्य (क वर्ग, अ/आ/ह) • तालव्य (च वर्ग, इ/ई/य/श) • मूर्धन्य (ट वर्ग, ऋ/र/ष) • दंत्य (त वर्ग, ल/स) • ओष्ठ्य (प वर्ग, उ/ऊ)।",
                "प्राणत्व: अल्पप्राण (1, 3, 5 + य र ल व) | महाप्राण (2, 4 + श ष स ह)।",
                "घोषत्व: अघोष (1, 2 + श ष स) | सघोष (3, 4, 5 + सभी स्वर + य र ल व ह)।"
            ),
            examples = listOf(
                "क्ष = क् + ष | त्र = त् + र | ज्ञ = ज् + ञ | श्र = श् + र",
                "अनुस्वार (ं) = कंठ/नासिक्य | विसर्ग (ः) = कंठ्य ('ह' ध्वनि)",
                "व = दन्तोष्ठ्य | ए, ऐ = कंठतालव्य | ओ, औ = कंठोष्ठ्य"
            ),
            examTraps = listOf(
                "'अं' और 'अः' स्वर नहीं बल्कि अयोगवाह हैं। 'ह' महाप्राण एवं सघोष है।"
            ),
            practiceQ = "Which pair correctly splits the conjunct consonant 'ज्ञ'?",
            practiceQHi = "संयुक्त व्यंजन 'ज्ञ' का सही वर्ण-विच्छेद कौन सा है?",
            practiceOptions = listOf("ग् + य", "ज् + ञ", "ज + न", "ग् + ञ"),
            correctIndex = 1,
            explanationEn = "ज्ञ is formed by combining half ज् with ञ.",
            explanationHi = "'ज्ञ' का निर्माण ज् + ञ के योग से होता है।"
        ),
        GrammarTopic(
            id = "hg_02", language = GrammarLanguage.HINDI, number = 2,
            titleEn = "Word Classification (Shabd Vichar)",
            titleHi = "शब्द विचार (तत्सम, तद्भव, देशज, विदेशी, रूढ़-योगरूढ़)",
            ruleSummaryEn = "Words are classified by Origin (Tatsam, Tadbhav, Deshaj, Videshi), Formation (Rudh, Yaugik, Yogrudh), and Changeability (Vikari, Avikari).",
            ruleSummaryHi = "शब्दों का वर्गीकरण उत्पत्ति (तत्सम, तद्भव, देशज, विदेशी), रचना (रूढ़, यौगिक, योगरूढ़) एवं प्रयोग (विकारी, अविकारी) के आधार पर किया जाता है।",
            subtopics = listOf(
                "तत्सम (Sanskrit original) → तद्भव (Hindi evolved): अग्नि → आग, दुग्ध → दूध, सूर्य → सूरज, हस्त → हाथ, रात्रि → रात।",
                "देशज (Native): लोटा, पगड़ी, झोपड़ी, खिड़की, थैला, चप्पल।",
                "विदेशी (Loan): अरबी (अदालत, किताब, कानून), फारसी (आसमान, गुलाब, ज़मीन), तुर्की (कैंची, चाकू, तोप), पुर्तगाली (अलमारी, कमरा, साबुन, बाल्टी), अंग्रेजी (स्टेशन, डॉक्टर)।",
                "रूढ़ (fixed meaning: जल, घर) | यौगिक (compound: पाठशाला, विद्यालय) | योगरूढ़ (special 3rd meaning: पंकज = कमल, दशानन = रावण)।"
            ),
            examples = listOf(
                "कर्पूर (तत्सम) → कपूर (तद्भव) | अश्रु → आँसू | घृत → घी | आम्र → आम",
                "संकर शब्द (Hybrid): रेलगाड़ी (English + Hindi), वर्षगाँठ (Sanskrit + Hindi), सीलबंद (English + Persian)"
            ),
            examTraps = listOf(
                "लगभग सभी बहुव्रीहि समास शब्द रचना की दृष्टि से 'योगरूढ़' होते हैं। 'चंद्रबिंदु (ँ)' वाले शब्द प्रायः तद्भव होते हैं।"
            ),
            practiceQ = "Which of these is a 'Yogrudh' (योगरूढ़) word?",
            practiceQHi = "निम्न में से कौन सा शब्द 'योगरूढ़' है?",
            practiceOptions = listOf("पाठशाला / Pathshala", "जल / Jal", "पंकज / Pankaj", "हिमालय / Himalaya"),
            correctIndex = 2,
            explanationEn = "'पंकज' means born in mud, specifically denoting Lotus (3rd meaning).",
            explanationHi = "'पंकज' (कीचड़ में जन्मा) विशेष रूप से कमल के लिए रूढ़ हो गया है।"
        ),
        GrammarTopic(
            id = "hg_03", language = GrammarLanguage.HINDI, number = 3,
            titleEn = "Declinable Parts (Sangya, Sarvanam, Visheshan, Kriya)",
            titleHi = "विकारी शब्द: संज्ञा, सर्वनाम, विशेषण एवं क्रिया",
            ruleSummaryEn = "Vikari words change form with gender, number, and case: Noun (5 types), Pronoun (6 types), Adjective (4 types), Verb (Transitive/Intransitive).",
            ruleSummaryHi = "वे शब्द जिनमें लिंग, वचन और कारक के कारण परिवर्तन हो: संज्ञा (5 भेद), सर्वनाम (6 भेद), विशेषण (4 भेद), क्रिया (अकर्मक/सकर्मक)।",
            subtopics = listOf(
                "संज्ञा: व्यक्तिवाचक (राम, जयपुर), जातिवाचक (नदी, बालक), भाववाचक (मिठास, बुढ़ापा), समूहवाचक (सेना, कक्षा), द्रव्यवाचक (सोना, दूध)।",
                "सर्वनाम (6 भेद): पुरुषवाचक (मैं, तुम, वह), निश्चयवाचक (यह, वह), अनिश्चयवाचक (कोई, कुछ), संबंधवाचक (जो-सो), प्रश्नवाचक (कौन, क्या), निजवाचक (स्वयं, आप)।",
                "विशेषण (4 भेद): गुणवाचक (लाल, ईमानदार), संख्यावाचक (दो, कई), परिमाणवाचक (दो किलो, थोड़ा), सार्वनामिक (यह घर)।",
                "क्रिया: सकर्मक (कर्म सहित: राम आम खाता है) | अकर्मक (कर्म रहित: बच्चा सोता है) | प्रेरणार्थक (पढ़वाना) | पूर्वकालिक (खाकर)।"
            ),
            examples = listOf(
                "भाववाचक संज्ञा निर्माण: मीठा → मिठास | बूढ़ा → बुढ़ापा | लड़का → लड़कपन | लिखना → लिखावट",
                "प्रविशेषण (Adverb modifying adj): 'राम बहुत तेज दौड़ता है' → 'बहुत' प्रविशेषण है।"
            ),
            examTraps = listOf(
                "क्रिया से पहले 'क्या/किसे' पूछने पर उत्तर मिले तो सकर्मक, न मिले तो अकर्मक। जैसे 'पक्षी उड़ते हैं' = अकर्मक।"
            ),
            practiceQ = "Which type of noun is 'मिठास' (sweetness)?",
            practiceQHi = "'मिठास' शब्द किस प्रकार की संज्ञा है?",
            practiceOptions = listOf("जातिवाचक", "व्यक्तिवाचक", "भाववाचक", "द्रव्यवाचक"),
            correctIndex = 2,
            explanationEn = "मिठास expresses an abstract quality felt, not touched.",
            explanationHi = "मिठास एक अमूर्त भाव/गुण है, अतः यह भाववाचक संज्ञा है।"
        ),
        GrammarTopic(
            id = "hg_04", language = GrammarLanguage.HINDI, number = 4,
            titleEn = "Indeclinable Words (Avyay / Avikari)",
            titleHi = "अव्यय / अविकारी शब्द एवं निपात",
            ruleSummaryEn = "Avikari words never change form regardless of gender, number, or tense: Adverb, Preposition, Conjunction, Interjection, and Nipat.",
            ruleSummaryHi = "लिंग, वचन या काल के कारण जिनमें कोई परिवर्तन नहीं होता: क्रियाविशेषण, संबंधबोधक, समुच्चयबोधक, विस्मयादिबोधक तथा निपात।",
            subtopics = listOf(
                "क्रियाविशेषण (4): कालवाचक (कल, अभी), स्थानवाचक (यहाँ, भीतर), परिमाणवाचक (अधिक, कम), रीतिवाचक (धीरे, अचानक)।",
                "संबंधबोधक: के ऊपर, के बिना, के साथ, की ओर।",
                "समुच्चयबोधक: और, तथा, लेकिन, परंतु, क्योंकि, इसलिए।",
                "विस्मयादिबोधक: अरे!, वाह!, शाबाश!, हाय! | निपात (Emphasis): ही, भी, तो, तक, मात्र।"
            ),
            examples = listOf(
                "'राम ही जाएगा।' — 'ही' बलदायक निपात है।",
                "'वह धीरे-धीरे चलता है।' — 'धीरे-धीरे' रीतिवाचक क्रियाविशेषण है।"
            ),
            examTraps = listOf(
                "निपात वाक्य में किसी पद पर विशेष बल देने के लिए आते हैं; ये पूर्ण वाक्य-घटक नहीं होते पर अर्थ बदल देते हैं ('मैंने ही देखा' vs 'मैंने देखा ही')।"
            ),
            practiceQ = "In 'मैं भी कल जयपुर जाऊँगा', what is the word 'भी'?",
            practiceQHi = "'मैं भी कल जयपुर जाऊँगा' वाक्य में 'भी' शब्द क्या है?",
            practiceOptions = listOf("संज्ञा", "निपात", "सर्वनाम", "विशेषण"),
            correctIndex = 1,
            explanationEn = "'भी' adds emphasis without changing form — it is a Nipat (निपात).",
            explanationHi = "'भी' बल देने वाला अव्यय (निपात) है।"
        ),
        GrammarTopic(
            id = "hg_05", language = GrammarLanguage.HINDI, number = 5,
            titleEn = "Gender, Number, Case & Tense (Ling, Vachan, Karak, Kaal)",
            titleHi = "लिंग, वचन, कारक (8 विभक्ति) एवं काल",
            ruleSummaryEn = "Hindi has 2 genders (Pullling/Striling), 2 numbers (Ekvachan/Bahuvachan), 8 Cases (Karak), and 3 Tenses (Bhoot, Vartaman, Bhavishya).",
            ruleSummaryHi = "हिंदी में 2 लिंग (पुल्लिंग, स्त्रीलिंग), 2 वचन (एकवचन, बहुवचन), 8 कारक एवं 3 काल (भूत, वर्तमान, भविष्यत्) होते हैं।",
            subtopics = listOf(
                "कारक चिह्न: कर्ता (ने) • कर्म (को) • करण (से/द्वारा - साधन) • संप्रदान (को/के लिए) • अपादान (से - अलग होने पर) • संबंध (का/के/की) • अधिकरण (में/पर) • संबोधन (हे/अरे!)।",
                "सदैव बहुवचन: आँसू, प्राण, दर्शन, हस्ताक्षर, बाल, लोग, होश।",
                "सदैव एकवचन: पानी, दूध, जनता, भीड़, वर्षा, हवा, आग, सोना।",
                "भूतकाल (6): सामान्य, आसन्न, पूर्ण, अपूर्ण, संदिग्ध, हेतुहेतुमद्भूत (यदि पढ़ते तो पास होते)।"
            ),
            examples = listOf(
                "'पेड़ से पत्ता गिरा।' → अपादान कारक (अलगाव) | 'पेन से लिखा।' → करण कारक (साधन)।",
                "'राजा ने गरीब को कंबल दिया।' → संप्रदान कारक (दान के अर्थ में 'को')।"
            ),
            examTraps = listOf(
                "डरने, तुलना करने, निकलने या अलग होने के भाव में सदैव अपादान कारक ('से') होता है (जैसे 'राम श्याम से अच्छा है')।"
            ),
            practiceQ = "Which Karak is used in 'गंगा हिमालय से निकलती है'?",
            practiceQHi = "'गंगा हिमालय से निकलती है' वाक्य में कौन सा कारक है?",
            practiceOptions = listOf("करण कारक", "अपादान कारक", "संप्रदान कारक", "अधिकरण कारक"),
            correctIndex = 1,
            explanationEn = "Originating/separating from Himalaya indicates Apadan Karak.",
            explanationHi = "हिमालय से अलग होने/निकलने का भाव है, अतः अपादान कारक होगा।"
        ),
        GrammarTopic(
            id = "hg_06", language = GrammarLanguage.HINDI, number = 6,
            titleEn = "Voice in Hindi (Vachya)",
            titleHi = "वाच्य: कर्तृवाच्य, कर्मवाच्य एवं भाववाच्य",
            ruleSummaryEn = "Vachya indicates whether the verb agrees with Subject (Kartri), Object (Karma), or expresses pure action/state (Bhav).",
            ruleSummaryHi = "क्रिया का रूपांतरण कर्ता के अनुसार (कर्तृवाच्य), कर्म के अनुसार (कर्मवाच्य) या भाव की प्रधानता के अनुसार (भाववाच्य) होता है।",
            subtopics = listOf(
                "कर्तृवाच्य: कर्ता प्रधान (राम पुस्तक पढ़ता है)। सकर्मक व अकर्मक दोनों संभव।",
                "कर्मवाच्य: कर्म प्रधान, 'से/के द्वारा' प्रयुक्त (राम के द्वारा पुस्तक पढ़ी जाती है)। केवल सकर्मक।",
                "भाववाच्य: अकर्मक क्रिया, प्रायः नकारात्मक, पुल्लिंग एकवचन (मुझसे चला नहीं जाता)।"
            ),
            examples = listOf(
                "सीता गाना गाती है (कर्तृ) → सीता से गाना गाया जाता है (कर्म)।",
                "बच्चा सोता है (कर्तृ) → बच्चे से सोया जाता है (भाव)।"
            ),
            examTraps = listOf(
                "भाववाच्य में क्रिया सदैव अन्य पुरुष, पुल्लिंग, एकवचन होती है।"
            ),
            practiceQ = "Identify the Vachya in 'मुझसे अब खड़ा नहीं हुआ जाता'?",
            practiceQHi = "'मुझसे अब खड़ा नहीं हुआ जाता' वाक्य में कौन सा वाच्य है?",
            practiceOptions = listOf("कर्तृवाच्य", "कर्मवाच्य", "भाववाच्य", "कोई नहीं"),
            correctIndex = 2,
            explanationEn = "Intransitive verb expressing inability in masculine singular = Bhav Vachya.",
            explanationHi = "अकर्मक क्रिया + असमर्थता + पुल्लिंग एकवचन रूप = भाववाच्य।"
        ),
        GrammarTopic(
            id = "hg_07", language = GrammarLanguage.HINDI, number = 7,
            titleEn = "Sandhi (Swar, Vyanjan & Visarga)",
            titleHi = "संधि: स्वर, व्यंजन एवं विसर्ग संधि (सभी नियम + उदाहरण)",
            ruleSummaryEn = "Sandhi is phonetic fusion of two neighboring sounds (Varna), divided into Swar (5 subtypes), Vyanjan, and Visarga Sandhi.",
            ruleSummaryHi = "दो निकटवर्ती वर्णों के मेल से होने वाला विकार संधि है: स्वर (दीर्घ, गुण, वृद्धि, यण, अयादि), व्यंजन एवं विसर्ग संधि।",
            subtopics = listOf(
                "दीर्घ स्वर: अ/आ+अ/आ=आ (विद्यालय, हिमालय), इ/ई+इ/ई=ई (गिरीश, मुनीश्वर), उ/ऊ+उ/ऊ=ऊ (भानूदय, वधूत्सव)।",
                "गुण स्वर: अ/आ + इ/ई = ए (नरेंद्र, सुरेश) | उ/ऊ = ओ (महोदय, परोपकार) | ऋ = अर् (देवर्षि)।",
                "वृद्धि स्वर: अ/आ + ए/ऐ = ऐ (एकैक, सदैव) | ओ/औ = औ (महौषध, वनौषधि)।",
                "यण स्वर: इ/ई + असमान = य् (अत्यधिक = अति+अधिक, स्वागत = सु+आगत, पित्राज्ञा = पितृ+आज्ञा)।",
                "अयादि स्वर: ए→अय् (नयन = ने+अन), ऐ→आय् (नायक = नै+अक), ओ→अव् (पवन = पो+अन), औ→आव् (पावक = पौ+अक)।",
                "व्यंजन/विसर्ग: जगदीश (जगत्+ईश), सज्जन (सत्+जन), मनोरथ (मनः+रथ), नमस्ते (नमः+ते), निश्छल (निः+छल)।"
            ),
            examples = listOf(
                "सदा + एव = सदैव (वृद्धि) | इति + आदि = इत्यादि (यण) | महा + ऋषि = महर्षि (गुण)",
                "वाक् + ईश = वागीश (व्यंजन) | उत् + चारण = उच्चारण (व्यंजन) | निः + रोग = नीरोग (विसर्ग)"
            ),
            examTraps = listOf(
                "स्वागत (सु+आगत) में 'यण' संधि है, दीर्घ नहीं! 'नीरोग' और 'नीरज' में विसर्ग लोप से पूर्व स्वर दीर्घ हो जाता है (निः+रोग)।"
            ),
            practiceQ = "What is the correct Sandhi split of 'पवन'?",
            practiceQHi = "'पवन' का सही संधि-विच्छेद क्या है?",
            practiceOptions = listOf("प + वन", "पो + अन", "पौ + अन", "पव + न"),
            correctIndex = 1,
            explanationEn = "पो + अन = पवन (Ayadi Sandhi: ओ + अ = अव्)। Note: पौ + अन = पावन.",
            explanationHi = "अयादि संधि नियम: ओ + अ = अव् ⇒ पो + अन = पवन (और पौ + अन = पावन)।"
        ),
        GrammarTopic(
            id = "hg_08", language = GrammarLanguage.HINDI, number = 8,
            titleEn = "Compounds (Samas — All 6 Types)",
            titleHi = "समास (सभी 6 भेद एवं विग्रह नियम)",
            ruleSummaryEn = "Samas compresses two or more words into one concise compound term by dropping intervening postpositions.",
            ruleSummaryHi = "दो या अधिक पदों के परस्पर संबंध-सूचक शब्दों को हटाकर एक संक्षिप्त पद बनाना समास कहलाता है।",
            subtopics = listOf(
                "1. अव्ययीभाव (पूर्वपद प्रधान): यथाशक्ति, प्रतिदिन, आजन्म, भरपेट, हाथोंहाथ।",
                "2. तत्पुरुष (उत्तरपद प्रधान, कारक लोप): राजपुत्र (राजा का पुत्र), रसोईघर (रसोई के लिए घर), रोगमुक्त (रोग से मुक्त), आपबीती।",
                "3. कर्मधारय (विशेषण-विशेष्य / उपमेय-उपमान): नीलकमल, महापुरुष, चंद्रमुख, कमलनयन।",
                "4. द्विगु (पहला पद संख्यावाचक): चौराहा, त्रिफला, नवरत्न, पंचवटी।",
                "5. द्वंद्व (दोनों पद प्रधान): माता-पिता, दिन-रात, लाभ-हानि, देश-विदेश।",
                "6. बहुव्रीहि (अन्य/तीसरा अर्थ प्रधान): पीताम्बर (विष्णु/कृष्ण), दशानन (रावण), लंबोदर (गणेश), नीलकंठ (शिव)।"
            ),
            examples = listOf(
                "नञ् तत्पुरुष: असत्य (न सत्य), अनादि (न आदि), अनंत।",
                "एक ही शब्द में समास विग्रह से बदलता है: 'पीताम्बर' = पीला है अंबर जो (कर्मधारय) vs पीला अंबर है जिसका अर्थात् कृष्ण (बहुव्रीहि)।"
            ),
            examTraps = listOf(
                "यदि विकल्प में कर्मधारय/द्विगु और बहुव्रीहि दोनों हों तथा शब्द किसी देवता/विशेष व्यक्ति का नाम हो, तो 'बहुव्रीहि' को प्राथमिकता दें (जैसे त्रिनेत्र = शिव)।"
            ),
            practiceQ = "Which Samas is in 'यथाशक्ति'?",
            practiceQHi = "'यथाशक्ति' शब्द में कौन सा समास है?",
            practiceOptions = listOf("तत्पुरुष", "द्विगु", "अव्ययीभाव", "द्वंद्व"),
            correctIndex = 2,
            explanationEn = "'यथा' is an indeclinable prefix making it Avyayibhav Samas.",
            explanationHi = "पहला पद 'यथा' अव्यय है, अतः यह अव्ययीभाव समास है।"
        ),
        GrammarTopic(
            id = "hg_09", language = GrammarLanguage.HINDI, number = 9,
            titleEn = "Prefixes & Suffixes (Upsarg & Pratyay)",
            titleHi = "उपसर्ग एवं प्रत्यय (संस्कृत, हिंदी व विदेशी)",
            ruleSummaryEn = "Upsarg attaches BEFORE a root word to alter meaning; Pratyay attaches AFTER a root word (Krit on verbs, Taddhit on nouns/adjectives).",
            ruleSummaryHi = "शब्द के पूर्व जुड़ने वाले शब्दांश 'उपसर्ग' और अंत में जुड़ने वाले 'प्रत्यय' (कृत = क्रिया में, तद्धित = संज्ञा/विशेषण में) कहलाते हैं।",
            subtopics = listOf(
                "संस्कृत उपसर्ग (22): अति (अत्यंत), अधि (अध्यक्ष), अनु, अप, अभि, अव, आ, उत् (उन्नति), उप, दुर्, निस्, प्र, प्रति, वि, सम् (संस्कार)।",
                "हिंदी/उर्दू उपसर्ग: अ, अन, अध, कु, भर, बे (बेईमान), बा, ला (लापता), हम, हर, खुश।",
                "कृत प्रत्यय (क्रिया + प्रत्यय): पढ़ + आई = पढ़ाई | लिख + आवट = लिखावट | तैर + आक = तैराक।",
                "तद्धित प्रत्यय (संज्ञा/विशेषण + प्रत्यय): समाज + इक = सामाजिक | भारत + ईय = भारतीय | मीठा + आस = मिठास | भूख + आ = भूखा।"
            ),
            examples = listOf(
                "प्र + आ + चार = प्राचार | अ + धर्म = अधर्म | प्रति + एक = प्रत्येक",
                "इक प्रत्यय से प्रथम स्वर में वृद्धि: समाज→सामाजिक, अर्थ→आर्थिक, नीति→नैतिक, इतिहास→ऐतिहासिक, भूगोल→भौगोलिक।"
            ),
            examTraps = listOf(
                "परीक्षा में सबसे ज़्यादा '-इक' प्रत्यय के वर्तनी नियम पूछे जाते हैं: 'सप्ताह + इक = साप्ताहिक' (सप्ताहिक गलत है)!"
            ),
            practiceQ = "What is the correct word formed from 'इतिहास + इक'?",
            practiceQHi = "'इतिहास + इक' से बनने वाला शुद्ध शब्द कौन सा है?",
            practiceOptions = listOf("इतिहासिक", "ऐतिहासिक", "एतिहासिक", "ऐतीहासिक"),
            correctIndex = 1,
            explanationEn = "With -इक suffix, initial इ changes to ऐ (इतिहास → ऐतिहासिक).",
            explanationHi = "'-इक' प्रत्यय जुड़ने पर प्रारंभिक 'इ' का 'ऐ' हो जाता है → ऐतिहासिक।"
        ),
        GrammarTopic(
            id = "hg_10", language = GrammarLanguage.HINDI, number = 10,
            titleEn = "Sentence Types & Shabd Shakti (Vakya Vichar)",
            titleHi = "वाक्य विचार (रचना व अर्थ के आधार पर) एवं शब्द शक्ति",
            ruleSummaryEn = "Sentences divide by structure into Simple (सरल), Compound (संयुक्त), and Complex (मिश्र), and by meaning into 8 types.",
            ruleSummaryHi = "रचना के आधार पर वाक्य 3 प्रकार (सरल, संयुक्त, मिश्र) तथा अर्थ के आधार पर 8 प्रकार के होते हैं।",
            subtopics = listOf(
                "रचना के आधार पर: सरल (1 उद्देश्य + 1 विधेय) | संयुक्त (और, किंतु, परंतु, इसलिए से जुड़े) | मिश्र (कि, जो, जब-तब, क्योंकि, यद्यपि-तथापि से जुड़े आश्रित उपवाक्य)।",
                "अर्थ के आधार पर (8): विधानवाचक, निषेधवाचक, प्रश्नवाचक, आज्ञावाचक, इच्छावाचक, संदेहवाचक, विस्मयादिवाचक, संकेतवाचक।",
                "शब्द शक्ति (3): अभिधा (सीधा अर्थ), लक्षणा (लक्ष्य/रूढ़ अर्थ: 'वह गधा है'), व्यंजना (व्यंग्य/गूढ़ अर्थ)।"
            ),
            examples = listOf(
                "संयुक्त: 'सूरज निकला और पक्षी चहचहाए।' | मिश्र: 'जब सूरज निकला तब पक्षी चहचहाए।'",
                "संकेतवाचक: 'यदि वर्षा होगी तो फसल अच्छी होगी।'"
            ),
            examTraps = listOf(
                "यदि वाक्य में एक क्रिया दूसरे पर निर्भर हो, तो वह संकेतवाचक (अर्थ) एवं मिश्र वाक्य (रचना) होता है।"
            ),
            practiceQ = "Identify the type of 'मैंने कहा कि आज स्कूल बंद है'?",
            practiceQHi = "'मैंने कहा कि आज स्कूल बंद है' रचना की दृष्टि से कैसा वाक्य है?",
            practiceOptions = listOf("सरल वाक्य", "संयुक्त वाक्य", "मिश्र वाक्य", "संकेतवाचक"),
            correctIndex = 2,
            explanationEn = "'कि' introduces a subordinate noun clause → मिश्र वाक्य.",
            explanationHi = "'कि' से जुड़ा आश्रित उपवाक्य होने के कारण यह मिश्र वाक्य है।"
        ),
        GrammarTopic(
            id = "hg_11", language = GrammarLanguage.HINDI, number = 11,
            titleEn = "Synonyms, Antonyms & Homonym Pairs",
            titleHi = "पर्यायवाची, विलोम एवं युग्म (समोच्चारित भिन्नार्थक) शब्द",
            ruleSummaryEn = "High-frequency vocabulary pairs tested in RSSB CET, LDC, Patwar, and SI exams.",
            ruleSummaryHi = "CET, LDC, पटवार और SI परीक्षाओं में सर्वाधिक पूछे जाने वाले पर्यायवाची, विलोम और शब्द-युग्म।",
            subtopics = listOf(
                "पर्यायवाची: कमल (पंकज, नीरज, जलज, राजीव) | बादल (जलद, नीरद, मेघ, वारिद) | समुद्र (जलधि, वारिधि, सागर, पयोधि) | अग्नि (अनल, पावक, हुताशन) | हवा (अनिल, समीर, मारुत)।",
                "विलोम: अनुरक्ति–विरक्ति, उत्कर्ष–अपकर्ष, अर्वाचीन–प्राचीन, जंगम–स्थावर, गरिमा–लघिमा, नश्वर–शाश्वत, संक्षिप्त–विस्तृत, अतिवृष्टि–अनावृष्टि।",
                "युग्म शब्द: अनल (आग) – अनिल (हवा) | कुल (वंश) – कूल (किनारा) | अली (सखी) – अलि (भौंरा) | अंबुज (कमल) – अंबुद (बादल) | अवधि (समय) – अवधी (भाषा)।"
            ),
            examples = listOf(
                "जल + ज (जन्मा) = कमल | जल + द (देने वाला) = बादल | जल + धि (धारण करने वाला) = समुद्र।",
                "दिन (दिवस) – दीन (गरीब) | अंश (हिस्सा) – अंस (कंधा) | तरणि (सूर्य) – तरणी (नाव)।"
            ),
            examTraps = listOf(
                "अल्प/विलोम हमेशा समान कोटि में होना चाहिए (संज्ञा का विलोम संज्ञा, तत्सम का तत्सम: जैसे 'रात्रि' का 'दिवस', 'रात' का 'दिन')।"
            ),
            practiceQ = "What is the correct meaning of the pair 'अनल – अनिल'?",
            practiceQHi = "'अनल – अनिल' शब्द-युग्म का सही अर्थ क्या है?",
            practiceOptions = listOf("हवा – आग", "आग – हवा", "पानी – वायु", "बादल – सूर्य"),
            correctIndex = 1,
            explanationEn = "अनल = Fire (आग); अनिल = Wind/Air (हवा).",
            explanationHi = "अनल का अर्थ आग तथा अनिल का अर्थ हवा/वायु होता है।"
        ),
        GrammarTopic(
            id = "hg_12", language = GrammarLanguage.HINDI, number = 12,
            titleEn = "One-Word Substitutions (Vakyansh Ke Liye Ek Shabd)",
            titleHi = "वाक्यांश के लिए एक शब्द एवं अनेकार्थी",
            ruleSummaryEn = "Compact single-word expressions frequently appearing in Hindi sections of state recruitment papers.",
            ruleSummaryHi = "राज्य स्तरीय परीक्षाओं के हिंदी खंड में बार-बार आने वाले वाक्यांश हेतु एक शब्द।",
            subtopics = listOf(
                "जो कभी न मरे: अमर | जो कभी बूढ़ा न हो: अजर | जिसका शत्रु न जन्मा हो: अजातशत्रु।",
                "जो बहुत बोलता हो: वाचाल | कम बोलने वाला: मितभाषी | सब कुछ जानने वाला: सर्वज्ञ | कम जानने वाला: अल्पज्ञ।",
                "जंगल की आग: दावानल | समुद्र की आग: बड़वानल | पेट की आग: जठराग्नि।",
                "जो आँखों के सामने हो: प्रत्यक्ष | जो आँखों से परे हो: परोक्ष | किए गए उपकार को मानने वाला: कृतज्ञ | न मानने वाला: कृतघ्न।"
            ),
            examples = listOf(
                "अनेकार्थी: 'कनक' (सोना, धतूरा, गेहूँ) | 'अंक' (संख्या, गोद, नाटक का भाग) | 'सारंग' (मोर, साँप, हिरण, दीपक, बादल)।"
            ),
            examTraps = listOf(
                "कृतज्ञ (grateful) और कृतघ्न (ungrateful) एक-दूसरे के विलोम हैं। दावानल (जंगल) व बड़वानल (समुद्र) का अंतर अवश्य याद रखें।"
            ),
            practiceQ = "What is the single word for 'जंगल में लगने वाली आग'?",
            practiceQHi = "'जंगल में लगने वाली आग' के लिए एक शब्द क्या है?",
            practiceOptions = listOf("बड़वानल", "जठराग्नि", "दावानल", "अनावृष्टि"),
            correctIndex = 2,
            explanationEn = "दावानल = forest fire; बड़वानल = sea fire; जठराग्नि = digestive fire.",
            explanationHi = "दावानल (जंगल), बड़वानल (समुद्र) और जठराग्नि (पेट की आग)।"
        ),
        GrammarTopic(
            id = "hg_13", language = GrammarLanguage.HINDI, number = 13,
            titleEn = "Idioms & Proverbs (Muhavare & Lokoktiyan)",
            titleHi = "मुहावरे एवं लोकोक्तियाँ (अर्थ व प्रयोग सहित)",
            ruleSummaryEn = "A Muhavara is an incomplete phrase that integrates into a sentence; a Lokokti (proverb) is a complete standalone saying.",
            ruleSummaryHi = "मुहावरा एक वाक्यांश होता है जो वाक्य का अंग बनता है, जबकि लोकोक्ति एक पूर्ण स्वतंत्र उक्ति होती है।",
            subtopics = listOf(
                "प्रमुख मुहावरे: आँखें बिछाना (हार्दिक स्वागत) • नौ दो ग्यारह होना (भाग जाना) • ईद का चाँद होना (बहुत दिनों बाद दिखना) • गागर में सागर भरना (थोड़े शब्दों में बहुत कहना) • कान भरना (चुगली करना)।",
                "प्रमुख लोकोक्तियाँ: नाच न जाने आँगन टेढ़ा (अपनी कमी का दोष दूसरों पर मढ़ना) • अधजल गगरी छलकत जाए (कम ज्ञानी का अधिक दिखावा) • एक पंथ दो काज (एक प्रयास से दो लाभ) • जैसी करनी वैसी भरनी।"
            ),
            examples = listOf(
                "बिहारी ने अपने दोहों में 'गागर में सागर' भर दिया।",
                "'आस्तीन का साँप' = विश्वासघाती मित्र | 'अँगूठा दिखाना' = साफ मना करना।"
            ),
            examTraps = listOf(
                "जिसके अंत में प्रायः 'ना' आए (आँख दिखाना, हाथ धोना) वह मुहावरा होता है; जो पूर्ण कथन हो (खोदा पहाड़ निकली चुहिया) वह लोकोक्ति है।"
            ),
            practiceQ = "What does 'गागर में सागर भरना' mean?",
            practiceQHi = "'गागर में सागर भरना' मुहावरे का सही अर्थ क्या है?",
            practiceOptions = listOf("पानी भरना", "थोड़े शब्दों में बहुत कुछ कहना", "कठिन काम करना", "दिखावा करना"),
            correctIndex = 1,
            explanationEn = "It means packing deep meaning into very few words.",
            explanationHi = "संक्षेप में गहरी एवं विस्तृत बात कह देना।"
        ),
        GrammarTopic(
            id = "hg_14", language = GrammarLanguage.HINDI, number = 14,
            titleEn = "Spelling, Error Correction, Punctuation & Poetics",
            titleHi = "वर्तनी एवं वाक्य शुद्धि, विराम चिह्न, रस, छंद व अलंकार",
            ruleSummaryEn = "Covers high-error Hindi spellings, sentence correction rules, punctuation marks, and core poetic figures (Alankar, Ras, Chhand).",
            ruleSummaryHi = "अक्सर गलत लिखी जाने वाली वर्तनियाँ, वाक्य शुद्धि के नियम, विराम चिह्न एवं प्रमुख अलंकार, रस तथा छंद।",
            subtopics = listOf(
                "शुद्ध वर्तनी: कवयित्री (न कि कवियित्री), उज्ज्वल (दोनों आधे ज), आशीर्वाद, कलिष्ट → क्लिष्ट, सन्यासी → संन्यासी, अनुग्रह → अनुगृहीत, श्रृंगार (शृंगार)।",
                "वाक्य शुद्धि: 'अनेकों' गलत → 'अनेक' शुद्ध। 'वापस लौट आए' → 'लौट आए' (पुनरुक्ति दोष)।",
                "विराम चिह्न: पूर्ण विराम (।), अल्पविराम (,), अर्धविराम (;), योजक (-), उद्धरण (\" \"), विस्मयादि (!), लाघव (डॉ. = .)।",
                "अलंकार: अनुप्रास (वर्ण आवृत्ति), यमक (शब्द दो बार अलग अर्थ: कनक-कनक), श्लेष (एक शब्द अनेक अर्थ: रहिमन पानी), उपमा (सा/सी/सम/सदृश), रूपक (अभेद आरोप), उत्प्रेक्षा (मानो/जानु/मनो/मनु)।"
            ),
            examples = listOf(
                "'रघुपति राघव राजा राम' → अनुप्रास अलंकार ('र' वर्ण की आवृत्ति)।",
                "रस (स्थायी भाव): शृंगार (रति), वीर (उत्साह), करुण (शोक), हास्य (हास), शांत (निर्वेद)।"
            ),
            examTraps = listOf(
                "उज्ज्वल (उत् + ज्वल) में दोनों 'ज्' आधे होते हैं। 'अनेकों' सदैव अशुद्ध है क्योंकि 'अनेक' पहले से बहुवचन है।"
            ),
            practiceQ = "Choose the correctly spelled Hindi word:",
            practiceQHi = "निम्न में से शुद्ध वर्तनी वाला शब्द चुनें:",
            practiceOptions = listOf("कवियित्री", "कवयित्री", "कवयीत्री", "कवयत्री"),
            correctIndex = 1,
            explanationEn = "The correct spelling is कवयित्री (poetess).",
            explanationHi = "शुद्ध रूप 'कवयित्री' है।"
        ),

        // ==================== ENGLISH GRAMMAR (14 FULL TOPICS) ====================
        GrammarTopic(
            id = "eg_01", language = GrammarLanguage.ENGLISH, number = 1,
            titleEn = "Parts of Speech (All 8 Classes)",
            titleHi = "शब्द भेद (सभी 8 प्रकार — उदाहरण सहित)",
            ruleSummaryEn = "Every English word functions as one of 8 classes: Noun, Pronoun, Adjective, Verb, Adverb, Preposition, Conjunction, or Interjection.",
            ruleSummaryHi = "अंग्रेजी के प्रत्येक शब्द को उसके कार्य के अनुसार 8 वर्गों में बाँटा जाता है: संज्ञा, सर्वनाम, विशेषण, क्रिया, क्रियाविशेषण, संबंधबोधक, समुच्चयबोधक और विस्मयादिबोधक।",
            subtopics = listOf(
                "Noun: Proper (Jaipur), Common (city), Collective (jury, flock), Abstract (honesty), Material (gold).",
                "Pronoun: Personal (I/he/they), Reflexive (myself), Relative (who/which/that), Indefinite (someone, each).",
                "Adjective vs Adverb: 'She is a QUICK runner' (Adj) vs 'She runs QUICKLY' (Adv).",
                "Preposition (in/on/at/with), Conjunction (and/but/because), Interjection (Alas!/Hurrah!)."
            ),
            examples = listOf(
                "Word 'FAST': Fast train (Adjective) | Runs fast (Adverb) | Keeps a fast (Noun) | Fasts on Mondays (Verb).",
                "Collective Noun: 'The jury IS unanimous' (one unit) vs 'The jury ARE divided' (individuals)."
            ),
            examTraps = listOf(
                "UnCountable nouns (advice, furniture, luggage, scenery, news, information) do NOT take 'a/an' or plural '-s'! Say 'a piece of advice', never 'an advice'."
            ),
            practiceQ = "Identify the part of speech of 'fast' in 'He drove fast'.",
            practiceQHi = "'He drove fast' वाक्य में 'fast' किस Part of Speech का उदाहरण है?",
            practiceOptions = listOf("Noun / संज्ञा", "Adjective / विशेषण", "Adverb / क्रियाविशेषण", "Preposition"),
            correctIndex = 2,
            explanationEn = "'fast' modifies the verb 'drove', so it acts as an Adverb.",
            explanationHi = "'fast' यहाँ क्रिया 'drove' की विशेषता बता रहा है, अतः यह Adverb है।"
        ),
        GrammarTopic(
            id = "eg_02", language = GrammarLanguage.ENGLISH, number = 2,
            titleEn = "Articles (A, An, The & Zero Article)",
            titleHi = "आर्टिकल्स (A, An, The एवं लोप नियम)",
            ruleSummaryEn = "Use 'a/an' based on SOUND (not spelling!) and 'the' for specific/unique nouns. Omit articles before general uncountables, languages, and meals.",
            ruleSummaryHi = "'a/an' का प्रयोग वर्तनी नहीं बल्कि ध्वनि (Sound) के आधार पर होता है; 'the' विशिष्ट/एकमात्र वस्तुओं के पूर्व आता है।",
            subtopics = listOf(
                "'An' before vowel SOUNDS: an hour, an honest man, an MLA, an MBBS, an umbrella.",
                "'A' before consonant SOUNDS: a university ('yu'), a European, a one-eyed man ('wa'), a useful book.",
                "'The' mandatory: Superlatives (the best), Rivers/Oceans/Ranges (the Ganga, the Himalayas), Unique items (the Sun), Newspapers (The Hindu), Ordinal numbers (the first).",
                "Zero Article: Languages (speaks Hindi), Meals (had dinner), Sports (plays cricket), General abstract nouns (Honesty is the best policy)."
            ),
            examples = listOf(
                "He is an MLA. | She studies in a university. | Mount Everest is in Nepal (no 'the' before single peaks!).",
                "Compare: 'He goes to school' (student) vs 'His father went to the school' (specific building/visitor)."
            ),
            examTraps = listOf(
                "Use 'THE' before mountain RANGES (the Alps, the Himalayas) but NO article before single peaks (Mount Everest, Guru Shikhar)!"
            ),
            practiceQ = "Fill in the blank: He is ___ honest officer.",
            practiceQHi = "रिक्त स्थान भरें: He is ___ honest officer.",
            practiceOptions = listOf("a", "an", "the", "no article"),
            correctIndex = 1,
            explanationEn = "'honest' starts with a silent 'h' and a vowel sound ('o') → an.",
            explanationHi = "'honest' में 'h' मौन है और स्वर ध्वनि से उच्चारण होता है → 'an'।"
        ),
        GrammarTopic(
            id = "eg_03", language = GrammarLanguage.ENGLISH, number = 3,
            titleEn = "Determiners & Quantifiers",
            titleHi = "निर्धारक शब्द (Some/Any, Few/Little, Much/Many)",
            ruleSummaryEn = "Distinguish countable vs. uncountable quantifiers carefully — a top source of error-spotting questions.",
            ruleSummaryHi = "गणनीय (Countable) एवं अगणनीय (Uncountable) मात्रा सूचक शब्दों का सटीक प्रयोग।",
            subtopics = listOf(
                "Countable: few (hardly any — negative), a few (some — positive), the few (all that exist). Paired with 'many'.",
                "Uncountable: little (hardly any — negative), a little (some — positive), the little (all that exists). Paired with 'much'.",
                "Some (affirmative/polite requests: 'Would you like some tea?') vs Any (negatives & general questions: 'I don't have any pen').",
                "Each (individual, 2 or more) vs Every (group, 3 or more) | Either/Neither (strictly for 2)."
            ),
            examples = listOf(
                "A little knowledge is a dangerous thing. | Few people can keep a secret (almost none).",
                "Neither of the TWO boys was present. | None of the FIVE boys was present."
            ),
            examTraps = listOf(
                "'Little / Few' carry NEGATIVE meaning without 'a'! Adding 'a' flips them positive."
            ),
            practiceQ = "I have ___ friends in this new city, so I feel lonely.",
            practiceQHi = "I have ___ friends in this new city, so I feel lonely. (लगभग न के बराबर दोस्त)",
            practiceOptions = listOf("few", "a few", "the few", "a little"),
            correctIndex = 0,
            explanationEn = "Feeling lonely implies almost zero friends (negative countable) → few.",
            explanationHi = "अकेलापन दर्शाता है कि लगभग कोई मित्र नहीं है (नकारात्मक गणनीय) → 'few'।"
        ),
        GrammarTopic(
            id = "eg_04", language = GrammarLanguage.ENGLISH, number = 4,
            titleEn = "All 12 Tenses (Structure, Uses & Signal Words)",
            titleHi = "सभी 12 काल (संरचना, नियम एवं पहचान शब्द)",
            ruleSummaryEn = "Master the 4 aspects (Simple, Continuous, Perfect, Perfect Continuous) across Present, Past, and Future with exam signal words.",
            ruleSummaryHi = "वर्तमान, भूत और भविष्य के सभी 4 रूपों की सहायक क्रिया व परीक्षा में पहचान के शब्द।",
            subtopics = listOf(
                "Present: Simple (V1/s-es; daily, always) | Cont (is/am/are+V-ing; now) | Perf (has/have+V3; just, yet, already) | Perf Cont (has/have been+V-ing+since/for).",
                "Past: Simple (V2; yesterday, ago, in 1947) | Cont (was/were+V-ing) | Perf (had+V3; earlier of TWO past actions!) | Perf Cont (had been+V-ing).",
                "Future: Simple (will/shall+V1) | Cont (will be+V-ing) | Perf (will have+V3; by tomorrow) | Perf Cont (will have been+V-ing)."
            ),
            examples = listOf(
                "The patient HAD DIED (1st action: Past Perfect) before the doctor ARRIVED (2nd action: Past Simple).",
                "It is high time you STARTED studying. (Rule: 'It is high time' + Subject + V2!)"
            ),
            examTraps = listOf(
                "Never use Past Perfect alone with a single past time word like 'yesterday' — say 'I met him yesterday' (Simple Past)."
            ),
            practiceQ = "The train ___ before we reached the station.",
            practiceQHi = "The train ___ before we reached the station.",
            practiceOptions = listOf("left", "has left", "had left", "leaves"),
            correctIndex = 2,
            explanationEn = "The earlier of two completed past actions uses Past Perfect (had + V3).",
            explanationHi = "भूतकाल की दो क्रियाओं में जो पहले पूरी हो उसमें Past Perfect (had + V3) आता है।"
        ),
        GrammarTopic(
            id = "eg_05", language = GrammarLanguage.ENGLISH, number = 5,
            titleEn = "Subject-Verb Agreement (Golden Rules)",
            titleHi = "कर्ता-क्रिया सामंजस्य (Subject-Verb Agreement नियम)",
            ruleSummaryEn = "The verb always agrees in number and person with its TRUE subject—not necessarily the closest noun.",
            ruleSummaryHi = "क्रिया सदैव वास्तविक कर्ता (Subject) के वचन व पुरुष के अनुसार लगती है।",
            subtopics = listOf(
                "Rule 1: 'As well as / Along with / Together with / With / In addition to' → verb matches the FIRST subject.",
                "Rule 2: 'Either…or / Neither…nor / Not only…but also' → verb matches the NEARER subject.",
                "Rule 3: 'Each / Every / Everyone / Either / Neither / One of the + Plural Noun' → ALWAYS SINGULAR verb!",
                "Rule 4: 'A number of' + plural verb | 'THE number of' + SINGULAR verb.",
                "Rule 5: Subjects like News, Mathematics, Physics, Economics, Billiards look plural but take SINGULAR verbs."
            ),
            examples = listOf(
                "The captain, along with his players, IS ready. | Neither the teacher nor the students WERE late.",
                "One of my friends IS a doctor. | A number of students ARE absent. | The number of students IS fifty."
            ),
            examTraps = listOf(
                "Plural distance/amount/time as a single unit takes SINGULAR verb: 'Fifty miles IS a long distance.'"
            ),
            practiceQ = "Neither the manager nor his assistants ___ present today.",
            practiceQHi = "Neither the manager nor his assistants ___ present today.",
            practiceOptions = listOf("is", "was", "are", "has been"),
            correctIndex = 2,
            explanationEn = "With 'neither...nor', verb agrees with nearer plural subject 'assistants' → are.",
            explanationHi = "'neither...nor' में पास वाले बहुवचन कर्ता 'assistants' के अनुसार 'are' आएगा।"
        ),
        GrammarTopic(
            id = "eg_06", language = GrammarLanguage.ENGLISH, number = 6,
            titleEn = "Modals & Auxiliaries",
            titleHi = "मॉडल वर्ब्स एवं सहायक क्रियाएँ",
            ruleSummaryEn = "Modals express ability, permission, obligation, probability, or polite request and are ALWAYS followed by base verb V1.",
            ruleSummaryHi = "मॉडल क्रियाएँ क्षमता, अनुमति, कर्तव्य या संभावना दर्शाती हैं और इनके बाद सदैव V1 (मूल क्रिया) आता है।",
            subtopics = listOf(
                "Can (ability/informal) | Could (past ability/polite request) | May (permission/strong possibility/wishes) | Might (remote possibility).",
                "Must (compulsion/certainty) | Should (advice/moral suggestion) | Ought to (moral duty with 'to') | Used to (past habit).",
                "Lest ... SHOULD (never 'not' after lest!): 'Walk carefully lest you should fall.'"
            ),
            examples = listOf(
                "He worked hard so that he MIGHT pass. (Past main verb → might, not may!)",
                "You need not worry. | May you live long!"
            ),
            examTraps = listOf(
                "Never put 'not' or 'will' after 'lest'; pair 'lest' strictly with 'should' or bare subjunctive."
            ),
            practiceQ = "Work hard lest you ___ fail.",
            practiceQHi = "Work hard lest you ___ fail.",
            practiceOptions = listOf("will", "should", "may not", "can"),
            correctIndex = 1,
            explanationEn = "'lest' is always paired with 'should' (never negative).",
            explanationHi = "'lest' के साथ सदैव 'should' का प्रयोग होता है।"
        ),
        GrammarTopic(
            id = "eg_07", language = GrammarLanguage.ENGLISH, number = 7,
            titleEn = "Active & Passive Voice (All Patterns)",
            titleHi = "एक्टिव एवं पैसिव वॉइस (सभी नियम व रूपांतरण)",
            ruleSummaryEn = "Passive Voice puts the Object first and ALWAYS uses a BE-form + V3 (past participle). Tense NEVER changes.",
            ruleSummaryHi = "पैसिव वॉइस में कर्म आगे आ जाता है और सदैव BE-form + V3 का प्रयोग होता है; काल कभी नहीं बदलता।",
            subtopics = listOf(
                "Simple: is/am/are + V3 (Present) | was/were + V3 (Past) | will/shall be + V3 (Future).",
                "Continuous: is/am/are/was/were + BEING + V3. (No passive for Future Cont or Perfect Cont!)",
                "Perfect: has/have/had/will have + BEEN + V3. | Modals: modal + BE + V3.",
                "Imperative: 'Close the door' → 'Let the door be closed.' | 'Who' → 'By whom ...?'"
            ),
            examples = listOf(
                "Active: She is writing a letter → Passive: A letter is being written by her.",
                "Active: Who broke the glass? → Passive: By whom was the glass broken?"
            ),
            examTraps = listOf(
                "Verbs like 'know' take 'TO' instead of 'by' in passive: 'He is known TO me' (NOT 'by me')."
            ),
            practiceQ = "Passive of 'They are building a bridge':",
            practiceQHi = "'They are building a bridge' का सही Passive Voice है:",
            practiceOptions = listOf("A bridge is built by them", "A bridge is being built by them", "A bridge was being built", "A bridge has been built"),
            correctIndex = 1,
            explanationEn = "Present Continuous passive uses is/am/are + being + V3.",
            explanationHi = "Present Continuous के पैसिव में 'is/am/are + being + V3' लगता है।"
        ),
        GrammarTopic(
            id = "eg_08", language = GrammarLanguage.ENGLISH, number = 8,
            titleEn = "Direct & Indirect Speech (Narration)",
            titleHi = "प्रत्यक्ष एवं अप्रत्यक्ष कथन (Narration — SON नियम)",
            ruleSummaryEn = "When the reporting verb is in Past ('said'), shift tenses one step back, adjust pronouns via SON, and convert near-time words.",
            ruleSummaryHi = "रिपोर्टिंग वर्ब भूतकाल ('said') में हो तो काल एक कदम पीछे जाता है, सर्वनाम SON नियम से बदलते हैं।",
            subtopics = listOf(
                "SON Pronoun Rule: 1st person (I/we) → Subject | 2nd person (you) → Object | 3rd person (he/she/they) → No change.",
                "Tense Shift: Present Simple→Past Simple | Pres Cont→Past Cont | Pres Perf→Past Perf | Past Simple→Past Perf | will→would, can→could, may→might.",
                "Exception: Universal truths/proverbs do NOT shift tense ('The teacher said that the earth moves round the sun').",
                "Questions: Remove 'that', use 'if/whether' (Yes/No) or WH-word, and make statement order (Subject + Verb)!"
            ),
            examples = listOf(
                "He said to me, \"I am busy now.\" → He told me that he was busy then.",
                "She asked, \"Where do you live?\" → She asked where I lived."
            ),
            examTraps = listOf(
                "Never put 'to' after 'told' (say 'told me', NOT 'told to me') and never keep question-inversion in indirect speech!"
            ),
            practiceQ = "Indirect of: He said, \"Honesty is the best policy.\"",
            practiceQHi = "He said, \"Honesty is the best policy.\" का सही Indirect रूप:",
            practiceOptions = listOf("He said that honesty was the best policy.", "He said that honesty is the best policy.", "He told honesty is best.", "He asked if honesty is best."),
            correctIndex = 1,
            explanationEn = "Universal truths/proverbs retain Present tense even after 'said'.",
            explanationHi = "सार्वभौमिक सत्य/कहावत का काल रिपोर्टिंग वर्ब भूतकाल होने पर भी नहीं बदलता।"
        ),
        GrammarTopic(
            id = "eg_09", language = GrammarLanguage.ENGLISH, number = 9,
            titleEn = "Prepositions & Fixed Preposition Pairs",
            titleHi = "प्रीपोज़िशन एवं निश्चित संबंधसूचक शब्द",
            ruleSummaryEn = "Crucial distinctions between space/time prepositions plus high-frequency fixed verb/adjective pairings.",
            ruleSummaryHi = "समय व स्थान सूचक प्रीपोज़िशन और परीक्षा में बार-बार आने वाली निश्चित जोड़ियाँ।",
            subtopics = listOf(
                "Time: AT (clock time: at 7 am), ON (days/dates: on Monday, on 15 Aug), IN (months/years/seasons: in July, in 2026).",
                "Since (point of time: since 2020/Monday) vs For (duration: for 3 hours/5 years).",
                "Between (2) vs Among (more than 2) | Beside (by side of) vs Besides (in addition to).",
                "Fixed pairs: prefer TO (not than), senior/junior/superior/inferior TO, fond OF, good AT, angry WITH a person / AT a thing, die OF disease / FROM wound, abide BY, comply WITH."
            ),
            examples = listOf(
                "He is senior TO me (never 'than me'). | She is good AT Maths.",
                "He prevented me FROM going. | Divide the apples BETWEEN Ram and Shyam."
            ),
            examTraps = listOf(
                "No preposition after: discuss, order, resemble, enter (a room), await, marry (active), comprise, emphasize!"
            ),
            practiceQ = "She is senior ___ me by three years.",
            practiceQHi = "She is senior ___ me by three years.",
            practiceOptions = listOf("than", "to", "from", "with"),
            correctIndex = 1,
            explanationEn = "Latin comparatives (senior, junior, superior, prior, prefer) always take 'to'.",
            explanationHi = "senior, junior, superior, inferior व prefer के साथ सदैव 'to' आता है।"
        ),
        GrammarTopic(
            id = "eg_10", language = GrammarLanguage.ENGLISH, number = 10,
            titleEn = "Conjunctions & Conditional Sentences",
            titleHi = "समुच्चयबोधक (Conjunctions) एवं शर्तवाचक वाक्य (Conditionals)",
            ruleSummaryEn = "Correlative conjunctions must stay strictly paired, and conditional clauses obey 4 fixed tense formulas.",
            ruleSummaryHi = "युग्म संयोजक सदैव सही जोड़ी में प्रयोग होते हैं और Conditionals के 4 निश्चित काल सूत्र हैं।",
            subtopics = listOf(
                "Fixed Pairs: Hardly/Scarcely…WHEN | No sooner…THAN | Not only…BUT ALSO | Although/Though…YET (or comma, never 'but'!) | Both…AND | Between…AND | From…TO.",
                "Zero Conditional: If + V1 → V1 (scientific fact: If you heat ice, it melts).",
                "First Conditional: If + V1 → will/can + V1 (real future).",
                "Second Conditional: If + V2 / WERE → would + V1 (imaginary: If I were a bird, I would fly).",
                "Third Conditional: If + HAD + V3 → would have + V3 (unfulfilled past)."
            ),
            examples = listOf(
                "Hardly had I reached home WHEN it started raining.",
                "No sooner did the bell ring THAN the students ran out."
            ),
            examTraps = listOf(
                "Don't pair 'No sooner' with 'when' or 'then' — ONLY 'THAN'! Don't use 'but' after 'Although'."
            ),
            practiceQ = "No sooner did he see the lion ___ he ran away.",
            practiceQHi = "No sooner did he see the lion ___ he ran away.",
            practiceOptions = listOf("when", "then", "than", "but"),
            correctIndex = 2,
            explanationEn = "'No sooner' is strictly paired with 'than'.",
            explanationHi = "'No sooner' की निश्चित जोड़ी सदैव 'than' होती है।"
        ),
        GrammarTopic(
            id = "eg_11", language = GrammarLanguage.ENGLISH, number = 11,
            titleEn = "Degrees of Comparison & Question Tags",
            titleHi = "तुलनात्मक डिग्रियाँ एवं क्वेश्चन टैग (Question Tags)",
            ruleSummaryEn = "Avoid double comparatives and match question tags to the exact auxiliary verb with opposite polarity.",
            ruleSummaryHi = "दोहरी तुलना (double comparative) से बचें और क्वेश्चन टैग में सहायक क्रिया का विपरीत रूप लगाएं।",
            subtopics = listOf(
                "Degrees: Positive (as…as / so…as) | Comparative (Adj-er/more + than) | Superlative (the + Adj-est/most).",
                "Double comparative error: Never say 'more better' or 'most tallest'.",
                "Question Tags: Positive statement → Negative tag ('He is honest, isn't he?'). Negative statement (never/hardly/seldom/little) → Positive tag ('He seldom comes, does he?').",
                "Special Tags: 'I am right, aren't I?' | 'Let's go, shall we?' | 'Open the door, will you?'"
            ),
            examples = listOf(
                "No other metal is as useful as iron (Pos) → Iron is more useful than any other metal (Comp) → Iron is the most useful metal (Sup).",
                "She never tells a lie, DOES she?"
            ),
            examTraps = listOf(
                "Words like 'hardly, scarcely, seldom, barely, rarely, nobody' make a sentence NEGATIVE, so the question tag must be POSITIVE!"
            ),
            practiceQ = "Select the correct Question Tag: I am late, ___?",
            practiceQHi = "सही Question Tag चुनें: I am late, ___?",
            practiceOptions = listOf("amn't I", "aren't I", "isn't it", "don't I"),
            correctIndex = 1,
            explanationEn = "The standard negative tag for 'I am' is 'aren't I?'.",
            explanationHi = "'I am' का मानक नकारात्मक क्वेश्चन टैग 'aren't I?' होता है।"
        ),
        GrammarTopic(
            id = "eg_12", language = GrammarLanguage.ENGLISH, number = 12,
            titleEn = "Non-Finite Verbs (Gerund, Infinitive & Participle)",
            titleHi = "नॉन-फाइनाइट क्रियाएँ (Gerund, Infinitive एवं Participle)",
            ruleSummaryEn = "Verbs functioning as nouns or adjectives: To-Infinitive (to+V1), Bare Infinitive (V1), Gerund (V-ing as noun), and Participle (V-ing/V3 as adjective).",
            ruleSummaryHi = "संज्ञा या विशेषण की तरह प्रयुक्त क्रियाएँ: Infinitive (to+V1), Gerund (V-ing) और Participle।",
            subtopics = listOf(
                "Gerund (V-ing) REQUIRED after: enjoy, avoid, mind, finish, keep, suggest, admit, stop + prepositions ('look forward TO meeting', 'used TO waking up', 'fond OF reading').",
                "Bare Infinitive (without 'to') after: let, make, bid, help, see, hear + had better / would rather.",
                "Participles: Present (V-ing: 'a burning candle'), Past (V3: 'a broken chair'), Perfect (Having + V3: 'Having finished work, he slept')."
            ),
            examples = listOf(
                "He enjoys SWIMMING (Gerund). | She made me CRY (Bare Infinitive).",
                "I look forward to MEETING you (here 'to' is a preposition, so V-ing!)."
            ),
            examTraps = listOf(
                "Always watch for 'with a view to / look forward to / accustomed to / addicted to' — these ALWAYS take V-ing (Gerund), NOT V1!"
            ),
            practiceQ = "I look forward to ___ you soon.",
            practiceQHi = "I look forward to ___ you soon.",
            practiceOptions = listOf("meet", "met", "meeting", "meets"),
            correctIndex = 2,
            explanationEn = "After 'look forward to', 'to' is a preposition taking Gerund (V-ing).",
            explanationHi = "'look forward to' के बाद सदैव Gerund (V-ing) का प्रयोग होता है।"
        ),
        GrammarTopic(
            id = "eg_13", language = GrammarLanguage.ENGLISH, number = 13,
            titleEn = "Clauses, Transformation & Inversion",
            titleHi = "उपवाक्य (Clauses), वाक्य रूपांतरण एवं व्युत्क्रम (Inversion)",
            ruleSummaryEn = "Identify Noun, Adjective (Relative), and Adverb clauses, transform Simple/Compound/Complex sentences, and apply negative-adverb inversion.",
            ruleSummaryHi = "संज्ञा, विशेषण व क्रियाविशेषण उपवाक्य की पहचान तथा नकारात्मक क्रियाविशेषण में व्युत्क्रम नियम।",
            subtopics = listOf(
                "Clause types: Noun (acts as subject/object: 'What he said is true'), Adjective (who/which/that modifying a noun), Adverb (time/reason/condition/contrast).",
                "Relative pronouns: Who (subject person), Whom (object person), Whose (possession), Which (things), That (restrictive/superlatives/all/only).",
                "Inversion: Sentences starting with Never, Seldom, Hardly, Rarely, Not only, Little put AUXILIARY before SUBJECT ('Never HAVE I seen such courage')."
            ),
            examples = listOf(
                "Simple: Being ill, he stayed home → Compound: He was ill, so he stayed home → Complex: As he was ill, he stayed home.",
                "Too…to → So…that: 'He is too weak to walk' = 'He is so weak that he cannot walk.'"
            ),
            examTraps = listOf(
                "After 'All', 'Nothing', 'Only', and Superlatives, prefer 'THAT' over 'who/which': 'All THAT glitters is not gold.'"
            ),
            practiceQ = "All ___ glitters is not gold.",
            practiceQHi = "All ___ glitters is not gold.",
            practiceOptions = listOf("who", "which", "that", "whom"),
            correctIndex = 2,
            explanationEn = "Use 'that' after indefinite pronouns like 'all', 'everything', 'nothing'.",
            explanationHi = "'all', 'nothing', 'only' के बाद सदैव Relative Pronoun 'that' आता है।"
        ),
        GrammarTopic(
            id = "eg_14", language = GrammarLanguage.ENGLISH, number = 14,
            titleEn = "Synonyms, Idioms, One-Word, Phrasal Verbs & Punctuation",
            titleHi = "समानार्थी, मुहावरे, एक-शब्द, फ्रेज़ल वर्ब्स एवं विराम चिह्न",
            ruleSummaryEn = "Essential competitive exam vocabulary plus high-frequency phrasal verbs and punctuation usage.",
            ruleSummaryHi = "प्रतियोगी परीक्षाओं के लिए आवश्यक शब्दावली, फ्रेज़ल वर्ब्स और विराम चिह्न।",
            subtopics = listOf(
                "Idioms: Break the ice (start talking) • Once in a blue moon (rarely) • Beat around the bush (avoid main point) • Burn the midnight oil (study late) • A blessing in disguise.",
                "One-Word: Omniscient (all-knowing) • Omnipotent (all-powerful) • Optimist (hopeful) • Pessimist (gloomy) • Misogynist (hates women) • Philanthropist (loves mankind).",
                "Phrasal Verbs: Call off (cancel) • Put off (postpone) • Give up (quit) • Look after (take care of) • Run out of (exhaust) • Break down (stop working / cry).",
                "Synonyms / Antonyms: Benevolent ↔ Malevolent | Abundant ↔ Scarce | Prudent ↔ Reckless | Diligent ↔ Lazy | Transient ↔ Permanent."
            ),
            examples = listOf(
                "The meeting was CALLED OFF (cancelled) due to heavy rain.",
                "Never PUT OFF (postpone) till tomorrow what you can do today."
            ),
            examTraps = listOf(
                "Apostrophe error: 'it's' = 'it is'; 'its' = possessive (NO apostrophe!). Same for 'who's' vs 'whose'."
            ),
            practiceQ = "What does the phrasal verb 'call off' mean?",
            practiceQHi = "Phrasal Verb 'call off' का क्या अर्थ है?",
            practiceOptions = listOf("Postpone / टालना", "Cancel / रद्द करना", "Continue / जारी रखना", "Invite / बुलाना"),
            correctIndex = 1,
            explanationEn = "'call off' = cancel; 'put off' = postpone.",
            explanationHi = "'call off' का अर्थ रद्द करना तथा 'put off' का अर्थ स्थगित करना है।"
        )
    )
}
