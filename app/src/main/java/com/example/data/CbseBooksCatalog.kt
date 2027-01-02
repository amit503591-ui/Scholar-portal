package com.example.data

/**
 * Structured bilingual (English + शुद्ध हिंदी) CBSE / NCERT Textbook Summary & Study Notes
 * covering Classes 6–12 across core Board & Competitive Exam subjects.
 *
 * Each book renders in full plain-text format (for offline reading, Copy, Audio TTS & .TXT export)
 * AND exports offline as formatted A4 PDF via DocumentExporter.exportPdfAndShare.
 * Official government textbook PDF portals are provided for downloading verbatim NCERT chapters.
 */
data class CbseChapterSpec(
    val number: Int,
    val titleEn: String,
    val titleHi: String,
    val pointsEn: List<String>,
    val pointsHi: List<String>,
    val qaEn: String,
    val qaHi: String
)

data class CbsePortalLink(
    val label: String,
    val url: String
)

data class CbseBookSpec(
    val id: String,
    val classRange: String, // "CBSE 6–8", "CBSE 9–10", "CBSE 11–12"
    val subjectTag: String,
    val titleEn: String,
    val titleHi: String,
    val descEn: String,
    val descHi: String,
    val officialNote: String,
    val chapters: List<CbseChapterSpec>
)

object CbseBooksCatalog {

    val officialPortals: List<CbsePortalLink> = listOf(
        CbsePortalLink("NCERT PDFs (Class 1–12)", "https://ncert.nic.in/textbook.php"),
        CbsePortalLink("ePathshala Textbooks", "https://epathshala.nic.in/process.php?id=students&type=eTextbooks&ln=en"),
        CbsePortalLink("CBSE Academic Curriculum", "https://cbseacademic.nic.in/curriculum.html"),
        CbsePortalLink("CBSE Sample Papers", "https://cbseacademic.nic.in/SQP_CLASSX_2024-25.html")
    )

    private fun ch(
        n: Int,
        tEn: String,
        tHi: String,
        pEn: List<String>,
        pHi: List<String>,
        qEn: String,
        qHi: String
    ) = CbseChapterSpec(n, tEn, tHi, pEn, pHi, qEn, qHi)

    private val specs: List<CbseBookSpec> = listOf(
        // ==================== CBSE 6–8 ====================
        CbseBookSpec(
            id = "cbse_6_science",
            classRange = "CBSE 6–8",
            subjectTag = "Class 6 • Science",
            titleEn = "CBSE Class 6 Science — Foundation Text & PDF",
            titleHi = "CBSE कक्षा 6 विज्ञान — आधार पुस्तक (PDF/TXT)",
            descEn = "Food components, separation, plants, motion, light, electricity & magnets with Q&As.",
            descHi = "भोजन के घटक, पदार्थों का पृथक्करण, पौधे, गति, प्रकाश, विद्युत व चुंबक।",
            officialNote = "NCERT Class 6 Science (Curiosity)",
            chapters = listOf(
                ch(
                    1, "Components of Food & Nutrition", "भोजन के घटक और पोषण",
                    listOf("Carbohydrates & fats give energy; proteins build/repair tissues.", "Vitamins A (vision), B-complex (beriberi prevention), C (scurvy), D (rickets).", "Deficiency of iron causes anaemia; iodine deficiency causes goitre."),
                    listOf("कार्बोहाइड्रेट व वसा ऊर्जा देते हैं; प्रोटीन शरीर की वृद्धि व मरम्मत करते हैं।", "विटामिन A (रतौंधी रोकथाम), B (बेरी-बेरी), C (स्कर्वी), D (रिकेट्स)।", "लौह की कमी से एनीमिया और आयोडीन की कमी से घेंघा रोग होता है।"),
                    "Q: Which vitamin is synthesized in skin via sunlight? Ans: Vitamin D (prevents rickets).",
                    "प्र.: सूर्य के प्रकाश से त्वचा में कौन-सा विटामिन बनता है? उत्तर: विटामिन D (रिकेट्स से बचाव)।"
                ),
                ch(
                    2, "Separation of Substances & Materials", "पदार्थों का पृथक्करण व गुण",
                    listOf("Handpicking, threshing, winnowing, sieving separate solid mixtures.", "Sedimentation, decantation, filtration clear insoluble solids from liquids.", "Evaporation & condensation recover dissolved salts and pure water."),
                    listOf("हस्तचयन, थ्रेशिंग, निष्पावन व चालन ठोस मिश्रण अलग करने की विधियाँ हैं।", "अवसादन, निस्तारण व निस्यंदन से अघुलनशील ठोस अलग किए जाते हैं।", "वाष्पीकरण व संघनन से घुला नमक व शुद्ध जल प्राप्त होता है।"),
                    "Q: How is salt obtained from seawater? Ans: By evaporation in shallow pits.",
                    "प्र.: समुद्र के जल से नमक कैसे मिलता है? उत्तर: वाष्पीकरण द्वारा।"
                ),
                ch(
                    3, "Motion, Light, Electricity & Magnets", "गति, प्रकाश, विद्युत और चुंबक",
                    listOf("SI unit of length is metre (m). Types of motion: rectilinear, circular, periodic.", "Light travels in straight lines; opaque objects cast shadows; pinhole camera forms inverted image.", "Magnet has North & South poles; like poles repel, unlike poles attract."),
                    listOf("लंबाई का SI मात्रक मीटर (m) है। गति के प्रकार: सरल रेखीय, वृत्तीय, आवर्ती।", "प्रकाश सीधी रेखा में चलता है; अपारदर्शी वस्तुएँ छाया बनाती हैं।", "चुंबक के दो ध्रुव (N, S) होते हैं; समान ध्रुव प्रतिकर्षित, विपरीत आकर्षित होते हैं।"),
                    "Q: What image does a pinhole camera form? Ans: Real and inverted image.",
                    "प्र.: सूची-छिद्र (पिनहोल) कैमरा कैसा प्रतिबिंब बनाता है? उत्तर: वास्तविक और उल्टा।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_6_sst",
            classRange = "CBSE 6–8",
            subjectTag = "Class 6 • Social Science",
            titleEn = "CBSE Class 6 Social Science — History, Geo & Civics",
            titleHi = "CBSE कक्षा 6 सामाजिक विज्ञान — इतिहास, भूगोल, नागरिक",
            descEn = "Harappa, Mauryas, Earth motions, latitudes/longitudes, Panchayati Raj & diversity.",
            descHi = "हड़प्पा, मौर्य वंश, पृथ्वी की गतियाँ, अक्षांश-देशांतर व पंचायती राज।",
            officialNote = "NCERT Class 6 Exploring Society / Our Pasts I",
            chapters = listOf(
                ch(
                    1, "Indus Valley Civilization to Mauryan Empire", "सिंधु घाटी सभ्यता से मौर्य साम्राज्य",
                    listOf("Harappa & Mohenjo-daro (~2500 BCE) featured planned grid drains, citadels & Great Bath.", "Vedas (Rig, Sama, Yajur, Atharva) form earliest Sanskrit literature.", "Ashoka (Maurya) fought Kalinga war (261 BCE) and promoted Dhamma via rock edicts."),
                    listOf("हड़प्पा व मोहनजोदड़ो (~2500 ई.पू.) में नगरीय योजना, नालियाँ व विशाल स्नानागार थे।", "चार वेद: ऋग्वेद, सामवेद, यजुर्वेद, अथर्ववेद प्राचीनतम साहित्य हैं।", "अशोक ने कलिंग युद्ध (261 ई.पू.) के बाद धम्म अपनाया और शिलालेख लिखवाए।"),
                    "Q: Which ancient city had the Great Bath? Ans: Mohenjo-daro.",
                    "प्र.: विशाल स्नानागार किस प्राचीन नगर में मिला? उत्तर: मोहनजोदड़ो।"
                ),
                ch(
                    2, "Earth in Solar System, Globes & Maps", "सौरमंडल में पृथ्वी, ग्लोब व मानचित्र",
                    listOf("8 planets orbit Sun; Earth rotates in 24h (day/night) & revolves in 365¼ days (seasons).", "Equator (0°), Tropic of Cancer (23½°N), Tropic of Capricorn (23½°S); 1° longitude = 4 minutes.", "IST is 82½°E longitude (UTC + 5:30 hours)."),
                    listOf("सूर्य के चारों ओर 8 ग्रह हैं। पृथ्वी 24 घंटे में घूर्णन (दिन-रात) व 365¼ दिन में परिक्रमण (ऋतुएँ) करती है।", "कर्क रेखा (23½°उ.), भूमध्य रेखा (0°), मकर रेखा (23½°द.); 1° देशांतर = 4 मिनट।", "भारतीय मानक समय (IST) 82½° पूर्व देशांतर (UTC + 5:30) है।"),
                    "Q: How much ahead is IST compared to GMT? Ans: 5 hours 30 minutes.",
                    "प्र.: भारतीय मानक समय GMT से कितना आगे है? उत्तर: 5 घंटे 30 मिनट।"
                ),
                ch(
                    3, "Diversity, Government & Panchayati Raj", "विविधता, सरकार और पंचायती राज",
                    listOf("Gram Sabha approves village development plans; Gram Panchayat implements them.", "Three-tier rural governance: Gram Panchayat, Panchayat Samiti, Zila Parishad.", "Urban bodies: Nagar Panchayat, Municipal Council, Municipal Corporation."),
                    listOf("ग्राम सभा गाँव की योजनाओं को स्वीकृति देती है; ग्राम पंचायत लागू करती है।", "त्रि-स्तरीय व्यवस्था: ग्राम पंचायत, पंचायत समिति, जिला परिषद।", "शहरी निकाय: नगर पंचायत, नगर परिषद व नगर निगम।"),
                    "Q: Who elects the Sarpanch / Gram Panchayat? Ans: Registered adult voters of the Gram Sabha.",
                    "प्र.: सरपंच व ग्राम पंचायत का चुनाव कौन करता है? उत्तर: ग्राम सभा के वयस्क मतदाता।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_7_science",
            classRange = "CBSE 6–8",
            subjectTag = "Class 7 • Science",
            titleEn = "CBSE Class 7 Science — Complete Revision Book",
            titleHi = "CBSE कक्षा 7 विज्ञान — संपूर्ण अध्ययन पुस्तक",
            descEn = "Plant/animal nutrition, heat transfer, acids/bases, respiration, mirrors & electric effects.",
            descHi = "पादप/प्राणी पोषण, ऊष्मा, अम्ल-क्षार, श्वसन, दर्पण व विद्युत प्रभाव।",
            officialNote = "NCERT Class 7 Science",
            chapters = listOf(
                ch(
                    1, "Nutrition, Heat & Acids/Bases/Salts", "पोषण, ऊष्मा और अम्ल-क्षार-लवण",
                    listOf("Photosynthesis: 6CO2 + 6H2O → C6H12O6 + 6O2 (in chlorophyll using sunlight).", "Heat transfers by conduction (solids), convection (liquids/gases) & radiation (vacuum).", "Acids turn blue litmus red (HCl, citric); bases turn red litmus blue (NaOH, soap)."),
                    listOf("प्रकाश-संश्लेषण: 6CO2 + 6H2O → C6H12O6 + 6O2 (क्लोरोफिल व सूर्यप्रकाश में)।", "ऊष्मा स्थानांतरण: चालन (ठोस), संवहन (द्रव/गैस) और विकिरण (निर्वात में भी)।", "अम्ल नीले लिटमस को लाल करते हैं; क्षार लाल लिटमस को नीला करते हैं।"),
                    "Q: Normal human body temperature on Celsius & Fahrenheit? Ans: 37°C / 98.6°F.",
                    "प्र.: मानव शरीर का सामान्य तापमान? उत्तर: 37°C (98.6°F)।"
                ),
                ch(
                    2, "Respiration, Transport & Electric Current", "श्वसन, परिवहन और विद्युत धारा",
                    listOf("Aerobic respiration uses O2 releasing high energy; anaerobic yields lactic acid or alcohol.", "Xylem transports water & minerals; Phloem transports food in plants.", "Electric fuse melts on excess current (heating effect); electromagnets use magnetic effect."),
                    listOf("वायवीय श्वसन ऑक्सीजन से अधिक ऊर्जा देता है; अवायवीय में लैक्टिक अम्ल/अल्कोहल बनता है।", "जाइलम जल व खनिज ले जाता है; फ्लोएम भोजन का संवहन करता है।", "विद्युत फ्यूज ऊष्मीय प्रभाव से सुरक्षा करता है; विद्युत-चुंबक चुंबकीय प्रभाव पर आधारित है।"),
                    "Q: Which vascular tissue carries food from leaves? Ans: Phloem.",
                    "प्र.: पत्तियों से भोजन का परिवहन कौन-सा ऊतक करता है? उत्तर: फ्लोएम।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_7_sst",
            classRange = "CBSE 6–8",
            subjectTag = "Class 7 • Social Science",
            titleEn = "CBSE Class 7 Social Science — Medieval India & Environment",
            titleHi = "CBSE कक्षा 7 सामाजिक विज्ञान — मध्यकालीन भारत व पर्यावरण",
            descEn = "Delhi Sultanate, Mughals, Bhakti/Sufi saints, atmosphere layers, ocean currents & equality.",
            descHi = "दिल्ली सल्तनत, मुगल, भक्ति-सूफी, वायुमंडल की परतें व समानता।",
            officialNote = "NCERT Class 7 Our Pasts II, Our Environment, Social & Political Life II",
            chapters = listOf(
                ch(
                    1, "Delhi Sultanate, Mughals & Bhakti Movement", "दिल्ली सल्तनत, मुगल व भक्ति आंदोलन",
                    listOf("5 Sultanate dynasties (1206–1526): Slave, Khalji, Tughlaq, Sayyid, Lodi.", "First Battle of Panipat (1526): Babur founded Mughal Empire; Akbar promoted Sulh-i-Kul.", "Bhakti & Sufi saints: Kabir, Nanak, Mirabai, Chishti preached devotion & equality."),
                    listOf("दिल्ली सल्तनत के 5 वंश (1206–1526): गुलाम, खिलजी, तुगलक, सैयद, लोदी।", "पानीपत का प्रथम युद्ध (1526): बाबर ने मुगल साम्राज्य की नींव रखी; अकबर ने सुलह-ए-कुल अपनाया।", "कबीर, नानक, मीराबाई व चिश्ती संतों ने प्रेम व समानता का संदेश दिया।"),
                    "Q: When was the First Battle of Panipat fought? Ans: 1526 CE (Babur vs Ibrahim Lodi).",
                    "प्र.: पानीपत का प्रथम युद्ध कब हुआ? उत्तर: 1526 ई. (बाबर बनाम इब्राहिम लोदी)।"
                ),
                ch(
                    2, "Atmosphere Layers & Interior of Earth", "वायुमंडल की परतें व पृथ्वी की आंतरिक संरचना",
                    listOf("Earth interior: Crust (Sial), Mantle (Sima), Core (Nife).", "Atmosphere order: Troposphere (weather), Stratosphere (ozone), Mesosphere, Thermosphere, Exosphere.", "Air composition: Nitrogen 78%, Oxygen 21%, Argon 0.93%, CO2 ~0.04%."),
                    listOf("पृथ्वी की परतें: भूपर्पटी (सियाल), मैंटल (सीमा), क्रोड (निफे)।", "वायुमंडल: क्षोभमंडल (मौसम), समतापमंडल (ओजोन), मध्यमंडल, बाह्य वायुमंडल, बहिर्मंडल।", "वायु में नाइट्रोजन 78%, ऑक्सीजन 21%, आर्गन 0.93% और CO2 ~0.04% है।"),
                    "Q: In which layer is the ozone shield located? Ans: Stratosphere.",
                    "प्र.: ओजोन परत वायुमंडल की किस परत में है? उत्तर: समतापमंडल।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_8_science",
            classRange = "CBSE 6–8",
            subjectTag = "Class 8 • Science",
            titleEn = "CBSE Class 8 Science — Exam Master Edition",
            titleHi = "CBSE कक्षा 8 विज्ञान — परीक्षा मास्टर संस्करण",
            descEn = "Crop production, microorganisms, coal/petroleum, force/pressure, sound, cells & light.",
            descHi = "फसल उत्पादन, सूक्ष्मजीव, कोयला-पेट्रोलियम, बल-दाब, ध्वनि, प्रकाश व कोशिका।",
            officialNote = "NCERT Class 8 Science",
            chapters = listOf(
                ch(
                    1, "Crops, Microorganisms & Fossil Fuels", "फसलें, सूक्ष्मजीव व जीवाश्म ईंधन",
                    listOf("Kharif crops (monsoon: paddy, maize); Rabi crops (winter: wheat, gram, mustard).", "Rhizobium fixes nitrogen in legume root nodules; penicillin discovered by Alexander Fleming.", "LPG = mostly Butane & Propane; CNG = Compressed Natural Gas (Methane)."),
                    listOf("खरीफ (वर्षा: धान, मक्का); रबी (शीत: गेहूँ, चना, सरसों)।", "राइजोबियम दलहनी जड़ों में नाइट्रोजन स्थिरीकरण करता है; पेनिसिलिन की खोज फ्लेमिंग ने की।", "LPG में मुख्यतः ब्यूटेन/प्रोपेन व CNG में मीथेन होती है।"),
                    "Q: Who discovered Penicillin (first antibiotic)? Ans: Alexander Fleming (1928).",
                    "प्र.: प्रथम एंटीबायोटिक पेनिसिलिन की खोज किसने की? उत्तर: अलेक्जेंडर फ्लेमिंग (1928)।"
                ),
                ch(
                    2, "Force, Pressure, Sound & Light Laws", "बल, दाब, ध्वनि व प्रकाश के नियम",
                    listOf("Pressure = Force / Area (SI unit: Pascal = N/m²). Liquid pressure increases with depth.", "Sound cannot travel in vacuum; audible human range is 20 Hz to 20,000 Hz.", "Laws of Reflection: Angle of incidence (∠i) = Angle of reflection (∠r); plane mirror forms virtual erect image."),
                    listOf("दाब = बल / क्षेत्रफल (SI मात्रक: पास्कल)। गहराई बढ़ने पर द्रव दाब बढ़ता है।", "ध्वनि निर्वात में नहीं चल सकती; मानव श्रव्य सीमा 20 Hz से 20,000 Hz है।", "परावर्तन नियम: आपतन कोण (∠i) = परावर्तन कोण (∠r)।"),
                    "Q: What is the SI unit of frequency? Ans: Hertz (Hz).",
                    "प्र.: आवृत्ति का SI मात्रक क्या है? उत्तर: हर्ट्ज़ (Hz)।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_8_sst",
            classRange = "CBSE 6–8",
            subjectTag = "Class 8 • Social Science",
            titleEn = "CBSE Class 8 Social Science — Modern India & Constitution",
            titleHi = "CBSE कक्षा 8 सामाजिक विज्ञान — आधुनिक भारत व संविधान",
            descEn = "1857 Revolt, British revenue policies, freedom struggle, resources, Constitution & Judiciary.",
            descHi = "1857 क्रांति, ब्रिटिश नीतियाँ, स्वतंत्रता संग्राम, संसाधन, संविधान व न्यायपालिका।",
            officialNote = "NCERT Class 8 Our Pasts III, Resources & Development, Social & Political Life III",
            chapters = listOf(
                ch(
                    1, "1857 Revolt & Indian National Movement", "1857 की क्रांति और राष्ट्रीय आंदोलन",
                    listOf("1857 Revolt began at Meerut (10 May 1857); leaders: Rani Lakshmibai, Nana Saheb, Kunwar Singh, Bahadur Shah II.", "INC founded in 1885 (A.O. Hume, first president W.C. Bonnerjee).", "Gandhian movements: Champaran (1917), Non-Cooperation (1920), Dandi March (1930), Quit India (1942)."),
                    listOf("1857 क्रांति 10 मई को मेरठ से शुरू; प्रमुख नेता: रानी लक्ष्मीबाई, नाना साहेब, कुँवर सिंह, बहादुर शाह ज़फर।", "कांग्रेस की स्थापना 1885 में (ए.ओ. ह्यूम; प्रथम अध्यक्ष व्योमेश चंद्र बनर्जी)।", "चंपारण (1917), असहयोग (1920), दांडी मार्च (1930), भारत छोड़ो (1942)।"),
                    "Q: Who gave the slogan 'Do or Die' in 1942? Ans: Mahatma Gandhi (Quit India Movement).",
                    "प्र.: 1942 में 'करो या मरो' का नारा किसने दिया? उत्तर: महात्मा गांधी (भारत छोड़ो आंदोलन)।"
                ),
                ch(
                    2, "Indian Constitution, Secularism & Judiciary", "भारतीय संविधान, धर्मनिरपेक्षता व न्यायपालिका",
                    listOf("Key features: Federalism, Parliamentary form, Separation of Powers, Fundamental Rights, Secularism.", "Parliament = President + Lok Sabha (Lower House) + Rajya Sabha (Upper House).", "Supreme Court (1950) sits at top of integrated judiciary; PIL introduced in early 1980s."),
                    listOf("प्रमुख विशेषताएँ: संघवाद, संसदीय प्रणाली, शक्ति पृथक्करण, मौलिक अधिकार व धर्मनिरपेक्षता।", "संसद = राष्ट्रपति + लोकसभा (निम्न सदन) + राज्यसभा (उच्च सदन)।", "सर्वोच्च न्यायालय एकीकृत न्यायपालिका का शीर्ष है; जनहित याचिका (PIL) 1980 के दशक में शुरू हुई।"),
                    "Q: Which article guarantees Right to Constitutional Remedies? Ans: Article 32.",
                    "प्र.: संवैधानिक उपचारों का अधिकार किस अनुच्छेद में है? उत्तर: अनुच्छेद 32।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_6_8_math",
            classRange = "CBSE 6–8",
            subjectTag = "Class 6–8 • Mathematics",
            titleEn = "CBSE Class 6–8 Mathematics — Core Formula Book",
            titleHi = "CBSE कक्षा 6–8 गणित — मुख्य सूत्र व अभ्यास पुस्तक",
            descEn = "Number system, HCF/LCM, ratios, percentages, linear equations, mensuration & exponents.",
            descHi = "संख्या पद्धति, ल.स./म.स., अनुपात, प्रतिशत, समीकरण, क्षेत्रमिति व घातांक।",
            officialNote = "NCERT Class 6–8 Mathematics (Ganita Prakash / Textbooks)",
            chapters = listOf(
                ch(
                    1, "Arithmetic, Ratio, Percentage & Interest", "अंकगणित, अनुपात, प्रतिशत व ब्याज",
                    listOf("HCF × LCM = Product of two numbers. Sum of first n natural numbers = n(n+1)/2.", "SI = (P × R × T) / 100; CI Amount = P(1 + R/100)^T.", "Profit% = (Profit / CP) × 100; Discount% = (Discount / MP) × 100."),
                    listOf("म.स. × ल.स. = दो संख्याओं का गुणनफल। प्रथम n प्राकृत संख्याओं का योग = n(n+1)/2।", "साधारण ब्याज = (P×R×T)/100; चक्रवृद्धि मिश्रधन = P(1+R/100)^T।", "लाभ% = (लाभ/क्रय मूल्य)×100; छूट% = (छूट/अंकित मूल्य)×100।"),
                    "Q: Simple Interest on ₹2000 at 5% for 2 years? Ans: (2000×5×2)/100 = ₹200.",
                    "प्र.: ₹2000 पर 5% की दर से 2 वर्ष का साधारण ब्याज? उत्तर: ₹200।"
                ),
                ch(
                    2, "Algebraic Identities & Mensuration", "बीजगणितीय सर्वसमिकाएँ और क्षेत्रमिति",
                    listOf("(a+b)² = a²+2ab+b² | (a−b)² = a²−2ab+b² | a²−b² = (a+b)(a−b).", "Cylinder: Volume = πr²h, CSA = 2πrh. Cuboid: Volume = lbh, TSA = 2(lb+bh+hl).", "Sum of interior angles of an n-gon = (n−2) × 180°."),
                    listOf("(a+b)² = a²+2ab+b² | (a−b)² = a²−2ab+b² | a²−b² = (a+b)(a−b)।", "बेलन आयतन = πr²h; घनाभ आयतन = lbh, संपूर्ण पृष्ठ = 2(lb+bh+hl)।", "n-भुजा बहुभुज के अंतःकोणों का योग = (n−2)×180°।"),
                    "Q: Sum of interior angles of a pentagon (n=5)? Ans: (5−2)×180° = 540°.",
                    "प्र.: पंचभुज (n=5) के अंतःकोणों का योग? उत्तर: 540°।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_6_8_lang",
            classRange = "CBSE 6–8",
            subjectTag = "Class 6–8 • Hindi & English",
            titleEn = "CBSE Class 6–8 Hindi & English Grammar Base",
            titleHi = "CBSE कक्षा 6–8 हिंदी व अंग्रेज़ी व्याकरण आधार",
            descEn = "Parts of speech, tenses, voice, संधि, समास, उपसर्ग-प्रत्यय, विलोम व पर्यायवाची।",
            descHi = "संज्ञा, सर्वनाम, संधि, समास, उपसर्ग-प्रत्यय, काल, वाच्य व मुहावरे।",
            officialNote = "NCERT Vasant / Honeycomb / Grammar Foundation",
            chapters = listOf(
                ch(
                    1, "Hindi Vyakaran Essentials (संधि व समास)", "हिंदी व्याकरण सार (संधि, समास, उपसर्ग)",
                    listOf("संधि 3 प्रकार: स्वर (दीर्घ, गुण, वृद्धि, यण, अयादि), व्यंजन, विसर्ग।", "समास 6 प्रकार: अव्ययीभाव, तत्पुरुष, कर्मधारय, द्विगु, द्वंद्व, बहुव्रीहि।", "उपसर्ग शब्द के आरंभ में लगते हैं; प्रत्यय शब्द के अंत में जुड़ते हैं।"),
                    listOf("संधि के तीन भेद: स्वर, व्यंजन, विसर्ग। उदाहरण: देव+इंद्र = देवेंद्र (गुण संधि)।", "समास के 6 मुख्य भेद: अव्ययीभाव, तत्पुरुष, कर्मधारय, द्विगु, द्वंद्व, बहुव्रीहि।", "उपसर्ग पहले जुड़ते हैं (अ+सत्य = असत्य); प्रत्यय अंत में (सुंदर+ता = सुंदरता)।"),
                    "Q: Which samas is 'चतुर्भुज' (Vishnu)? Ans: Bahuvrihi Samas (बहुव्रीहि समास).",
                    "प्र.: 'चतुर्भुज' (विष्णु के अर्थ में) कौन-सा समास है? उत्तर: बहुव्रीहि समास।"
                ),
                ch(
                    2, "English Tenses, Active/Passive & Prepositions", "अंग्रेज़ी काल, वाच्य व पूर्वसर्ग",
                    listOf("Present Perfect: has/have + V3; Past Perfect: had + V3 (earlier of two past actions).", "Passive Voice always uses 'be' form + Past Participle (V3).", "Since = exact starting point (since 2020); For = duration (for 3 years)."),
                    listOf("Present Perfect: has/have + V3; Past Perfect: had + V3।", "Passive Voice में सदैव सहायक क्रिया 'be' + V3 प्रयुक्त होती है।", "Since = निश्चित समय बिंदु; For = समयावधि के लिए प्रयुक्त।"),
                    "Q: Passive of 'She writes a letter'? Ans: 'A letter is written by her.'",
                    "प्र.: 'She writes a letter' का Passive? उत्तर: 'A letter is written by her.'"
                )
            )
        ),

        // ==================== CBSE 9–10 ====================
        CbseBookSpec(
            id = "cbse_9_science",
            classRange = "CBSE 9–10",
            subjectTag = "Class 9 • Science",
            titleEn = "CBSE Class 9 Science — Complete Textbook Notes",
            titleHi = "CBSE कक्षा 9 विज्ञान — संपूर्ण पाठ्यपुस्तक नोट्स",
            descEn = "Atoms, molecules, laws of motion, gravitation, work/energy, cell organelles & tissues.",
            descHi = "परमाणु-अणु, गति के नियम, गुरुत्वाकर्षण, कार्य-ऊर्जा, कोशिका व ऊतक।",
            officialNote = "NCERT Class 9 Science",
            chapters = listOf(
                ch(
                    1, "Matter, Atoms & Structure of Atom", "पदार्थ, परमाणु व परमाणु संरचना",
                    listOf("Law of Conservation of Mass (Lavoisier); Constant Proportions (Proust).", "Avogadro number = 6.022 × 10²³ particles/mol. Electron (J.J. Thomson), Proton (Goldstein/Rutherford), Neutron (Chadwick).", "Isotopes: same atomic number Z, different mass A. Isobars: same mass A, different Z."),
                    listOf("द्रव्यमान संरक्षण का नियम (लेवोज़ियर); स्थिर अनुपात (प्राउस्ट)।", "एवोगैड्रो संख्या = 6.022 × 10²³। इलेक्ट्रॉन (थॉमसन), प्रोटॉन (रदरफोर्ड), न्यूट्रॉन (चैडविक)।", "समस्थानिक: समान परमाणु क्रमांक Z; समभारिक: समान द्रव्यमान संख्या A।"),
                    "Q: Maximum electrons in shell number n? Ans: 2n² (K=2, L=8, M=18).",
                    "प्र.: किसी कोश n में अधिकतम इलेक्ट्रॉन? उत्तर: 2n²।"
                ),
                ch(
                    2, "Motion, Force, Gravitation & Work/Energy", "गति, बल, गुरुत्वाकर्षण व कार्य-ऊर्जा",
                    listOf("3 Equations: v = u+at | s = ut+½at² | v²−u² = 2as.", "Newton's 2nd Law: F = ma (SI unit: Newton). Universal Gravitation: F = Gm₁m₂/r², g ≈ 9.8 m/s².", "KE = ½mv², PE = mgh, Power = Work/Time (SI: Watt). 1 kWh = 3.6 × 10⁶ J."),
                    listOf("गति के समीकरण: v = u+at | s = ut+½at² | v²−u² = 2as।", "न्यूटन का द्वितीय नियम: F = ma। गुरुत्वाकर्षण: F = Gm₁m₂/r², g ≈ 9.8 m/s²।", "गतिज ऊर्जा = ½mv², स्थितिज ऊर्जा = mgh, 1 kWh = 3.6 × 10⁶ जूल।"),
                    "Q: SI unit of Momentum? Ans: kg·m/s.",
                    "प्र.: संवेग का SI मात्रक क्या है? उत्तर: kg·m/s।"
                ),
                ch(
                    3, "Fundamental Unit of Life (Cell) & Tissues", "जीवन की मौलिक इकाई (कोशिका) व ऊतक",
                    listOf("Mitochondria = Powerhouse (ATP); Ribosomes = Protein factory; Lysosomes = Suicidal bags.", "Plant cell has rigid cellulose cell wall + large vacuole + chloroplasts.", "Xylem & Phloem are complex permanent tissues; Tendon connects muscle-to-bone, Ligament bone-to-bone."),
                    listOf("माइटोकॉन्ड्रिया = ऊर्जा गृह (ATP); राइबोसोम = प्रोटीन फैक्ट्री; लाइसोसोम = आत्महत्या की थैली।", "पादप कोशिका में सेलुलोज़ कोशिका भित्ति, बड़ी रिक्तिका व हरितलवक होते हैं।", "कंडरा (Tendon) मांसपेशी-हड्डी को जोड़ती है; स्नायु (Ligament) हड्डी-हड्डी को।"),
                    "Q: Which organelle contains its own DNA besides nucleus? Ans: Mitochondria & Plastids.",
                    "प्र.: केंद्रक के अलावा किन अंगकों का अपना DNA होता है? उत्तर: माइटोकॉन्ड्रिया व लवक।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_9_sst",
            classRange = "CBSE 9–10",
            subjectTag = "Class 9 • Social Science",
            titleEn = "CBSE Class 9 Social Science — World History, India Geo & Polity",
            titleHi = "CBSE कक्षा 9 सामाजिक विज्ञान — विश्व इतिहास, भूगोल, लोकतंत्र",
            descEn = "French Revolution, Nazism, India physical features, drainage, Constitution & democracy.",
            descHi = "फ्रांसीसी क्रांति, नाज़ीवाद, भारत का भौतिक स्वरूप, नदियाँ व लोकतंत्र।",
            officialNote = "NCERT Class 9 History, Geography, Civics & Economics",
            chapters = listOf(
                ch(
                    1, "French Revolution & Modern Europe", "फ्रांसीसी क्रांति व आधुनिक यूरोप",
                    listOf("1789: Storming of Bastille (14 July). Ideals: Liberty, Equality, Fraternity.", "Russian Revolution (1917): Bolsheviks led by Vladimir Lenin.", "Hitler became Chancellor of Germany in 1933; WWII: 1939–1945."),
                    listOf("1789: बैस्टिल का पतन (14 जुलाई)। आदर्श: स्वतंत्रता, समानता, बंधुत्व।", "रूसी क्रांति (1917): लेनिन के नेतृत्व में बोल्शेविक क्रांति।", "हिटलर 1933 में जर्मनी का चांसलर बना; द्वितीय विश्व युद्ध: 1939–1945।"),
                    "Q: When did the French Revolution begin? Ans: 14 July 1789.",
                    "प्र.: फ्रांसीसी क्रांति कब शुरू हुई? उत्तर: 14 जुलाई 1789।"
                ),
                ch(
                    2, "India: Physical Features, Drainage & Climate", "भारत: भौतिक स्वरूप, अपवाह व जलवायु",
                    listOf("Himalayan divisions: Himadri (Greater), Himachal (Lesser), Shiwaliks (Outer).", "Peninsular rivers: West-flowing Narmada & Tapi (estuaries); East-flowing Godavari, Krishna, Kaveri (deltas).", "Mawsynram (Meghalaya) receives highest average rainfall in the world."),
                    listOf("हिमालय: हिमाद्रि, हिमाचल व शिवालिक।", "पश्चिम की ओर बहने वाली: नर्मदा, तापी। पूर्व की ओर: गोदावरी, कृष्णा, कावेरी।", "मॉसिनराम (मेघालय) में विश्व की सर्वाधिक औसत वर्षा होती है।"),
                    "Q: Which river is called Dakshin Ganga? Ans: Godavari.",
                    "प्र.: 'दक्षिण गंगा' किस नदी को कहा जाता है? उत्तर: गोदावरी।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_9_math",
            classRange = "CBSE 9–10",
            subjectTag = "Class 9 • Mathematics",
            titleEn = "CBSE Class 9 Mathematics — Theorem & Formula Guide",
            titleHi = "CBSE कक्षा 9 गणित — प्रमेय और सूत्र मार्गदर्शिका",
            descEn = "Polynomials, Euclid geometry, circles, Heron's formula, cones/spheres & statistics.",
            descHi = "बहुपद, यूक्लिड ज्यामिति, वृत्त, हीरोन सूत्र, शंकु-गोला व सांख्यिकी।",
            officialNote = "NCERT Class 9 Mathematics",
            chapters = listOf(
                ch(
                    1, "Heron's Formula, Surface Areas & Volumes", "हीरोन सूत्र, पृष्ठीय क्षेत्रफल व आयतन",
                    listOf("Heron's Area = √[s(s−a)(s−b)(s−c)] where s = (a+b+c)/2.", "Cone: Volume = ⅓πr²h, CSA = πrl (l = √(r²+h²)).", "Sphere: Volume = 4/3 πr³, Surface Area = 4πr². Hemisphere TSA = 3πr²."),
                    listOf("हीरोन क्षेत्रफल = √[s(s−a)(s−b)(s−c)], जहाँ s = (a+b+c)/2।", "शंकु आयतन = ⅓πr²h, वक्र पृष्ठ = πrl।", "गोला आयतन = 4/3 πr³, क्षेत्रफल = 4πr²। अर्द्धगोला संपूर्ण पृष्ठ = 3πr²।"),
                    "Q: Volume of sphere of radius 3 cm? Ans: 4/3 × π × 27 = 36π cm³.",
                    "प्र.: 3 सेमी त्रिज्या वाले गोले का आयतन? उत्तर: 36π सेमी³।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_10_science",
            classRange = "CBSE 9–10",
            subjectTag = "Class 10 • Science (Board High-Yield)",
            titleEn = "CBSE Class 10 Science — Complete Board Book",
            titleHi = "CBSE कक्षा 10 विज्ञान — संपूर्ण बोर्ड पुस्तक",
            descEn = "Reactions, pH, metals, carbon compounds, life processes, genetics, optics & electricity.",
            descHi = "रासायनिक अभिक्रियाएँ, pH, धातु, कार्बन, जैव प्रक्रम, आनुवंशिकता, प्रकाश व विद्युत।",
            officialNote = "NCERT Class 10 Science",
            chapters = listOf(
                ch(
                    1, "Chemical Reactions, Acids/Bases, Metals & Carbon", "रासायनिक अभिक्रियाएँ, अम्ल-क्षार, धातु व कार्बन",
                    listOf("pH < 7 acidic, pH = 7 neutral, pH > 7 basic. Blood pH ≈ 7.4; acid rain < 5.6.", "Baking soda: NaHCO3; Washing soda: Na2CO3·10H2O; Plaster of Paris: CaSO4·½H2O.", "Carbon shows catenation & tetravalency; Alkane CnH2n+2, Alkene CnH2n, Alkyne CnH2n−2."),
                    listOf("pH < 7 अम्लीय, = 7 उदासीन, > 7 क्षारीय। रक्त का pH ≈ 7.4; अम्ल वर्षा < 5.6।", "बेकिंग सोडा: NaHCO3; धावन सोडा: Na2CO3·10H2O; प्लास्टर ऑफ पेरिस: CaSO4·½H2O।", "कार्बन में शृंखलन व चतुःसंयोजकता; एल्केन CnH2n+2, एल्कीन CnH2n, एल्काइन CnH2n−2।"),
                    "Q: Which metal is liquid at room temperature? Ans: Mercury (Hg); Non-metal: Bromine (Br).",
                    "प्र.: कमरे के तापमान पर द्रव धातु? उत्तर: पारा (Hg); अधातु: ब्रोमीन (Br)।"
                ),
                ch(
                    2, "Life Processes, Heredity & Human Eye", "जैव प्रक्रम, आनुवंशिकता व मानव नेत्र",
                    listOf("Human heart has 4 chambers; Nephron is structural/functional unit of kidney.", "Mendel monohybrid ratio = 3:1 (phenotype), 1:2:1 (genotype). Sex determined by father's chromosome (X/Y).", "Myopia corrected by Concave lens; Hypermetropia by Convex lens; Presbyopia by Bifocal."),
                    listOf("मानव हृदय में 4 कक्ष हैं; वृक्काणु (नेफ्रॉन) वृक्क की इकाई है।", "मेंडल एकसंकर लक्षण अनुपात = 3:1; जीन अनुपात = 1:2:1।", "निकट दृष्टिदोष (Myopia): अवतल लेंस; दूर दृष्टिदोष: उत्तल लेंस।"),
                    "Q: Mirror Formula & Lens Formula? Ans: Mirror: 1/v + 1/u = 1/f | Lens: 1/v − 1/u = 1/f.",
                    "प्र.: दर्पण व लेंस सूत्र? उत्तर: दर्पण 1/v+1/u=1/f | लेंस 1/v−1/u=1/f।"
                ),
                ch(
                    3, "Electricity & Magnetic Effects of Current", "विद्युत और विद्युत धारा का चुंबकीय प्रभाव",
                    listOf("Ohm's Law: V = IR. Series: R = R1+R2; Parallel: 1/R = 1/R1+1/R2.", "Power P = VI = I²R = V²/R. Heat H = I²Rt (Joule's heating law).", "Domestic India supply: 220V AC at 50 Hz; Earth wire = green insulation."),
                    listOf("ओम का नियम: V = IR। श्रेणीक्रम: R1+R2; समांतरक्रम: 1/R = 1/R1+1/R2।", "शक्ति P = VI = I²R = V²/R। ऊष्मा H = I²Rt।", "भारत में घरेलू सप्लाई: 220V AC, 50 Hz।"),
                    "Q: SI unit of Electric Power & Charge? Ans: Power = Watt (W); Charge = Coulomb (C).",
                    "प्र.: विद्युत शक्ति व आवेश के SI मात्रक? उत्तर: शक्ति = वाट; आवेश = कूलॉम।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_10_sst",
            classRange = "CBSE 9–10",
            subjectTag = "Class 10 • Social Science (Board High-Yield)",
            titleEn = "CBSE Class 10 Social Science — Complete Board Book",
            titleHi = "CBSE कक्षा 10 सामाजिक विज्ञान — संपूर्ण बोर्ड पुस्तक",
            descEn = "Nationalism in Europe & India, soils/agriculture, power sharing, federalism & GDP/money.",
            descHi = "यूरोप व भारत में राष्ट्रवाद, मृदा-कृषि, सत्ता साझेदारी, संघवाद व अर्थव्यवस्था।",
            officialNote = "NCERT Class 10 History, Geography, Political Science, Economics",
            chapters = listOf(
                ch(
                    1, "Nationalism in India & Europe", "भारत और यूरोप में राष्ट्रवाद",
                    listOf("Unification of Italy (Mazzini, Garibaldi, Cavour) & Germany (Bismarck, 1871).", "Jallianwala Bagh Massacre: 13 April 1919. Gandhi-Irwin Pact: March 1931.", "Poona Pact (1932) between Gandhi & Dr. B.R. Ambedkar regarding depressed classes seats."),
                    listOf("जर्मनी का एकीकरण बिस्मार्क (1871); इटली का मेज़िनी, गैरीबाल्डी व कावूर द्वारा।", "जलियाँवाला बाग हत्याकांड: 13 अप्रैल 1919। गांधी-इरविन समझौता: मार्च 1931।", "पूना पैक्ट (1932): महात्मा गांधी और डॉ. भीमराव अंबेडकर के बीच।"),
                    "Q: When was the Lahore Congress 'Purna Swaraj' resolution passed? Ans: December 1929 (Nehru).",
                    "प्र.: 'पूर्ण स्वराज' का प्रस्ताव किस अधिवेशन में पारित हुआ? उत्तर: लाहौर अधिवेशन (दिसंबर 1929)।"
                ),
                ch(
                    2, "Federalism, Sectors of Economy & RBI", "संघवाद, अर्थव्यवस्था के क्षेत्र व RBI",
                    listOf("Three lists: Union (Defence/Currency), State (Police/Agri), Concurrent (Education/Forests).", "Economy sectors: Primary (agri/mining), Secondary (manufacturing), Tertiary (services).", "Reserve Bank of India (RBI) issues currency notes (except ₹1 note/coins) and supervises banks."),
                    listOf("तीन सूचियाँ: संघ सूची (रक्षा, मुद्रा), राज्य सूची (पुलिस, कृषि), समवर्ती सूची (शिक्षा, वन)।", "क्षेत्र: प्राथमिक (कृषि), द्वितीयक (उद्योग), तृतीयक (सेवाएँ)।", "भारतीय रिज़र्व बैंक (RBI) मुद्रा जारी करता है (₹1 को छोड़कर) और बैंकों का नियमन करता है।"),
                    "Q: Which sector contributes the largest share to India's GDP? Ans: Tertiary (Service) sector.",
                    "प्र.: भारत की GDP में सर्वाधिक योगदान किस क्षेत्र का है? उत्तर: तृतीयक (सेवा) क्षेत्र।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_10_math",
            classRange = "CBSE 9–10",
            subjectTag = "Class 10 • Mathematics (Board High-Yield)",
            titleEn = "CBSE Class 10 Mathematics — Formula & Proof Book",
            titleHi = "CBSE कक्षा 10 गणित — सूत्र एवं प्रमेय पुस्तक",
            descEn = "Quadratics, AP, triangles, coordinate geometry, trigonometry, circles & statistics.",
            descHi = "द्विघात समीकरण, समांतर श्रेढ़ी, निर्देशांक ज्यामिति, त्रिकोणमिति व सांख्यिकी।",
            officialNote = "NCERT Class 10 Mathematics",
            chapters = listOf(
                ch(
                    1, "Quadratic Equations, AP & Coordinate Geometry", "द्विघात समीकरण, AP व निर्देशांक ज्यामिति",
                    listOf("Quadratic formula: x = (−b ± √D)/2a where D = b²−4ac. (D>0 two distinct, D=0 equal, D<0 no real roots).", "AP nth term: an = a + (n−1)d; Sum Sn = n/2[2a + (n−1)d].", "Distance = √[(x2−x1)² + (y2−y1)²]; Midpoint = ((x1+x2)/2, (y1+y2)/2)."),
                    listOf("द्विघात सूत्र: x = (−b±√D)/2a, D = b²−4ac।", "AP: an = a+(n−1)d; Sn = n/2[2a+(n−1)d]।", "दूरी सूत्र = √[(x2−x1)²+(y2−y1)²]।"),
                    "Q: Sum of first 20 natural numbers? Ans: 20 × 21 / 2 = 210.",
                    "प्र.: प्रथम 20 प्राकृत संख्याओं का योग? उत्तर: 210।"
                ),
                ch(
                    2, "Trigonometry & Statistics", "त्रिकोणमिति और सांख्यिकी",
                    listOf("Identities: sin²θ+cos²θ=1 | 1+tan²θ=sec²θ | 1+cot²θ=cosec²θ.", "sin 30°=½, sin 45°=1/√2, sin 60°=√3/2, tan 45°=1.", "Empirical relation: Mode = 3 Median − 2 Mean."),
                    listOf("सर्वसमिकाएँ: sin²θ+cos²θ=1 | 1+tan²θ=sec²θ | 1+cot²θ=cosec²θ।", "sin 30°=½, sin 45°=1/√2, sin 60°=√3/2, tan 45°=1।", "संबंध: बहुलक = 3 माध्यिका − 2 माध्य।"),
                    "Q: Value of sin²30° + cos²30°? Ans: 1.",
                    "प्र.: sin²30° + cos²30° का मान? उत्तर: 1।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_10_english",
            classRange = "CBSE 9–10",
            subjectTag = "Class 10 • English",
            titleEn = "CBSE Class 10 English — Grammar, Writing & Literature",
            titleHi = "CBSE कक्षा 10 अंग्रेज़ी — व्याकरण, लेखन व साहित्य",
            descEn = "First Flight prose/poetry themes, reported speech, modals, determiners & formal letters.",
            descHi = "मुख्य पाठ सारांश, Reported Speech, Modals व औपचारिक पत्र प्रारूप।",
            officialNote = "NCERT First Flight & Footprints Without Feet",
            chapters = listOf(
                ch(
                    1, "Reported Speech, Modals & Formal Letter Format", "अप्रत्यक्ष कथन, मॉडल्स व औपचारिक पत्र",
                    listOf("Present simple shifts to Past simple in indirect speech when reporting verb is in past.", "Subject-Verb agreement: Neither/Either take singular verb; 'A number of' takes plural verb.", "Formal letter order: Sender Address → Date → Receiver Address → Subject → Salutation → Body → Complimentary Close."),
                    listOf("जब Reporting Verb भूतकाल में हो तो Present Simple, Past Simple में बदलता है।", "Neither/Either के साथ एकवचन क्रिया; 'A number of' के साथ बहुवचन।", "औपचारिक पत्र क्रम: प्रेषक पता → दिनांक → प्राप्तकर्ता पता → विषय → अभिवादन → मुख्य भाग → समापन।"),
                    "Q: Convert: He said, 'I am studying.' Ans: He said that he was studying.",
                    "प्र.: Indirect Speech: He said, 'I am studying.' उत्तर: He said that he was studying."
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_10_hindi",
            classRange = "CBSE 9–10",
            subjectTag = "Class 10 • Hindi",
            titleEn = "CBSE Class 10 Hindi — क्षितिज, कृतिका व व्याकरण सार",
            titleHi = "CBSE कक्षा 10 हिंदी — संपूर्ण बोर्ड व्याकरण व साहित्य",
            descEn = "रचना के आधार पर वाक्य, वाच्य, पद परिचय, अलंकार व प्रमुख कवि-लेखक परिचय।",
            descHi = "सूरदास, तुलसीदास, जयशंकर प्रसाद, निराला व संपूर्ण व्याकरण बिंदु।",
            officialNote = "NCERT क्षितिज भाग-2, कृतिका भाग-2",
            chapters = listOf(
                ch(
                    1, "वाक्य भेद, वाच्य व अलंकार सार", "वाक्य भेद, वाच्य और अलंकार सार",
                    listOf("रचना के आधार पर वाक्य: सरल, संयुक्त (और/किंतु/परंतु), मिश्र (कि/जो/जब)।", "वाच्य 3 प्रकार: कर्तृवाच्य (कर्ता प्रधान), कर्मवाच्य (कर्म प्रधान), भाववाच्य (क्रिया/भाव प्रधान)।", "अलंकार: अनुप्रास (वर्ण आवृत्ति), यमक (शब्द आवृत्ति भिन्न अर्थ), उपमा, रूपक, उत्प्रेक्षा।"),
                    listOf("रचना के आधार पर वाक्य के तीन भेद: सरल, संयुक्त और मिश्र।", "वाच्य: कर्तृवाच्य, कर्मवाच्य और भाववाच्य।", "प्रमुख अलंकार: अनुप्रास, यमक, श्लेष, उपमा, रूपक, उत्प्रेक्षा, अतिशयोक्ति।"),
                    "Q: 'रामचरितमानस' किसकी रचना है? Ans: गोस्वामी तुलसीदास (अवधी भाषा)।",
                    "प्र.: 'रामचरितमानस' किसकी रचना है? उत्तर: गोस्वामी तुलसीदास (अवधी)।"
                )
            )
        ),

        // ==================== CBSE 11–12 ====================
        CbseBookSpec(
            id = "cbse_11_12_physics",
            classRange = "CBSE 11–12",
            subjectTag = "Class 11–12 • Physics",
            titleEn = "CBSE Class 11–12 Physics — Complete Formula & Concept Book",
            titleHi = "CBSE कक्षा 11–12 भौतिक विज्ञान — संपूर्ण सूत्र पुस्तक",
            descEn = "Mechanics, Thermodynamics, Electrostatics, Current, Optics, Dual Nature & Nuclei.",
            descHi = "यांत्रिकी, ऊष्मागतिकी, स्थिरवैद्युत, प्रकाशिकी, आधुनिक भौतिकी व नाभिक।",
            officialNote = "NCERT Class 11 & 12 Physics (Part I & II)",
            chapters = listOf(
                ch(
                    1, "Kinematics, Laws of Motion & Thermodynamics", "गतिकी, गति के नियम और ऊष्मागतिकी",
                    listOf("Projectile: Range R = u²sin2θ/g (max at 45°), Time of flight T = 2usinθ/g.", "Escape velocity from Earth ve = √(2gR) ≈ 11.2 km/s; Orbital velocity vo = √(gR) ≈ 7.9 km/s.", "First Law of Thermodynamics: ΔQ = ΔU + ΔW; Carnot efficiency η = 1 − T2/T1."),
                    listOf("प्रक्षेप्य परास R = u²sin2θ/g (45° पर अधिकतम); उड्डयन काल T = 2usinθ/g।", "पलायन वेग ve ≈ 11.2 km/s; कक्षीय वेग vo ≈ 7.9 km/s।", "ऊष्मागतिकी का प्रथम नियम: ΔQ = ΔU + ΔW; कार्नोट दक्षता η = 1 − T2/T1।"),
                    "Q: Ratio of escape velocity to orbital velocity near Earth? Ans: √2 : 1.",
                    "प्र.: पलायन वेग व कक्षीय वेग का अनुपात? उत्तर: √2 : 1।"
                ),
                ch(
                    2, "Electrostatics, Magnetism & Optics", "स्थिरवैद्युतिकी, चुंबकत्व व प्रकाशिकी",
                    listOf("Coulomb Law: F = k q1q2/r² (k = 9×10⁹). Gauss Law: Φ = q/ε₀.", "Snell's Law: n = sin i / sin r. Total internal reflection explains optical fibers & mirage.", "Einstein Photoelectric Equation: Kmax = hν − φ₀; De Broglie wavelength λ = h/p."),
                    listOf("कूलॉम नियम: F = k q1q2/r²। गाउस नियम: Φ = q/ε₀।", "स्नेल नियम: n = sin i / sin r। पूर्ण आंतरिक परावर्तन: ऑप्टिकल फाइबर व मृगमरीचिका।", "आइंस्टीन समीकरण: Kmax = hν − φ₀; डी-ब्रॉग्ली λ = h/p।"),
                    "Q: SI unit of Magnetic Flux & Magnetic Field? Ans: Flux = Weber (Wb); Field = Tesla (T).",
                    "प्र.: चुंबकीय फ्लक्स व क्षेत्र के मात्रक? उत्तर: वेबर (Wb) और टेस्ला (T)।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_11_12_chemistry",
            classRange = "CBSE 11–12",
            subjectTag = "Class 11–12 • Chemistry",
            titleEn = "CBSE Class 11–12 Chemistry — Physical, Organic & Inorganic",
            titleHi = "CBSE कक्षा 11–12 रसायन विज्ञान — संपूर्ण नोट्स",
            descEn = "Mole concept, atomic models, bonding, thermodynamics, solutions, kinetics & biomolecules.",
            descHi = "मोल अवधारणा, परमाणु मॉडल, रासायनिक बंधन, विलयन, गतिज विज्ञान व जैव-अणु।",
            officialNote = "NCERT Class 11 & 12 Chemistry (Part I & II)",
            chapters = listOf(
                ch(
                    1, "Physical Chemistry: Solutions, Electrochemistry & Kinetics", "भौतिक रसायन: विलयन, विद्युत रसायन व बलगतिकी",
                    listOf("Ideal gas: PV = nRT (R = 8.314 J/mol·K). Molarity M = moles / Litre of solution.", "Raoult's Law: P = P°X. Colligative properties depend only on number of solute particles.", "Half-life of 1st-order reaction: t½ = 0.693 / k (independent of initial concentration)."),
                    listOf("आदर्श गैस समीकरण: PV = nRT। मोलरता = मोल / विलयन का आयतन (लीटर)।", "अणुसंख्यक गुणधर्म केवल विलेय कणों की संख्या पर निर्भर करते हैं।", "प्रथम कोटि अभिक्रिया का अर्द्धायुकाल: t½ = 0.693 / k।"),
                    "Q: Which gas is evolved at cathode in electrolysis of water? Ans: Hydrogen (H2).",
                    "प्र.: जल के विद्युत अपघटन में कैथोड पर कौन-सी गैस निकलती है? उत्तर: हाइड्रोजन (H2)।"
                ),
                ch(
                    2, "Organic & Biomolecules Essentials", "कार्बनिक रसायन व जैव-अणु सार",
                    listOf("Functional groups: Alcohol (−OH), Aldehyde (−CHO), Ketone (>C=O), Carboxylic (−COOH).", "DNA bases: A–T (2 H-bonds), G–C (3 H-bonds). RNA has Uracil (U) instead of Thymine (T).", "Fat-soluble vitamins: A, D, E, K. Water-soluble vitamins: B-complex, C."),
                    listOf("क्रियात्मक समूह: एल्कोहल (−OH), एल्डिहाइड (−CHO), कीटोन (>C=O), कार्बोक्सिलिक (−COOH)।", "DNA क्षार युग्म: A=T, G≡C। RNA में थाइमिन के स्थान पर युरेसिल होता है।", "वसा-घुलनशील विटामिन: A, D, E, K। जल-घुलनशील: B और C।"),
                    "Q: Which vitamin prevents scurvy & aids iron absorption? Ans: Vitamin C (Ascorbic acid).",
                    "प्र.: स्कर्वी रोकने वाला विटामिन? उत्तर: विटामिन C (एस्कॉर्बिक अम्ल)।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_11_12_biology",
            classRange = "CBSE 11–12",
            subjectTag = "Class 11–12 • Biology",
            titleEn = "CBSE Class 11–12 Biology — NCERT Line-by-Line Notes",
            titleHi = "CBSE कक्षा 11–12 जीव विज्ञान — NCERT सार संग्रह",
            descEn = "Cell cycle, photosynthesis, human systems, genetics, biotech (PCR/CRISPR) & ecology.",
            descHi = "कोशिका चक्र, मानव तंत्र, आनुवंशिकी, जैव-प्रौद्योगिकी व पारिस्थितिकी।",
            officialNote = "NCERT Class 11 & 12 Biology",
            chapters = listOf(
                ch(
                    1, "Genetics, DNA & Biotechnology", "आनुवंशिकी, DNA और जैव-प्रौद्योगिकी",
                    listOf("Central Dogma: DNA → (Transcription) → mRNA → (Translation) → Protein.", "Restriction enzymes ('molecular scissors') cut DNA at palindromic sites; PCR amplifies DNA.", "Human genome has ~3.16 billion base pairs; 46 chromosomes (23 pairs)."),
                    listOf("सेंट्रल डोग्मा: DNA → mRNA → प्रोटीन।", "प्रतिबंधन एंजाइम ('आणविक कैंची') DNA काटते हैं; PCR द्वारा DNA की प्रतियाँ बनती हैं।", "मानव में 46 गुणसूत्र (23 जोड़े) होते हैं।"),
                    "Q: Who discovered the double helix structure of DNA? Ans: James Watson & Francis Crick (1953).",
                    "प्र.: DNA की द्विकुंडलिनी संरचना किसने दी? उत्तर: वॉटसन एवं क्रिक (1953)।"
                ),
                ch(
                    2, "Ecology, Biodiversity & Energy Pyramid", "पारिस्थितिकी, जैव-विविधता व ऊर्जा पिरामिड",
                    listOf("Lindeman 10% Law: Only ~10% energy transfers to next trophic level; Energy pyramid is ALWAYS upright.", "India is one of 17 megadiverse countries; 4 biodiversity hotspots (Himalaya, Indo-Burma, Sundaland, Western Ghats).", "Project Tiger launched in 1973; Montreal Protocol (1987) protects ozone layer."),
                    listOf("लिंडमैन का 10% नियम: केवल 10% ऊर्जा अगले पोषण स्तर में जाती है; ऊर्जा पिरामिड सदैव सीधा होता है।", "भारत में 4 जैव-विविधता हॉटस्पॉट हैं।", "प्रोजेक्ट टाइगर (1973); मॉन्ट्रियल प्रोटोकॉल (1987) ओजोन परत संरक्षण हेतु।"),
                    "Q: Which ecological pyramid can NEVER be inverted? Ans: Pyramid of Energy.",
                    "प्र.: कौन-सा पारिस्थितिक पिरामिड कभी उल्टा नहीं होता? उत्तर: ऊर्जा का पिरामिड।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_11_12_math",
            classRange = "CBSE 11–12",
            subjectTag = "Class 11–12 • Mathematics",
            titleEn = "CBSE Class 11–12 Mathematics — Calculus, Vectors & Algebra",
            titleHi = "CBSE कक्षा 11–12 गणित — कलन, सदिश व बीजगणित सूत्र",
            descEn = "Sets, matrices, determinants, derivatives, integrals, differential equations & probability.",
            descHi = "समुच्चय, आव्यूह, सारणिक, अवकलन, समाकलन व प्रायिकता।",
            officialNote = "NCERT Class 11 & 12 Mathematics",
            chapters = listOf(
                ch(
                    1, "Derivatives & Integration Key Formulas", "अवकलन और समाकलन प्रमुख सूत्र",
                    listOf("d/dx(x^n) = nx^(n−1) | d/dx(e^x) = e^x | d/dx(ln x) = 1/x | d/dx(sin x) = cos x.", "∫ x^n dx = x^(n+1)/(n+1) + C (n≠−1) | ∫ 1/x dx = ln|x| + C.", "Bayes Theorem & Conditional Probability: P(A|B) = P(A∩B) / P(B)."),
                    listOf("d/dx(x^n)=nx^(n−1), d/dx(sin x)=cos x, d/dx(cos x)=−sin x।", "∫ x^n dx = x^(n+1)/(n+1) + C (n≠−1)।", "सशर्त प्रायिकता: P(A|B) = P(A∩B) / P(B)।"),
                    "Q: Number of subsets of a set with n elements? Ans: 2^n.",
                    "प्र.: n अवयवों वाले समुच्चय के कुल उपसमुच्चय? उत्तर: 2^n।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_11_12_polity",
            classRange = "CBSE 11–12",
            subjectTag = "Class 11–12 • Political Science",
            titleEn = "CBSE Class 11–12 Indian Constitution & Politics in India",
            titleHi = "CBSE कक्षा 11–12 भारतीय संविधान व राजनीति विज्ञान",
            descEn = "Constitution at Work, Fundamental Rights, Election Commission, Parliament & World Politics.",
            descHi = "संविधान: सिद्धांत व व्यवहार, मौलिक अधिकार, निर्वाचन आयोग व स्वतंत्र भारत में राजनीति।",
            officialNote = "NCERT Class 11 Indian Constitution at Work & Class 12 Politics in India",
            chapters = listOf(
                ch(
                    1, "Constituent Assembly, Rights & DPSP", "संविधान सभा, मौलिक अधिकार व नीति-निर्देशक तत्व",
                    listOf("Adopted: 26 Nov 1949; Enforced: 26 Jan 1950. 2 yrs 11 mos 18 days to draft.", "6 Fundamental Rights (Part III, Art. 12–35); DPSP (Part IV, Art. 36–51, Ireland); Fundamental Duties (Art. 51A, 42nd Amend., USSR).", "Election Commission of India (Art. 324) conducts Parliament, State Assembly, President & VP elections."),
                    listOf("अंगीकृत: 26 नवंबर 1949; लागू: 26 जनवरी 1950। समय: 2 वर्ष 11 माह 18 दिन।", "6 मौलिक अधिकार (भाग 3); DPSP (भाग 4, आयरलैंड); मौलिक कर्तव्य (अनु. 51A, 42वाँ संशोधन)।", "भारत निर्वाचन आयोग (अनु. 324) स्वतंत्र संवैधानिक निकाय है।"),
                    "Q: Which article was called the 'Heart and Soul' of the Constitution by Dr. Ambedkar? Ans: Article 32.",
                    "प्र.: डॉ. अंबेडकर ने किस अनुच्छेद को 'संविधान की आत्मा' कहा? उत्तर: अनुच्छेद 32।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_11_12_history",
            classRange = "CBSE 11–12",
            subjectTag = "Class 11–12 • History",
            titleEn = "CBSE Class 11–12 Themes in Indian History (Ancient–Modern)",
            titleHi = "CBSE कक्षा 11–12 भारतीय इतिहास के विषय (भाग 1–3)",
            descEn = "Harappan bricks, Mauryan edicts, Vijayanagara, Mughals, 1857 & Mahatma Gandhi's movements.",
            descHi = "हड़प्पा, मौर्य, विजयनगर, मुगल, 1857 की क्रांति व महात्मा गांधी का युग।",
            officialNote = "NCERT Class 12 Themes in Indian History I, II & III",
            chapters = listOf(
                ch(
                    1, "Vijayanagara, Bhakti-Sufi & Framing the Constitution", "विजयनगर, भक्ति-सूफी व संविधान निर्माण",
                    listOf("Vijayanagara Empire founded 1336 by Harihara & Bukka; capital Hampi; Krishnadeva Raya wrote Amuktamalyada.", "Ain-i-Akbari compiled by Abul Fazl documenting Akbar's administration & land revenue.", "Permanent Settlement (1793, Bengal) introduced by Lord Cornwallis."),
                    listOf("विजयनगर साम्राज्य (1336): हरिहर एवं बुक्का; राजधानी हम्पी; कृष्णदेवराय।", "आइन-ए-अकबरी: अबुल फज़ल द्वारा रचित।", "स्थायी बंदोबस्त (1793): लॉर्ड कॉर्नवालिस।"),
                    "Q: Who built the Virupaksha & Vitthala temple complexes at Hampi? Ans: Vijayanagara rulers.",
                    "प्र.: हम्पी (विजयनगर) किस नदी के तट पर स्थित है? उत्तर: तुंगभद्रा नदी।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_11_12_geography",
            classRange = "CBSE 11–12",
            subjectTag = "Class 11–12 • Geography",
            titleEn = "CBSE Class 11–12 Geography — Physical & India Economy",
            titleHi = "CBSE कक्षा 11–12 भूगोल — भौतिक एवं भारत: लोग और अर्थव्यवस्था",
            descEn = "Plate tectonics, monsoon, soils, crops, minerals, transport corridors & human geography.",
            descHi = "प्लेट विवर्तनिकी, मानसून, मृदा, फसलें, खनिज, परिवहन व मानव भूगोल।",
            officialNote = "NCERT Class 11 Fundamentals of Physical Geography & Class 12 India People & Economy",
            chapters = listOf(
                ch(
                    1, "Plate Tectonics, Indian Soils & Minerals", "प्लेट विवर्तनिकी, मृदा व खनिज संसाधन",
                    listOf("Major soils: Alluvial (most fertile/largest), Black/Regur (cotton), Red, Laterite (tea/coffee).", "Golden Quadrilateral connects Delhi–Mumbai–Chennai–Kolkata.", "Jharia (Jharkhand) = coal; Digboi (Assam) = oldest oil refinery (1901); Khetri (Rajasthan) = copper."),
                    listOf("प्रमुख मृदा: जलोढ़ (सर्वाधिक उपजाऊ), काली/रेगुर (कपास), लाल, लैटेराइट (चाय/कॉफी)।", "स्वर्णिम चतुर्भुज: दिल्ली–मुंबई–चेन्नई–कोलकाता।", "खेतड़ी (राजस्थान) = ताँबा; डिगबोई (असम) = प्राचीनतम तेल शोधनशाला।"),
                    "Q: Which soil is ideal for growing cotton? Ans: Black (Regur) soil.",
                    "प्र.: कपास की खेती के लिए सर्वोत्तम मृदा? उत्तर: काली (रेगुर) मृदा।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_11_12_economics",
            classRange = "CBSE 11–12",
            subjectTag = "Class 11–12 • Economics",
            titleEn = "CBSE Class 11–12 Economics — Macro & Indian Economy",
            titleHi = "CBSE कक्षा 11–12 अर्थशास्त्र — समष्टि व भारतीय आर्थिक विकास",
            descEn = "GDP/GNP, money multiplier, monetary policy, 1991 LPG reforms, fiscal deficit & poverty.",
            descHi = "GDP/GNP, मौद्रिक नीति, 1991 आर्थिक सुधार (LPG), बजट व राजकोषीय घाटा।",
            officialNote = "NCERT Class 12 Macroeconomics & Indian Economic Development",
            chapters = listOf(
                ch(
                    1, "National Income, RBI Monetary Tools & 1991 Reforms", "राष्ट्रीय आय, मौद्रिक नीति व 1991 सुधार",
                    listOf("GNP = GDP + NFIA. NNP at Factor Cost = National Income. Money Multiplier = 1 / LRR.", "Quantitative RBI tools: Repo Rate, Reverse Repo, CRR, SLR, Bank Rate, Open Market Operations.", "1991 Reforms (P.V. Narasimha Rao & Dr. Manmohan Singh): Liberalisation, Privatisation, Globalisation (LPG)."),
                    listOf("GNP = GDP + विदेशों से प्राप्त शुद्ध कारक आय। मुद्रा गुणक = 1 / LRR।", "RBI उपकरण: रेपो रेट, रिवर्स रेपो, CRR, SLR, बैंक रेट।", "1991 सुधार (LPG): उदारीकरण, निजीकरण व वैश्वीकरण।"),
                    "Q: What is the difference between Total Expenditure and Total Receipts (excl. borrowings)? Ans: Fiscal Deficit.",
                    "प्र.: उधार छोड़कर कुल व्यय और कुल प्राप्तियों का अंतर? उत्तर: राजकोषीय घाटा।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_11_12_cs",
            classRange = "CBSE 11–12",
            subjectTag = "Class 11–12 • Computer Science / IP",
            titleEn = "CBSE Class 11–12 Computer Science — Python, SQL & Networks",
            titleHi = "CBSE कक्षा 11–12 कंप्यूटर विज्ञान — Python, SQL व नेटवर्क",
            descEn = "Python data types, stacks, SQL DDL/DML/JOINS, OSI/TCP-IP, topologies & cyber ethics.",
            descHi = "Python, स्टैक, SQL कमांड, नेटवर्किंग प्रोटोकॉल व साइबर सुरक्षा।",
            officialNote = "NCERT Class 11 & 12 Computer Science / Informatics Practices",
            chapters = listOf(
                ch(
                    1, "Python, Data Structures & SQL Essentials", "Python, डेटा संरचना और SQL सार",
                    listOf("Python immutable types: int, float, str, tuple; mutable: list, dict, set. Stack uses LIFO.", "SQL: DDL (CREATE, ALTER, DROP), DML (INSERT, UPDATE, DELETE), DQL (SELECT). WHERE filters rows; HAVING filters groups.", "Protocols: HTTP/HTTPS (80/443), FTP (21), SMTP (25), DNS (53)."),
                    listOf("Python अपरिवर्तनीय: int, tuple, str; परिवर्तनीय: list, dict, set। स्टैक = LIFO।", "SQL: DDL (CREATE/ALTER/DROP), DML (INSERT/UPDATE/DELETE)। HAVING समूह फ़िल्टर करता है।", "प्रोटोकॉल: HTTPS (443), FTP (21), SMTP (25), DNS (53)।"),
                    "Q: Which SQL clause removes duplicate rows? Ans: DISTINCT.",
                    "प्र.: SQL में डुप्लिकेट पंक्तियाँ हटाने का क्लॉज़? उत्तर: DISTINCT।"
                )
            )
        ),
        CbseBookSpec(
            id = "cbse_11_12_english_hindi",
            classRange = "CBSE 11–12",
            subjectTag = "Class 11–12 • English & Hindi Core",
            titleEn = "CBSE Class 11–12 English & Hindi Core — Writing & Lit",
            titleHi = "CBSE कक्षा 11–12 अंग्रेज़ी व हिंदी कोर — लेखन व साहित्य",
            descEn = "Notice, invitation, report, article, job application, अपठित गद्यांश, निबंध व पत्र लेखन।",
            descHi = "नोटिस, रिपोर्ट, निबंध, कार्यालयी पत्र व हिंदी साहित्य के प्रमुख कवि।",
            officialNote = "NCERT Flamingo, Vistas, आरोह, वितान",
            chapters = listOf(
                ch(
                    1, "Board Writing Formats (English & Hindi)", "बोर्ड लेखन प्रारूप (अंग्रेज़ी व हिंदी)",
                    listOf("Notice (~50 words, in box): Organization → NOTICE → Date → Heading → Content → Signatory.", "Report writing uses past tense & third person; Article uses headline + byline + 3–4 paragraphs.", "कार्यालयी पत्र / अर्द्ध-शासकीय पत्र में क्रमांक, दिनांक, विषय, संदर्भ व भवदीय स्पष्ट रखें।"),
                    listOf("नोटिस (~50 शब्द, बॉक्स में): संस्था नाम → NOTICE → दिनांक → शीर्षक → विवरण → हस्ताक्षर।", "रिपोर्ट भूतकाल व अन्य पुरुष में लिखी जाती है।", "कार्यालयी पत्र में क्रमांक, दिनांक, विषय, संदर्भ व हस्ताक्षर अनिवार्य।"),
                    "Q: What is the standard word limit for a CBSE Notice? Ans: 50 words.",
                    "प्र.: CBSE नोटिस (सूचना लेखन) की मानक शब्द सीमा? उत्तर: 50 शब्द।"
                )
            )
        )
    )

    val allBooks: List<StudyBook> by lazy {
        specs.map { spec ->
            StudyBook(
                id = spec.id,
                titleEn = spec.titleEn,
                titleHi = spec.titleHi,
                group = spec.classRange,
                chapterCount = spec.chapters.size,
                estimatedPages = (spec.chapters.size * 3) + 2,
                descriptionEn = spec.descEn,
                descriptionHi = spec.descHi,
                builder = { lang ->
                    buildString {
                        appendLine("CBSE / NCERT TEXTBOOK STUDY EDITION")
                        appendLine("${spec.subjectTag}  |  ${spec.officialNote}")
                        appendLine("Official PDF Portal: https://ncert.nic.in/textbook.php")
                        appendLine()
                        spec.chapters.forEach { chapter ->
                            val heading = when (lang) {
                                ContentLanguage.ENGLISH -> "CHAPTER ${chapter.number} — ${chapter.titleEn}"
                                ContentLanguage.HINDI -> "CHAPTER ${chapter.number} — ${chapter.titleHi}"
                                ContentLanguage.BOTH -> "CHAPTER ${chapter.number} — ${chapter.titleEn} / ${chapter.titleHi}"
                            }
                            appendLine(heading)
                            appendLine("-".repeat(60))
                            if (lang != ContentLanguage.HINDI) {
                                chapter.pointsEn.forEachIndexed { idx, pt ->
                                    appendLine("  ${idx + 1}. $pt")
                                }
                            }
                            if (lang != ContentLanguage.ENGLISH) {
                                if (lang == ContentLanguage.BOTH) appendLine("  --- हिंदी सार ---")
                                chapter.pointsHi.forEachIndexed { idx, pt ->
                                    appendLine("  ${idx + 1}. $pt")
                                }
                            }
                            appendLine()
                            if (lang != ContentLanguage.HINDI) appendLine("  ★ ${chapter.qaEn}")
                            if (lang != ContentLanguage.ENGLISH) appendLine("  ★ ${chapter.qaHi}")
                            appendLine()
                        }
                        appendLine("============================================================")
                        appendLine("Download verbatim chapter-wise official NCERT PDFs free at:")
                        officialPortals.forEach { portal ->
                            appendLine(" • ${portal.label}: ${portal.url}")
                        }
                    }
                }
            )
        }
    }
}
