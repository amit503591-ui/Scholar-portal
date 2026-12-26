package com.example.data

import com.example.data.model.ExamFactTopic

object RssbRajasthanCatalog {
    val topics: List<ExamFactTopic> = listOf(
        ExamFactTopic(
            id = "rssb_rj_admin_symbols",
            subject = "State Special",
            topic = "RSSB Rajasthan: Administrative Setup & State Symbols",
            level = "State",
            examTags = listOf("RSSB", "RSMSSB", "CET", "Patwari", "VDO", "LDC", "RPSC"),
            facts = listOf(
                "Capital & High Court: Jaipur is the capital ('Pink City', founded 1727 by Sawai Jai Singh II); Rajasthan High Court sits at Jodhpur with a bench at Jaipur.",
                "State Symbols: State Bird — Godawan (Great Indian Bustard); State Animal — Chinkara (wildlife) & Camel (livestock, 2014); State Tree — Khejri; State Flower — Rohida; State Dance — Ghoomar; State Sport — Basketball.",
                "Legislature & Seats: Unicameral Vidhan Sabha with 200 seats; Lok Sabha — 25 seats; Rajya Sabha — 10 seats.",
                "Panchayati Raj Milestone: India's first three-tier Panchayati Raj system was inaugurated on 2 October 1959 at Bagdari village, Nagaur district (Rajasthan).",
                "Rajasthan Staff Selection Board (RSSB / RSMSSB): Established in 2014 with headquarters at Jaipur (Durgapura); conducts CET, Patwari, VDO, LDC, Junior Accountant, Lab Assistant, Pashu Parichar, Supervisor & IA exams."
            )
        ),
        ExamFactTopic(
            id = "rssb_rj_geography_rivers",
            subject = "State Special",
            topic = "RSSB Rajasthan Geography: Physiography, Rivers & Lakes",
            level = "State",
            examTags = listOf("RSSB", "CET", "Patwari", "VDO", "Forester", "RPSC"),
            facts = listOf(
                "4 Physiographic Divisions: Western Sandy Plains (Thar Desert), Aravalli Range & Hilly Region, Eastern Plains, and South-Eastern Hadoti Plateau (Mukundra & Vindhyan scarps).",
                "Aravalli Range: Runs SW–NE for ~692 km (~550 km in Rajasthan); highest peak is Guru Shikhar (1,722 m, Mount Abu, Sirohi); second highest is Ser (1,597 m).",
                "Major Rivers: Chambal (perennial, ravines, Gandhi Sagar/Rana Pratap Sagar/Jawahar Sagar/Kota Barrage); Luni (inland drainage, originates at Nag Pahar Ajmer, turns saline after Balotra); Banas ('Hope of the Forest'); Mahi (crosses Tropic of Cancer twice); Ghaggar (inland dead river).",
                "Saltwater Lakes: Sambhar (India's largest inland salt lake), Pachpadra (high NaCl quality), Didwana, Lunkaransar, Kuchaman.",
                "Freshwater Lakes & Canals: Jaisamand / Dhebar (largest artificial lake in Rajasthan), Pichola, Fateh Sagar, Rajsamand, Nakki (Mount Abu — highest), Pushkar (52 ghats), Indira Gandhi Nahar Pariyojana (IGNP — originates at Harike Barrage, 'Lifeline of Western Rajasthan')."
            )
        ),
        ExamFactTopic(
            id = "rssb_rj_history_dynasties",
            subject = "State Special",
            topic = "RSSB Rajasthan History: Rajput Dynasties, Battles & Integration",
            level = "State",
            examTags = listOf("RSSB", "CET", "Patwari", "VDO", "REET", "RPSC"),
            facts = listOf(
                "Mewar (Guhila / Sisodia): Bappa Rawal, Maharana Kumbha (built Kumbhalgarh Fort & Vijay Stambh after Sarangpur 1437), Rana Sanga (Battle of Khanwa 1527), Maharana Pratap (Battle of Haldighati, 18 June 1576; Battle of Dewair, 1582).",
                "Marwar (Rathore): Rao Jodha founded Jodhpur & Mehrangarh (1459); Rao Maldeo; Rao Chandrasen ('Forgotten Hero of Marwar').",
                "Amber / Jaipur (Kachhwaha): Man Singh I; Sawai Jai Singh II (founded Jaipur 1727, built 5 Jantar Mantar observatories — Jaipur, Delhi, Ujjain, Mathura, Varanasi).",
                "Major Ancient Civilizations: Kalibangan (Hanumangarh — ploughed field, fire altars, Ghaggar river), Ahar / Tambavati (Udaipur — copper smelting), Bairat (Jaipur — Ashokan Bhabru edict & Buddhist stupa), Ganeshwar (copper-age site, Kantli river).",
                "Integration of Rajasthan (7 Stages): Started 18 March 1948 with Matsya Union (Alwar, Bharatpur, Dholpur, Karauli); completed on 1 November 1956 (Rajasthan Day celebrated on 30 March 1949)."
            )
        ),
        ExamFactTopic(
            id = "rssb_rj_1857_movements",
            subject = "State Special",
            topic = "RSSB Rajasthan: Revolt of 1857, Peasant & Praja Mandal Movements",
            level = "State",
            examTags = listOf("RSSB", "CET", "LDC", "Patwari", "VDO", "REET"),
            facts = listOf(
                "6 Military Cantonments (1857): Nasirabad (first revolt in Rajasthan, 28 May 1857), Neemuch, Erinpura ('Chalo Dilli, Maro Firangi'), Deoli, Beawar, and Kherwara (Beawar & Kherwara did not revolt).",
                "Auwa Revolt (Pali): Led by Thakur Kushal Singh Champawat; defeated British & Jodhpur forces at Bithora (8 Sep 1857) and Chelawas ('Battle of Kala-Gora', 18 Sep 1857).",
                "Bijolia Peasant Movement (1897–1941): India's longest non-violent agrarian movement (44 years) in Mewar; led by Sadhu Sitaram Das, Vijay Singh Pathik (Bhup Singh), and Manikya Lal Verma.",
                "Other Agrarian & Tribal Movements: Begun (Ramnarayan Choudhary), Bundi/Barad (Nainuram Sharma), Neemuchana (1925); Bhagat Movement (Govind Guru, Mangarh Dham 1913); Eki Movement (Motilal Tejawat).",
                "Praja Mandals: Jaipur (1931, Karpoor Chandra Patni — revived 1936 by Jamnalal Bajaj), Marwar (1934, Jai Narayan Vyas), Mewar (1938, Manikya Lal Verma), Bikaner (1936, Magharam Vaidya — founded in Kolkata)."
            )
        ),
        ExamFactTopic(
            id = "rssb_rj_forts_architecture",
            subject = "State Special",
            topic = "RSSB Rajasthan Art & Culture: Forts, Temples & UNESCO Sites",
            level = "State",
            examTags = listOf("RSSB", "CET", "Patwari", "VDO", "LDC", "Pashu Parichar"),
            facts = listOf(
                "6 UNESCO Hill Forts (2013): Chittorgarh (largest fort, Vijay Stambh & Kirti Stambh), Kumbhalgarh (36 km 'Great Wall of India'), Ranthambore, Gagron (water fort / Jal Durg, Jhalawar), Amber (Jaipur), and Jaisalmer (Sonar Quila — yellow sandstone, 'Living Fort').",
                "Other UNESCO Sites: Keoladeo National Park (Bharatpur, 1985), Jantar Mantar Jaipur (2010), and Walled City of Jaipur (2019).",
                "Famous Forts: Mehrangarh (Jodhpur, Chidiya Tuk hill), Junagarh (Bikaner — land fort, built by Rai Singh), Nahargarh & Jaigarh (Jaipur — Jaivana cannon), Taragarh (Bundi & Ajmer), Lohagarh (Bharatpur — Suraj Mal).",
                "Iconic Monuments & Havelis: Hawa Mahal (Jaipur, 1799 by Sawai Pratap Singh, 953 jharokhas), Patwon ki Haveli & Salim Singh ki Haveli (Jaisalmer), Chand Baori stepwell (Abhaneri, Dausa).",
                "Famous Temples: Dilwara Jain Temples (Mount Abu, marble), Ranakpur Jain Temple (Pali, 1,444 unique pillars), Brahma Temple (Pushkar), Karni Mata Temple (Deshnoke, Bikaner), Eklingji (Kailashpuri, Udaipur)."
            )
        ),
        ExamFactTopic(
            id = "rssb_rj_folk_saints_fairs",
            subject = "State Special",
            topic = "RSSB Folk Dances, Lok Devtas, Saints & Major Fairs",
            level = "State",
            examTags = listOf("RSSB", "CET", "Pashu Parichar", "REET", "Patwari", "VDO"),
            facts = listOf(
                "Folk Dances: Ghoomar (state dance), Kalbelia (UNESCO Intangible Heritage, Gulabo Sapera), Terah Tali (Kamad tribe, 13 manjeeras), Bhavai (balancing pots), Kachhi Ghodi (Shekhawati, wooden horse), Gair (Mewar/Bhil), Chari (Kishangarh/Gujjar), Bam (Bharatpur-Alwar).",
                "Panch Pirs (5 Folk Deities): Pabuji (protector of camels/cattle), Ramdevji (Runicha/Ramdevra fair, Kamadiya sect), Gogaji (snake deity, Gogamedi), Mehaji Mangliya, and Hadbuji. (Note: Tejaji is revered widely but is NOT counted among the traditional Panch Pirs.)",
                "Bhakti Saints & Sects: Sant Jambhoji (Bishnoi sect — 29 rules, Khejarli heritage), Jasnathji (fire dance / Agni Nritya, Katariasar), Dadu Dayal ('Kabir of Rajasthan', Naraina), Meerabai ('Radha of Rajasthan', Merta).",
                "Major Fairs: Pushkar Fair (Kartik Purnima, Ajmer), Beneshwar Fair ('Kumbh of Tribals', Dungarpur — Som, Mahi, Jakham confluence), Khatushyamji Fair (Sikar), Karni Mata Fair (Deshnoke), Ramdevra Fair (Jaisalmer), Chandrabhaga Fair (Jhalrapatan).",
                "Festivals: Gangaur (Chaitra Shukla Tritiya), Teej (Shravana Shukla Tritiya, Jaipur), Desert Festival (Jaisalmer), Camel Festival (Bikaner), Marwar Festival (Jodhpur)."
            )
        ),
        ExamFactTopic(
            id = "rssb_rj_paintings_crafts",
            subject = "State Special",
            topic = "RSSB Rajasthan Paintings, Handicrafts & GI Tags",
            level = "State",
            examTags = listOf("RSSB", "CET", "Patwari", "LDC", "REET", "RPSC"),
            facts = listOf(
                "Painting Schools: Mewar (earliest, Chavand Ragamala), Kishangarh (Bani Thani by Nihal Chand — 'Mona Lisa of India'), Bundi (lush greenery, birds & animals), Kota (hunting scenes, queens hunting), Marwar (sand dunes, mango trees, Dhola-Maru), Jaipur (life-size portraits), Alwar (miniature ivory work).",
                "GI-Tagged Crafts: Blue Pottery (Jaipur — quartz glass glaze, Kripal Singh Shekhawat), Sanganeri & Bagru Hand-Block Print (Jaipur), Kota Doria (fine cotton-silk weave), Thewa Art (Pratapgarh — gold work on glass), Molela Clay/Terracotta Work (Rajsamand).",
                "Other Famous Crafts: Pokhran Pottery (Jaisalmer), Usta Art (Bikaner — gold embossing on camel hide), Phad Painting (Shahpura — Joshi family, scrolls of Pabuji/Devnarayanji), Bandhej/Leheriya (Jaipur/Jodhpur), Sojat Mehendi (Pali, GI tag).",
                "Stones & Jewellery: Makrana Marble (used in Taj Mahal & Victoria Memorial), Jaipur Kundan-Meenakari, Pratapgarh Thewa, Zari work.",
                "Musical Instruments: Kamaycha & Sarangi (stringed), Ravanhattha (associated with Pabuji Phad), Algoza (state folk instrument — double flute), Khartal & Nagada (percussion)."
            )
        ),
        ExamFactTopic(
            id = "rssb_rj_economy_minerals",
            subject = "State Special",
            topic = "RSSB Rajasthan Economy: Minerals, Energy, Crops & Institutions",
            level = "State",
            examTags = listOf("RSSB", "Junior Accountant", "CET", "Patwari", "VDO", "RPSC"),
            facts = listOf(
                "Mineral Monopoly / Leader: 'Museum of Minerals' — near-monopoly in Wollastonite, Jasper, Lead-Zinc (Zawar mines, Udaipur & Rampura Agucha, Bhilwara), Silver, Gypsum, Rock Phosphate (Jhamarkotra), and Sandstone/Marble.",
                "Copper & Petroleum: Khetri-Singhana (Copper belt); Western Rajasthan Barmer-Sanchore Basin (Mangala, Bhagyam, Aishwarya oil fields), Jaisalmer natural gas; Pachpadra Refinery & Petrochemical Complex.",
                "Energy Highlights: Bhadla Solar Park (world's largest solar park clusters), Rawatbhata Atomic Power Plant (Chittorgarh, Canada-assisted), Ramgarh Gas Power Project (Jaisalmer), Wind energy parks at Jaisalmer & Pratapgarh.",
                "Agricultural Dominance: Leading producer of Bajra (pearl millet), Mustard (rapeseed), Guar, Cumin (Jeera), Coriander, Fenugreek (Methi), and Isabgol; major centres include Nagaur (Methi), Ajmer (Rose), and Ganganagar ('Grain Basket of Rajasthan').",
                "Key State Bodies: RIICO (1969/1980 — industrial areas), RFC (1955 — industrial finance), RAJFED (co-op marketing), RHB (1970 — housing), RAJSICO (handicrafts/small industry)."
            )
        ),
        ExamFactTopic(
            id = "rssb_rj_polity_institutions",
            subject = "State Special",
            topic = "RSSB Rajasthan Polity: Governor, RPSC, SEC & Lokayukta",
            level = "State",
            examTags = listOf("RSSB", "CET", "Junior Accountant", "LDC", "VDO", "Patwari"),
            facts = listOf(
                "Governor (Art. 153–161): Constitutional head of the state, appointed by President; Gurmukh Nihal Singh was Rajasthan's first Governor (1956).",
                "Chief Minister & Council (Art. 163–164): Heeralal Shastri was first nominated CM (1949); Tikaram Paliwal was first elected CM (1952); Mohanlal Sukhadia served longest tenure (17 years).",
                "RPSC (Rajasthan Public Service Commission): Established August 1949, headquarters at Ajmer (shifted from Jaipur in 1956 on Satyanarayan Rao Committee recommendation); Chairman + 7 members.",
                "State Election Commission (SEC): Constituted July 1994 under Article 243K & 243ZA to conduct Panchayati Raj & Urban Local Body elections (single-member body).",
                "Lokayukta & Commissions: Rajasthan Lokayukta & Up-Lokayukta Act 1973 (I.D. Dua was first Lokayukta); Rajasthan State Human Rights Commission (formed 1999, operational 2000); State Information Commission (RTI 2005, Jaipur)."
            )
        ),
        ExamFactTopic(
            id = "rssb_rj_wildlife_ramsar",
            subject = "State Special",
            topic = "RSSB Rajasthan: Tiger Reserves, National Parks & Ramsar Sites",
            level = "State",
            examTags = listOf("RSSB", "Forester", "CET", "Pashu Parichar", "Patwari", "VDO"),
            facts = listOf(
                "3 National Parks: Ranthambore (Sawai Madhopur, tigers), Keoladeo Ghana (Bharatpur, UNESCO bird sanctuary — Siberian crane historically), and Mukundra Hills (Kota-Jhalawar).",
                "5 Tiger Reserves: Ranthambore (1973), Sariska (Alwar, 1978), Mukundra Hills (2013), Ramgarh Vishdhari (Bundi, 2022), and Dholpur-Karauli (2023).",
                "2 Ramsar Wetlands: Keoladeo Ghana National Park (1981 — one of India's first Ramsar sites) and Sambhar Lake (1990 — migratory flamingos).",
                "Key Wildlife Sanctuaries: Desert National Park (Jaisalmer-Barmer — Godawan & Wood Fossil Park at Akal), Tal Chhapar (Churu — Blackbuck), Mount Abu (Sirohi — jungle fowl & bamboo), Kumbhalgarh (four-horned antelope/wolves), Sita Mata (Pratapgarh — flying squirrel).",
                "Conservation Movements: Khejarli Massacre (1730, Jodhpur — Amrita Devi Bishnoi & 363 martyrs sacrificed lives to save Khejri trees)."
            )
        ),
        ExamFactTopic(
            id = "rssb_hindi_grammar_core",
            subject = "State Special",
            topic = "RSSB General Hindi (सामान्य हिंदी): High-Scoring Grammar Rules",
            level = "State",
            examTags = listOf("RSSB", "CET", "LDC", "Patwari", "VDO", "REET", "Junior Accountant"),
            facts = listOf(
                "Sandhi (संधि) Types: Swar Sandhi (Dirgha, Guna, Vriddhi, Yan, Ayadi), Vyanjan Sandhi (consonant change), and Visarg Sandhi (e.g., निः + बल = निर्बल, मनः + रथ = मनोरथ).",
                "Samas (समास) 6 Types: Avyayibhav (first word indeclinable, e.g., यथाशक्ति), Tatpurush (case-marker hidden), Karmadharaya (adjective-noun), Dvigu (first word numeral, e.g., त्रिभुज), Dvandva (both equal, e.g., माता-पिता), Bahuvrihi (third meaning, e.g., दशानन).",
                "Upsarg (Prefix) & Pratyay (Suffix): Upsarg attaches before the root word (प्र, परा, अप, सम्, वि), while Pratyay attaches after (Krit with verbs; Taddhit with nouns/adjectives).",
                "Tatsam vs Tadbhav: Tatsam are Sanskrit words used unchanged (अग्नि, दुग्ध, सूर्य); Tadbhav evolved into Hindi forms (आग, दूध, सूरज).",
                "High-Weightage Sections: Paryayvachi (synonyms), Vilom (antonyms), Shabd-Yugm (homophones like अलि-आलि), Vakyansh ke liye ek shabd, Vakya/Shabd Shuddhi & Muhavare."
            )
        ),
        ExamFactTopic(
            id = "rssb_pashu_parichar_computer",
            subject = "State Special",
            topic = "RSSB Pashu Parichar & IA: Livestock Breeds & Computer Basics",
            level = "State",
            examTags = listOf("RSSB", "Pashu Parichar", "IA", "LDC", "CET", "Patwari"),
            facts = listOf(
                "Cattle Breeds of Rajasthan: Gir/Renda (milch, Ajmer-Bhilwara), Rathi ('Kamdhenu of Rajasthan', Bikaner-Ganganagar), Tharparkar (arid West), Nagauri (strong draught), Kankrej (dual-purpose), Mewati & Malvi.",
                "Buffalo, Sheep & Goat Breeds: Buffalo — Murrah (highest fat/milk), Jafarabadi, Surti. Sheep — Chokla ('Merino of India'), Marwari, Magra, Jaisalmeri, Sonadi. Goat — Sirohi, Jakhrana, Barbari, Jamunapari.",
                "Camel & Animal Facts: Famous camel breeds — Bikaneri, Jaisalmeri, Nachna; National Research Centre on Camel (Jorbeer, Bikaner); Central Sheep & Wool Research Institute (Avikanagar, Malpura).",
                "Livestock Diseases & Vaccines: FMD (Foot & Mouth Disease — viral), Anthrax (bacterial, zoonotic), HS (Hemorrhagic Septicemia), Brucellosis, Lumpy Skin Disease (LSD — capripox virus).",
                "RSSB Computer (LDC/Patwari/IA/CET): MS Excel formulas (=SUM, =AVERAGE, =IF, =VLOOKUP), Word Mail Merge, PowerPoint slide transitions, DBMS Primary/Foreign Key, LAN/MAN/WAN, IPv4 (32-bit) vs IPv6 (128-bit), Phishing & Firewall."
            )
        )
    )

    val papers: List<PastQuestionPaper> = listOf(
        PastQuestionPaper(
            id = "rssb_patwari_vdo_pyq",
            examName = "RSSB Patwari / VDO (Rajasthan) Archive",
            year = "2021–2024",
            scope = "State",
            subject = "Rajasthan GK, History, Polity & Computer",
            positiveMarks = 2f,
            negativeMarks = 0.66f,
            questions = listOf(
                PastPaperQuestion(1, "Which fort in Rajasthan is known as 'Sonar Quila' and is one of the largest living forts in the world?", listOf("Mehrangarh", "Jaisalmer Fort", "Junagarh", "Amber Fort"), 1, "Jaisalmer Fort, built in yellow sandstone by Rawal Jaisal (1156 CE), glows golden in sunlight."),
                PastPaperQuestion(2, "The Battle of Haldighati (1576) was fought between Maharana Pratap and the Mughal army commanded by:", listOf("Bairam Khan", "Man Singh I of Amber", "Raja Todar Mal", "Abul Fazl"), 1, "Fought on 18 June 1576; Man Singh I led Emperor Akbar's army against Maharana Pratap."),
                PastPaperQuestion(3, "Which river of Rajasthan crosses the Tropic of Cancer twice?", listOf("Chambal", "Banas", "Mahi", "Luni"), 2, "Mahi enters Rajasthan from MP, flows through Banswara/Dungarpur, crosses the Tropic of Cancer twice, and enters Gujarat."),
                PastPaperQuestion(4, "Where was India's first three-tier Panchayati Raj system inaugurated on 2 October 1959?", listOf("Sikar", "Nagaur (Bagdari)", "Jaipur", "Ajmer"), 1, "PM Jawaharlal Nehru inaugurated Panchayati Raj at Bagdari village, Nagaur district, Rajasthan."),
                PastPaperQuestion(5, "Kalibangan, an Indus Valley site showing ploughed fields and fire altars, lies on the bank of which ancient river?", listOf("Luni", "Ghaggar", "Chambal", "Sabarmati"), 1, "Kalibangan (Hanumangarh district) lies on the banks of the ancient Ghaggar/Saraswati river."),
                PastPaperQuestion(6, "Which folk deity (Lok Devta) of Rajasthan is NOT traditionally counted among the 'Panch Pirs'?", listOf("Pabuji", "Ramdevji", "Gogaji", "Tejaji"), 3, "The traditional Panch Pirs are Pabuji, Ramdevji, Gogaji, Mehaji, and Hadbuji."),
                PastPaperQuestion(7, "In which year was the Rajasthan Staff Selection Board (RSSB/RSMSSB) established?", listOf("2010", "2012", "2014", "2016"), 2, "RSSB (originally RSMSSB) was established in 2014 with headquarters at Jaipur (Durgapura)."),
                PastPaperQuestion(8, "Which painting school of Rajasthan is famous for the iconic 'Bani Thani' artwork?", listOf("Bundi", "Kishangarh", "Kota", "Alwar"), 1, "Bani Thani was painted by Nihal Chand under Sawant Singh (Nagari Das) in the Kishangarh school.")
            )
        ),
        PastQuestionPaper(
            id = "rssb_cet_archive_pyq",
            examName = "RSSB CET (Grad & 12th Level) Practice Set",
            year = "2023–2024",
            scope = "State",
            subject = "Rajasthan GK, Science, Hindi & Reasoning",
            positiveMarks = 2f,
            negativeMarks = 0f,
            questions = listOf(
                PastPaperQuestion(1, "Which is the highest peak of the Aravalli Range in Rajasthan?", listOf("Ser", "Achalgarh", "Guru Shikhar", "Dilwara"), 2, "Guru Shikhar at Mount Abu (Sirohi) stands at 1,722 metres — highest peak of the Aravallis."),
                PastPaperQuestion(2, "The UNESCO Intangible Cultural Heritage folk dance 'Kalbelia' is associated with which artist?", listOf("Allah Jilai Bai", "Gulabo Sapera", "Gavri Devi", "Mangi Bai"), 1, "Gulabo Sapera popularized Kalbelia dance globally; inscribed by UNESCO in 2010."),
                PastPaperQuestion(3, "Which salt lake of Rajasthan is India's largest inland saline wetland?", listOf("Pachpadra", "Sambhar", "Didwana", "Lunkaransar"), 1, "Sambhar Lake is India's largest inland salt lake and a designated Ramsar site (1990)."),
                PastPaperQuestion(4, "The 'Bijolia Peasant Movement' (1897–1941) took place in which princely state?", listOf("Marwar", "Mewar", "Jaipur", "Bikaner"), 1, "Bijolia was a first-class estate of Mewar; led by Vijay Singh Pathik and Manikya Lal Verma."),
                PastPaperQuestion(5, "Who is credited as the first elected Chief Minister of Rajasthan (1952)?", listOf("Heeralal Shastri", "Tikaram Paliwal", "Mohanlal Sukhadia", "Jai Narayan Vyas"), 1, "Heeralal Shastri was first nominated CM (1949); Tikaram Paliwal was first elected CM (1952)."),
                PastPaperQuestion(6, "Identify the Samas in the Hindi word 'यथाशक्ति':", listOf("Dvigu", "Dvandva", "Avyayibhav", "Bahuvrihi"), 2, "यथाशक्ति (शक्ति के अनुसार) has an indeclinable prefix 'यथा', making it Avyayibhav Samas."),
                PastPaperQuestion(7, "Which district of Rajasthan hosts the world-famous Bhadla Solar Park?", listOf("Jaisalmer", "Phalodi / Jodhpur belt", "Udaipur", "Alwar"), 1, "Bhadla Solar Park lies in the Phalodi/Jodhpur arid belt — one of the world's largest solar hubs."),
                PastPaperQuestion(8, "How many total seats are there in the Rajasthan Legislative Assembly (Vidhan Sabha)?", listOf("180", "200", "224", "250"), 1, "Rajasthan has a unicameral Vidhan Sabha with 200 elected constituencies (25 LS, 10 RS).")
            )
        ),
        PastQuestionPaper(
            id = "rssb_ldc_clerk_pyq",
            examName = "RSSB LDC / Clerk Grade-II Archive",
            year = "2018–2024",
            scope = "State",
            subject = "Rajasthan GK, Hindi, English & Computer",
            positiveMarks = 1f,
            negativeMarks = 0.33f,
            questions = listOf(
                PastPaperQuestion(1, "Who founded the city of Jaipur in 1727?", listOf("Raja Man Singh I", "Sawai Jai Singh II", "Sawai Pratap Singh", "Mirza Raja Jai Singh"), 1, "Sawai Jai Singh II founded Jaipur in 1727 with Vidyadhar Bhattacharya as chief architect."),
                PastPaperQuestion(2, "Which craft from Pratapgarh (Rajasthan) involves intricate gold artwork fused on colored glass?", listOf("Blue Pottery", "Thewa Art", "Usta Art", "Meenakari"), 1, "Thewa art is a GI-tagged heritage craft practiced by the Soni family of Pratapgarh."),
                PastPaperQuestion(3, "Which shortcut opens 'Find and Replace' in Microsoft Word?", listOf("Ctrl + F", "Ctrl + H", "Ctrl + R", "Ctrl + G"), 1, "Ctrl + H opens Find & Replace; Ctrl + F opens Find."),
                PastPaperQuestion(4, "In Hindi grammar, the Sandhi-Vichchhed of 'मनोरथ' is:", listOf("मन + रथ", "मनो + रथ", "मनः + रथ", "मन् + रथ"), 2, "मनः + रथ = मनोरथ is a classic Visarg Sandhi rule."),
                PastPaperQuestion(5, "Where is the Rajasthan Public Service Commission (RPSC) headquartered?", listOf("Jaipur", "Jodhpur", "Ajmer", "Udaipur"), 2, "RPSC is headquartered at Ajmer (shifted there in 1956)."),
                PastPaperQuestion(6, "Which fort in Rajasthan is classified as a classic 'Jal Durg' (Water Fort)?", listOf("Junagarh Fort", "Gagron Fort", "Jaisalmer Fort", "Nahargarh Fort"), 1, "Gagron Fort (Jhalawar) stands at the confluence of the Kali Sindh and Ahu rivers."),
                PastPaperQuestion(7, "Choose the correct synonym of 'Benevolent':", listOf("Cruel", "Kind-hearted", "Stingy", "Careless"), 1, "Benevolent means well-meaning and kindly.")
            )
        ),
        PastQuestionPaper(
            id = "rssb_pashu_parichar_pyq",
            examName = "RSSB Pashu Parichar (Animal Attendant) Set",
            year = "2024",
            scope = "State",
            subject = "Animal Husbandry & Rajasthan GK",
            positiveMarks = 1f,
            negativeMarks = 0.25f,
            questions = listOf(
                PastPaperQuestion(1, "Which sheep breed of Rajasthan is popularly called the 'Merino of India'?", listOf("Marwari", "Chokla", "Sonadi", "Jaisalmeri"), 1, "Chokla (Shekhawati region) produces fine-quality carpet/apparel wool, earning the title 'Merino of India'."),
                PastPaperQuestion(2, "Where is the National Research Centre on Camel located in Rajasthan?", listOf("Jaisalmer", "Bikaner (Jorbeer)", "Barmer", "Nagaur"), 1, "NRCC was established at Jorbeer, Bikaner in 1984."),
                PastPaperQuestion(3, "Which cattle breed is hailed as the 'Kamdhenu of Rajasthan'?", listOf("Nagauri", "Rathi", "Malvi", "Mewati"), 1, "Rathi cattle (Bikaner, Ganganagar & Hanumangarh) are prized for high milk yield in arid conditions."),
                PastPaperQuestion(4, "The Central Sheep & Wool Research Institute (CSWRI) is located at:", listOf("Avikanagar (Malpura)", "Pushkar", "Bassi", "Pali"), 0, "CSWRI (ICAR) is situated at Avikanagar, Tonk district, Rajasthan."),
                PastPaperQuestion(5, "Foot and Mouth Disease (FMD) in cattle is caused by a:", listOf("Bacterium", "Virus", "Fungus", "Protozoan"), 1, "FMD is a highly contagious viral disease affecting cloven-hoofed animals."),
                PastPaperQuestion(6, "Which Rajasthan fair is also known as the 'Kumbh of Tribals' (Bhils)?", listOf("Pushkar Fair", "Beneshwar Fair", "Ramdevra Fair", "Kaila Devi Fair"), 1, "Beneshwar Fair (Dungarpur) is held on Magha Purnima at the Som–Mahi–Jakham confluence."),
                PastPaperQuestion(7, "In which year was Camel declared the State Livestock Animal of Rajasthan?", listOf("2010", "2014", "2016", "2019"), 1, "The Camel was notified as Rajasthan's state livestock animal in September 2014.")
            )
        ),
        PastQuestionPaper(
            id = "rssb_jr_accountant_lab_pyq",
            examName = "RSSB Jr. Accountant / Lab Assistant GK Set",
            year = "2022–2024",
            scope = "State",
            subject = "Rajasthan Polity, Economy & Wildlife",
            positiveMarks = 3f,
            negativeMarks = 1f,
            questions = listOf(
                PastPaperQuestion(1, "Which place in Rajasthan holds massive rock phosphate reserves?", listOf("Khetri", "Jhamarkotra (Udaipur)", "Zawar", "Makrana"), 1, "Jhamarkotra (Udaipur) is India's largest rock phosphate deposit."),
                PastPaperQuestion(2, "Which was the 5th Tiger Reserve notified in Rajasthan (2023)?", listOf("Sariska", "Ramgarh Vishdhari", "Dholpur–Karauli", "Mukundra Hills"), 2, "Dholpur–Karauli Tiger Reserve became Rajasthan's 5th tiger reserve after Ramgarh Vishdhari (4th)."),
                PastPaperQuestion(3, "Under which Constitutional Article does the Rajasthan State Election Commission conduct Panchayat elections?", listOf("Article 324", "Article 243K", "Article 280", "Article 165"), 1, "Article 243K governs Panchayati Raj elections; Article 243ZA governs municipal elections."),
                PastPaperQuestion(4, "Who was the first Lokayukta of Rajasthan?", listOf("I.D. Dua", "K.S. Siddhu", "S.S. Kothari", "M.B. Sharma"), 0, "Justice I.D. Dua became Rajasthan's first Lokayukta under the 1973 Act."),
                PastPaperQuestion(5, "In which sanctuary of Rajasthan is the 'Flying Squirrel' (उड़न गिलहरी) famously found?", listOf("Tal Chhapar", "Sita Mata Sanctuary", "Desert National Park", "Keoladeo"), 1, "Sita Mata Wildlife Sanctuary (Pratapgarh) is known for the Indian giant flying squirrel and teak forests."),
                PastPaperQuestion(6, "Which district of Rajasthan leads in historic copper mines (Khetri–Singhana belt)?", listOf("Alwar", "Jhunjhunu / Neem Ka Thana belt", "Ajmer", "Sirohi"), 1, "The Khetri–Singhana copper complex is Rajasthan's premier copper-producing belt."),
                PastPaperQuestion(7, "Amrita Devi Bishnoi and 363 villagers sacrificed their lives in 1730 to protect which tree?", listOf("Rohida", "Khejri", "Neem", "Peepal"), 1, "The Khejarli movement in Jodhpur protected Khejri trees (Rajasthan's state tree).")
            )
        ),
        PastQuestionPaper(
            id = "rssb_reet_3rd_grade_pyq",
            examName = "RSSB REET / 3rd Grade Teacher Rajasthan GK",
            year = "2023",
            scope = "State",
            subject = "Rajasthan Heritage, History & Geography",
            positiveMarks = 2f,
            negativeMarks = 0.66f,
            questions = listOf(
                PastPaperQuestion(1, "Who composed the famous medieval Rajasthani bhakti hymns dedicated to Lord Krishna from Merta?", listOf("Dadu Dayal", "Meerabai", "Jambhoji", "Gavri Bai"), 1, "Meerabai, born in Kudki (Merta region), is celebrated as the 'Radha of Rajasthan'."),
                PastPaperQuestion(2, "Which city's walled heritage core was inscribed on the UNESCO World Heritage list in 2019?", listOf("Udaipur", "Jodhpur", "Jaipur", "Jaisalmer"), 2, "The Walled City of Jaipur received UNESCO World Heritage status in July 2019."),
                PastPaperQuestion(3, "Which fort houses the massive 'Jaivana' cannon on wheels?", listOf("Amber Fort", "Jaigarh Fort", "Nahargarh Fort", "Chittorgarh Fort"), 1, "Jaigarh Fort (Jaipur) preserves Jaivana, once the world's largest wheeled cannon."),
                PastPaperQuestion(4, "Who led the Eki Movement among the Bhil and Garasia tribes of southern Rajasthan?", listOf("Govind Guru", "Motilal Tejawat", "Vijay Singh Pathik", "Manikya Lal Verma"), 1, "Motilal Tejawat launched the Eki Movement in 1921 against excessive taxes and forced labour."),
                PastPaperQuestion(5, "In which district is the famous Ranakpur Jain Temple (1,444 carved marble pillars) located?", listOf("Sirohi", "Pali", "Udaipur", "Rajsamand"), 1, "Built in the 15th century by Dharna Shah under Maharana Kumbha in Pali district."),
                PastPaperQuestion(6, "Which district is called the 'Grain Basket of Rajasthan' due to canal irrigation?", listOf("Barmer", "Sri Ganganagar", "Churu", "Jalore"), 1, "Gang Canal and IGNP transformed Sri Ganganagar into Rajasthan's leading wheat/foodgrain hub.")
            )
        )
    )
}
