package com.example.data

data class BilingualMcq(
    val id: String,
    val subject: String,
    val questionEn: String,
    val questionHi: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationHi: String
)

data class CetGrad2026Topic(
    val id: String,
    val topicEn: String,
    val topicHi: String,
    val notesEn: String,
    val notesHi: String
)

data class CetGrad2026Unit(
    val id: String,
    val unitNo: Int,
    val titleEn: String,
    val titleHi: String,
    val weightHint: String,
    val topics: List<CetGrad2026Topic>,
    val examTraps: List<String>
)

object RssbCetGrad2026Catalog {
    const val EXAM_SCHEME_TITLE = "RSSB Graduate Level CET 2026"
    const val EXAM_SCHEME_SUBTITLE = "150 MCQs • 300 Marks • 03:00 Hours • 1/3 Negative Marking"
    const val EXAM_SCHEME_HI = "समान पात्रता परीक्षा (स्नातक स्तर) 2026 • 150 प्रश्न • 300 अंक • 3 घंटे • 1/3 नकारात्मक अंकन"
    const val NEGATIVE_RULE_EN = "Every question carries 2 marks (total 300). Wrong answer deducts 1/3 of full marks (−0.667 marks). Option E marks unattempted."
    const val NEGATIVE_RULE_HI = "प्रत्येक प्रश्न 2 अंक का है। गलत उत्तर पर पूर्णांक का 1/3 (−0.667 अंक) काटा जाएगा। अनुत्तरित प्रश्न के लिए विकल्प 'E' भरना अनिवार्य है।"

    val units: List<CetGrad2026Unit> = listOf(
        CetGrad2026Unit(
            id = "cg_u1",
            unitNo = 1,
            titleEn = "History of India & Rajasthan (National Movement)",
            titleHi = "भारत और राजस्थान का इतिहास (भारतीय राष्ट्रीय आन्दोलन)",
            weightHint = "High Weight",
            topics = listOf(
                CetGrad2026Topic(
                    "cg_u1_t1",
                    "Major Events & 19th–20th c. Social-Religious Reforms",
                    "प्रमुख घटनाएँ एवं 19वीं–20वीं शताब्दी के सामाजिक-धार्मिक सुधार",
                    "Brahmo Samaj (Raja Ram Mohan Roy, 1828), Arya Samaj (Dayanand Saraswati, 1875; Satyarth Prakash in Udaipur), Ramakrishna Mission (Vivekananda, 1897), Satyashodhak Samaj (Jyotirao Phule, 1873), Aligarh Movement (Sir Syed Ahmad Khan).",
                    "ब्रह्म समाज (1828, राजा राममोहन राय), आर्य समाज (1875, दयानंद सरस्वती; उदयपुर में सत्यार्थ प्रकाश), रामकृष्ण मिशन (1897), सत्यशोधक समाज (1873, ज्योतिराव फुले)।"
                ),
                CetGrad2026Topic(
                    "cg_u1_t2",
                    "Indian Freedom Movement Phases & Regional Fighters",
                    "भारतीय स्वतंत्रता आंदोलन: विभिन्न चरण एवं सेनानी",
                    "Moderate (1885–1905), Extremist (1905–1919: Partition of Bengal, Surat Split 1907, Home Rule 1916), Gandhian (1919–47: NCM 1920, CDM 1930, Quit India 1942). Fighters: Bhagat Singh, Subhas Chandra Bose (INA), Sardar Patel, Annie Besant, Sarojini Naidu, Kesari Singh Barhath, Arjunlal Sethi, Vijay Singh Pathik.",
                    "उदारवादी, उग्रवादी (बंगाल विभाजन 1905, सूरत फूट 1907) व गांधीवादी युग (असहयोग 1920, सविनय अवज्ञा 1930, भारत छोड़ो 1942)। सेनानी: केसरी सिंह बारहठ, अर्जुनलाल सेठी, विजय सिंह पथिक।"
                ),
                CetGrad2026Topic(
                    "cg_u1_t3",
                    "1857 Revolt, Tribal/Peasant & Praja Mandal Movements (RJ)",
                    "1857 की क्रांति, जनजाति-किसान एवं प्रजामंडल आंदोलन",
                    "1857 Centres: Nasirabad (28 May 1857), Neemuch, Erinpura ('Chalo Delhi Maro Firangi'), Auwa (Thakur Kushal Singh — Bithoda & Chelawas battles), Kota (Jaidayal & Mehrab Khan). Tribal: Bhil (Govind Guru — Samp Sabha 1883, Mangarh 1913), Eki (Motilal Tejawat). Peasant: Bijolia (1897–1941, 44 yrs, non-violent), Begun, Bundi, Sikar. Praja Mandals: Jaipur (1931, Kapoorchand Patni), Marwar (1934), Mewar (1938, Manikya Lal Verma).",
                    "1857 केंद्र: नसीराबाद (28 मई), नीमच, एरिनपुरा, आउवा (ठा. कुशाल सिंह), कोटा। जनजाति: मानगढ़ धाम (1913, गोविंद गुरु), एकी आंदोलन (मोतीलाल तेजावत)। किसान: बिजौलिया (1897–1941)। प्रजामंडल: जयपुर (1931), मेवाड़ (1938)।"
                ),
                CetGrad2026Topic(
                    "cg_u1_t4",
                    "Post-Independence Nation Building, Nehruvian Era & S&T",
                    "स्वातंत्र्योत्तर राष्ट्र निर्माण, नेहरू युग एवं विज्ञान-प्रौद्योगिकी",
                    "Integration of 562 princely states (Patel & V.P. Menon; Hyderabad-Op Polo, Junagadh, J&K). States Reorganisation Act 1956 (Fazl Ali Commission — 14 states, 6 UTs). Institution building: IIT Kharagpur (1951), Planning Commission (1950), AIIMS, ISRO precursor INCOSPAR (1962), Atomic Energy (Homi Bhabha), Panchsheel (1954), NAM (1961).",
                    "562 रियासतों का एकीकरण (सरदार पटेल)। राज्य पुनर्गठन अधिनियम 1956 (14 राज्य, 6 केंद्र शासित प्रदेश)। IIT, AIIMS, परमाणु ऊर्जा आयोग, INCOSPAR (1962), पंचशील व गुटनिरपेक्ष आंदोलन।"
                ),
                CetGrad2026Topic(
                    "cg_u1_t5",
                    "7 Stages of Integration of Rajasthan (1948–1956)",
                    "राजस्थान का एकीकरण (7 चरण: 1948–1956)",
                    "1. Matsya Sangh (18 Mar 1948: Alwar, Bharatpur, Dholpur, Karauli) → 2. Rajasthan Union (25 Mar 1948) → 3. United Rajasthan (18 Apr 1948, +Udaipur) → 4. Greater Rajasthan (30 Mar 1949, +J,J,J,B — Rajasthan Day) → 5. United Greater (15 May 1949, +Matsya) → 6. Rajasthan Sangh (26 Jan 1950, +Sirohi) → 7. Present Rajasthan (1 Nov 1956, +Ajmer-Merwara, Abu-Delwara, Sunel Tappa; Sironj given to MP).",
                    "1. मत्स्य संघ (18 मार्च 1948) → 2. राजस्थान संघ (25 मार्च 1948) → 3. संयुक्त राजस्थान (+उदयपुर) → 4. वृहद राजस्थान (30 मार्च 1949 — राजस्थान दिवस) → 5. संयुक्त वृहद → 6. 26 जनवरी 1950 (+सिरोही) → 7. 1 नवंबर 1956 (अजमेर-मेरवाड़ा शामिल)।"
                )
            ),
            examTraps = listOf(
                "30 March 1949 = Greater Rajasthan (Rajasthan Day); 1 Nov 1956 = Rajasthan Formation Day.",
                "Mangarh Massacre occurred on 17 Nov 1913 (Banswara); Bijolia lasted 44 years (3 phases)."
            )
        ),
        CetGrad2026Unit(
            id = "cg_u2",
            unitNo = 2,
            titleEn = "History, Art, Culture, Literature & Heritage of Rajasthan",
            titleHi = "राजस्थान का इतिहास, कला, संस्कृति, साहित्य, परंपरा एवं विरासत",
            weightHint = "Very High Weight",
            topics = listOf(
                CetGrad2026Topic(
                    "cg_u2_t1",
                    "Ancient Civilizations & Archaeological Sites",
                    "प्राचीन सभ्यताएँ एवं पुरातात्विक स्थल",
                    "Kalibangan (Hanumangarh, Ghaggar; ploughed field, fire altars, A. Ghosh 1952). Ahar (Udaipur, Banas; copper/Tambavati, red-black ware). Ganeshwar (Neem Ka Thana, Kantli; 'Mother of Copper Civilizations'). Balathal (Udaipur; 11-room stone building, leper skeleton). Bairath/Viratnagar (Kotputli-Behror; Mauryan Buddhist stupa, Bhabru edict of Ashoka).",
                    "कालीबंगा (हनुमानगढ़, घग्घर; जुते खेत, अग्निकुंड), आहड़ (उदयपुर, ताम्रवती नगरी), गणेश्वर (कांतली नदी, ताम्र सभ्यताओं की जननी), बालाथल (11 कमरों का भवन), बैराठ (मौर्यकालीन बौद्ध अवशेष, भाब्रू शिलालेख)।"
                ),
                CetGrad2026Topic(
                    "cg_u2_t2",
                    "Prominent Rulers, Administration & Revenue Systems",
                    "प्रमुख शासक, प्रशासनिक व राजस्व व्यवस्था",
                    "Rana Kumbha (Kumbhalgarh, Vijay Stambh), Rana Sanga (Khanwa 1527), Maharana Pratap (Haldighati 1576, Dewair 1582), Maldeo (Giri-Sumel 1544), Sawai Jai Singh II (Jaipur 1727, 5 Jantar Mantars), Prithviraj Chauhan III (Tarain 1191/1192). Revenue terms: Batai, Kunta, Lata, Jagir, Khalsa, Patta, Bhog, Chauth/Kharaj.",
                    "राणा कुंभा (विजय स्तंभ), सांगा (खानवा 1527), महाराणा प्रताप (हल्दीघाटी 1576), सवाई जयसिंह II (जयपुर 1727, जंतर-मंतर)। राजस्व: लाटा-कूंता, खालसा, जागीर, पट्टा।"
                ),
                CetGrad2026Topic(
                    "cg_u2_t3",
                    "Architecture (Forts), Paintings & Handicrafts",
                    "स्थापत्य कला (किले), चित्रकला एवं हस्तशिल्प",
                    "UNESCO Hill Forts (6 — 2013): Chittorgarh, Kumbhalgarh, Ranthambore, Gagron, Amer, Jaisalmer. Paintings: Mewar (Chavand/Shravak Pratikraman), Marwar, Kishangarh (Bani Thani — Nihalchand), Bundi (birds/nature), Kota (hunting), Jaipur (portrait), Alwar. Crafts: Blue Pottery (Jaipur), Thewa (Pratapgarh), Ajrakh & Malir (Barmer), Usta Art (Bikaner), Sanganeri/Bagru Print.",
                    "6 यूनेस्को पहाड़ी दुर्ग (2013): चित्तौड़गढ़, कुंभलगढ़, रणथंभौर, गागरोन, आमेर, जैसलमेर। चित्रकला: किशनगढ़ (बणी-ठणी), कोटा (शिकार)। हस्तशिल्प: थेवा (प्रतापगढ़), ब्लू पॉटरी (जयपुर), उस्ता कला (बीकानेर)।"
                ),
                CetGrad2026Topic(
                    "cg_u2_t4",
                    "Rajasthani Literature, Regional Dialects & Heritage",
                    "राजस्थानी साहित्य, क्षेत्रीय बोलियाँ एवं विरासत",
                    "Dialects: Marwari, Mewari, Dhundhari, Hadoti, Mewati, Malvi, Bagri, Shekhawati. Classics: Prithviraj Raso (Chand Bardai), Prithviraj Veli Krisan Rukmani Ri (Prithviraj Rathore — '5th Veda'), Vansh Bhaskar (Suryamal Mishran), Padmavat (Malik M. Jayasi), Kans/Kanhadade Prabandh (Padmanabh), Bata Ri Phulwari (Vijaydan Detha).",
                    "बोलियाँ: मारवाड़ी, मेवाड़ी, ढूंढ़ाड़ी, हाड़ौती, मेवाती, वागड़ी। प्रमुख ग्रंथ: पृथ्वीराज रासो (चंदबरदाई), वेलि क्रिसन रुक्मणी री, वंश भास्कर (सूर्यमल्ल मिश्रण), बातां री फुलवारी (विजयदान देथा)।"
                ),
                CetGrad2026Topic(
                    "cg_u2_t5",
                    "Fairs, Festivals, Folk Music/Dances, Saints & Folk Deities",
                    "मेले, त्योहार, लोक संगीत-नृत्य, संत एवं लोक देवता",
                    "Fairs: Pushkar (Kartik Purnima), Baneshwar (Magh Purnima, Bhil Kumbh), Kolayat, Gogamedi, Khatushyam, Karni Mata (Deshnoke). Dances: Ghoomar (State), Kalbelia (UNESCO 2010), Terah Taali (Kamad), Bhavai, Gair, Kachhi Ghodi, Agni (Jasnaathi). Panch Pir: Ramdevji, Gogaji, Pabuji, Mehaji, Hadbuji. Saints: Jambhoji (29 rules — Bishnoi), Jasnathji (36 rules), Dadu Dayal, Meera Bai.",
                    "मेले: पुष्कर, बेणेश्वर (माघ पूर्णिमा), कोलायत, देशनोक। नृत्य: घूमर, कालबेलिया (यूनेस्को 2010), तेरहताली, भवाई, अग्नि नृत्य। पंच पीर: रामदेवजी, गोगाजी, पाबूजी, मेहाजी, हड़बूजी। संत: जाम्भोजी (29 नियम), जसनाथजी (36 नियम)।"
                )
            ),
            examTraps = listOf(
                "Tejaji is NOT in the Panch Pir list (Ramdev, Goga, Pabu, Meha, Hadbu are the 5).",
                "Jaipur City walled area became UNESCO site in 2019; Jantar Mantar in 2010; Kalbelia dance in 2010."
            )
        ),
        CetGrad2026Unit(
            id = "cg_u3",
            unitNo = 3,
            titleEn = "Geography of India",
            titleHi = "भारत का भूगोल",
            weightHint = "Medium-High",
            topics = listOf(
                CetGrad2026Topic(
                    "cg_u3_t1",
                    "Physical Features, Climate & Monsoon",
                    "भौतिक स्वरूप, जलवायु एवं मानसून तंत्र",
                    "Himalayas (Trans, Greater/Himadri, Lesser/Himachal, Shiwalik), Northern Plains (Bhabar, Terai, Bhangar, Khadar), Peninsular Plateau (Deccan, Chota Nagpur), Thar Desert, Coastal Plains & Islands. Monsoon: SW (June–Sep, Arabian Sea & Bay of Bengal branches), NE Retreating (Oct–Nov, Coromandel rain), Western Disturbances (Rabi rain).",
                    "हिमालय (महान, लघु, शिवालिक), उत्तर का मैदान (भाबर, तराई, बांगर, खादर), प्रायद्वीपीय पठार। मानसून: दक्षिण-पश्चिम (जून–सितंबर), लौटता मानसून (तमिलनाडु वर्षा), पश्चिमी विक्षोभ (मावठ)।"
                ),
                CetGrad2026Topic(
                    "cg_u3_t2",
                    "Rivers, Dams, Lakes, Oceans & Wildlife",
                    "प्रमुख नदियाँ, बांध, झीलें, सागर एवं वन्यजीव अभयारण्य",
                    "Himalayan: Indus, Ganga (2525 km), Brahmaputra. Peninsular: Godavari (Dakshin Ganga), Krishna, Kaveri, Narmada & Tapi (west-flowing rift valleys). Dams: Bhakra Nangal (Sutlej), Tehri (Bhagirathi — tallest), Hirakud (Mahanadi — longest), Sardar Sarovar (Narmada). Lakes: Chilika (saline lagoon), Wular (largest freshwater), Loktak (Keibul Lamjao), Pulicat.",
                    "नदियाँ: गंगा (2525 किमी), ब्रह्मपुत्र, गोदावरी, नर्मदा-तापी (पश्चिम वाहिनी)। बांध: टिहरी (सबसे ऊँचा), हीराकुड (सबसे लंबा), भाखड़ा नांगल। झीलें: चिल्का, वुलर, लोकटक।"
                ),
                CetGrad2026Topic(
                    "cg_u3_t3",
                    "Crops, Minerals, Energy, Industries & Transport",
                    "फसलें, खनिज, ऊर्जा, उद्योग, राष्ट्रीय राजमार्ग एवं व्यापार",
                    "Crops: Wheat (UP/MP/PB), Rice (WB/UP), Cotton (GJ/MH), Sugarcane (UP/MH), Tea (Assam), Coffee (Karnataka). Minerals: Iron ore (Odisha/CG), Manganese (MP/MH), Bauxite (Odisha), Mica (AP/JH). Energy: Coal, Petroleum, Solar/Wind/Nuclear. NH-44 (longest, Srinagar–Kanyakumari). Industrial belts: Mumbai-Pune, Hugli, Bengaluru-TN, Chota Nagpur.",
                    "फसलें: गेहूँ, चावल, कपास, गन्ना, चाय (असम), कॉफी (कर्नाटक)। खनिज: लौह अयस्क, मैंगनीज, बॉक्साइट (ओडिशा), अभ्रक। NH-44 सबसे लंबा राष्ट्रीय राजमार्ग (श्रीनगर–कन्याकुमारी)।"
                ),
                CetGrad2026Topic(
                    "cg_u3_t4",
                    "Population, Disaster Management & Climate Change",
                    "जनसंख्या, आपदा प्रबंधन एवं जलवायु परिवर्तन",
                    "Census 2011: Population 121.08 cr, Growth 17.7%, Density 382/km² (Bihar highest 1106), Literacy 74.04% (Kerala 94%), Sex Ratio 943 (Kerala 1084). Disaster Management Act 2005 (NDMA chaired by PM, NDRF). Paris Agreement 2015, Panchamrit 2070 Net-Zero target.",
                    "जनगणना 2011: 121.08 करोड़, घनत्व 382, साक्षरता 74.04%, लिंगानुपात 943। आपदा प्रबंधन अधिनियम 2005 (NDMA)। भारत का नेट-ज़ीरो लक्ष्य: 2070 (पंचामृत)।"
                )
            ),
            examTraps = listOf(
                "Mahanadi = Hirakud (longest dam); Bhagirathi = Tehri (highest dam).",
                "Narmada & Tapi flow west into Arabian Sea via rift valleys (forming estuaries, not deltas)."
            )
        ),
        CetGrad2026Unit(
            id = "cg_u4",
            unitNo = 4,
            titleEn = "Geography of Rajasthan",
            titleHi = "राजस्थान का भूगोल",
            weightHint = "Very High Weight",
            topics = listOf(
                CetGrad2026Topic(
                    "cg_u4_t1",
                    "Physiographic Divisions, Climate & Soils",
                    "भू-आकृतिक प्रदेश, जलवायु दशाएँ एवं मृदाएँ",
                    "4 divisions: Western Sandy Plains (61% area, 40% pop), Aravalli Range (9% area, highest peak Guru Shikhar 1722 m), Eastern Plains (23% area, fertile alluvial), Hadoti Plateau (7% area, black vertisols). Köppen: BWhw (arid), BShw (semi-arid), Cwg (plains), Aw (south). Soils: Aridisols (desert), Vertisols (Hadoti), Inceptisols (Aravalli), Alfisols (Eastern).",
                    "4 भौतिक प्रदेश: मरुस्थल (61%), अरावली (9%, गुरुशिखर 1722 मी), पूर्वी मैदान (23%), हाड़ौती पठार (7%)। कोपेन वर्गीकरण: BWhw, BShw, Cwg, Aw। मिट्टी: वर्टीसोल्स (काली), एरिडीसोल्स (रेतीली)।"
                ),
                CetGrad2026Topic(
                    "cg_u4_t2",
                    "Drainage, Lakes, Dams & Water Conservation",
                    "अपवाह तंत्र, झीलें, बांध एवं जल संरक्षण विधियाँ",
                    "3 drainage types: Inland (Ghaggar, Kantli, Sabi, Rupangarh — 60%), Arabian Sea (Luni, Mahi, Sabarmati, West Banas), Bay of Bengal (Chambal, Banas, Banganga). Lakes: Sambhar (largest saline), Pachpadra, Didwana; Freshwater: Jaisamand, Rajsamand, Pichola, Pushkar, Nakki. Water harvesting: Khadin (Jaisalmer Paliwal), Tanka, Bawdi, Johad, Nadi, Jhalra.",
                    "3 अपवाह: आंतरिक (घग्घर, कांतली), अरब सागर (लूनी, माही), बंगाल की खाड़ी (चंबल, बनास)। जल संरक्षण: खड़ीन (जैसलमेर), टाँका, बावड़ी, जोहड़, नाड़ी।"
                ),
                CetGrad2026Topic(
                    "cg_u4_t3",
                    "Vegetation, Wildlife, Crops, Minerals & Energy",
                    "वनस्पति, अभयारण्य, फसलें, खनिज एवं ऊर्जा संसाधन",
                    "Khejri (State Tree), Rohida (State Flower), Godawan (State Bird), Chinkara/Camel. Tiger Reserves: Ranthambore, Sariska, Mukundra Hills, Ramgarh Vishdhari, Dholpur-Karauli. Crops: Mustard (#1 India), Bajra (#1), Guar (#1), Gram, Wheat. Minerals: Lead-Zinc (Zawar), Copper (Khetri), Tungsten (Degana), Gypsum, Marble (Makrana), Rock Phosphate (Jhamarkotra). Energy: Bhadla Solar Park, Wind (Jaisalmer), Rawatbhata Nuclear.",
                    "राज्य वृक्ष: खेजड़ी, पुष्प: रोहिड़ा, पक्षी: गोडावण। बाघ अभयारण्य: रणथंभौर, सरिस्का, मुकुंदरा, रामगढ़ विषधारी, धौलपुर-करौली। खनिज: सीसा-जस्ता (जावर), ताँबा (खेतड़ी), संगमरमर (मकराना), रॉक फॉस्फेट (झामरकोटड़ा)। भड़ला सोलर पार्क।"
                ),
                CetGrad2026Topic(
                    "cg_u4_t4",
                    "Population, Tribes, Tourism & Transport",
                    "जनसंख्या, प्रमुख जनजातियाँ, पर्यटन एवं परिवहन",
                    "RJ Census 2011: Pop 6.85 cr, Density 200/km², Growth 21.3%, Literacy 66.1% (M 79.2%, F 52.1%), Sex ratio 928 (Child 888). Tribes: Meena (largest), Bhil (oldest), Garasia, Sahariya (PVTG — Baran), Damor, Kathodi, Kanjar. Tourism: Golden Triangle (Delhi-Agra-Jaipur), Desert Circuit. Transport: NH-52/48, Jaipur Metro, Airports (Jaipur, Udaipur, Jodhpur, Kishangarh, Jaisalmer).",
                    "जनगणना 2011: जनसंख्या 6.85 करोड़, घनत्व 200, साक्षरता 66.1%, लिंगानुपात 928। जनजातियाँ: मीणा (सर्वाधिक), भील, गरासिया, सहरिया (बारां — PVTG), डामोर।"
                )
            ),
            examTraps = listOf(
                "Sahariya is Rajasthan's only Particularly Vulnerable Tribal Group (PVTG), centered in Baran.",
                "Mahi river crosses the Tropic of Cancer twice; Chambal forms the famous ravines (beehad)."
            )
        ),
        CetGrad2026Unit(
            id = "cg_u5",
            unitNo = 5,
            titleEn = "Indian Political System (w.r.t. Rajasthan)",
            titleHi = "राजस्थान के विशेष संदर्भ में भारतीय राजनीतिक व्यवस्था",
            weightHint = "High Weight",
            topics = listOf(
                CetGrad2026Topic(
                    "cg_u5_t1",
                    "Constituent Assembly, Dr. B.R. Ambedkar & Core Features",
                    "संविधान सभा, डॉ. अंबेडकर की भूमिका एवं विशेषताएँ",
                    "Constituent Assembly (9 Dec 1946; President Dr. Rajendra Prasad; Drafting Committee Chairman Dr. B.R. Ambedkar). Adopted 26 Nov 1949; enforced 26 Jan 1950. Preamble ('Socialist, Secular, Integrity' added by 42nd Amendment 1976). FR (Part III, Art 12–35; Art 32 'Heart & Soul'), DPSP (Part IV, Art 36–51), Emergency (Art 352, 356, 360), Amendments (Art 368), PIL (Justice P.N. Bhagwati).",
                    "संविधान सभा (9 दिस. 1946); प्रारूप समिति अध्यक्ष डॉ. भीमराव अंबेडकर। 26 नव. 1949 को अंगीकृत। मौलिक अधिकार (भाग III, अनु. 12–35), DPSP (भाग IV), आपातकाल (352, 356, 360), संशोधन (अनु. 368)।"
                ),
                CetGrad2026Topic(
                    "cg_u5_t2",
                    "Union Executive, Parliament, Supreme Court & Commissions",
                    "राष्ट्रपति, प्रधानमंत्री, संसद, सर्वोच्च न्यायालय एवं आयोग",
                    "President (Art 52–62), PM & CoM (Art 74–75), Parliament (LS 543, RS 245), Supreme Court (Art 124). Commissions: ECI (Art 324), CAG (Art 148), Finance Commission (Art 280), Lokpal (2013 Act), NHRC (1993), NITI Aayog (1 Jan 2015), CIC (RTI Act 2005).",
                    "राष्ट्रपति (अनु. 52), PM व मंत्रिपरिषद (74–75), संसद, सर्वोच्च न्यायालय (124)। आयोग: निर्वाचन (324), CAG (148), वित्त आयोग (280), लोकपाल, NHRC, नीति आयोग (2015), CIC।"
                ),
                CetGrad2026Topic(
                    "cg_u5_t3",
                    "Rajasthan Polity, Institutions & Panchayati Raj",
                    "राजस्थान राजनीतिक व्यवस्था, आयोग एवं पंचायती राज",
                    "Governor (Art 153), CM & CoM (Art 163–164), Vidhan Sabha (200 seats), RJ High Court (Jodhpur principal, Jaipur bench), RPSC (Ajmer, 1949), SHRC, Lokayukta (1973), SEC, SFC, SIC. Panchayati Raj launched from Bagdari village, Nagaur on 2 Oct 1959 (73rd Amendment 1992 — 11th Schedule, 29 subjects; 74th — Urban, 12th Schedule, 18 subjects).",
                    "राज्यपाल (153), विधानसभा (200 सीटें), उच्च न्यायालय (जोधपुर पीठ), RPSC (अजमेर)। पंचायती राज: 2 अक्टूबर 1959 को नागौर (बगदरी) से शुरुआत; 73वाँ संशोधन (29 विषय) व 74वाँ (18 विषय)।"
                )
            ),
            examTraps = listOf(
                "Money Bill (Art 110) can only be introduced in Lok Sabha; Joint Sitting (Art 108) is NOT allowed for Money/Amendment Bills.",
                "First Panchayati Raj inauguration in India = Nagaur (Rajasthan), 2 October 1959."
            )
        ),
        CetGrad2026Unit(
            id = "cg_u6",
            unitNo = 6,
            titleEn = "Economy of India",
            titleHi = "भारत की अर्थव्यवस्था",
            weightHint = "Medium Weight",
            topics = listOf(
                CetGrad2026Topic(
                    "cg_u6_t1",
                    "Budget, Banking, GST, National Income & Policies",
                    "बजट, बैंकिंग, GST, राष्ट्रीय आय, राजकोषीय व मौद्रिक नीति",
                    "Annual Financial Statement (Art 112). Fiscal policy (Govt: taxes, spending, FRBM) vs Monetary policy (RBI MPC: Repo, Reverse Repo, CRR, SLR). GST (101st Amendment, 1 July 2017 — destination-based indirect tax). National Income: GDP, GNP, NNP at factor cost. Subsidies, PDS (NFSA 2013), E-Commerce (ONDC, Consumer Protection E-Commerce Rules).",
                    "बजट (अनु. 112), राजकोषीय नीति (सरकार), मौद्रिक नीति (RBI — रेपो, CRR, SLR)। GST (101वाँ संशोधन, 1 जुलाई 2017)। राष्ट्रीय आय (GDP, GNP, NNP), सब्सिडी, PDS व ई-कॉमर्स।"
                ),
                CetGrad2026Topic(
                    "cg_u6_t2",
                    "Sectors, Revolutions, Five-Year Plans & Reforms",
                    "प्रमुख क्षेत्र, क्रांतियाँ, पंचवर्षीय योजनाएँ एवं सुधार",
                    "Green Revolution (M.S. Swaminathan — wheat/rice), White Revolution (Verghese Kurien — Operation Flood), Blue Revolution (fisheries). Five-Year Plans (1st 1951–56 Agriculture, 2nd Mahalanobis Heavy Ind., 12th 2012–17 last). 1991 LPG Reforms (Liberalisation, Privatisation, Globalisation — Manmohan Singh / Narasimha Rao).",
                    "हरित क्रांति (स्वामीनाथन), श्वेत क्रांति (वर्गीज़ कुरियन), नीली क्रांति (मत्स्य)। 1991 के LPG सुधार (उदारीकरण, निजीकरण, वैश्वीकरण)। पंचवर्षीय योजनाएँ (1951–2017)।"
                )
            ),
            examTraps = listOf(
                "Repo rate rise = tight monetary policy (controls inflation by reducing liquidity).",
                "101st Constitutional Amendment introduced GST on 1 July 2017."
            )
        ),
        CetGrad2026Unit(
            id = "cg_u7",
            unitNo = 7,
            titleEn = "Economy of Rajasthan (incl. VB-G RAM G)",
            titleHi = "राजस्थान की अर्थव्यवस्था (MGNREGA व VB-G RAM G सहित)",
            weightHint = "High Weight",
            topics = listOf(
                CetGrad2026Topic(
                    "cg_u7_t1",
                    "Crops, Irrigation, Projects & Industries",
                    "फसलें, सिंचाई परियोजनाएँ एवं उद्योग",
                    "Food crops: Wheat, Bajra, Maize, Gram. Commercial: Mustard, Cotton, Groundnut, Opium (Chittorgarh), Coriander/Cumin. Irrigation: IGNP (Indira Gandhi Canal — Harike Barrage), Chambal (Gandhi Sagar, Rana Pratap Sagar, Jawahar Sagar, Kota Barrage), Mahi Bajaj Sagar, Bisalpur Dam. Drought/Wasteland: DDP (1977–78), DPAP. Industries: RIICO, RFC, RAJSICO, Agro/Mineral/Handicrafts (Export goods).",
                    "सिंचाई: इंदिरा गांधी नहर (IGNP), चंबल परियोजना (4 बांध), माही बजाज सागर, बीसलपुर बांध। औद्योगिक संस्थाएँ: RIICO, RFC, राजसीको। हस्तशिल्प एवं निर्यात उत्पाद।"
                ),
                CetGrad2026Topic(
                    "cg_u7_t2",
                    "Poverty, Unemployment, Welfare & Cooperatives",
                    "गरीबी, बेरोजगारी, कल्याणकारी योजनाएँ एवं सहकारिता",
                    "Poverty/Unemployment types (structural, disguised, seasonal, cyclical). Flagship welfare: Chiranjeevi/MAA Yojana, Indira Rasoi/Annapurna, Palanhar, Free Electricity, Rajeevika (SHGs). Cooperatives: KCC, NABARD, RAJFED, Apex Bank, Panchayati Raj rural role.",
                    "गरीबी व बेरोजगारी के प्रकार (प्रच्छन्न, संरचनात्मक, मौसमी)। कल्याण योजनाएँ: पालनहार, राजीविका, सहकारिता (राजफेड, अपेक्स बैंक) व पंचायती राज की ग्रामीण विकास में भूमिका।"
                ),
                CetGrad2026Topic(
                    "cg_u7_t3",
                    "MGNREGA & VB-G RAM G (2026 Syllabus Addition)",
                    "महात्मा गांधी नरेगा (MGNREGA) एवं VB-G RAM G",
                    "MGNREGA (Act 2005, launched 2 Feb 2006): 100 days guaranteed wage employment per rural household (+25 extra days in Rajasthan via Mukhyamantri Gramin Rozgar Guarantee). VB-G RAM G — Viksit Bharat Guarantee for Rozgar and Aajeevika Mission (Gramin): New 2026 syllabus focus aligning rural wage guarantees with durable livelihood assets, skill-linked works, Gram Sabha social audits, and Viksit Bharat village saturation.",
                    "MGNREGA (2005 अधिनियम, 2 फरवरी 2006 प्रारंभ): 100 दिन का गारंटीशुदा रोजगार। VB-G RAM G (विकसित भारत — रोजगार एवं आजीविका के लिए गारंटी मिशन, ग्रामीण): स्थायी ग्रामीण परिसंपत्ति निर्माण, आजीविका मिशन और ग्राम सभा सामाजिक अंकेक्षण पर केंद्रित 2026 पाठ्यक्रम का नया विषय।"
                )
            ),
            examTraps = listOf(
                "Memorize full form of VB-G RAM G: Viksit Bharat Guarantee for Rozgar and Aajeevika Mission – Gramin.",
                "Chambal Project has 4 dams: Gandhi Sagar (MP), Rana Pratap Sagar, Jawahar Sagar, Kota Barrage (RJ)."
            )
        ),
        CetGrad2026Unit(
            id = "cg_u8",
            unitNo = 8,
            titleEn = "Science & Technology",
            titleHi = "विज्ञान एवं प्रौद्योगिकी",
            weightHint = "High Weight",
            topics = listOf(
                CetGrad2026Topic(
                    "cg_u8_t1",
                    "Chemistry, Physics & Human Health/Blood Groups",
                    "रसायन, भौतिकी, आहार, रक्त समूह एवं रोग",
                    "Physical (reversible, no new substance) vs Chemical change (irreversible, rusting, burning). Acids/Bases/Salts (pH <7 acidic, 7 neutral, >7 basic; NaHCO₃ Baking Soda, Na₂CO₃ Washing Soda, CaOCl₂ Bleaching Powder). Electricity (Ohm V=IR, P=VI, 1 kWh = 3.6×10⁶ J), Heat, Work (W=Fd). Vitamins (A/D/E/K fat-soluble; B/C water-soluble). Blood Groups (A, B, AB universal recipient, O− universal donor; Rh factor — erythroblastosis foetalis). Zoonotic diseases: Rabies, Plague, Anthrax, Bird Flu, Nipah.",
                    "भौतिक बनाम रासायनिक परिवर्तन; अम्ल-क्षार-लवण (pH पैमाना); ओम नियम V=IR, 1 kWh = 3.6×10⁶ J। विटामिन (वसा घुलनशील ADEK, जल B,C)। रक्त समूह (AB+ सर्वग्राही, O− सर्वदाता) व Rh कारक। पशुजन्य (Zoonotic) रोग: रेबीज़, प्लेग, बर्ड फ्लू।"
                ),
                CetGrad2026Topic(
                    "cg_u8_t2",
                    "Environment, Biodiversity, Agriculture & S&T (RJ)",
                    "पर्यावरण, जैव-विविधता, कृषि-पशुपालन एवं रक्षा/अंतरिक्ष प्रौद्योगिकी",
                    "Biodiversity hotspots, IUCN Red List, Ramsar Wetlands, Sustainable Development (17 SDGs). Economic importance of plants/animals (lac, silk, honey, wool). Rajasthan: CAZRI (Jodhpur), AFRI (Jodhpur), NDRI/Avikanagar (Malpura — sheep/wool), NRC Camel (Jorbeer, Bikaner). Space & Defence: ISRO (PSLV, GSLV, LVM3, Chandrayaan-3, Aditya-L1, NavIC), DRDO (Agni, BrahMos, Prithvi, Akash, Pralay). Rajasthan S&T: DST Rajasthan, Remote Sensing (Jodhpur).",
                    "जैव-विविधता, IUCN रेड लिस्ट, 17 SDGs। राजस्थान संस्थान: काज़री व आफरी (जोधपुर), राष्ट्रीय ऊँट अनुसंधान केंद्र (बीकानेर), अविकानगर (भेड़-ऊन)। ISRO (PSLV, GSLV, NavIC), DRDO (अग्नि, ब्रह्मोस, आकाश, प्रलय)।"
                )
            ),
            examTraps = listOf(
                "Water-soluble vitamins = B & C; Fat-soluble = A, D, E, K.",
                "Rh-negative mother + Rh-positive fetus causes Erythroblastosis foetalis."
            )
        ),
        CetGrad2026Unit(
            id = "cg_u9",
            unitNo = 9,
            titleEn = "Logical Reasoning & Mathematics",
            titleHi = "तार्किक विवेचन एवं गणित",
            weightHint = "High Weight",
            topics = listOf(
                CetGrad2026Topic(
                    "cg_u9_t1",
                    "Reasoning: Blood Relation, Series, Clock, Calendar",
                    "तर्कशक्ति: रक्त संबंध, श्रेणी, घड़ी, कैलेंडर",
                    "Blood Relations (draw tree, + male, − female). Number/Alphabet Series (diff, ratio, squares, primes, EJOTY = 5-10-15-20-25). Clock angle θ = |30H − 5.5M|. Calendar odd days: Ordinary year = 1, Leap year = 2, 100 yrs = 5, 400 yrs = 0.",
                    "घड़ी कोण सूत्र: θ = |30H − 5.5M|। कैलेंडर विषम दिन: सामान्य वर्ष 1, लीप वर्ष 2, 100 वर्ष 5, 400 वर्ष 0। वर्णमाला स्थान: EJOTY।"
                ),
                CetGrad2026Topic(
                    "cg_u9_t2",
                    "Algebra, Arithmetic, Mensuration, Trig & Statistics",
                    "बीजगणित, अंकगणित, क्षेत्रमिति, त्रिकोणमिति एवं सांख्यिकी",
                    "Quadratics (ax²+bx+c=0; D=b²−4ac). Logs (log(ab)=log a+log b). LCM×HCF = a×b. SI = PRT/100; CI = P(1+R/100)ⁿ−P. Areas: Triangle ½bh, Circle πr², Ellipse πab, Sphere 4πr², Cylinder 2πr(r+h). Volumes: Sphere 4/3πr³, Cylinder πr²h, Cube a³, Cone ⅓πr²h. Trig: sin²θ+cos²θ=1, heights & distances (30°/45°/60°). Stats: Mean, Median, Mode (Empirical: Mode = 3 Median − 2 Mean). Data: Bar, Pie, Line graphs.",
                    "समीकरण विविक्तकर D = b²−4ac; LCM×HCF = गुणनफल। SI/CI सूत्र। आयतन: गोला 4/3πr³, बेलन πr²h, शंकु ⅓πr²h। बहुलक = 3 माध्यिका − 2 माध्य।"
                )
            ),
            examTraps = listOf(
                "Hands of clock coincide 11 times in 12 hours (22 times in 24 hrs), NOT 12/24 times.",
                "Mode = 3 Median − 2 Mean (favorite RSSB 1-line statistics formula)."
            )
        ),
        CetGrad2026Unit(
            id = "cg_u10",
            unitNo = 10,
            titleEn = "Current Events, Civic Duty & Anti-Cheating Act 2022",
            titleHi = "समसामयिक घटनाएँ, नागरिक कर्तव्य एवं परीक्षा अधिनियम 2022",
            weightHint = "NEW 2026 Focus",
            topics = listOf(
                CetGrad2026Topic(
                    "cg_u10_t1",
                    "Current Events, Personalities & State/National Policies",
                    "समसामयिक घटनाएँ, प्रसिद्ध व्यक्तित्व एवं प्रमुख नीतियाँ",
                    "Cover political, economic, social, cultural, technological, ecological, sports & geographical updates at Rajasthan, National & International levels (use the Live BankersAdda Current Affairs feed & Monthly Capsules inside ScholarDesk!).",
                    "राज्य, राष्ट्रीय व अंतर्राष्ट्रीय समसामयिक घटनाएँ, प्रसिद्ध व्यक्तित्व एवं प्रमुख नीतियाँ (ScholarDesk के लाइव BankersAdda फ़ीड और मासिक कैप्सूल से निरंतर अपडेट रहें)।"
                ),
                CetGrad2026Topic(
                    "cg_u10_t2",
                    "Civic Duties: Fundamental Duties (Art 51A) & Moral Values",
                    "नागरिक कर्तव्य: मूल कर्तव्य (अनु. 51क) एवं नैतिक मूल्य",
                    "Added by 42nd Amendment 1976 (Swaran Singh Committee) in Part IV-A, Art 51A. Originally 10 duties; 11th (education for children aged 6–14 by parents/guardians) added by 86th Amendment 2002. Non-justiciable yet fundamental to civic ethics, honesty, public property protection, scientific temper & harmony.",
                    "42वाँ संशोधन 1976 (स्वर्ण सिंह समिति) द्वारा भाग IV-A (अनु. 51क) में जोड़े गए। 11वाँ कर्तव्य (6–14 वर्ष शिक्षा) 86वें संशोधन 2002 द्वारा जुड़ा। नैतिक मूल्य, सार्वजनिक संपत्ति की रक्षा, वैज्ञानिक दृष्टिकोण।"
                ),
                CetGrad2026Topic(
                    "cg_u10_t3",
                    "Rajasthan Public Examination (Prevention of Unfair Means) Act, 2022",
                    "राजस्थान सार्वजनिक परीक्षा (भर्ती में अनुचित साधनों की रोकथाम) अधिनियम, 2022",
                    "Salient Provisions: Enacted to curb paper leaks & cheating in recruitment exams. Offences are cognizable, non-bailable & non-compoundable. Examinee using unfair means: 3 yrs imprisonment + ₹1 lakh fine + 2 yrs debarment. Organized paper-leak/gang member: 5–10 yrs jail (amended up to life imprisonment in 2023 amendment) + ₹10 lakh to ₹10 crore fine + attachment/confiscation of property.",
                    "मुख्य प्रावधान: संज्ञेय व गैर-जमानती अपराध। अनुचित साधन प्रयोगकर्ता परीक्षार्थी: 3 वर्ष जेल + ₹1 लाख जुर्माना + 2 वर्ष परीक्षा से प्रतिबंध। नकल गिरोह/पेपर लीक: 5–10 वर्ष (2023 संशोधन में आजीवन कारावास तक) + ₹10 लाख से ₹10 करोड़ जुर्माना + संपत्ति जब्ती।"
                )
            ),
            examTraps = listOf(
                "All offences under RJ Anti-Cheating Act 2022 are cognizable, non-bailable & non-compoundable.",
                "Fundamental Duties = Part IV-A, Art 51A (11 duties; inspired by USSR Constitution)."
            )
        ),
        CetGrad2026Unit(
            id = "cg_u11",
            unitNo = 11,
            titleEn = "Public Health (First Aid, CPR, De-addiction & Wellness)",
            titleHi = "जन स्वास्थ्य (प्राथमिक चिकित्सा, CPR, नशामुक्ति एवं मानसिक स्वास्थ्य)",
            weightHint = "NEW 2026 Focus",
            topics = listOf(
                CetGrad2026Topic(
                    "cg_u11_t1",
                    "Basics of First Aid & CPR (Cardiopulmonary Resuscitation)",
                    "प्राथमिक चिकित्सा (First Aid) एवं CPR की बुनियादी बातें",
                    "First Aid ABC / DRSABCD rule (Danger, Response, Shout for help, Airway, Breathing, Circulation/CPR). Adult CPR: 30 chest compressions : 2 rescue breaths; rate 100–120 compressions/min; depth 5–6 cm (2 inches) at center of chest. Recovery position for breathing-but-unconscious patients. Bleeding: direct pressure + elevation. Burns: cool running water 10–20 min (NO ice/toothpaste/butter). Choking: Heimlich maneuver (5 back blows + 5 abdominal thrusts).",
                    "CPR अनुपात: 30 छाती दबाव : 2 श्वास; गति 100–120/मिनट; गहराई 5–6 सेमी। जलने पर 10–20 मिनट ठंडा बहता पानी (बर्फ/टूथपेस्ट नहीं)। दम घुटने पर: हाइमलिच (Heimlich) तकनीक।"
                ),
                CetGrad2026Topic(
                    "cg_u11_t2",
                    "Types of Drug Abuse & Preventive Measures",
                    "नशीले पदार्थों के दुरुपयोग के प्रकार एवं बचाव",
                    "Categories: Depressants (Alcohol, Opioids/Heroin), Stimulants (Nicotine, Cocaine, Amphetamines), Hallucinogens (LSD, Cannabis/Charas/Ganja), Inhalants. NDPS Act 1985 & Nasha Mukt Bharat Abhiyaan (NMBA). Warning signs: isolation, academic drop, mood swings, sleep disruption. Prevention: peer refusal skills, counselling, Helpline 14446 (Toll-free De-addiction), family support & sports.",
                    "प्रकार: अवसादक (शराब, अफीम), उत्तेजक (निकोटीन, कोकीन), भ्रामक (गाँजा, LSD)। कानून: NDPS अधिनियम 1985, नशा मुक्त भारत अभियान। निःशुल्क नशामुक्ति हेल्पलाइन: 14446।"
                ),
                CetGrad2026Topic(
                    "cg_u11_t3",
                    "Youth Physical/Mental Fitness & Social Media Addiction",
                    "युवाओं की फिटनेस एवं सोशल मीडिया की लत के जोखिम",
                    "WHO Fitness: ≥60 min daily moderate-vigorous activity for youth + 7–9 hrs sleep + balanced diet. Mental health: Tele-MANAS (14416), stress coping, mindfulness. Social Media Addiction Risks: dopamine loop, cyberbullying, FOMO, posture ('text neck'), eye strain (CVS), insomnia (blue light suppresses melatonin), reduced attention span. Preventive Measures: 20-20-20 eye rule, app timers, phone-free sleep zone 1 hr before bed, real-world hobbies.",
                    "मानसिक स्वास्थ्य हेल्पलाइन: Tele-MANAS (14416)। सोशल मीडिया लत के नुकसान: अनिद्रा (नीली रोशनी से मेलाटोनिन कमी), आँखों पर दबाव, FOMO, साइबर बुलिंग, एकाग्रता में कमी। बचाव: 20-20-20 नेत्र नियम, स्क्रीन समय सीमा, सोने से 1 घंटे पहले स्क्रीन बंद।"
                )
            ),
            examTraps = listOf(
                "Memorize numbers: CPR = 30:2 (100–120/min, 5–6 cm), Tele-MANAS = 14416, De-addiction Helpline = 14446.",
                "Blue light suppresses Melatonin hormone, causing delayed sleep / insomnia."
            )
        ),
        CetGrad2026Unit(
            id = "cg_u12",
            unitNo = 12,
            titleEn = "Computer Knowledge, Cyber Security, E-Services & AI",
            titleHi = "कंप्यूटर की जानकारी, साइबर सिक्योरिटी, ई-सर्विसेज एवं AI",
            weightHint = "High Weight",
            topics = listOf(
                CetGrad2026Topic(
                    "cg_u12_t1",
                    "Computer Basics, OS, Memory, File System & MS Office",
                    "कंप्यूटर संगठन, मेमोरी, OS एवं MS Office (Word/Excel/PPT)",
                    "Characteristics: speed, accuracy, diligence, no IQ. Volatile RAM (SRAM/DRAM) vs Non-volatile ROM (PROM/EPROM/EEPROM). File systems: NTFS, FAT32, ext4. OS examples: Windows, Linux, Android. MS Word (.docx), Excel (.xlsx — formulas SUM, AVERAGE, IF, VLOOKUP; absolute ref \$A\$1), PowerPoint (.pptx, F5 slideshow). Internet: HTTP/HTTPS (port 443), DNS, IPv4 (32-bit) vs IPv6 (128-bit), CC/BCC email.",
                    "अस्थायी RAM बनाम स्थायी ROM। फाइल सिस्टम: NTFS, FAT32। Excel सूत्र: SUM, AVERAGE, IF, VLOOKUP, \$A\$1। IPv4 (32-बिट), IPv6 (128-बिट), HTTPS पोर्ट 443।"
                ),
                CetGrad2026Topic(
                    "cg_u12_t2",
                    "Cyber Security, E-Services & Artificial Intelligence (AI)",
                    "साइबर सिक्योरिटी, ई-सर्विसेज एवं आर्टिफिशियल इंटेलिजेंस (AI)",
                    "Cyber threats: Phishing, Ransomware, Trojan, Spyware, DDoS, SQL Injection, Deepfakes. Protection: MFA/2FA, Firewall, Encryption (SSL/TLS), strong passphrases, Cybercrime Helpline 1930 (IT Act 2000, CERT-In). E-Services: DigiLocker, UMANG, Jan Aadhaar, e-Mitra, SSO Rajasthan, UPI, BHIM, RajSampark (181). AI: Narrow AI vs General AI, Machine Learning (Supervised, Unsupervised, Reinforcement), Deep Learning, NLP, Generative AI/LLMs, ethical bias & hallucinations.",
                    "साइबर खतरे: फ़िशिंग, रैंसमवेयर, ट्रोजन, DDoS, डीपफेक। हेल्पलाइन: 1930 (IT अधिनियम 2000, CERT-In)। ई-सर्विसेज: ई-मित्र, जन आधार, SSO राजस्थान, डिजिलॉकर, उमंग, राजसंपर्क (181)। AI: मशीन लर्निंग, डीप लर्निंग, NLP, जनरेटिव AI।"
                )
            ),
            examTraps = listOf(
                "Cybercrime helpline = 1930; Rajasthan Sampark grievance helpline = 181.",
                "IPv4 is 32-bit (4 octets); IPv6 is 128-bit (hexadecimal)."
            )
        ),
        CetGrad2026Unit(
            id = "cg_u13",
            unitNo = 13,
            titleEn = "General English (incl. Official Glossary & Letters)",
            titleHi = "सामान्य अंग्रेज़ी (पारिभाषिक शब्दावली एवं पत्र लेखन सहित)",
            weightHint = "High Weight",
            topics = listOf(
                CetGrad2026Topic(
                    "cg_u13_t1",
                    "Grammar, Translation & Comprehension",
                    "व्याकरण, अनुवाद (EN↔HI) एवं अपठित गद्यांश",
                    "Covers Articles/Determiners (a/an/the, some/any, few/a few/the few), Tenses & Sequence of Tenses, Active/Passive Voice, Direct/Indirect Narration, Prepositions (at/in/on/since/for/by/with), Translation of ordinary sentences EN↔HI, Comprehension passage strategy (scan main idea + inference). Use ScholarDesk's 28-topic Grammar Master for full rules & examples!",
                    "आर्टिकल्स, काल (Tenses), वाच्य (Voice), कथन (Narration), प्रीपोज़िशन, अनुवाद एवं गद्यांश। विस्तृत उदाहरण व अभ्यास हेतु ऐप के 28-टॉपिक 'Grammar Master' अनुभाग का उपयोग करें।"
                ),
                CetGrad2026Topic(
                    "cg_u13_t2",
                    "Official & Technical Glossary + Letter Writing Structure",
                    "कार्यालयी पारिभाषिक शब्दावली एवं पत्र लेखन संरचना",
                    "Glossary pairs: Affidavit (शपथ-पत्र), Gazette (राजपत्र), Notification (अधिसूचना), Tender (निविदा), Circular (परिपत्र), Memorandum (ज्ञापन), Quorum (गणपूर्ति), Endorsement (पृष्ठांकन), Deputation (प्रतिनियुक्ति), Honorarium (मानदेय), Disbursement (संवितरण), Audit (लेखा-परीक्षा). Letter types (objective Qs): Official Letter (3rd person/formal, File No., Date, Subject, Ref, 'Yours faithfully', Copy to), Demi-Official/D.O. (1st person, salutation 'My dear Shri...', 'Yours sincerely', written officer-to-officer), Informal (personal tone, 'Yours affectionately').",
                    "शब्द: Affidavit (शपथ-पत्र), Gazette (राजपत्र), Notification (अधिसूचना), Tender (निविदा), Circular (परिपत्र), Quorum (गणपूर्ति)। पत्र: सरकारी (औपचारिक, भवदीय), अर्द्धशासकीय/D.O. (अधिकारी से अधिकारी, वैयक्तिक शैली), अनौपचारिक।"
                ),
                CetGrad2026Topic(
                    "cg_u13_t3",
                    "Synonyms, Antonyms, Idioms & One Word Substitution",
                    "समानार्थी, विलोम, मुहावरे एवं एक शब्द प्रतिस्थापन",
                    "High-yield exam sets available with audio flashcards in ScholarDesk's new Daily Bilingual Vocab & मुहावरे Deck!",
                    "दैनिक अभ्यास हेतु 'Revision Hub → Daily Vocab & मुहावरे' फ्लैशकार्ड डेक खोलें।"
                )
            ),
            examTraps = listOf(
                "D.O. (Demi-Official) letter uses first-person ('I') & 'Yours sincerely' with recipient's name at bottom-left.",
                "Official letter always carries File/Letter Number, Subject & Reference."
            )
        ),
        CetGrad2026Unit(
            id = "cg_u14",
            unitNo = 14,
            titleEn = "General Hindi (incl. राजभाषा हिन्दी एवं कार्यालयी पत्र)",
            titleHi = "सामान्य हिन्दी (राजभाषा एवं कार्यालयी पत्र सहित)",
            weightHint = "High Weight",
            topics = listOf(
                CetGrad2026Topic(
                    "cg_u14_t1",
                    "Core Hindi Grammar Topics",
                    "व्याकरण: संज्ञा, संधि, समास, उपसर्ग-प्रत्यय, शुद्धि एवं विराम चिह्न",
                    "Complete coverage: संज्ञा, सर्वनाम, विशेषण, क्रिया, क्रिया-विशेषण, कारक (8 भेद), अव्यय; संधि व विच्छेद (स्वर/व्यंजन/विसर्ग); समास व विग्रह (6 भेद); उपसर्ग-प्रत्यय; विलोम, पर्यायवाची, अनेकार्थक; विराम चिह्न; शब्द व वाक्य शुद्धि; वाक्यांश के लिए एक शब्द; मुहावरे व लोकोक्तियाँ (see full 14 Hindi topics in Grammar Master!).",
                    "संज्ञा से अव्यय, संधि, समास, उपसर्ग-प्रत्यय, विलोम-पर्यायवाची, विराम चिह्न, शब्द-वाक्य शुद्धि, वाक्यांश के लिए एक शब्द, मुहावरे-लोकोक्तियाँ (विस्तृत अभ्यास 'Grammar Master' में उपलब्ध)।"
                ),
                CetGrad2026Topic(
                    "cg_u14_t2",
                    "राजभाषा हिन्दी — संवैधानिक स्थिति (अनु. 343–351)",
                    "राजभाषा हिन्दी — संवैधानिक स्थिति एवं अधिनियम",
                    "Constitutional Position: Part XVII, Articles 343–351. Art 343(1): Official Language of Union is Hindi in Devanagari script (international form of Indian numerals). Adopted 14 September 1949 (Hindi Diwas). Art 344: Official Language Commission (B.G. Kher, 1955). Art 348: Language of SC/HC. Art 350A: Primary education in mother tongue. Art 351: Directive for development of Hindi. Eighth Schedule: 22 languages (originally 14).",
                    "भाग XVII, अनुच्छेद 343–351। अनु. 343(1): संघ की राजभाषा हिंदी, लिपि देवनागरी। 14 सितंबर 1949 को अंगीकृत (हिंदी दिवस)। अनु. 344: राजभाषा आयोग (1955, बी.जी. खेर)। अनु. 351: हिंदी के विकास हेतु निर्देश। 8वीं अनुसूची में 22 भाषाएँ।"
                ),
                CetGrad2026Topic(
                    "cg_u14_t3",
                    "कार्यालयी पत्रों के प्रकार (Objective Rules)",
                    "कार्यालय आदेश, परिपत्र, अधिसूचना, अर्द्धशासकीय पत्र, निविदा, प्रेस विज्ञप्ति",
                    "• कार्यालय आदेश (Office Order): Internal instructions, posting/leave/promotion; no salutation/complimentary close. • परिपत्र (Circular): Same order sent simultaneously to multiple subordinate offices. • अधिसूचना (Notification): Published in Gazette (राजपत्र) for rules, appointments, elections. • अर्द्धशासकीय पत्र (D.O.): Personal attention between equal-rank officers ('प्रिय श्री...', 'सद्भावी'). • निविदा (Tender): Inviting sealed bids for supplies/construction. • प्रेस विज्ञप्ति (Press Release): Official public announcement sent to newspapers/media.",
                    "• कार्यालय आदेश: आंतरिक प्रशासनिक आदेश (संबोधन नहीं)। • परिपत्र: एक साथ अनेक कार्यालयों को सूचना। • अधिसूचना: राजपत्र (Gazette) में प्रकाशित। • अर्द्धशासकीय पत्र: समकक्ष अधिकारी को व्यक्तिगत ध्यानाकर्षण। • निविदा: सामग्री/निर्माण हेतु बोलियाँ। • प्रेस विज्ञप्ति: मीडिया के माध्यम से सार्वजनिक सूचना।"
                )
            ),
            examTraps = listOf(
                "14 Sep 1949 = Hindi Diwas (National); 10 Jan = World Hindi Day.",
                "Office Order (कार्यालय आदेश) has NO salutation ('महोदय') and NO complimentary close ('भवदीय')."
            )
        )
    )

    val practiceMcqs: List<BilingualMcq> = listOf(
        BilingualMcq(
            "cg26_q1", "Civic Duty / Act 2022",
            "Under the Rajasthan Public Examination (Prevention of Unfair Means) Act 2022, offences committed by cheating gangs are:",
            "राजस्थान सार्वजनिक परीक्षा (अनुचित साधनों की रोकथाम) अधिनियम 2022 के तहत नकल गिरोह के अपराध किस प्रकृति के हैं?",
            listOf("Bailable & compoundable", "Cognizable, non-bailable & non-compoundable", "Civil offence only", "Non-cognizable & bailable"),
            1,
            "They are cognizable, non-bailable, and non-compoundable with strict jail, heavy fines, and property attachment.",
            "ये संज्ञेय, गैर-जमानती और गैर-समझौतावादी (non-compoundable) अपराध हैं।"
        ),
        BilingualMcq(
            "cg26_q2", "Economy of Rajasthan",
            "What does 'VB-G RAM G' in the RSSB CET Graduation 2026 syllabus stand for?",
            "RSSB CET स्नातक 2026 पाठ्यक्रम में 'VB-G RAM G' का पूरा नाम क्या है?",
            listOf("Viksit Bharat Guarantee for Rozgar and Aajeevika Mission – Gramin", "Village Benefit Growth & Rural Asset Mission", "Viksit Bharat Gramin Road & Agri Mission", "Vocal Bharat Guarantee for Rural Management"),
            0,
            "It refers to Viksit Bharat Guarantee for Rozgar and Aajeevika Mission – Gramin, listed alongside MGNREGA.",
            "यह 'विकसित भारत — रोजगार एवं आजीविका के लिए गारंटी मिशन (ग्रामीण)' है।"
        ),
        BilingualMcq(
            "cg26_q3", "Public Health",
            "What is the recommended standard compression-to-ventilation ratio for adult CPR?",
            "वयस्क CPR के लिए छाती दबाव और श्वास का मानक अनुपात क्या है?",
            listOf("15 : 2", "20 : 2", "30 : 2", "10 : 1"),
            2,
            "Standard adult CPR is 30 chest compressions to 2 rescue breaths at 100–120 compressions/min, 5–6 cm deep.",
            "मानक वयस्क CPR 30 छाती दबाव : 2 श्वास (100–120 प्रति मिनट) होता है।"
        ),
        BilingualMcq(
            "cg26_q4", "Public Health",
            "Which national toll-free helpline provides mental health support for youth in India?",
            "भारत में युवाओं के मानसिक स्वास्थ्य सहयोग हेतु कौन-सी टोल-फ्री हेल्पलाइन है?",
            listOf("1930", "14416 (Tele-MANAS)", "1098", "181"),
            1,
            "Tele-MANAS is 14416. Note: 1930 is Cybercrime, 181 is RJ Sampark, and 14446 is De-addiction.",
            "टेली-मानस हेल्पलाइन 14416 है (1930 साइबर क्राइम, 14446 नशामुक्ति)।"
        ),
        BilingualMcq(
            "cg26_q5", "राजभाषा हिन्दी",
            "Which Article of the Indian Constitution designates Hindi in Devanagari script as the Official Language of the Union?",
            "संविधान का कौन-सा अनुच्छेद देवनागरी लिपि में हिंदी को संघ की राजभाषा घोषित करता है?",
            listOf("Article 340", "Article 343(1)", "Article 351", "Article 356"),
            1,
            "Article 343(1) establishes Hindi in Devanagari script as the official language of the Union.",
            "अनुच्छेद 343(1) के अनुसार संघ की राजभाषा हिंदी और लिपि देवनागरी है।"
        ),
        BilingualMcq(
            "cg26_q6", "कार्यालयी पत्र",
            "Which official communication is compulsorily published in the Government Gazette (राजपत्र)?",
            "किस प्रकार का कार्यालयी पत्र अनिवार्यतः सरकारी राजपत्र (Gazette) में प्रकाशित होता है?",
            listOf("अर्द्धशासकीय पत्र (D.O.)", "अधिसूचना (Notification)", "कार्यालय आदेश (Office Order)", "परिपत्र (Circular)"),
            1,
            "Notifications (अधिसूचना) announcing statutory rules, appointments, or acts are published in the Gazette.",
            "नियम, नियुक्तियाँ व आदेश घोषित करने हेतु 'अधिसूचना' राजपत्र में प्रकाशित होती है।"
        ),
        BilingualMcq(
            "cg26_q7", "General English",
            "In official letter writing, which complimentary close is standard for a Demi-Official (D.O.) letter?",
            "अर्द्धशासकीय (D.O.) पत्र में सामान्यतः किस समापन वाक्यांश का प्रयोग होता है?",
            listOf("Yours faithfully", "Yours sincerely", "Your obedient servant", "With love"),
            1,
            "A D.O. letter is written officer-to-officer in first person and ends with 'Yours sincerely'.",
            "D.O. पत्र अधिकारी-से-अधिकारी प्रथम पुरुष में लिखा जाता है और 'Yours sincerely' पर समाप्त होता है।"
        ),
        BilingualMcq(
            "cg26_q8", "History of Rajasthan",
            "Greater Rajasthan (Fourth Stage of Integration) was formed on 30 March 1949 with the inclusion of which major states?",
            "30 मार्च 1949 को वृहद राजस्थान (चौथा चरण) किन प्रमुख रियासतों के विलय से बना?",
            listOf("Alwar, Bharatpur, Dholpur, Karauli", "Jaipur, Jodhpur, Jaisalmer, Bikaner", "Ajmer-Merwara & Sirohi", "Udaipur & Kota"),
            1,
            "Jaipur, Jodhpur, Jaisalmer & Bikaner merged into United Rajasthan on 30 March 1949 (Rajasthan Day).",
            "जयपुर, जोधपुर, जैसलमेर और बीकानेर के विलय से 30 मार्च 1949 को वृहद राजस्थान बना।"
        ),
        BilingualMcq(
            "cg26_q9", "Art & Culture RJ",
            "Which of the following folk deities is NOT counted among Rajasthan's 'Panch Pir'?",
            "निम्न में से कौन-से लोक देवता राजस्थान के 'पंच पीर' में शामिल नहीं हैं?",
            listOf("Ramdevji", "Gogaji", "Tejaji", "Pabuji"),
            2,
            "The Panch Pir are Ramdevji, Gogaji, Pabuji, Mehaji Mangaliya, and Hadbuji.",
            "पंच पीर: रामदेवजी, गोगाजी, पाबूजी, मेहाजी मांगलिया और हड़बूजी (तेजाजी नहीं)।"
        ),
        BilingualMcq(
            "cg26_q10", "Geography of Rajasthan",
            "Which is Rajasthan's only Particularly Vulnerable Tribal Group (PVTG)?",
            "राजस्थान की एकमात्र विशेष रूप से कमजोर जनजातीय समूह (PVTG) कौन-सी जनजाति है?",
            listOf("Bhil", "Garasia", "Sahariya", "Damor"),
            2,
            "Sahariya tribe (primarily in Shahbad & Kishanganj tehsils of Baran) is RJ's only PVTG.",
            "बारां जिले की सहरिया जनजाति राजस्थान की एकमात्र PVTG है।"
        ),
        BilingualMcq(
            "cg26_q11", "Polity",
            "Which Constitutional Amendment added the 11th Fundamental Duty under Article 51A?",
            "किस संविधान संशोधन द्वारा अनुच्छेद 51क में 11वाँ मूल कर्तव्य जोड़ा गया?",
            listOf("42nd Amendment 1976", "44th Amendment 1978", "86th Amendment 2002", "101st Amendment 2016"),
            2,
            "The 86th Amendment Act 2002 added Art 51A(k) regarding education for children aged 6–14.",
            "86वें संशोधन (2002) द्वारा 6–14 वर्ष के बच्चों की शिक्षा संबंधी 11वाँ कर्तव्य जोड़ा गया।"
        ),
        BilingualMcq(
            "cg26_q12", "Computer & Cyber",
            "What is the length of an IPv6 address?",
            "IPv6 पते की लंबाई कितनी होती है?",
            listOf("32 bits", "64 bits", "128 bits", "256 bits"),
            2,
            "IPv4 uses 32 bits, while IPv6 uses 128 bits written in hexadecimal groups.",
            "IPv4 32-बिट का और IPv6 128-बिट का होता है।"
        ),
        BilingualMcq(
            "cg26_q13", "Public Health",
            "Which hormone is suppressed by late-night blue light from smartphones, worsening sleep?",
            "रात्रि में मोबाइल की नीली रोशनी किस हार्मोन को दबाती है जिससे नींद प्रभावित होती है?",
            listOf("Insulin", "Melatonin", "Adrenaline", "Thyroxine"),
            1,
            "Blue light inhibits melatonin secretion from the pineal gland, disrupting circadian rhythm.",
            "नीली रोशनी पीनियल ग्रंथि से निकलने वाले मेलाटोनिन हार्मोन को दबाती है।"
        ),
        BilingualMcq(
            "cg26_q14", "Statistics",
            "If the Mean is 20 and the Median is 22, what is the empirical Mode?",
            "यदि माध्य 20 और माध्यिका 22 हो, तो आनुभाविक बहुलक (Mode) क्या होगा?",
            listOf("24", "26", "25", "28"),
            1,
            "Mode = 3(Median) − 2(Mean) = 3(22) − 2(20) = 66 − 40 = 26.",
            "बहुलक = 3(माध्यिका) − 2(माध्य) = 66 − 40 = 26।"
        ),
        BilingualMcq(
            "cg26_q15", "Science",
            "Which pair consists exclusively of water-soluble vitamins?",
            "निम्न में से कौन-सा युग्म केवल जल में घुलनशील विटामिनों का है?",
            listOf("Vitamin A & D", "Vitamin E & K", "Vitamin B & C", "Vitamin A & C"),
            2,
            "Vitamins B-complex and C are water-soluble; A, D, E, K are fat-soluble.",
            "विटामिन B और C जल में घुलनशील हैं; A, D, E, K वसा में घुलनशील।"
        )
    )
}
