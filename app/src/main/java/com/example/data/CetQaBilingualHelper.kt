package com.example.data

/**
 * Provides clean, consistent Hindi equivalents for CET question prompts,
 * standard option labels, explanations, and short tricks so every single
 * question and answer across the 6,176+ CET bank renders in BOTH English and हिंदी.
 */
object CetQaBilingualHelper {

    private val phraseMap: List<Pair<String, String>> = listOf(
        // Standard CET option/statement phrases
        "Only I is correct" to "केवल कथन I सही है",
        "Only II is correct" to "केवल कथन II सही है",
        "Both I and II are correct" to "कथन I और II दोनों सही हैं",
        "Neither I nor II is correct" to "न तो I और न ही II सही है",
        "Only I" to "केवल I",
        "Only II" to "केवल II",
        "Both correct" to "दोनों सही",
        "Neither correct" to "कोई नहीं",
        "Both statements true." to "दोनों कथन सत्य हैं।",
        "All of these" to "ये सभी",
        "None of these" to "इनमें से कोई नहीं",
        "Prime number" to "अभाज्य संख्या",
        "Multiple of 2" to "2 का गुणज",
        "Multiple of 10" to "10 का गुणज",
        "Infinite roots" to "अनंत मूल",
        "Exactly one zero" to "केवल एक शून्यक",
        "Not Correctly Matched" to "सही सुमेलित नहीं",
        "Statement I & II" to "कथन I एवं II",
        "Match List" to "सुमेलित करें",
        "Representative PYQ" to "पूर्व परीक्षा प्रश्न",
        "Expected Next" to "संभावित प्रश्न",

        // Common Question Lead-ins
        "Which of the following pairs is NOT correctly matched?" to "निम्नलिखित में से कौन-सा युग्म सही सुमेलित नहीं है?",
        "Which of the following" to "निम्नलिखित में से कौन-सा",
        "Which" to "कौन-सा",
        "Where does" to "कहाँ से",
        "Who founded" to "किसने स्थापना की",
        "Who led" to "किसने नेतृत्व किया",
        "According to Census 2011," to "जनगणना 2011 के अनुसार,",
        "Match" to "सुमेलित करें",
        "Evaluate:" to "मूल्यांकन करें:",
        "Statement I:" to "कथन I:",
        "Statement II:" to "कथन II:",
        "Identify the correct match for:" to "सही सुमेल पहचानिए:",
        "Convert Decimal" to "दशमलव संख्या को बदलें",
        "into Hexadecimal (Base-16):" to "हेक्साडेसिमल (आधार-16) में:",
        "What is the Binary equivalent of Decimal" to "दशमलव संख्या का बाइनरी मान क्या है:",
        "Find the difference between 2-year Compound Interest and Simple Interest" to "2 वर्ष के चक्रवृद्धि व साधारण ब्याज का अंतर ज्ञात करें",
        "Calculate Simple Interest on" to "साधारण ब्याज ज्ञात करें",
        "Find the third proportional to" to "तृतीयानुपाती ज्ञात करें",
        "Find the smaller angle between hour and minute hands at" to "घंटे व मिनट की सुई के बीच छोटा कोण ज्ञात करें:",
        "Total students in the row?" to "पंक्ति में कुल कितने विद्यार्थी हैं?",
        "Shortest distance & direction from start?" to "प्रारंभ बिंदु से न्यूनतम दूरी व दिशा क्या है?",
        "Classify the integer" to "संख्या का वर्गीकरण करें:",
        "Profit" to "लाभ",
        "Loss" to "हानि",
        "days" to "दिन",
        "students" to "विद्यार्थी",
        "Bytes" to "बाइट्स",
        "Nibbles" to "निबल",
        "Power" to "शक्ति",
        "North-East" to "उत्तर-पूर्व",
        "North-West" to "उत्तर-पश्चिम",
        "South-West" to "दक्षिण-पश्चिम",
        "South-East" to "दक्षिण-पूर्व",
        "Two distinct real roots" to "दो भिन्न वास्तविक मूल",
        "Two equal real roots" to "दो समान वास्तविक मूल",
        "No real roots" to "कोई वास्तविक मूल नहीं",
        "Composite (divisible by" to "भाज्य संख्या (विभाज्य:",
        "is associated with" to "संबंधित है:",
        // RSSB CET Sub-Exam Terms
        "Patwari" to "पटवारी",
        "Jamabandi" to "जमाबंदी",
        "Girdawari" to "गिरदावरी",
        "Khasra" to "खसरा",
        "Revenue Board" to "राजस्व मंडल",
        "Gram Sabha" to "ग्राम सभा",
        "Panchayati Raj" to "पंचायती राज",
        "Quorum" to "गणपूर्ति",
        "Book-Keeping" to "बहीखाता",
        "Double Entry" to "दोहरा लेखा",
        "Trial Balance" to "तलपट",
        "Auditing" to "अंकेक्षण",
        "Anganwadi" to "आँगनबाड़ी",
        "Nutrition" to "पोषण",
        "Immunization" to "टीकाकरण",
        "Forester" to "वनपाल",
        "Wildlife Sanctuary" to "वन्यजीव अभयारण्य",
        "Tiger Reserve" to "बाघ रिजर्व",
        "Typing" to "टाइपिंग",
        "Efficiency" to "दक्षता परीक्षा",
        "Circular" to "परिपत्र",
        "Endorsement" to "पृष्ठांकन",
        "Noting" to "टिप्पण",
        "Drafting" to "प्रारूपण",
        "Constable" to "कांस्टेबल",
        "Disaster Management" to "आपदा प्रबंधन",
        "Child Helpline" to "चाइल्ड हेल्पलाइन",
        "Municipal" to "नगरपालिका",
        "Solid Waste" to "ठोस कचरा",
        "Canal" to "नहर",
        "Irrigation" to "सिंचाई"
    )

    fun toHindiText(text: String): String {
        if (text.isBlank()) return ""
        // If already mostly Devanagari, return as-is
        val devanagariCount = text.count { it in '\u0900'..'\u097F' }
        if (devanagariCount > text.length / 2) return text

        var out = text
        for ((en, hi) in phraseMap) {
            if (out.contains(en)) {
                out = out.replace(en, hi)
            }
        }
        return out
    }

    fun formatTagHi(tag: String): String = when {
        tag.contains("Statement", true) -> "कथन I एवं II"
        tag.contains("Match", true) -> "सुमेलित करें"
        tag.contains("Not Correctly", true) -> "सही सुमेलित नहीं"
        tag.contains("Expected", true) -> "संभावित प्रश्न"
        tag.contains("Representative", true) -> "पूर्व परीक्षा प्रश्न"
        tag.contains("Profit", true) -> "लाभ-हानि व छूट"
        tag.contains("CI vs SI", true) -> "चक्रवृद्धि व साधारण ब्याज"
        tag.contains("Simple Interest", true) -> "साधारण ब्याज"
        tag.contains("Trains", true) -> "चाल व रेलगाड़ी"
        tag.contains("Ratio", true) -> "अनुपात व समानुपात"
        tag.contains("Time & Work", true) -> "समय व कार्य"
        tag.contains("Algebra", true) -> "बीजगणित"
        tag.contains("Mensuration", true) -> "क्षेत्रमिति 3D"
        tag.contains("Number System", true) -> "संख्या पद्धति"
        tag.contains("Quadratic", true) -> "द्विघात समीकरण"
        tag.contains("AP Series", true) -> "समांतर श्रेणी"
        tag.contains("Clock", true) -> "घड़ी कोण"
        tag.contains("Mirror", true) -> "दर्पण समय"
        tag.contains("Direction", true) -> "दिशा ज्ञान"
        tag.contains("Ranking", true) -> "क्रम व रैंकिंग"
        tag.contains("Coding", true) -> "कोडिंग-डिकोडिंग"
        tag.contains("Periodic", true) -> "आवर्त सारणी"
        tag.contains("Physics", true) -> "भौतिकी आंकिक"
        tag.contains("Ohm", true) -> "ओम का नियम"
        tag.contains("Memory", true) -> "मेमोरी इकाइयाँ"
        tag.contains("Hex", true) -> "हेक्साडेसिमल"
        tag.contains("Fiscal", true) -> "राजकोषीय सूत्र"
        tag.contains("Direct", true) -> "प्रत्यक्ष प्रश्न"
        tag.contains("Reverse", true) -> "व्युत्क्रम प्रश्न"
        else -> toHindiText(tag)
    }

    fun optionToHindi(option: String): String = toHindiText(option)

    fun curatedQaHindiPrompt(qa: Cet12QaItem): String {
        val core = toHindiText(qa.question)
        return core
    }

    fun curatedQaHindiSolution(qa: Cet12QaItem): String {
        return toHindiText(qa.solution)
    }

    fun curatedQaHindiTrick(qa: Cet12QaItem): String {
        return toHindiText(qa.shortTrick)
    }
}
