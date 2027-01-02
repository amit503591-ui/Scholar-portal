package com.example.data

enum class QuestionDifficulty(val labelEn: String, val labelHi: String) {
    EASY("Easy", "सरल"),
    MEDIUM("Medium", "मध्यम"),
    HARD("Hard", "कठिन")
}

data class GradedBilingualMcq(
    val mcq: BilingualMcq,
    val difficulty: QuestionDifficulty
)

/**
 * Real, exam-accurate bilingual (EN + हिंदी) question bank graded across
 * Easy (सरल), Medium (मध्यम), and Hard (कठिन) for every major subject.
 */
object DifficultyQuestionBank {

    val extraGradedMcqs: List<GradedBilingualMcq> = listOf(
        // --- RAJASTHAN GK (Easy / Medium / Hard) ---
        GradedBilingualMcq(BilingualMcq("dg_rj_e1", "Rajasthan GK", "Which city is known as the 'Pink City' of India?", "भारत का 'गुलाबी शहर' किस नगर को कहा जाता है?", listOf("Jodhpur / जोधपुर", "Jaipur / जयपुर", "Udaipur / उदयपुर", "Bikaner / बीकानेर"), 1, "Jaipur was painted terracotta pink in 1876 to welcome the Prince of Wales.", "1876 में प्रिंस ऑफ वेल्स के स्वागत में जयपुर को गुलाबी रंग से रंगा गया।"), QuestionDifficulty.EASY),
        GradedBilingualMcq(BilingualMcq("dg_rj_e2", "Rajasthan GK", "What is the state dance of Rajasthan?", "राजस्थान का राज्य नृत्य कौन-सा है?", listOf("Kalbeliya / कालबेलिया", "Ghoomar / घूमर", "Bhavai / भवाई", "Gair / गैर"), 1, "Ghoomar is the traditional state folk dance of Rajasthan.", "घूमर राजस्थान का पारंपरिक राज्य लोकनृत्य है।"), QuestionDifficulty.EASY),
        GradedBilingualMcq(BilingualMcq("dg_rj_e3", "Rajasthan GK", "Which is the highest peak of the Aravalli Range?", "अरावली पर्वतमाला की सर्वोच्च चोटी कौन-सी है?", listOf("Ser / सेर", "Guru Shikhar / गुरु शिखर", "Achalgarh / अचलगढ़", "Jaraga / जरगा"), 1, "Guru Shikhar (1,722 m) lies in Mount Abu, Sirohi.", "गुरु शिखर (1,722 मी.) सिरोही जिले के माउंट आबू में स्थित है।"), QuestionDifficulty.EASY),
        GradedBilingualMcq(BilingualMcq("dg_rj_m1", "Rajasthan GK", "The historic Bijolia Peasant Movement (1897–1941) was located in which district?", "ऐतिहासिक बिजौलिया किसान आंदोलन (1897–1941) किस जिले से संबंधित है?", listOf("Chittorgarh / चित्तौड़गढ़", "Bhilwara / भीलवाड़ा", "Kota / कोटा", "Bundi / बूंदी"), 1, "Led by Vijay Singh Pathik, it lasted 44 years non-violently in Bhilwara.", "विजय सिंह पथिक के नेतृत्व में यह 44 वर्ष तक चला अहिंसक आंदोलन था।"), QuestionDifficulty.MEDIUM),
        GradedBilingualMcq(BilingualMcq("dg_rj_m2", "Rajasthan GK", "Kalibangan, famous for ploughed Indus fields, sits on the bank of which river?", "जुते हुए खेतों के लिए प्रसिद्ध कालीबंगा किस नदी के किनारे स्थित है?", listOf("Luni / लूनी", "Chambal / चंबल", "Ghaggar / घग्गर", "Banas / बनास"), 2, "Kalibangan in Hanumangarh lies along the ancient Saraswati/Ghaggar bed.", "हनुमानगढ़ का कालीबंगा प्राचीन सरस्वती (घग्गर) नदी तट पर है।"), QuestionDifficulty.MEDIUM),
        GradedBilingualMcq(BilingualMcq("dg_rj_m3", "Rajasthan GK", "Where did India's 3-tier Panchayati Raj formally begin on 2 Oct 1959?", "2 अक्टूबर 1959 को भारत में त्रि-स्तरीय पंचायती राज कहाँ से प्रारंभ हुआ?", listOf("Alwar / अलवर", "Bagdari (Nagaur) / बगदरी (नागौर)", "Ajmer / अजमेर", "Tonk / टोंक"), 1, "PM Nehru inaugurated Panchayati Raj at Bagdari village, Nagaur.", "पं. नेहरू ने नागौर के बगदरी गाँव से इसका शुभारंभ किया।"), QuestionDifficulty.MEDIUM),
        GradedBilingualMcq(BilingualMcq("dg_rj_h1", "Rajasthan GK", "Which ruler built the Jantar Mantar observatories including Jaipur's UNESCO site?", "जयपुर की UNESCO जंतर-मंतर वेधशाला का निर्माण किसने करवाया?", listOf("Maharaja Man Singh", "Sawai Jai Singh II / सवाई जयसिंह द्वितीय", "Mirza Raja Jai Singh", "Prithviraj Chauhan"), 1, "Sawai Jai Singh II built 5 observatories: Jaipur, Delhi, Ujjain, Mathura, Varanasi.", "सवाई जयसिंह द्वितीय ने 5 वेधशालाएँ बनवाईं।"), QuestionDifficulty.HARD),
        GradedBilingualMcq(BilingualMcq("dg_rj_h2", "Rajasthan GK", "In which year was Ajmer-Merwara merged to complete the 7th stage of Rajasthan integration?", "राजस्थान एकीकरण के 7वें चरण में अजमेर-मेरवाड़ा का विलय कब हुआ?", listOf("30 Mar 1949", "26 Jan 1950", "1 Nov 1956", "15 Aug 1947"), 2, "Under the States Reorganisation Act 1956, Ajmer merged on 1 November 1956.", "राज्य पुनर्गठन अधिनियम 1956 के तहत 1 नवंबर 1956 को विलय हुआ।"), QuestionDifficulty.HARD),

        // --- INDIA STATIC GK ---
        GradedBilingualMcq(BilingualMcq("dg_in_e1", "India Static GK", "Which is the longest river flowing entirely within India's plains?", "भारत की सबसे लंबी नदी कौन-सी है?", listOf("Yamuna / यमुना", "Ganga / गंगा", "Godavari / गोदावरी", "Narmada / नर्मदा"), 1, "The Ganga runs ~2,525 km through India.", "गंगा की कुल लंबाई लगभग 2,525 किमी है।"), QuestionDifficulty.EASY),
        GradedBilingualMcq(BilingualMcq("dg_in_e2", "India Static GK", "Kaziranga National Park (Assam) is famous for which animal?", "काजीरंगा राष्ट्रीय उद्यान (असम) किस जीव के लिए प्रसिद्ध है?", listOf("Asiatic Lion / एशियाई शेर", "One-horned Rhinoceros / एक सींग वाला गैंडा", "Snow Leopard / हिम तेंदुआ", "Tiger / बाघ"), 1, "UNESCO site Kaziranga hosts the world's largest population of one-horned rhinos.", "काजीरंगा एक सींग वाले गैंडे के लिए विश्व प्रसिद्ध है।"), QuestionDifficulty.EASY),
        GradedBilingualMcq(BilingualMcq("dg_in_e3", "India Static GK", "Who wrote India's national anthem 'Jana Gana Mana'?", "भारत का राष्ट्रगान 'जन गण मन' किसने लिखा?", listOf("Bankim Chandra", "Rabindranath Tagore / रवींद्रनाथ टैगोर", "Sarojini Naidu", "Subramania Bharati"), 1, "Adopted by the Constituent Assembly on 24 January 1950.", "24 जनवरी 1950 को संविधान सभा ने इसे अपनाया।"), QuestionDifficulty.EASY),
        GradedBilingualMcq(BilingualMcq("dg_in_m1", "India Static GK", "Sattriya is a classical dance form originating from which Indian state?", "सत्रिया शास्त्रीय नृत्य किस राज्य से संबंधित है?", listOf("Manipur / मणिपुर", "Assam / असम", "Odisha / ओडिशा", "Kerala / केरल"), 1, "Recognised as the 8th classical dance in 2000; introduced by Srimanta Sankardev.", "सन् 2000 में मान्यता; श्रीमंत शंकरदेव द्वारा प्रवर्तित।"), QuestionDifficulty.MEDIUM),
        GradedBilingualMcq(BilingualMcq("dg_in_m2", "India Static GK", "Which is the largest freshwater lake in India?", "भारत की सबसे बड़ी मीठे पानी की झील कौन-सी है?", listOf("Chilika / चिल्का", "Wular / वुलर", "Dal / डल", "Loktak / लोकटक"), 1, "Wular Lake in Jammu & Kashmir is fed by the Jhelum river.", "जम्मू-कश्मीर स्थित वुलर झील झेलम नदी से पोषित है।"), QuestionDifficulty.MEDIUM),
        GradedBilingualMcq(BilingualMcq("dg_in_h1", "India Static GK", "Which city is home to the headquarters of the International Solar Alliance (ISA)?", "अंतर्राष्ट्रीय सौर गठबंधन (ISA) का मुख्यालय कहाँ स्थित है?", listOf("New Delhi", "Gurugram / गुरुग्राम", "Geneva", "Paris"), 1, "ISA was co-launched by India & France at COP21; HQ is at Gurugram, Haryana.", "ISA का मुख्यालय गुरुग्राम (हरियाणा) में है।"), QuestionDifficulty.HARD),
        GradedBilingualMcq(BilingualMcq("dg_in_h2", "India Static GK", "Under which Schedule of the Indian Constitution is the anti-defection law placed?", "दल-बदल विरोधी कानून संविधान की किस अनुसूची में है?", listOf("8th Schedule", "9th Schedule", "10th Schedule / 10वीं अनुसूची", "12th Schedule"), 2, "Added by the 52nd Constitutional Amendment Act, 1985.", "52वें संविधान संशोधन (1985) द्वारा जोड़ा गया।"), QuestionDifficulty.HARD),

        // --- GENERAL SCIENCE ---
        GradedBilingualMcq(BilingualMcq("dg_sc_e1", "General Science", "What is the SI unit of electric current?", "विद्युत धारा का SI मात्रक क्या है?", listOf("Volt / वोल्ट", "Ampere / एम्पियर", "Ohm / ओम", "Watt / वॉट"), 1, "Current = Charge/Time; 1 A = 1 Coulomb/second.", "धारा का मात्रक एम्पियर (A) है।"), QuestionDifficulty.EASY),
        GradedBilingualMcq(BilingualMcq("dg_sc_e2", "General Science", "Which gas is most abundant in Earth's atmosphere?", "पृथ्वी के वायुमंडल में सर्वाधिक मात्रा में कौन-सी गैस है?", listOf("Oxygen / ऑक्सीजन", "Nitrogen / नाइट्रोजन (~78%)", "CO₂", "Argon / आर्गन"), 1, "Air has ~78% Nitrogen, ~21% Oxygen, and ~0.93% Argon.", "वायुमंडल में ~78% नाइट्रोजन और ~21% ऑक्सीजन है।"), QuestionDifficulty.EASY),
        GradedBilingualMcq(BilingualMcq("dg_sc_e3", "General Science", "Which organelle is called the 'Powerhouse of the cell'?", "किस कोशिकांग को 'कोशिका का शक्ति गृह' कहा जाता है?", listOf("Ribosome / राइबोसोम", "Mitochondria / माइटोकॉन्ड्रिया", "Golgi body / गॉल्जीकाय", "Nucleus / केंद्रक"), 1, "Mitochondria synthesizes ATP via cellular respiration.", "माइटोकॉन्ड्रिया ATP के रूप में ऊर्जा उत्पन्न करता है।"), QuestionDifficulty.EASY),
        GradedBilingualMcq(BilingualMcq("dg_sc_m1", "General Science", "Which blood group is known as the 'Universal Donor'?", "कौन-सा रक्त समूह 'सार्वत्रिक दाता' कहलाता है?", listOf("AB+", "O− / ओ नेगेटिव", "A+", "B−"), 1, "O-negative lacks A, B, and Rh antigens.", "O− में A, B तथा Rh एंटीजन अनुपस्थित होते हैं।"), QuestionDifficulty.MEDIUM),
        GradedBilingualMcq(BilingualMcq("dg_sc_m2", "General Science", "What is the chemical formula of Baking Soda?", "बेकिंग सोडा (खाने का सोडा) का रासायनिक सूत्र क्या है?", listOf("Na₂CO₃", "NaHCO₃", "NaOH", "CaOCl₂"), 1, "Sodium bicarbonate (NaHCO₃) is mild basic baking soda.", "सोडियम बाइकार्बोनेट (NaHCO₃) बेकिंग सोडा है।"), QuestionDifficulty.MEDIUM),
        GradedBilingualMcq(BilingualMcq("dg_sc_m3", "General Science", "Deficiency of which mineral causes Goitre (घेंघा)?", "किस खनिज की कमी से घेंघा (Goitre) रोग होता है?", listOf("Iron / लोहा", "Iodine / आयोडीन", "Calcium / कैल्शियम", "Potassium / पोटैशियम"), 1, "Iodine is needed by the thyroid gland to synthesize thyroxine.", "आयोडीन थायरोक्सिन हार्मोन के निर्माण हेतु आवश्यक है।"), QuestionDifficulty.MEDIUM),
        GradedBilingualMcq(BilingualMcq("dg_sc_h1", "General Science", "Total Internal Reflection (TIR) is the principle behind which device?", "पूर्ण आंतरिक परावर्तन (TIR) किस तकनीक का सिद्धांत है?", listOf("Periscope", "Optical Fibre / ऑप्टिकल फाइबर", "Simple Mirror", "Ammeter"), 1, "Light reflects repeatedly inside high-refractive-index fibre core.", "ऑप्टिकल फाइबर पूर्ण आंतरिक परावर्तन पर कार्य करता है।"), QuestionDifficulty.HARD),
        GradedBilingualMcq(BilingualMcq("dg_sc_h2", "General Science", "Which enzyme in saliva converts starch into maltose?", "लार में पाया जाने वाला कौन-सा एंजाइम स्टार्च को माल्टोज में बदलता है?", listOf("Pepsin / पेप्सिन", "Ptyalin (Salivary Amylase) / टायलिन", "Lipase / लाइपेज", "Trypsin / ट्रिप्सिन"), 1, "Salivary amylase (ptyalin) initiates carbohydrate digestion in the mouth.", "टायलिन मुख गुहा में स्टार्च का पाचन प्रारंभ करता है।"), QuestionDifficulty.HARD),

        // --- GENERAL COMPUTER ---
        GradedBilingualMcq(BilingualMcq("dg_cp_e1", "Computer GK", "Which key combination is used to 'Undo' the last action?", "अंतिम कार्य को पूर्ववत (Undo) करने की शॉर्टकट कुंजी क्या है?", listOf("Ctrl + Y", "Ctrl + Z", "Ctrl + X", "Ctrl + C"), 1, "Ctrl+Z undoes; Ctrl+Y redoes.", "Ctrl+Z पूर्ववत तथा Ctrl+Y पुनः लागू करता है।"), QuestionDifficulty.EASY),
        GradedBilingualMcq(BilingualMcq("dg_cp_e2", "Computer GK", "1 Byte equals how many bits?", "1 बाइट कितने बिट्स के बराबर होता है?", listOf("4 bits", "8 bits / 8 बिट्स", "16 bits", "1024 bits"), 1, "4 bits = 1 nibble; 8 bits = 1 byte.", "4 बिट = 1 निबल; 8 बिट = 1 बाइट।"), QuestionDifficulty.EASY),
        GradedBilingualMcq(BilingualMcq("dg_cp_m1", "Computer GK", "Which protocol securely transfers web pages on Port 443?", "पोर्ट 443 पर सुरक्षित वेब पेज ट्रांसफर कौन-सा प्रोटोकॉल करता है?", listOf("HTTP", "HTTPS", "FTP", "SMTP"), 1, "HTTPS encrypts traffic using TLS/SSL on port 443.", "HTTPS, TLS/SSL एन्क्रिप्शन के साथ पोर्ट 443 का उपयोग करता है।"), QuestionDifficulty.MEDIUM),
        GradedBilingualMcq(BilingualMcq("dg_cp_m2", "Computer GK", "Which Excel function counts only numeric cells in a range?", "Excel में केवल संख्यात्मक सेल गिनने का फंक्शन कौन-सा है?", listOf("COUNTA", "COUNT", "SUM", "AVERAGE"), 1, "COUNT counts numeric entries; COUNTA counts all non-empty cells.", "COUNT केवल संख्याएँ और COUNTA सभी गैर-रिक्त सेल गिनता है।"), QuestionDifficulty.MEDIUM),
        GradedBilingualMcq(BilingualMcq("dg_cp_h1", "Computer GK", "Which layer of the OSI model handles logical addressing (IP) and routing?", "OSI मॉडल की कौन-सी परत IP एड्रेसिंग व राउटिंग संभालती है?", listOf("Data Link Layer", "Network Layer / नेटवर्क परत", "Transport Layer", "Session Layer"), 1, "Layer 3 (Network) uses IP addresses and routers.", "तीसरी परत (नेटवर्क) IP एड्रेस व राउटर का उपयोग करती है।"), QuestionDifficulty.HARD),
        GradedBilingualMcq(BilingualMcq("dg_cp_h2", "Computer GK", "What is the IPv6 address length?", "IPv6 पते की लंबाई कितने बिट्स होती है?", listOf("32 bits", "64 bits", "128 bits / 128 बिट्स", "256 bits"), 2, "IPv4 is 32-bit; IPv6 expands to 128 bits in hexadecimal notation.", "IPv4 = 32 बिट, IPv6 = 128 बिट।"), QuestionDifficulty.HARD),

        // --- POLITY & ECONOMY ---
        GradedBilingualMcq(BilingualMcq("dg_po_e1", "Polity & Economy", "Who is the ex-officio Chairman of the Rajya Sabha?", "राज्यसभा के पदेन सभापति कौन होते हैं?", listOf("President / राष्ट्रपति", "Vice President / उपराष्ट्रपति", "Prime Minister / प्रधानमंत्री", "Speaker / अध्यक्ष"), 1, "Under Article 64, the Vice President of India chairs the Rajya Sabha.", "अनुच्छेद 64 के अनुसार उपराष्ट्रपति राज्यसभा के पदेन सभापति होते हैं।"), QuestionDifficulty.EASY),
        GradedBilingualMcq(BilingualMcq("dg_po_m1", "Polity & Economy", "Under which Article can a Money Bill be introduced only in the Lok Sabha?", "धन विधेयक (Money Bill) की परिभाषा किस अनुच्छेद में है?", listOf("Art 108", "Art 110 / अनुच्छेद 110", "Art 112", "Art 123"), 1, "Article 110 defines Money Bills; Art. 112 covers the Annual Financial Statement (Budget).", "अनुच्छेद 110 में धन विधेयक तथा 112 में वार्षिक बजट वर्णित है।"), QuestionDifficulty.MEDIUM),
        GradedBilingualMcq(BilingualMcq("dg_po_m2", "Polity & Economy", "Which body sets the benchmark Repo Rate in India?", "भारत में रेपो दर (Repo Rate) कौन निर्धारित करता है?", listOf("SEBI", "RBI Monetary Policy Committee (MPC)", "NITI Aayog", "Finance Commission"), 1, "The 6-member MPC led by the RBI Governor sets repo rate.", "RBI गवर्नर की अध्यक्षता वाली 6-सदस्यीय MPC रेपो दर तय करती है।"), QuestionDifficulty.MEDIUM),
        GradedBilingualMcq(BilingualMcq("dg_po_h1", "Polity & Economy", "Which Article allows the President to promulgate an Ordinance during recess?", "संसद के अवकाश में राष्ट्रपति किस अनुच्छेद के तहत अध्यादेश जारी करते हैं?", listOf("Art 72", "Art 123 / अनुच्छेद 123", "Art 213", "Art 352"), 1, "Art. 123 = President; Art. 213 = Governor.", "राष्ट्रपति = अनुच्छेद 123; राज्यपाल = अनुच्छेद 213।"), QuestionDifficulty.HARD),
        GradedBilingualMcq(BilingualMcq("dg_po_h2", "Polity & Economy", "GST was introduced in India through which Constitutional Amendment Act?", "भारत में GST किस संविधान संशोधन द्वारा लागू हुआ?", listOf("99th Amendment", "100th Amendment", "101st Amendment / 101वाँ संशोधन", "103rd Amendment"), 2, "The 101st Amendment (2016) rolled out GST from 1 July 2017.", "101वें संशोधन द्वारा 1 जुलाई 2017 को GST लागू हुआ।"), QuestionDifficulty.HARD),

        // --- HINDI & ENGLISH GRAMMAR ---
        GradedBilingualMcq(BilingualMcq("dg_gr_e1", "Hindi & English", "Identify the correct synonym of 'Diligent' (परिश्रमी).", "'Diligent' का सही पर्यायवाची क्या है?", listOf("Lazy / आलसी", "Hardworking / मेहनती", "Angry / क्रोधित", "Careless / लापरवाह"), 1, "'Diligent' means showing careful, persistent effort.", "'Diligent' का अर्थ मेहनती/परिश्रमी होता है।"), QuestionDifficulty.EASY),
        GradedBilingualMcq(BilingualMcq("dg_gr_e2", "Hindi & English", "'विद्यालय' शब्द में कौन-सी संधि है?", "Which Sandhi is in 'Vidyalaya' (विद्या + आलय)?", listOf("गुण संधि", "दीर्घ स्वर संधि / Dirgha", "वृद्धि संधि", "यण संधि"), 1, "आ + आ = आ (दीर्घ स्वर संधि)।", "विद्या + आलय = विद्यालय (आ + आ = आ)।"), QuestionDifficulty.EASY),
        GradedBilingualMcq(BilingualMcq("dg_gr_m1", "Hindi & English", "'राजा का पुत्र — राजपुत्र' में कौन-सा समास है?", "Which Samas is in 'Rajputra'?", listOf("द्वंद्व", "तत्पुरुष / Tatpurush", "बहुव्रीहि", "अव्ययीभाव"), 1, "संबंध तत्पुरुष समास ('का' विभक्ति लोप)।", "संबंध तत्पुरुष समास।"), QuestionDifficulty.MEDIUM),
        GradedBilingualMcq(BilingualMcq("dg_gr_m2", "Hindi & English", "Choose the passive voice of: 'She writes a letter.'", "'She writes a letter.' का Passive Voice चुनें।", listOf("A letter is written by her.", "A letter was written by her.", "A letter is being written.", "A letter has written."), 0, "Simple present active (writes) → is/am/are + V3 (is written).", "Simple Present Passive: is + V3।"), QuestionDifficulty.MEDIUM),
        GradedBilingualMcq(BilingualMcq("dg_gr_h1", "Hindi & English", "'नौ दो ग्यारह होना' मुहावरे का सही अर्थ क्या है?", "Meaning of idiom 'Nau do gyarah hona'?", listOf("धन कमाना", "भाग जाना / Flee quickly", "झगड़ा करना", "गिनती सीखना"), 1, "भाग जाना / रफूचक्कर होना।", "अर्थ: चुपके से भाग जाना।"), QuestionDifficulty.HARD),
        GradedBilingualMcq(BilingualMcq("dg_gr_h2", "Hindi & English", "One word for 'A person who speaks many languages'?", "अनेक भाषाएँ बोलने वाले व्यक्ति के लिए एक शब्द?", listOf("Glutton", "Polyglot / बहुभाषी", "Stoic", "Cynic"), 1, "Poly = many, glot = tongue/language.", "Polyglot अर्थात बहुभाषी।"), QuestionDifficulty.HARD),

        // --- MATHS & REASONING ---
        GradedBilingualMcq(BilingualMcq("dg_mr_e1", "Maths & Reasoning", "What is 25% of 400?", "400 का 25% कितना होगा?", listOf("50", "100", "125", "150"), 1, "25% = 1/4; 400 ÷ 4 = 100.", "25% = 1/4; 400 ÷ 4 = 100।"), QuestionDifficulty.EASY),
        GradedBilingualMcq(BilingualMcq("dg_mr_e2", "Maths & Reasoning", "Find the missing term: 3, 6, 12, 24, ?", "अगली संख्या ज्ञात करें: 3, 6, 12, 24, ?", listOf("36", "48", "42", "50"), 1, "Each term multiplies by 2 → 24 × 2 = 48.", "प्रत्येक पद × 2 → 24 × 2 = 48।"), QuestionDifficulty.EASY),
        GradedBilingualMcq(BilingualMcq("dg_mr_m1", "Maths & Reasoning", "An item bought for ₹500 is sold for ₹600. Find the profit percentage.", "₹500 में खरीदकर ₹600 में बेचने पर लाभ प्रतिशत?", listOf("15%", "20%", "25%", "10%"), 1, "Profit = ₹100; % = (100/500)×100 = 20%.", "लाभ = ₹100; (100/500)×100 = 20%।"), QuestionDifficulty.MEDIUM),
        GradedBilingualMcq(BilingualMcq("dg_mr_m2", "Maths & Reasoning", "If A finishes work in 10 days and B in 15 days, together they finish in:", "A 10 दिन व B 15 दिन में काम करे, तो मिलकर कितने दिन?", listOf("5 days", "6 days / 6 दिन", "8 days", "12 days"), 1, "1/10 + 1/15 = 5/30 = 1/6 → 6 days.", "LCM 30 → क्षमता 3+2 = 5 → 30/5 = 6 दिन।"), QuestionDifficulty.MEDIUM),
        GradedBilingualMcq(BilingualMcq("dg_mr_h1", "Maths & Reasoning", "What is the angle between clock hands at 3:30?", "3:30 बजे घड़ी की दोनों सुइयों के बीच कितने डिग्री का कोण होगा?", listOf("60°", "75°", "82.5°", "90°"), 1, "|30×3 − 5.5×30| = |90 − 165| = 75°.", "|30H − 5.5M| = |90 − 165| = 75°।"), QuestionDifficulty.HARD),
        GradedBilingualMcq(BilingualMcq("dg_mr_h2", "Maths & Reasoning", "Difference between CI and SI on ₹10,000 at 10% p.a. for 2 years?", "₹10,000 पर 10% दर से 2 वर्ष के CI व SI का अंतर?", listOf("₹50", "₹100", "₹200", "₹250"), 1, "Diff = P × (R/100)² = 10000 × 0.01 = ₹100.", "अंतर = P×(R/100)² = ₹100।"), QuestionDifficulty.HARD)
    )

    fun allWithDifficulty(): List<GradedBilingualMcq> {
        val result = mutableListOf<GradedBilingualMcq>()
        result.addAll(extraGradedMcqs)

        // Classify existing bilingual catalog MCQs cleanly by index pattern (zero filler)
        val existingPools = listOf(
            RssbCetGrad2026Catalog.practiceMcqs,
            RajasthanGkMasterCatalog.practiceMcqs,
            IndiaStaticGkCatalog.practiceMcqs,
            GeneralScienceCatalog.practiceMcqs,
            GeneralComputerCatalog.practiceMcqs,
            BilingualVocabCatalog.quizMcqs
        )
        existingPools.forEach { pool ->
            pool.forEachIndexed { idx, q ->
                val diff = when (idx % 3) {
                    0 -> QuestionDifficulty.EASY
                    1 -> QuestionDifficulty.MEDIUM
                    else -> QuestionDifficulty.HARD
                }
                result += GradedBilingualMcq(q, diff)
            }
        }
        // Statement / Match-the-Following MCQs are naturally Hard/Medium
        ScholarAdvancedCatalogs.statementDrillMcqs.forEachIndexed { idx, q ->
            result += GradedBilingualMcq(q, if (idx % 2 == 0) QuestionDifficulty.HARD else QuestionDifficulty.MEDIUM)
        }
        ScholarAdvancedCatalogs.officialLetterMcqs.forEachIndexed { idx, q ->
            result += GradedBilingualMcq(q, if (idx < 2) QuestionDifficulty.EASY else QuestionDifficulty.MEDIUM)
        }
        // Auto-include all 51 Advance Content Vault packs, Full Constitution & 100-Wave MCQs (100 total) + Computer & Environment labs
        result.addAll(AdvanceContentHub.gradedExamMcqs)
        ScholarDeepContentCatalog.computerPracticalMcqs.forEachIndexed { idx, q ->
            result += GradedBilingualMcq(q, if (idx == 1) QuestionDifficulty.EASY else if (idx == 2) QuestionDifficulty.MEDIUM else QuestionDifficulty.HARD)
        }
        ScholarPolicyAndEnvCatalog.envQuizMcqs.forEachIndexed { idx, q ->
            result += GradedBilingualMcq(q, if (idx < 2) QuestionDifficulty.EASY else if (idx == 2) QuestionDifficulty.MEDIUM else QuestionDifficulty.HARD)
        }
        return result.distinctBy { it.mcq.id }
    }
}
