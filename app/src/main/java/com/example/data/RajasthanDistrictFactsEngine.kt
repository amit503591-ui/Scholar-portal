package com.example.data

data class DistrictFactItem(
    val id: String,
    val districtNameEn: String,
    val districtNameHi: String,
    val region: String,
    val categoryEn: String,
    val categoryHi: String,
    val factEn: String,
    val factHi: String
)

/**
 * Generates clean, structured, verified bilingual (EN + हिंदी) fact cards and
 * comparative statewide rankings from all 41 Rajasthan districts — zero filler.
 */
object RajasthanDistrictFactsEngine {

    val statewideComparativeFacts: List<DistrictFactItem> = listOf(
        DistrictFactItem("rj_cmp_1", "Jaisalmer", "जैसलमेर", "Thar", "Area Rank", "क्षेत्रफल", "Largest district in Rajasthan by area (38,401 sq km) and lowest population density (17/sq km).", "क्षेत्रफल की दृष्टि से सबसे बड़ा जिला (38,401 वर्ग किमी) व न्यूनतम जनसंख्या घनत्व (17/वर्ग किमी)।"),
        DistrictFactItem("rj_cmp_2", "Jhalawar", "झालावाड़", "Hadoti", "Climate", "जलवायु", "Receives highest annual rainfall (~100 cm) and is the most humid district in Rajasthan.", "राजस्थान में सर्वाधिक वर्षा (~100 सेमी) एवं सबसे आर्द्र जिला।"),
        DistrictFactItem("rj_cmp_3", "Phalodi", "फलौदी", "Marwar", "Climate & Solar", "जलवायु व सौर ऊर्जा", "Driest/hottest weather belt; hosts Bhadla Solar Park, one of the world's largest solar parks (>2,245 MW).", "सबसे शुष्क/गर्म क्षेत्र; विश्व के सबसे बड़े सोलर पार्कों में शामिल भड़ला सोलर पार्क (>2,245 MW)।"),
        DistrictFactItem("rj_cmp_4", "Churu", "चूरू", "Shekhawati", "Geography", "भूगोल", "One of the districts with NO perennial river (alongside Bikaner & Phalodi); extreme summer-winter range.", "चूरू, बीकानेर व फलौदी में कोई बारहमासी नदी नहीं बहती; सर्वाधिक तापान्तर।"),
        DistrictFactItem("rj_cmp_5", "Nagaur", "नागौर", "Marwar", "Polity", "राजव्यवस्था", "Cradle of India's 3-tier Panchayati Raj (launched at Bagdari village on 2 Oct 1959).", "बगदरी गाँव (2 अक्टूबर 1959) से भारत में त्रि-स्तरीय पंचायती राज की शुरुआत।"),
        DistrictFactItem("rj_cmp_6", "Sirohi", "सिरोही", "Marwar", "Peak", "सर्वोच्च चोटी", "Guru Shikhar (1,722 m) in Mount Abu is the highest peak of the Aravalli Range.", "माउंट आबू में गुरु शिखर (1,722 मीटर) अरावली की सर्वोच्च चोटी है।"),
        DistrictFactItem("rj_cmp_7", "Dholpur", "धौलपुर", "Brij", "Geography", "भूगोल", "Easternmost district of Rajasthan — sees the first sunrise and first sunset in the state.", "राजस्थान का सबसे पूर्वी जिला — राज्य में सर्वप्रथम सूर्योदय एवं सूर्यास्त।"),
        DistrictFactItem("rj_cmp_8", "Banswara", "बांसवाड़ा", "Bagar", "Latitude", "अक्षांश", "Tropic of Cancer (23°30′N) passes through Kushalgarh (Banswara) and edge of Dungarpur.", "कर्क रेखा (23°30′ उ.) बांसवाड़ा (कुशलगढ़) एवं डूंगरपुर की सीमा से गुजरती है।"),
        DistrictFactItem("rj_cmp_9", "Sri Ganganagar", "श्रीगंगानगर", "Thar", "Geography", "भूगोल", "Northernmost district (Kona village); called 'Food Basket of Rajasthan' due to Gang Canal.", "सबसे उत्तरी जिला (कोना गाँव); गंग नहर के कारण 'अन्न का कटोरा'।"),
        DistrictFactItem("rj_cmp_10", "Jaipur", "जयपुर", "Dhundhar", "Heritage & Capital", "राजधानी", "Capital since 30 March 1949; Walled City & Jantar Mantar are UNESCO World Heritage Sites.", "30 मार्च 1949 से राजधानी; परकोटा शहर व जंतर-मंतर UNESCO विश्व धरोहर स्थल।"),
        DistrictFactItem("rj_cmp_11", "Pratapgarh", "प्रतापगढ़", "Bagar", "Dam & GI", "बांध व GI", "Jakham Dam (81 m) is Rajasthan's highest dam; Thewa gold-glass art holds GI tag.", "जाखम बांध (81 मी.) राज्य का सबसे ऊँचा बांध; थेवा कला को GI टैग।"),
        DistrictFactItem("rj_cmp_12", "Rajsamand", "राजसमंद", "Mewar", "RTI & Fort", "RTI व दुर्ग", "Birthplace of India's RTI movement (Bhim/Devdungri); Kumbhalgarh has a 36-km UNESCO wall.", "भारत के सूचना का अधिकार (RTI) आंदोलन की जन्मभूमि; कुंभलगढ़ की 36 किमी दीवार।"),
        DistrictFactItem("rj_cmp_13", "Alwar", "अलवर", "Matsya", "Integration", "एकीकरण", "Capital of Matsya Union (18 Mar 1948) — Stage 1 of Rajasthan integration.", "मत्स्य संघ (18 मार्च 1948) की राजधानी — राजस्थान एकीकरण का प्रथम चरण।"),
        DistrictFactItem("rj_cmp_14", "Ajmer", "अजमेर", "Dhundhar", "Admin & Final Stage", "प्रशासन", "Merged on 1 Nov 1956 (final 7th stage of integration); houses RPSC, RBSE & Revenue Board HQ.", "1 नवंबर 1956 को अंतिम चरण में विलय; RPSC, RBSE व राजस्व मंडल का मुख्यालय।"),
        DistrictFactItem("rj_cmp_15", "Balotra", "बालोतरा", "Marwar", "Hydrology & Refinery", "नदी व रिफाइनरी", "Luni River turns saline at Balotra; houses Pachpadra HPCL Refinery & 98% pure salt lake.", "लूनी नदी बालोतरा में खारी हो जाती है; पचपदरा रिफाइनरी व शुद्धतम नमक झील।"),
        DistrictFactItem("rj_cmp_16", "Jodhpur", "जोधपुर", "Marwar", "Judiciary", "न्यायपालिका", "Principal seat of the Rajasthan High Court (established 1949); known as Sun/Blue City.", "राजस्थान उच्च न्यायालय की मुख्य पीठ (1949); सूर्य/नीली नगरी।"),
        DistrictFactItem("rj_cmp_17", "Bhilwara", "भीलवाड़ा", "Mewar", "Economy & History", "अर्थव्यवस्था", "Known as 'Manchester of Rajasthan'; site of longest non-violent Bijolia Peasant Movement (1897–1941).", "'राजस्थान का मैनचेस्टर'; ऐतिहासिक बिजौलिया किसान आंदोलन (1897–1941)।"),
        DistrictFactItem("rj_cmp_18", "Hanumangarh", "हनुमानगढ़", "Thar", "Archaeology", "पुरातत्व", "Kalibangan Indus Valley site (ploughed fields, fire altars) & oldest Bhatner Fort (295 AD).", "कालीबंगा हड़प्पा स्थल (जुते खेत, अग्निवेदिकाएँ) व सबसे पुराना भटनेर दुर्ग।"),
        DistrictFactItem("rj_cmp_19", "Baran", "बारां", "Hadoti", "Tribe & Crater", "जनजाति", "Only PVTG tribe (Sahariya) concentration; Ramgarh crater is India's 3rd meteor-impact site.", "एकमात्र आदिम जनजाति सहरिया का मुख्य क्षेत्र; रामगढ़ उल्कापिंड क्रेटर।"),
        DistrictFactItem("rj_cmp_20", "Tonk", "टोंक", "Dhundhar", "History & Water", "इतिहास व जल", "Only former Muslim princely state in Rajasthan (1817); Bisalpur Dam supplies Jaipur, Ajmer & Tonk.", "एकमात्र पूर्व मुस्लिम रियासत (1817); बीसलपुर बांध से जयपुर-अजमेर-टोंक पेयजल।")
    )

    /**
     * Produces structured bilingual fact items from every field of all 41 districts
     * (History, Forts, Geography, Rivers, Folk Dance, Folk Songs, Fairs, Economy, GI, Polity/Admin, Tradition/Art).
     */
    fun buildAllFacts(districts: List<RajasthanDistrict> = RajasthanDistrictsCatalog.districts): List<DistrictFactItem> {
        val out = ArrayList<DistrictFactItem>(districts.size * 11 + statewideComparativeFacts.size)
        out.addAll(statewideComparativeFacts)
        for (d in districts) {
            out += DistrictFactItem("${d.id}_f1", d.nameEn, d.nameHi, d.region, "Folk Dance", "लोकनृत्य", "${d.nameEn} folk dances: ${d.folkDance}", "${d.nameHi} के प्रमुख लोकनृत्य: ${d.folkDance}")
            out += DistrictFactItem("${d.id}_f2", d.nameEn, d.nameHi, d.region, "Folk Songs", "लोकगीत", "${d.nameEn} folk music & songs: ${d.folkSongs}", "${d.nameHi} के लोकगीत व संगीत: ${d.folkSongs}")
            out += DistrictFactItem("${d.id}_f3", d.nameEn, d.nameHi, d.region, "History", "इतिहास", d.history, "${d.nameHi} इतिहास: ${d.history}")
            out += DistrictFactItem("${d.id}_f4", d.nameEn, d.nameHi, d.region, "Forts & Heritage", "किले व विरासत", "Key heritage sites of ${d.nameEn}: ${d.fortOrHeritage}", "${d.nameHi} के प्रमुख किले/स्मारक: ${d.fortOrHeritage}")
            out += DistrictFactItem("${d.id}_f5", d.nameEn, d.nameHi, d.region, "Geography", "भूगोल", d.geography, "${d.nameHi} भूगोल: ${d.geography}")
            out += DistrictFactItem("${d.id}_f6", d.nameEn, d.nameHi, d.region, "Rivers & Lakes", "नदियाँ व झीलें", "Water bodies in ${d.nameEn}: ${d.riverOrLake}", "${d.nameHi} की नदियाँ/झीलें: ${d.riverOrLake}")
            out += DistrictFactItem("${d.id}_f7", d.nameEn, d.nameHi, d.region, "Fairs & Festivals", "मेले व त्योहार", "Major fairs/festivals in ${d.nameEn}: ${d.fairOrFestival}", "${d.nameHi} के प्रमुख मेले/त्योहार: ${d.fairOrFestival}")
            out += DistrictFactItem("${d.id}_f8", d.nameEn, d.nameHi, d.region, "Economics", "अर्थव्यवस्था", d.economics, "${d.nameHi} अर्थव्यवस्था व उद्योग: ${d.economics}")
            out += DistrictFactItem("${d.id}_f9", d.nameEn, d.nameHi, d.region, "Minerals & GI", "खनिज व GI टैग", "${d.nameEn} minerals/GI: ${d.mineralOrGi}", "${d.nameHi} के खनिज व GI उत्पाद: ${d.mineralOrGi}")
            out += DistrictFactItem("${d.id}_f10", d.nameEn, d.nameHi, d.region, "Politics & Admin", "राजनीति व प्रशासन", d.politicsAndAdmin, "${d.nameHi} राजनीति व लोक प्रशासन: ${d.politicsAndAdmin}")
            out += DistrictFactItem("${d.id}_f11", d.nameEn, d.nameHi, d.region, "Tradition & Art", "परंपरा व कला", d.traditionAndArt, "${d.nameHi} परंपरा, बोली व कला: ${d.traditionAndArt}")
        }
        return out
    }
}
