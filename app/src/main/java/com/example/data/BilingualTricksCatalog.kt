package com.example.data

import androidx.compose.runtime.compositionLocalOf
import com.example.data.model.ExamFactTopic

enum class ContentLanguage(val label: String) {
    ENGLISH("English"),
    HINDI("शुद्ध हिंदी"),
    BOTH("Both / दोनों")
}

val LocalStudyLanguage = compositionLocalOf { ContentLanguage.BOTH }

/**
 * Splits bilingual option text formatted as "English / हिंदी" according to the
 * selected [ContentLanguage] so Pure Hindi mode displays Devanagari cleanly.
 */
fun localizedOption(option: String, lang: ContentLanguage): String {
    if (!option.contains(" / ")) return option
    val parts = option.split(" / ", limit = 2)
    val left = parts[0].trim()
    val right = parts[1].trim()
    val leftHasHi = left.any { it in '\u0900'..'\u097F' }
    val rightHasHi = right.any { it in '\u0900'..'\u097F' }
    return when (lang) {
        ContentLanguage.HINDI -> when {
            rightHasHi -> right
            leftHasHi -> left
            else -> option
        }
        ContentLanguage.ENGLISH -> when {
            !leftHasHi -> left
            !rightHasHi -> right
            else -> option
        }
        ContentLanguage.BOTH -> option
    }
}

data class TopicBilingualMeta(
    val hindiTitle: String,
    val trickEn: String,
    val trickHi: String,
    val hindiFacts: List<String> = emptyList()
)

object BilingualTricksCatalog {

    private val byId: Map<String, TopicBilingualMeta> = mapOf(
        // --- POLITY ---
        "pol_articles" to TopicBilingualMeta(
            hindiTitle = "प्रमुख संवैधानिक अनुच्छेद (तथ्य)",
            trickEn = "14–18 Equality, 19–22 Freedom, 23–24 Exploitation, 25–28 Religion, 29–30 Culture, 32 Writs — 'E-F-E-R-C-W'.",
            trickHi = "ट्रिक 'समान-स्वतंत्र-शोषण-धर्म-संस्कृति-उपचार': 14-18 समता, 19-22 स्वतंत्रता, 23-24 शोषण, 25-28 धर्म, 29-30 शिक्षा, 32 संवैधानिक उपचार।",
            hindiFacts = listOf(
                "अनुच्छेद 14: विधि के समक्ष समता। अनुच्छेद 17: अस्पृश्यता का अंत। अनुच्छेद 19: वाक् एवं अभिव्यक्ति की स्वतंत्रता।",
                "अनुच्छेद 21: प्राण एवं दैहिक स्वतंत्रता; अनुच्छेद 21A: 6–14 वर्ष निःशुल्क अनिवार्य शिक्षा।",
                "अनुच्छेद 32: संवैधानिक उपचारों का अधिकार ('संविधान की आत्मा' — डॉ. आंबेडकर)।",
                "अनुच्छेद 40: ग्राम पंचायत; अनुच्छेद 44: समान नागरिक संहिता; अनुच्छेद 51A: मौलिक कर्तव्य।"
            )
        ),
        "polity_constitutional_bodies" to TopicBilingualMeta(
            hindiTitle = "संवैधानिक एवं वैधानिक निकाय",
            trickEn = "E-U-F-C-A-A: EC 324, UPSC 315, Finance 280, CAG 148, AG 76, Advocate Gen 165.",
            trickHi = "ट्रिक: निर्वाचन 324, UPSC 315, वित्त आयोग 280, CAG 148, महान्यायवादी 76, महाधिवक्ता 165।"
        ),
        "polity_important_writs" to TopicBilingualMeta(
            hindiTitle = "पाँच रिट एवं आपातकालीन प्रावधान",
            trickEn = "HM-PCQ: Habeas (body), Mandamus (command), Prohibition (stop), Certiorari (quash), Quo Warranto (authority). Emergencies +4 rule: 352 → 356 → 360.",
            trickHi = "ट्रिक 'बं-पर-प्र-उ-अ': बंदी प्रत्यक्षीकरण, परमादेश, प्रतिषेध, उत्प्रेषण, अधिकार पृच्छा। आपातकाल (+4 नियम): 352 राष्ट्रीय, 356 राष्ट्रपति शासन, 360 वित्तीय।"
        ),
        "pol_sc_cases" to TopicBilingualMeta(
            hindiTitle = "सुप्रीम कोर्ट के ऐतिहासिक निर्णय",
            trickEn = "K-M-S-P-I-V: Kesavananda (1973 Basic Structure), Maneka (1978 Art 21), S.R. Bommai (1994 Art 356), Puttaswamy (2017 Privacy), Indra Sawhney (1992 50% cap), Vishaka (1997).",
            trickHi = "ट्रिक: केशवानंद (मूल ढाँचा 1973), मेनका (अनु. 21 विस्तार 1978), बोम्मई (अनु. 356), पुट्टस्वामी (निजता 2017), इंदिरा साहनी (50% सीमा)।"
        ),

        // --- HISTORY ---
        "history_governor_generals" to TopicBilingualMeta(
            hindiTitle = "प्रमुख गवर्नर-जनरल, वायसराय एवं सुधार",
            trickEn = "H-C-B-D-C: Hastings (1773 Regulating), Cornwallis (Permanent Settlement), Bentinck (Sati 1829), Dalhousie (Rail 1853/Lapse), Canning (1857/1st Viceroy).",
            trickHi = "ट्रिक 'वारेन-कॉर्न-बेंटिक-डल-कैन': हेस्टिंग्स (SC कलकत्ता 1774), कॉर्नवालिस (स्थायी बंदोबस्त), बेंटिक (सती प्रथा 1829), डलहौजी (रेल 1853), कैनिंग (प्रथम वायसराय)।"
        ),
        "history_socio_religious" to TopicBilingualMeta(
            hindiTitle = "19वीं सदी के सामाजिक-धार्मिक सुधार आंदोलन",
            trickEn = "1828 Brahmo (Roy), 1873 Satyashodhak (Phule), 1875 Arya (Dayanand), 1897 Ramakrishna (Vivekananda).",
            trickHi = "ट्रिक 'ब-स-आ-रा': 1828 ब्रह्म समाज (राममोहन राय), 1873 सत्यशोधक (फुले), 1875 आर्य समाज (दयानंद), 1897 रामकृष्ण मिशन (विवेकानंद)।"
        ),

        // --- GEOGRAPHY ---
        "geo_biosphere_ramsar" to TopicBilingualMeta(
            hindiTitle = "बायोस्फीयर रिजर्व, मिट्टी के प्रकार एवं फसलें",
            trickEn = "Tropic of Cancer 8 States — 'G-R-M-C-J-W-T-M': Gujarat, Rajasthan, MP, Chhattisgarh, Jharkhand, West Bengal, Tripura, Mizoram.",
            trickHi = "कर्क रेखा के 8 राज्य ट्रिक 'मित्र पर गमछा झार': मिजोरम, त्रिपुरा, पश्चिम बंगाल, राजस्थान, गुजरात, मध्य प्रदेश, छत्तीसगढ़, झारखंड।"
        ),
        "geo_world" to TopicBilingualMeta(
            hindiTitle = "विश्व जलडमरूमध्य, महासागरीय धाराएँ एवं वायुमंडल",
            trickEn = "Atmosphere Layers — 'Trust Me In The Exam': Troposphere → Stratosphere → Mesosphere → Thermosphere → Exosphere.",
            trickHi = "वायुमंडल परतें ट्रिक 'क्षोभ-सम-मध्य-आयन-बाह्य': क्षोभमंडल (मौसम) → समताप (ओजोन) → मध्यमंडल → आयनमंडल → बाह्यमंडल।"
        ),

        // --- ECONOMY ---
        "econ_monetary_fiscal" to TopicBilingualMeta(
            hindiTitle = "मौद्रिक नीति उपकरण, मुद्रास्फीति एवं बजट शब्दावली",
            trickEn = "CRR = Cash with RBI (no interest). SLR = Self-Liquid with bank. Primary Deficit = Fiscal − Interest ('P = F − I').",
            trickHi = "ट्रिक: CRR = RBI के पास नकद; SLR = बैंक के पास तरल। प्राथमिक घाटा = राजकोषीय घाटा − ब्याज भुगतान।"
        ),
        "eco_agri_ins" to TopicBilingualMeta(
            hindiTitle = "कृषि, बीमा, नियामक संस्थाएँ एवं पंचवर्षीय योजनाएँ",
            trickEn = "Regulators: SEBI (Shares), IRDAI (Insurance), PFRDA (Pension), NABARD (Agri 1982). PSL = 40% (18% Agri).",
            trickHi = "ट्रिक: SEBI (शेयर), IRDAI (बीमा), PFRDA (पेंशन), NABARD (कृषि 1982)। PSL लक्ष्य = 40% (कृषि 18%)।"
        ),

        // --- SCIENCE ---
        "sci_physics_laws" to TopicBilingualMeta(
            hindiTitle = "भौतिकी नियम, SI मात्रक एवं अंतरिक्ष उपलब्धियाँ",
            trickEn = "Fat-free mirror trick: 'ConCAVE = Close/Headlights/Dentist'; 'ConVEX = View rear/Wide'. Sound: Solid > Liquid > Gas (0 in vacuum).",
            trickHi = "ट्रिक: अवतल दर्पण = दंत चिकित्सक/हेडलाइट; उत्तल दर्पण = वाहन का साइड मिरर। ध्वनि गति: ठोस > द्रव > गैस (निर्वात में 0)।"
        ),
        "sci_biology_systems" to TopicBilingualMeta(
            hindiTitle = "मानव जीवविज्ञान, विटामिन एवं कमी से रोग",
            trickEn = "Fat-soluble Vitamins: 'K-E-D-A' (कीड़ा). Water-soluble: 'B & C'. Donor: O−; Receiver: AB+.",
            trickHi = "ट्रिक 'कीड़ा' (K-E-D-A): वसा में घुलनशील विटामिन। जल में घुलनशील: B और C। सर्वदाता O−, सर्वग्राही AB+।"
        ),
        "sci_space_def" to TopicBilingualMeta(
            hindiTitle = "अंतरिक्ष मिशन, रक्षा प्रणाली एवं नोबेल खोजें",
            trickEn = "IGMDP Missiles — 'P-A-T-N-A': Prithvi, Agni, Trishul, Nag, Akash.",
            trickHi = "मिसाइल ट्रिक 'पटना (PATNA)': पृथ्वी, अग्नि, त्रिशूल, नाग, आकाश।"
        ),

        // --- RSSB RAJASTHAN ---
        "rssb_rj_admin_symbols" to TopicBilingualMeta(
            hindiTitle = "RSSB राजस्थान: प्रशासनिक ढाँचा एवं राज्य प्रतीक",
            trickEn = "Rajasthan Symbols — 'Go-Chi-Ca-Khe-Ro-Gho': Godawan, Chinkara, Camel, Khejri, Rohida, Ghoomar. Seats: 200 VS, 25 LS, 10 RS.",
            trickHi = "ट्रिक: राज्य पक्षी गोडावण, पशु चिंकारा व ऊँट, वृक्ष खेजड़ी, पुष्प रोहिड़ा, नृत्य घूमर। सीटें: विधानसभा 200, लोकसभा 25, राज्यसभा 10।",
            hindiFacts = listOf(
                "राजधानी जयपुर (स्थापना 1727, सवाई जयसिंह द्वितीय)। उच्च न्यायालय: जोधपुर (पीठ: जयपुर)।",
                "पंचायती राज की शुरुआत: 2 अक्टूबर 1959, बगदरी गांव (नागौर)।",
                "RSSB मुख्यालय: दुर्गापुरा, जयपुर (स्थापना 2014)।"
            )
        ),
        "rssb_rj_geography_rivers" to TopicBilingualMeta(
            hindiTitle = "RSSB राजस्थान भूगोल: भौतिक प्रदेश, नदियाँ एवं झीलें",
            trickEn = "Mahi = 'M' cuts Tropic of Cancer TWICE. Luni turns salty after Balotra. Highest Aravalli: 'Gu-Se-D-J' (Guru Shikhar 1722, Ser 1597).",
            trickHi = "ट्रिक: माही नदी कर्क रेखा को 2 बार काटती है। गुरु शिखर 1722 मी., सेर 1597 मी.। लूणी बालोतरा के बाद खारी।"
        ),
        "rssb_rj_history_dynasties" to TopicBilingualMeta(
            hindiTitle = "RSSB राजस्थान इतिहास: राजपूत वंश, युद्ध एवं एकीकरण",
            trickEn = "Integration 7 Stages dates: '18-25-18-30-15-26-1' (1948: 18 Mar, 25 Mar, 18 Apr; 1949: 30 Mar, 15 May; 1950: 26 Jan; 1956: 1 Nov). First stage: Matsya 'ABCD' (Alwar, Bharatpur, Karauli, Dholpur).",
            trickHi = "एकीकरण ट्रिक '18-25-18-30-15-26-1'। प्रथम चरण मत्स्य संघ 'ABCD': अलवर, भरतपुर, करौली, धौलपुर (18 मार्च 1948 → पूर्ण 1 नव. 1956)।"
        ),
        "rssb_rj_1857_movements" to TopicBilingualMeta(
            hindiTitle = "RSSB राजस्थान: 1857 क्रांति, किसान एवं प्रजामंडल आंदोलन",
            trickEn = "6 Cantonments 'Na-Ne-E-De-Be-Khe': Nasirabad, Neemuch, Erinpura, Deoli, Beawar, Kherwara (last 2 didn't revolt!).",
            trickHi = "6 छावनियाँ ट्रिक 'ननी-ए-दे-बे-खे': नसीराबाद (प्रथम 28 मई), नीमच, एरिनपुरा, देवली, ब्यावर व खेरवाड़ा (इन 2 ने भाग नहीं लिया)।"
        ),
        "rssb_rj_forts_architecture" to TopicBilingualMeta(
            hindiTitle = "RSSB कला-संस्कृति: दुर्ग, मंदिर एवं UNESCO स्थल",
            trickEn = "6 UNESCO Hill Forts — 'Cheeku-Gaajar-Aam': Chittorgarh, Kumbhalgarh, Gagron, Jaisalmer, Ranthambore, Amber.",
            trickHi = "6 UNESCO पहाड़ी दुर्ग ट्रिक 'चीकू-गाजर-आम': चित्तौड़गढ़, कुंभलगढ़, गागरोन, जैसलमेर, रणथंभौर, आमेर (2013)।"
        ),
        "rssb_rj_folk_saints_fairs" to TopicBilingualMeta(
            hindiTitle = "RSSB लोक नृत्य, पंच पीर, संत एवं प्रमुख मेले",
            trickEn = "Panch Pirs — 'Pa-Go-Ra-Ha-Me': Pabuji, Gogaji, Ramdevji, Hadbuji, Mehaji. (NOT Tejaji!)",
            trickHi = "पंच पीर ट्रिक 'पा-गो-रा-ह-मे': पाबूजी, गोगाजी, रामदेवजी, हड़बूजी, मेहाजी (तेजाजी पंच पीर में शामिल नहीं!)।"
        ),
        "rssb_rj_paintings_crafts" to TopicBilingualMeta(
            hindiTitle = "RSSB चित्रकला, हस्तशिल्प एवं GI टैग",
            trickEn = "Bani Thani = Kishangarh (Nihal Chand). Blue Pottery = Jaipur (Kripal Singh). Thewa = Pratapgarh (Gold on Glass). Phad = Shahpura.",
            trickHi = "ट्रिक: बनी-ठनी = किशनगढ़ (निहालचंद), ब्लू पॉटरी = जयपुर, थेवा कला = प्रतापगढ़, फड़ = शाहपुरा, उस्ता = बीकानेर।"
        ),
        "rssb_rj_economy_minerals" to TopicBilingualMeta(
            hindiTitle = "RSSB अर्थव्यवस्था: खनिज, ऊर्जा, फसलें एवं संस्थाएँ",
            trickEn = "Zinc/Lead = Zawar (Udaipur); Copper = Khetri; Rock Phosphate = Jhamarkotra; Solar = Bhadla; Atomic = Rawatbhata.",
            trickHi = "ट्रिक: सीसा-जस्ता = जावर, ताँबा = खेतड़ी, रॉक फॉस्फेट = झामरकोटड़ा, सौर ऊर्जा = भड़ला, परमाणु = रावतभाटा।"
        ),
        "rssb_rj_polity_institutions" to TopicBilingualMeta(
            hindiTitle = "RSSB राजव्यवस्था: राज्यपाल, RPSC, SEC एवं लोकायुक्त",
            trickEn = "1st Governor: Gurmukh Nihal Singh (1956). 1st Elected CM: Tikaram Paliwal (1952). SEC = Art 243K/243ZA. RPSC HQ = Ajmer.",
            trickHi = "ट्रिक: प्रथम राज्यपाल गुरुमुख निहाल सिंह; प्रथम निर्वाचित CM टीकाराम पालीवाल; RPSC अजमेर; प्रथम लोकायुक्त आई.डी. दुआ।"
        ),
        "rssb_rj_wildlife_ramsar" to TopicBilingualMeta(
            hindiTitle = "RSSB वन्यजीव: टाइगर रिजर्व, राष्ट्रीय उद्यान एवं रामसर",
            trickEn = "5 Tiger Reserves — 'Ra-Sa-Mu-Ra-Dho': Ranthambore, Sariska, Mukundra, Ramgarh Vishdhari, Dholpur–Karauli. 2 Ramsar: Keoladeo & Sambhar.",
            trickHi = "5 टाइगर रिजर्व ट्रिक 'र-स-मु-रा-धौ': रणथंभौर, सरिस्का, मुकुंदरा, रामगढ़ विषधारी, धौलपुर-करौली। 2 रामसर: केवलादेव व सांभर।"
        ),
        "rssb_hindi_grammar_core" to TopicBilingualMeta(
            hindiTitle = "RSSB सामान्य हिंदी: व्याकरण शॉर्ट ट्रिक्स",
            trickEn = "Samas 6 types — 'A-Ta-Ka-Dvi-Dva-Ba': Avyayibhav (prefix), Tatpurush (case), Karmadharaya (adj), Dvigu (number), Dvandva (pair), Bahuvrihi (3rd meaning).",
            trickHi = "समास ट्रिक 'अब-त-क-द्वि-द्वं-ब': अव्ययीभाव (यथा/प्रति), तत्पुरुष (कारक), कर्मधारय (विशेषण), द्विगु (संख्या), द्वंद्व (योजक), बहुव्रीहि (तीसरा अर्थ)।"
        ),
        "rssb_pashu_parichar_computer" to TopicBilingualMeta(
            hindiTitle = "RSSB पशु परिचर एवं कंप्यूटर: नस्लें एवं बेसिक्स",
            trickEn = "Chokla = 'Merino of India' (Sheep). Rathi = 'Kamdhenu of RJ' (Cow). NRCC = Bikaner. CSWRI = Avikanagar (Tonk).",
            trickHi = "ट्रिक: चोकला = भारत की मेरिनो (भेड़), राठी = राजस्थान की कामधेनु (गाय), ऊँट केंद्र = बीकानेर, भेड़ केंद्र = अविकानगर।"
        ),

        // --- BASIC COMPUTER INSTRUCTOR (BCI) & SCI/IA ---
        "bci_fundamentals_digital_logic" to TopicBilingualMeta(
            hindiTitle = "BCI: संख्या पद्धति, बूलियन बीजगणित एवं लॉजिक गेट्स",
            trickEn = "Universal Gates: 'N-N' (NAND & NOR). 2's comp = Flip bits + 1. Octal = 3-bit group; Hex = 4-bit group.",
            trickHi = "ट्रिक: यूनिवर्सल गेट = NAND और NOR। 2's कॉम्प्लीमेंट = बिट पलटें + 1। ऑक्टल 3-बिट, हेक्स 4-बिट समूह।"
        ),
        "bci_memory_office" to TopicBilingualMeta(
            hindiTitle = "BCI: कंप्यूटर आर्किटेक्चर, मेमोरी एवं MS Office",
            trickEn = "Fastest memory: 'R-C-R-S-H' (Register → Cache → RAM → SSD → HDD). SRAM = Cache (Fast/No refresh); DRAM = RAM (Capacitor/Refresh).",
            trickHi = "मेमोरी गति ट्रिक 'र-कै-रै-SSD-HDD'। SRAM = कैश (तेज), DRAM = मुख्य RAM (रिफ्रेश जरूरी)।"
        ),
        "bci_programming_oop" to TopicBilingualMeta(
            hindiTitle = "BCI: C, C++, Java, Python एवं OOP सिद्धांत",
            trickEn = "4 OOP Pillars — 'A-E-I-P': Abstraction, Encapsulation, Inheritance, Polymorphism. Python immutable: 'int, float, str, tuple'.",
            trickHi = "OOP के 4 स्तंभ 'AEIP': एब्स्ट्रैक्शन, इनकैप्सुलेशन, इनहेरिटेंस, पॉलीमॉर्फिज्म। Python अपरिवर्तनीय: int, float, str, tuple।"
        ),
        "bci_dsa_algorithms" to TopicBilingualMeta(
            hindiTitle = "BCI: डेटा स्ट्रक्चर, ट्री, ग्राफ एवं कॉम्प्लेक्सिटी",
            trickEn = "Stack = LIFO (DFS/Undo). Queue = FIFO (BFS). BST Inorder = ALWAYS SORTED! Merge/Heap Sort = O(n log n) always.",
            trickHi = "ट्रिक: Stack = LIFO (DFS), Queue = FIFO (BFS)। BST का Inorder हमेशा क्रमबद्ध! Merge Sort सदैव O(n log n)।"
        ),
        "bci_operating_systems" to TopicBilingualMeta(
            hindiTitle = "BCI: ऑपरेटिंग सिस्टम, शेड्यूलिंग एवं डेडलॉक",
            trickEn = "Coffman 4 Deadlock conditions — 'M-H-N-C': Mutual exclusion, Hold & Wait, No preemption, Circular wait. Belady hits FIFO only!",
            trickHi = "डेडलॉक 4 शर्तें 'MHNC': Mutual Exclusion, Hold & Wait, No Preemption, Circular Wait। बेलेडी विसंगति केवल FIFO में!"
        ),
        "bci_dbms_sql" to TopicBilingualMeta(
            hindiTitle = "BCI: DBMS, नॉर्मलाइजेशन, ACID एवं SQL",
            trickEn = "NF Ladder: 1NF Atomic → 2NF No Partial → 3NF No Transitive → BCNF Determinant = Candidate Key. SQL Order: 'F-W-G-H-S-O-L'.",
            trickHi = "ट्रिक: 1NF परमाणु, 2NF आंशिक हटाओ, 3NF संक्रामक हटाओ। SQL क्रम 'F-W-G-H-S-O-L' (FROM→WHERE→GROUP→HAVING→SELECT→ORDER→LIMIT)।"
        ),
        "bci_networks_cyber" to TopicBilingualMeta(
            hindiTitle = "BCI: कंप्यूटर नेटवर्क, OSI लेयर एवं साइबर सुरक्षा",
            trickEn = "OSI Bottom-Up — 'Please Do Not Throw Sausage Pizza Away': Physical, Data Link, Network, Transport, Session, Presentation, Application.",
            trickHi = "OSI 7 लेयर ट्रिक (नीचे से): भौतिक → डेटा लिंक → नेटवर्क → ट्रांसपोर्ट → सेशन → प्रेजेंटेशन → एप्लिकेशन। पोर्ट: HTTPS=443, HTTP=80, DNS=53।"
        ),
        "bci_se_web_tech" to TopicBilingualMeta(
            hindiTitle = "BCI: सॉफ्टवेयर इंजीनियरिंग, टेस्टिंग एवं वेब तकनीक",
            trickEn = "Best Design Rule: 'HiCo – LoCo' (High Cohesion, Low Coupling). HTTP: 200 OK, 301 Redirect, 401 Auth, 403 Forbidden, 404 Not Found, 500 Server.",
            trickHi = "श्रेष्ठ डिज़ाइन नियम: उच्च कोहिजन + निम्न कपलिंग। HTTP: 200 सही, 401 अनधिकृत, 403 प्रतिबंधित, 404 नहीं मिला, 500 सर्वर त्रुटि।"
        ),
        "bci_sad_co" to TopicBilingualMeta(
            hindiTitle = "BCI: सिस्टम विश्लेषण (SAD), DFD एवं पाइपलाइनिंग",
            trickEn = "Feasibility — 'T-E-L-O-S': Technical, Economic, Legal, Operational, Schedule. Pipeline Hazards: Structural, Data (RAW/WAR/WAW), Control.",
            trickHi = "फिजिबिलिटी ट्रिक 'TELOS': तकनीकी, आर्थिक, कानूनी, परिचालन, समय। लेवल-0 DFD को कॉन्टेक्स्ट डायग्राम कहते हैं।"
        ),
        "bci_pedagogy_ict" to TopicBilingualMeta(
            hindiTitle = "BCI: कंप्यूटर शिक्षाशास्त्र (TPACK) एवं साइबर नैतिकता",
            trickEn = "Bloom's Ladder: 'R-U-A-A-E-C' (Remember → Understand → Apply → Analyze → Evaluate → Create). IT Act = 2000 (amended 2008).",
            trickHi = "ब्लूम ट्रिक: याद → समझ → प्रयोग → विश्लेषण → मूल्यांकन → सृजन। IT अधिनियम = 2000 (संशोधन 2008)।"
        ),
        "pack_sci_ia_compiler_toc_cg" to TopicBilingualMeta(
            hindiTitle = "SCI व IA नोट्स: कंपाइलर, TOC, ग्राफिक्स एवं सबनेटिंग",
            trickEn = "Chomsky: '3-2-1-0' = 'Reg-CF-CS-RE' (DFA → PDA → LBA → Turing). /26 = 62 hosts, /27 = 30, /28 = 14, /30 = 2.",
            trickHi = "ट्रिक: Regular(DFA) ⊂ CFL(PDA) ⊂ CSL(LBA) ⊂ RE(TM)। सबनेटिंग: /24=254, /25=126, /26=62, /27=30, /30=2 होस्ट।"
        ),

        // --- RRB NTPC & CET GRAD ---
        "rrb_ntpc_railways_gk" to TopicBilingualMeta(
            hindiTitle = "RRB NTPC: भारतीय रेलवे ज़ोन, गेज एवं प्रमुख उपलब्धियाँ",
            trickEn = "Gauges: Broad 1.676 m ('Bada = 1.676'), Metre 1.0 m, Narrow 0.762/0.610 m. 1st Train: 1853 Bori Bunder → Thane (34 km). ATP = Kavach.",
            trickHi = "ट्रिक: ब्रॉड गेज 1.676 मी., मीटर 1.0 मी.। प्रथम रेल 16 अप्रैल 1853 (बोरीबंदर→थाणे, 34 किमी)। सुरक्षा प्रणाली = कवच।"
        ),
        "rrb_ntpc_quant_formulas" to TopicBilingualMeta(
            hindiTitle = "RRB NTPC गणित: अंकगणित, बीजगणित एवं क्षेत्रमिति ट्रिक्स",
            trickEn = "Speed convert: km/h → m/s × 5/18 (smaller); m/s → km/h × 18/5 (bigger). 2-yr CI−SI = P(R/100)².",
            trickHi = "ट्रिक: km/h→m/s में 5/18 से गुणा; m/s→km/h में 18/5 से गुणा। 2 वर्ष CI−SI = P(R/100)²।"
        ),
        "rrb_ntpc_reasoning_tricks" to TopicBilingualMeta(
            hindiTitle = "RRB NTPC रीजनिंग: घड़ी, कैलेंडर, न्याय निगमन व कोडिंग",
            trickEn = "Clock Angle = |30H − 5.5M|. Alphabet anchor: 'EJOTY' (5,10,15,20,25); opposite sum = 27. Mirror clock: 11:60 − time.",
            trickHi = "ट्रिक: कोण = |30H − 5.5M|। EJOTY = 5,10,15,20,25। दर्पण समय: 11:60 में से घटाएँ; जल समय: 18:30 में से घटाएँ।"
        ),
        "rrb_ntpc_physics_chem" to TopicBilingualMeta(
            hindiTitle = "RRB NTPC विज्ञान: विद्युत, प्रकाशिकी, आवर्त सारणी एवं अम्ल",
            trickEn = "Myopia = conCAVE; Hypermetropia = conVEX. 1 kWh = 3.6×10⁶ J. 1 HP = 746 W. Vinegar=Acetic, Ant=Formic, Curd=Lactic.",
            trickHi = "ट्रिक: निकट दृष्टिदोष = अवतल लेंस; दूर दृष्टिदोष = उत्तल लेंस। 1 kWh = 3.6×10⁶ जूल, 1 HP = 746 वाट।"
        ),
        "rrb_ntpc_bio_env" to TopicBilingualMeta(
            hindiTitle = "RRB NTPC विज्ञान: मानव तंत्र, आनुवंशिकी, रोग व पारिस्थितिकी",
            trickEn = "Chlorophyll has 'Mg'; Haemoglobin has 'Fe'. Xylem = Water ('Xy = Wa'); Phloem = Food ('Ph = Food').",
            trickHi = "ट्रिक: क्लोरोफिल में मैग्नीशियम (Mg); हीमोग्लोबिन में लोहा (Fe)। जाइलम = जल, फ्लोएम = भोजन।"
        ),
        "rrb_ntpc_static_intl" to TopicBilingualMeta(
            hindiTitle = "RRB NTPC स्टैटिक GK: पुरस्कार, खेल, UN मुख्यालय एवं दिवस",
            trickEn = "Geneva = 'WHO-ILO-WTO-WMO' (health/work/trade/weather). Washington = 'Money' (IMF/World Bank). Rome = 'Food' (FAO). Paris = 'Culture' (UNESCO).",
            trickHi = "ट्रिक: पैसे (IMF/WB)=वाशिंगटन; भोजन (FAO)=रोम; संस्कृति (UNESCO)=पेरिस; स्वास्थ्य/व्यापार (WHO/WTO/ILO)=जिनेवा।"
        ),
        "cet_grad_rj_economy_schemes" to TopicBilingualMeta(
            hindiTitle = "RSSB CET स्नातक: राजस्थान अर्थव्यवस्था एवं प्रमुख योजनाएँ",
            trickEn = "GSVA Order: 'S-I-A' (Services > Industry > Agri). Pachpadra = 74% HPCL : 26% RJ.",
            trickHi = "ट्रिक: GSVA क्रम = सेवाएँ > उद्योग > कृषि। पचपदरा रिफाइनरी हिस्सेदारी = HPCL 74% : राजस्थान 26%।"
        ),
        "cet_grad_rj_literature_dialects" to TopicBilingualMeta(
            hindiTitle = "RSSB CET स्नातक: राजस्थानी साहित्य, बोलियाँ एवं जनजातियाँ",
            trickEn = "Dingal = Western Heroic (D = Desert/West); Pingal = Eastern Braj. Only PVTG in RJ = Sahariya (Baran).",
            trickHi = "ट्रिक: डिंगल = पश्चिमी वीर रस; पिंगल = पूर्वी ब्रज मिश्रित। राजस्थान की एकमात्र PVTG जनजाति = सहरिया (बारां)।"
        ),
        "cet_grad_rj_history_deep" to TopicBilingualMeta(
            hindiTitle = "RSSB CET स्नातक: प्राचीन सभ्यताएँ, प्रशासन एवं स्वतंत्रता संग्राम",
            trickEn = "Bagor (Bhilwara) = Oldest animal domestication. Kalibangan = Ploughed field. Ahar = Copper smelting.",
            trickHi = "ट्रिक: बागोर = प्राचीनतम पशुपालन; कालीबंगा = जुता खेत व अग्निकुंड; आहड़ = ताम्रवती नगरी।"
        ),
        "cet_grad_rj_geo_agro_climate" to TopicBilingualMeta(
            hindiTitle = "RSSB CET स्नातक: कृषि-जलवायु क्षेत्र, मिट्टी एवं जल अपवाह",
            trickEn = "Drainage %: '60-23-17' (Inland 60%, Bay of Bengal 23%, Arabian Sea 17%). 10 Agro-Climatic Zones; IC largest, IVB smallest.",
            trickHi = "अपवाह ट्रिक '60-23-17': आंतरिक 60%, बंगाल की खाड़ी 23%, अरब सागर 17%। कुल 10 कृषि-जलवायु क्षेत्र (IC सबसे बड़ा, IVB छोटा)।"
        ),
        "cet_grad_english_hindi" to TopicBilingualMeta(
            hindiTitle = "RSSB CET स्नातक: आधिकारिक हिंदी शब्दावली व अंग्रेजी नियम",
            trickEn = "Key pairs: Gazette=राजपत्र, Affidavit=शपथ-पत्र, Tender=निविदा, Notification=अधिसूचना, Quorum=गणपूर्ति.",
            trickHi = "ट्रिक: राजपत्र=Gazette, अधिसूचना=Notification, शपथ-पत्र=Affidavit, निविदा=Tender, पृष्ठांकन=Endorsement।"
        ),
        "cet_grad_quant_di_sci" to TopicBilingualMeta(
            hindiTitle = "RSSB CET स्नातक: DI, प्रायिकता एवं दैनिक विज्ञान-तकनीक",
            trickEn = "Pie chart: '1% = 3.6°'. LPG = Propane + Butane (smell: Ethyl mercaptan). Fibre optics = TIR.",
            trickHi = "ट्रिक: पाई चार्ट 1% = 3.6°। LPG = प्रोपेन + ब्यूटेन। ऑप्टिकल फाइबर = पूर्ण आंतरिक परावर्तन (TIR)।"
        ),

        // --- ADVANCED PACKS ---
        "pack_rj_budget_econ_review" to TopicBilingualMeta(
            hindiTitle = "राजस्थान बजट एवं आर्थिक समीक्षा: प्रमुख तथ्य",
            trickEn = "Budget Trio: Solar #1 + PKC-ERCP Eastern Water + Ayushman/Palanhar Welfare.",
            trickHi = "ट्रिक: सौर ऊर्जा शीर्ष + PKC-ERCP जल परियोजना + आयुष्मान/पालनहार सामाजिक सुरक्षा।"
        ),
        "pack_hindi_vyakaran_complete" to TopicBilingualMeta(
            hindiTitle = "हिंदी व्याकरण मास्टर पैक (संधि, समास, शब्द-युग्म, शुद्धि)",
            trickEn = "Vowel shifts for 'इक' pratyay: अ→आ, इ/ए→ऐ, उ/ओ→औ (e.g., सप्ताह+इक = साप्ताहिक).",
            trickHi = "ट्रिक: 'इक' प्रत्यय से पहला स्वर दीर्घ (अ→आ, इ→ऐ, उ→औ) — सप्ताह→साप्ताहिक, इतिहास→ऐतिहासिक, भूगोल→भौगोलिक।"
        ),
        "pack_rj_district_profiles" to TopicBilingualMeta(
            hindiTitle = "राजस्थान जिला प्रोफ़ाइल: उपनाम, दुर्ग एवं खनिज",
            trickEn = "Color Cities: Jaipur=Pink, Jodhpur=Blue, Udaipur=White, Jaisalmer=Golden.",
            trickHi = "रंगीन शहर ट्रिक: जयपुर=गुलाबी, जोधपुर=नीला/सूर्य, उदयपुर=सफेद/झीलें, जैसलमेर=स्वर्ण नगरी।"
        ),
        "pack_rrb_puzzles_assumptions" to TopicBilingualMeta(
            hindiTitle = "RRB NTPC रीजनिंग: बैठक व्यवस्था एवं कथन-अवधारणा",
            trickEn = "Facing IN: Left = Clockwise. Facing OUT: Left = Anti-clockwise. Words 'only/must/never' usually reject assumptions.",
            trickHi = "ट्रिक: केंद्र की ओर मुख → बायाँ = घड़ी की दिशा; बाहर की ओर → बायाँ = विपरीत दिशा।"
        ),
        "pack_assertion_reason_strategy" to TopicBilingualMeta(
            hindiTitle = "कथन-कारण एवं बहु-कथन MCQ हल करने की तकनीक",
            trickEn = "3-Step Check: (1) Test A alone (T/F), (2) Test R alone (T/F), (3) Connect with 'BECAUSE' if both True.",
            trickHi = "ट्रिक: (1) कथन अलग जांचें, (2) कारण अलग जांचें, (3) दोनों सही हों तो बीच में 'क्योंकि' लगाकर जांचें।"
        ),
        "pack_7day_crash_cet_patwari" to TopicBilingualMeta(
            hindiTitle = "अंतिम 7 दिन क्रैश शीट: CET स्नातक, पटवारी व VDO",
            trickEn = "7-Day Split: Geo/Econ → History/Art → Polity/Hindi → Computer/DI → Day 7 ONLY Mistakes & Saved Cram Sheet.",
            trickHi = "ट्रिक: दिन 1-2 भूगोल/अर्थव्यवस्था, 3-4 इतिहास/कला, 5 राजव्यवस्था/हिंदी, 6 कंप्यूटर/गणित, 7 केवल गलतियाँ व बुकमार्क।"
        ),
        "pack_7day_crash_bci_ntpc" to TopicBilingualMeta(
            hindiTitle = "अंतिम 7 दिन क्रैश शीट: BCI पेपर-II एवं RRB NTPC",
            trickEn = "Top 5 scoring pillars: DBMS SQL, OS Deadlock, OSI/Ports, Universal Gates, & BST Inorder (sorted).",
            trickHi = "ट्रिक: सर्वाधिक स्कोरिंग 5 बिंदु — DBMS/SQL, OS डेडलॉक, OSI/पोर्ट्स, NAND/NOR गेट, व BST Inorder।"
        )
    )

    private val glossaryReplacements: List<Pair<String, String>> = listOf(
        "Capital & High Court" to "राजधानी एवं उच्च न्यायालय",
        "State Symbols" to "राज्य प्रतीक",
        "Legislature & Seats" to "विधानमंडल एवं सीटें",
        "Major Rivers" to "प्रमुख नदियाँ",
        "Saltwater Lakes" to "खारे पानी की झीलें",
        "Freshwater Lakes" to "मीठे पानी की झीलें",
        "National Parks" to "राष्ट्रीय उद्यान",
        "Tiger Reserves" to "टाइगर रिजर्व",
        "Ramsar Wetlands" to "रामसर आर्द्रभूमि",
        "SI Units" to "SI मात्रक",
        "Time Complexity" to "समय जटिलता",
        "Primary Key" to "प्राथमिक कुंजी",
        "Foreign Key" to "विदेशी कुंजी",
        "Candidate Key" to "उम्मीदवार कुंजी",
        "Shortest path" to "सबसे छोटा मार्ग",
        "First" to "प्रथम",
        "Largest" to "सबसे बड़ा",
        "Highest" to "सर्वोच्च",
        "Longest" to "सबसे लंबा",
        "Total" to "कुल",
        "Established" to "स्थापना",
        "Founded" to "स्थापित",
        "Headquarters" to "मुख्यालय",
        "Constitution" to "संविधान",
        "Article" to "अनुच्छेद",
        "Amendment" to "संशोधन",
        "Governor" to "राज्यपाल",
        "Chief Minister" to "मुख्यमंत्री",
        "President" to "राष्ट्रपति",
        "Parliament" to "संसद",
        "River" to "नदी",
        "Fort" to "दुर्ग",
        "Temple" to "मंदिर",
        "Festival" to "त्योहार",
        "Fair" to "मेला",
        "Dance" to "नृत्य",
        "Tribe" to "जनजाति",
        "Mineral" to "खनिज",
        "Solar" to "सौर ऊर्जा",
        "Memory" to "मेमोरी",
        "Network" to "नेटवर्क",
        "Protocol" to "प्रोटोकॉल",
        "Database" to "डेटाबेस",
        "Algorithm" to "एल्गोरिथ्म",
        "Operating System" to "ऑपरेटिंग सिस्टम",
        "Deadlock" to "डेडलॉक",
        "Key" to "प्रमुख",
        "Famous" to "प्रसिद्ध",
        "Common" to "सामान्य",
        "Important" to "महत्वपूर्ण"
    )

    fun metaFor(topic: ExamFactTopic): TopicBilingualMeta {
        byId[topic.id]?.let { return it }

        // Subject-smart fallback so 100% of topics (including live fetched!) have English + Hindi short tricks
        val subj = topic.subject.lowercase()
        val titleHint = topic.topic
        return when {
            subj.contains("polity") -> TopicBilingualMeta(
                hindiTitle = "राजव्यवस्था तथ्य: $titleHint",
                trickEn = "Group Constitutional Articles in blocks (Rights 12–35, DPSP 36–51, Union 52–151, States 152–237) to recall numbers quickly.",
                trickHi = "ट्रिक: अनुच्छेदों को खंडों में याद करें — अधिकार (12–35), DPSP (36–51), संघ (52–151), राज्य (152–237)।"
            )
            subj.contains("history") -> TopicBilingualMeta(
                hindiTitle = "इतिहास तथ्य: $titleHint",
                trickEn = "Anchor every event to a decade timeline (1757 Plassey → 1857 Revolt → 1885 INC → 1919 → 1930 → 1942 → 1947).",
                trickHi = "ट्रिक: घटनाओं को समय-रेखा में जोड़ें (1757 प्लासी → 1857 क्रांति → 1885 कांग्रेस → 1930 दांडी → 1942 भारत छोड़ो)।"
            )
            subj.contains("geo") -> TopicBilingualMeta(
                hindiTitle = "भूगोल तथ्य: $titleHint",
                trickEn = "Visualize North→South or West→East on a map before memorizing lists (rivers, passes, parks, straits).",
                trickHi = "ट्रिक: नदियों, दर्रों व राष्ट्रीय उद्यानों को मानचित्र पर उत्तर→दक्षिण या पश्चिम→पूर्व क्रम में याद करें।"
            )
            subj.contains("economy") -> TopicBilingualMeta(
                hindiTitle = "अर्थव्यवस्था तथ्य: $titleHint",
                trickEn = "Separate RBI tools (CRR/SLR/Repo) from Government fiscal tools (Taxes/Deficits) using 'R = Money, G = Budget'.",
                trickHi = "ट्रिक: RBI उपकरण (CRR/SLR/रेपो = मुद्रा) और सरकार के राजकोषीय उपकरण (कर/घाटा = बजट) अलग-अलग समूह में पढ़ें।"
            )
            subj.contains("science") -> TopicBilingualMeta(
                hindiTitle = "विज्ञान व तकनीक तथ्य: $titleHint",
                trickEn = "Pair every law/unit with one daily-life example (e.g., Convex = rear-view, Concave = dentist, Formic = ant sting).",
                trickHi = "ट्रिक: हर नियम व मात्रक को एक दैनिक उदाहरण से जोड़ें (उत्तल = साइड मिरर, फॉर्मिक = चींटी का डंक)।"
            )
            subj.contains("computer") -> TopicBilingualMeta(
                hindiTitle = "कंप्यूटर एवं IT तथ्य: $titleHint",
                trickEn = "Master acronyms by layer/hierarchy (Registers→Cache→RAM→SSD; OSI 7 layers; SQL FROM→WHERE→GROUP→HAVING→SELECT).",
                trickHi = "ट्रिक: क्रमवार याद करें — मेमोरी गति, OSI 7 लेयर व SQL क्लॉज़ क्रम से सीधे प्रश्न आते हैं।"
            )
            subj.contains("quant") -> TopicBilingualMeta(
                hindiTitle = "गणित एवं रीजनिंग तथ्य: $titleHint",
                trickEn = "Solve with ratio/LCM shortcuts and unit-digit elimination before running full equations.",
                trickHi = "ट्रिक: पूर्ण समीकरण लिखने से पहले अनुपात, LCM व इकाई अंक विधि से विकल्प हटाएँ।"
            )
            subj.contains("pedagogy") -> TopicBilingualMeta(
                hindiTitle = "शिक्षाशास्त्र तथ्य: $titleHint",
                trickEn = "Link theorist to 1 keyword: Piaget=Stages, Vygotsky=ZPD/Scaffold, Kohlberg=Moral, Bloom=Taxonomy, Gardner=Multiple IQ.",
                trickHi = "ट्रिक: मनोवैज्ञानिक = 1 कीवर्ड (पियाजे=अवस्था, वायगोत्स्की=ZPD, कोलबर्ग=नैतिक, ब्लूम=वर्गीकरण)।"
            )
            subj.contains("english") -> TopicBilingualMeta(
                hindiTitle = "अंग्रेजी एवं विधि तथ्य: $titleHint",
                trickEn = "Check Subject–Verb proximity ('nearest noun') and tense-shift consistency first in every error-spotting MCQ.",
                trickHi = "ट्रिक: पहले कर्ता-क्रिया संगति और काल (Tense) का मिलान देखें — 70% प्रश्न इसी से हल हो जाते हैं।"
            )
            subj.contains("state") -> TopicBilingualMeta(
                hindiTitle = "राज्य विशेष तथ्य: $titleHint",
                trickEn = "Split State GK into 4 buckets: Geo/Rivers, History/Revolts, Art/Fairs/GI, Polity/Economy — revise 1 bucket per session.",
                trickHi = "ट्रिक: राज्य GK को 4 भागों में बाँटें — भूगोल, इतिहास, कला-संस्कृति/GI, और राजव्यवस्था/अर्थव्यवस्था।"
            )
            else -> TopicBilingualMeta(
                hindiTitle = "प्रमुख परीक्षा तथ्य: $titleHint",
                trickEn = "Turn each fact label before ':' into a 2-word flash trigger and test recall before peeking.",
                trickHi = "ट्रिक: ':' से पहले वाले मुख्य शब्द को संकेत बनाकर उत्तर स्वयं दोहराएँ।"
            )
        }
    }

    fun factToHindiLine(topic: ExamFactTopic, factIndex: Int, englishFact: String): String {
        val exact = byId[topic.id]?.hindiFacts?.getOrNull(factIndex)
        if (!exact.isNullOrBlank()) return exact

        var converted = englishFact
        glossaryReplacements.forEach { (en, hi) ->
            converted = converted.replace(Regex("\\b${Regex.escape(en)}\\b", RegexOption.IGNORE_CASE), hi)
        }
        return converted
    }
}
