package com.example.data

/**
 * 5 consecutive auto-suggested & auto-implemented bilingual study waves:
 * Wave 1: Rajasthan Economy, Census & Industrial Belts
 * Wave 2: Science Numericals & Lab Instruments
 * Wave 3: World History, Revolutions & India's Foreign Policy
 * Wave 4: Hindi Journalism, Translation & Administrative Accuracy
 * Wave 5: Exam-Hall Speed Puzzles & Last-Hour Strategy
 */
object AdvanceAutoWavesCatalog {

    val packs: List<AdvancePackMeta> = listOf(
        AdvancePackMeta(
            "rj_economy_sectors", AdvancePackDomain.RAJASTHAN,
            "Rajasthan Economy & Sectors (W1)", "राजस्थान आर्थिक समीक्षा व उद्योग (W1)",
            "Census ranks, livestock, mineral belts, solar/wind & RIICO/DMIC",
            "जनगणना, पशुधन, खनिज पट्टी, ऊर्जा व औद्योगिक गलियारे"
        ),
        AdvancePackMeta(
            "sci_numericals_tools", AdvancePackDomain.NATIONAL,
            "Science Numericals & Tools (W2)", "विज्ञान संख्यात्मक प्रश्न व यंत्र (W2)",
            "Ohm/lens/KE worked problems, pH scale, instruments & diseases",
            "ओम/लेंस/ऊर्जा हल प्रश्न, pH स्केल, वैज्ञानिक यंत्र व रोग"
        ),
        AdvancePackMeta(
            "world_history_ir", AdvancePackDomain.NATIONAL,
            "World History & Foreign Policy (W3)", "विश्व इतिहास व विदेश नीति (W3)",
            "Revolutions, WWI/WWII, Panchsheel, NAM, Quad & summits",
            "क्रांतियाँ, विश्व युद्ध, पंचशील, गुटनिरपेक्षता व शिखर सम्मेलन"
        ),
        AdvancePackMeta(
            "hindi_translation_press", AdvancePackDomain.TECH_LIBRARY,
            "Hindi Translation & Press (W4)", "हिंदी अनुवाद व पत्रकारिता (W4)",
            "EN⇄HI govt sentence templates, journalism & wrong→right pairs",
            "शासकीय अनुवाद, पत्रकारिता व मानक शब्द प्रयोग"
        ),
        AdvancePackMeta(
            "quant_puzzles_lasthour", AdvancePackDomain.LANG_QUANT,
            "Speed Puzzles & Last-Hour (W5)", "तेज़ पहेलियाँ व अंतिम रिवीज़न (W5)",
            "Unit-digit cyclicity, remainder theorem, algebra & OMR tactics",
            "इकाई अंक, शेषफल प्रमेय, बीजगणित ट्रिक व OMR रणनीति"
        )
    )

    val entries: List<AdvanceStudyEntry> = listOf(
        // Wave 1: Rajasthan Economy, Census & Industrial Belts (4)
        AdvanceStudyEntry(
            "w1_1", "rj_economy_sectors", "Census 2011",
            "Rajasthan Census 2011 Highlights", "राजस्थान जनगणना 2011 मुख्य बिंदु",
            "Area: 3,42,239 sq km (#1 in India, 10.41%). Population: 6.85 cr. Density: 200/sq km (highest Jaipur 595, lowest Jaisalmer 17). Literacy: 66.1% (Male 79.2%, Female 52.1%; top Kota, lowest Jalore). Sex ratio: 928 (top Dungarpur 994).",
            "क्षेत्रफल: 3,42,239 वर्ग किमी (#1)। जनसंख्या घनत्व: 200 (सर्वाधिक जयपुर, न्यूनतम जैसलमेर 17)। साक्षरता: 66.1% (सर्वाधिक कोटा)।"
        ),
        AdvanceStudyEntry(
            "w1_2", "rj_economy_sectors", "Livestock",
            "Livestock & Agro-Leadership", "पशुधन व कृषि में राजस्थान का स्थान",
            "Rajasthan ranks #1 in India in Wool, Camel, Goat & Donkey population and leads in Mustard, Bajra (Pearl Millet), Cumin (Jeera), Coriander, and Guar production. National Research Centre on Camel: Jorbeer, Bikaner.",
            "ऊन, ऊँट, बकरी, सरसों, बाजरा व जीरा उत्पादन में प्रथम। राष्ट्रीय ऊँट अनुसंधान केंद्र: जोहड़बीड़ (बीकानेर)।"
        ),
        AdvanceStudyEntry(
            "w1_3", "rj_economy_sectors", "Industry",
            "RIICO, DMIC & Industrial Corridors", "RIICO, DMIC व औद्योगिक क्षेत्र",
            "RIICO (est. 1980) develops industrial parks & SEZs. Delhi–Mumbai Industrial Corridor (DMIC) passes extensively through Rajasthan (Alwar–Neemrana–Bhiwadi Japanese Zone, Khushkhera). Pachpadra (Barmer) hosts HPCL refinery.",
            "RIICO (1980); DMIC (नीमराणा-भिवाड़ी जापानी ज़ोन); पचपदरा (बाड़मेर) में HPCL रिफ़ाइनरी।"
        ),
        AdvanceStudyEntry(
            "w1_4", "rj_economy_sectors", "Energy",
            "Renewable & Thermal Energy Mix", "ऊर्जा संसाधन (सौर, पवन व ताप)",
            "Solar hubs: Bhadla (Jodhpur/Phalodi), Nokh (Jaisalmer). Wind farms: Jaisalmer (Amarkar/Bada Bagh), Pratapgarh. Supercritical thermal plants: Suratgarh (Sri Ganganagar), Chhabra (Baran), Kota.",
            "सौर ऊर्जा: भड़ला, नोख। पवन ऊर्जा: जैसलमेर, प्रतापगढ़। तापीय: सूरतगढ़, छबड़ा व कोटा।"
        ),

        // Wave 2: Science Numericals & Lab Instruments (4)
        AdvanceStudyEntry(
            "w2_1", "sci_numericals_tools", "Worked",
            "Physics Quick Numericals", "भौतिकी के त्वरित संख्यात्मक प्रश्न",
            "Q1: V=12V, R=4Ω ⇒ I = V/R = 3A; Power P = VI = 36W. Q2: Mirror/Lens f = +25 cm (+0.25 m) ⇒ Power P = 1/f = +4 Dioptre (convex). Q3: m=2 kg, v=5 m/s ⇒ KE = ½mv² = 25 J.",
            "V=IR, P=VI, लेंस शक्ति P=1/f (मी. में), गतिज ऊर्जा = ½mv²।",
            "Series: R = R₁+R₂  |  Parallel: 1/R = 1/R₁+1/R₂"
        ),
        AdvanceStudyEntry(
            "w2_2", "sci_numericals_tools", "pH Scale",
            "Common Everyday pH Values", "प्रमुख पदार्थों के pH मान",
            "Gastric juice ~1.2–2.0 | Lemon ~2.2 | Vinegar ~3.0 | Acid rain <5.6 | Milk ~6.5 | Pure water = 7.0 | Human blood = 7.4 (slightly basic) | Baking soda ~8.3 | Milk of Magnesia ~10.5.",
            "मानव रक्त = 7.4, शुद्ध जल = 7.0, अम्ल वर्षा < 5.6, दूध ~ 6.5, नींबू ~ 2.2।"
        ),
        AdvanceStudyEntry(
            "w2_3", "sci_numericals_tools", "Tools",
            "High-Yield Scientific Instruments", "प्रमुख वैज्ञानिक उपकरण व उपयोग",
            "Barometer (atmospheric pressure), Hygrometer (humidity), Hydrometer (liquid density), Sphygmomanometer (blood pressure), Anemometer (wind speed), Seismograph (earthquake), Altimeter (altitude), Lactometer (milk purity).",
            "बैरोमीटर (वायुदाब), हाइग्रोमीटर (आर्द्रता), सिस्मोग्राफ़ (भूकंप), एनीमोमीटर (पवन गति), लैक्टोमीटर (दूध)।"
        ),
        AdvanceStudyEntry(
            "w2_4", "sci_numericals_tools", "Biology",
            "Bacterial vs Viral vs Protozoan Diseases", "जीवाणु, विषाणु व प्रोटोजोआ रोग",
            "Bacterial: TB, Typhoid (Widal test), Cholera, Tetanus, Diphtheria. Viral: Polio, Dengue (Aedes), Hepatitis, Rabies, HIV/AIDS (ELISA test). Protozoan: Malaria (Plasmodium via Anopheles), Kala-azar, Amoebiasis.",
            "जीवाणु: TB, टाइफ़ाइड, हैजा। विषाणु: डेंगू, पोलियो, रेबीज़। प्रोटोजोआ: मलेरिया, कालाज़ार।"
        ),

        // Wave 3: World History, Wars & India's Foreign Policy (4)
        AdvanceStudyEntry(
            "w3_1", "world_history_ir", "Revolutions",
            "Major World Revolutions", "विश्व की प्रमुख क्रांतियाँ",
            "American Revolution (1776 — 'No taxation without representation'). French Revolution (1789 — Bastille, 'Liberty, Equality, Fraternity'). Russian Revolution (1917 — Lenin, Bolshevik). Industrial Revolution began in Britain (18th c.).",
            "अमेरिकी (1776), फ्रांसीसी (1789 — स्वतंत्रता, समानता, बंधुत्व), रूसी (1917 — लेनिन)।"
        ),
        AdvanceStudyEntry(
            "w3_2", "world_history_ir", "World Wars",
            "WWI (1914–18) & WWII (1939–45)", "प्रथम व द्वितीय विश्व युद्ध सार",
            "WWI triggered by Sarajevo assassination (1914); ended with Treaty of Versailles (1919) & League of Nations. WWII ended with UN founding (24 Oct 1945) & Hiroshima/Nagasaki bombings (6 & 9 Aug 1945).",
            "प्रथम विश्व युद्ध (1914–18 — वर्साय संधि)। द्वितीय (1939–45 — UN स्थापना 24 अक्टूबर 1945)।"
        ),
        AdvanceStudyEntry(
            "w3_3", "world_history_ir", "Foreign",
            "Panchsheel & Non-Aligned Movement", "पंचशील सिद्धांत व गुटनिरपेक्ष आंदोलन",
            "Panchsheel (1954, India–China): 5 principles of peaceful coexistence (respect sovereignty, non-aggression, non-interference, equality, peaceful coexistence). NAM founded 1961 (Belgrade — Nehru, Nasser, Tito).",
            "पंचशील (1954 — भारत-चीन)। गुटनिरपेक्ष आंदोलन (1961 बेलग्रेड — नेहरू, नासिर, टीटो)।"
        ),
        AdvanceStudyEntry(
            "w3_4", "world_history_ir", "Summits",
            "India's Key Strategic Groupings", "भारत के प्रमुख वैश्विक समूह",
            "Quad (India, USA, Japan, Australia — Indo-Pacific security). I2U2 (India, Israel, UAE, USA). SAARC (HQ Kathmandu, 1985). G7 (advanced economies). BRICS+ (multipolar emerging economies).",
            "क्वाड (भारत, USA, जापान, ऑस्ट्रेलिया), सार्क (काठमांडू, 1985), I2U2।"
        ),

        // Wave 4: Hindi Journalism, Translation & Administrative Accuracy (4)
        AdvanceStudyEntry(
            "w4_1", "hindi_translation_press", "Anuvad",
            "Official EN → HI Sentence Templates", "शासकीय अंग्रेज़ी→हिंदी अनुवाद प्रारूप",
            "'With reference to the subject cited above' = उपर्युक्त विषयांतर्गत। 'Action taken report may be furnished' = कृत कार्यवाही प्रतिवेदन प्रस्तुत किया जाए। 'For information and necessary action' = सूचनार्थ एवं आवश्यक कार्यवाही हेतु।",
            "RAS, CET व LDC मुख्य परीक्षाओं के लिए मानक कार्यालयीन अनुवाद वाक्य।"
        ),
        AdvanceStudyEntry(
            "w4_2", "hindi_translation_press", "Press",
            "Inverted Pyramid News Structure", "समाचार लेखन का उलटा पिरामिड सिद्धांत",
            "Top = Lead/Intro (5Ws+1H: Who, What, When, Where, Why, How). Middle = Body (quotes, supporting facts). Bottom = Tail (background context). Ensures editors can trim from the end without losing core news.",
            "उलटा पिरामिड: इंट्रो (6 ककार — क्या, कौन, कब, कहाँ, क्यों, कैसे) → बॉडी → समापन।"
        ),
        AdvanceStudyEntry(
            "w4_3", "hindi_translation_press", "Press",
            "Hindi Journalism Milestones", "हिंदी पत्रकारिता के मील के पत्थर",
            "1st Hindi newspaper: Udant Martand (30 May 1826, Kolkata — Pandit Jugal Kishore Shukla; 30 May = Hindi Journalism Day). First daily: Samachar Sudha Varshan (1854). Harijan/Young India (Gandhi).",
            "प्रथम हिंदी समाचार-पत्र: उदंत मार्तंड (30 मई 1826 — हिंदी पत्रकारिता दिवस)।"
        ),
        AdvanceStudyEntry(
            "w4_4", "hindi_translation_press", "Accuracy",
            "Common Vakya Shuddhi Fixes", "प्रमुख वाक्य शुद्धि सुधार",
            "WRONG: मैं प्रातः काल के समय टहलता हूँ। RIGHT: मैं प्रातः काल टहलता हूँ। WRONG: कृपया मेरे को पुस्तक दें। RIGHT: कृपया मुझे पुस्तक दें। WRONG: वह वापस लौट आया। RIGHT: वह लौट आया।",
            "अनावश्यक पुनरुक्ति (प्रातःकाल के समय / वापस लौट आया) व सर्वनाम अशुद्धियों से बचें।"
        ),

        // Wave 5: Exam-Hall Speed Puzzles & Last-Hour Checklist (4)
        AdvanceStudyEntry(
            "w5_1", "quant_puzzles_lasthour", "Number Sys",
            "Unit Digit Cyclicity (Power Trick)", "इकाई अंक ज्ञात करने की चक्रियता ट्रिक",
            "0, 1, 5, 6 always end in themselves! 4 & 9 repeat every 2 powers (odd/even). 2, 3, 7, 8 repeat every 4 powers: divide exponent by 4 and use remainder (if rem=0, use power 4). Example: 7⁴³ → 43 mod 4 = 3 → 7³ = 343 → unit digit 3.",
            "0,1,5,6 समान रहते हैं; 2,3,7,8 की घात को 4 से भाग देकर शेषफल लें।",
            "7⁴³ → rem(43,4)=3 → 7³ ends in 3"
        ),
        AdvanceStudyEntry(
            "w5_2", "quant_puzzles_lasthour", "Divisibility",
            "Fast Divisibility Rules (3, 7, 8, 9, 11)", "त्वरित विभाज्यता नियम (3, 8, 9, 11)",
            "3/9: Sum of digits divisible by 3/9. 4/8: Last 2/3 digits divisible by 4/8. 11: |(sum of odd-place digits) − (sum of even-place digits)| = 0 or multiple of 11. 72 = check both 8 & 9!",
            "11 से विभाज्यता: विषम व सम स्थानों के अंकों के योग का अंतर 0 या 11 का गुणज हो।"
        ),
        AdvanceStudyEntry(
            "w5_3", "quant_puzzles_lasthour", "Algebra",
            "Algebra Shortcut Identities (x + 1/x)", "बीजगणित शॉर्टकट (x + 1/x)",
            "If x + 1/x = k: then x² + 1/x² = k² − 2, and x³ + 1/x³ = k³ − 3k. If x − 1/x = k: then x² + 1/x² = k² + 2, and x³ − 1/x³ = k³ + 3k.",
            "x + 1/x = k होने पर वर्ग योग = k² − 2 तथा घन योग = k³ − 3k।",
            "k=3 ⇒ x²+1/x² = 7 | x³+1/x³ = 18"
        ),
        AdvanceStudyEntry(
            "w5_4", "quant_puzzles_lasthour", "Exam Hall",
            "Last-Hour OMR & Option-E Strategy", "परीक्षा-कक्ष OMR व विकल्प E रणनीति",
            "In RSSB exams with 5 options (A–E), leaving >10% questions completely unbubbled triggers disqualification — bubble 'E' (Not Attempted) for every skipped item in the final 10 minutes! Use 2-pass rule: solve sure-shots first, mark borderline for Pass 2.",
            "RSSB के 5-विकल्प नियम में छोड़े गए प्रश्नों पर अनिवार्य रूप से गोला 'E' भरें ताकि नेगेटिव या अयोग्यता से बचें।"
        )
    )

    val gradedMcqs: List<GradedBilingualMcq> = listOf(
        // Wave 1
        GradedBilingualMcq(
            BilingualMcq(
                "aw1_1", "Rajasthan GK",
                "According to Census 2011, which district of Rajasthan has the highest literacy rate?",
                "जनगणना 2011 के अनुसार राजस्थान के किस ज़िले की साक्षरता दर सर्वाधिक है?",
                listOf("Jaipur / जयपुर", "Kota / कोटा", "Jhunjhunu / झुंझुनू", "Sikar / सीकर"),
                1,
                "Kota leads Rajasthan in overall literacy (~76.6%), followed by Jaipur.",
                "राजस्थान में सर्वाधिक साक्षरता दर कोटा ज़िले की है।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "aw1_2", "Rajasthan GK",
                "Where is the National Research Centre on Camel located?",
                "राष्ट्रीय ऊँट अनुसंधान केंद्र कहाँ स्थित है?",
                listOf("Jodhpur", "Jorbeer (Bikaner) / जोहड़बीड़ (बीकानेर)", "Jaisalmer", "Barmer"),
                1,
                "Located at Jorbeer in Bikaner district.",
                "बीकानेर ज़िले के जोहड़बीड़ में स्थित है।"
            ),
            QuestionDifficulty.MEDIUM
        ),
        // Wave 2
        GradedBilingualMcq(
            BilingualMcq(
                "aw2_1", "General Science",
                "What is the normal pH of human arterial blood?",
                "मानव रक्त का सामान्य pH मान कितना होता है?",
                listOf("6.5", "7.0", "7.4", "8.4"),
                2,
                "Human blood is slightly alkaline around pH 7.35–7.45 (~7.4).",
                "मानव रक्त हल्का क्षारीय (pH 7.4) होता है।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "aw2_2", "General Science",
                "Which instrument measures atmospheric humidity?",
                "वायुमंडल की आर्द्रता (नमी) मापने के लिए किस यंत्र का उपयोग होता है?",
                listOf("Barometer", "Hygrometer / हाइग्रोमीटर", "Anemometer", "Lactometer"),
                1,
                "Hygrometer measures humidity; Hydrometer measures liquid specific gravity.",
                "हाइग्रोमीटर से आर्द्रता व बैरोमीटर से वायुदाब मापा जाता है।"
            ),
            QuestionDifficulty.MEDIUM
        ),
        // Wave 3
        GradedBilingualMcq(
            BilingualMcq(
                "aw3_1", "India Static GK",
                "The slogan 'Liberty, Equality, Fraternity' is associated with which revolution?",
                "'स्वतंत्रता, समानता, बंधुत्व' का नारा किस क्रांति से जुड़ा है?",
                listOf("Russian (1917)", "French (1789) / फ्रांसीसी क्रांति", "American (1776)", "Chinese (1949)"),
                1,
                "Popularised during the French Revolution (1789) and echoed in India's Preamble.",
                "1789 की फ्रांसीसी क्रांति से यह नारा प्रसिद्ध हुआ।"
            ),
            QuestionDifficulty.EASY
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "aw3_2", "Polity & Economy",
                "Where is the headquarters of SAARC (South Asian Association for Regional Cooperation)?",
                "सार्क (SAARC) का मुख्यालय कहाँ स्थित है?",
                listOf("Dhaka", "Kathmandu / काठमांडू", "New Delhi", "Colombo"),
                1,
                "SAARC was founded in Dhaka (1985) and its Secretariat is in Kathmandu, Nepal.",
                "स्थापना ढाका (1985); मुख्यालय काठमांडू (नेपाल)।"
            ),
            QuestionDifficulty.MEDIUM
        ),
        // Wave 4
        GradedBilingualMcq(
            BilingualMcq(
                "aw4_1", "Hindi & English",
                "भारत में 'हिंदी पत्रकारिता दिवस' प्रतिवर्ष किस तिथि को मनाया जाता है?",
                "On which date is Hindi Journalism Day observed every year?",
                listOf("14 September", "30 May / 30 मई", "10 January", "21 February"),
                1,
                "Marks the publication of the first Hindi newspaper Udant Martand on 30 May 1826.",
                "30 मई 1826 को प्रथम हिंदी पत्र 'उदंत मार्तंड' प्रकाशित हुआ था।"
            ),
            QuestionDifficulty.MEDIUM
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "aw4_2", "Hindi & English",
                "Standard Hindi meaning of official phrase 'For information and necessary action'?",
                "'For information and necessary action' का मानक हिंदी अनुवाद क्या है?",
                listOf("सूचनार्थ एवं आवश्यक कार्यवाही हेतु", "केवल पत्रावली हेतु", "अग्रिम आदेश तक स्थगित", "प्रतिलिपि संलग्न"),
                0,
                "Standard administrative endorsement wording in Govt offices.",
                "सरकारी पत्रों के पृष्ठांकन में यही मानक वाक्य प्रयुक्त होता है।"
            ),
            QuestionDifficulty.EASY
        ),
        // Wave 5
        GradedBilingualMcq(
            BilingualMcq(
                "aw5_1", "Maths & Reasoning",
                "If x + 1/x = 4, what is the value of x² + 1/x²?",
                "यदि x + 1/x = 4 हो, तो x² + 1/x² का मान क्या होगा?",
                listOf("12", "14", "16", "18"),
                1,
                "x² + 1/x² = k² − 2 = 4² − 2 = 14.",
                "k² − 2 = 16 − 2 = 14।"
            ),
            QuestionDifficulty.MEDIUM
        ),
        GradedBilingualMcq(
            BilingualMcq(
                "aw5_2", "Maths & Reasoning",
                "What is the unit digit of 7⁴³?",
                "7⁴³ का इकाई अंक क्या होगा?",
                listOf("1", "3", "7", "9"),
                1,
                "Cyclicity of 7 is 4; 43 mod 4 = 3 → 7³ = 343 → unit digit is 3.",
                "43 ÷ 4 पर शेषफल 3 → 7³ = 343 → इकाई अंक 3।"
            ),
            QuestionDifficulty.HARD
        )
    )
}
