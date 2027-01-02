package com.example.data

/**
 * Unified aggregator for all 51 advanced bilingual study packs (250 entries),
 * 200 auto-curated bilingual rapid study waves (W1–W200), and 110 graded bilingual MCQs
 * spanning Easy / Medium / Hard (including Full Constitution & 200-Wave MCQs).
 * Automatically merged into [DifficultyQuestionBank.allWithDifficulty] so
 * Custom Mock Builder, Adaptive Mock Engine, and all exam flows receive them.
 */
object AdvanceContentHub {

    val allPacks: List<AdvancePackMeta> =
        AdvanceRajHistoryCatalog.packs +
            AdvanceTechAndLabCatalog.packs +
            AdvanceAptitudeAndRefCatalog.packs +
            AdvanceTierTwoCatalog.packs +
            AdvanceTierThreeCatalog.packs +
            AdvanceAutoWavesCatalog.packs +
            AdvanceTenWavesCatalog.packs

    val allEntries: List<AdvanceStudyEntry> =
        AdvanceRajHistoryCatalog.entries +
            AdvanceTechAndLabCatalog.entries +
            AdvanceAptitudeAndRefCatalog.entries +
            AdvanceTierTwoCatalog.entries +
            AdvanceTierThreeCatalog.entries +
            AdvanceAutoWavesCatalog.entries +
            AdvanceTenWavesCatalog.entries

    val hundredWaves: List<AdvanceWaveCapsule> =
        AdvanceHundredWavesCatalog.hundredWaves + AdvanceHundredWavesTier2Catalog.waves101To200

    val waveDomains: List<String> = hundredWaves.map { it.domainLabel }.distinct()

    fun waveDomainHi(domain: String): String = when (domain) {
        "Rajasthan History" -> "राजस्थान इतिहास"
        "Rajasthan Geo" -> "राजस्थान भूगोल"
        "Indian History" -> "भारतीय इतिहास"
        "Geography" -> "भूगोल"
        "Polity" -> "राजव्यवस्था"
        "Economy" -> "अर्थव्यवस्था"
        "Science" -> "सामान्य विज्ञान"
        "Computer/BLIS" -> "कंप्यूटर / BLIS"
        "Languages" -> "हिंदी व अंग्रेज़ी"
        "Quant/Exam" -> "गणित व रणनीति"
        else -> domain
    }

    val examFilters: List<String> = listOf("All", "CET", "RPSC", "NTPC", "SSC", "PGDCA", "BLIS")

    fun packById(packId: String): AdvancePackMeta? = allPacks.firstOrNull { it.id == packId }

    fun entriesForPack(packId: String): List<AdvanceStudyEntry> =
        allEntries.filter { it.packId == packId }

    fun packIdsForExam(examFilter: String): Set<String> = when (examFilter.uppercase()) {
        "CET" -> allPacks.map { it.id }.toSet() - setOf("pgdca_lab", "blis_lab", "blis_sources_biblio", "blis_management_ict", "dbms_os_web_pgdca")
        "RPSC", "RAS" -> setOf(
            "rj_dynasties", "rj_art_craft", "rj_saints_lit", "rj_geo_atlas",
            "rj_schemes_budget", "rj_tourism_circuits", "rj_economy_sectors", "rj_rivers_lakes_dams",
            "in_mod_history", "in_ancient_medieval", "in_geo_rivers_passes", "in_polity_local_govt",
            "in_art_unesco", "defence_space_drdo", "env_conventions_deep", "banking_rbi_markets",
            "sports_olympics_cups", "world_geo", "world_history_ir", "chemistry_periodic_metals",
            "in_economy", "gen_sci_formulas", "sci_numericals_tools", "biology_botany_genetics",
            "polity_articles_matrix", "assertion_match_bank", "hindi_sahitya", "hindi_sandhi_samas_up",
            "hindi_precis_letter", "hindi_translation_press", "office_drafting",
            "pyq_rapid", "days_awards", "intl_orgs", "exam_formula_posters", "interview_dv_handbook"
        )
        "NTPC", "RRB" -> setOf(
            "in_mod_history", "in_ancient_medieval", "in_geo_rivers_passes", "in_polity_local_govt",
            "in_art_unesco", "defence_space_drdo", "env_conventions_deep", "banking_rbi_markets",
            "sports_olympics_cups", "world_geo", "world_history_ir", "chemistry_periodic_metals",
            "in_economy", "gen_sci_formulas", "sci_numericals_tools", "biology_botany_genetics",
            "polity_articles_matrix", "assertion_match_bank", "reasoning_vault",
            "reasoning_nonverbal", "quant_worked", "di_caselet_vault", "math_geo_prob_stat",
            "quant_puzzles_lasthour", "cyber_cloud_digital", "pyq_rapid",
            "days_awards", "intl_orgs", "exam_formula_posters"
        )
        "SSC" -> setOf(
            "in_mod_history", "in_ancient_medieval", "in_geo_rivers_passes", "in_polity_local_govt",
            "in_art_unesco", "defence_space_drdo", "env_conventions_deep", "banking_rbi_markets",
            "sports_olympics_cups", "world_geo", "world_history_ir", "chemistry_periodic_metals",
            "in_economy", "gen_sci_formulas", "sci_numericals_tools", "biology_botany_genetics",
            "polity_articles_matrix", "assertion_match_bank", "eng_mastery", "english_voice_narration",
            "reasoning_vault", "reasoning_nonverbal", "quant_worked", "math_geo_prob_stat",
            "di_caselet_vault", "quant_puzzles_lasthour", "typing_shortcuts_drill",
            "cyber_cloud_digital", "pyq_rapid", "days_awards", "intl_orgs",
            "exam_formula_posters", "interview_dv_handbook"
        )
        "PGDCA" -> setOf(
            "pgdca_lab", "dbms_os_web_pgdca", "typing_shortcuts_drill", "cyber_cloud_digital",
            "office_drafting", "eng_mastery", "english_voice_narration", "reasoning_vault",
            "exam_formula_posters", "interview_dv_handbook"
        )
        "BLIS" -> setOf(
            "blis_lab", "blis_sources_biblio", "blis_management_ict", "typing_shortcuts_drill",
            "cyber_cloud_digital", "office_drafting", "days_awards",
            "intl_orgs", "interview_dv_handbook"
        )
        else -> allPacks.map { it.id }.toSet()
    }

    fun entriesForExam(examFilter: String): List<AdvanceStudyEntry> {
        val allowed = packIdsForExam(examFilter)
        return allEntries.filter { it.packId in allowed }
    }

    fun packsForExam(examFilter: String): List<AdvancePackMeta> {
        val allowed = packIdsForExam(examFilter)
        return allPacks.filter { it.id in allowed }
    }

    val gradedExamMcqs: List<GradedBilingualMcq> = listOf(
        // Rajasthan Dynasties, Art, Saints & Geography
        GradedBilingualMcq(
            BilingualMcq(
                "adv_rd_1", "Rajasthan GK",
                "Who built the 9-storey Vijay Stambh at Chittorgarh after the Battle of Sarangpur (1437)?",
                "सारंगपुर युद्ध (1437) के पश्चात चित्तौड़गढ़ में विजय स्तंभ का निर्माण किसने करवाया?",
                listOf("Rana Sanga / राणा सांगा", "Maharana Kumbha / महाराणा कुंभा", "Maharana Pratap / महाराणा प्रताप", "Rawal Ratan Singh / रावल रतन सिंह"),
                1,
                "Maharana Kumbha defeated Mahmud Khilji I of Malwa in 1437 and erected Vijay Stambh.",
                "महाराणा कुंभा ने मालवा के महमूद खिलजी प्रथम को हराकर विजय स्तंभ बनवाया।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_rd_2", "Rajasthan GK",
                "Which folk deity is NOT counted among Rajasthan's Panch Pir?",
                "निम्न में से कौन-से लोकदेवता राजस्थान के पंच पीरों में शामिल नहीं हैं?",
                listOf("Gogaji / गोगाजी", "Ramdevji / रामदेवजी", "Tejaji / तेजाजी", "Harbhuji / हड़बूजी"),
                2,
                "Panch Pir are Gogaji, Ramdevji, Pabuji, Harbhuji & Mehaji Mangaliya — Tejaji is revered widely but not in Panch Pir.",
                "पंच पीर: गोगाजी, रामदेवजी, पाबूजी, हड़बूजी व मेहाजी मांगलिया। तेजाजी पंच पीरों में नहीं आते।"
            ),
            QuestionDifficulty.MEDIUM
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_rd_3", "Rajasthan GK",
                "Which battle did Col. James Tod call the 'Marathon of Mewar'?",
                "कर्नल जेम्स टॉड ने किस युद्ध को 'मेवाड़ का मैराथन' कहा?",
                listOf("Haldighati (1576)", "Dewair (1582) / दिवेर", "Khanwa (1527)", "Giri-Sumel (1544)"),
                1,
                "Maharana Pratap's decisive victory at Dewair (1582) restored most of Mewar.",
                "1582 के दिवेर युद्ध में महाराणा प्रताप की निर्णायक विजय को मेवाड़ का मैराथन कहा जाता है।"
            ),
            QuestionDifficulty.MEDIUM
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_ac_1", "Rajasthan GK",
                "The famous Kishangarh painting 'Bani Thani' was painted by which artist?",
                "किशनगढ़ शैली की प्रसिद्ध कृति 'बणी-ठणी' के चित्रकार कौन थे?",
                listOf("Nihal Chand / निहालचंद", "Sahibdin / साहिबदीन", "Ruknuddin / रुकनुद्दीन", "Molaram / मोलाराम"),
                0,
                "Commissioned by Sawant Singh (Nagari Das) and painted by Nihal Chand.",
                "सावंत सिंह (नागरीदास) के आश्रय में निहालचंद ने बणी-ठणी का चित्रांकन किया।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_ga_1", "Rajasthan GK",
                "Indira Gandhi Canal (IGNP) originates from which barrage?",
                "इंदिरा गांधी नहर परियोजना (IGNP) किस बैराज से निकलती है?",
                listOf("Kota Barrage", "Harike Barrage / हरिके बैराज", "Bajaj Sagar", "Bisalpur"),
                1,
                "Originates at Harike Barrage (Punjab) at the Sutlej–Beas confluence; architect Kanwar Sen.",
                "सतलज-ब्यास संगम पर स्थित हरिके बैराज (पंजाब) से प्रारंभ; जनक कँवर सेन।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_ga_2", "Rajasthan GK",
                "Which USDA soil order covers the black cotton soils of the Hadoti plateau?",
                "हाड़ौती पठार की काली कपास मिट्टी वैज्ञानिक वर्गीकरण में क्या कहलाती है?",
                listOf("Aridisols", "Entisols", "Vertisols / वर्टीसोल", "Alfisols"),
                2,
                "Vertisols dominate Kota, Bundi, Baran & Jhalawar (Hadoti black soil).",
                "कोटा-बूंदी-बारां-झालावाड़ (हाड़ौती) क्षेत्र में वर्टीसोल (काली मिट्टी) पाई जाती है।"
            ),
            QuestionDifficulty.HARD
        ),

        // Modern History, World Geography, Economy & Science
        GradedBilingualMcq(
            BilingualMcq(
                "adv_mh_1", "India Static GK",
                "At which Congress session (1929) was the resolution of 'Purna Swaraj' passed?",
                "1929 में 'पूर्ण स्वराज' का प्रस्ताव कांग्रेस के किस अधिवेशन में पारित हुआ?",
                listOf("Surat (1907)", "Belgaum (1924)", "Lahore (1929) / लाहौर", "Karachi (1931)"),
                2,
                "Presided by Jawaharlal Nehru on the bank of the Ravi river.",
                "रावी नदी के तट पर पं. जवाहरलाल नेहरू की अध्यक्षता में पूर्ण स्वराज प्रस्ताव पारित हुआ।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_mh_2", "India Static GK",
                "Which Act introduced 'Separate Electorates' in British India?",
                "ब्रिटिश भारत में 'पृथक निर्वाचक मंडल' किस अधिनियम द्वारा लागू किया गया?",
                listOf("Indian Councils Act 1892", "Morley-Minto Reforms 1909", "Montagu-Chelmsford 1919", "Govt of India Act 1935"),
                1,
                "The Indian Councils Act 1909 (Morley-Minto) introduced separate electorates.",
                "1909 के मार्ले-मिंटो सुधार द्वारा पृथक निर्वाचन प्रणाली प्रारंभ हुई।"
            ),
            QuestionDifficulty.HARD
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_wg_1", "India Static GK",
                "Which temperate grassland is located in Argentina (South America)?",
                "अर्जेंटीना (दक्षिण अमेरिका) में स्थित शीतोष्ण घास के मैदान क्या कहलाते हैं?",
                listOf("Prairies / प्रेयरी", "Pampas / पम्पास", "Velds / वेल्ड", "Downs / डाउन्स"),
                1,
                "Prairies = N. America, Pampas = Argentina, Velds = S. Africa, Downs = Australia.",
                "अर्जेंटीना = पम्पास, उत्तरी अमेरिका = प्रेयरी, दक्षिण अफ्रीका = वेल्ड।"
            ),
            QuestionDifficulty.MEDIUM
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_wg_2", "India Static GK",
                "Which strait separates Asia and North America?",
                "कौन-सी जलसंधि एशिया और उत्तरी अमेरिका को अलग करती है?",
                listOf("Strait of Hormuz", "Strait of Malacca", "Bering Strait / बेरिंग जलसंधि", "Strait of Gibraltar"),
                2,
                "The Bering Strait links the Arctic and Pacific Oceans between Russia and Alaska.",
                "बेरिंग जलसंधि रूस (एशिया) व अलास्का (उत्तरी अमेरिका) को अलग करती है।"
            ),
            QuestionDifficulty.MEDIUM
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_ec_1", "Polity & Economy",
                "Primary Deficit is calculated by subtracting what from Fiscal Deficit?",
                "प्राथमिक घाटा निकालने के लिए राजकोषीय घाटे में से क्या घटाया जाता है?",
                listOf("Direct Taxes / प्रत्यक्ष कर", "Interest Payments / ब्याज भुगतान", "Subsidies / सब्सिडी", "Revenue Receipts"),
                1,
                "Primary Deficit = Fiscal Deficit − Interest Payments.",
                "प्राथमिक घाटा = राजकोषीय घाटा − ब्याज भुगतान।"
            ),
            QuestionDifficulty.HARD
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_ec_2", "Polity & Economy",
                "On which date did NITI Aayog replace the Planning Commission?",
                "नीति आयोग ने योजना आयोग का स्थान किस तिथि को लिया?",
                listOf("15 Aug 2014", "1 Jan 2015 / 1 जनवरी 2015", "1 Apr 2015", "1 Jul 2017"),
                1,
                "NITI Aayog came into force on 1 January 2015 with the PM as ex-officio Chairperson.",
                "1 जनवरी 2015 से नीति आयोग लागू हुआ; प्रधानमंत्री इसके पदेन अध्यक्ष होते हैं।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_sc_1", "General Science",
                "Which acid is present in an ant sting?",
                "चींटी के डंक में कौन-सा अम्ल पाया जाता है?",
                listOf("Acetic Acid", "Citric Acid", "Formic (Methanoic) Acid / फॉर्मिक अम्ल", "Lactic Acid"),
                2,
                "Formic (methanoic) acid causes the stinging sensation.",
                "चींटी के डंक में फॉर्मिक (मेथेनोइक) अम्ल होता है।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_sc_2", "General Science",
                "National Space Day in India (23 August) commemorates which mission?",
                "भारत में 'राष्ट्रीय अंतरिक्ष दिवस' (23 अगस्त) किस मिशन की सफलता की स्मृति में मनाया जाता है?",
                listOf("Chandrayaan-1", "Mangalyaan", "Chandrayaan-3 / चंद्रयान-3", "Aditya-L1"),
                2,
                "Vikram lander of Chandrayaan-3 soft-landed near the Moon's south pole on 23 Aug 2023.",
                "23 अगस्त 2023 को चंद्रयान-3 के विक्रम लैंडर की दक्षिणी ध्रुव पर सॉफ्ट लैंडिंग।"
            ),
            QuestionDifficulty.EASY
        ),

        // PGDCA, BLIS & Office Drafting
        GradedBilingualMcq(
            BilingualMcq(
                "adv_pg_1", "Computer GK",
                "Which normal form eliminates transitive dependency (non-key → non-key)?",
                "कौन-सा नॉर्मल फॉर्म संक्रामक निर्भरता (transitive dependency) समाप्त करता है?",
                listOf("1NF", "2NF", "3NF", "UNF"),
                2,
                "1NF = atomic, 2NF = no partial dep, 3NF = no transitive dep.",
                "3NF में कोई भी गैर-प्रमुख गुण दूसरे गैर-प्रमुख गुण पर निर्भर नहीं होता।"
            ),
            QuestionDifficulty.HARD
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_pg_2", "Computer GK",
                "Which Python data type among the following is immutable?",
                "निम्न में से कौन-सा Python डेटा प्रकार अपरिवर्तनीय (immutable) है?",
                listOf("list", "dict", "set", "tuple"),
                3,
                "tuple, str, int, and float are immutable in Python; list, dict, and set are mutable.",
                "Python में tuple, str, int इम्यूटेबल होते हैं।"
            ),
            QuestionDifficulty.MEDIUM
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_pg_3", "Computer GK",
                "Which TCP port is used by DNS (Domain Name System) by default?",
                "DNS (डोमेन नेम सिस्टम) द्वारा डिफ़ॉल्ट रूप से कौन-सा पोर्ट उपयोग होता है?",
                listOf("Port 21", "Port 22", "Port 25", "Port 53"),
                3,
                "FTP=21, SSH=22, SMTP=25, DNS=53, HTTP=80, HTTPS=443.",
                "DNS का डिफ़ॉल्ट पोर्ट 53 है।"
            ),
            QuestionDifficulty.MEDIUM
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_bl_1", "Library & BLIS",
                "In S.R. Ranganathan's Colon Classification (PMEST), which symbol connects 'Time'?",
                "कोलन वर्गीकरण (PMEST) में 'समय (Time)' पक्ष के लिए कौन-सा योजक चिह्न प्रयुक्त होता है?",
                listOf("Comma (,)", "Semicolon (;)", "Colon (:)", "Single Quote (')"),
                3,
                "P(,) M(;) E(:) S(.) T(').",
                "P(,) M(;) E(:) S(.) T(')।"
            ),
            QuestionDifficulty.MEDIUM
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_bl_2", "Library & BLIS",
                "Which state enacted India's first Public Libraries Act (1948)?",
                "भारत का प्रथम सार्वजनिक पुस्तकालय अधिनियम (1948) किस राज्य में पारित हुआ?",
                listOf("Rajasthan (2006)", "Madras (Tamil Nadu) / मद्रास", "Karnataka (1965)", "Maharashtra (1967)"),
                1,
                "Madras Public Libraries Act 1948 was the first; Rajasthan passed its act in 2006.",
                "मद्रास अधिनियम 1948 प्रथम था; राजस्थान का अधिनियम 2006 में पारित हुआ।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_od_1", "Hindi & English",
                "Which official Hindi administrative term matches 'Corrigendum'?",
                "'Corrigendum' का सही हिंदी प्रशासनिक पारिभाषिक शब्द क्या है?",
                listOf("परिपत्र / Circular", "शुद्धि-पत्र / Corrigendum", "पृष्ठांकन / Endorsement", "अनुस्मारक / Reminder"),
                1,
                "Corrigendum = शुद्धि-पत्र; Circular = परिपत्र; Reminder = अनुस्मारक.",
                "Corrigendum का मानक हिंदी रूप 'शुद्धि-पत्र' है।"
            ),
            QuestionDifficulty.MEDIUM
        ),

        // Hindi, English, Reasoning, Quant & Intl Orgs
        GradedBilingualMcq(
            BilingualMcq(
                "adv_hs_1", "Hindi & English",
                "सोरठा छंद के प्रथम व तृतीय चरण में कितनी मात्राएँ होती हैं?",
                "How many matras occur in the 1st and 3rd lines of a Sortha verse?",
                listOf("11 मात्राएँ", "13 मात्राएँ", "16 मात्राएँ", "24 मात्राएँ"),
                0,
                "Sortha is the reverse of Doha: 11–13 matras (Doha = 13–11).",
                "सोरठा दोहे का उल्टा होता है (11–13 मात्राएँ)।"
            ),
            QuestionDifficulty.HARD
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_en_1", "Hindi & English",
                "Spot the grammatically correct sentence:",
                "व्याकरण की दृष्टि से सही वाक्य चुनिए:",
                listOf(
                    "I prefer tea than coffee.",
                    "No sooner did he arrive when it rained.",
                    "Neither Ravi nor his friends are coming.",
                    "He is senior than me."
                ),
                2,
                "With Neither...nor, the verb agrees with the nearer subject ('friends' → 'are').",
                "Neither...nor में क्रिया निकटतम कर्ता (friends) के अनुसार बहुवचन 'are' होती है।"
            ),
            QuestionDifficulty.HARD
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_qw_1", "Maths & Reasoning",
                "A train goes at 60 km/h and returns the same distance at 40 km/h. What is its average speed?",
                "एक ट्रेन 60 किमी/घंटा की चाल से जाकर 40 किमी/घंटा से लौटती है। औसत चाल क्या है?",
                listOf("50 km/h", "48 km/h", "45 km/h", "52 km/h"),
                1,
                "Average speed = 2xy/(x+y) = (2×60×40)/(60+40) = 48 km/h.",
                "औसत चाल = 2xy/(x+y) = 4800/100 = 48 किमी/घंटा।"
            ),
            QuestionDifficulty.MEDIUM
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "adv_io_1", "India Static GK",
                "Where is the headquarters of the World Trade Organization (WTO)?",
                "विश्व व्यापार संगठन (WTO) का मुख्यालय कहाँ स्थित है?",
                listOf("Washington D.C.", "New York", "Geneva / जिनेवा", "Paris / पेरिस"),
                2,
                "WTO replaced GATT on 1 Jan 1995 and is headquartered in Geneva, Switzerland.",
                "1 जनवरी 1995 को स्थापित WTO का मुख्यालय जिनेवा (स्विट्ज़रलैंड) में है।"
            ),
            QuestionDifficulty.EASY
        )
    ) + AdvanceTierTwoCatalog.gradedMcqs +
        AdvanceTierThreeCatalog.gradedMcqs +
        AdvanceAutoWavesCatalog.gradedMcqs +
        AdvanceTenWavesCatalog.gradedMcqs +
        ConstitutionFullFactsCatalog.constitutionMcqs +
        AdvanceHundredWavesCatalog.hundredWaveMcqs +
        AdvanceHundredWavesTier2Catalog.tier2WaveMcqs

    fun mcqsForExam(examFilter: String): List<GradedBilingualMcq> {
        val f = examFilter.uppercase()
        return when (f) {
            "PGDCA" -> gradedExamMcqs.filter { it.mcq.subject == "Computer GK" || it.mcq.id == "adv_od_1" || it.mcq.id == "adv_en_1" }
            "BLIS" -> gradedExamMcqs.filter { it.mcq.subject == "Library & BLIS" || it.mcq.id == "adv_od_1" || it.mcq.id == "adv_io_1" }
            "NTPC", "RRB" -> gradedExamMcqs.filter { it.mcq.subject in setOf("India Static GK", "General Science", "Polity & Economy", "Maths & Reasoning") }
            "SSC" -> gradedExamMcqs.filter { it.mcq.subject in setOf("India Static GK", "General Science", "Polity & Economy", "Maths & Reasoning", "Hindi & English") }
            "CET", "RPSC", "RAS" -> gradedExamMcqs.filter { it.mcq.subject != "Library & BLIS" }
            else -> gradedExamMcqs
        }
    }
}
