package com.example.data

data class IndiaStaticTopic(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val pointsEn: List<String>,
    val pointsHi: List<String>
)

data class IndiaStaticUnit(
    val id: String,
    val unitNo: Int,
    val badge: String,
    val titleEn: String,
    val titleHi: String,
    val topics: List<IndiaStaticTopic>,
    val examTip: String
)

object IndiaStaticGkCatalog {

    val units: List<IndiaStaticUnit> = listOf(
        IndiaStaticUnit(
            id = "isg_1", unitNo = 1, badge = "Geography",
            titleEn = "India at a Glance, Borders & Extremes",
            titleHi = "भारत एक नज़र में: सीमाएँ एवं अंतिम बिंदु",
            topics = listOf(
                IndiaStaticTopic(
                    "isg_1_t1", "Size, Latitude, Longitude & Tropic of Cancer", "आकार, अक्षांश-देशांतर एवं कर्क रेखा",
                    listOf(
                        "Area: 32,87,263 sq km (7th largest country; 2.4% of world land).",
                        "Extent: 8°4′N–37°6′N (3,214 km N–S) | 68°7′E–97°25′E (2,933 km E–W); IST: 82°30′E (Mirzapur/Prayagraj, GMT+5:30).",
                        "Tropic of Cancer (23°30′N) passes through 8 states: Gujarat, Rajasthan, MP, Chhattisgarh, Jharkhand, West Bengal, Tripura, Mizoram.",
                        "Longest land border: Bangladesh (4,096.7 km); Shortest: Afghanistan (106 km). Coastline: 7,516.6 km (Gujarat longest)."
                    ),
                    listOf(
                        "क्षेत्रफल: 32,87,263 वर्ग किमी (विश्व का 7वाँ बड़ा देश; 2.4% भू-भाग)।",
                        "विस्तार: 8°4′–37°6′ उ. (3,214 किमी) | 68°7′–97°25′ पू. (2,933 किमी); मानक समय: 82°30′ पू. (GMT+5:30)।",
                        "कर्क रेखा 8 राज्यों से गुजरती है: गुजरात, राजस्थान, म.प्र., छत्तीसगढ़, झारखंड, प. बंगाल, त्रिपुरा, मिज़ोरम।",
                        "सर्वाधिक स्थलीय सीमा: बांग्लादेश (4,096.7 किमी); न्यूनतम: अफगानिस्तान (106 किमी)। तटीय रेखा: 7,516.6 किमी (गुजरात सर्वाधिक)।"
                    )
                ),
                IndiaStaticTopic(
                    "isg_1_t2", "Mountain Peaks, Passes & Extreme Points", "प्रमुख चोटियाँ, दर्रे एवं अंतिम बिंदु",
                    listOf(
                        "Extremes: North — Indira Col (Ladakh); South mainland — Kanyakumari; Southernmost — Indira Point (Nicobar); East — Kibithu; West — Guhar Moti.",
                        "Highest Peaks: K2 (8,611 m, PoK), Kangchenjunga (8,586 m, Sikkim), Nanda Devi (7,816 m, Uttarakhand), Anamudi (2,695 m, South India).",
                        "Key Passes: Zoji La (Ladakh), Rohtang & Shipki La (HP), Nathu La & Jelep La (Sikkim), Bomdi La (Arunachal), Palghat/Bhorghat (Western Ghats)."
                    ),
                    listOf(
                        "अंतिम बिंदु: उत्तर—इंदिरा कॉल, दक्षिण (मुख्य भूमि)—कन्याकुमारी, दक्षिणतम—इंदिरा पॉइंट, पूर्व—किबिथू, पश्चिम—गुहार मोती।",
                        "प्रमुख चोटियाँ: K2 (8,611 मी.), कंचनजंगा (8,586 मी., सिक्किम), नंदा देवी (7,816 मी.), अनाईमुडी (2,695 मी., दक्षिण भारत)।",
                        "प्रमुख दर्रे: जोजी ला (लद्दाख), रोहतांग व शिपकी ला (हिमाचल), नाथू ला (सिक्किम), बोमडी ला (अरुणाचल), पालघाट (पश्चिमी घाट)।"
                    )
                )
            ),
            examTip = "Boundary Lines: Radcliffe (India–Pak/BD), McMahon (India–China), Durand (Pak–Afg)."
        ),
        IndiaStaticUnit(
            id = "isg_2", unitNo = 2, badge = "Rivers & Dams",
            titleEn = "Major Rivers, Dams, Lakes & Waterfalls",
            titleHi = "भारत की प्रमुख नदियाँ, बाँध, झीलें एवं जलप्रपात",
            topics = listOf(
                IndiaStaticTopic(
                    "isg_2_t1", "Himalayan & Peninsular Rivers", "हिमालयी एवं प्रायद्वीपीय नदियाँ",
                    listOf(
                        "Ganga (2,525 km): Origin Gangotri (Bhagirathi) + Alaknanda meet at Devprayag; largest tributary Yamuna.",
                        "Brahmaputra: Tsangpo (Tibet) → Dihang (Arunachal) → Jamuna (Bangladesh); Majuli (Assam) = world's largest river island.",
                        "West-flowing Peninsular (Estuary): Narmada (Amarkantak), Tapi (Betul), Mahi (cuts Tropic of Cancer twice), Sabarmati.",
                        "East-flowing (Delta): Godavari (Dakshin Ganga, longest peninsular), Krishna, Kaveri, Mahanadi."
                    ),
                    listOf(
                        "गंगा (2,525 किमी): भागीरथी व अलकनंदा देवप्रयाग में मिलकर गंगा बनाती हैं; सबसे बड़ी सहायक यमुना।",
                        "ब्रह्मपुत्र: सांगपो (तिब्बत) → दिहांग → जमुना; माजुली (असम) विश्व का सबसे बड़ा नदी द्वीप।",
                        "पश्चिम वाहिनी: नर्मदा, तापी, माही (कर्क रेखा को दो बार काटती है), साबरमती।",
                        "पूर्व वाहिनी: गोदावरी (दक्षिण गंगा), कृष्णा, कावेरी, महानदी।"
                    )
                ),
                IndiaStaticTopic(
                    "isg_2_t2", "Major Dams, Lakes & Waterfalls", "प्रमुख बाँध, झीलें एवं जलप्रपात",
                    listOf(
                        "Tehri Dam (Bhagirathi, UK) = Highest dam (260.5 m); Hirakud (Mahanadi, Odisha) = Longest earthen dam; Bhakra Nangal (Sutlej).",
                        "Lakes: Wular (J&K, largest freshwater), Chilika (Odisha, largest brackish lagoon), Loktak (Manipur, floating Keibul Lamjao NP), Lonar (Maharashtra, crater).",
                        "Waterfalls: Kunchikal (Varahi, Karnataka — highest), Jog/Gersoppa (Sharavati), Dhuandhar (Narmada), Shivanasamudra (Kaveri)."
                    ),
                    listOf(
                        "टिहरी (भागीरथी, उत्तराखंड) = सबसे ऊँचा बाँध; हीराकुड (महानदी, ओडिशा) = सबसे लंबा बाँध; भाखड़ा नांगल (सतलुज)।",
                        "झीलें: वुलर (मीठे पानी की सबसे बड़ी), चिल्का (खारे पानी का लैगून), लोकटक (मणिपुर — तैरता उद्यान), लोनार (क्रेटर झील)।",
                        "जलप्रपात: कुंचिकल (कर्नाटक — सबसे ऊँचा), जोग/गरसोप्पा (शरावती), धुआँधार (नर्मदा), शिवसमुद्रम (कावेरी)।"
                    )
                )
            ),
            examTip = "Mahi River is the ONLY Indian river crossing the Tropic of Cancer twice."
        ),
        IndiaStaticUnit(
            id = "isg_3", unitNo = 3, badge = "Ecology",
            titleEn = "National Parks, Biosphere Reserves & Ramsar Sites",
            titleHi = "राष्ट्रीय उद्यान, बायोस्फीयर रिजर्व एवं रामसर स्थल",
            topics = listOf(
                IndiaStaticTopic(
                    "isg_3_t1", "Famous National Parks & Tiger Reserves", "प्रसिद्ध राष्ट्रीय उद्यान एवं बाघ अभयारण्य",
                    listOf(
                        "Jim Corbett (Uttarakhand, 1936 — Hailey NP): India's 1st National Park & 1st Project Tiger (1973) reserve.",
                        "Kaziranga & Manas (Assam — One-horned Rhino), Gir (Gujarat — only Asiatic Lions), Sundarbans (WB — Royal Bengal Tiger).",
                        "Hemis (Ladakh — largest NP, Snow Leopard), South Button (Andaman — smallest NP), Dachigam (J&K — Hangul).",
                        "Periyar & Silent Valley (Kerala), Kanha & Bandhavgarh & Kuno (MP — Cheetah), Keoladeo & Ranthambore (Rajasthan)."
                    ),
                    listOf(
                        "जिम कॉर्बेट (उत्तराखंड, 1936) — भारत का प्रथम राष्ट्रीय उद्यान व प्रथम टाइगर प्रोजेक्ट (1973)।",
                        "काजीरंगा/मानस (असम—एक सींग वाला गैंडा), गिर (गुजरात—एशियाई शेर), सुंदरवन (प. बंगाल—बंगाल टाइगर)।",
                        "हेमिस (लद्दाख—सबसे बड़ा), साउथ बटन (अंडमान—सबसे छोटा), दाचीगाम (कश्मीर—हंगुल)।",
                        "पेरियार व साइलेंट वैली (केरल), कान्हा व कूनो (म.प्र.—चीता), केवलादेव व रणथंभौर (राजस्थान)।"
                    )
                ),
                IndiaStaticTopic(
                    "isg_3_t2", "Biosphere Reserves & Wildlife Acts", "बायोस्फीयर रिजर्व एवं वन्यजीव अधिनियम",
                    listOf(
                        "18 Biosphere Reserves in India (12 UNESCO MAB): Nilgiri (1986, first), Nanda Devi, Sundarbans, Gulf of Mannar, Great Nicobar, Panna.",
                        "Key Acts: Wildlife Protection Act 1972 • Water Act 1974 • Forest Conservation Act 1980 • Air Act 1981 • Environment Protection Act 1986.",
                        "Ramsar Convention (1971, Iran — World Wetlands Day 2 Feb): India holds Asia's highest Ramsar count (101st: Glaw Lake, Arunachal Pradesh)."
                    ),
                    listOf(
                        "18 बायोस्फीयर रिजर्व (12 यूनेस्को MAB): नीलगिरि (1986, प्रथम), नंदा देवी, सुंदरवन, मन्नार की खाड़ी, ग्रेट निकोबार।",
                        "प्रमुख अधिनियम: वन्यजीव 1972 • जल 1974 • वन संरक्षण 1980 • वायु 1981 • पर्यावरण संरक्षण 1986।",
                        "रामसर कन्वेंशन (1971 ईरान — 2 फरवरी आर्द्रभूमि दिवस): 101वाँ स्थल ग्लाव झील (अरुणाचल प्रदेश)।"
                    )
                )
            ),
            examTip = "Project Tiger: 1973 • Project Elephant: 1992 • Project Dolphin: 2020 • Project Lion: 2020."
        ),
        IndiaStaticUnit(
            id = "isg_4", unitNo = 4, badge = "Polity",
            titleEn = "Indian Constitution: Articles, Schedules & Amendments",
            titleHi = "भारतीय संविधान: प्रमुख अनुच्छेद, अनुसूचियाँ एवं संशोधन",
            topics = listOf(
                IndiaStaticTopic(
                    "isg_4_t1", "Must-Know Constitutional Articles & Parts", "अनिवार्य संविधान अनुच्छेद एवं भाग",
                    listOf(
                        "Fundamental Rights (Part III, Art 12–35): Equality (14–18), Freedom (19–22), Exploitation (23–24), Religion (25–28), Culture/Edu (29–30), Constitutional Remedies (32 — Heart & Soul).",
                        "DPSP (Part IV, Art 36–51): Gram Panchayat (40), UCC (44), Free legal aid (39A), Env. protection (48A), Intl. peace (51).",
                        "Fundamental Duties (Part IV-A, Art 51A): Added by 42nd Amendment (1976, Swaran Singh Comm.) — 11 duties (11th added by 86th Am. 2002).",
                        "Key Offices: President (52), PM (75), Parliament (79), Money Bill (110), Supreme Court (124), CAG (148), Election Comm. (324), Rajbhasha (343–351), Emergency (352, 356, 360)."
                    ),
                    listOf(
                        "मूल अधिकार (भाग III, अनु. 12–35): समानता (14–18), स्वतंत्रता (19–22), शोषण विरुद्ध (23–24), धर्म (25–28), संवैधानिक उपचार (32)।",
                        "DPSP (भाग IV, अनु. 36–51): ग्राम पंचायत (40), समान नागरिक संहिता (44), पर्यावरण (48A), अंतर्राष्ट्रीय शांति (51)।",
                        "मूल कर्तव्य (भाग IV-A, अनु. 51A): 42वाँ संशोधन 1976 (स्वर्ण सिंह समिति) — कुल 11 कर्तव्य।",
                        "प्रमुख पद: राष्ट्रपति (52), प्रधानमंत्री (75), संसद (79), धन विधेयक (110), SC (124), CAG (148), चुनाव आयोग (324), राजभाषा (343–351), आपातकाल (352/356/360)।"
                    )
                ),
                IndiaStaticTopic(
                    "isg_4_t2", "Landmark Amendments & 12 Schedules", "प्रमुख संशोधन एवं 12 अनुसूचियाँ",
                    listOf(
                        "42nd (1976 — Mini Constitution): Socialist, Secular, Integrity + Duties | 44th (1978): Property moved to Art 300A.",
                        "52nd (1985): Anti-Defection (10th Sch.) | 61st (1989): Voting age 21 → 18 | 73rd/74th (1992): Panchayats (11th) & Municipalities (12th).",
                        "86th (2002): Art 21A Right to Education | 101st (2016): GST | 103rd: EWS 10% | 106th (2023): Nari Shakti Vandan (33% women quota).",
                        "Schedules: 1st States, 2nd Salaries, 3rd Oaths, 4th Rajya Sabha seats, 7th Lists (Union/State/Concurrent), 8th 22 Languages."
                    ),
                    listOf(
                        "42वाँ (1976 — लघु संविधान): समाजवादी, पंथनिरपेक्ष, अखंडता | 44वाँ (1978): संपत्ति अधिकार अनु. 300A।",
                        "52वाँ (1985): दल-बदल (10वीं अनु.) | 61वाँ: मतदान आयु 21→18 | 73वाँ/74वाँ: पंचायती राज व नगरपालिका।",
                        "86वाँ (2002): शिक्षा का अधिकार 21A | 101वाँ: GST | 103वाँ: EWS | 106वाँ (2023): महिला आरक्षण (33%)।",
                        "अनुसूचियाँ: 1ली राज्य, 7वीं सूचियाँ (संघ/राज्य/समवर्ती), 8वीं 22 भाषाएँ, 10वीं दल-बदल, 11वीं पंचायत।"
                    )
                )
            ),
            examTip = "Art 32 (SC writs) vs Art 226 (HC writs) — Art 226 has wider writ jurisdiction."
        ),
        IndiaStaticUnit(
            id = "isg_5", unitNo = 5, badge = "Art & Culture",
            titleEn = "8 Classical Dances, Folk Arts, Festivals & UNESCO Sites",
            titleHi = "8 शास्त्रीय नृत्य, लोक कलाएँ, त्यौहार एवं यूनेस्को स्थल",
            topics = listOf(
                IndiaStaticTopic(
                    "isg_5_t1", "8 Sangeet Natak Akademi Classical Dances", "8 शास्त्रीय नृत्य एवं संबंधित राज्य",
                    listOf(
                        "Bharatanatyam (Tamil Nadu), Kathak (North India / UP), Kathakali (Kerala), Mohiniyattam (Kerala).",
                        "Kuchipudi (Andhra Pradesh), Odissi (Odisha), Manipuri (Manipur), Sattriya (Assam — Srimanta Sankardev, added 2000).",
                        "Major Folk Dances: Bhangra/Giddha (Punjab), Garba/Dandiya (Gujarat), Bihu (Assam), Ghoomar/Kalbeliya (Rajasthan), Lavani (Maharashtra), Yakshagana (Karnataka), Chhau (WB/Jharkhand/Odisha)."
                    ),
                    listOf(
                        "भरतनाट्यम (तमिलनाडु), कथक (उत्तर भारत), कथकली (केरल), मोहिनीअट्टम (केरल)।",
                        "कुचिपुड़ी (आंध्र प्रदेश), ओडिसी (ओडिशा), मणिपुरी (मणिपुर), सत्रिया (असम — वर्ष 2000 में जुड़ा)।",
                        "लोक नृत्य: भांगड़ा (पंजाब), गरबा (गुजरात), बिहू (असम), घूमर/कालबेलिया (राजस्थान), लावणी (महाराष्ट्र), यक्षगान (कर्नाटक), छऊ (पूर्वी भारत)।"
                    )
                ),
                IndiaStaticTopic(
                    "isg_5_t2", "Major UNESCO Heritage & Iconic Festivals", "यूनेस्को विश्व धरोहर एवं प्रमुख महोत्सव",
                    listOf(
                        "First UNESCO Sites (1983): Ajanta, Ellora, Agra Fort, Taj Mahal.",
                        "Recent Key Additions: Dholavira (Gujarat), Ramappa Temple (Telangana), Santiniketan (WB), Hoysala Temples (Karnataka), Moidams (Assam).",
                        "Festivals: Hornbill (Nagaland), Pongal (TN), Onam (Kerala), Losar (Ladakh), Ambubachi (Assam), Pongal/Jallikattu (TN), Pushkar (Rajasthan)."
                    ),
                    listOf(
                        "प्रथम यूनेस्को स्थल (1983): अजंता, एलोरा, आगरा किला, ताजमहल।",
                        "प्रमुख स्थल: धोलावीरा (गुजरात), रामप्पा मंदिर (तेलंगाना), शांतिनिकेतन (प. बंगाल), होयसल मंदिर, मोइदम (असम)।",
                        "महोत्सव: हॉर्नबिल (नागालैंड), पोंगल (तमिलनाडु), ओणम (केरल), लोसर (लद्दाख), अंबुबाची (असम), पुष्कर (राजस्थान)।"
                    )
                )
            ),
            examTip = "Kerala is the ONLY state with TWO classical dance forms (Kathakali & Mohiniyattam)."
        ),
        IndiaStaticUnit(
            id = "isg_6", unitNo = 6, badge = "Firsts & Superlatives",
            titleEn = "Firsts in India, Largest / Longest & Nicknames",
            titleHi = "भारत में प्रथम, सबसे बड़ा/लंबा एवं शहरों के उपनाम",
            topics = listOf(
                IndiaStaticTopic(
                    "isg_6_t1", "Important Firsts in Indian History", "भारतीय इतिहास में प्रथम",
                    listOf(
                        "1st President: Dr. Rajendra Prasad | 1st PM: Pt. JL Nehru | 1st CJI: HJ Kania | 1st Woman PM: Indira Gandhi.",
                        "1st Woman President: Pratibha Patil | 1st Tribal Woman President: Droupadi Murmu | 1st Woman Governor: Sarojini Naidu | 1st Woman CM: Sucheta Kripalani.",
                        "1st Bharat Ratna (1954): C. Rajagopalachari, S. Radhakrishnan, C.V. Raman | 1st Nobel (India): Rabindranath Tagore (1913, Gitanjali)."
                    ),
                    listOf(
                        "प्रथम राष्ट्रपति: डॉ. राजेंद्र प्रसाद | प्रथम PM: पं. नेहरू | प्रथम CJI: हीरालाल जे. कानिया | प्रथम महिला PM: इंदिरा गांधी।",
                        "प्रथम महिला राष्ट्रपति: प्रतिभा पाटिल | प्रथम आदिवासी महिला राष्ट्रपति: द्रौपदी मुर्मू | प्रथम महिला राज्यपाल: सरोजिनी नायडू | प्रथम महिला CM: सुचेता कृपलानी।",
                        "प्रथम भारत रत्न (1954): राजगोपालाचारी, राधाकृष्णन, सी.वी. रमन | प्रथम नोबेल: रवींद्रनाथ टैगोर (1913)।"
                    )
                ),
                IndiaStaticTopic(
                    "isg_6_t2", "City Nicknames & Superlatives", "प्रमुख शहरों के उपनाम एवं कीर्तिमान",
                    listOf(
                        "Longest Sea Bridge: Atal Setu (MTHL, Mumbai) | Longest River Bridge: Bhupen Hazarika (Assam) | Longest Tunnel: Atal Tunnel (Rohtang).",
                        "Nicknames: Silicon Valley — Bengaluru; Manchester of India — Ahmedabad; Spice Garden — Kerala; Steel City — Jamshedpur; Pink City — Jaipur; City of Joy — Kolkata."
                    ),
                    listOf(
                        "सबसे लंबा समुद्री पुल: अटल सेतु (मुंबई) | नदी पुल: भूपेन हजारिका (असम) | सुरंग: अटल टनल (रोहतांग)।",
                        "उपनाम: सिलिकॉन वैली—बेंगलुरु, भारत का मैनचेस्टर—अहमदाबाद, मसालों का बगीचा—केरल, स्टील सिटी—जमशेदपुर, गुलाबी नगरी—जयपुर।"
                    )
                )
            ),
            examTip = "C.V. Raman won the 1930 Physics Nobel for the Raman Effect (28 Feb = National Science Day)."
        ),
        IndiaStaticUnit(
            id = "isg_7", unitNo = 7, badge = "Space & Defence",
            titleEn = "ISRO Missions, Defence Commands & Missiles",
            titleHi = "इसरो मिशन, रक्षा कमान एवं मिसाइल प्रणाली",
            topics = listOf(
                IndiaStaticTopic(
                    "isg_7_t1", "ISRO Milestones & Launch Vehicles", "इसरो उपलब्धियाँ एवं प्रक्षेपण यान",
                    listOf(
                        "ISRO est. 15 Aug 1969 (HQ: Bengaluru); Launchport: Satish Dhawan Space Centre, Sriharikota (AP).",
                        "Aryabhata (1975, 1st satellite), Chandrayaan-1 (2008, water ice), Mangalyaan MOM (2013–14), Chandrayaan-3 (23 Aug 2023 — National Space Day, South Pole soft landing).",
                        "Aditya-L1 (Sun L1 point), Gaganyaan (human spaceflight), Bharatiya Antariksha Station (target 2035)."
                    ),
                    listOf(
                        "इसरो स्थापना: 15 अगस्त 1969 (मुख्यालय: बेंगलुरु); प्रक्षेपण केंद्र: श्रीहरिकोटा (आंध्र प्रदेश)।",
                        "आर्यभट्ट (1975), चंद्रयान-1 (2008), मंगलयान (2013), चंद्रयान-3 (23 अगस्त 2023 — राष्ट्रीय अंतरिक्ष दिवस)।",
                        "आदित्य-L1 (सूर्य अध्ययन), गगनयान (मानव मिशन), भारतीय अंतरिक्ष स्टेशन (लक्ष्य 2035)।"
                    )
                ),
                IndiaStaticTopic(
                    "isg_7_t2", "DRDO Missiles & Defence Days", "डीआरडीओ मिसाइलें एवं रक्षा दिवस",
                    listOf(
                        "IGMDP (PATNA): Prithvi (SRBM), Agni (MRBM/ICBM), Trishul (SAM), Nag (Anti-tank), Akash (SAM). Plus BrahMos (supersonic cruise, India-Russia).",
                        "Service Days: Army Day — 15 Jan • Coast Guard — 1 Feb • Air Force Day — 8 Oct • Navy Day — 4 Dec • Kargil Vijay Diwas — 26 Jul."
                    ),
                    listOf(
                        "IGMDP (पटना): पृथ्वी, अग्नि, त्रिशूल, नाग (टैंक रोधी), आकाश; ब्रह्मोस (भारत-रूस सुपरसोनिक क्रूज)।",
                        "दिवस: थल सेना—15 जनवरी, तटरक्षक—1 फरवरी, वायु सेना—8 अक्टूबर, नौसेना—4 दिसंबर, कारगिल विजय—26 जुलाई।"
                    )
                )
            ),
            examTip = "23 August is celebrated annually as National Space Day (Chandrayaan-3 Vikram landing)."
        ),
        IndiaStaticUnit(
            id = "isg_8", unitNo = 8, badge = "World Orgs",
            titleEn = "International Organisations, HQ & Important Summits",
            titleHi = "अंतर्राष्ट्रीय संगठन, मुख्यालय एवं प्रमुख शिखर सम्मेलन",
            topics = listOf(
                IndiaStaticTopic(
                    "isg_8_t1", "UN Agencies & Global Bodies HQ", "संयुक्त राष्ट्र एजेंसियाँ एवं वैश्विक मुख्यालय",
                    listOf(
                        "New York: UN (24 Oct 1945), UNICEF, UNDP | Washington D.C.: World Bank, IMF.",
                        "Geneva: WHO, WTO, ILO, WIPO, ITU, Red Cross | Paris: UNESCO, OECD | Vienna: IAEA, OPEC | Rome: FAO, WFP.",
                        "The Hague: ICJ & ICC | Nairobi: UNEP | Manila: ADB | Shanghai: NDB (BRICS) | Beijing: AIIB | Kathmandu: SAARC | Jakarta: ASEAN."
                    ),
                    listOf(
                        "न्यूयॉर्क: UN, UNICEF, UNDP | वाशिंगटन डी.सी.: विश्व बैंक, IMF।",
                        "जिनेवा: WHO, WTO, ILO, WIPO | पेरिस: UNESCO, OECD | वियना: IAEA, OPEC | रोम: FAO, WFP।",
                        "हेग: ICJ/ICC | नैरोबी: UNEP | मनीला: ADB | शंघाई: NDB | बीजिंग: AIIB | काठमांडू: SAARC | जकार्ता: ASEAN।"
                    )
                )
            ),
            examTip = "Rule of thumb: Geneva hosts most health/trade/labour/telecom bodies; Rome hosts food bodies."
        ),
        IndiaStaticUnit(
            id = "isg_9", unitNo = 9, badge = "Census & Econ",
            titleEn = "Census 2011, Agricultural Revolutions & Taxes",
            titleHi = "जनगणना 2011, कृषि क्रांतियाँ एवं अर्थव्यवस्था तथ्य",
            topics = listOf(
                IndiaStaticTopic(
                    "isg_9_t1", "India Census 2011 Key Indicators", "भारत की जनगणना 2011 मुख्य आँकड़े",
                    listOf(
                        "Total Population: 121.08 Crore | Decadal Growth: 17.7% | Density: 382/sq km (highest Bihar 1,106; lowest Arunachal 17).",
                        "Sex Ratio: 943 females/1000 males (highest Kerala 1,084; lowest Haryana 879).",
                        "Literacy Rate: 74.04% (Male 82.14%, Female 65.46%; highest Kerala 94.0%; lowest Bihar 61.8%).",
                        "Most populous state: UP; Least populous: Sikkim. Largest area: Rajasthan; Smallest: Goa."
                    ),
                    listOf(
                        "कुल जनसंख्या: 121.08 करोड़ | दशकीय वृद्धि: 17.7% | घनत्व: 382/वर्ग किमी (सर्वाधिक बिहार 1,106; न्यूनतम अरुणाचल 17)।",
                        "लिंगानुपात: 943 (सर्वाधिक केरल 1,084; न्यूनतम हरियाणा 879)।",
                        "साक्षरता: 74.04% (पुरुष 82.14%, महिला 65.46%; सर्वाधिक केरल 94%; न्यूनतम बिहार 61.8%)।",
                        "सर्वाधिक आबादी: उत्तर प्रदेश; न्यूनतम: सिक्किम। क्षेत्रफल सबसे बड़ा: राजस्थान; छोटा: गोवा।"
                    )
                ),
                IndiaStaticTopic(
                    "isg_9_t2", "Agricultural & Colour Revolutions", "प्रमुख कृषि एवं रंगीन क्रांतियाँ",
                    listOf(
                        "Green (Food grains — M.S. Swaminathan), White (Milk — Verghese Kurien), Blue (Fisheries), Yellow (Oilseeds), Golden (Horticulture/Honey), Silver (Eggs), Pink (Onion/Prawn), Black (Petroleum), Grey (Fertilizers), Round (Potato)."
                    ),
                    listOf(
                        "हरित (खाद्यान्न — एम.एस. स्वामीनाथन), श्वेत (दुग्ध — वर्गीज कुरियन), नीली (मत्स्य), पीली (तिलहन), सुनहरी (बागवानी/शहद), रजत (अंडा), गुलाबी (प्याज/झींगा), काली (पेट्रोलियम), भूरी (उर्वरक), गोल (आलू)।"
                    )
                )
            ),
            examTip = "1st regular census: 1881 (Lord Ripon); 1st census attempt: 1872 (Lord Mayo)."
        ),
        IndiaStaticUnit(
            id = "isg_10", unitNo = 10, badge = "Books & Days",
            titleEn = "Classic Books, National Awards & Important Days",
            titleHi = "प्रसिद्ध पुस्तकें, राष्ट्रीय पुरस्कार एवं महत्वपूर्ण दिवस",
            topics = listOf(
                IndiaStaticTopic(
                    "isg_10_t1", "Classic Books & Authors", "प्रसिद्ध पुस्तकें एवं लेखक",
                    listOf(
                        "Arthashastra (Kautilya), Indica (Megasthenes), Rajatarangini (Kalhana), Ashtadhyayi (Panini), Harshacharita (Banabhatta).",
                        "Discovery of India (JL Nehru), Hind Swaraj & My Experiments with Truth (Mahatma Gandhi), Wings of Fire (APJ Abdul Kalam), Annihilation of Caste (Dr. B.R. Ambedkar), Godan (Premchand), Gitanjali (Tagore)."
                    ),
                    listOf(
                        "अर्थशास्त्र (कौटिल्य), इंडिका (मेगस्थनीज), राजतरंगिणी (कल्हण), अष्टाध्यायी (पाणिनी), हर्षचरित (बाणभट्ट)।",
                        "डिस्कवरी ऑफ इंडिया (नेहरू), हिंद स्वराज (गांधीजी), विंग्स ऑफ फायर (एपीजे कलाम), गोदान (प्रेमचंद), गीतांजलि (टैगोर)।"
                    )
                ),
                IndiaStaticTopic(
                    "isg_10_t2", "Must-Know National & International Days", "प्रमुख राष्ट्रीय एवं अंतर्राष्ट्रीय दिवस",
                    listOf(
                        "9 Jan: Pravasi Bharatiya | 12 Jan: National Youth | 25 Jan: Voters' Day | 28 Feb: Science Day | 8 Mar: Women's Day | 22 Mar: Water Day | 22 Apr: Earth Day.",
                        "5 Jun: Environment Day | 21 Jun: Yoga Day | 29 Aug: Sports Day | 5 Sep: Teachers' Day | 14 Sep: Hindi Diwas | 2 Oct: Non-Violence | 26 Nov: Constitution Day | 10 Dec: Human Rights Day."
                    ),
                    listOf(
                        "9 जन.: प्रवासी भारतीय | 12 जन.: युवा दिवस | 25 जन.: मतदाता दिवस | 28 फर.: विज्ञान दिवस | 8 मार्च: महिला दिवस | 22 अप्रैल: पृथ्वी दिवस।",
                        "5 जून: पर्यावरण | 21 जून: योग | 29 अग.: खेल दिवस | 5 सित.: शिक्षक दिवस | 14 सित.: हिंदी दिवस | 26 नव.: संविधान दिवस | 10 दिस.: मानवाधिकार दिवस।"
                    )
                )
            ),
            examTip = "14 Sep = Hindi Diwas (Art 343, 1949) • 10 Jan = World Hindi Day."
        )
    )

    val practiceMcqs: List<BilingualMcq> = listOf(
        BilingualMcq("isgq_1", "India Static GK", "Through how many Indian states does the Tropic of Cancer pass?", "कर्क रेखा भारत के कितने राज्यों से होकर गुजरती है?", listOf("6", "7", "8", "9"), 2, "8 states: GJ, RJ, MP, CG, JH, WB, TR, MZ.", "8 राज्य: गुजरात, राजस्थान, म.प्र., छत्तीसगढ़, झारखंड, प. बंगाल, त्रिपुरा, मिज़ोरम।"),
        BilingualMcq("isgq_2", "India Static GK", "Which river crosses the Tropic of Cancer twice?", "कौन-सी नदी कर्क रेखा को दो बार काटती है?", listOf("Narmada", "Mahi", "Tapi", "Godavari"), 1, "Mahi River crosses the Tropic of Cancer twice.", "माही नदी कर्क रेखा को दो बार काटती है।"),
        BilingualMcq("isgq_3", "India Static GK", "Which is India's oldest (first) National Park (1936)?", "भारत का पहला राष्ट्रीय उद्यान कौन-सा है?", listOf("Kaziranga", "Gir", "Jim Corbett (Hailey)", "Kanha"), 2, "Jim Corbett NP (Uttarakhand), est. 1936.", "जिम कॉर्बेट राष्ट्रीय उद्यान (उत्तराखंड, 1936)।"),
        BilingualMcq("isgq_4", "India Static GK", "Which Article did Dr. B.R. Ambedkar call the 'Heart and Soul' of the Constitution?", "डॉ. अम्बेडकर ने किस अनुच्छेद को संविधान की 'आत्मा' कहा?", listOf("Art 14", "Art 21", "Art 32", "Art 44"), 2, "Article 32 — Right to Constitutional Remedies.", "अनुच्छेद 32 — संवैधानिक उपचारों का अधिकार।"),
        BilingualMcq("isgq_5", "India Static GK", "Which Constitutional Amendment lowered the voting age from 21 to 18?", "किस संशोधन द्वारा मतदान आयु 21 से घटाकर 18 वर्ष की गई?", listOf("42nd", "52nd", "61st", "73rd"), 2, "61st Constitutional Amendment Act (1989).", "61वाँ संविधान संशोधन अधिनियम (1989)।"),
        BilingualMcq("isgq_6", "India Static GK", "Sattriya classical dance belongs to which state?", "सत्रिया शास्त्रीय नृत्य किस राज्य से संबंधित है?", listOf("Manipur", "Assam", "Odisha", "Kerala"), 1, "Sattriya is from Assam (added in 2000).", "सत्रिया असम का शास्त्रीय नृत्य है।"),
        BilingualMcq("isgq_7", "India Static GK", "Which city hosts the headquarters of WHO and WTO?", "WHO और WTO का मुख्यालय किस शहर में है?", listOf("New York", "Geneva", "Vienna", "Rome"), 1, "Geneva, Switzerland.", "जिनेवा, स्विट्ज़रलैंड।"),
        BilingualMcq("isgq_8", "India Static GK", "According to Census 2011, what is India's overall literacy rate?", "जनगणना 2011 के अनुसार भारत की कुल साक्षरता दर कितनी है?", listOf("68.5%", "71.2%", "74.04%", "78.1%"), 2, "74.04% (Male 82.14%, Female 65.46%).", "74.04% (पुरुष 82.14%, महिला 65.46%)।"),
        BilingualMcq("isgq_9", "India Static GK", "When is National Space Day celebrated in India?", "भारत में राष्ट्रीय अंतरिक्ष दिवस कब मनाया जाता है?", listOf("15 August", "23 August", "28 February", "14 September"), 1, "23 August marks Chandrayaan-3's lunar south-pole landing.", "23 अगस्त — चंद्रयान-3 के चंद्रमा के दक्षिणी ध्रुव पर उतरने की स्मृति।"),
        BilingualMcq("isgq_10", "India Static GK", "Who is regarded as the Father of the White Revolution in India?", "भारत में श्वेत क्रांति का जनक किसे कहा जाता है?", listOf("M.S. Swaminathan", "Verghese Kurien", "Hiralal Chaudhuri", "Norman Borlaug"), 1, "Dr. Verghese Kurien (Amul / Operation Flood).", "डॉ. वर्गीज कुरियन (ऑपरेशन फ्लड)।"),
        BilingualMcq("isgq_11", "India Static GK", "Which dam is the highest dam in India?", "भारत का सबसे ऊँचा बाँध कौन-सा है?", listOf("Hirakud", "Bhakra Nangal", "Tehri Dam", "Sardar Sarovar"), 2, "Tehri Dam (260.5 m) on Bhagirathi, Uttarakhand.", "टिहरी बाँध (उत्तराखंड, भागीरथी नदी)।"),
        BilingualMcq("isgq_12", "India Static GK", "Where is the International Court of Justice (ICJ) headquartered?", "अंतर्राष्ट्रीय न्यायालय (ICJ) का मुख्यालय कहाँ स्थित है?", listOf("Paris", "The Hague", "Nairobi", "Brussels"), 1, "The Hague, Netherlands.", "द हेग, नीदरलैंड।"),
        BilingualMcq("isgq_13", "India Static GK", "Who authored the ancient historical chronicle 'Rajatarangini'?", "प्राचीन ऐतिहासिक ग्रंथ 'राजतरंगिणी' के लेखक कौन हैं?", listOf("Banabhatta", "Kalhana", "Panini", "Megasthenes"), 1, "Kalhana (History of Kashmir).", "कल्हण (कश्मीर का इतिहास)।"),
        BilingualMcq("isgq_14", "India Static GK", "Which state has the highest sex ratio as per Census 2011?", "जनगणना 2011 के अनुसार सर्वाधिक लिंगानुपात वाला राज्य कौन-सा है?", listOf("Tamil Nadu", "Kerala", "Andhra Pradesh", "Meghalaya"), 1, "Kerala (1,084 females per 1,000 males).", "केरल (1,084)।"),
        BilingualMcq("isgq_15", "India Static GK", "Hindi Diwas is observed every year on:", "भारत में हिंदी दिवस प्रतिवर्ष कब मनाया जाता है?", listOf("10 January", "14 September", "26 November", "5 September"), 1, "14 September (Constituent Assembly adopted Hindi in 1949).", "14 सितंबर (10 जनवरी = विश्व हिंदी दिवस)।")
    )
}
