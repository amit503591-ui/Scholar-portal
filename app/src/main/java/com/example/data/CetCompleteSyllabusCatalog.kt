package com.example.data

import com.example.data.model.ExamFactTopic

data class CetSyllabusPoint(
    val subTopicEn: String,
    val subTopicHi: String,
    val notesEn: String,
    val notesHi: String
)

data class CetSyllabusModule(
    val id: String,
    val number: Int,
    val subjectEn: String,
    val subjectHi: String,
    val levelBadge: String, // "Both 10+2 & Grad", "Grad Heavy", etc.
    val weightageHint: String,
    val trickEn: String,
    val trickHi: String,
    val points: List<CetSyllabusPoint>,
    val linkedQaCategory: CetQaCategory? = null
)

object CetCompleteSyllabusCatalog {

    val modules: List<CetSyllabusModule> = listOf(
        // 1. INDIAN HISTORY & NATIONAL MOVEMENT
        CetSyllabusModule(
            id = "cet_syl_ind_hist",
            number = 1,
            subjectEn = "Indian History & National Movement",
            subjectHi = "भारतीय इतिहास एवं राष्ट्रीय आंदोलन",
            levelBadge = "10+2 & Grad",
            weightageHint = "12–15 Qs (Grad) • 8–10 Qs (10+2)",
            trickEn = "Chronology: 1857→1885(INC)→1905(Bengal)→1909/19/35(Acts)→1917(Champaran)→1920(NCM)→1930(Dandi)→1942(Quit India).",
            trickHi = "क्रम: 1857→1885(कांग्रेस)→1905(बंगाल)→1909/19/35(अधिनियम)→1917(चंपारण)→1920(असहयोग)→1930(दांडी)→1942(भारत छोड़ो)।",
            linkedQaCategory = CetQaCategory.POLITY_HIST,
            points = listOf(
                CetSyllabusPoint("Indus Valley & Vedic Age", "सिंधु घाटी व वैदिक सभ्यता", "Harappa (Ravi, 1921), Mohenjodaro (Indus, 1922), Lothal (dockyard), Dholavira (water), Kalibangan (ploughed field). Rigveda (1028 hymns), Gayatri Mantra (3rd Mandala).", "हड़प्पा (रावी), मोहनजोदड़ो (सिंधु), लोथल (गोदीवाड़ा), कालीबंगा (जुते खेत), धौलावीरा (जल संरक्षण)। ऋग्वेद में 1028 सूक्त व गायत्री मंत्र।"),
                CetSyllabusPoint("Buddhism, Jainism & Mauryas", "बौद्ध, जैन धर्म एवं मौर्य साम्राज्य", "4 Buddhist Councils (Rajgriha, Vaishali, Pataliputra, Kashmir); Mahavira (24th Tirthankara, Triratna). Kautilya's Arthashastra; Ashoka's Kalinga War (261 BCE, Rock Edict XIII).", "4 बौद्ध संगीतियाँ; महावीर 24वें तीर्थंकर। कौटिल्य का अर्थशास्त्र; अशोक का कलिंग युद्ध (शिलालेख 13)।"),
                CetSyllabusPoint("Guptas, Sultanate & Mughals", "गुप्त काल, सल्तनत एवं मुगल काल", "Samudragupta (Prayag Prashasti), Aryabhata, Kalidasa. Sultanate order: Slave→Khilji→Tughlaq→Sayyid→Lodi. Panipat Battles: 1526, 1556, 1761. Akbar's Din-i-Ilahi & Mansabdari.", "समुद्रगुप्त (प्रयाग प्रशस्ति), आर्यभट्ट, कालिदास। सल्तनत क्रम: गुलाम→खिलजी→तुगलक→सैय्यद→लोदी। पानीपत युद्ध: 1526, 1556, 1761।"),
                CetSyllabusPoint("Bhakti & Sufi Movements", "भक्ति एवं सूफी आंदोलन", "Kabir, Nanak, Mirabai, Tulsidas, Surdas, Ramananda, Chaitanya; Sufi Chishtiya order (Khwaja Moinuddin Chishti, Ajmer; Nizamuddin Auliya, Delhi).", "कबीर, नानक, मीराबाई, तुलसीदास; चिश्ती सिलसिला (ख्वाजा मोइनुद्दीन चिश्ती, अजमेर)।"),
                CetSyllabusPoint("19th Century Social Reforms", "19वीं सदी के सामाजिक सुधार", "Brahmo Samaj (1828, Raja Ram Mohan Roy), Arya Samaj (1875, Dayanand), Satyashodhak Samaj (1873, Jyotirao Phule), Ramakrishna Mission (1897, Vivekananda), Aligarh Movement (Sir Syed).", "ब्रह्म समाज (1828), आर्य समाज (1875), सत्यशोधक समाज (1873, फुले), रामकृष्ण मिशन (1897, विवेकानंद)।"),
                CetSyllabusPoint("1857 Revolt & British Acts", "1857 क्रांति व ब्रिटिश अधिनियम", "1857: Meerut (10 May), Jhansi, Kanpur, Awadh, Bihar. Acts: Regulating 1773, Charter 1833, 1858 Crown Rule, 1909 Separate Electorates, 1919 Dyarchy, 1935 Provincial Autonomy.", "1857 मेरठ से प्रारंभ। अधिनियम: 1773 रेगुलेटिंग, 1833 चार्टर, 1909 पृथक निर्वाचक, 1919 द्वैध शासन, 1935 प्रांतीय स्वायत्तता।"),
                CetSyllabusPoint("National Movement (1885–1947)", "राष्ट्रीय आंदोलन (1885–1947)", "INC 1885 (A.O. Hume, W.C. Bonnerjee), Surat Split 1907, Lucknow Pact 1916, Rowlatt & Jallianwala 1919, NCM 1920, Swaraj Party 1923, Simon 1928, Purna Swaraj 1929, CDM 1930, Poona Pact 1932, Quit India 1942, Cabinet Mission 1946.", "कांग्रेस 1885, सूरत फूट 1907, लखनऊ पैक्ट 1916, जलियाँवाला 1919, दांडी मार्च 1930, पूना पैक्ट 1932, भारत छोड़ो 1942।"),
                CetSyllabusPoint("Revolutionaries & Freedom Fighters", "क्रांतिकारी आंदोलन व स्वतंत्रता सेनानी", "Bhagat Singh (HSRA), Chandrashekhar Azad, Subhas Chandra Bose (INA, Forward Bloc 1939), Kakori 1925, Ghadar Party 1913 (San Francisco), Anushilan Samiti.", "भगत सिंह (HSRA), आजाद, सुभाष चंद्र बोस (आजाद हिंद फौज), काकोरी 1925, गदर पार्टी 1913।")
            )
        ),

        // 2. RAJASTHAN HISTORY, ART, CULTURE & HERITAGE
        CetSyllabusModule(
            id = "cet_syl_rj_hist",
            number = 2,
            subjectEn = "Rajasthan History, Art, Culture & Heritage",
            subjectHi = "राजस्थान का इतिहास, कला, संस्कृति एवं विरासत",
            levelBadge = "Highest Weightage",
            weightageHint = "22–26 Qs (Grad) • 25–30 Qs (10+2)",
            trickEn = "Integration 'MP से बस राजस्थान आई' (7 Stages, 18 Mar 1948 → 1 Nov 1956). Panch Pir: 'गोपा मेहरा हँस' (Goga, Pabu, Meha, Ramdev, Harbhu).",
            trickHi = "एकीकरण: 7 चरण (18 मार्च 1948 → 1 नवम्बर 1956)। पंच पीर: पाबू, हड़बू, रामदेव, माँंगलिया मेहा, गोगाजी।",
            linkedQaCategory = CetQaCategory.RJ_GK,
            points = listOf(
                CetSyllabusPoint("Ancient Civilizations", "प्राचीन सभ्यताएँ", "Kalibangan (Hanumangarh, Ghaggar, ploughed field), Ahar (Udaipur, Tamravati), Ganeshwar (Copper mother, Kantli), Bairat (Jaipur, Buddhist Bhabru edict), Bagor (Bhilwara, animal domestication).", "कालीबंगा (हनुमानगढ़), आहड़ (उदयपुर), गणेश्वर (ताम्र जननी), बैराठ (भाब्रू शिलालेख), बागोर (पशुपालन)।"),
                CetSyllabusPoint("Major Dynasties & Inscriptions", "प्रमुख राजवंश व शिलालेख", "Guhila/Sisodia (Mewar: Bappa Rawal, Kumbha, Sanga, Pratap), Rathore (Marwar/Bikaner: Jodha, Maldev, Rai Singh), Chauhan (Ajayraj, Prithviraj III, Hammir), Kachwaha (Man Singh I, Sawai Jai Singh II). Ghosundi (2nd c. BCE) & Bijolia (1170 CE).", "मेवाड़ (कुंभा, सांगा, प्रताप), मारवाड़ (मालदेव, चंद्रसेन), चौहान (पृथ्वीराज III), कच्छवाहा (जय सिंह II)। घोसुंडी व बिजोलिया शिलालेख।"),
                CetSyllabusPoint("1857 Revolt in Rajasthan", "राजस्थान में 1857 की क्रांति", "6 cantonments (Nasirabad, Neemuch, Erinpura, Deoli, Beawar, Kherwara — B&K abstained). Thakur Kushal Singh (Auwa: Bithora & Chelawas). Kota revolt: Lala Jaidayal & Mehrab Khan.", "6 छावनियाँ (ब्यावर, खेरवाड़ा ने भाग नहीं लिया)। आउवा: कुशाल सिंह (बिथौड़ा, चेलावास)। कोटा: जयदयाल व मेहराब खाँ।"),
                CetSyllabusPoint("Peasant, Tribal & Praja Mandal", "किसान, जनजातीय व प्रजामंडल आंदोलन", "Bijolia (1897–1941, Vijay Singh Pathik, Bindulal Comm.), Bengu, Neemuchana (1925), Barad. Tribal: Govind Guru (Samp Sabha 1883, Mangarh 1913), Motilal Tejawat (Eki 1921). Praja Mandals: Jaipur (1931), Bikaner (1936), Mewar (1938), Marwar.", "बिजोलिया (44 वर्ष), नीमूचाना, बेंगू; गोविंद गुरु (सम्प सभा), तेजावत (एकी); प्रजामंडल आंदोलन।"),
                CetSyllabusPoint("7-Stage Integration", "राजस्थान का 7-चरणीय एकीकरण", "19 Riyasats, 3 Thikanas (Lava, Kushalgarh, Neemrana), 1 UT (Ajmer-Merwara). Stage I Matsya Union (18 Mar 1948) → Stage IV Greater Rajasthan (30 Mar 1949) → Stage VII Reorganization (1 Nov 1956).", "19 रियासत, 3 ठिकाने, 1 केंद्रशासित। चरण 1 मत्स्य संघ → चरण 4 वृहद् राजस्थान (30 मार्च) → 1 नव. 1956 पूर्ण।"),
                CetSyllabusPoint("Forts, Palaces, Chhatris & Baoris", "दुर्ग, महल, छतरियाँ व बावड़ियाँ", "6 UNESCO Hill Forts (Chittor, Kumbhalgarh, Ranthambore, Amber, Gagron, Jaisalmer). Chhatris: 84-Pillared (Bundi), Musi Maharani (Alwar), Gatore (Jaipur), Bada Bagh (Jaisalmer). Chand Baori (Dausa), Rani ji ki Baori (Bundi).", "6 UNESCO दुर्ग (चीकू गाजर आम)। 84 खंभों (बूंदी), मूसी महारानी (अलवर), चाँद बावड़ी (दौसा)।"),
                CetSyllabusPoint("Folk Deities, Saints & Kuldevis", "लोक देवता, संत एवं कुलदेवियाँ", "Panch Pir (Goga, Pabu, Ramdev, Harbhu, Meha) + Tejaji, Devnarayanji. Saints: Jambhoji (Bishnoi-29 rules), Jasnathji (36 rules), Dadu Dayal, Pipa, Mirabai. Devis: Karni Mata (Deshnoke), Jeen Mata (Sikar), Keladevi (Karauli).", "पंच पीर, तेजाजी; जांभोजी (29 नियम), जसनाथजी (36 नियम), दादू दयाल; करणी माता (देशनोक), जीण माता।"),
                CetSyllabusPoint("Paintings, Dances, Music & Crafts", "चित्रकला, लोकनृत्य, संगीत व हस्तकला", "Paintings: Bani-Thani (Kishangarh), Phad (Shahpura), Pichwai (Nathdwara). Dances: Ghoomar, Kalbelia (UNESCO 2010), Terah Tali (Kamad), Bhavai, Gair, Kachhi Ghodi. Drama: Gavri, Khayal, Tamasha, Rammat. Crafts: Blue Pottery (Jaipur), Thewa (Pratapgarh), Usta (Bikaner), Ajrakh (Barmer).", "बनी-ठणी (किशनगढ़), फड़ (शाहपुरा), पिछवाई; घूमर, कालबेलिया, तेरहताली, भवाई; ब्लू पॉटरी, थेवा, उस्ता कला।"),
                CetSyllabusPoint("Dialects, Literature, Attire & Festivals", "बोलियाँ, साहित्य, वेशभूषा एवं त्योहार", "Dialects: Marwari, Mewari, Dhundhari, Hadoti, Mewati, Bagri. Books: Prithviraj Raso, Veli Krisan Rukmani Ri, Padmavat, Vansh Bhaskar (Suryamall Mishran). Festivals: Gangaur, Teej, Pushkar, Desert Festival. Ornaments: Rakhdi, Borla, Timaniya, Bajuband.", "मारवाड़ी, मेवाड़ी, ढूँढाड़ी, हाड़ौती; वंश भास्कर, पृथ्वीराज रासो; गणगौर, तीज, पुष्कर मेला; बोरला, रखड़ी, तिमनिया।")
            )
        ),

        // 3. GEOGRAPHY OF INDIA & WORLD
        CetSyllabusModule(
            id = "cet_syl_ind_geo",
            number = 3,
            subjectEn = "Geography of India & World",
            subjectHi = "भारत एवं विश्व का भूगोल",
            levelBadge = "10+2 & Grad",
            weightageHint = "8–12 Qs",
            trickEn = "Tropic of Cancer (8 states): 'गमछा झार मित्र पर' (GJ, RJ, MP, CG, JH, WB, TR, MZ). West-flowing estuary rivers: Narmada & Tapi.",
            trickHi = "कर्क रेखा (8 राज्य): गुजरात, राजस्थान, मध्य प्रदेश, छत्तीसगढ़, झारखंड, प. बंगाल, त्रिपुरा, मिज़ोरम। पश्चिम बहने वाली: नर्मदा व ताप्ती।",
            linkedQaCategory = CetQaCategory.RJ_GK,
            points = listOf(
                CetSyllabusPoint("World Mountains, Oceans & Straits", "विश्व पर्वत, महासागर व जलसंधियाँ", "Andes (longest), Himalayas (highest), Mariana Trench (deepest), Suez & Panama canals, Straits: Malacca, Hormuz, Bab-el-Mandeb, Palk, Gibraltar.", "एंडीज (सबसे लंबी), हिमालय (सबसे ऊँची), मेरियाना गर्त, स्वेज-पनामा नहर, मलक्का व होर्मुज जलसंधि।"),
                CetSyllabusPoint("Indian Physiography & Passes", "भारत के भौतिक प्रदेश व दर्रे", "Greater/Lesser/Outer Himalayas, Northern Plains (Bhabar/Terai/Bhangar/Khadar), Peninsular Plateau, Western/Eastern Ghats, Islands. Passes: Zoji La, Rohtang, Nathu La, Lipulekh, Shipki La.", "हिमालय, भाबर-तराई-बांगर-खादर, पश्चिमी-पूर्वी घाट, दर्रे: जोजी ला, रोहतांग, नाथू ला, लिपुलेख।"),
                CetSyllabusPoint("Drainage & Monsoon", "अपवाह तंत्र एवं मानसून", "Himalayan (Indus, Ganga, Brahmaputra), East-flowing deltas (Godavari, Krishna, Kaveri, Mahanadi), West-flowing estuaries (Narmada, Tapi). SW Monsoon onset Kerala (~1 June), Retreating NE monsoon (TN).", "गंगा, ब्रह्मपुत्र, गोदावरी (दक्षिण गंगा), नर्मदा-ताप्ती। द-प मानसून (केरल 1 जून), लौटता मानसून (तमिलनाडु)।"),
                CetSyllabusPoint("Soils, Forests & Ecology", "मृदा, वन एवं पारिस्थितिकी", "Alluvial, Black (Regur/Cotton), Red, Laterite soils. Biosphere Reserves (Nilgiri 1st, Nanda Devi, Sundarbans), Ramsar Wetlands, Project Tiger (1973), Wildlife Act (1972), Montreal/Kyoto/Paris accords.", "जलोढ़, काली (कपास), लाल, लेटेराइट। नीलगिरी (प्रथम बायोस्फीयर), प्रोजेक्ट टाइगर 1973, रामसर समझौता।"),
                CetSyllabusPoint("Agriculture, Minerals & Industry", "कृषि, खनिज एवं उद्योग", "Kharif (rice/cotton), Rabi (wheat/mustard), Zaid (melon). Green/White/Blue/Yellow revolutions. Iron (Odisha/CG), Coal (Jharia), Bauxite, Steel plants (Bhilai, Rourkela, Durgapur, Bokaro), National Waterways & Ports.", "खरीफ/रबी/जायद; हरित/श्वेत क्रांति; झरिया (कोयला), भिलाई/राउरकेला इस्पात, प्रमुख बंदरगाह।")
            )
        ),

        // 4. GEOGRAPHY OF RAJASTHAN
        CetSyllabusModule(
            id = "cet_syl_rj_geo",
            number = 4,
            subjectEn = "Geography of Rajasthan (Complete)",
            subjectHi = "राजस्थान का भूगोल (संपूर्ण)",
            levelBadge = "Highest Weightage",
            weightageHint = "14–18 Qs",
            trickEn = "Chambal dams S→N: G-R-J-K. Aravalli peaks: Guru (1722) > Ser (1597) > Dilwara (1442) > Jarga (1431) > Achalgarh (1380).",
            trickHi = "चंबल बाँध (द→उ): गाँधी→राणा प्रताप→जवाहर→कोटा। अरावली चोटियाँ: गुरु (1722) > सेर (1597) > देलवाड़ा (1442)।",
            linkedQaCategory = CetQaCategory.RJ_GK,
            points = listOf(
                CetSyllabusPoint("Location, Extent & Borders", "स्थिति, विस्तार एवं सीमाएँ", "Area: 3,42,239 sq km (10.41% of India — #1). Lat 23°03'N–30°12'N, Long 69°30'E–78°17'E. International Radcliffe border: 1,070 km with Pakistan; 5 neighbouring states (PB, HR, UP, MP, GJ — MP longest 1,600 km).", "क्षेत्रफल 3,42,239 वर्ग किमी (#1)। अंतर्राष्ट्रीय सीमा 1070 किमी (रेडक्लिफ), MP सर्वाधिक (1600 किमी)।"),
                CetSyllabusPoint("4 Physiographic Divisions", "4 भौतिक प्रदेश", "1) Western Thar Desert (61.1% area, 40% pop), 2) Aravalli Range (9% area, oldest fold mountain), 3) Eastern Plains (23% area, 39% pop), 4) Hadoti Plateau (6.9% area, Vertisol/black soil).", "थार मरुस्थल (61.1%), अरावली (9%), पूर्वी मैदान (23%), हाड़ौती पठार (6.9%)।"),
                CetSyllabusPoint("Rivers, Lakes & Irrigation", "नदियाँ, झीलें व सिंचाई परियोजनाएँ", "3 drainages: Arabian Sea (Luni, Mahi, Sabarmati), Bay of Bengal (Chambal, Banas, Banganga), Inland (Ghaggar, Kantli, Sabi, Rupangarh). Projects: IGNP (Harike→Gadra Rd, 7 lift canals), Chambal (50:50), Mahi (45:55), Bisalpur, Jakham (81 m).", "अरब सागर (लूणी/माही), बंगाल खाड़ी (चंबल/बनास), आंतरिक (घग्घर/कांतली)। IGNP (7 लिफ्ट), चंबल, माही।"),
                CetSyllabusPoint("Climate & Soils", "जलवायु एवं मृदा", "Köppen: BWhw (West), BShw (Semi-arid), Cwg (East), Aw (South). Mawat winter rain (Western Disturbances). Soils: Desert (Entisol), Red-Loam (South), Alluvial (East), Black (Hadoti), Saline.", "कोपेन: BWhw, BShw, Cwg, Aw। मावठ (पश्चिमी विक्षोभ)। काली मृदा (हाड़ौती), जलोढ़ (पूर्वी मैदान)।"),
                CetSyllabusPoint("Forests, Wildlife & Tiger Reserves", "वन, वन्यजीव व बाघ अभयारण्य", "3 National Parks: Ranthambore, Keoladeo, Mukundra Hills. 5 Tiger Reserves (+Sariska, Ramgarh Vishdhari, Dholpur-Karauli). 2 Ramsar sites: Keoladeo & Sambhar. Desert NP (Godawan), Sita Mata (Flying Squirrel).", "3 राष्ट्रीय उद्यान, 5 बाघ रिजर्व, 2 रामसर स्थल (केवलादेव व साँभर), गोडावण, उड़न गिलहरी।"),
                CetSyllabusPoint("Minerals, Energy & Livestock", "खनिज, ऊर्जा व पशुधन", "Monopoly: Wollastonite, Jasper, Lead-Zinc (Zawar), Selenite. Copper (Khetri), Phosphate (Jhamarkotra), Tungsten (Degana), Oil (Barmer Mangala/Bhagyam/Aishwarya). Solar #1 (Bhadla), Wind (Jaisalmer), Atomic (Rawatbhata). Livestock: #1 Goats/Camels/Donkeys.", "जावर (जस्ता), खेतड़ी (ताँबा), झामरकोटड़ा (फॉस्फेट), डेगाना (टंगस्टन), भड़ला सोलर पार्क, रावतभाटा।"),
                CetSyllabusPoint("Census 2011 & Tourism", "जनगणना 2011 एवं पर्यटन", "Pop: 6.85 cr, Density: 200 (Min Jaisalmer 17, Max Jaipur 595), Sex Ratio: 928 (Max Dungarpur 994, Min Dholpur 846), Literacy: 66.1% (Max Kota, Min Jalore). Tourism circuits: Desert Triangle (Jaisalmer–Jodhpur–Bikaner), Golden Triangle, Shekhawati.", "जनसंख्या 6.85 करोड़, घनत्व 200, लिंगानुपात 928, साक्षरता 66.1% (कोटा/जालौर)। मरू त्रिकोण पर्यटन।")
            )
        ),

        // 5. INDIAN POLITY & RAJASTHAN ADMINISTRATIVE SETUP
        CetSyllabusModule(
            id = "cet_syl_polity",
            number = 5,
            subjectEn = "Indian Polity & Rajasthan Administration",
            subjectHi = "भारतीय राजव्यवस्था एवं राजस्थान प्रशासनिक ढाँचा",
            levelBadge = "10+2 & Grad",
            weightageHint = "15–18 Qs",
            trickEn = "Governor Ordinance = Art 213 (swap digits of President's 123!). Constitutional bodies = fixed Article; Statutory = Act.",
            trickHi = "राष्ट्रपति अध्यादेश = 123, राज्यपाल अध्यादेश = 213। राज्य आयोग (RPSC 315, निर्वाचन 243K)।",
            linkedQaCategory = CetQaCategory.POLITY_HIST,
            points = listOf(
                CetSyllabusPoint("Preamble, Rights, DPSP & Duties", "प्रस्तावना, मूल अधिकार, नीति निदेशक व कर्तव्य", "Preamble (42nd Amend added Socialist, Secular, Integrity). FR (Part III, Art 12–35; Art 32 = 5 Writs). DPSP (Part IV, Art 36–51; Art 40 Panchayats, 44 UCC). Duties (Part IV-A, Art 51A — 11 duties).", "मूल अधिकार (भाग III, अनु. 32 में 5 रिट), DPSP (भाग IV, अनु. 40, 44), मूल कर्तव्य (भाग IV-A, 11 कर्तव्य)।"),
                CetSyllabusPoint("Union Executive, Parliament & Judiciary", "केंद्रीय कार्यपालिका, संसद व न्यायपालिका", "President (Art 52–62, 72 pardon, 123 ordinance), PM & Council (74–75), LS (543), RS (250), Money Bill (110), Budget (112), Supreme Court (124), CAG (148), ECI (324), FC (280), Emergency (352/356/360).", "राष्ट्रपति, संसद, धन विधेयक (110), बजट (112), CAG (148), वित्त आयोग (280), आपातकाल (352/356/360)।"),
                CetSyllabusPoint("State Executive & Legislature (Rajasthan)", "राज्य कार्यपालिका व विधानमंडल (राजस्थान)", "Governor (Art 153/155, Chancellor of State Universities, 161 pardon, 213 ordinance), CM & Council (163–164), Vidhan Sabha (200 seats in RJ), Rajasthan High Court (Jodhpur seat, Jaipur bench), Advocate General (165), Chief Secretary.", "राज्यपाल (कुलाधिपति, 161, 213), विधानसभा (200 सीट), हाईकोर्ट (जोधपुर/जयपुर पीठ), महाधिवक्ता (165), मुख्य सचिव।"),
                CetSyllabusPoint("State Commissions & Local Bodies", "राज्य आयोग एवं स्थानीय स्वशासन", "RPSC (Art 315, Ajmer, 6 yrs/62 age), SEC (Art 243K), SFC (Art 243I), SHRC (1999/2000), SIC (RTI 2005, 5 yrs/65), Lokayukta (1973, I.D. Dua). 73rd Amend (Panchayati Raj, Nagaur 2 Oct 1959 first in India!), 74th Amend (Municipalities).", "RPSC (अजमेर), SHRC, SIC, लोकायुक्त (1973)। पंचायती राज (2 अक्टूबर 1959 नागौर प्रथम!) व 74वाँ संशोधन।"),
                CetSyllabusPoint("Key Amendments & Landmark Cases", "प्रमुख संविधान संशोधन व सर्वोच्च न्यायालय निर्णय", "1st, 42nd, 44th, 52nd (10th Sch), 61st (18 yrs), 73rd, 74th, 86th (21A), 92nd, 101st (GST), 104th, 106th (Women 33%). Cases: Kesavananda (1973), Maneka (1978), S.R. Bommai (1994), Puttaswamy (2017).", "42वाँ, 44वाँ, 52वाँ, 61वाँ, 73वाँ, 74वाँ, 86वाँ, 101वाँ (GST), 106वाँ। केशवानंद भारती, बोम्मई, पुट्टस्वामी।")
            )
        ),

        // 6. INDIAN & RAJASTHAN ECONOMY
        CetSyllabusModule(
            id = "cet_syl_econ",
            number = 6,
            subjectEn = "Indian & Rajasthan Economy",
            subjectHi = "भारतीय एवं राजस्थान अर्थव्यवस्था",
            levelBadge = "10+2 & Grad",
            weightageHint = "15–18 Qs",
            trickEn = "Primary Deficit = Fiscal Deficit − Interest. GSTIN = 15 chars. CRR = Cash with RBI (0% int), SLR = Bank itself.",
            trickHi = "प्राथमिक घाटा = राजकोषीय − ब्याज। GSTIN = 15 अंक। CRR RBI के पास, SLR बैंक स्वयं रखता है।",
            linkedQaCategory = CetQaCategory.ECON_SCHEMES,
            points = listOf(
                CetSyllabusPoint("National Income, Budget & Fiscal", "राष्ट्रीय आय, बजट व राजकोषीय नीति", "GDP=C+I+G+(X−M), GNP=GDP+NFIA, NNP at FC = National Income. Revenue/Fiscal/Primary Deficits, FRBM Act, Direct vs Indirect taxes, GST Council (Art 279A), GSTIN (15 chars), items outside GST (petrol/alcohol).", "GDP, GNP, NNP; राजकोषीय व प्राथमिक घाटा; GST परिषद (अनु. 279A), GSTIN (15 अंक)।"),
                CetSyllabusPoint("RBI, Banking & Regulators", "RBI, बैंकिंग एवं नियामक संस्थाएँ", "RBI (1935/1949, Mumbai), Repo/Reverse Repo/SDF/MSF/Bank Rate, CRR/SLR, MPC (6 members, CPI 4%±2%). NABARD (1982), SEBI (Capital mkt), IRDAI (Insurance), PFRDA (Pension).", "RBI (1935), रेपो/CRR/SLR, MPC (4±2%), नाबार्ड (1982), SEBI, IRDAI, PFRDA।"),
                CetSyllabusPoint("FYPs, NITI Aayog & Reforms", "पंचवर्षीय योजनाएँ, नीति आयोग व 1991 सुधार", "1st FYP (Agri), 2nd (Industry/Mahalanobis), 12th FYP (2012–17). NITI Aayog (1 Jan 2015). 1991 LPG Reforms (Narashimha Rao / Manmohan Singh). Poverty (Tendulkar/Rangarajan, MPI), Unemployment.", "पहली (कृषि), दूसरी (उद्योग), नीति आयोग (1 जन 2015), 1991 LPG सुधार, गरीबी व बेरोजगारी सूचकांक।"),
                CetSyllabusPoint("Rajasthan Economy, Agencies & Policies", "राजस्थान अर्थव्यवस्था, संस्थाएँ व नीतियाँ", "GSVA sectoral shares (Services > Agri/Industry). Agencies: RIICO (1980), RFC (1955), RAJSICO (1961), RAJFED, RHB. Corridors: DMIC (Neemrana/Bhiwadi/Jodhpur-Pali-Marwar), Bhiwadi electronics, Solar/Tourism/MSME policies.", "GSVA योगदान; RIICO (1980), RFC (1955), RAJSICO (1961); DMIC, सौर ऊर्जा व पर्यटन नीति।"),
                CetSyllabusPoint("Flagship State & Central Schemes", "प्रमुख राज्य एवं केंद्र की योजनाएँ", "PM-KISAN (₹6,000/yr), Jal Jeevan Mission (50:50), MGNREGA + 25 extra RJ days, PM-KUSUM, PM Awas, Ayushman/Chiranjeevi, Indira Gandhi Urban Credit Card (₹50k), Palanhar, Rajshree, Lado Protsahan.", "पीएम-किसान, जल जीवन मिशन, मनरेगा+25, कुसुम, शहरी क्रेडिट कार्ड, पालनहार, लाडो प्रोत्साहन।")
            )
        ),

        // 7. SCIENCE & TECHNOLOGY
        CetSyllabusModule(
            id = "cet_syl_scitech",
            number = 7,
            subjectEn = "Science & Technology",
            subjectHi = "विज्ञान एवं प्रौद्योगिकी",
            levelBadge = "10+2 & Grad",
            weightageHint = "12–15 Qs (Grad) • 12–14 Qs (10+2)",
            trickEn = "Alloys: Brass = Cu+Zn ('Pit-a-ji'), Bronze = Cu+Sn. Eye: Myopia=Concave, Hypermetropia=Convex. Fat-sol vitamins: A, D, E, K.",
            trickHi = "पीतल = ताँबा+जस्ता, काँसा = ताँबा+टिन। निकट दृष्टि = अवतल, दूर दृष्टि = उत्तल। वसा में घुलनशील: A, D, E, K।",
            linkedQaCategory = CetQaCategory.SCIENCE_TECH,
            points = listOf(
                CetSyllabusPoint("Physics & Everyday Phenomena", "भौतिकी व दैनिक घटनाएँ", "SI Units (N, J, W, Pa, Hz, Ω, Wb, T). Newton's Laws, Work/Energy/Power, Mirrors (rear-view=convex), Lenses (myopia=concave), TIR (optical fibre, mirage), Ohm's Law (V=IR, P=VI), Sound & Escape velocity (11.2 km/s).", "SI मात्रक, न्यूटन के नियम, दर्पण व लेंस, TIR, ओम नियम (V=IR), ध्वनि व पलायन वेग (11.2 किमी/से)।"),
                CetSyllabusPoint("Chemistry & Common Compounds", "रसायन विज्ञान व प्रमुख यौगिक", "Atoms/Isotopes/Periodic Table (Z=1..30), Acids/Bases/pH (blood 7.4, acid rain <5.6). Baking soda (NaHCO₃), Washing soda (Na₂CO₃·10H₂O), Bleaching powder (CaOCl₂), POP (CaSO₄·½H₂O), Gypsum (2H₂O), Aqua Regia (3:1), Alloys, Carbon/Polymers.", "बेकिंग/धावन सोडा, विरंजक चूर्ण, POP, जिप्सम, अम्लराज (3:1), पीतल-काँसा, बहुलक व pH।"),
                CetSyllabusPoint("Biology, Nutrition & Diseases", "जीव विज्ञान, पोषण एवं रोग", "Cell organelles (Mitochondria ATP, Ribosome, Lysosome), Blood groups (O− donor, AB+ recipient), Heart/Nervous/Endocrine, Vitamins (A, B1, C, D, E, K deficiencies), Viral/Bacterial/Protozoan diseases & Vaccines, Genetics (DNA/Mendel).", "कोशिकांग, रक्त समूह (O−, AB+), विटामिन की कमी से रोग, जीवाणु/विषाणु रोग व टीके, DNA/आनुवंशिकी।"),
                CetSyllabusPoint("Space, Defence & Emerging Tech", "अंतरिक्ष, रक्षा एवं उभरती तकनीक", "ISRO (PSLV, LVM3, SSLV, Chandrayaan-3 23 Aug 2023, Aditya-L1, Gaganyaan). DRDO IGMDP (Prithvi, Agni, Trishul, Akash, Nag), BrahMos. Biotech, Cloning, Gene Editing (CRISPR), Nanotechnology, AI & 5G.", "ISRO (चंद्रयान-3, आदित्य-L1, गगनयान), DRDO मिसाइल (पृथ्वी/अग्नि/नाग/ब्रह्मोस), बायोटेक, नैनो, AI व 5G।")
            )
        ),

        // 8. COMPUTER & INFORMATION TECHNOLOGY
        CetSyllabusModule(
            id = "cet_syl_comp",
            number = 8,
            subjectEn = "Computer & Information Technology",
            subjectHi = "कंप्यूटर एवं सूचना प्रौद्योगिकी",
            levelBadge = "High-Scoring",
            weightageHint = "8–12 Qs",
            trickEn = "Ports: HTTP 80, HTTPS 443, FTP 21, SSH 22, SMTP 25, DNS 53, POP3 110. Lock cell in Excel = F4 (\$A\$1).",
            trickHi = "पोर्ट: HTTP 80, HTTPS 443, FTP 21, SMTP 25, DNS 53, POP3 110। Excel सेल लॉक = F4 (\$A\$1)।",
            linkedQaCategory = CetQaCategory.COMPUTER_IT,
            points = listOf(
                CetSyllabusPoint("Generations, CPU & I/O Devices", "पीढ़ियाँ, CPU एवं इनपुट/आउटपुट उपकरण", "1st Vacuum Tubes, 2nd Transistors, 3rd ICs, 4th Microprocessors (VLSI), 5th AI/ULSI. ALU + CU + Registers. Input (Keyboard, OCR, OMR, MICR), Output (Monitor, Plotter, Printer — Impact vs Non-Impact).", "5 पीढ़ियाँ, ALU/CU, OCR/OMR/MICR, इम्पैक्ट व नॉन-इम्पैक्ट प्रिंटर, प्लॉटर।"),
                CetSyllabusPoint("Memory, Units & Number Systems", "मेमोरी, इकाइयाँ व संख्या प्रणाली", "Registers > Cache > RAM (volatile) > ROM/EEPROM > SSD/HDD. Units: 1 Nibble=4 bits, 1 Byte=8 bits, 1024 B=KB→MB→GB→TB→PB. Binary/Octal/Decimal/Hex conversions & ASCII/Unicode.", "रजिस्टर→कैश→RAM→ROM→SSD। निबल/बाइट/KB/MB/GB। बाइनरी-ऑक्टल-हेक्सा रूपांतरण।"),
                CetSyllabusPoint("MS Office (Word, Excel, PowerPoint)", "एमएस ऑफिस (वर्ड, एक्सेल, पावरपॉइंट)", "Word: Ctrl+H (Replace), Ctrl+Shift+8, Ctrl+J, Mail Merge. Excel: =VLOOKUP(), =SUMIF(), =POWER(), =IF(), relative/absolute (\$A\$1) & mixed refs, Charts. PowerPoint: F5 / Shift+F5, Slide Master, .pptx.", "Ctrl+H/Y/Z, मेल मर्ज, VLOOKUP/SUMIF/POWER, \$A\$1, Slide Master, F5/Shift+F5।"),
                CetSyllabusPoint("OS, DBMS, Networking & Cyber Security", "OS, DBMS, नेटवर्किंग व साइबर सुरक्षा", "Windows/Linux/Kernel/BIOS/Virtual Memory. Primary/Foreign Key, SQL, Normalization. LAN/MAN/WAN, OSI 7 layers, TCP/UDP, IPv4 (32-bit) vs IPv6 (128-bit), Ports, Extensions (.docx/.xlsx/.pptx/.wav/.bmp/.rar). Malware, Phishing, Ransomware, Firewall, IT Act 2000.", "OSI 7 लेयर, IPv4 (32) vs IPv6 (128), फ़ाइल एक्सटेंशन, फ़िशिंग, रैंसमवेयर, फ़ायरवॉल, IT Act 2000।")
            )
        ),

        // 9. LOGICAL REASONING
        CetSyllabusModule(
            id = "cet_syl_reas",
            number = 9,
            subjectEn = "Logical Reasoning (Complete Blueprint)",
            subjectHi = "तार्किक अभियोग्यता (संपूर्ण ब्लूप्रिंट)",
            levelBadge = "Speed Section",
            weightageHint = "10–14 Qs",
            trickEn = "EJOTY (5-10-15-20-25). Clock = |30H−5.5M|°. Mirror = 11:60−T. Total in row = L+R−1. Opposite faces on dice never touch.",
            trickHi = "EJOTY (5-10-15-20-25)। घड़ी कोण = |30H−5.5M|°। दर्पण = 11:60−T। कुल = बायाँ+दायाँ−1।",
            linkedQaCategory = CetQaCategory.REASONING,
            points = listOf(
                CetSyllabusPoint("Series, Analogy & Coding-Decoding", "श्रृंखला, सादृश्य व कोडिंग-डिकोडिंग", "Number series (+d, ×2±1, squares/cubes, alternating), Letter shifts (EJOTY), Opposite letters (A-Z, B-Y, C-X), Odd-one-out, Alphanumeric symbol drop rules.", "संख्या/अक्षर श्रृंखला, विपरीत अक्षर, EJOTY कोडिंग, असंगत चयन।"),
                CetSyllabusPoint("Blood Relations, Direction & Ranking", "रक्त संबंध, दिशा-दूरी एवं क्रम-रैंकिंग", "Coded blood relations (family tree +/-), Multi-turn direction + Pythagoras (3-4-5, 5-12-13, 8-15-17), Shadow problems, Row ranking (L+R−1) & swap rules.", "कोडेड रक्त संबंध, पाइथागोरस दिशा प्रश्न, छाया व रैंकिंग (L+R−1)।"),
                CetSyllabusPoint("Seating, Puzzles & Syllogism", "बैठक व्यवस्था, पहेली व न्याय निगमन", "Linear & circular seating (facing center: Left=CW, Right=ACW), 6-floor/box/day puzzles, 3-statement Syllogisms (All/Some/No Venn diagrams, Either-Or case), Data Sufficiency.", "वृत्ताकार बैठक, मंजिल/बॉक्स पहेली, वेन आरेख न्याय निगमन व डेटा पर्याप्तता।"),
                CetSyllabusPoint("Clock, Calendar, Dice & Figures", "घड़ी, कैलेंडर, पासा एवं आकृति गणना", "Clock angle & mirror/water image (18:30−T), Leap year rules & odd days (Jan 1 = day offset), Dice opposite face rotation rule, Triangle/Square counting formulas.", "घड़ी कोण/दर्पण, कैलेंडर विषम दिन, पासा नियम, त्रिभुज/वर्ग गिनती।")
            )
        ),

        // 10. QUANTITATIVE APTITUDE
        CetSyllabusModule(
            id = "cet_syl_quant",
            number = 10,
            subjectEn = "Quantitative Aptitude (All Formulas)",
            subjectHi = "संख्यात्मक अभियोग्यता (सभी सूत्र)",
            levelBadge = "Speed Section",
            weightageHint = "10–14 Qs",
            trickEn = "2-Yr CI−SI = P(R/100)². Net Markup+Disc = M−D−MD/100. Mode = 3·Median − 2·Mean. Avg Speed = 2xy/(x+y).",
            trickHi = "2-वर्ष CI−SI = P(R/100)²। लाभ-छूट = M−D−MD/100। बहुलक = 3·माध्यिका − 2·माध्य।",
            linkedQaCategory = CetQaCategory.QUANT_ARITH,
            points = listOf(
                CetSyllabusPoint("Number System, HCF-LCM & Percentage", "संख्या पद्धति, म.स.-ल.स. एवं प्रतिशत", "Divisibility (3, 4, 8, 9, 11), Remainder theorem, Unit digit cycle, HCF×LCM = Product. Key fractions: 1/6=16.67%, 1/7=14.28%, 1/8=12.5%, 1/9=11.11%, 1/11=9.09%.", "विभाज्यता (3, 4, 8, 9, 11), HCF×LCM = गुणनफल, प्रमुख प्रतिशत-भिन्न मान।"),
                CetSyllabusPoint("Profit-Loss, Discount & SI/CI", "लाभ-हानि, बट्टा एवं साधारण/चक्रवृद्धि ब्याज", "Markup+Disc = M−D−MD/100, False weight gain% = (True−False)/False × 100. SI = PRT/100, 2-Yr CI−SI = P(R/100)², 3-Yr CI−SI = P(R/100)²(3 + R/100).", "झूठा बाट लाभ%, साधारण ब्याज व 2/3-वर्ष चक्रवृद्धि अंतर सूत्र।"),
                CetSyllabusPoint("Ratio, Average, Work & Speed", "अनुपात, औसत, समय-कार्य एवं चाल", "Mean √ab, Third b²/a, Fourth bc/a. Mixture/Alligation cross rule. Time-Work LCM method; Pipes fill(+)/empty(−). km/h × 5/18 = m/s; Boat Down=B+S, Up=B−S.", "मध्यानुपाती/तृतीयानुपाती, मिश्रण नियम, LCM समय-कार्य, km/h×5/18, नाव व धारा।"),
                CetSyllabusPoint("Algebra, Trig, 2D/3D Mensuration & DI", "बीजगणित, त्रिकोणमिति, क्षेत्रमिति एवं DI", "x+1/x=k ⇒ sq=k²−2, cb=k³−3k. Discriminant D=b²−4ac. sin²θ+cos²θ=1. Cylinder πr²h, Cone (1/3)πr²h, Sphere (4/3)πr³. Melting preserves volume! Statistics: Mode = 3 Median − 2 Mean. Bar/Pie/Line DI.", "बीजगणित सूत्र, विविक्तकर, बेलन/शंकु/गोला आयतन, सांख्यिकी व पाई-चार्ट DI।")
            )
        ),

        // 11. GENERAL HINDI
        CetSyllabusModule(
            id = "cet_syl_hindi",
            number = 11,
            subjectEn = "General Hindi (Complete Vyakaran)",
            subjectHi = "सामान्य हिंदी (संपूर्ण व्याकरण व पत्र लेखन)",
            levelBadge = "High-Scoring",
            weightageHint = "10–12 Qs",
            trickEn = "Jalaj=Lotus (ज=born in water), Jalad=Cloud (द=gives water), Jaladhi=Ocean (धि=holds water).",
            trickHi = "जलज=कमल ('ज' जन्मा), जलद=बादल ('द' देने वाला), जलधि=समुद्र ('धि' धारण करने वाला)।",
            linkedQaCategory = CetQaCategory.HINDI_LANG,
            points = listOf(
                CetSyllabusPoint("वर्ण, संधि एवं समास", "वर्ण विचार, संधि एवं समास (6 भेद)", "स्वर संधि (दीर्घ, गुण, वृद्धि, यण, अयादि), व्यंजन व विसर्ग संधि। समास: अव्ययीभाव (यथाशक्ति), तत्पुरुष, कर्मधारय, द्विगु (संख्या), द्वंद्व (योजक), बहुव्रीहि (अन्य अर्थ)।", "सभी 5 स्वर, व्यंजन व विसर्ग संधि के नियम तथा 6 समासों की सटीक पहचान।"),
                CetSyllabusPoint("उपसर्ग, प्रत्यय एवं शब्द भेद", "उपसर्ग, प्रत्यय व शब्द विचार", "उपसर्ग (प्र, अप, अव, निः, सु), प्रत्यय (कृत, तद्धित)। तत्सम, तद्भव, देशज, विदेशी, संकर शब्द। रूढ़, यौगिक, योगरूढ़।", "संस्कृत/हिंदी/उर्दू उपसर्ग; तत्सम-तद्भव युग्म (अग्नि-आग, दुग्ध-दूध)।"),
                CetSyllabusPoint("पर्यायवाची, विलोम एवं शब्द-युग्म", "शब्द संपदा व अनेक अर्थ", "विलोम (अनुराग-विराग, जंगम-स्थावर, तिमिर-प्रकाश), पर्यायवाची, अनेकार्थक, समश्रुत भिन्नार्थक (अलि-सखी, अली-भौंरा), वाक्यांश के लिए एक शब्द।", "महत्वपूर्ण विलोम, पर्यायवाची व समश्रुत भिन्नार्थक शब्द-युग्म।"),
                CetSyllabusPoint("संज्ञा, सर्वनाम, कारक, काल व वाच्य", "पद परिचय एवं वाक्य शुद्धि", "8 कारक विभक्तियाँ, 3 वाच्य (कर्तृ, कर्म, भाव), लिंग-वचन परिवर्तन, शुद्ध वर्तनी व वाक्य शुद्धि (पदक्रम, अन्विति, पुनरुक्ति)।", "वर्तनी शुद्धि (उज्ज्वल, कवयित्री, ज्योत्स्ना, अनुग्रहीत) एवं वाक्य संशोधन।"),
                CetSyllabusPoint("मुहावरे, लोकोक्तियाँ एवं पारिभाषिक शब्दावली", "मुहावरे, पत्र लेखन व कार्यालयी शब्द", "Endorsement (पृष्ठांकन), Deputation (प्रतिनियुक्ति), Agenda (कार्यसूची), Allocation (आवंटन), Contempt (अवमानना), Quorum (गणपूर्ति), Affidavit (शपथ-पत्र), Gazette (राजपत्र)। पत्र भाग: शीर्षक, संदर्भ, विषय, अधोलेख।", "आधिकारिक पत्र के अंग (अधोलेख = भवदीय) एवं प्रशासनिक शब्दावली।")
            )
        ),

        // 12. GENERAL ENGLISH
        CetSyllabusModule(
            id = "cet_syl_english",
            number = 12,
            subjectEn = "General English (Grammar & Drafting)",
            subjectHi = "सामान्य अंग्रेजी (व्याकरण एवं कार्यालयी लेखन)",
            levelBadge = "High-Scoring",
            weightageHint = "10–12 Qs",
            trickEn = "Latin comparatives (senior, junior, prefer, inferior, superior) ALWAYS take 'TO', never 'than'.",
            trickHi = "Senior, Junior, Prefer, Superior के साथ हमेशा 'TO' लगता है, 'than' कभी नहीं।",
            linkedQaCategory = CetQaCategory.ENGLISH_LANG,
            points = listOf(
                CetSyllabusPoint("Tenses, Articles & Determiners", "काल, आर्टिकल्स व निर्धारक", "a/an (sound-based: an hour, a university), the (unique/rivers/ranges/superlatives). Sequence of tenses, Since (point) vs For (duration), Some/Any, Little/Few.", "ध्वनि के आधार पर a/an; निश्चित वस्तुओं के साथ the; Since/For व Few/Little नियम।"),
                CetSyllabusPoint("Subject-Verb & Prepositions", "कर्ता-क्रिया अन्विति एवं पूर्वसर्ग", "Either..or / Neither..nor agree with NEAREST subject. Each/Every/None/One of take singular verb. Prepositions: on/in/at, between (2) vs among (>2), beside vs besides.", "निकटतम कर्ता के अनुसार क्रिया; Each/Every = एकवचन; Between (2) vs Among (>2)।"),
                CetSyllabusPoint("Active/Passive Voice & Narration", "वाच्य परिवर्तन एवं प्रत्यक्ष-अप्रत्यक्ष कथन", "Passive keeps tense unchanged (is/am/are/was/were + V3, being for continuous, been for perfect). Narration backshifts tense when reporting verb is Past (am→was, can→could, tomorrow→next day).", "Passive में काल नहीं बदलता; Narration में Past reporting पर tense पीछे जाता है।"),
                CetSyllabusPoint("Vocabulary, Idioms & One-Word", "शब्दावली, मुहावरे व वाक्यांश", "Synonyms/Antonyms, Phrasal verbs, Idioms (burn midnight oil, blessing in disguise, bite the bullet, spill the beans), OWS (Panacea, Ephemeral, Ubiquitous, Altruist, Omniscient).", "उच्च आवृत्ति वाले Synonyms/Antonyms, Idioms व One-Word Substitutions।"),
                CetSyllabusPoint("Official Letters & Comprehension", "आधिकारिक पत्र एवं अपठित गद्यांश", "D.O. Letter (Demi-Official), Circular (परिपत्र), Memorandum (ज्ञापन), Notice/Tender (निविदा), Gazette Notification (अधिसूचना), Endorsement (पृष्ठांकन). Read questions first in unseen passage!", "D.O. Letter, Circular, Memo, Tender, Endorsement तथा अपठित गद्यांश।")
            )
        )
    )

    val totalSubTopics: Int = modules.sumOf { it.points.size }

    val asExamFactTopics: List<ExamFactTopic> by lazy {
        modules.map { m ->
            ExamFactTopic(
                id = m.id,
                subject = when (m.number) {
                    1 -> "History"
                    2 -> "State Special"
                    3 -> "Geography"
                    4 -> "State Special"
                    5 -> "Polity"
                    6 -> "Economy"
                    7 -> "Science & Tech"
                    8 -> "Computer & IT"
                    9, 10 -> "Quant & Reasoning"
                    else -> "English & Laws"
                },
                topic = "CET Complete Syllabus #${m.number}: ${m.subjectEn}",
                level = if (m.number == 2 || m.number == 4) "State" else "Both",
                examTags = listOf("RSSB", "CET", "CET 10+2", "CET Grad", "Complete Syllabus"),
                facts = listOf("Trick: ${m.trickEn} | ट्रिक: ${m.trickHi}") + m.points.map { p ->
                    "${p.subTopicEn} (${p.subTopicHi}): ${p.notesEn} | हिंदी: ${p.notesHi}"
                }
            )
        }
    }
}
