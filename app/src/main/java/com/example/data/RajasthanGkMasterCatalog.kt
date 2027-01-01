package com.example.data

data class RajGkTopic(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val pointsEn: List<String>,
    val pointsHi: List<String>
)

data class RajGkUnit(
    val id: String,
    val unitNo: Int,
    val titleEn: String,
    val titleHi: String,
    val badge: String,
    val topics: List<RajGkTopic>,
    val quickTrap: String
)

object RajasthanGkMasterCatalog {

    const val TITLE_EN = "Rajasthan GK Master (Full Content)"
    const val TITLE_HI = "संपूर्ण राजस्थान सामान्य ज्ञान (EN + हिंदी)"

    val units: List<RajGkUnit> = listOf(
        RajGkUnit(
            id = "rgk_1", unitNo = 1,
            titleEn = "Rajasthan at a Glance, Symbols & Integration",
            titleHi = "राजस्थान एक नज़र में: प्रतीक चिह्न एवं एकीकरण",
            badge = "Foundation",
            topics = listOf(
                RajGkTopic(
                    "rgk_1_t1",
                    "Geographical Extent, Borders & State Symbols",
                    "भौगोलिक विस्तार, सीमाएँ एवं राज्य प्रतीक",
                    listOf(
                        "Area: 3,42,239 sq km (10.41% of India — Largest State since 1 Nov 2000).",
                        "Lat/Long: 23°3′N to 30°12′N | 69°30′E to 78°17′E (N–S: 826 km, E–W: 869 km).",
                        "International Border: 1,070 km with Pakistan (Redcliffe Line).",
                        "Symbols: Animal — Chinkara (wild) & Camel (domestic, 2014); Bird — Godawan; Tree — Khejri (1983); Flower — Rohida (1983); Dance — Ghoomar; Song — Kesariya Balam; Sport — Basketball (1948)."
                    ),
                    listOf(
                        "क्षेत्रफल: 3,42,239 वर्ग किमी (भारत का 10.41% — सबसे बड़ा राज्य)।",
                        "अक्षांश-देशांतर: 23°3′–30°12′ उत्तरी | 69°30′–78°17′ पूर्वी (उत्तर-दक्षिण 826 किमी, पूर्व-पश्चिम 869 किमी)।",
                        "अंतर्राष्ट्रीय सीमा: पाकिस्तान के साथ 1,070 किमी (रेडक्लिफ रेखा)।",
                        "प्रतीक: पशु—चिंकारा व ऊँट (2014), पक्षी—गोडावण, वृक्ष—खेजड़ी, पुष्प—रोहिड़ा, नृत्य—घूमर, गीत—केसरिया बालम, खेल—बास्केटबॉल।"
                    )
                ),
                RajGkTopic(
                    "rgk_1_t2",
                    "7 Stages of Integration of Rajasthan (1948–1956)",
                    "राजस्थान का एकीकरण (7 चरण: 1948–1956)",
                    listOf(
                        "Stage 1 (18 Mar 1948): Matsya Sangh (Alwar, Bharatpur, Dholpur, Karauli) — PM: Shobha Ram Kumawat.",
                        "Stage 2 (25 Mar 1948): East Rajasthan Union (9 states) — Capital Kota.",
                        "Stage 3 (18 Apr 1948): United Rajasthan (+Udaipur) — PM: Manikya Lal Verma.",
                        "Stage 4 (30 Mar 1949): Greater Rajasthan (+Jaipur, Jodhpur, Jaisalmer, Bikaner) — Rajasthan Day; Capital Jaipur.",
                        "Stage 5 (15 May 1949): United Greater (+Matsya on Shankar Dev Rao committee).",
                        "Stage 6 (26 Jan 1950): Rajasthan Sangh (+Sirohi except Abu-Delwara).",
                        "Stage 7 (1 Nov 1956): Present Rajasthan (+Ajmer-Merwara, Abu-Delwara, Sunel Tappa; Sironj to MP)."
                    ),
                    listOf(
                        "1. मत्स्य संघ (18 मार्च 1948) | 2. पूर्व राजस्थान (25 मार्च 1948) | 3. संयुक्त राजस्थान (+उदयपुर, 18 अप्रैल 1948)।",
                        "4. वृहद राजस्थान (30 मार्च 1949 — राजस्थान दिवस, जयपुर राजधानी)।",
                        "5. संयुक्त वृहद (15 मई 1949, +मत्स्य संघ) | 6. 26 जन. 1950 (+सिरोही)।",
                        "7. वर्तमान राजस्थान (1 नवंबर 1956: अजमेर-मेरवाड़ा, आबू-देलवाड़ा व सुनेल टप्पा शामिल; सिरोंज MP को दिया)।"
                    )
                )
            ),
            quickTrap = "State Day = 30 March (1949); Formation Day = 1 November (1956)."
        ),
        RajGkUnit(
            id = "rgk_2", unitNo = 2,
            titleEn = "Ancient Civilizations & Major Dynasties",
            titleHi = "प्राचीन सभ्यताएँ एवं प्रमुख राजवंश",
            badge = "History",
            topics = listOf(
                RajGkTopic(
                    "rgk_2_t1",
                    "Archaeological Sites of Rajasthan",
                    "प्रमुख पुरातात्विक स्थल",
                    listOf(
                        "Kalibangan (Hanumangarh, Ghaggar): Discovered by A. Ghosh (1952); ploughed field, 7 fire altars, wooden drainage, black bangles, earthquake evidence.",
                        "Ahar / Aghatpur (Udaipur, Bedach/Ayar): Tambavati Nagari (copper smelting), red-black pottery, joint families (large hearths).",
                        "Ganeshwar (Kantli river): 'Mother of Copper Civilizations' (~2800 BCE), 99% pure copper fish-hooks & arrowheads.",
                        "Balathal (Udaipur): 11-room fortified building, hand-woven cloth, oldest leprosy skeleton.",
                        "Bairath / Viratnagar: Mauryan Buddhist stupa, Ashoka's Bhabru Edict (found by Capt. Burt 1837), Bijak Dongri.",
                        "Bagor (Bhilwara, Kothari): Earliest evidence of animal domestication (Mesolithic)."
                    ),
                    listOf(
                        "कालीबंगा (हनुमानगढ़, घग्घर): अमलानंद घोष (1952); जुते खेत, 7 अग्निकुंड, लकड़ी की नालियाँ, काली चूड़ियाँ।",
                        "आहड़ (उदयपुर, आयड़/बेड़च): ताम्रवती नगरी, लाल-काले मृदभांड, सामूहिक चूल्हे।",
                        "गणेश्वर (कांतली नदी): ताम्रयुगीन सभ्यताओं की जननी (99% शुद्ध ताँबा)।",
                        "बालाथल (उदयपुर): 11 कमरों का दुर्गनुमा भवन। बैराठ (विराटनगर): बौद्ध स्तूप, भाब्रू शिलालेख (अशोक)।",
                        "बागोर (भीलवाड़ा, कोठारी नदी): पशुपालन के प्राचीनतम साक्ष्य।"
                    )
                ),
                RajGkTopic(
                    "rgk_2_t2",
                    "Mewar, Marwar, Amer, Chauhan & Bharatpur Dynasties",
                    "मेवाड़, मारवाड़, आमेर, चौहान एवं भरतपुर राजवंश",
                    listOf(
                        "Mewar (Guhil/Sisodia): Bappa Rawal, Rawal Ratan Singh (1303 Jauhar), Rana Kumbha (32 of 84 forts, Vijay Stambh, Sangeet Raj), Rana Sanga (Khatauli 1517, Gagron 1519, Khanwa 1527), Maharana Pratap (Haldighati 18 June 1576, Dewair 1582).",
                        "Marwar (Rathore): Rao Jodha (Jodhpur 1459), Maldeo (Giri-Sumel 1544), Rao Chandrasen ('Forgotten Hero'), Jaswant Singh, Durga Das Rathore.",
                        "Amer/Jaipur (Kachhwaha): Man Singh I (Akbar's Navratna), Mirza Raja Jai Singh, Sawai Jai Singh II (founded Jaipur 1727, Vidyadhar Bhattacharya, 5 observatories, Ashvamedha 1740).",
                        "Chauhan: Ajmer (Ajayraj 1113, Prithviraj III — Tarain 1191/1192), Ranthambore (Hammir Dev — 1301 Saka), Jalore (Kanhad Dev — 1311).",
                        "Bharatpur (Jats): Surajmal ('Plato of Jats'), Lohagarh Fort (never captured)."
                    ),
                    listOf(
                        "मेवाड़: बप्पा रावल, कुंभा (विजय स्तंभ, संगीत राज), सांगा (खानवा 1527), महाराणा प्रताप (हल्दीघाटी 1576, दिवेर 1582)।",
                        "मारवाड़: राव जोधा (जोधपुर 1459), मालदेव (गिरी-सुमेल 1544), राव चंद्रसेन, दुर्गादास राठौड़।",
                        "आमेर/जयपुर: मानसिंह I, सवाई जयसिंह II (जयपुर स्थापना 1727, 5 जंतर-मंतर)।",
                        "चौहान: पृथ्वीराज III (तराइन 1191/92), हम्मीर देव (रणथंभौर 1301), कान्हड़देव (जालौर 1311)। भरतपुर: महाराजा सूरजमल (जाटों का प्लेटो)।"
                    )
                )
            ),
            quickTrap = "Bhabru Edict of Ashoka was discovered at Bijak Dongri (Bairath) by Capt. Burt in 1837."
        ),
        RajGkUnit(
            id = "rgk_3", unitNo = 3,
            titleEn = "1857 Revolt, Peasant, Tribal & Praja Mandal Movements",
            titleHi = "1857 की क्रांति, किसान, जनजाति एवं प्रजामंडल आंदोलन",
            badge = "Freedom",
            topics = listOf(
                RajGkTopic(
                    "rgk_3_t1",
                    "1857 Revolt & Tribal/Peasant Movements",
                    "1857 क्रांति, किसान एवं जनजाति आंदोलन",
                    listOf(
                        "1857 Cantonments (6): Nasirabad (28 May 1857 — 15th Bengal NI), Neemuch (3 June), Erinpura (21 Aug — 'Chalo Delhi Maro Firangi'), Auwa (Thakur Kushal Singh — Bithoda 8 Sep & Chelawas 18 Sep 1857), Kota (15 Oct — Jaidayal & Mehrab Khan, Major Burton killed).",
                        "Bijolia Peasant Movement (1897–1941, 44 yrs, Bhilwara): Largest non-violent movement. Phases: Sadhu Sitaram Das → Vijay Singh Pathik (Uparmal Panch Board 1917) → Manikya Lal Verma & Jamnalal Bajaj.",
                        "Begun (Ramnarayan Chaudhary; Rupa & Kripa Ji martyrs), Bundi (Nainuram Sharma; Nanak Ji Bheel), Neemuchana (14 May 1925 — Gandhi called it 'Dairism Doubled').",
                        "Tribal: Bhagat Movement / Samp Sabha (Govind Guru, 1883; Mangarh Dham massacre 17 Nov 1913, Banswara), Eki/Bhomat (Motilal Tejawat, 1921)."
                    ),
                    listOf(
                        "1857 (6 छावनियाँ): नसीराबाद (28 मई), नीमच (3 जून), एरिनपुरा ('चलो दिल्ली मारो फिरंगी'), आउवा (ठा. कुशाल सिंह), कोटा (जयदयाल व मेहराब खाँ)।",
                        "बिजौलिया किसान आंदोलन (1897–1941): 44 वर्ष चला सबसे लंबा अहिंसक आंदोलन (विजय सिंह पथिक — ऊपरमाल पंच बोर्ड 1917)।",
                        "नीमूचना हत्याकांड (14 मई 1925) को गांधीजी ने 'दोहरा डायरवाद' कहा।",
                        "जनजाति: गोविंद गुरु (संप सभा 1883, मानगढ़ 17 नवंबर 1913), मोतीलाल तेजावत (एकी आंदोलन 1921)।"
                    )
                ),
                RajGkTopic(
                    "rgk_3_t2",
                    "Major Praja Mandals & Revolutionaries",
                    "प्रमुख प्रजामंडल एवं क्रांतिकारी",
                    listOf(
                        "Jaipur (1931, Kapoorchand Patni — re-est. 1936 Jamnalal Bajaj; Gentlemen's Agreement 1942), Bundi (1931), Marwar (1934, Jai Narayan Vyas), Bikaner (1936, Magharam Vaidya — founded outside RJ in Kolkata), Mewar (1938, Manikya Lal Verma), Kota (1939, Nainuram).",
                        "Revolutionaries: Kesari Singh Barhath ('Chetavani Ra Chungatya'), Pratap Singh Barhath, Jorawar Singh Barhath, Arjunlal Sethi (Vardhman Vidyalaya), Sagar Mal Gopa (Jaisalmer — 'Azadi Ke Diwane'), Kali Bai (Rastapal, Dungarpur)."
                    ),
                    listOf(
                        "प्रजामंडल: जयपुर (1931, कपूरचंद पाटनी), मारवाड़ (1934, जयनारायण व्यास), बीकानेर (1936, कलकत्ता में स्थापना), मेवाड़ (1938, माणिक्यलाल वर्मा)।",
                        "क्रांतिकारी: केसरी सिंह बारहठ ('चेतावनी रा चूंगट्या'), सागरमल गोपा ('आज़ादी के दीवाने'), कालीबाई (रास्तापाल, डूंगरपुर)।"
                    )
                )
            ),
            quickTrap = "Bikaner Praja Mandal (1936) was established in Kolkata; Sirohi in Mumbai (1939)."
        ),
        RajGkUnit(
            id = "rgk_4", unitNo = 4,
            titleEn = "Forts, Palaces, Stepwells & Architecture",
            titleHi = "किले, महल, बावड़ियाँ एवं स्थापत्य कला",
            badge = "Heritage",
            topics = listOf(
                RajGkTopic(
                    "rgk_4_t1",
                    "UNESCO Forts & Iconic Citadels",
                    "यूनेस्को पहाड़ी दुर्ग एवं प्रसिद्ध किले",
                    listOf(
                        "6 UNESCO Hill Forts (2013): Chittorgarh (3 Sakas, Vijay Stambh 9 storeys, Kirti Stambh), Kumbhalgarh (36 km Great Wall, Katargarh), Ranthambore (Trinetra Ganesh), Gagron (Jhalawar — Jaldurg), Amer (Jaipur — Sheesh Mahal), Jaisalmer (Sonar Quila — yellow sandstone, no mortar).",
                        "Mehrangarh (Jodhpur — Chidiyatunk hill, 'Peacock Fort'), Junagarh (Bikaner — 'Zameen Ka Zevar', Rai Singh), Lohagarh (Bharatpur), Nahargarh/Jaigarh (Jaipur — Jaivana cannon), Taragarh (Ajmer & Bundi)."
                    ),
                    listOf(
                        "6 यूनेस्को पहाड़ी दुर्ग (2013): चित्तौड़गढ़ (3 साके), कुंभलगढ़ (36 किमी दीवार), रणथंभौर, गागरोन (जल दुर्ग), आमेर, जैसलमेर (सोनार किला — बिना चूने का)।",
                        "अन्य किले: मेहरानगढ़ (जोधपुर), जूनागढ़ (बीकानेर), लोहागढ़ (भरतपुर), जयगढ़ (जयबाण तोप), तारागढ़ (अजमेर व बूंदी)।"
                    )
                ),
                RajGkTopic(
                    "rgk_4_t2",
                    "Palaces, Havelis & Stepwells (Bawdis)",
                    "महल, हवेलियाँ एवं बावड़ियाँ",
                    listOf(
                        "Hawa Mahal (Jaipur, 1799, Pratap Singh — 5 storeys, 953 jharokhas), City Palace (Jaipur & Udaipur), Jal Mahal, Umaid Bhawan Palace (Jodhpur).",
                        "Havelis: Patwon Ki Haveli, Salim Singh & Nathmal Ki Haveli (Jaisalmer); Shekhawati painted havelis (Nawalgarh, Mandawa).",
                        "Stepwells: Chand Baori (Abhaneri, Dausa — 3,500 steps, 13 storeys), Raniji Ki Baori (Bundi — 'City of Stepwells'), Toorji Ka Jhalra (Jodhpur)."
                    ),
                    listOf(
                        "हवामहल (जयपुर 1799, 5 मंजिला, 953 झरोखे), उम्मेद भवन (जोधपुर), पटवों की हवेली (जैसलमेर)।",
                        "बावड़ियाँ: चाँद बावड़ी (आभानेरी, दौसा), रानीजी की बावड़ी (बूंदी — बावड़ियों का शहर), तूरजी का झालरा (जोधपुर)।"
                    )
                )
            ),
            quickTrap = "Jantar Mantar (2010), 6 Hill Forts (2013), and Jaipur Walled City (2019) are UNESCO World Heritage sites."
        ),
        RajGkUnit(
            id = "rgk_5", unitNo = 5,
            titleEn = "Paintings, Handicrafts, Music & Literature",
            titleHi = "चित्रकला, हस्तशिल्प, लोक संगीत एवं राजस्थानी साहित्य",
            badge = "Art & Lit",
            topics = listOf(
                RajGkTopic(
                    "rgk_5_t1",
                    "Schools of Painting & Handicrafts",
                    "चित्रकला शैलियाँ एवं हस्तशिल्प",
                    listOf(
                        "Mewar (Chavand, oldest — Shravak Pratikraman Sutra Churni 1260), Marwar (Dhola-Maru), Kishangarh (Bani Thani by Nihalchand — 'Mona Lisa of India'), Bundi (birds/rain), Kota (hunting scenes, queens hunting), Jaipur (life-size portraits), Alwar (miniatures/border work).",
                        "Crafts: Blue Pottery (Jaipur, Kripal Singh Shekhawat), Thewa Art (Pratapgarh — gold on green glass), Ajrakh & Malir Print (Barmer), Usta Art (Bikaner — camel hide), Sanganeri/Bagru Print (Jaipur), Kota Doria, Molela Terracotta (Rajsamand), Phad Painting (Shahpura — Joshi family)."
                    ),
                    listOf(
                        "चित्रकला: मेवाड़ (सबसे प्राचीन), किशनगढ़ (बणी-ठणी — निहालचंद), कोटा (शिकार दृश्य), बूंदी (पशु-पक्षी)।",
                        "हस्तशिल्प: ब्लू पॉटरी (जयपुर — कृपाल सिंह शेखावत), थेवा कला (प्रतापगढ़), अजरख प्रिंट (बाड़मेर), उस्ता कला (बीकानेर), मोलेला टेराकोटा (राजसमंद), फड़ चित्रण (शाहपुरा)।"
                    )
                ),
                RajGkTopic(
                    "rgk_5_t2",
                    "Dialects, Literary Gems & Musical Instruments",
                    "क्षेत्रीय बोलियाँ, प्रमुख ग्रंथ एवं लोक वाद्ययंत्र",
                    listOf(
                        "Dialects: Marwari (Dingal literary), Dhundhari (Pingal), Mewari, Hadoti, Mewati, Malvi, Bagri (called 'Bheeli' by Grierson).",
                        "Classics: Prithviraj Raso (Chand Bardai), Veli Krisan Rukmani Ri (Prithviraj Rathore), Vansh Bhaskar & Veer Satsai (Suryamal Mishran), Kanhadade Prabandh (Padmanabh), Bata Ri Phulwari (Vijaydan Detha).",
                        "Instruments: Tat (String — Ravanahatha, Kamaycha, Sarangi), Sushir (Wind — Algoza [State], Shehnai, Morchang), Avanaddha (Percussion — Dhol, Nagara, Chang), Ghana (Metal — Manjira, Khartal)."
                    ),
                    listOf(
                        "बोलियाँ: मारवाड़ी (डिंगल), ढूंढ़ाड़ी (पिंगल), मेवाड़ी, हाड़ौती, वागड़ी। ग्रंथ: पृथ्वीराज रासो, वंश भास्कर, वीर सतसई, बातां री फुलवारी।",
                        "वाद्य: अलगोजा (राज्य वाद्य), रावणहत्था (तत्), कामायचा, मोरचंग, खड़ताल (घन), मंजीरा।"
                    )
                )
            ),
            quickTrap = "Bani Thani (Kishangarh) was painted by Nihalchand under Sawant Singh (Nagari Das)."
        ),
        RajGkUnit(
            id = "rgk_6", unitNo = 6,
            titleEn = "Fairs, Festivals, Folk Dances, Saints & Deities",
            titleHi = "मेले, त्योहार, लोक नृत्य, संत एवं लोक देवता",
            badge = "Culture",
            topics = listOf(
                RajGkTopic(
                    "rgk_6_t1",
                    "Major Fairs & Folk Dances",
                    "प्रमुख मेले एवं लोक नृत्य",
                    listOf(
                        "Fairs: Pushkar (Kartik Purnima, Ajmer), Baneshwar (Magh Purnima, Dungarpur — 'Tribal Kumbh'), Kolayat (Kapil Muni), Gogamedi (Hanumangarh), Karni Mata (Deshnoke — white rats 'Kaba'), Teej (Shravan Shukla Tritiya, Jaipur), Gangaur (Chaitra Shukla Tritiya).",
                        "Dances: Ghoomar (State), Kalbelia (UNESCO 2010 — Gulabo Sapera), Terah Taali (Kamad women, 13 manjira), Bhavai (pot-balancing), Gair/Gavari (Bhil), Kachhi Ghodi (Shekhawati), Agni Dance (Jasnathi, Bikaner), Bam Dance (Bharatpur/Alwar)."
                    ),
                    listOf(
                        "मेले: पुष्कर (कार्तिक पूर्णिमा), बेणेश्वर (माघ पूर्णिमा, आदिवासियों का कुंभ), करणी माता (देशनोक — काबा), तीज, गणगौर।",
                        "नृत्य: घूमर, कालबेलिया (यूनेस्को 2010 — गुलाबो सपेरा), तेरहताली (कामड़), भवाई, अग्नि नृत्य (जसनाथी), कच्छी घोड़ी (शेखावाटी)।"
                    )
                ),
                RajGkTopic(
                    "rgk_6_t2",
                    "Panch Pir, Tejaji & Bhakti Saints",
                    "पंच पीर, तेजाजी एवं प्रमुख संत",
                    listOf(
                        "Panch Pir (5): Ramdevji (Ramdevra, Runicha — Kamadiya sect), Gogaji (Gogamedi/Dadrewa — snake deity), Pabuji (Kolu — camel deity, Phad), Mehaji Mangaliya, Hadbuji.",
                        "Tejaji (Kharnal, Nagaur; Parbatsar fair), Devnarayanji (Asind, longest Phad), Mallinathji (Tilwara).",
                        "Saints: Jambhoji (29 rules — Bishnoi, Mukam), Jasnathji (36 rules — Katariyasar), Dadu Dayal ('Kabir of RJ', Naraina), Meera Bai (Merta), Peepa Ji, Charandas Ji."
                    ),
                    listOf(
                        "पंच पीर: रामदेवजी (रामदेवरा), गोगाजी, पाबूजी (ऊँटों के देवता), मेहाजी, हड़बूजी। तेजाजी (खरनाल, नागौर)। देवनारायणजी (सबसे लंबी फड़)।",
                        "संत: जाम्भोजी (29 नियम — बिश्नोई), जसनाथजी (36 नियम), दादू दयाल (राजस्थान के कबीर), मीराबाई।"
                    )
                )
            ),
            quickTrap = "Longest Phad = Devnarayanji; Most popular Phad = Pabuji; Earliest-known folk deity fair = Mallinathji (Tilwara)."
        ),
        RajGkUnit(
            id = "rgk_7", unitNo = 7,
            titleEn = "Physiography, Climate, Rivers, Lakes & Water Conservation",
            titleHi = "भौतिक प्रदेश, जलवायु, नदियाँ, झीलें एवं जल संरक्षण",
            badge = "Geography",
            topics = listOf(
                RajGkTopic(
                    "rgk_7_t1",
                    "4 Physiographic Regions & Köppen Climate",
                    "4 भौतिक प्रदेश एवं कोपेन जलवायु वर्गीकरण",
                    listOf(
                        "Western Sandy Plains (61.11% area, 40% pop): Thar Desert, Barkhans, Luni basin, Ghaggar plain, Lathi series (Sevan grass).",
                        "Aravalli Range (9% area, 10% pop): Oldest fold mountain; 550 km in RJ; Guru Shikhar (1722 m, Sirohi), Ser (1597 m), Delwara (1442 m).",
                        "Eastern Plains (23% area, 39% pop): Banas, Chambal & Mahi plains — highest population density.",
                        "Hadoti Plateau (6.89% area, 11% pop): Black volcanic basaltic soil (Mukundra/Bundi hills). Köppen: BWhw (Jaisalmer), BShw (Semi-arid), Cwg (Eastern), Aw (South)."
                    ),
                    listOf(
                        "मरुस्थल (61.11%), अरावली (9%, गुरुशिखर 1722 मी, सेर 1597 मी), पूर्वी मैदान (23%, सर्वाधिक जनसंख्या घनत्व), हाड़ौती पठार (6.89%, काली मिट्टी)।",
                        "कोपेन: BWhw (शुष्क मरुस्थल), BShw (अर्द्धशुष्क), Cwg (मैदान), Aw (दक्षिणी राजस्थान)।"
                    )
                ),
                RajGkTopic(
                    "rgk_7_t2",
                    "Drainage, Lakes & Traditional Water Harvesting",
                    "अपवाह तंत्र, झीलें एवं परंपरागत जल संरक्षण",
                    listOf(
                        "Inland (60%): Ghaggar (dead river), Kantli, Sabi, Kakani. Arabian Sea: Luni (sweet till Balotra, then saline), Mahi (crosses Tropic of Cancer twice), Sabarmati. Bay of Bengal: Chambal (perennial, ravines/beehad, 4 dams), Banas ('Hope of Forest'), Banganga.",
                        "Saline Lakes: Sambhar (largest, ~8.7% India salt), Pachpadra (98% NaCl), Didwana, Lunkaransar. Freshwater: Jaisamand (Dhebar — largest artificial), Rajsamand, Pichola, Fateh Sagar, Pushkar, Nakki (Mount Abu).",
                        "Traditional Water Harvesting: Khadin (Jaisalmer — Paliwal Brahmins), Johad (Shekhawati), Tanka/Kund, Bawdi, Nadi, Jhalra, Beri."
                    ),
                    listOf(
                        "आंतरिक (60%): घग्घर, कांतली। अरब सागर: लूनी, माही (कर्क रेखा को 2 बार काटती)। बंगाल की खाड़ी: चंबल (बारहमासी), बनास ('वन की आशा')।",
                        "खारे पानी की झीलें: सांभर, पचपदरा (98% NaCl), डीडवाना। मीठी झीलें: जयसमंद, पिछोला, राजसमंद, पुष्कर, नक्की।",
                        "जल संरक्षण: खड़ीन (जैसलमेर), जोहड़ (शेखावाटी), टाँका, बावड़ी, नाड़ी, झालरा।"
                    )
                )
            ),
            quickTrap = "Luni river water turns saline downstream of Balotra; Mahi crosses Tropic of Cancer twice."
        ),
        RajGkUnit(
            id = "rgk_8", unitNo = 8,
            titleEn = "Soils, Wildlife, Minerals & Energy Resources",
            titleHi = "मृदा, वन्यजीव, खनिज एवं ऊर्जा संसाधन",
            badge = "Resources",
            topics = listOf(
                RajGkTopic(
                    "rgk_8_t1",
                    "Soils, Tiger Reserves & Conservation Sites",
                    "मृदा प्रकार, बाघ अभयारण्य एवं रामसर स्थल",
                    listOf(
                        "Soils: Aridisols/Entisols (West), Inceptisols (Aravalli/Udaipur), Alfisols (Eastern alluvial), Vertisols (Hadoti black cotton soil).",
                        "Tiger Reserves (5): Ranthambore (Sawai Madhopur, 1973), Sariska (Alwar, 1978), Mukundra Hills (Kota, 2013), Ramgarh Vishdhari (Bundi, 2022), Dholpur-Karauli (2023).",
                        "National Parks (3): Ranthambore, Keoladeo Ghana (Bharatpur — UNESCO & Ramsar), Mukundra Hills. Ramsar Sites: Keoladeo & Sambhar Lake. Kumbhalgarh, Desert NP (Godawan), Tal Chhapar (Blackbuck), Sita Mata (Flying Squirrel)."
                    ),
                    listOf(
                        "मृदा: एरिडीसोल्स (मरुस्थलीय), वर्टीसोल्स (हाड़ौती काली), अल्फीसोल्स (पूर्वी जलोढ़)।",
                        "5 बाघ अभयारण्य: रणथंभौर, सरिस्का, मुकुंदरा हिल्स, रामगढ़ विषधारी, धौलपुर-करौली।",
                        "राष्ट्रीय उद्यान (3): रणथंभौर, केवलादेव (यूनेस्को व रामसर), मुकुंदरा। ताल छापर (काले हिरण), सीता माता (उड़न गिलहरी)।"
                    )
                ),
                RajGkTopic(
                    "rgk_8_t2",
                    "Minerals ('Museum of Minerals') & Power Projects",
                    "खनिज एवं ऊर्जा संसाधन (सौर/पवन/परमाणु)",
                    listOf(
                        "Monopoly/Major Minerals: Lead-Zinc (Zawar, Rampura Agucha, Rajpura Dariba), Silver, Wollastonite, Jasper, Gypsum (Jamsar), Rock Phosphate (Jhamarkotra — Udaipur), Copper (Khetri-Singhana), Tungsten (Degana — Nagaur), Marble (Makrana — white), Petroleum (Barmer — Mangala, Bhagyam, Aishwarya).",
                        "Energy: Bhadla Solar Park (Phalodi — among world's largest), Wind Energy (Amarkul/Jaisalmer, Devgarh), Rawatbhata Atomic Power Plant (Chittorgarh, Canada-assisted), Suratgarh & Chhabra Thermal."
                    ),
                    listOf(
                        "खनिज: सीसा-जस्ता (जावर, रामपुरा आगुचा), रॉक फॉस्फेट (झामरकोटड़ा), ताँबा (खेतड़ी), टंगस्टन (डेगाना), संगमरमर (मकराना), तेल (बाड़मेर — मंगला, भाग्यम, ऐश्वर्या)।",
                        "ऊर्जा: भड़ला सोलर पार्क, पवन ऊर्जा (जैसलमेर), रावतभाटा परमाणु संयंत्र (चित्तौड़गढ़), सूरतगढ़ तापीय।"
                    )
                )
            ),
            quickTrap = "Jhamarkotra (Udaipur) = Rock Phosphate; Degana (Nagaur) = Tungsten; Zawar = Lead-Zinc-Silver."
        ),
        RajGkUnit(
            id = "rgk_9", unitNo = 9,
            titleEn = "Polity, Economy, Irrigation, Tribes & Census 2011",
            titleHi = "राजव्यवस्था, अर्थव्यवस्था, सिंचाई, जनजातियाँ एवं जनगणना 2011",
            badge = "Polity/Eco",
            topics = listOf(
                RajGkTopic(
                    "rgk_9_t1",
                    "State Polity & Panchayati Raj Milestones",
                    "राज्य राजव्यवस्था एवं पंचायती राज",
                    listOf(
                        "Rajasthan Assembly: 200 seats (SC 34, ST 25). Lok Sabha: 25, Rajya Sabha: 10.",
                        "First Governor: Gurmukh Nihal Singh; First CM: Heeralal Shastri (nominated), Tika Ram Paliwal (first elected).",
                        "Rajasthan High Court: Est. 29 Aug 1949; Principal Seat Jodhpur, Bench Jaipur.",
                        "Panchayati Raj: First inaugurated in India at Bagdari village, Nagaur on 2 Oct 1959 by PM Nehru. RPSC HQ: Ajmer (1949). Lokayukta Act: 1973."
                    ),
                    listOf(
                        "विधानसभा: 200 सीटें (SC 34, ST 25) | लोकसभा: 25 | राज्यसभा: 10।",
                        "प्रथम राज्यपाल: गुरुमुख निहाल सिंह | प्रथम निर्वाचित CM: टीकाराम पालीवाल।",
                        "उच्च न्यायालय: मुख्य पीठ जोधपुर, खंडपीठ जयपुर। RPSC मुख्यालय: अजमेर।",
                        "पंचायती राज: भारत में सर्वप्रथम 2 अक्टूबर 1959 को नागौर (बगदरी) से शुरू।"
                    )
                ),
                RajGkTopic(
                    "rgk_9_t2",
                    "Tribes, Irrigation & Census 2011 Full Snapshot",
                    "जनजातियाँ, सिंचाई परियोजनाएँ एवं जनगणना 2011",
                    listOf(
                        "Census 2011: Pop 6.85 cr | Density 200/km² (Highest Jaipur 595, Lowest Jaisalmer 17) | Growth 21.3% (Barmer highest) | Literacy 66.1% (M 79.2%, F 52.1%; Kota max 76.6%, Jalore min 54.9%) | Sex Ratio 928 (Dungarpur 994 max, Dholpur 846 min) | Child Sex Ratio 888.",
                        "Tribes: Meena (largest — Jaipur/Dausa/Sawai Madhopur), Bhil (oldest — Banswara/Dungarpur/Udaipur), Garasia (Sirohi/Pali), Sahariya (ONLY PVTG — Baran), Damor (Dungarpur), Kathodi (Udaipur).",
                        "Irrigation: IGNP (Indira Gandhi Canal — 649 km, Harike Barrage), Chambal Valley (50:50 RJ:MP), Mahi Bajaj Sagar (45:55 RJ:GJ), Bisalpur (Tonk)."
                    ),
                    listOf(
                        "जनगणना 2011: जनसंख्या 6.85 करोड़ | घनत्व 200 (जयपुर 595, जैसलमेर 17) | साक्षरता 66.1% (कोटा सर्वाधिक, जालौर न्यूनतम) | लिंगानुपात 928 (डूंगरपुर 994, धौलपुर 846)।",
                        "जनजातियाँ: मीणा (सर्वाधिक), भील (प्राचीनतम), गरासिया (सिरोही), सहरिया (एकमात्र PVTG — बारां)।",
                        "सिंचाई: IGNP (हरिके बैराज), चंबल (50:50), माही बजाज सागर (45:55), बीसलपुर (टोंक)।"
                    )
                )
            ),
            quickTrap = "Dungarpur has highest Sex Ratio (994) & Dholpur lowest (846); Jaisalmer lowest density (17/km²)."
        ),
        RajGkUnit(
            id = "rgk_10", unitNo = 10,
            titleEn = "Institutions, Schemes & High-Yield Rajasthan Facts",
            titleHi = "प्रमुख संस्थान, योजनाएँ एवं अति-महत्वपूर्ण तथ्य",
            badge = "Quick Revision",
            topics = listOf(
                RajGkTopic(
                    "rgk_10_t1",
                    "Premier Institutions & Industrial Bodies in Rajasthan",
                    "राजस्थान के प्रमुख अनुसंधान एवं औद्योगिक संस्थान",
                    listOf(
                        "CAZRI (Central Arid Zone Research Institute) — Jodhpur (1959).",
                        "AFRI (Arid Forest Research Institute) — Jodhpur.",
                        "NRC on Camel — Jorbeer, Bikaner | CSWRI (Sheep & Wool) — Avikanagar, Tonk.",
                        "NRC on Seed Spices — Tabiji, Ajmer | Directorate of Rapeseed-Mustard — Sewar, Bharatpur.",
                        "RIICO (industrial parks), RFC (finance, 1955), RAJSICO (handicrafts/small ind., 1961), RUDA (rural non-farm)."
                    ),
                    listOf(
                        "काज़री (CAZRI) व आफरी (AFRI): जोधपुर | राष्ट्रीय ऊँट अनुसंधान: बीकानेर | अविकानगर (भेड़-ऊन): टोंक।",
                        "बीजीय मसाला अनुसंधान: तबीजी (अजमेर) | सरसों अनुसंधान निदेशालय: सेवर (भरतपुर)।",
                        "औद्योगिक निकाय: RIICO, RFC (1955), राजसीको (1961), रूडा (RUDA)।"
                    )
                ),
                RajGkTopic(
                    "rgk_10_t2",
                    "Key Rajasthan Acts, Schemes & Tourism Circuits",
                    "प्रमुख अधिनियम, योजनाएँ एवं पर्यटन सर्किट",
                    listOf(
                        "Rajasthan Public Examination (Prevention of Unfair Means) Act 2022: non-bailable, property attachment, debarment.",
                        "Tourism Slogan: 'Padharo Mhare Desh' | Palace on Wheels luxury train.",
                        "Helplines: RajSampark 181 | Cybercrime 1930 | Tele-MANAS 14416 | De-addiction 14446.",
                        "Employment: MGNREGA + state top-up days & VB-G RAM G (2026 CET syllabus focus)."
                    ),
                    listOf(
                        "परीक्षा नकल रोधी अधिनियम 2022: गैर-जमानती अपराध व संपत्ति जब्ती।",
                        "पर्यटन वाक्य: 'पधारो म्हारे देश' | पैलेस ऑन व्हील्स रेलगाड़ी।",
                        "हेल्पलाइन: राजसंपर्क 181 | साइबर क्राइम 1930 | टेली-मानस 14416 | नशामुक्ति 14446।"
                    )
                )
            ),
            quickTrap = "Mustard research = Sewar (Bharatpur); Seed Spices = Tabiji (Ajmer); Sheep & Wool = Avikanagar (Tonk)."
        )
    )

    val practiceMcqs: List<BilingualMcq> = listOf(
        BilingualMcq("rgkq1", "Symbols", "In which year was Camel declared the domestic State Animal of Rajasthan?", "ऊँट को राजस्थान का राज्य पशु (घरेलू श्रेणी) किस वर्ष घोषित किया गया?", listOf("1983", "2008", "2014", "2019"), 2, "Camel was declared the State Animal (domestic) in 2014; Chinkara is wild category.", "2014 में ऊँट को घरेलू श्रेणी में राज्य पशु घोषित किया गया।"),
        BilingualMcq("rgkq2", "Civilizations", "Which site is called the 'Mother of Copper Age Civilizations' in Rajasthan?", "राजस्थान में किस स्थल को 'ताम्रयुगीन सभ्यताओं की जननी' कहा जाता है?", listOf("Kalibangan", "Ahar", "Ganeshwar", "Bairath"), 2, "Ganeshwar on the Kantli river yielded 99% pure copper artefacts.", "कांतली नदी तट स्थित गणेश्वर को ताम्र सभ्यताओं की जननी कहते हैं।"),
        BilingualMcq("rgkq3", "History", "Which battle fought in June 1576 saw Maharana Pratap face Mughal forces led by Man Singh I?", "जून 1576 में महाराणा प्रताप और मानसिंह I के बीच कौन-सा प्रसिद्ध युद्ध हुआ?", listOf("Battle of Khanwa", "Battle of Haldighati", "Battle of Giri-Sumel", "Battle of Dewair"), 1, "Battle of Haldighati was fought on 18 June 1576 in Rajsamand district.", "हल्दीघाटी का युद्ध 18 जून 1576 को लड़ा गया।"),
        BilingualMcq("rgkq4", "1857 Revolt", "Where did the 1857 Revolt first break out in Rajasthan on 28 May 1857?", "राजस्थान में 28 मई 1857 को क्रांति की शुरुआत सर्वप्रथम कहाँ से हुई?", listOf("Neemuch", "Nasirabad", "Erinpura", "Kota"), 1, "15th Bengal Native Infantry mutinied at Nasirabad (Ajmer) on 28 May 1857.", "नसीराबाद छावनी (अजमेर) से 28 मई 1857 को शुरुआत हुई।"),
        BilingualMcq("rgkq5", "Forts", "Which Rajasthan fort is famously known as 'Sonar Quila' built of yellow sandstone without mortar?", "पीले बलुआ पत्थर से बिना चूने के बना कौन-सा किला 'सोनार किला' कहलाता है?", listOf("Amer Fort", "Jaisalmer Fort", "Mehrangarh Fort", "Gagron Fort"), 1, "Jaisalmer Fort (Trikuta hill) glows golden in sunlight.", "जैसलमेर दुर्ग (त्रिकूट पहाड़ी) को सोनार किला कहा जाता है।"),
        BilingualMcq("rgkq6", "Paintings", "Who painted the iconic 'Bani Thani' of the Kishangarh school?", "किशनगढ़ शैली की प्रसिद्ध चित्रकला 'बणी-ठणी' किसने बनाई थी?", listOf("Sahibdin", "Nihalchand", "Dalchand", "Kamala"), 1, "Nihalchand painted Bani Thani under ruler Sawant Singh (Nagari Das).", "निहालचंद ने सावंत सिंह (नागरीदास) के काल में बणी-ठणी चित्रित किया।"),
        BilingualMcq("rgkq7", "Stepwells", "Where is the world-famous 'Chand Baori' stepwell located?", "विश्व प्रसिद्ध 'चाँद बावड़ी' कहाँ स्थित है?", listOf("Bundi", "Abhaneri (Dausa)", "Jodhpur", "Alwar"), 1, "Located in Abhaneri (Dausa), built by King Chanda of Nikumbha dynasty.", "चाँद बावड़ी आभानेरी (दौसा) में स्थित है।"),
        BilingualMcq("rgkq8", "Culture", "Which Rajasthani folk dance was inscribed on UNESCO's Intangible Cultural Heritage list in 2010?", "2010 में किस राजस्थानी नृत्य को यूनेस्को अमूर्त सांस्कृतिक विरासत सूची में शामिल किया गया?", listOf("Ghoomar", "Kalbelia", "Bhavai", "Terah Taali"), 1, "Kalbelia folk songs & dances were inscribed by UNESCO in 2010.", "कालबेलिया नृत्य को 2010 में यूनेस्को सूची में शामिल किया गया।"),
        BilingualMcq("rgkq9", "Geography", "Which is the highest peak of the Aravalli Range in Rajasthan?", "राजस्थान में अरावली पर्वतमाला की सबसे ऊँची चोटी कौन-सी है?", listOf("Ser", "Guru Shikhar (1722 m)", "Jarga", "Achalgarh"), 1, "Guru Shikhar in Mount Abu (Sirohi) stands at 1,722 metres.", "गुरुशिखर (सिरोही) की ऊँचाई 1,722 मीटर है।"),
        BilingualMcq("rgkq10", "Rivers", "Which river of Rajasthan turns saline after passing Balotra?", "राजस्थान की कौन-सी नदी बालोतरा के बाद खारी हो जाती है?", listOf("Banas", "Luni", "Chambal", "Mahi"), 1, "Luni originates at Nag Pahar (Ajmer) and turns saline past Balotra.", "लूनी नदी बालोतरा के आगे लवणीय हो जाती है।"),
        BilingualMcq("rgkq11", "Minerals", "Jhamarkotra mines in Udaipur are famous across India for which mineral?", "उदयपुर की झामरकोटड़ा खानें किस खनिज के लिए प्रसिद्ध हैं?", listOf("Tungsten", "Rock Phosphate", "Copper", "Gypsum"), 1, "Jhamarkotra is India's largest Rock Phosphate mine.", "झामरकोटड़ा रॉक फॉस्फेट हेतु प्रसिद्ध है।"),
        BilingualMcq("rgkq12", "Polity", "From which district was Panchayati Raj first launched in India on 2 October 1959?", "2 अक्टूबर 1959 को भारत में सर्वप्रथम पंचायती राज का शुभारंभ किस जिले से हुआ?", listOf("Ajmer", "Nagaur (Bagdari)", "Jaipur", "Alwar"), 1, "PM Nehru inaugurated Panchayati Raj at Bagdari village in Nagaur.", "नागौर जिले के बगदरी गाँव से शुरुआत हुई।"),
        BilingualMcq("rgkq13", "Census 2011", "Which district recorded the highest sex ratio in Rajasthan in Census 2011?", "जनगणना 2011 के अनुसार राजस्थान में सर्वाधिक लिंगानुपात किस जिले का था?", listOf("Rajsamand", "Dungarpur (994)", "Pali", "Banswara"), 1, "Dungarpur topped with 994; Dholpur was lowest at 846.", "डूंगरपुर सर्वाधिक (994) और धौलपुर न्यूनतम (846) था।"),
        BilingualMcq("rgkq14", "Institutions", "Where is the Directorate of Rapeseed-Mustard Research (DRMR) located?", "सरसों अनुसंधान निदेशालय (DRMR) राजस्थान में कहाँ स्थित है?", listOf("Tabiji, Ajmer", "Sewar, Bharatpur", "Avikanagar, Tonk", "Jodhpur"), 1, "Sewar (Bharatpur) hosts DRMR; Tabiji (Ajmer) hosts Seed Spices.", "सेवर (भरतपुर) में सरसों अनुसंधान निदेशालय स्थित है।"),
        BilingualMcq("rgkq15", "Wildlife", "Which sanctuary is famous as the natural habitat of Flying Squirrels (उड़न गिलहरी)?", "उड़न गिलहरी के लिए राजस्थान का कौन-सा अभयारण्य प्रसिद्ध है?", listOf("Tal Chhapar", "Sita Mata Sanctuary", "Sariska", "Keoladeo"), 1, "Sita Mata Wildlife Sanctuary (Pratapgarh) is known for flying squirrels.", "सीता माता अभयारण्य (प्रतापगढ़) उड़न गिलहरी हेतु प्रसिद्ध है।")
    )
}
