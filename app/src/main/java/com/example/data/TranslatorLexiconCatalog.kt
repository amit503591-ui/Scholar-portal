package com.example.data

import java.util.Locale

data class EnSynAntEntry(
    val word: String,
    val meaningHi: String,
    val synonyms: List<String>,
    val antonyms: List<String>
)

data class HindiParyayvachiEntry(
    val word: String,
    val meaningEn: String,
    val synonyms: List<String>
)

data class HindiVilomEntry(
    val word: String,
    val antonym: String,
    val meaningEn: String
)

data class HindiMuhavaraEntry(
    val idiom: String,
    val meaningHi: String,
    val meaningEn: String
)

data class LexiconLookupResult(
    val synonyms: List<String> = emptyList(),
    val antonyms: List<String> = emptyList(),
    val paryayvachi: List<String> = emptyList(),
    val vilom: List<String> = emptyList(),
    val muhavare: List<String> = emptyList()
) {
    val isEmpty: Boolean
        get() = synonyms.isEmpty() && antonyms.isEmpty() && paryayvachi.isEmpty() && vilom.isEmpty() && muhavare.isEmpty()
}

/**
 * High-yield competitive exam lexicon for the Translator & Revision Hub:
 * Most-asked English Synonyms & Antonyms, हिंदी पर्यायवाची, हिंदी विलोमशब्द & मुहावरे/लोकोक्तियाँ.
 */
object TranslatorLexiconCatalog {

    val englishSynAnt: List<EnSynAntEntry> = listOf(
        EnSynAntEntry("Abandon", "त्याग देना", listOf("Forsake", "Desert", "Renounce"), listOf("Retain", "Keep", "Adopt")),
        EnSynAntEntry("Abundant", "प्रचुर", listOf("Plentiful", "Ample", "Copious"), listOf("Scarce", "Meagre", "Sparse")),
        EnSynAntEntry("Accurate", "सटीक / शुद्ध", listOf("Precise", "Exact", "Correct"), listOf("Inaccurate", "Vague", "Flawed")),
        EnSynAntEntry("Arduous", "कठिन / दुर्गम", listOf("Difficult", "Laborious", "Strenuous"), listOf("Easy", "Effortless", "Simple")),
        EnSynAntEntry("Benevolent", "दयालु / परोपकारी", listOf("Kind", "Generous", "Altruistic"), listOf("Malevolent", "Cruel", "Selfish")),
        EnSynAntEntry("Candid", "स्पष्टवादी", listOf("Frank", "Honest", "Outspoken"), listOf("Deceitful", "Evasive", "Reserved")),
        EnSynAntEntry("Conceal", "छिपाना", listOf("Hide", "Disguise", "Suppress"), listOf("Reveal", "Expose", "Disclose")),
        EnSynAntEntry("Diligent", "परिश्रमी", listOf("Industrious", "Hardworking", "Assiduous"), listOf("Lazy", "Idle", "Indolent")),
        EnSynAntEntry("Eminent", "प्रसिद्ध / प्रतिष्ठित", listOf("Renowned", "Distinguished", "Prominent"), listOf("Obscure", "Unknown", "Insignificant")),
        EnSynAntEntry("Fragile", "नाज़ुक / भंगुर", listOf("Delicate", "Brittle", "Frail"), listOf("Sturdy", "Robust", "Durable")),
        EnSynAntEntry("Frugal", "मितव्ययी", listOf("Thrifty", "Economical", "Prudent"), listOf("Extravagant", "Lavish", "Wasteful")),
        EnSynAntEntry("Harmony", "सामंजस्य", listOf("Concord", "Unity", "Accord"), listOf("Discord", "Conflict", "Strife")),
        EnSynAntEntry("Hostile", "शत्रुतापूर्ण", listOf("Unfriendly", "Antagonistic", "Adverse"), listOf("Friendly", "Amicable", "Cordial")),
        EnSynAntEntry("Lucid", "स्पष्ट / सुबोध", listOf("Clear", "Coherent", "Transparent"), listOf("Obscure", "Ambiguous", "Confusing")),
        EnSynAntEntry("Magnanimous", "उदार / विशालहृदय", listOf("Generous", "Noble", "Charitable"), listOf("Petty", "Mean", "Selfish")),
        EnSynAntEntry("Mitigate", "कम करना / हल्का करना", listOf("Alleviate", "Lessen", "Ease"), listOf("Aggravate", "Worsen", "Intensify")),
        EnSynAntEntry("Novice", "नौसिखिया", listOf("Beginner", "Amateur", "Tyro"), listOf("Veteran", "Expert", "Master")),
        EnSynAntEntry("Obsolete", "अप्रचलित", listOf("Outdated", "Archaic", "Antiquated"), listOf("Modern", "Current", "Contemporary")),
        EnSynAntEntry("Optimistic", "आशावादी", listOf("Hopeful", "Sanguine", "Positive"), listOf("Pessimistic", "Gloomy", "Cynical")),
        EnSynAntEntry("Pragmatic", "व्यावहारिक", listOf("Practical", "Realistic", "Sensible"), listOf("Idealistic", "Impractical", "Theoretical")),
        EnSynAntEntry("Prudent", "विवेकी / दूरदर्शी", listOf("Wise", "Judicious", "Cautious"), listOf("Reckless", "Rash", "Foolish")),
        EnSynAntEntry("Reluctant", "अनिच्छुक", listOf("Unwilling", "Hesitant", "Averse"), listOf("Eager", "Willing", "Enthusiastic")),
        EnSynAntEntry("Transient", "क्षणभंगुर / अस्थायी", listOf("Temporary", "Brief", "Ephemeral"), listOf("Permanent", "Enduring", "Eternal")),
        EnSynAntEntry("Vigilant", "सतर्क / चौकन्ना", listOf("Alert", "Watchful", "Attentive"), listOf("Careless", "Negligent", "Heedless")),
        EnSynAntEntry("Zeal", "उत्साह / जोश", listOf("Passion", "Enthusiasm", "Ardor"), listOf("Apathy", "Indifference", "Lethargy"))
    )

    val hindiParyayvachi: List<HindiParyayvachiEntry> = listOf(
        HindiParyayvachiEntry("कमल", "Lotus", listOf("पंकज", "जलज", "नीरज", "सरोज", "अंबुज", "अरविंद")),
        HindiParyayvachiEntry("सूर्य", "Sun", listOf("रवि", "भानु", "भास्कर", "दिवाकर", "दिनकर", "आदित्य")),
        HindiParyayvachiEntry("चंद्रमा", "Moon", listOf("शशि", "राकेश", "मयंक", "इंदु", "सोम", "निशाकर")),
        HindiParyayvachiEntry("अग्नि", "Fire", listOf("आग", "अनल", "पावक", "दहन", "हुताशन", "ज्वाला")),
        HindiParyayvachiEntry("जल", "Water", listOf("पानी", "नीर", "वारि", "अंबु", "सलिल", "तोय")),
        HindiParyayvachiEntry("वायु", "Wind / Air", listOf("पवन", "हवा", "अनिल", "समीर", "मारुत", "बयार")),
        HindiParyayvachiEntry("पृथ्वी", "Earth", listOf("धरा", "धरती", "भू", "वसुंधरा", "भूमि", "अवनि")),
        HindiParyayvachiEntry("आकाश", "Sky", listOf("गगन", "नभ", "अंबर", "व्योम", "आसमान", "अनंत")),
        HindiParyayvachiEntry("बिजली", "Lightning", listOf("दामिनी", "चपला", "विद्युत", "तड़ित", "चंचला", "सौदामिनी")),
        HindiParyayvachiEntry("नदी", "River", listOf("सरिता", "तटिनी", "तरंगिणी", "निम्नगा", "आपगा")),
        HindiParyayvachiEntry("पर्वत", "Mountain", listOf("पहाड़", "गिरि", "नग", "शैल", "अचल", "भूधर")),
        HindiParyayvachiEntry("बादल", "Cloud", listOf("मेघ", "घन", "जलद", "नीरद", "वारिद", "पयोधर")),
        HindiParyayvachiEntry("समुद्र", "Ocean", listOf("सागर", "जलधि", "सिंधु", "उदधि", "पयोधि", "रत्नाकर")),
        HindiParyayvachiEntry("फूल", "Flower", listOf("पुष्प", "सुमन", "कुसुम", "प्रसून", "पुहुप")),
        HindiParyayvachiEntry("आँख", "Eye", listOf("नेत्र", "नयन", "चक्षु", "लोचन", "दृग", "अक्षि")),
        HindiParyayvachiEntry("घर", "Home / House", listOf("गृह", "भवन", "आलय", "निलय", "निकेतन", "सदन")),
        HindiParyayvachiEntry("घोड़ा", "Horse", listOf("अश्व", "तुरंग", "हय", "घोटक", "वाजि", "सैंधव")),
        HindiParyayvachiEntry("हाथी", "Elephant", listOf("गज", "हस्ती", "मतंग", "कुंजर", "करी", "द्विप")),
        HindiParyayvachiEntry("शेर", "Lion", listOf("सिंह", "केसरी", "मृगराज", "वनराज", "शार्दूल", "नाहर")),
        HindiParyayvachiEntry("पक्षी", "Bird", listOf("खग", "विहग", "पखेरू", "नभचर", "द्विज", "पंछी")),
        HindiParyayvachiEntry("अमृत", "Nectar", listOf("सुधा", "पीयूष", "अमी", "सोम", "सुरभोग")),
        HindiParyayvachiEntry("सोना", "Gold", listOf("स्वर्ण", "कंचन", "कनक", "हेम", "हाटक")),
        HindiParyayvachiEntry("रात", "Night", listOf("रात्रि", "निशा", "रजनी", "विभावरी", "यामिनी")),
        HindiParyayvachiEntry("राजा", "King", listOf("नृप", "भूप", "नरेश", "महीप", "सम्राट", "भूपति")),
        HindiParyayvachiEntry("जंगल", "Forest", listOf("वन", "अरण्य", "कानन", "विपिन", "कांतार"))
    )

    val hindiVilom: List<HindiVilomEntry> = listOf(
        HindiVilomEntry("उत्कर्ष", "अपकर्ष", "Rise / Fall"),
        HindiVilomEntry("अर्वाचीन", "प्राचीन", "Modern / Ancient"),
        HindiVilomEntry("आलोक", "अंधकार", "Light / Darkness"),
        HindiVilomEntry("स्थावर", "जंगम", "Immovable / Movable"),
        HindiVilomEntry("आमिष", "निरामिष", "Non-veg / Vegetarian"),
        HindiVilomEntry("कृतज्ञ", "कृतघ्न", "Grateful / Ungrateful"),
        HindiVilomEntry("संक्षिप्त", "विस्तृत", "Brief / Detailed"),
        HindiVilomEntry("संधि", "विग्रह", "Union / Separation"),
        HindiVilomEntry("आदि", "अंत", "Beginning / End"),
        HindiVilomEntry("सगुण", "निर्गुण", "With / Without attributes"),
        HindiVilomEntry("उन्नति", "अवनति", "Progress / Decline"),
        HindiVilomEntry("उदार", "अनुदार", "Generous / Narrow-minded"),
        HindiVilomEntry("अनिवार्य", "वैकल्पिक", "Mandatory / Optional"),
        HindiVilomEntry("अनुराग", "विराग", "Attachment / Detachment"),
        HindiVilomEntry("अज्ञ", "विज्ञ", "Ignorant / Wise"),
        HindiVilomEntry("अमर", "मर्त्य", "Immortal / Mortal"),
        HindiVilomEntry("इहलोक", "परलोक", "This world / Hereafter"),
        HindiVilomEntry("ऋजु", "वक्र", "Straight / Curved"),
        HindiVilomEntry("गरल", "सुधा", "Poison / Nectar"),
        HindiVilomEntry("गौरव", "लाघव", "Glory / Smallness"),
        HindiVilomEntry("तिमिर", "प्रकाश", "Darkness / Light"),
        HindiVilomEntry("नश्वर", "शाश्वत", "Perishable / Eternal"),
        HindiVilomEntry("प्रत्यक्ष", "परोक्ष", "Direct / Indirect"),
        HindiVilomEntry("मौन", "मुखर", "Silent / Talkative"),
        HindiVilomEntry("सार्थक", "निरर्थक", "Meaningful / Meaningless")
    )

    val hindiMuhavare: List<HindiMuhavaraEntry> = listOf(
        HindiMuhavaraEntry("अंगूठा दिखाना", "साफ़ मना कर देना", "To refuse flatly"),
        HindiMuhavaraEntry("अंधे की लाठी", "एकमात्र सहारा", "Only support"),
        HindiMuhavaraEntry("आँखें बिछाना", "प्रेम से स्वागत करना", "Welcome warmly"),
        HindiMuhavaraEntry("ईद का चाँद होना", "बहुत दिनों बाद दिखाई देना", "Seen rarely"),
        HindiMuhavaraEntry("ऊँट के मुँह में जीरा", "बहुत अधिक को बहुत कम देना", "A drop in the ocean"),
        HindiMuhavaraEntry("कमर कसना", "दृढ़ निश्चय कर तैयार होना", "Gird up one's loins"),
        HindiMuhavaraEntry("कान भरना", "चुगली करना / भड़काना", "To backbite / poison ears"),
        HindiMuhavaraEntry("गागर में सागर भरना", "थोड़े शब्दों में अधिक कहना", "Multum in parvo"),
        HindiMuhavaraEntry("घी के दीये जलाना", "अत्यधिक खुशी मनाना", "Celebrate lavishly"),
        HindiMuhavaraEntry("चार चाँद लगाना", "शोभा या प्रतिष्ठा बढ़ाना", "Add feather to cap"),
        HindiMuhavaraEntry("चिकना घड़ा", "बेशर्म / जिस पर कोई असर न हो", "Shameless / unaffected"),
        HindiMuhavaraEntry("दाँत खट्टे करना", "बुरी तरह हरा देना", "Defeat decisively"),
        HindiMuhavaraEntry("नौ दो ग्यारह होना", "चुपके से भाग जाना", "Flee away quickly"),
        HindiMuhavaraEntry("पत्थर की लकीर", "अटल / कभी न बदलने वाली बात", "Hard and fast / unchangeable"),
        HindiMuhavaraEntry("पानी-पानी होना", "अत्यधिक लज्जित होना", "Feel deeply ashamed"),
        HindiMuhavaraEntry("फूंक-फूंककर कदम रखना", "बहुत सोच-समझकर काम करना", "Proceed very cautiously"),
        HindiMuhavaraEntry("बाल बाँका न होना", "थोड़ा भी नुकसान न होना", "Remain completely unharmed"),
        HindiMuhavaraEntry("मुँह में पानी आना", "लालच जागना / ललचाना", "Feel tempted"),
        HindiMuhavaraEntry("लोहा लेना", "वीरता से मुकाबला करना", "Fight bravely"),
        HindiMuhavaraEntry("श्रीगणेश करना", "किसी कार्य का शुभारंभ करना", "To inaugurate / begin"),
        HindiMuhavaraEntry("अधजल गगरी छलकत जाय", "ओछा व्यक्ति अधिक दिखावा करता है", "Empty vessels make much noise"),
        HindiMuhavaraEntry("आम के आम गुठलियों के दाम", "दोहरा लाभ प्राप्त होना", "Double benefit"),
        HindiMuhavaraEntry("खोदा पहाड़ निकली चुहिया", "अधिक परिश्रम पर तुच्छ फल", "Much ado about nothing"),
        HindiMuhavaraEntry("जिसकी लाठी उसकी भैंस", "शक्तिशाली की ही चलती है", "Might is right"),
        HindiMuhavaraEntry("नाच न जाने आँगन टेढ़ा", "अपनी कमी दूसरों पर थोपना", "A bad workman blames his tools")
    )

    fun lookup(rawQuery: String): LexiconLookupResult {
        val q = rawQuery.trim().lowercase(Locale.ROOT).trimEnd('.', '?', '!', '।', ',')
        if (q.isEmpty()) return LexiconLookupResult()

        val enHit = englishSynAnt.firstOrNull {
            it.word.lowercase(Locale.US) == q ||
                it.meaningHi.lowercase(Locale.ROOT).contains(q) ||
                it.synonyms.any { s -> s.lowercase(Locale.US) == q } ||
                it.antonyms.any { a -> a.lowercase(Locale.US) == q }
        }
        val parHit = hindiParyayvachi.firstOrNull {
            it.word.lowercase(Locale.ROOT) == q ||
                it.meaningEn.lowercase(Locale.US).contains(q) ||
                it.synonyms.any { s -> s.lowercase(Locale.ROOT) == q }
        }
        val vilHit = hindiVilom.firstOrNull {
            it.word.lowercase(Locale.ROOT) == q ||
                it.antonym.lowercase(Locale.ROOT) == q ||
                it.meaningEn.lowercase(Locale.US).contains(q)
        }
        val muhHits = hindiMuhavare.filter {
            it.idiom.lowercase(Locale.ROOT).contains(q) ||
                it.meaningHi.lowercase(Locale.ROOT).contains(q) ||
                it.meaningEn.lowercase(Locale.US).contains(q)
        }.take(2).map { "${it.idiom} — ${it.meaningHi} (${it.meaningEn})" }

        val vilList = when {
            vilHit == null -> emptyList()
            vilHit.word.lowercase(Locale.ROOT) == q -> listOf("${vilHit.word} ↔ ${vilHit.antonym}")
            vilHit.antonym.lowercase(Locale.ROOT) == q -> listOf("${vilHit.antonym} ↔ ${vilHit.word}")
            else -> listOf("${vilHit.word} ↔ ${vilHit.antonym}")
        }

        return LexiconLookupResult(
            synonyms = enHit?.synonyms.orEmpty(),
            antonyms = enHit?.antonyms.orEmpty(),
            paryayvachi = parHit?.let { listOf("${it.word}: ${it.synonyms.joinToString(", ")}") }.orEmpty(),
            vilom = vilList,
            muhavare = muhHits
        )
    }
}
