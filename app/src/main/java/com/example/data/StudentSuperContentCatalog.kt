package com.example.data

enum class SuperContentCategory(val labelEn: String, val labelHi: String) {
    CBSE_PYQ_LAB("CBSE PYQs & Labs", "CBSE बोर्ड व प्रैक्टिकल"),
    RJ_BUDGET_SCHEMES("RJ Budget & Schemes", "राजस्थान बजट व योजनाएँ"),
    VMOU_VGU_VIVA("VMOU & VGU Viva", "VMOU / VGU वाइवा व लैब"),
    ONE_LINER_TABLES("One-Liners & Match", "वन-लाइनर व सुमेलन तालिका")
}

data class SuperStudyItem(
    val id: String,
    val category: SuperContentCategory,
    val badge: String,
    val titleEn: String,
    val titleHi: String,
    val bodyEn: String,
    val bodyHi: String,
    val examTip: String = ""
)

data class MatchPairRow(
    val id: String,
    val tableTitleEn: String,
    val tableTitleHi: String,
    val pairs: List<Pair<String, String>>
)

data class RecoveryStep(
    val minuteRange: String,
    val titleEn: String,
    val titleHi: String,
    val actionEn: String,
    val actionHi: String
)

object StudentSuperContentCatalog {

    val allItems: List<SuperStudyItem> = listOf(
        // ==================== CBSE PYQs & PRACTICAL LABS ====================
        SuperStudyItem(
            "sc_cbse_1", SuperContentCategory.CBSE_PYQ_LAB, "Class 10 • Physics Lab",
            "Ohm's Law Experiment & V–I Graph Slope", "ओम के नियम का प्रयोग व V–I ग्राफ ढाल",
            "Connect ammeter in series and voltmeter in parallel across nichrome wire. Keep temperature constant. Slope of V vs I graph gives Resistance R = ΔV / ΔI (Ohms). Always open key between readings to prevent heating.",
            "एमीटर को श्रेणीक्रम व वोल्टमीटर को समांतरक्रम में जोड़ें। ताप स्थिर रखें। V–I ग्राफ की ढाल प्रतिरोध R = ΔV/ΔI देती है।",
            "PYQ Favorite: 3 Marks numerical + graph"
        ),
        SuperStudyItem(
            "sc_cbse_2", SuperContentCategory.CBSE_PYQ_LAB, "Class 10 • Chemistry Lab",
            "pH Paper & Double Displacement Reactions", "pH परीक्षण व द्वि-विस्थापन अभिक्रियाएँ",
            "HCl (pH ~1–2, red), Acetic acid (pH ~3–4, orange), Pure Water (pH 7, green), NaHCO3 (pH ~8–9, blue), NaOH (pH ~13–14, violet). Na2SO4 + BaCl2 → BaSO4↓ (white precipitate) + 2NaCl.",
            "HCl (pH ~1–2, लाल), शुद्ध जल (7, हरा), NaOH (13–14, बैंगनी)। Na2SO4 + BaCl2 → BaSO4↓ (सफ़ेद अवक्षेप) + 2NaCl।",
            "Board Practical Viva Staple"
        ),
        SuperStudyItem(
            "sc_cbse_3", SuperContentCategory.CBSE_PYQ_LAB, "Class 10 • Biology Lab",
            "Stomata Slide & CO2 Necessity in Photosynthesis", "रंध्र स्लाइड व प्रकाश-संश्लेषण में CO2",
            "Temporary leaf peel mount stained with Safranin & mounted in Glycerine shows guard cells regulating stomatal pore. In Moll's half-leaf experiment, KOH absorbs CO2 proving CO2 is essential for starch formation (iodine test stays brown).",
            "सैफ़्रनिन अभिरंजक व ग्लिसरीन से पत्ती की झिल्ली में रंध्र व द्वार कोशिकाएँ दिखती हैं। KOH CO2 सोख लेता है, जिससे स्टार्च नहीं बनता।",
            "Board Diagram + Assertion-Reason"
        ),
        SuperStudyItem(
            "sc_cbse_4", SuperContentCategory.CBSE_PYQ_LAB, "Class 10 • Map Marking",
            "History & Geography Board Map Hotspots", "बोर्ड मानचित्र के प्रमुख स्थान",
            "Congress Sessions: Calcutta (Sep 1920), Nagpur (Dec 1920), Madras (1927), Lahore (1929). Satyagraha: Champaran, Kheda, Ahmedabad, Amritsar (Jallianwala 1919), Dandi. Dams: Bhakra Nangal (Sutlej), Tehri (Bhagirathi), Hirakud (Mahanadi), Sardar Sarovar (Narmada), Rana Pratap Sagar (Chambal).",
            "कांग्रेस अधिवेशन: कलकत्ता (सित. 1920), नागपुर (दिस. 1920), लाहौर (1929)। बाँध: भाखड़ा नांगल (सतलज), टिहरी (भागीरथी), हीराकुंड (महानदी), राणा प्रताप सागर (चंबल)।",
            "5 Guaranteed Marks in Class 10 SST"
        ),
        SuperStudyItem(
            "sc_cbse_5", SuperContentCategory.CBSE_PYQ_LAB, "Class 12 • Physics Practical",
            "Metre Bridge & Prism Minimum Deviation", "मीटर ब्रिज व प्रिज्म न्यूनतम विचलन",
            "Metre bridge works on balanced Wheatstone bridge principle: R/S = l/(100−l). In a glass prism, refractive index n = sin((A + Dm)/2) / sin(A/2). Angle of incidence equals angle of emergence at minimum deviation (i = e).",
            "मीटर ब्रिज संतुलित व्हीटस्टोन सेतु सिद्धांत पर आधारित: R/S = l/(100−l)। प्रिज्म अपवर्तनांक n = sin((A+Dm)/2) / sin(A/2)।",
            "Class 12 Viva + Case Study"
        ),
        SuperStudyItem(
            "sc_cbse_6", SuperContentCategory.CBSE_PYQ_LAB, "Class 12 • Chemistry Viva",
            "KMnO4 Titration & Functional Group Tests", "KMnO4 अनुमापन व क्रियात्मक समूह जाँच",
            "Redox titration of KMnO4 (self-indicator, permanent pale pink endpoint) vs Oxalic acid (heated to 60–70°C) or Mohr's salt (no heating). Lucas test distinguishes 1°, 2°, 3° alcohols (3° gives immediate turbidity); Tollens' mirror test confirms aldehydes.",
            "KMnO4 स्वतः सूचक है (स्थायी हल्का गुलाबी रंग)। ल्यूकास परीक्षण 1°, 2°, 3° एल्कोहल में अंतर करता है; टॉलन परीक्षण एल्डिहाइड की पुष्टि करता है।",
            "High-Yield Board Practical"
        ),
        SuperStudyItem(
            "sc_cbse_7", SuperContentCategory.CBSE_PYQ_LAB, "Class 10 • Math Numericals",
            "Top 3 Board 5-Mark Proof Templates", "गणित बोर्ड के 3 प्रमुख 5-अंक प्रमेय",
            "1. Irrationality of √2 / √5 via contradiction (assume p/q coprime). 2. BPT (Thales Theorem): Line parallel to one triangle side divides other two in same ratio. 3. Tangents from external point to a circle are equal in length (PA = PB via RHS congruence).",
            "1. √2 / √5 अपरिमेय सिद्धि। 2. आधारभूत समानुपातिकता प्रमेय (थेल्स प्रमेय)। 3. बाह्य बिंदु से वृत्त पर खींची गई स्पर्श रेखाएँ बराबर होती हैं (PA = PB)।",
            "Asked nearly every board year"
        ),
        SuperStudyItem(
            "sc_cbse_8", SuperContentCategory.CBSE_PYQ_LAB, "Class 12 • Case Study",
            "Photoelectric Effect & Nuclear Binding Energy", "प्रकाश-विद्युत प्रभाव व बंधन ऊर्जा",
            "Intensity increases photoelectric current (more electrons), NOT max kinetic energy. Frequency above threshold (ν > ν0) increases Kmax linearly (slope = h). Mass defect Δm → E = Δm × 931.5 MeV. Fe-56 has near-maximum binding energy per nucleon.",
            "तीव्रता बढ़ाने से धारा बढ़ती है, अधिकतम गतिज ऊर्जा नहीं। आवृत्ति बढ़ाने से Kmax बढ़ती है। 1 amu = 931.5 MeV।",
            "JEE / CUET / CBSE 12"
        ),

        // ==================== RAJASTHAN BUDGET & SCHEMES ====================
        SuperStudyItem(
            "sc_rj_1", SuperContentCategory.RJ_BUDGET_SCHEMES, "Rajasthan • Irrigation",
            "PKC-ERCP & Indira Gandhi Canal Priority", "PKC-ERCP व इंदिरा गांधी नहर परियोजना",
            "Modified Parbati–Kalisindh–Chambal ERCP links eastern Rajasthan rivers (drinking + irrigation for 21 districts). IGNP (Harike Barrage, Satluj–Beas) remains lifeline of western Rajasthan; Kanwar Sen Lift Canal serves Bikaner/Lunkaransar.",
            "संशोधित PKC-ERCP पूर्वी राजस्थान के 21 जिलों की पेयजल व सिंचाई परियोजना है। IGNP पश्चिमी राजस्थान की जीवनरेखा है (जनक: कँवर सेन)।",
            "RSSB CET / RAS Prelims Favorite"
        ),
        SuperStudyItem(
            "sc_rj_2", SuperContentCategory.RJ_BUDGET_SCHEMES, "Rajasthan • Energy & Industry",
            "Solar Leadership, Bhadla & Green Hydrogen", "सौर ऊर्जा नेतृत्व, भड़ला व ग्रीन हाइड्रोजन",
            "Rajasthan leads India in installed solar power capacity. Bhadla Solar Park (Phalodi/Jodhpur region) is among world's largest solar parks. RIICO develops industrial hubs; Panchpadra (Balotra) hosts HPCL Rajasthan Refinery & Petrochemical Complex.",
            "सौर ऊर्जा उत्पादन में राजस्थान देश में प्रथम है। भड़ला सोलर पार्क विश्व के सबसे बड़े पार्कों में शामिल है। पचपदरा (बालोतरा) में HPCL रिफाइनरी है।",
            "Economic Survey High-Yield"
        ),
        SuperStudyItem(
            "sc_rj_3", SuperContentCategory.RJ_BUDGET_SCHEMES, "Rajasthan • Welfare",
            "Social Security, Lakhpati Didi & Health Schemes", "सामाजिक सुरक्षा, लखपति दीदी व स्वास्थ्य योजनाएँ",
            "Lado Protsahan Yojana supports girl child education in milestone instalments. Maa (Mukhyamantri Ayushman Arogya) Yojana expands cashless hospital cover. Free Electricity & PM-Kisan Samman Nidhi top-ups support households & farmers.",
            "लाडो प्रोत्साहन योजना बालिका शिक्षा को आर्थिक सहायता देती है। मुख्यमंत्री आयुष्मान आरोग्य (MAA) योजना कैशलेस चिकित्सा सुरक्षा देती है।",
            "Latest Rajasthan Schemes"
        ),
        SuperStudyItem(
            "sc_rj_4", SuperContentCategory.RJ_BUDGET_SCHEMES, "Rajasthan • Tourism & GI",
            "UNESCO Sites, GI Tags & Heritage Circuits", "UNESCO धरोहर, GI टैग व पर्यटन सर्किट",
            "UNESCO: Jaipur Walled City (2019), Jantar Mantar (2010), Keoladeo Ghana (1985), 6 Hill Forts (2013 — Chikoo Gajar Aam: Chittorgarh, Kumbhalgarh, Ranthambore, Gagron, Amber, Jaisalmer). GI Tags: Makrana Marble, Pokhran Pottery, Sojat Mehndi, Bikaneri Bhujia, Kota Doria, Blue Pottery.",
            "UNESCO: जयपुर परकोटा (2019), जंतर-मंतर (2010), केवलादेव (1985), 6 पहाड़ी दुर्ग (2013)। GI टैग: मकराना संगमरमर, सोजत मेहंदी, कोटा डोरिया, ब्लू पॉटरी।",
            "Mnemonic: चीकू गाजर आम"
        ),
        SuperStudyItem(
            "sc_rj_5", SuperContentCategory.RJ_BUDGET_SCHEMES, "Rajasthan • Minerals",
            "Mineral Dominance & Monopoly Districts", "खनिज एकाधिकार व प्रमुख उत्पादक क्षेत्र",
            "Zinc–Lead: Zawar & Rampura Agucha (Udaipur/Bhilwara). Copper: Khetri–Singhana (Jhunjhunu/Neem ka Thana). Tungsten: Degana (Nagaur). Gypsum: Jamsar (Bikaner). Rock Phosphate: Jhamarkotra (Udaipur). Petroleum: Barmer–Sanchore Basin (Mangala, Bhagyam, Aishwarya).",
            "सीसा-जस्ता: जावर व रामपुरा आगूचा। ताँबा: खेतड़ी-सिंघाना। टंगस्टन: डेगाना। रॉक फॉस्फेट: झामरकोटड़ा। पेट्रोलियम: मंगला, भाग्यम, ऐश्वर्या (बाड़मेर)।",
            "Asked in almost every RSSB paper"
        ),
        SuperStudyItem(
            "sc_rj_6", SuperContentCategory.RJ_BUDGET_SCHEMES, "Rajasthan • Admin",
            "41 Districts, Divisions & Constitutional Bodies", "41 जिले, संभाग व संवैधानिक आयोग",
            "RPSC (Ajmer, est. 1949) conducts state recruitment; Rajasthan High Court principal seat at Jodhpur (bench at Jaipur). Panchayati Raj first launched in India at Nagaur (Bagdari, 2 Oct 1959). State Bird: Godawan; Animal: Chinkara & Camel; Tree: Khejri; Flower: Rohida.",
            "RPSC मुख्यालय अजमेर (1949); उच्च न्यायालय जोधपुर (पीठ जयपुर)। पंचायती राज की शुरुआत नागौर (2 अक्टूबर 1959)। राज्य पक्षी: गोडावण; वृक्ष: खेजड़ी; पुष्प: रोहिड़ा।",
            "Core Rajasthan Admin Facts"
        ),

        // ==================== VMOU & VGU PRACTICAL VIVA & ASSIGNMENTS ====================
        SuperStudyItem(
            "sc_vv_1", SuperContentCategory.VMOU_VGU_VIVA, "VMOU BLIS • Practical",
            "CC 6th Edition — Step-by-Step Title Formula", "CC 6वाँ संस्करण — 9-चरणीय वर्गीकरण विधि",
            "Step 1: Raw Title → 2: Expressive Title → 3: Kernel Terms → 4: Analyzed Title (label [P], [M], [E], [S], [T]) → 5: Transformed Title → 6: Standard Terms → 7: Focal Numbers → 8: Synthesized Class Number using PMEST symbols ( , ; : . ' ) → 9: Verify Book Number (Language + Year).",
            "1. मूल शीर्षक → 2. अभिव्यक्ति शीर्षक → 3. बीज शब्द → 4. विश्लेषित ([P][M][E][S][T]) → 5. रूपांतरित → 6. मानक पद → 7. वर्गांक संश्लेषण (, ; : . ') → 8. ग्रंथांक सत्यापन।",
            "BLIS-03 Viva Guarantee"
        ),
        SuperStudyItem(
            "sc_vv_2", SuperContentCategory.VMOU_VGU_VIVA, "VMOU BLIS • Practical",
            "DDC 19th Edition — Table 1 & Table 2 Rule", "DDC 19वाँ संस्करण — तालिका 1 व 2 प्रयोग",
            "Table 1 (Standard Subdivisions): −03 Dictionary, −05 Periodicals, −07 Education, −09 History/Geo treatment. Table 2 (Area): −54 India, −544 Rajasthan. Example: History of Education in India = 370 (Education) + 09 (T1) + 54 (T2) = 370.954.",
            "तालिका-1: −03 शब्दकोश, −05 पत्रिका, −09 इतिहास/भूगोल। तालिका-2: −54 भारत, −544 राजस्थान। उदाहरण: भारत में शिक्षा का इतिहास = 370.954।",
            "BLIS-03 High-Scoring Trick"
        ),
        SuperStudyItem(
            "sc_vv_3", SuperContentCategory.VMOU_VGU_VIVA, "VMOU BLIS • Cataloguing",
            "AACR-II 8 Areas of Description Order", "AACR-II विवरण के 8 मानक क्षेत्र",
            "1. Title & Statement of Responsibility ( / ) → 2. Edition (. — ) → 3. Material Specific Details → 4. Publication, Distribution (Place : Publisher, Year) → 5. Physical Description (p. : ill. ; cm.) → 6. Series ( ) → 7. Notes → 8. Standard Number (ISBN).",
            "1. आख्या व उत्तरदायित्व → 2. संस्करण → 3. सामग्री विशिष्ट → 4. प्रकाशन (स्थान : प्रकाशक, वर्ष) → 5. भौतिक विवरण → 6. माला → 7. टिप्पणी → 8. ISBN।",
            "BLIS-04 Viva Must-Know"
        ),
        SuperStudyItem(
            "sc_vv_4", SuperContentCategory.VMOU_VGU_VIVA, "VMOU BLIS • Viva",
            "Library Assignment Writing Blueprint (70–100%)", "VMOU असाइनमेंट लेखन मानक प्रारूप",
            "Structure every 200-word (Sec B) or 500-word (Sec C) answer with: Definition + Author/Year → Numbered Core Features/Bullet Points → Neat Flow Diagram or Table (e.g., PMEST/POSDCORB chart) → Real Library Example (INFLIBNET, RRRLF, Koha) → 2-line Conclusion.",
            "प्रत्येक उत्तर को परिभाषा (लेखक/वर्ष) → बिंदुवार विशेषताएँ → आरेख/तालिका → भारतीय उदाहरण (INFLIBNET/RRRLF/Koha) → निष्कर्ष के क्रम में लिखें।",
            "Scores 85%+ in VMOU TEE"
        ),
        SuperStudyItem(
            "sc_vv_5", SuperContentCategory.VMOU_VGU_VIVA, "VGU & VMOU PGDCA • Viva",
            "Top 5 C & SQL Lab Viva Questions", "PGDCA लैब वाइवा के शीर्ष 5 प्रश्न",
            "1. malloc() allocates uninitialized memory; calloc() zero-initializes array blocks. 2. Array vs Linked List: random O(1) vs dynamic O(1) insertion at head. 3. Primary Key (unique, not null) vs Unique Key (allows one NULL in most SQL). 4. INNER JOIN vs LEFT JOIN. 5. Compiler vs Interpreter.",
            "1. malloc (अप्रारंभिक) बनाम calloc (शून्य-प्रारंभिक)। 2. Array बनाम Linked List। 3. Primary बनाम Unique Key। 4. INNER बनाम LEFT JOIN। 5. Compiler बनाम Interpreter।",
            "VGU Online & VMOU PGDCA Lab"
        ),
        SuperStudyItem(
            "sc_vv_6", SuperContentCategory.VMOU_VGU_VIVA, "VGU & VMOU PGDCA • Project",
            "Quick Practical Viva Checklist (Python / Web)", "PGDCA प्रोजेक्ट व Python/Web वाइवा",
            "Keep ready: Problem statement in 2 sentences, ER Diagram & 3NF tables, Screenshots of Login/Dashboard/Report, 3 sample test cases (Valid/Invalid/Boundary), difference between GET (query URL) and POST (body, secure), and localStorage vs cookies.",
            "तैयार रखें: समस्या कथन, ER आरेख व 3NF तालिकाएँ, 3 टेस्ट केस, GET बनाम POST अंतर, व कुकी बनाम लोकलस्टोरेज।",
            "VGU Final Semester Viva"
        ),

        // ==================== ONE-LINERS ====================
        SuperStudyItem(
            "sc_ol_1", SuperContentCategory.ONE_LINER_TABLES, "One-Liner • Awards",
            "India's Highest Honours & First Recipients", "भारत के सर्वोच्च सम्मान व प्रथम विजेता",
            "Bharat Ratna (1954): C. Rajagopalachari, S. Radhakrishnan, C.V. Raman. First Jnanpith (1965): G. Sankara Kurup. First Dadasaheb Phalke (1969): Devika Rani. First Nobel (India, 1913): Rabindranath Tagore (Gitanjali). Science Nobel (1930): C.V. Raman.",
            "भारत रत्न (1954): राजगोपालाचारी, राधाकृष्णन, सी.वी. रमन। प्रथम ज्ञानपीठ: जी. शंकर कुरुप। दादासाहब फाल्के: देविका रानी। प्रथम नोबेल: रवींद्रनाथ टैगोर (1913)।",
            "Rapid Fire Revision"
        ),
        SuperStudyItem(
            "sc_ol_2", SuperContentCategory.ONE_LINER_TABLES, "One-Liner • Science",
            "Essential Scientific Instruments & Units", "प्रमुख वैज्ञानिक उपकरण व उपयोग",
            "Barometer (air pressure) • Hygrometer (humidity) • Anemometer (wind speed) • Seismograph (earthquakes) • Sphygmomanometer (blood pressure) • Lactometer (milk purity) • Galvanometer (tiny current) • Fathometer (ocean depth) • Hydrometer (liquid density).",
            "बैरोमीटर (वायु दाब) • हाइग्रोमीटर (आर्द्रता) • एनीमोमीटर (पवन गति) • सीस्मोग्राफ (भूकंप) • लैक्टोमीटर (दूध शुद्धता) • फ़ैदोमीटर (समुद्र गहराई)।",
            "Every SSC / NTPC / CET shift"
        ),
        SuperStudyItem(
            "sc_ol_3", SuperContentCategory.ONE_LINER_TABLES, "One-Liner • Polity",
            "Must-Memorize Constitutional Bodies & Articles", "प्रमुख संवैधानिक निकाय व अनुच्छेद",
            "Election Commission: Art. 324 • UPSC/SPSC: Art. 315 • Finance Commission: Art. 280 • CAG: Art. 148 • Attorney General: Art. 76 • Advocate General: Art. 165 • GST Council: Art. 279A • National SC/ST/NCBC: Art. 338 / 338A / 338B.",
            "निर्वाचन आयोग: अनु. 324 • UPSC: 315 • वित्त आयोग: 280 • CAG: 148 • महान्यायवादी: 76 • महाधिवक्ता: 165 • GST परिषद: 279A।",
            "Zero-error revision sheet"
        ),
        SuperStudyItem(
            "sc_ol_4", SuperContentCategory.ONE_LINER_TABLES, "One-Liner • Books",
            "Historic Indian Books & Famous Authors", "प्रसिद्ध भारतीय पुस्तकें व लेखक",
            "Arthashastra: Kautilya • Indica: Megasthenes • Ashtadhyayi: Panini • Harshacharita: Banabhatta • Rajatarangini: Kalhana • Akbarnama: Abul Fazl • Discovery of India: Nehru • Wings of Fire: A.P.J. Abdul Kalam • Hind Swaraj: M.K. Gandhi • Annihilation of Caste: Dr. B.R. Ambedkar.",
            "अर्थशास्त्र: कौटिल्य • इंडिका: मेगस्थनीज • अष्टाध्यायी: पाणिनि • राजतरंगिणी: कल्हण • हिंद स्वराज: गांधीजी • विंग्स ऑफ फायर: कलाम।",
            "Static GK Goldmine"
        )
    )

    val matchTables: List<MatchPairRow> = listOf(
        MatchPairRow(
            "mt_articles", "Match Table: Articles & Provisions", "सुमेलन: प्रमुख अनुच्छेद व विषय",
            listOf(
                "Art. 14 / अनु. 14" to "Equality before Law / विधि के समक्ष समता",
                "Art. 17 / अनु. 17" to "Abolition of Untouchability / अस्पृश्यता अंत",
                "Art. 21A / अनु. 21A" to "Right to Education (6–14 yrs) / शिक्षा का अधिकार",
                "Art. 32 / अनु. 32" to "Constitutional Remedies / संवैधानिक उपचार",
                "Art. 44 / अनु. 44" to "Uniform Civil Code / समान नागरिक संहिता",
                "Art. 51A / अनु. 51A" to "Fundamental Duties / मौलिक कर्तव्य",
                "Art. 110 / अनु. 110" to "Money Bill / धन विधेयक",
                "Art. 368 / अनु. 368" to "Constitutional Amendment / संविधान संशोधन"
            )
        ),
        MatchPairRow(
            "mt_inventions", "Match Table: Scientists & Discoveries", "सुमेलन: वैज्ञानिक एवं खोज",
            listOf(
                "Alexander Fleming" to "Penicillin (1928) / पेनिसिलिन",
                "Edward Jenner" to "Smallpox Vaccine / चेचक टीका",
                "Wilhelm Roentgen" to "X-Rays / एक्स-रे",
                "J.J. Thomson" to "Electron / इलेक्ट्रॉन",
                "James Chadwick" to "Neutron / न्यूट्रॉन",
                "C.V. Raman" to "Raman Effect (28 Feb) / रमन प्रभाव",
                "Gregor Mendel" to "Laws of Genetics / आनुवंशिकी नियम",
                "Louis Pasteur" to "Pasteurization & Rabies Vaccine"
            )
        ),
        MatchPairRow(
            "mt_amendments", "Match Table: Landmark Amendments", "सुमेलन: प्रमुख संविधान संशोधन",
            listOf(
                "42nd (1976)" to "Mini-Constitution, Socialist/Secular, Art. 51A",
                "44th (1978)" to "Property → Legal Right (Art. 300A)",
                "52nd (1985)" to "Anti-Defection Law (10th Schedule)",
                "61st (1989)" to "Voting age lowered 21 → 18 years",
                "73rd (1992)" to "Panchayati Raj (11th Schedule)",
                "74th (1992)" to "Municipalities (12th Schedule)",
                "86th (2002)" to "Free Education Art. 21A (6–14 yrs)",
                "101st (2016)" to "GST — Goods & Services Tax"
            )
        ),
        MatchPairRow(
            "mt_blis_pgdca", "Match Table: BLIS & PGDCA Essentials", "सुमेलन: BLIS एवं PGDCA सार",
            listOf(
                "PMEST (CC)" to "Personality , Matter ; Energy : Space . Time '",
                "POSDCORB" to "Luther Gulick (7 Mgmt Functions)",
                "SDI (1958)" to "Hans Peter Luhn (Personalized Alerts)",
                "MARC-21" to "Bibliographic Exchange (100=Author, 245=Title)",
                "SOUL" to "INFLIBNET Library Software",
                "ACID (DBMS)" to "Atomicity, Consistency, Isolation, Durability",
                "3NF (SQL)" to "Removes Transitive Dependency",
                "HTTPS / Port" to "TLS Encrypted Web • Port 443"
            )
        )
    )

    fun buildDailyRecoveryPlan(topicInput: String): List<RecoveryStep> {
        val topic = topicInput.trim().ifBlank { "Weak Subject / कमज़ोर विषय" }
        return listOf(
            RecoveryStep(
                "Min 0–3",
                "Rapid Recall — $topic",
                "त्वरित स्मरण — $topic",
                "Write down 5 key facts, dates, or formulas you remember WITHOUT looking at notes.",
                "बिना नोट्स देखे इस विषय के 5 मुख्य तथ्य, तिथि या सूत्र लिखें।"
            ),
            RecoveryStep(
                "Min 3–8",
                "Focused Concept Repair",
                "संकल्पना सुधार",
                "Read the matching Constitution / CBSE / Advance Vault notes in Pure Hindi or Bilingual mode using Audio TTS.",
                "संबंधित नोट्स को शुद्ध हिंदी या द्विभाषी मोड में पढ़कर Audio TTS से सुनें।"
            ),
            RecoveryStep(
                "Min 8–12",
                "Active Self-Test (5 MCQs)",
                "सक्रिय परीक्षण (5 प्रश्न)",
                "Attempt 5 graded MCQs on '$topic' and flag any wrong answer into your 1-3-7 Day SRS Queue.",
                "'$topic' से 5 प्रश्न हल करें और गलत प्रश्नों को 1-3-7 दिन की पुनरावृत्ति सूची में जोड़ें।"
            ),
            RecoveryStep(
                "Min 12–15",
                "One-Line Summary & Binder Save",
                "एक-पंक्ति सार व PDF सेव",
                "Summarize the trick in 2 lines, read aloud once, and schedule review for Tomorrow (+1d), +3d, and +7d.",
                "मुख्य ट्रिक को 2 पंक्तियों में लिखें और कल (+1d), +3d व +7d की पुनरावृत्ति तय करें।"
            )
        )
    }
}
