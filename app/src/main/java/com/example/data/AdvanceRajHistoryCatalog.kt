package com.example.data

enum class AdvancePackDomain(val labelEn: String, val labelHi: String) {
    RAJASTHAN("Rajasthan Deep", "राजस्थान विशेष"),
    NATIONAL("National & World", "राष्ट्रीय व विश्व"),
    TECH_LIBRARY("PGDCA, BLIS & Office", "कंप्यूटर, पुस्तकालय व कार्यालय"),
    LANG_QUANT("Hindi, Eng & Quant", "हिंदी, अंग्रेज़ी व गणित"),
    EXAM_REF("Exam-Day Factbooks", "परीक्षा त्वरित कोष")
}

data class AdvanceStudyEntry(
    val id: String,
    val packId: String,
    val tag: String,           // e.g. "CET/RAS", "SQL", "1757", "Easy", "Medium", "Hard"
    val titleEn: String,
    val titleHi: String,
    val bodyEn: String,
    val bodyHi: String,
    val snippetOrFormula: String = ""
)

data class AdvancePackMeta(
    val id: String,
    val domain: AdvancePackDomain,
    val titleEn: String,
    val titleHi: String,
    val subtitleEn: String,
    val subtitleHi: String
)

object AdvanceRajHistoryCatalog {

    val packs: List<AdvancePackMeta> = listOf(
        AdvancePackMeta("rj_dynasties", AdvancePackDomain.RAJASTHAN, "Rajput Dynasties & Battles", "राजपूत राजवंश व युद्ध", "Mewar, Marwar, Amber, Chauhan, Bhati chronology", "मेवाड़, मारवाड़, आमेर, चौहान, भाटी कालक्रम"),
        AdvancePackMeta("rj_art_craft", AdvancePackDomain.RAJASTHAN, "Art, Paintings & Crafts", "कला, चित्रशैली व हस्तशिल्प", "Painting schools, temples, baoris & GI crafts", "चित्रकला शैलियाँ, मंदिर, बावड़ियाँ व GI शिल्प"),
        AdvancePackMeta("rj_saints_lit", AdvancePackDomain.RAJASTHAN, "Saints, Deities & Literature", "संत, लोकदेवता व साहित्य", "Panch Pir, Bhakti saints, dialects & books", "पंच पीर, भक्ति संत, बोलियाँ व ग्रंथ"),
        AdvancePackMeta("rj_geo_atlas", AdvancePackDomain.RAJASTHAN, "Rajasthan Geography Atlas", "राजस्थान भूगोल एटलस", "Divisions, soils, canals, minerals & parks", "भौतिक प्रदेश, मिट्टी, नहरें, खनिज व अभयारण्य"),
        AdvancePackMeta("in_mod_history", AdvancePackDomain.NATIONAL, "Modern History (1757–1947)", "आधुनिक भारत (1757–1947)", "Acts, Viceroys, movements & Congress sessions", "अधिनियम, वायसराय, आंदोलन व कांग्रेस अधिवेशन"),
        AdvancePackMeta("world_geo", AdvancePackDomain.NATIONAL, "World Geography & Mapping", "विश्व भूगोल व मानचित्र", "Straits, canals, deserts, grasslands & currents", "जलसंधि, नहरें, मरुस्थल, घास के मैदान व धाराएँ"),
        AdvancePackMeta("in_economy", AdvancePackDomain.NATIONAL, "Economy & Banking Vault", "अर्थव्यवस्था व बैंकिंग कोष", "FYPs, NITI, Budget, GST, BoP & institutions", "योजनाएँ, नीति आयोग, बजट, GST व संस्थान"),
        AdvancePackMeta("gen_sci_formulas", AdvancePackDomain.NATIONAL, "Science & ISRO Digest", "विज्ञान व ISRO सार", "Vitamins, acids, SI units, organ systems & space", "विटामिन, अम्ल, SI मात्रक, तंत्र व अंतरिक्ष")
    )

    val entries: List<AdvanceStudyEntry> = listOf(
        // 1. Rajput Dynasties & Battles
        AdvanceStudyEntry("rd_1", "rj_dynasties", "1191–1192", "First & Second Battles of Tarain", "तराइन का प्रथम व द्वितीय युद्ध", "Prithviraj Chauhan III defeated Muhammad Ghori in 1191, but Ghori won in 1192, opening northern India to Delhi Sultanate.", "पृथ्वीराज चौहान तृतीय ने 1191 में मुहम्मद गोरी को हराया; 1192 में गोरी विजयी रहा।"),
        AdvanceStudyEntry("rd_2", "rj_dynasties", "1301", "Siege of Ranthambore (First Saka)", "रणथंभौर साका (प्रथम साका)", "Hammir Dev Chauhan fought Alauddin Khilji; Queen Ranga Devi performed Jauhar (Padmala pond).", "हम्मीरदेव चौहान बनाम अलाउद्दीन खिलजी; रानी रंगा देवी द्वारा राजस्थान का प्रथम जौहर।"),
        AdvanceStudyEntry("rd_3", "rj_dynasties", "1303", "Chittorgarh First Saka", "चित्तौड़गढ़ का प्रथम साका", "Rawal Ratan Singh, Gora & Badal fought Alauddin Khilji; Rani Padmini led Jauhar. Recorded in Malik Muhammad Jayasi's Padmavat.", "रावल रतन सिंह, गोरा-बादल व रानी पद्मिनी; अलाउद्दीन खिलजी का आक्रमण।"),
        AdvanceStudyEntry("rd_4", "rj_dynasties", "1437", "Battle of Sarangpur", "सारंगपुर का युद्ध", "Maharana Kumbha defeated Mahmud Khilji I of Malwa; built Vijay Stambh (9-storey tower) at Chittorgarh to commemorate victory.", "महाराणा कुंभा ने मालवा के महमूद खिलजी को हराकर चित्तौड़ में विजय स्तंभ बनवाया।"),
        AdvanceStudyEntry("rd_5", "rj_dynasties", "1527", "Battle of Khanwa", "खानवा का युद्ध", "Babur defeated Rana Sanga (Rajput confederacy) using Tulguma tactics and artillery near Bharatpur (17 March 1527).", "17 मार्च 1527 को बाबर ने तुलगमा नीति व तोपखाने से राणा सांगा को पराजित किया।"),
        AdvanceStudyEntry("rd_6", "rj_dynasties", "1544", "Battle of Giri-Sumel", "गिरि-सुमेल का युद्ध", "Maldeo Rathore's commanders Jaita & Kumpa fought Sher Shah Suri, who remarked he nearly lost the empire for a handful of millet.", "राव मालदेव के सेनापति जैता-कूंपा व शेरशाह सूरी के बीच युद्ध; 'एक मुट्ठी बाजरे की खातिर...' कथन।"),
        AdvanceStudyEntry("rd_7", "rj_dynasties", "1576", "Battle of Haldighati", "हल्दीघाटी का युद्ध", "Maharana Pratap vs Mughal army led by Man Singh I on 18 June 1576 (also cited 21 June). Famous for loyal steed Chetak.", "18 जून 1576 को महाराणा प्रताप व मानसिंह प्रथम के बीच; चेतक की स्वामिभक्ति प्रसिद्ध।"),
        AdvanceStudyEntry("rd_8", "rj_dynasties", "1582", "Battle of Dewair", "दिवेर का युद्ध", "Maharana Pratap defeated Mughal garrisons; James Tod called it the 'Marathon of Mewar'.", "महाराणा प्रताप की निर्णायक विजय; कर्नल टॉड ने इसे 'मेवाड़ का मैराथन' कहा।"),
        AdvanceStudyEntry("rd_9", "rj_dynasties", "1665", "Treaty of Purandar", "पुरंदर की संधि", "Signed between Mirza Raja Jai Singh I (Amber) and Chhatrapati Shivaji Maharaj (June 1665).", "मिर्ज़ा राजा जयसिंह प्रथम (आमेर) व छत्रपति शिवाजी महाराज के मध्य संधि।"),
        AdvanceStudyEntry("rd_10", "rj_dynasties", "1734", "Hurda Conference (Bhilwara)", "हुरड़ा सम्मेलन (भीलवाड़ा)", "Convened by Sawai Jai Singh II (17 July 1734) under Jagat Singh II to unite Rajputs against Marathas.", "मराठों के विरुद्ध राजपूत एकता हेतु सवाई जयसिंह द्वितीय के प्रयास से जगत सिंह द्वितीय की अध्यक्षता।"),

        // 2. Art, Paintings, Architecture & Handicrafts
        AdvanceStudyEntry("ac_1", "rj_art_craft", "Kishangarh", "Kishangarh School — Bani Thani", "किशनगढ़ शैली — बणी-ठणी", "Patron: Sawant Singh (Nagari Das); Artist: Nihal Chand. Famous bow-shaped eyebrows and lotus eyes; called 'Mona Lisa of India' by Eric Dickinson.", "शासक सावंत सिंह (नागरीदास) व चित्रकार निहालचंद; एरिक डिकिंसन ने इसे 'भारत की मोनालिसा' कहा।"),
        AdvanceStudyEntry("ac_2", "rj_art_craft", "Bundi / Kota", "Hadoti Schools (Bundi & Kota)", "हाड़ौती शैली (बूंदी व कोटा)", "Bundi excels in birds, peacocks & lush greenery (Chitra Shala). Kota is famous for dynamic hunting scenes featuring queens.", "बूंदी शैली पशु-पक्षी व चित्रशाला के लिए; कोटा शैली शिकार दृश्यों (रानियों सहित) के लिए प्रसिद्ध।"),
        AdvanceStudyEntry("ac_3", "rj_art_craft", "Mewar", "Mewar & Nathdwara Schools", "मेवाड़ व नाथद्वारा शैली", "Oldest Rajasthan school (Shravak Pratikraman Sutra Churni, 1260). Nathdwara is renowned for Pichwai cloth paintings behind Shrinathji.", "सबसे प्राचीन चित्रशैली; नाथद्वारा की पिछवाई चित्रकला (श्रीनाथजी) विश्वप्रसिद्ध।"),
        AdvanceStudyEntry("ac_4", "rj_art_craft", "Marwar", "Jodhpur & Bikaner Schools", "जोधपुर व बीकानेर शैली", "Marwar highlights Dhola-Maru, desert hues & tall turbans. Bikaner is famed for Usta art (gold leaf on camel hide) & Matherna art.", "मारवाड़ में ढोला-मारू; बीकानेर में उस्ता कला (ऊँट की खाल पर स्वर्ण नक्काशी) व मथेरना कला।"),
        AdvanceStudyEntry("ac_5", "rj_art_craft", "Stepwells", "Iconic Baoris (Stepwells)", "प्रमुख बावड़ियाँ", "Chand Baori (Abhaneri, Dausa) — 3,500 steps, 13 storeys; Rani Ji Ki Baori (Bundi); Neemrana Baori (Alwar).", "चांद बावड़ी (आभानेरी, दौसा), रानीजी की बावड़ी (बूंदी — बावड़ियों का शहर), नीमराणा बावड़ी।"),
        AdvanceStudyEntry("ac_6", "rj_art_craft", "GI Crafts", "GI-Tagged Handicrafts of Rajasthan", "राजस्थान के GI-टैग हस्तशिल्प", "Blue Pottery (Jaipur), Kota Doria (Kaithoon), Sanganeri & Bagru Block Prints, Molela Terracotta (Rajsamand), Thewa Art (Pratapgarh), Pokhran Pottery.", "ब्लू पॉटरी (जयपुर), कोटा डोरिया, सांगानेरी/बगरू प्रिंट, मोलेला टेराकोटा, थेवा कला (प्रतापगढ़), पोकरण पॉटरी।"),
        AdvanceStudyEntry("ac_7", "rj_art_craft", "Temples", "Maha-Maru & Nagara Temples", "प्रमुख मंदिर व स्थापत्य", "Dilwara Jain Temples (Mount Abu — marble carving), Ranakpur (1,444 unique pillars), Kiradu (Barmer — Khajuraho of Rajasthan), Jagat Ambika (Mewar Khajuraho).", "देलवाड़ा जैन मंदिर, रणकपुर (1,444 खंभे), किराडू (राजस्थान का खजुराहो), जगत अंबिका मंदिर।"),

        // 3. Saints, Folk Deities & Literature
        AdvanceStudyEntry("sl_1", "rj_saints_lit", "Panch Pir", "Panch Pir (Five Folk Deities)", "पंच पीर (पाँच लोकदेवता)", "Gogaji (Dadreva/Gogamedi), Ramdevji (Runecha), Pabuji (Kolu — camel deity), Harbhuji (Bengti), and Mehaji Mangaliya. Note: Tejaji is NOT in Panch Pir.", "गोगाजी, रामदेवजी, पाबूजी, हड़बूजी व मेहाजी मांगलिया। (विशेष: तेजाजी पंच पीरों में शामिल नहीं।)"),
        AdvanceStudyEntry("sl_2", "rj_saints_lit", "Bhakti", "Major Bhakti Saints of Rajasthan", "प्रमुख भक्ति संत", "Dadu Dayal (Naraina — Dadu Panth), Jambhoji (Mukam — Bishnoi, 29 rules), Jasnathji (Katriyasar — Agni Nritya), Meera Bai (Merta/Chittor), Sant Peepa (Gagron).", "दादू दयाल, जांभोजी (विश्नोई, 29 नियम), जसनाथजी (अग्नि नृत्य), मीराबाई व संत पीपा।"),
        AdvanceStudyEntry("sl_3", "rj_saints_lit", "Dialects", "Rajasthani Dialects & Regions", "राजस्थान की प्रमुख बोलियाँ", "Marwari (West), Mewari (Udaipur), Dhundhari (Jaipur), Harauti (Kota-Bundi), Mewati (Alwar-Bharatpur), Wagdi (Dungarpur-Banswara), Shekhawati.", "मारवाड़ी, मेवाड़ी, ढूंढाड़ी, हाड़ौती, मेवाती, वागड़ी (भीली बोली — ग्रियर्सन) व शेखावाटी।"),
        AdvanceStudyEntry("sl_4", "rj_saints_lit", "Books", "Classic Rajasthani Literature", "प्रसिद्ध राजस्थानी ग्रंथ व लेखक", "Prithviraj Raso (Chand Bardai), Prithviraj Vijaya (Jayanaka), Kanhadade Prabandh (Padmanabh), Veli Krisan Rukmani Ri (Prithviraj Rathore — 5th Veda), Vansha Bhaskar (Suryamal Mishran).", "पृथ्वीराज रासो (चंदबरदाई), कान्हड़दे प्रबंध (पद्मनाभ), वेलि क्रिसन रुक्मणी री, वंश भास्कर (सूर्यमल्ल मिश्रण)।"),

        // 4. Rajasthan Geography Atlas Notes
        AdvanceStudyEntry("ga_1", "rj_geo_atlas", "Physiography", "4 Physiographic Divisions", "4 भौतिक प्रदेश", "1. Western Desert (61.11% area, 40% pop.), 2. Aravalli Range (9% area, 10% pop.), 3. Eastern Plains (23% area, 39% pop.), 4. Hadoti Plateau (6.89% area, 11% pop.).", "पश्चिमी मरुस्थल (61.11%), अरावली (9%), पूर्वी मैदान (23%), हाड़ौती पठार (6.89%)।"),
        AdvanceStudyEntry("ga_2", "rj_geo_atlas", "Canals", "Indira Gandhi Canal (IGNP)", "इंदिरा गांधी नहर परियोजना", "Originates at Harike Barrage (Punjab, Sutlej–Beas confluence). Architect: Kanwar Sen. Terminates at Gadra Road (Barmer). Transforms Thar agriculture.", "हरिके बैराज (सतलज-ब्यास संगम) से प्रारंभ; जनक कँवर सेन; अंतिम बिंदु गडरा रोड (बाड़मेर)।"),
        AdvanceStudyEntry("ga_3", "rj_geo_atlas", "Drainage", "3 Drainage Systems", "3 अपवाह तंत्र", "Arabian Sea (Luni, Mahi — cuts Tropic of Cancer twice, Sabarmati), Bay of Bengal (Chambal, Banas, Banganga), Inland (Ghaggar, Kantli, Sabi, Kakni).", "अरब सागर (लूनी, माही — कर्क रेखा दो बार पार), बंगाल की खाड़ी (चंबल, बनास), आंतरिक (घग्घर, कांतली)।"),
        AdvanceStudyEntry("ga_4", "rj_geo_atlas", "Soils", "USDA Soil Classification", "राजस्थान की मिट्टी (वैज्ञानिक)", "Aridisols (dry western Thar), Entisols (sandy plains), Inceptisols (Aravalli/semi-arid), Alfisols (eastern alluvial), Vertisols (Hadoti black cotton soil).", "एरिडीसोल, एंटीसोल (पश्चिम), इनसेप्टीसोल (अरावली), अल्फीसोल (पूर्वी मैदान), वर्टीसोल (हाड़ौती काली मिट्टी)।"),
        AdvanceStudyEntry("ga_5", "rj_geo_atlas", "Minerals", "Mineral Monopoly (Museum of Minerals)", "खनिजों का अजायबघर", "Near-monopoly in Wollastonite, Jasper, Lead-Zinc (Zawar, Rampura-Agucha), Gypsum, Rock Phosphate (Jhamarkotra), Tungsten (Degana), Copper (Khetri).", "वोलेस्टोनाइट, जैस्पर, सीसा-जस्ता (जावर/रामपुरा-आगुचा), रॉक फॉस्फेट (झामरकोटड़ा), तांबा (खेतड़ी)।"),
        AdvanceStudyEntry("ga_6", "rj_geo_atlas", "Parks", "National Parks & Tiger Reserves", "राष्ट्रीय उद्यान व टाइगर रिज़र्व", "National Parks (3): Ranthambore, Keoladeo Ghana (UNESCO), Mukundra Hills. Tiger Reserves (5): Ranthambore, Sariska, Mukundra, Ramgarh Vishdhari, Dholpur-Karauli.", "3 राष्ट्रीय उद्यान व 5 टाइगर रिज़र्व (रणथंभौर, सरिस्का, मुकुंदरा, रामगढ़ विषधारी, धौलपुर-करौली)।"),

        // 5. Modern Indian History Mega-Timeline (1757–1947)
        AdvanceStudyEntry("mh_1", "in_mod_history", "1757–1764", "Plassey & Buxar Turning Points", "प्लासी व बक्सर के युद्ध", "Battle of Plassey (1757): Clive defeated Siraj-ud-Daulah. Battle of Buxar (1764): Munro defeated Mir Qasim, Shuja-ud-Daulah & Shah Alam II; led to Treaty of Allahabad (1765) & Diwani rights.", "प्लासी (1757) व बक्सर (1764) के बाद इलाहाबाद संधि (1765) से अंग्रेज़ों को दीवानी अधिकार मिले।"),
        AdvanceStudyEntry("mh_2", "in_mod_history", "Acts", "Regulating & Charter Acts", "प्रमुख ब्रिटिश अधिनियम (1773–1858)", "1773 Regulating Act (Gov-Gen of Bengal: Hastings, SC Calcutta 1774); 1833 Charter (Gov-Gen of India: Bentinck); 1858 Act (Viceroy: Canning, end of Company rule).", "1773: बंगाल गवर्नर जनरल (हेस्टिंग्स); 1833: भारत गवर्नर जनरल (बेंटिंक); 1858: वायसराय (कैनिंग)।"),
        AdvanceStudyEntry("mh_3", "in_mod_history", "1857", "Revolt of 1857 — Centres & Leaders", "1857 की क्रांति के प्रमुख केंद्र", "Delhi: Bahadur Shah II/Bakht Khan; Kanpur: Nana Saheb/Tantia Tope; Lucknow: Begum Hazrat Mahal; Jhansi: Rani Lakshmibai; Bihar (Jagdishpur): Kunwar Singh.", "दिल्ली (बख्त खान), कानपुर (नाना साहेब/तात्या टोपे), लखनऊ (बेगम हज़रत महल), झांसी (लक्ष्मीबाई), बिहार (कुँवर सिंह)।"),
        AdvanceStudyEntry("mh_4", "in_mod_history", "Reforms", "Socio-Religious Reform Movements", "सामाजिक-धार्मिक सुधार आंदोलन", "Brahmo Samaj (Raja Ram Mohan Roy, 1828), Arya Samaj (Dayananda Saraswati, 1875), Satyashodhak Samaj (Jyotirao Phule, 1873), Ramakrishna Mission (Vivekananda, 1897).", "ब्रह्म समाज (1828), आर्य समाज (1875), सत्यशोधक समाज (1873), रामकृष्ण मिशन (1897)।"),
        AdvanceStudyEntry("mh_5", "in_mod_history", "INC", "Landmark Congress Sessions", "महत्वपूर्ण कांग्रेस अधिवेशन", "1885 Bombay (W.C. Bonnerjee); 1907 Surat Split; 1916 Lucknow Pact; 1924 Belgaum (Gandhi — only time); 1929 Lahore (Purna Swaraj — J.L. Nehru); 1931 Karachi (FR & Econ).", "1885 बंबई, 1907 सूरत विभाजन, 1916 लखनऊ, 1924 बेलगाम (गांधीजी), 1929 लाहौर (पूर्ण स्वराज)।"),
        AdvanceStudyEntry("mh_6", "in_mod_history", "1909–1935", "Constitutional Milestones", "प्रमुख संवैधानिक अधिनियम", "1909 Morley-Minto (Separate Electorates); 1919 Montagu-Chelmsford (Dyarchy in Provinces); 1935 Govt of India Act (Federal Court, Provincial Autonomy, Dyarchy at Centre).", "1909: पृथक निर्वाचक मंडल; 1919: प्रांतों में द्वैध शासन; 1935: प्रांतीय स्वायत्तता व संघीय न्यायालय।"),
        AdvanceStudyEntry("mh_7", "in_mod_history", "1917–1942", "Gandhian Era Movements", "गांधीवादी आंदोलन (1917–1942)", "Champaran (1917), Kheda & Ahmedabad (1918), Non-Cooperation (1920–22), Civil Disobedience / Dandi March (12 Mar 1930), Quit India (8 Aug 1942, 'Do or Die').", "चंपारण (1917), असहयोग (1920), दांडी मार्च (1930), भारत छोड़ो आंदोलन (8 अगस्त 1942 — 'करो या मरो')।"),
        AdvanceStudyEntry("mh_8", "in_mod_history", "1946–1947", "Road to Independence", "स्वतंत्रता की ओर अंतिम चरण", "Cabinet Mission (1946 — Pethick-Lawrence, Cripps, Alexander); Constituent Assembly 1st sitting (9 Dec 1946); Mountbatten Plan (3 June 1947); Independence Act (15 Aug 1947).", "कैबिनेट मिशन (1946), संविधान सभा की पहली बैठक (9 दिसं. 1946), माउंटबेटन योजना (3 जून 1947)।"),

        // 6. World Geography & Mapping Pack
        AdvanceStudyEntry("wg_1", "world_geo", "Straits", "Key World Straits & Canals", "प्रमुख जलसंधियाँ व नहरें", "Malacca (Andaman–S. China Sea), Hormuz (Persian Gulf–Gulf of Oman), Bab-el-Mandeb (Red Sea–Aden), Gibraltar (Med–Atlantic), Bering (Asia–N. America). Suez Canal (1869); Panama Canal (1914).", "मलक्का, होर्मुज, जिब्राल्टर, बेरिंग जलसंधि; स्वेज नहर (1869 — भूमध्य व लाल सागर), पनामा नहर (1914)।"),
        AdvanceStudyEntry("wg_2", "world_geo", "Grasslands", "Temperate & Tropical Grasslands", "प्रमुख घास के मैदान", "Temperate: Prairies (N. America), Pampas (Argentina), Velds (S. Africa), Steppes (Eurasia), Downs (Australia). Tropical: Savanna (Africa), Campos (Brazil), Llanos (Venezuela).", "शीतोष्ण: प्रेयरी, पम्पास, वेल्ड, स्टेपी, डाउन्स। उष्ण: सवाना, कैम्पोस, लानोस।"),
        AdvanceStudyEntry("wg_3", "world_geo", "Mountains", "Major Mountains & Peaks", "विश्व की प्रमुख पर्वत श्रृंखलाएँ", "Andes (longest — Aconcagua), Himalayas (highest — Everest 8,848.86 m), Rockies (N. America), Alps (Europe), Atlas (Africa), Kilimanjaro (volcanic peak, Africa).", "एंडीज (सबसे लंबी), हिमालय (सर्वोच्च), रॉकीज, आल्प्स, एटलस, किलिमंजारो।"),
        AdvanceStudyEntry("wg_4", "world_geo", "Deserts", "Major World Deserts", "विश्व के प्रमुख मरुस्थल", "Antarctic (largest cold), Sahara (largest hot, Africa), Atacama (driest, Chile), Gobi (cold, Mongolia/China), Thar (India/Pak — highest pop. density), Kalahari (Africa).", "सहारा (सबसे बड़ा गर्म), अटाकामा (सबसे शुष्क), गोबी (ठंडा), थार, कालाहारी।"),
        AdvanceStudyEntry("wg_5", "world_geo", "Currents", "Warm & Cold Ocean Currents", "गर्म व ठंडी महासागरीय धाराएँ", "Warm: Gulf Stream, Kuroshio, Brazil, Agulhas. Cold: Humboldt (Peru), Benguela, Labrador, Canary, Oyashio. Fishing booms where warm & cold currents meet (Grand Banks).", "गर्म: गल्फ स्ट्रीम, क्यूरोशियो। ठंडी: हम्बोल्ट, बेंगुएला, लैब्राडोर, ओयाशियो।"),

        // 7. Indian Economy & Banking Terms Vault
        AdvanceStudyEntry("ec_1", "in_economy", "Planning", "Five-Year Plans vs NITI Aayog", "पंचवर्षीय योजनाएँ बनाम नीति आयोग", "1st FYP (1951–56: Harrod-Domar, Agriculture); 2nd FYP (Mahalanobis, Industry); 5th (Garibi Hatao); 12th (last, 2012–17). NITI Aayog replaced Planning Commission on 1 Jan 2015 (PM = Chair).", "प्रथम योजना (कृषि), द्वितीय (महालनोबिस — उद्योग); 1 जनवरी 2015 से नीति आयोग लागू।"),
        AdvanceStudyEntry("ec_2", "in_economy", "Tax", "GST Slabs & Direct vs Indirect Tax", "GST दरें व प्रत्यक्ष/अप्रत्यक्ष कर", "Direct: Income Tax, Corporate Tax, Capital Gains. Indirect: GST (0%, 5%, 12%, 18%, 28% slabs — Petrol, Alcohol & Electricity currently outside GST).", "प्रत्यक्ष कर: आयकर, निगम कर। अप्रत्यक्ष: GST (0%, 5%, 12%, 18%, 28%)।"),
        AdvanceStudyEntry("ec_3", "in_economy", "Budget", "Fiscal Deficit & Budget Terms", "राजकोषीय घाटा व बजट शब्दावली", "Fiscal Deficit = Total Expenditure − Total Receipts (excl. borrowings). Revenue Deficit = Rev Exp − Rev Receipts. Primary Deficit = Fiscal Deficit − Interest Payments.", "प्राथमिक घाटा = राजकोषीय घाटा − ब्याज भुगतान।"),
        AdvanceStudyEntry("ec_4", "in_economy", "Banking", "Nationalised Banks & RBI Milestones", "RBI व प्रमुख वित्तीय संस्थान", "RBI founded 1 Apr 1935 (Hilton Young Comm.), nationalised 1949. SBI formed 1955. 14 banks nationalised in 1969, 6 in 1980. NABARD: 12 July 1982 (Sivaraman Comm.). SEBI statutory: 1992.", "RBI स्थापना 1935 (राष्ट्रीयकरण 1949), SBI 1955, NABARD 1982, SEBI वैधानिक 1992।"),
        AdvanceStudyEntry("ec_5", "in_economy", "Inflation", "CPI, WPI & BoP Terms", "मुद्रास्फीति (CPI/WPI) व BoP", "RBI uses CPI (Combined, base 2012) for 4%±2% inflation target. WPI covers goods only (not services). Balance of Payments = Current Account + Capital Account.", "RBI लक्ष्य निर्धारण हेतु CPI (संयुक्त) का उपयोग करता है; WPI में सेवाएँ शामिल नहीं।"),

        // 8. General Science One-Liners, Formulas & ISRO Digest
        AdvanceStudyEntry("sc_1", "gen_sci_formulas", "Vitamins", "Vitamins & Deficiency Diseases", "विटामिन व कमी से होने वाले रोग", "A (Retinol): Night blindness; B1 (Thiamine): Beriberi; C (Ascorbic): Scurvy; D (Calciferol): Rickets; E (Tocopherol): Sterility; K (Phylloquinone): Poor clotting. Fat-soluble: A, D, E, K.", "A: रतौंधी, B1: बेरी-बेरी, C: स्कर्वी, D: रिकेट्स, K: रक्त का थक्का न जमना। वसा घुलनशील: A,D,E,K।"),
        AdvanceStudyEntry("sc_2", "gen_sci_formulas", "Chemistry", "Everyday Acids, Bases & Salts", "दैनिक अम्ल, क्षार व लवण", "Vinegar: Acetic acid; Lemon: Citric; Tamarind: Tartaric; Ant sting: Formic (Methanoic); Curd: Lactic. Baking Soda: NaHCO₃; Washing Soda: Na₂CO₃·10H₂O; Bleaching Powder: CaOCl₂.", "सिरका: एसीटिक, नींबू: सिट्रिक, चींटी: फॉर्मिक, दही: लैक्टिक; बेकिंग सोडा: NaHCO₃।"),
        AdvanceStudyEntry("sc_3", "gen_sci_formulas", "Physics", "Core SI Units & Laws", "प्रमुख SI मात्रक व नियम", "Force: Newton (F=ma); Work/Energy: Joule; Power: Watt; Pressure: Pascal; Charge: Coulomb; Resistance: Ohm (V=IR); Frequency: Hertz; Lens Power: Dioptre (1/f in m).", "बल: न्यूटन, कार्य/ऊर्जा: जूल, शक्ति: वॉट, दाब: पास्कल, प्रतिरोध: ओम, आवृत्ति: हर्ट्ज़।", "V = IR | P = VI | 1/f = 1/v − 1/u | KE = ½mv²"),
        AdvanceStudyEntry("sc_4", "gen_sci_formulas", "Biology", "Blood Groups & Human Systems", "रक्त समूह व मानव शरीर तंत्र", "O− = Universal Donor; AB+ = Universal Recipient. RBC lifespan ~120 days (spleen = graveyard). Normal BP: 120/80 mmHg. Longest bone: Femur; Smallest: Stapes (ear).", "O− सर्वदाता, AB+ सर्वग्राही। RBC जीवनकाल 120 दिन; सबसे बड़ी हड्डी फीमर, सबसे छोटी स्टेपीज़।"),
        AdvanceStudyEntry("sc_5", "gen_sci_formulas", "ISRO", "Landmark Indian Space Missions", "प्रमुख ISRO अंतरिक्ष मिशन", "Aryabhata (1975); Chandrayaan-1 (2008 — water on Moon); Mangalyaan (2013–14 — 1st attempt Mars); Chandrayaan-3 (23 Aug 2023 — Moon south pole soft landing, National Space Day); Aditya-L1 (Sun).", "चंद्रयान-3 (23 अगस्त 2023 — राष्ट्रीय अंतरिक्ष दिवस), आदित्य-L1 (सूर्य मिशन), मंगलयान (2013)।")
    )
}
