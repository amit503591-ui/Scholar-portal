package com.example.data

/**
 * Tier-3 advanced bilingual content catalog (10 new packs, 50 EN + हिंदी entries,
 * and 20 graded bilingual MCQs). Together with Tiers 1 & 2, powers 36 packs,
 * 200 bilingual notes, and 60 graded MCQs automatically across all exam flows.
 */
object AdvanceTierThreeCatalog {

    val packs: List<AdvancePackMeta> = listOf(
        AdvancePackMeta(
            "rj_tourism_circuits", AdvancePackDomain.RAJASTHAN,
            "Rajasthan Circuits, Forts & Fairs", "राजस्थान पर्यटन परिपथ व मेले",
            "Tourism circuits, 6 UNESCO hill forts, fairs & GI crafts",
            "पर्यटन परिपथ, 6 UNESCO दुर्ग, प्रमुख मेले व GI हस्तशिल्प"
        ),
        AdvancePackMeta(
            "in_art_unesco", AdvancePackDomain.NATIONAL,
            "India Art, Culture & UNESCO", "भारतीय कला, संस्कृति व UNESCO",
            "Classical dances, music, temples, folk theatre & heritage",
            "शास्त्रीय नृत्य, संगीत, मंदिर शैली, लोकनाट्य व विरासत"
        ),
        AdvancePackMeta(
            "defence_space_drdo", AdvancePackDomain.NATIONAL,
            "Defence, Missiles & DRDO–ISRO", "रक्षा, मिसाइल व DRDO–ISRO",
            "Missiles, military exercises, PSLV/LVM3 & nuclear plants",
            "मिसाइल प्रणाली, युद्धाभ्यास, रॉकेट व परमाणु संयंत्र"
        ),
        AdvancePackMeta(
            "env_conventions_deep", AdvancePackDomain.EXAM_REF,
            "Env Conventions & Acts Deep", "पर्यावरण सम्मेलन व अधिनियम",
            "COP, Montreal, Ramsar, Wildlife Act, EPA & IUCN terms",
            "रामसर, मॉन्ट्रियल, पेरिस, वन्यजीव अधिनियम व IUCN"
        ),
        AdvancePackMeta(
            "sports_olympics_cups", AdvancePackDomain.EXAM_REF,
            "Sports, Olympics & Trophies", "खेल, ओलंपिक व प्रमुख ट्रॉफी",
            "Olympics, Asian Games, Grand Slams, cups & terms",
            "ओलंपिक, एशियाई खेल, ग्रैंड स्लैम, कप व शब्दावली"
        ),
        AdvancePackMeta(
            "di_caselet_vault", AdvancePackDomain.LANG_QUANT,
            "DI & Caselet Worked Vault", "डेटा व्याख्या (DI) व केसलेट",
            "Pie/Bar/Line/Table tricks, Venn caselets & speed ratio",
            "पाई, बार, लाइन, तालिका व वेन केसलेट ट्रिक्स"
        ),
        AdvancePackMeta(
            "cyber_cloud_digital", AdvancePackDomain.TECH_LIBRARY,
            "Cyber, Cloud & Digital India", "साइबर सुरक्षा, क्लाउड व डिजिटल इंडिया",
            "Malware, encryption, cloud, IPv6, UPI/ONDC/DigiLocker",
            "मैलवेयर, एन्क्रिप्शन, क्लाउड, IPv6 व डिजिटल स्टैक"
        ),
        AdvancePackMeta(
            "blis_sources_biblio", AdvancePackDomain.TECH_LIBRARY,
            "BLIS Sources & Bibliometrics", "BLIS सूचना स्रोत व बिब्लियोमेट्रिक्स",
            "Primary/secondary sources, CAS/SDI, citations & laws",
            "स्रोत प्रकार, CAS/SDI, उद्धरण शैली व ग्रंथमिति नियम"
        ),
        AdvancePackMeta(
            "assertion_match_bank", AdvancePackDomain.EXAM_REF,
            "Assertion–Reason & Trap Bank", "कथन–कारण व मिलान ट्रिक बैंक",
            "Elimination logic for RAS, CET Grad, SSC & NTPC traps",
            "RAS, CET व SSC स्तरीय बहु-कथन विलोपन तकनीक"
        ),
        AdvancePackMeta(
            "interview_dv_handbook", AdvancePackDomain.TECH_LIBRARY,
            "Interview, GD & DV Handbook", "साक्षात्कार, GD व दस्तावेज़ सत्यापन",
            "STAR intro, Rajasthan panel Q&A, GD & DV checklist",
            "परिचय, राजस्थान पैनल प्रश्न, GD व DV चेकलिस्ट"
        )
    )

    val entries: List<AdvanceStudyEntry> = listOf(
        // 1. Rajasthan Tourism Circuits, Forts & Fairs (5)
        AdvanceStudyEntry(
            "rtc_1", "rj_tourism_circuits", "Circuits",
            "Major Tourism Circuits of Rajasthan", "राजस्थान के प्रमुख पर्यटन परिपथ",
            "Desert Circuit (Jodhpur–Jaisalmer–Bikaner–Barmer), Mewar (Udaipur–Chittor–Kumbhalgarh), Dhundhar (Jaipur–Amber–Dausa), Shekhawati (Sikar–Jhunjhunu–Churu havelis), Hadoti (Kota–Bundi–Jhalawar), Vagad (Dungarpur–Banswara).",
            "मरु, मेवाड़, ढूंढाड़, शेखावाटी, हाड़ौती, वागड़ व बृज-मेवात परिपथ। पर्यटन का आदर्श वाक्य: 'पधारो म्हारे देश'।"
        ),
        AdvanceStudyEntry(
            "rtc_2", "rj_tourism_circuits", "UNESCO",
            "6 UNESCO Hill Forts of Rajasthan (2013)", "राजस्थान के 6 UNESCO पहाड़ी दुर्ग",
            "Mnemonic 'Chiku–Gajar–Aam': Chittorgarh, Kumbhalgarh (2nd longest wall in world ~36 km), Gagron (Jhalawar — Jaldurg), Jaisalmer (Sonar Qila — yellow sandstone), Ranthambore (Sawai Madhopur), Amber (Jaipur).",
            "ट्रिक 'चीकू-गाजर-आम': चित्तौड़गढ़, कुंभलगढ़, गागरोन (जलदुर्ग), जैसलमेर (सोनार किला), रणथंभौर व आमेर।"
        ),
        AdvanceStudyEntry(
            "rtc_3", "rj_tourism_circuits", "Fairs",
            "Top Fairs & Cattle Melas", "प्रमुख मेले व पशु मेले",
            "Pushkar Fair (Ajmer, Kartik Purnima), Desert Festival (Jaisalmer), Karni Mata (Deshnok, Bikaner), Khatu Shyamji (Sikar), Beneshwar Fair (Dungarpur — Kumbh of Tribals), Nagaur & Tilwara Cattle Fairs.",
            "पुष्कर मेला (कार्तिक पूर्णिमा), बेणेश्वर (आदिवासियों का कुंभ), करणी माता (देशनोक), खाटूश्यामजी व नागौर पशु मेला।"
        ),
        AdvanceStudyEntry(
            "rtc_4", "rj_tourism_circuits", "Folk Art",
            "Folk Dances & Traditional Instruments", "लोकनृत्य व प्रमुख वाद्ययंत्र",
            "Dances: Ghoomar (state), Kalbeliya (UNESCO 2010 — Gulabo Sapera), Bhavai (balanced pots), Terah Taali (Kamad women, Ramdevji), Gair & Gavari (Bhil). Instruments: Ravanahatha (string), Kamaycha, Khartal, Algoza (state instrument).",
            "नृत्य: घूमर, कालबेलिया (UNESCO), भवाई, तेरहताली। राज्य वाद्ययंत्र: अलगोजा। रावणहत्था, कमायचा व खड़ताल।"
        ),
        AdvanceStudyEntry(
            "rtc_5", "rj_tourism_circuits", "GI Map",
            "District Craft & Heritage Hotspots", "ज़िला-वार प्रमुख शिल्प व पहचान",
            "Makrana Marble (Didwana-Kuchaman/Nagaur), Sanganeri/Bagru Print (Jaipur), Ajrakh Print (Barmer), Thewa Art (Pratapgarh), Kota Doria (Kota), Pichwai (Nathdwara), Jutti/Mojari (Jodhpur/Jaipur).",
            "मकराना संगमरमर, अजरख प्रिंट (बाड़मेर), थेवा (प्रतापगढ़), कोटा डोरिया, पिछवाई (नाथद्वारा) व मोजड़ी।"
        ),

        // 2. India Art, Culture & UNESCO Heritage (5)
        AdvanceStudyEntry(
            "iau_1", "in_art_unesco", "Dance",
            "8 Classical Dances & Origin States", "भारत के 8 शास्त्रीय नृत्य व राज्य",
            "Bharatanatyam (Tamil Nadu), Kathak (North India/UP), Kathakali & Mohiniyattam (Kerala), Kuchipudi (Andhra Pradesh), Odissi (Odisha), Manipuri (Manipur), Sattriya (Assam — 2000).",
            "भरतनाट्यम (TN), कथक (UP), कथकली व मोहिनीअट्टम (केरल), कुचिपुड़ी (AP), ओडिसी, मणिपुरी, सत्रिया (असम)।"
        ),
        AdvanceStudyEntry(
            "iau_2", "in_art_unesco", "Music",
            "Hindustani vs Carnatic Music", "हिंदुस्तानी बनाम कर्नाटक संगीत",
            "Hindustani (North India): Persian influence, gharanas (Gwalior, Kirana, Jaipur-Atrauli), instruments (Sitar, Tabla, Sarod). Carnatic (South India): Kriti-based, Trinity (Tyagaraja, Muthuswami Dikshitar, Syama Sastri), Mridangam & Veena.",
            "हिंदुस्तानी (उत्तर): घराना परंपरा, सितार-तबला। कर्नाटक (दक्षिण): कृति प्रधान, त्यागराज आदि त्रिमूर्ति।"
        ),
        AdvanceStudyEntry(
            "iau_3", "in_art_unesco", "Temples",
            "Nagara, Dravida & Vesara Styles", "मंदिर स्थापत्य: नागर, द्रविड़ व बेसर",
            "Nagara (North): Curvilinear Shikhara, no boundary wall (Khajuraho, Konark Sun Temple). Dravida (South): Pyramid Vimana & tall Gopuram gateway (Brihadeeswarar, Meenakshi). Vesara (Deccan): Hybrid of both (Hoysala temples).",
            "नागर (उत्तर — शिखर), द्रविड़ (दक्षिण — विमान व गोपुरम), बेसर (दक्कन — मिश्रित शैली)।"
        ),
        AdvanceStudyEntry(
            "iau_4", "in_art_unesco", "Theatre",
            "Famous Folk Theatres of India", "प्रमुख भारतीय लोकनाट्य",
            "Tamasha (Maharashtra), Yakshagana (Karnataka), Jatra (West Bengal/Odisha), Bhavai (Gujarat), Nautanki (UP), Swang (Haryana), Khyal & Rammat (Rajasthan), Bhand Pather (J&K).",
            "तमाशा (महाराष्ट्र), यक्षगान (कर्नाटक), जात्रा (बंगाल), नौटंकी (UP), स्वांग (हरियाणा), ख्याल व रम्मत (राजस्थान)।"
        ),
        AdvanceStudyEntry(
            "iau_5", "in_art_unesco", "UNESCO",
            "Landmark UNESCO Sites & Intangible List", "प्रमुख UNESCO विरासत व अमूर्त सूची",
            "First Indian sites (1983): Ajanta, Ellora, Agra Fort, Taj Mahal. Mixed site: Khangchendzonga (Sikkim). Intangible Heritage highlights: Kumbh Mela, Durga Puja, Garba (Gujarat, 2023), Vedic Chanting, Kalbeliya.",
            "1983 प्रथम: अजंता, एलोरा, आगरा किला, ताजमहल। मिश्रित: कंचनजंगा। अमूर्त: गरबा (2023), दुर्गा पूजा, कुंभ, कालबेलिया।"
        ),

        // 3. Defence, Missiles, Exercises & DRDO–ISRO (5)
        AdvanceStudyEntry(
            "dsd_1", "defence_space_drdo", "Missiles",
            "IGMDP & BrahMos Missile Series", "भारत की प्रमुख मिसाइल प्रणाली (DRDO)",
            "IGMDP ('PATNA' by APJ Abdul Kalam): Prithvi (SRBM), Agni (IRBM/ICBM), Trishul (SAM), Nag (Anti-tank), Akash (SAM). BrahMos: India–Russia supersonic cruise missile (Mach ~2.8–3, named after Brahmaputra & Moskva).",
            "ट्रिक 'PATNA': पृथ्वी, अग्नि, त्रिशूल, नाग (टैंक रोधी), आकाश। ब्रह्मोस: भारत–रूस सुपरसोनिक क्रूज़ मिसाइल।"
        ),
        AdvanceStudyEntry(
            "dsd_2", "defence_space_drdo", "Exercises",
            "Top Joint Military Exercises", "प्रमुख संयुक्त सैन्य अभ्यास",
            "Yudh Abhyas & Vajra Prahar (India–USA), Shakti / Varuna / Garuda (France), Surya Kiran (Nepal), Indra (Russia), Dharma Guardian & Malabar (Japan/Quad), Mitra Shakti (Sri Lanka), Kazind (Kazakhstan).",
            "वज्र प्रहार (USA), गरुड़/वरुण (फ्रांस), सूर्यकिरण (नेपाल), धर्म गार्जियन (जापान), मालाबार (Quad), मित्र शक्ति (श्रीलंका)।"
        ),
        AdvanceStudyEntry(
            "dsd_3", "defence_space_drdo", "Rockets",
            "ISRO Launch Vehicles Compared", "ISRO के प्रमुख प्रक्षेपण यान",
            "PSLV (Workhorse — 4 stages solid/liquid, used for Chandrayaan-1 & Mangalyaan); GSLV Mk-II (3 stages with cryogenic upper stage); LVM3/GSLV Mk-III ('Bahubali' — used for Chandrayaan-3 & Gaganyaan); SSLV (small satellites).",
            "PSLV (4 चरण — मंगलयान), LVM3 (बाहुबली — चंद्रयान-3 व गगनयान), SSLV (लघु उपग्रह)।"
        ),
        AdvanceStudyEntry(
            "dsd_4", "defence_space_drdo", "Missions",
            "Flagship Space & Ocean Missions", "प्रमुख अंतरिक्ष व समुद्र मिशन",
            "Chandrayaan-3 (2023, Shiv Shakti Point), Aditya-L1 (Sun observation at Lagrange Point L1), XPoSat (X-ray polarimetry), Gaganyaan (India's human spaceflight), Samudrayaan (Matsya 6000 deep-sea vehicle).",
            "चंद्रयान-3 (शिव शक्ति बिंदु), आदित्य-L1 (सूर्य), गगनयान (मानव मिशन), समुद्रयान (मत्स्य 6000)।"
        ),
        AdvanceStudyEntry(
            "dsd_5", "defence_space_drdo", "Nuclear",
            "Nuclear Power Plants in India", "भारत के प्रमुख परमाणु ऊर्जा संयंत्र",
            "Tarapur (Maharashtra — 1st, 1969), Rawatbhata (Rajasthan, Kota/Chittorgarh), Kaiga (Karnataka), Kakrapar (Gujarat), Narora (UP), Kalpakkam & Kudankulam (Tamil Nadu).",
            "तारापुर (प्रथम, महाराष्ट्र), रावतभाटा (राजस्थान), कैगा (कर्नाटक), काकरापार (गुजरात), नरोरा (UP), कुडनकुलम (TN)।"
        ),

        // 4. Environment Conventions, Acts & Protected Areas Deep Pack (5)
        AdvanceStudyEntry(
            "ecd_1", "env_conventions_deep", "Summits",
            "Global Climate Summits Chronology", "प्रमुख वैश्विक पर्यावरण सम्मेलन",
            "Stockholm (1972 → UNEP born) → Rio Earth Summit (1992 → Agenda 21, UNFCCC, CBD) → Kyoto Protocol (1997, binding GHG targets) → Paris Agreement (2015, keep warming < 2°C / 1.5°C).",
            "स्टॉकहोम (1972), रियो (1992 — एजेंडा 21), क्योटो (1997 — ग्रीनहाउस गैस), पेरिस समझौता (2015 — 1.5°C लक्ष्य)।"
        ),
        AdvanceStudyEntry(
            "ecd_2", "env_conventions_deep", "Ozone",
            "Montreal Protocol & Kigali Amendment", "मॉन्ट्रियल प्रोटोकॉल व किगाली संशोधन",
            "Montreal Protocol (16 Sep 1987) phased out ozone-depleting CFCs (16 Sep = World Ozone Day). Kigali Amendment (2016) targets HFCs to curb warming. Minamata Convention (2013) targets Mercury.",
            "मॉन्ट्रियल (16 सितं. 1987 — CFC पर रोक), किगाली (HFC), मिनामाता सम्मेलन (पारा/Mercury नियंत्रण)।"
        ),
        AdvanceStudyEntry(
            "ecd_3", "env_conventions_deep", "Acts",
            "Key Indian Environmental Acts", "भारत के प्रमुख पर्यावरण अधिनियम",
            "Wildlife Protection Act (1972 — Schedules), Water Act (1974), Forest Conservation Act (1980), Air Act (1981), Environment Protection Act (1986 — umbrella act after Bhopal gas tragedy), Biological Diversity Act (2002), NGT Act (2010).",
            "वन्यजीव (1972), जल (1974), वन संरक्षण (1980), वायु (1981), पर्यावरण संरक्षण (1986), NGT (2010)।"
        ),
        AdvanceStudyEntry(
            "ecd_4", "env_conventions_deep", "Hotspots",
            "4 Biodiversity Hotspots & Projects", "जैव-विविधता हॉटस्पॉट व परियोजनाएँ",
            "India's 4 hotspots: Himalaya, Western Ghats, Indo-Burma, Sundaland (Nicobar). Flagship conservation: Project Tiger (1973, Jim Corbett), Project Elephant (1992), Project Crocodile (1975), Cheetah Reintroduction (Kuno NP, MP).",
            "4 हॉटस्पॉट: हिमालय, पश्चिमी घाट, इंडो-बर्मा, सुंडालैंड। प्रोजेक्ट टाइगर (1973), हाथी (1992), चीता (कूनो, MP)।"
        ),
        AdvanceStudyEntry(
            "ecd_5", "env_conventions_deep", "IUCN",
            "Red Data Book & Carbon Terms", "रेड डेटा बुक (IUCN) व कार्बन शब्दावली",
            "IUCN (HQ Gland, Switzerland) publishes Red List (pink/red pages for threatened species: CR, EN, VU). Green pages = recovered species. Carbon Credit = 1 tonne CO₂ equivalent; In-situ (NP/Sanctuary) vs Ex-situ (Zoo/Seed bank).",
            "IUCN (ग्लैंड) रेड लिस्ट जारी करता है। स्व-स्थाने (उद्यान/अभयारण्य) बनाम बाह्य-स्थाने (चिड़ियाघर/बीज बैंक)।"
        ),

        // 5. Sports, Olympics, Trophies & Terminology Factbook (5)
        AdvanceStudyEntry(
            "soc_1", "sports_olympics_cups", "Olympics",
            "Olympics & Paralympics Milestones", "ओलंपिक व पैरालंपिक कीर्तिमान",
            "First modern Olympics: Athens 1896. Five rings represent 5 continents (Blue=Europe, Yellow=Asia, Black=Africa, Green=Oceania, Red=Americas). India's individual Olympic golds: Abhinav Bindra (2008, Shooting) & Neeraj Chopra (Tokyo 2020, Javelin).",
            "आधुनिक ओलंपिक: एथेंस 1896। 5 छल्ले (नीला, पीला, काला, हरा, लाल)। व्यक्तिगत स्वर्ण: अभिनव बिंद्रा (2008) व नीरज चोपड़ा (2020)।"
        ),
        AdvanceStudyEntry(
            "soc_2", "sports_olympics_cups", "Games",
            "Asian Games & Major Awards", "एशियाई खेल व खेल पुरस्कार",
            "1st Asian Games held in New Delhi (1951). Highest Indian sports honour: Major Dhyan Chand Khel Ratna (formerly Rajiv Gandhi Khel Ratna). Dronacharya Award = coaches; Arjuna Award = consistent players. National Sports Day = 29 August.",
            "प्रथम एशियाई खेल: नई दिल्ली (1951)। राष्ट्रीय खेल दिवस: 29 अगस्त (मेजर ध्यानचंद जयंती)। द्रोणाचार्य = प्रशिक्षक।"
        ),
        AdvanceStudyEntry(
            "soc_3", "sports_olympics_cups", "Trophies",
            "National & International Trophies", "प्रमुख खेल ट्रॉफी व कप",
            "Cricket: Ranji, Deodhar, Duleep, Irani, Ashes. Football: Durand (oldest in Asia), Santosh, Subroto, FIFA. Hockey: Aga Khan, Sultan Azlan Shah, Dhyan Chand. Badminton: Thomas (Men), Uber (Women), Sudirman. Golf: Ryder Cup.",
            "क्रिकेट: रणजी/दिलीप; फुटबॉल: डूरंड/संतोष; हॉकी: आगा खान; बैडमिंटन: थॉमस (पुरुष) व उबेर (महिला) कप।"
        ),
        AdvanceStudyEntry(
            "soc_4", "sports_olympics_cups", "Tennis",
            "4 Grand Slams & Court Surfaces", "टेनिस के 4 ग्रैंड स्लैम व कोर्ट",
            "Order each year: 1. Australian Open (Hard court, Jan) → 2. French Open / Roland Garros (Clay court, May–Jun) → 3. Wimbledon (Grass court, oldest 1877, Jun–Jul) → 4. US Open (Hard court, Aug–Sep).",
            "क्रम: ऑस्ट्रेलियन (हार्ड) → फ्रेंच (क्ले/लाल मिट्टी) → विंबलडन (ग्रास, सबसे पुराना) → US ओपन (हार्ड)।"
        ),
        AdvanceStudyEntry(
            "soc_5", "sports_olympics_cups", "Terms",
            "Frequently Asked Sports Terms", "प्रमुख खेल शब्दावली",
            "Cricket: Duckworth-Lewis, Chinaman, Silly Point. Chess: Gambit, Checkmate, Stalemate, Elo rating. Badminton: Deuce, Smash, Drop shot. Wrestling: Pin, Takedown. Boxing: Jab, Uppercut, Knock-out.",
            "चाइनामैन (क्रिकेट), गैम्बिट/स्टेलमेट (शतरंज), ड्यूस/स्मेश (बैडमिंटन/टेनिस), अपरकट (बॉक्सिंग)।"
        ),

        // 6. Data Interpretation (DI) & Caselet Worked Vault (5)
        AdvanceStudyEntry(
            "dcv_1", "di_caselet_vault", "Pie Chart",
            "Pie Chart Degree ⇄ Percentage Rule", "पाई चार्ट डिग्री ⇄ प्रतिशत सूत्र",
            "Full circle = 360° = 100%. So 1% = 3.6° and 10% = 36°. Example: If Education slice is 72°, its share is 72 ÷ 3.6 = 20%. Out of ₹50,000 budget, share = ₹10,000.",
            "1% = 3.6° तथा 10% = 36°। उदाहरण: 72° = 20%।",
            "Degree = % × 3.6  |  % = Degree ÷ 3.6"
        ),
        AdvanceStudyEntry(
            "dcv_2", "di_caselet_vault", "Growth",
            "Bar & Line Graph % Change Shortcut", "बार व लाइन ग्राफ प्रतिशत परिवर्तन",
            "Always anchor denominator to the BASE (earlier or 'than') value: % Change = [(New − Old) / Old] × 100. Example: Production moves 400 → 500 = +100/400 = +25% (reverse 500 → 400 = −20%, NOT −25%!).",
            "प्रतिशत वृद्धि/कमी हमेशा प्रारंभिक (आधार) मान पर निकाली जाती है।",
            "% Change = ((New − Old) / Old) × 100"
        ),
        AdvanceStudyEntry(
            "dcv_3", "di_caselet_vault", "Table",
            "Missing Table Value & Weighted Avg", "तालिका में लुप्त मान व औसत ट्रिक",
            "Use Total = Average × Count to find missing cells rapidly. If total of 5 months is ₹250k (avg 50k) and 4 known months sum to ₹192k, missing month = 250 − 192 = ₹58k.",
            "कुल योग = औसत × संख्या। 5 माह औसत 50k ⇒ कुल 250k − 192k = 58k।"
        ),
        AdvanceStudyEntry(
            "dcv_4", "di_caselet_vault", "Caselet",
            "2-Set & 3-Set Venn Caselet Formula", "केसलेट वेन आरेख सूत्र",
            "2 sets: Total = n(A) + n(B) − n(A∩B) + Neither. Always fill the INNERMOST intersection ('Both'/'All 3') FIRST, then subtract outward to find 'Only A' and 'Only B'!",
            "हमेशा सबसे भीतरी 'दोनों/तीनों' भाग को पहले भरें फिर बाहर की ओर घटाएँ।",
            "n(A∪B) = n(A) + n(B) − n(A∩B)"
        ),
        AdvanceStudyEntry(
            "dcv_5", "di_caselet_vault", "Speed",
            "Ratio Comparison & Approximation", "अनुपात तुलना व सन्निकटन ट्रिक",
            "To compare two fractions a/b vs c/d, cross-multiply: if a×d > c×b, then a/b is larger. Round 4-digit numbers to nearest 10/50 when MCQ options are >5% apart.",
            "दो भिन्नों की तुलना तिर्यक गुणा (cross-multiply) से करें।"
        ),

        // 7. Cybersecurity, Cloud, AI & Digital India Pack (5)
        AdvanceStudyEntry(
            "ccd_1", "cyber_cloud_digital", "Security",
            "Malware & Cyber Attack Taxonomy", "मैलवेयर व साइबर हमले के प्रकार",
            "Virus (needs host file), Worm (self-replicates across network), Trojan (disguised as useful app), Ransomware (encrypts files for ransom), Spyware/Keylogger (steals input), Phishing (fake link/email to steal credentials), DDoS (floods server).",
            "वायरस (होस्ट आवश्यक), वर्म (स्वयं फैलता है), ट्रोजन (छद्म ऐप), रैनसमवेयर (फिरौती), फ़िशिंग (नकली लिंक)।"
        ),
        AdvanceStudyEntry(
            "ccd_2", "cyber_cloud_digital", "Crypto",
            "Encryption, SSL/TLS & Firewall", "एन्क्रिप्शन, SSL/TLS व फ़ायरवॉल",
            "Symmetric (same key, e.g., AES — fast) vs Asymmetric (public + private key pair, e.g., RSA — secure exchange). Firewall filters network traffic by rules. Hashing (SHA-256) is one-way for password integrity.",
            "सिमेट्रिक (एक ही कुंजी, AES), एसिमेट्रिक (पब्लिक+प्राइवेट कुंजी, RSA), हैशिंग (एकतरफ़ा — SHA-256)।"
        ),
        AdvanceStudyEntry(
            "ccd_3", "cyber_cloud_digital", "Cloud/AI",
            "Cloud Service Models & AI Basics", "क्लाउड मॉडल (IaaS/PaaS/SaaS) व AI",
            "IaaS (rent virtual servers/storage — AWS EC2), PaaS (app dev platform — App Engine), SaaS (ready apps — Gmail, Google Docs). Deployment: Public, Private, Hybrid. AI → ML (learns from data) → Deep Learning (neural networks).",
            "IaaS (इंफ्रास्ट्रक्चर), PaaS (प्लेटफ़ॉर्म), SaaS (सॉफ्टवेयर सेवा — Gmail)।"
        ),
        AdvanceStudyEntry(
            "ccd_4", "cyber_cloud_digital", "IP/Net",
            "IPv4, IPv6 & Subnet Essentials", "IPv4, IPv6 व नेटवर्क मूलभूत तथ्य",
            "IPv4 = 32-bit dotted decimal (4 octets, 0–255; ~4.3 billion addresses). Loopback = 127.0.0.1. IPv6 = 128-bit hexadecimal (8 groups). MAC Address = 48-bit hardware address at Data Link layer.",
            "IPv4 (32 बिट), IPv6 (128 बिट हेक्साडेसिमल), MAC पता (48 बिट भौतिक पता), लूपबैक: 127.0.0.1।"
        ),
        AdvanceStudyEntry(
            "ccd_5", "cyber_cloud_digital", "DPI",
            "Digital India Stack (DPI) Platforms", "डिजिटल इंडिया के प्रमुख प्लेटफ़ॉर्म",
            "UPI (instant bank transfer by NPCI, 2016), DigiLocker (authentic e-docs), UMANG (single app for govt services), ONDC (open e-commerce network), Bhashini (AI Indian language translation), Aadhaar (12-digit UIDAI ID).",
            "UPI (NPCI), डिजिलॉकर (ई-दस्तावेज़), उमंग, ONDC, भाषिणी (भारतीय भाषा अनुवाद), आधार (12 अंक)।"
        ),

        // 8. BLIS Reference Sources, Research & Bibliometrics (5)
        AdvanceStudyEntry(
            "bsb_1", "blis_sources_biblio", "Sources",
            "Primary, Secondary & Tertiary Sources", "प्राथमिक, द्वितीयक व तृतीयक स्रोत",
            "Primary: Original new info (theses, patents, journals, diaries). Secondary: Repackaged/indexed primary info (textbooks, encyclopedias, abstracts, reviews). Tertiary: Guides to primary/secondary (bibliographies of bibliographies, directories, almanacs).",
            "प्राथमिक (मूल शोध/पेटेंट), द्वितीयक (पाठ्यपुस्तक/विश्वकोश), तृतीयक (निर्देशिका/ग्रंथसूचियों की सूची)।"
        ),
        AdvanceStudyEntry(
            "bsb_2", "blis_sources_biblio", "Services",
            "CAS vs SDI Library Services", "CAS व SDI पुस्तकालय सेवाएँ",
            "CAS (Current Awareness Service): Broad alert of new arrivals for all users (e.g., new arrival lists, contents bulletins). SDI (Selective Dissemination of Information — H.P. Luhn, 1958): Personalized alerts matching user profiles.",
            "CAS सभी पाठकों के लिए सामान्य नवीन सूचना; SDI (एच.पी. लुहन, 1958) व्यक्तिगत प्रोफ़ाइल आधारित सेवा।"
        ),
        AdvanceStudyEntry(
            "bsb_3", "blis_sources_biblio", "Laws",
            "3 Classic Bibliometric Laws", "ग्रंथमिति के 3 प्रमुख नियम",
            "Lotka's Law (1926): Author productivity (inverse square). Bradford's Law (1934): Scattering of journal articles across core vs peripheral zones. Zipf's Law (1935): Word frequency distribution (rank × frequency ≈ constant).",
            "लोटका (लेखक उत्पादकता), ब्रैडफोर्ड (पत्रिका बिखराव), ज़िफ़ (शब्द आवृत्ति नियम)।"
        ),
        AdvanceStudyEntry(
            "bsb_4", "blis_sources_biblio", "Citation",
            "APA, MLA & Chicago Citation Styles", "APA, MLA व शिकागो उद्धरण शैलियाँ",
            "APA (Social Sciences/Education — Author-Date: Rao, 2024). MLA (Humanities/Literature — Author-Page: Rao 42). Chicago (History — Footnotes/Bibliography or Author-Date). IEEE (Engineering — numbered [1]).",
            "APA (सामाजिक विज्ञान — लेखक-वर्ष), MLA (साहित्य — लेखक-पृष्ठ), शिकागो (इतिहास — पादटिप्पणी)।"
        ),
        AdvanceStudyEntry(
            "bsb_5", "blis_sources_biblio", "Metrics",
            "ISBN, ISSN, Impact Factor & h-Index", "ISBN, ISSN, इम्पैक्ट फ़ैक्टर व h-इंडेक्स",
            "ISBN = 13 digits for books (since 2007; formerly 10). ISSN = 8 digits for serials/journals. DOI = persistent digital object link. h-index (Jorge Hirsch): h papers cited at least h times each.",
            "ISBN (पुस्तक — 13 अंक), ISSN (पत्रिका — 8 अंक), h-इंडेक्स (शोध प्रभाव मापक)।"
        ),

        // 9. Assertion–Reason & Match-the-Following Mega Bank (5)
        AdvanceStudyEntry(
            "amb_1", "assertion_match_bank", "Strategy",
            "Assertion–Reason 4-Step Rule", "कथन–कारण (A–R) हल करने की 4-चरण ट्रिक",
            "1. Test A alone (True/False). 2. Test R alone (True/False). If either is False, answer is immediate! 3. If both True, connect them with 'BECAUSE' (क्योंकि). 4. Only if grammatically & factually causal → choose 'R explains A'.",
            "दोनों सही होने पर बीच में 'क्योंकि' जोड़कर कारण संबंध जाँचें।"
        ),
        AdvanceStudyEntry(
            "amb_2", "assertion_match_bank", "History Trap",
            "Rajasthan Treaty & Saka Elimination Trap", "राजस्थान इतिहास बहु-कथन सावधानी",
            "Watch chronology traps: Ranthambore Saka = 1301 (before Chittor 1303). Khanwa (1527) was Babur vs Sanga; Haldighati (1576) was Pratap vs Man Singh I. Bijolia started 1897 (before Champaran 1917).",
            "क्रम ध्यान रखें: रणथंभौर (1301) → चित्तौड़ (1303); बिजौलिया (1897) → चंपारण (1917)।"
        ),
        AdvanceStudyEntry(
            "amb_3", "assertion_match_bank", "Polity Trap",
            "Fundamental Rights vs DPSP Trap", "मौलिक अधिकार बनाम नीति निदेशक तत्व",
            "Fundamental Rights (Part III) are justiciable (court-enforceable via Art. 32/226) & mainly negative obligations. DPSP (Part IV) are non-justiciable guiding principles (Art. 37). Art. 20 & 21 can NEVER be suspended during emergency!",
            "मौलिक अधिकार वाद-योग्य हैं; DPSP नहीं। अनुच्छेद 20 व 21 आपातकाल में भी निलंबित नहीं होते।"
        ),
        AdvanceStudyEntry(
            "amb_4", "assertion_match_bank", "Science Trap",
            "Extreme Words Elimination Heuristic", "अतिवादी शब्दों से विकल्प विलोपन",
            "Statements with absolutes like 'only', 'never', 'always', '100% exempt' are often false in GS/Polity/Env MCQs (e.g., 'All west-flowing rivers form deltas' → FALSE, Narmada/Tapi form estuaries).",
            "'केवल', 'कभी नहीं', 'हमेशा' जैसे शब्दों वाले कथनों की विशेष जाँच करें।"
        ),
        AdvanceStudyEntry(
            "amb_5", "assertion_match_bank", "Match Trick",
            "Match-the-Following Anchor Method", "मिलान (List I–II) का एंकर तरीका",
            "Never match all 4 pairs first. Lock the ONE pair you are 100% sure about (e.g., Article 324 → ECI) and instantly eliminate 2–3 wrong option codes in seconds.",
            "सबसे पहले 1 निश्चित जोड़ी खोजकर गलत विकल्प तुरंत हटाएँ।"
        ),

        // 10. Interview, GD & Document Verification (DV) Handbook (5)
        AdvanceStudyEntry(
            "idh_1", "interview_dv_handbook", "Intro",
            "60-Second Panel Self-Introduction", "60-सेकंड का प्रभावी साक्षात्कार परिचय",
            "Cover 4 blocks smoothly: Name & Education → Key Strength / Technical Skill (e.g., PGDCA/BLIS/Typing) → Practical Project or Achievement → Why this public-service/role fits you. Avoid reciting your family tree unless asked.",
            "नाम व शिक्षा → प्रमुख कौशल → उपलब्धि/प्रोजेक्ट → पद के प्रति उपयुक्तता। शांत, स्पष्ट व विनम्र स्वर रखें।"
        ),
        AdvanceStudyEntry(
            "idh_2", "interview_dv_handbook", "Rajasthan",
            "Rajasthan Home-State Panel Questions", "राजस्थान आधारित प्रमुख पैनल प्रश्न",
            "Be ready on: (1) Your district's history, GI product & water/agri challenge, (2) Renewable energy leadership (Bhadla solar), (3) Tourism & heritage conservation, (4) Women's literacy & rural employment schemes.",
            "अपने ज़िले की प्रमुख समस्या/उत्पाद, सौर ऊर्जा, पर्यटन व महिला शिक्षा योजनाओं पर संतुलित तथ्य तैयार रखें।"
        ),
        AdvanceStudyEntry(
            "idh_3", "interview_dv_handbook", "GD Guide",
            "Group Discussion (GD) 3-Turn Plan", "ग्रुप डिस्कशन (GD) की 3-चरण रणनीति",
            "Turn 1 (Open/Frame): Define the topic + give 1 verified fact. Turn 2 (Build): Acknowledge another speaker & add a new dimension (e.g., rural/economic impact). Turn 3 (Summarize): Synthesize 2 viewpoints neutrally without interrupting.",
            "शुरुआत में तथ्य, बीच में नया आयाम (दूसरे की बात सुनकर) व अंत में संतुलित निष्कर्ष दें।"
        ),
        AdvanceStudyEntry(
            "idh_4", "interview_dv_handbook", "DV List",
            "Complete Document Verification Checklist", "दस्तावेज़ सत्यापन (DV) पूर्ण चेकलिस्ट",
            "Carry ORIGINAL + 2 self-attested photocopy sets: 10th/12th/Graduation marksheets & degree, PGDCA/BLIS/CCC diploma, Caste/EWS/Domicile certificate (valid financial year), Jan Aadhaar/Aadhaar, Admit Card, Application Form, 4 passport photos & character certificates.",
            "मूल दस्तावेज़ + 2 स्व-प्रमाणित प्रतियाँ: 10वीं/12वीं/स्नातक, डिप्लोमा, जाति/EWS/मूल निवास, आधार, फॉर्म व फ़ोटो।"
        ),
        AdvanceStudyEntry(
            "idh_5", "interview_dv_handbook", "Template",
            "Self-Attestation & Undertaking Draft", "स्व-प्रमाणन व शपथ/घोषणा प्रारूप",
            "Write diagonally on photocopy corner: 'Self-attested / स्व-प्रमाणित', Signature, Date. Name-mismatch/pending-degree note: state exact roll number, issuing university, and pledge submission before final joining deadline.",
            "फ़ोटोकॉपी पर 'स्व-प्रमाणित', हस्ताक्षर व दिनांक लिखें; त्रुटि सुधार हेतु शपथ-पत्र व मूल रसीद साथ रखें।",
            "Self-attested / स्व-प्रमाणित\nSignature: ________  |  Date: __/__/202_"
        )
    )

    val gradedMcqs: List<GradedBilingualMcq> = listOf(
        // 1. Rajasthan Circuits & Forts
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_rtc_1", "Rajasthan GK",
                "Which folk dance of Rajasthan was inscribed on UNESCO's Intangible Cultural Heritage list in 2010?",
                "2010 में UNESCO की अमूर्त सांस्कृतिक विरासत सूची में राजस्थान का कौन-सा लोकनृत्य शामिल हुआ?",
                listOf("Ghoomar / घूमर", "Kalbeliya / कालबेलिया", "Bhavai / भवाई", "Gair / गैर"),
                1,
                "Kalbeliya folk songs & dances (popularised by Gulabo Sapera) joined UNESCO list in 2010.",
                "गुलाबो सपेरा द्वारा लोकप्रिय कालबेलिया नृत्य 2010 में UNESCO सूची में शामिल हुआ।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_rtc_2", "Rajasthan GK",
                "Which of the following is a 'Jaldurg' (water fort) among Rajasthan's 6 UNESCO hill forts?",
                "राजस्थान के 6 UNESCO दुर्गों में से कौन-सा प्रमुख 'जलदुर्ग' है?",
                listOf("Amber Fort", "Jaisalmer Fort", "Gagron Fort (Jhalawar) / गागरोन दुर्ग", "Kumbhalgarh Fort"),
                2,
                "Gagron Fort sits at the confluence of the Ahu and Kali Sindh rivers in Jhalawar.",
                "गागरोन दुर्ग आहू व कालीसिंध नदियों के संगम पर स्थित जलदुर्ग है।"
            ),
            QuestionDifficulty.MEDIUM
        ),

        // 2. India Art & UNESCO
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_iau_1", "India Static GK",
                "Kuchipudi is a classical dance form originating from which state?",
                "कुचिपुड़ी शास्त्रीय नृत्य किस राज्य से संबंधित है?",
                listOf("Kerala", "Andhra Pradesh / आंध्र प्रदेश", "Odisha", "Tamil Nadu"),
                1,
                "Kuchipudi takes its name from a village in Krishna district, Andhra Pradesh.",
                "कुचिपुड़ी आंध्र प्रदेश का प्रसिद्ध शास्त्रीय नृत्य है।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_iau_2", "India Static GK",
                "Which Indian festival dance was inscribed on UNESCO's Intangible Cultural Heritage list in December 2023?",
                "दिसंबर 2023 में किस भारतीय नृत्य को UNESCO अमूर्त सांस्कृतिक विरासत में शामिल किया गया?",
                listOf("Bhangra", "Garba (Gujarat) / गरबा", "Lavani", "Bihu"),
                1,
                "Garba of Gujarat became India's 15th Intangible Cultural Heritage inscription in 2023.",
                "गुजरात का गरबा 2023 में UNESCO सूची में शामिल हुआ।"
            ),
            QuestionDifficulty.MEDIUM
        ),

        // 3. Defence & DRDO-ISRO
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_dsd_1", "General Science",
                "BrahMos supersonic cruise missile was jointly developed by India and which country?",
                "ब्रह्मोस सुपरसोनिक क्रूज़ मिसाइल भारत और किस देश के सहयोग से विकसित हुई है?",
                listOf("France", "Israel", "Russia / रूस", "USA"),
                2,
                "Named after Brahmaputra (India) and Moskva (Russia) rivers.",
                "ब्रह्मपुत्र व मोस्कवा नदियों के नाम पर भारत–रूस संयुक्त उपक्रम।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_dsd_2", "India Static GK",
                "Rawatbhata Nuclear Power Station is located in which state?",
                "रावतभाटा परमाणु ऊर्जा संयंत्र किस राज्य में स्थित है?",
                listOf("Gujarat", "Rajasthan / राजस्थान", "Uttar Pradesh", "Karnataka"),
                1,
                "Rawatbhata sits near Kota/Chittorgarh on the Chambal basin in Rajasthan.",
                "रावतभाटा संयंत्र राजस्थान (चित्तौड़गढ़/कोटा क्षेत्र) में स्थित है।"
            ),
            QuestionDifficulty.EASY
        ),

        // 4. Environment Conventions
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_ecd_1", "General Science",
                "The Montreal Protocol (1987) is primarily aimed at protecting which layer/gas?",
                "मॉन्ट्रियल प्रोटोकॉल (1987) मुख्यतः किसके संरक्षण से संबंधित है?",
                listOf("Coral reefs", "Ozone layer / ओज़ोन परत", "Wetlands", "Tigers"),
                1,
                "Phased out ozone-depleting substances like CFCs.",
                "CFC जैसे ओज़ोन क्षरणकारी पदार्थों पर रोक हेतु मॉन्ट्रियल प्रोटोकॉल।"
            ),
            QuestionDifficulty.MEDIUM
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_ecd_2", "Polity & Economy",
                "In which year was India's Environment (Protection) Act — known as the umbrella act — enacted?",
                "भारत का पर्यावरण (संरक्षण) अधिनियम किस वर्ष पारित हुआ?",
                listOf("1972", "1980", "1986", "2002"),
                2,
                "Enacted in 1986 under Art. 253 following the 1984 Bhopal gas tragedy.",
                "1984 की भोपाल गैस त्रासदी के पश्चात 1986 में पारित हुआ।"
            ),
            QuestionDifficulty.HARD
        ),

        // 5. Sports & Olympics
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_soc_1", "India Static GK",
                "Which Grand Slam tennis tournament is played on a Clay (red earth) court?",
                "कौन-सा ग्रैंड स्लैम टेनिस टूर्नामेंट क्ले (लाल मिट्टी) कोर्ट पर खेला जाता है?",
                listOf("Australian Open", "French Open (Roland Garros) / फ्रेंच ओपन", "Wimbledon", "US Open"),
                1,
                "French Open = Clay, Wimbledon = Grass, Australian & US Open = Hard court.",
                "फ्रेंच ओपन क्ले कोर्ट और विंबलडन ग्रास कोर्ट पर होता है।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_soc_2", "India Static GK",
                "The Thomas Cup and Uber Cup are prestigious world team championships in which sport?",
                "थॉमस कप और उबेर कप किस खेल से संबंधित हैं?",
                listOf("Hockey", "Football", "Badminton / बैडमिंटन", "Table Tennis"),
                2,
                "Thomas Cup = Men's Badminton; Uber Cup = Women's Badminton.",
                "थॉमस कप (पुरुष) व उबेर कप (महिला) बैडमिंटन से संबंधित हैं।"
            ),
            QuestionDifficulty.MEDIUM
        ),

        // 6. DI & Caselet Vault
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_dcv_1", "Maths & Reasoning",
                "In a pie chart, what percentage share is represented by a central angle of 72°?",
                "एक पाई चार्ट में 72° का केंद्रीय कोण कितने प्रतिशत भाग को दर्शाता है?",
                listOf("15%", "20%", "25%", "18%"),
                1,
                "Percentage = 72° ÷ 3.6° = 20%.",
                "72 ÷ 3.6 = 20%।"
            ),
            QuestionDifficulty.MEDIUM
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_dcv_2", "Maths & Reasoning",
                "Monthly sales grew from ₹400 lakh to ₹500 lakh. What is the percentage growth?",
                "मासिक बिक्री ₹400 लाख से बढ़कर ₹500 लाख हो गई। प्रतिशत वृद्धि क्या है?",
                listOf("20%", "25%", "30%", "15%"),
                1,
                "% Growth = (100 / 400) × 100 = 25%.",
                "वृद्धि % = (100 / 400) × 100 = 25%।"
            ),
            QuestionDifficulty.EASY
        ),

        // 7. Cyber, Cloud & Digital India
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_ccd_1", "Computer GK",
                "Which type of malware locks/encrypts a victim's files and demands payment to restore access?",
                "कौन-सा मैलवेयर उपयोगकर्ता की फ़ाइलों को एन्क्रिप्ट कर फिरौती मांगता है?",
                listOf("Adware", "Ransomware / रैनसमवेयर", "Cookie", "Compiler"),
                1,
                "Ransomware encrypts data and demands ransom for the decryption key.",
                "रैनसमवेयर डेटा लॉक कर अनलॉक करने हेतु फिरौती मांगता है।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_ccd_2", "Computer GK",
                "Gmail and Google Docs are classic examples of which cloud service model?",
                "Gmail और Google Docs किस क्लाउड सेवा मॉडल के उदाहरण हैं?",
                listOf("IaaS", "PaaS", "SaaS", "BIOS"),
                2,
                "SaaS (Software as a Service) delivers ready-to-use software over the web.",
                "SaaS में तैयार सॉफ्टवेयर सीधे इंटरनेट द्वारा उपयोग किया जाता है।"
            ),
            QuestionDifficulty.MEDIUM
        ),

        // 8. BLIS Sources & Bibliometrics
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_bsb_1", "Library & BLIS",
                "Which bibliometric law describes the scattering of journal articles on a subject?",
                "किस विषय पर पत्रिकाओं के लेखों के बिखराव को कौन-सा नियम दर्शाता है?",
                listOf("Lotka's Law", "Bradford's Law / ब्रैडफोर्ड नियम", "Zipf's Law", "Moore's Law"),
                1,
                "Bradford's Law (1934) models core vs peripheral journals.",
                "ब्रैडफोर्ड नियम (1934) पत्रिकाओं के बिखराव की व्याख्या करता है।"
            ),
            QuestionDifficulty.HARD
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_bsb_2", "Library & BLIS",
                "How many digits are in a modern standard ISBN (adopted since 2007)?",
                "2007 से लागू आधुनिक मानक ISBN में कितने अंक होते हैं?",
                listOf("8 digits", "10 digits", "13 digits / 13 अंक", "16 digits"),
                2,
                "ISBN = 13 digits (books); ISSN = 8 digits (periodicals/serials).",
                "ISBN में 13 अंक व ISSN में 8 अंक होते हैं।"
            ),
            QuestionDifficulty.EASY
        ),

        // 9. Assertion-Reason & Trap Bank
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_amb_1", "Polity & Economy",
                "Which pair of Fundamental Rights can NEVER be suspended even during a National Emergency (Art. 352)?",
                "राष्ट्रीय आपातकाल (अनु. 352) के दौरान भी कौन-से मौलिक अधिकार कभी निलंबित नहीं होते?",
                listOf("Art. 14 & 19", "Art. 19 & 22", "Art. 20 & 21 / अनुच्छेद 20 व 21", "Art. 25 & 29"),
                2,
                "44th Amendment (1978) protected Articles 20 & 21 from suspension.",
                "44वें संशोधन (1978) द्वारा अनुच्छेद 20 व 21 को पूर्ण संरक्षण प्राप्त है।"
            ),
            QuestionDifficulty.HARD
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_amb_2", "India Static GK",
                "Assertion (A): Narmada & Tapi do not form large deltas. Reason (R): They flow through rift valleys into the Arabian Sea.",
                "कथन (A): नर्मदा व तापी बड़े डेल्टा नहीं बनातीं। कारण (R): ये भ्रंश घाटियों में बहकर अरब सागर में गिरती हैं।",
                listOf(
                    "Both A & R true, R explains A",
                    "Both A & R true, R does NOT explain A",
                    "A true, R false",
                    "A false, R true"
                ),
                0,
                "Rift-valley flow & steep gradient prevent silt deposition, creating estuaries instead of deltas.",
                "दोनों सही हैं व R, A की सही व्याख्या करता है (ये ज्वारनदमुख/एस्चुअरी बनाती हैं)।"
            ),
            QuestionDifficulty.HARD
        ),

        // 10. Interview & DV Handbook
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_idh_1", "Hindi & English",
                "In a structured interview, what does the 'S' stand for in the STAR answer framework?",
                "साक्षात्कार में उत्तर देने की STAR तकनीक में 'S' का क्या अर्थ है?",
                listOf("Salary", "Situation / परिस्थिति", "Shortcut", "Syllabus"),
                1,
                "STAR = Situation, Task, Action, Result.",
                "STAR = Situation (परिस्थिति), Task (कार्य), Action (कार्रवाई), Result (परिणाम)।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv3_idh_2", "Hindi & English",
                "During Document Verification (DV), what does 'Self-Attested' photocopy mean?",
                "दस्तावेज़ सत्यापन (DV) में 'स्व-प्रमाणित (Self-Attested)' फ़ोटोकॉपी का क्या अर्थ है?",
                listOf(
                    "Signed by a Gazetted Officer only",
                    "Signed & dated by the candidate himself/herself / अभ्यर्थी द्वारा स्वयं हस्ताक्षरित",
                    "Stamped by a bank",
                    "Blank unprinted copy"
                ),
                1,
                "Self-attestation requires the candidate's own signature with date confirming true copy.",
                "स्व-प्रमाणन का अर्थ अभ्यर्थी द्वारा 'स्व-प्रमाणित' लिखकर हस्ताक्षर व दिनांक डालना है।"
            ),
            QuestionDifficulty.EASY
        )
    )
}
