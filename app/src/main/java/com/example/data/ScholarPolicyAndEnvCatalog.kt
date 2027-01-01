package com.example.data

data class ConstitutionEntry(
    val id: String,
    val type: String, // "ARTICLE", "AMENDMENT", "CASE"
    val refLabel: String,
    val titleEn: String,
    val titleHi: String,
    val detailEn: String,
    val detailHi: String
)

data class SchemeOrStatItem(
    val id: String,
    val scope: String, // "Rajasthan", "Union", "Admin"
    val titleEn: String,
    val titleHi: String,
    val highlightEn: String,
    val highlightHi: String,
    val detailEn: String,
    val detailHi: String
)

data class DiChartSet(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val bars: List<Pair<String, Float>>,
    val unit: String,
    val questions: List<BilingualMcq>
)

data class EnvTopicItem(
    val id: String,
    val categoryEn: String,
    val categoryHi: String,
    val titleEn: String,
    val titleHi: String,
    val bodyEn: String,
    val bodyHi: String
)

object ScholarPolicyAndEnvCatalog {

    val constitutionEntries: List<ConstitutionEntry> = listOf(
        ConstitutionEntry("art_14", "ARTICLE", "Art. 14", "Equality before Law", "विधि के समक्ष समता", "Guarantees equal protection of laws to all persons within India.", "भारत में सभी व्यक्तियों को विधि के समक्ष समता व समान संरक्षण।"),
        ConstitutionEntry("art_17", "ARTICLE", "Art. 17", "Abolition of Untouchability", "अस्पृश्यता का अंत", "Practice of untouchability is abolished and forbidden in any form.", "अस्पृश्यता का अंत और किसी भी रूप में इसका आचरण दंडनीय है।"),
        ConstitutionEntry("art_21", "ARTICLE", "Art. 21", "Life & Personal Liberty", "प्राण एवं दैहिक स्वतंत्रता", "Includes right to privacy, clean environment, health & livelihood.", "निजता, स्वच्छ पर्यावरण, स्वास्थ्य व आजीविका का अधिकार शामिल।"),
        ConstitutionEntry("art_21a", "ARTICLE", "Art. 21A", "Right to Education (6–14 yrs)", "शिक्षा का अधिकार (6–14 वर्ष)", "Added by 86th Amendment Act 2002; free & compulsory education.", "86वें संशोधन (2002) द्वारा जोड़ा गया; निःशुल्क अनिवार्य शिक्षा।"),
        ConstitutionEntry("art_32", "ARTICLE", "Art. 32", "Constitutional Remedies", "संवैधानिक उपचारों का अधिकार", "Empowers Supreme Court to issue 5 writs; Heart & Soul of Constitution.", "सर्वोच्च न्यायालय की 5 रिट शक्तियाँ; संविधान की आत्मा।"),
        ConstitutionEntry("art_40", "ARTICLE", "Art. 40", "Village Panchayats (DPSP)", "ग्राम पंचायतों का गठन", "Directs the State to organise village panchayats as units of self-govt.", "राज्य ग्राम पंचायतों को स्वायत्त शासन की इकाई बनाएगा।"),
        ConstitutionEntry("art_51a", "ARTICLE", "Art. 51A", "Fundamental Duties (11)", "मौलिक कर्तव्य (11)", "Added via 42nd Amendment (1976) on Swaran Singh Committee recommendation.", "स्वर्ण सिंह समिति की अनुशंसा पर 42वें संशोधन (1976) द्वारा जोड़े गए।"),
        ConstitutionEntry("art_110", "ARTICLE", "Art. 110", "Money Bill Definition", "धन विधेयक परिभाषा", "Speaker's decision is final; introduced only in Lok Sabha.", "अध्यक्ष का निर्णय अंतिम; केवल लोकसभा में प्रस्तुत।"),
        ConstitutionEntry("art_112", "ARTICLE", "Art. 112", "Union Budget (AFS)", "वार्षिक वित्तीय विवरण (बजट)", "Constitution calls the Budget 'Annual Financial Statement'.", "संविधान में बजट को 'वार्षिक वित्तीय विवरण' कहा गया है।"),
        ConstitutionEntry("art_280", "ARTICLE", "Art. 280", "Finance Commission", "वित्त आयोग", "Constituted every 5 years by the President for Centre-State tax sharing.", "केंद्र-राज्य कर बँटवारे हेतु राष्ट्रपति द्वारा प्रति 5 वर्ष में गठित।"),
        ConstitutionEntry("art_324", "ARTICLE", "Art. 324", "Election Commission", "निर्वाचन आयोग", "Superintendence, direction and control of national & state elections.", "संसद व विधानसभा चुनावों का संचालन व नियंत्रण।"),
        ConstitutionEntry("art_352", "ARTICLE", "Art. 352", "National Emergency", "राष्ट्रीय आपातकाल", "Grounds: war, external aggression, or armed rebellion.", "आधार: युद्ध, बाह्य आक्रमण या सशस्त्र विद्रोह।"),
        ConstitutionEntry("art_368", "ARTICLE", "Art. 368", "Constitutional Amendment", "संविधान संशोधन प्रक्रिया", "Borrowed from South Africa; Parliament modifies Constitution.", "दक्षिण अफ्रीका से प्रेरित; संसद की संशोधन शक्ति।"),
        ConstitutionEntry("am_42", "AMENDMENT", "42nd (1976)", "Mini-Constitution", "लघु संविधान", "Added Socialist, Secular, Integrity to Preamble & Fundamental Duties.", "प्रस्तावना में समाजवादी, पंथनिरपेक्ष, अखंडता व मौलिक कर्तव्य जोड़े।"),
        ConstitutionEntry("am_44", "AMENDMENT", "44th (1978)", "Right to Property Moved", "संपत्ति अधिकार 300A में", "Removed Property from FR list and placed it under Art. 300A as legal right.", "संपत्ति के अधिकार को मौलिक अधिकार से हटाकर विधिक अधिकार (300A) बनाया।"),
        ConstitutionEntry("am_61", "AMENDMENT", "61st (1988)", "Voting Age 21 → 18", "मतदान आयु 21 से 18 वर्ष", "Expanded youth participation in Lok Sabha & Assembly elections.", "लोकसभा व विधानसभा चुनावों में युवाओं की भागीदारी बढ़ी।"),
        ConstitutionEntry("am_73_74", "AMENDMENT", "73rd & 74th (1992)", "Panchayats & Municipalities", "पंचायती राज व नगरीय निकाय", "Added 11th & 12th Schedules for grassroots democracy.", "11वीं (पंचायत) व 12वीं (नगरपालिका) अनुसूची जोड़ी गईं।"),
        ConstitutionEntry("am_101", "AMENDMENT", "101st (2016)", "GST Rollout", "वस्तु एवं सेवा कर (GST)", "Created GST Council (Art. 279A) effective 1 July 2017.", "1 जुलाई 2017 से GST व GST परिषद (अनु. 279A) लागू।"),
        ConstitutionEntry("am_106", "AMENDMENT", "106th (2023)", "Nari Shakti Vandan Adhiniyam", "नारी शक्ति वंदन अधिनियम", "Provides 33% reservation for women in Lok Sabha & State Assemblies.", "लोकसभा व विधानसभाओं में महिलाओं को 33% आरक्षण।"),
        ConstitutionEntry("cs_1", "CASE", "1973", "Kesavananda Bharati Case", "केशवानंद भारती वाद", "Established the 'Basic Structure Doctrine' limiting Parliament's Art. 368 power.", "संविधान के 'मूल ढांचे का सिद्धांत' (Basic Structure Doctrine) स्थापित किया।"),
        ConstitutionEntry("cs_2", "CASE", "1978", "Maneka Gandhi Case", "मेनका गांधी वाद", "Broadened Art. 21 to include 'due process' and foreign travel right.", "अनुच्छेद 21 के अंतर्गत विदेश यात्रा व 'उचित प्रक्रिया' का विस्तार।"),
        ConstitutionEntry("cs_3", "CASE", "1992", "Indra Sawhney Case", "इंदिरा साहनी वाद", "Upheld 27% OBC reservation, introduced creamy layer & 50% cap.", "27% OBC आरक्षण मान्य; क्रीमी लेयर व 50% सीमा का सिद्धांत।"),
        ConstitutionEntry("cs_4", "CASE", "2017", "K.S. Puttaswamy Case", "पुट्टस्वामी वाद", "9-judge bench unanimously declared Right to Privacy a FR under Art. 21.", "निजता के अधिकार को अनुच्छेद 21 के तहत मौलिक अधिकार घोषित किया।")
    )

    val adminAndEconomyItems: List<SchemeOrStatItem> = listOf(
        SchemeOrStatItem("ae_1", "Admin", "Rajasthan High Court & Constitutional Bodies", "राजस्थान उच्च न्यायालय व संवैधानिक निकाय", "Principal Seat: Jodhpur • Bench: Jaipur", "मुख्य पीठ: जोधपुर • खंडपीठ: जयपुर", "RPSC HQ is at Ajmer; RSSB HQ at Jaipur; Revenue Board at Ajmer; Lokayukta Secretariat at Jaipur.", "RPSC मुख्यालय अजमेर, RSSB जयपुर, राजस्व मंडल अजमेर व लोकायुक्त जयपुर में स्थित हैं।"),
        SchemeOrStatItem("ae_2", "Admin", "Panchayati Raj Pioneers (1959)", "पंचायती राज की शुरुआत", "Bagdari (Nagaur) — 2 Oct 1959", "बगदरी (नागौर) — 2 अक्टूबर 1959", "Rajasthan became the 1st state in India to launch 3-tier Panchayati Raj (Balwant Rai Mehta recommendation).", "बलवंत राय मेहता समिति की सिफारिश पर 3-स्तरीय व्यवस्था लागू करने वाला देश का पहला राज्य।"),
        SchemeOrStatItem("ae_3", "Rajasthan", "Eastern Rajasthan Canal Project (ERCP / PKC)", "पूर्वी राजस्थान नहर परियोजना", "13+ districts drinking & irrigation", "13+ जिलों हेतु पेयजल व सिंचाई", "Modified Parbati-Kalisindh-Chambal link aiming to supply water across eastern & south-eastern Rajasthan.", "पूर्वी व दक्षिण-पूर्वी राजस्थान में पेयजल व सिंचाई सुविधा हेतु संशोधित लिंक परियोजना।"),
        SchemeOrStatItem("ae_4", "Rajasthan", "Lado Protsahan & Chiranjeevi / MAA Yojana", "लाडो प्रोत्साहन व स्वास्थ्य योजना", "Girl child savings & cashless cover", "बालिका प्रोत्साहन व कैशलेस उपचार", "Direct savings bond for eligible newborn girls and expanded cashless healthcare access for Rajasthan families.", "बालिकाओं हेतु आर्थिक संबल व परिवारों को कैशलेस चिकित्सा सुरक्षा।"),
        SchemeOrStatItem("ae_5", "Union", "PM Surya Ghar: Muft Bijli Yojana", "पीएम सूर्य घर: मुफ्त बिजली योजना", "Up to 300 units free / month", "प्रति माह 300 यूनिट तक मुफ्त बिजली", "Promotes rooftop solar installation across 1 crore households with capital subsidy support.", "1 करोड़ घरों पर रूफटॉप सोलर लगाने हेतु केंद्रीय सब्सिडी योजना।"),
        SchemeOrStatItem("ae_6", "Union", "RBI Monetary Policy Indicators", "RBI मौद्रिक नीति सूचकांक", "Repo, Reverse Repo, CRR, SLR", "रेपो, रिवर्स रेपो, CRR, SLR", "Inflation targeting band in India is 4% ± 2% (i.e. 2% to 6%), set by the 6-member Monetary Policy Committee.", "भारत में मुद्रास्फीति लक्ष्य 4% ± 2% (2%–6%) है।")
    )

    val diSets: List<DiChartSet> = listOf(
        DiChartSet(
            "di_1", "Rajasthan Renewable Capacity Mix (GW — Illustrative Drill)", "राजस्थान ऊर्जा क्षमता अभ्यास (GW)",
            listOf("Solar / सौर" to 22f, "Wind / पवन" to 5.5f, "Thermal / तापीय" to 8.5f, "Hydro / जल" to 2f),
            "GW",
            listOf(
                BilingualMcq("di1_q1", "DI / डेटा व्याख्या", "What is the total combined capacity shown in the chart?", "चार्ट में दर्शाई गई कुल क्षमता कितनी है?", listOf("32 GW", "38 GW", "40 GW", "35 GW"), 1, "22 + 5.5 + 8.5 + 2 = 38 GW.", "22 + 5.5 + 8.5 + 2 = 38 GW।"),
                BilingualMcq("di1_q2", "DI / डेटा व्याख्या", "Solar forms approximately what percentage of the total 38 GW?", "कुल 38 GW में सौर ऊर्जा का लगभग प्रतिशत कितना है?", listOf("45%", "58%", "65%", "50%"), 1, "(22 / 38) × 100 ≈ 57.9% ≈ 58%.", "(22 / 38) × 100 ≈ 58%।")
            )
        ),
        DiChartSet(
            "di_2", "Quarterly Study Hours Log (Sample Drill)", "तिमाही अध्ययन घंटे (अभ्यास सेट)",
            listOf("GK" to 40f, "Math" to 30f, "Sci/Comp" to 18f, "Lang" to 12f),
            "hrs",
            listOf(
                BilingualMcq("di2_q1", "DI / डेटा व्याख्या", "What is the ratio of GK hours to Language hours?", "GK व भाषा अध्ययन घंटों का अनुपात क्या है?", listOf("3 : 1", "10 : 3", "5 : 2", "4 : 1"), 1, "40 : 12 simplified by ÷4 = 10 : 3.", "40 : 12 = 10 : 3।"),
                BilingualMcq("di2_q2", "DI / डेटा व्याख्या", "By what percentage do Math hours exceed Sci/Comp hours?", "गणित के घंटे विज्ञान/कंप्यूटर से कितने % अधिक हैं?", listOf("40%", "66.7%", "50%", "25%"), 1, "(30 − 18) / 18 × 100 = 12/18 × 100 = 66.7%.", "(12 / 18) × 100 = 66.7%।")
            )
        )
    )

    val envTopics: List<EnvTopicItem> = listOf(
        EnvTopicItem("ev_1", "Wetlands", "आर्द्रभूमि", "Ramsar Convention (1971)", "रामसर समझौता (1971)", "Adopted in Ramsar, Iran on 2 Feb 1971. Keoladeo Ghana (Bharatpur) & Sambhar Lake are iconic Rajasthan Ramsar sites.", "2 फरवरी 1971 को ईरान में। केवलादेव घाना (भरतपुर) व सांभर झील राजस्थान के प्रमुख रामसर स्थल हैं।"),
        EnvTopicItem("ev_2", "Conservation", "वन्यजीव संरक्षण", "Project Tiger & Project Elephant", "प्रोजेक्ट टाइगर व प्रोजेक्ट एलीफेंट", "Project Tiger started 1973 (Jim Corbett). Project Elephant launched 1992. Rajasthan reserves: Ranthambore, Sariska, Mukundra, Ramgarh Vishdhari, Dholpur-Karauli.", "प्रोजेक्ट टाइगर 1973 व एलीफेंट 1992 में शुरू। राजस्थान में रणथंभौर, सरिस्का, मुकुंदरा, रामगढ़ विषधारी व धौलपुर-करौली टाइगर रिजर्व।"),
        EnvTopicItem("ev_3", "Air Quality", "वायु गुणवत्ता", "National Air Quality Index (AQI)", "राष्ट्रीय वायु गुणवत्ता सूचकांक", "Tracks 8 pollutants (PM10, PM2.5, NO₂, SO₂, CO, O₃, NH₃, Pb). 0–50 Good, 51–100 Satisfactory, 101–200 Moderate, 201–300 Poor, 301–400 Very Poor, 401–500 Severe.", "8 प्रदूषक शामिल; 0–50 अच्छा, 51–100 संतोषजनक, 101–200 मध्यम, 201–300 खराब, 301–400 बहुत खराब, 401–500 गंभीर।"),
        EnvTopicItem("ev_4", "Climate", "जलवायु परिवर्तन", "COP Summits & Paris Agreement", "COP शिखर सम्मेलन व पेरिस समझौता", "Paris Agreement (COP21, 2015) targets limiting warming well below 2°C (ideally 1.5°C). India targets Net Zero by 2070 (Panchamrit).", "पेरिस समझौता (2015) का लक्ष्य तापमान वृद्धि 1.5°C–2°C से नीचे रखना। भारत का नेट-ज़ीरो लक्ष्य 2070 है।"),
        EnvTopicItem("ev_5", "Disaster", "आपदा प्रबंधन", "NDMA & Disaster Management Act 2005", "NDMA व आपदा प्रबंधन अधिनियम 2005", "Prime Minister chairs the National Disaster Management Authority (NDMA); Chief Minister chairs SDMA; District Collector chairs DDMA.", "NDMA के अध्यक्ष प्रधानमंत्री, SDMA के मुख्यमंत्री व DDMA के जिला कलेक्टर होते हैं।")
    )

    val envQuizMcqs: List<BilingualMcq> = listOf(
        BilingualMcq("ev_q1", "Environment / पर्यावरण", "When is World Wetlands Day celebrated every year?", "विश्व आर्द्रभूमि दिवस प्रतिवर्ष कब मनाया जाता है?", listOf("2 Feb / 2 फरवरी", "22 Mar / 22 मार्च", "22 Apr / 22 अप्रैल", "5 Jun / 5 जून"), 0, "Marks the adoption of the Ramsar Convention on 2 Feb 1971.", "2 फरवरी 1971 को रामसर समझौते पर हस्ताक्षर हुए।"),
        BilingualMcq("ev_q2", "Environment / पर्यावरण", "Who is the ex-officio Chairperson of NDMA in India?", "भारत में राष्ट्रीय आपदा प्रबंधन प्राधिकरण (NDMA) के अध्यक्ष कौन होते हैं?", listOf("Home Minister", "Prime Minister / प्रधानमंत्री", "President", "Defence Minister"), 1, "Under the Disaster Management Act 2005, PM chairs NDMA.", "आपदा प्रबंधन अधिनियम 2005 के अनुसार प्रधानमंत्री अध्यक्ष होते हैं।"),
        BilingualMcq("ev_q3", "Environment / पर्यावरण", "Which year has India targeted to achieve Net Zero carbon emissions?", "भारत ने नेट-ज़ीरो कार्बन उत्सर्जन का लक्ष्य किस वर्ष तक रखा है?", listOf("2047", "2050", "2070", "2080"), 2, "Announced as part of India's Panchamrit pledge at COP26 Glasgow.", "COP26 ग्लासगो में घोषित पंचामृत के तहत 2070 का लक्ष्य।"),
        BilingualMcq("ev_q4", "Environment / पर्यावरण", "Which pollutant is NOT one of the 8 gases/particles in India's AQI?", "भारत के AQI के 8 प्रदूषकों में निम्न में से कौन शामिल नहीं है?", listOf("PM2.5", "CO₂", "Ozone (O₃)", "Ammonia (NH₃)"), 1, "AQI measures PM10, PM2.5, NO₂, SO₂, CO, O₃, NH₃, and Pb — NOT CO₂.", "AQI में CO₂ शामिल नहीं है।")
    )
}
