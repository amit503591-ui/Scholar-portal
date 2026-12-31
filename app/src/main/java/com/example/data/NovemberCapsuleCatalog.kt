package com.example.data

enum class CapsuleNewsCategory(val label: String) {
    ALL("All"),
    BANKING("Banking & Finance"),
    NATIONAL("National & State"),
    INTERNATIONAL("International"),
    APPOINTMENTS("Appointments"),
    AWARDS("Awards"),
    DEFENCE("Defence"),
    SCITECH("Sci-Tech & Env"),
    SUMMITS("Rankings & MoUs"),
    SPORTS("Apps, Books & Sports"),
    OBITUARIES("Obituaries")
}

data class InfographicChartSlice(
    val label: String,
    val percent: Float
)

data class NovInfographicCard(
    val id: String,
    val badge: String,
    val titleEn: String,
    val titleHi: String,
    val headlineStat: String,
    val facts: List<Pair<String, String>>, // Label to EN / HI value
    val bulletsEn: List<String>,
    val bulletsHi: List<String>,
    val chartSlices: List<InfographicChartSlice> = emptyList()
)

data class NumberedNewsCard(
    val number: Int,
    val category: CapsuleNewsCategory,
    val titleEn: String,
    val titleHi: String,
    val summaryEn: String,
    val summaryHi: String,
    val statChip: String
)

data class ImportantDayBadge(
    val dayNum: String,
    val monthShort: String,
    val titleEn: String,
    val titleHi: String,
    val themeEn: String,
    val factEn: String,
    val factHi: String
)

object NovemberCapsuleCatalog {

    const val ISSUE_MONTH = "November 2026 • Visual Review"

    val infographics: List<NovInfographicCard> = listOf(
        NovInfographicCard(
            id = "nov_info_ccpi",
            badge = "INDEX • CCPI 2027",
            titleEn = "Climate Change Performance Index (CCPI) 2027",
            titleHi = "जलवायु परिवर्तन प्रदर्शन सूचकांक (CCPI) 2027",
            headlineStat = "India Rank 28th (60.85 pts)",
            facts = listOf(
                "Published By" to "Germanwatch, NewClimate Institute & CAN Intl",
                "Coverage" to "64 countries + EU (>90% global GHG emissions)",
                "India Trend" to "2025: 10th → 2026: 23rd → 2027: 28th (Medium)",
                "Top 3 Ranks" to "Vacant (No country earned 'Very High')"
            ),
            bulletsEn = listOf(
                "Denmark ranked 4th for the 6th straight year; UK is the only G20 nation with a High score.",
                "India's 4 Ratings: GHG Emissions (Medium), Renewables (Low overall), Energy Use (Medium), Policy (Medium).",
                "2035 NDC Goals: 47% lower emissions intensity vs 2005; ~60% non-fossil electricity capacity."
            ),
            bulletsHi = listOf(
                "डेनमार्क लगातार छठे वर्ष चौथे स्थान पर; शीर्ष 3 स्थान रिक्त रहे।",
                "भारत की 2027 रैंक 28वीं (23वीं से 5 स्थान नीचे) • रेटिंग: मध्यम (Medium)।",
                "2035 लक्ष्य: उत्सर्जन तीव्रता में 47% कमी तथा ~60% गैर-जीवाश्म बिजली क्षमता।"
            ),
            chartSlices = listOf(
                InfographicChartSlice("GHG 40%", 40f),
                InfographicChartSlice("Renewables 20%", 20f),
                InfographicChartSlice("Energy 20%", 20f),
                InfographicChartSlice("Policy 20%", 20f)
            )
        ),
        NovInfographicCard(
            id = "nov_info_vistar",
            badge = "CABINET • SCHEME",
            titleEn = "VISTAR Scheme 2026–31 (MoSPI)",
            titleHi = "विस्तार (VISTAR) योजना 2026–31",
            headlineStat = "₹4,371.10 Crore Outlay",
            facts = listOf(
                "Full Form" to "Viksit Bharat Initiative for Statistical Transformation, Analytics & Research",
                "Approval" to "Union Cabinet • 4 Nov 2026 (FY 2026–27 to 2030–31)",
                "Ministry" to "MoSPI (Central Sector Scheme)",
                "Components" to "3 (Ops/Ecosystem, SSS 2.0, 8th Economic Census)"
            ),
            bulletsEn = listOf(
                "Expands national statistical surveys from 43 to 59 operations with end-to-end AI/ML digitisation.",
                "Introduces 2 new indicators: Headline Index of Services Production & Index of Unincorporated Sector Enterprises.",
                "Key surveys integrated: PLFS, HCES, and ASUSE."
            ),
            bulletsHi = listOf(
                "राष्ट्रीय सर्वेक्षण 43 से बढ़ाकर 59 होंगे तथा AI/ML आधारित डेटा प्रणाली लागू होगी।",
                "2 नए सूचकांक: सेवा उत्पादन सूचकांक एवं असंगठित क्षेत्र उद्यम सूचकांक।",
                "इसमें 8वीं आर्थिक जनगणना (Economic Census) भी शामिल है।"
            )
        ),
        NovInfographicCard(
            id = "nov_info_qs",
            badge = "RANKING • EDUCATION",
            titleEn = "QS Asia University Rankings 2027",
            titleHi = "QS एशिया विश्वविद्यालय रैंकिंग 2027",
            headlineStat = "IIT Delhi Leads India (#66)",
            facts = listOf(
                "Coverage" to "1,722 universities across 26 systems (325 from India)",
                "Asia Top 3" to "1. Univ. of Hong Kong | 2. Peking | 3. Tsinghua",
                "India Top 5" to "IIT Delhi (66), IISc (79), IIT Bombay (83), IIT Madras (85), IIT Kharagpur (90)",
                "Top 200" to "India has 21 universities in Asia Top 200 (up from 20)"
            ),
            bulletsEn = listOf(
                "27 Indian universities placed in Asia Top 50 for Papers per Faculty (5 in Top 10).",
                "No Indian university entered Asia Top 50 overall; 15 tied for #1 on Staff with PhD."
            ),
            bulletsHi = listOf(
                "प्रति फैकल्टी शोधपत्र में 27 भारतीय संस्थान एशिया के शीर्ष 50 में शामिल।",
                "भारत के कुल 325 विश्वविद्यालय शामिल (34 नए प्रवेशक)।"
            )
        ),
        NovInfographicCard(
            id = "nov_info_swachh",
            badge = "AWARDS • URBAN",
            titleEn = "Swachh Survekshan Awards 2025–26 (10th Ed.)",
            titleHi = "स्वच्छ सर्वेक्षण पुरस्कार 2025–26 (10वाँ संस्करण)",
            headlineStat = "4,751 Cities • 60 Awards",
            facts = listOf(
                "Super Swachh" to "1. Navi Mumbai (MH) • 2. Surat (GJ) • 3. Vijayawada (AP)",
                "Million+ Cities" to "1. GVMC Visakhapatnam • 2. Jabalpur • 3. Lucknow",
                "River / Coastal" to "River: Rewa (MP) | Coastal: Puri (Odisha) | Himalayan: Rudrapur (UK)",
                "SBM Progress" to "Waste processing: 16%→80% • Door-to-door: 44%→96%+"
            ),
            bulletsEn = listOf(
                "Presented by President Droupadi Murmu at Vigyan Bhawan; 2.70 crore citizens participated.",
                "Swachh Shehar Jodi mentor–mentee: Ahmedabad–Sanand, Indore–Depalpur, Tirupati–Kuppam."
            ),
            bulletsHi = listOf(
                "राष्ट्रपति द्रौपदी मुर्मू द्वारा प्रदान; 2.70 करोड़ नागरिकों ने फीडबैक दिया।",
                "नवी मुंबई शीर्ष पर; इंदौर ने देपालपुर व अहमदाबाद ने साणंद को मेंटर किया।"
            )
        ),
        NovInfographicCard(
            id = "nov_info_earthshot",
            badge = "GLOBAL • PRIZE",
            titleEn = "Earthshot Prize 2026 & TIME100 Next India",
            titleHi = "अर्थशॉट पुरस्कार 2026 एवं TIME100 नेक्स्ट इंडिया",
            headlineStat = "£1 Million Each (5 Winners)",
            facts = listOf(
                "Protect Nature" to "Bhutan (Himalayan forests & water)",
                "Clean Our Air" to "Mahindra Last Mile Mobility (India — EV 3-wheelers)",
                "Revive Oceans" to "Niue Ocean Wide Trust (Niue)",
                "Waste / Climate" to "PFAS-Free France (France) | Ørsted (Denmark, offshore wind)"
            ),
            bulletsEn = listOf(
                "Founded by Prince William in 2020 (6th edition, 2026); 15 finalists per category.",
                "First-ever TIME100 Next India honoured 100 rising leaders incl. Pawan Chandana (Skyroot), Gukesh D, Shubhanshu Shukla, Vaibhav Sooryavanshi."
            ),
            bulletsHi = listOf(
                "भारत की महिंद्रा लास्ट माइल मोबिलिटी को 'क्लीन अवर एयर' श्रेणी में £1 मिलियन पुरस्कार मिला।",
                "TIME100 नेक्स्ट इंडिया के पहले संस्करण में 100 युवा प्रतिभाओं (गुकेश, शुभांशु शुक्ला आदि) को सम्मान।"
            )
        )
    )

    val newsItems: List<NumberedNewsCard> = listOf(
        // Banking & Finance
        NumberedNewsCard(1, CapsuleNewsCategory.BANKING, "Q2 FY27 GDP Growth Projections", "Q2 FY27 GDP वृद्धि अनुमान", "Finance Ministry projected 7.35% (ICRA 7.5%, SBI Research 7.8%, Moody's FY27 7%).", "वित्त मंत्रालय: 7.35%, ICRA: 7.5%, SBI रिसर्च: 7.8%, मूडीज़: 7%।", "GDP 7.35%"),
        NumberedNewsCard(2, CapsuleNewsCategory.BANKING, "October GST Collections Cross ₹2.31L Cr", "अक्टूबर GST संग्रह ₹2.31 लाख करोड़", "Gross GST rose 22.9% YoY to ₹2.31 lakh cr (second-highest ever); Net GST ₹2.03 lakh cr.", "अक्टूबर में सकल GST संग्रह 22.9% बढ़कर ₹2.31 लाख करोड़ रहा।", "₹2.31L Cr"),
        NumberedNewsCard(3, CapsuleNewsCategory.BANKING, "UPI Now Active in 11 Countries", "UPI अब 11 देशों में सक्रिय", "Uzbekistan became the 11th country; NPCI deferred P2M MDR (0.40% >₹2k) & launched UPI Vyapaar Saksham.", "उज़्बेकिस्तान 11वाँ देश बना; NPCI ने UPI व्यापार सक्षम योजना शुरू की।", "11 Nations"),
        NumberedNewsCard(4, CapsuleNewsCategory.BANKING, "CGFMU Extended till 2031", "CGFMU योजना 2031 तक विस्तारित", "Cabinet extended Credit Guarantee Fund for Micro Units till 31 March 2031 with ₹5,000 cr corpus.", "सूक्ष्म इकाइयों हेतु ₹5,000 करोड़ कोष के साथ 2031 तक विस्तार।", "₹5,000 Cr"),
        NumberedNewsCard(5, CapsuleNewsCategory.BANKING, "RBI Retains D-SIBs & Sets FRB 2034", "RBI: D-SIBs सूची एवं FRB ब्याज दर", "SBI, HDFC & ICICI retained as D-SIBs. RBI raised FRB 2034 interest rate from 6.45% to 7.26%.", "SBI, HDFC, ICICI D-SIB बने रहे; FRB 2034 दर 7.26% की गई।", "FRB 7.26%"),
        NumberedNewsCard(6, CapsuleNewsCategory.BANKING, "PSBs Profit Hits ₹1.10 Lakh Cr (H1 FY27)", "सार्वजनिक बैंकों का लाभ ₹1.10L Cr", "Public sector banks posted +16.9% net profit; GNPA fell to 1.69%. NSE became 5th-largest exchange.", "PSBs का मुनाफा 16.9% बढ़ा, GNPA घटकर 1.69% रहा।", "GNPA 1.69%"),
        NumberedNewsCard(7, CapsuleNewsCategory.BANKING, "India Forex & Demat Milestones", "विदेशी मुद्रा भंडार व डीमैट खाते", "Forex stood near $719.7 Bn (peak $785.7 Bn in Sep 2026); Demat accounts crossed 240.6 Mn.", "विदेशी मुद्रा भंडार $719.7 Bn व डीमैट खाते 24.06 करोड़।", "$719.7 Bn"),
        NumberedNewsCard(8, CapsuleNewsCategory.BANKING, "SEBI–BHASHINI & Digital KYC", "SEBI–भाषिणी एवं डिजिटल KYC", "SEBI partnered BHASHINI for regional-language investor education and eased digital KYC for NRIs/OCIs.", "क्षेत्रीय भाषाओं में निवेशक शिक्षा हेतु समझौता व डिजिटल KYC सरल।", "SEBI KYC"),

        // National & State
        NumberedNewsCard(9, CapsuleNewsCategory.NATIONAL, "High-Level Committee: Banking for Viksit Bharat", "विकसित भारत बैंकिंग उच्च स्तरीय समिति", "Chaired by Suresh N. Patel (6-month tenure). Exam reforms task force headed by Nandan Nilekani.", "अध्यक्ष: सुरेश एन. पटेल; परीक्षा सुधार समिति: नंदन नीलेकणि।", "Committee"),
        NumberedNewsCard(10, CapsuleNewsCategory.NATIONAL, "Stand-Up India Extended to 2031", "स्टैंड-अप इंडिया योजना 2031 तक", "₹4,111 cr credit guarantee corpus to support 2.5L+ women, SC & ST entrepreneurs.", "₹4,111 करोड़ कोष से 2.5 लाख+ उद्यमियों को सहायता।", "₹4,111 Cr"),
        NumberedNewsCard(11, CapsuleNewsCategory.NATIONAL, "Yuge Yugeen Bharat Museum (₹3,230 Cr)", "युगे युगीन भारत संग्रहालय", "CCEA approved ₹3,230 cr museum across North & South Blocks, New Delhi.", "नई दिल्ली में नॉर्थ व साउथ ब्लॉक में ₹3,230 करोड़ की परियोजना।", "₹3,230 Cr"),
        NumberedNewsCard(12, CapsuleNewsCategory.NATIONAL, "India's 1st H5N1 Vaccine & Bullet Train", "पहला स्वदेशी H5N1 टीका व बुलेट ट्रेन", "ICAR-NIHSAD Bhopal developed inactivated H5N1 vaccine. First indigenous bullet train built at BEML Bengaluru.", "ICAR-NIHSAD ने H5N1 टीका बनाया; BEML में स्वदेशी बुलेट ट्रेन।", "280 km/h"),
        NumberedNewsCard(13, CapsuleNewsCategory.NATIONAL, "Khelo India Sports Goods Scheme", "खेलो इंडिया खेल-सामग्री योजना", "Cabinet approved ₹1,856.67 cr outlay (FY26–34) to boost domestic sports manufacturing.", "₹1,856.67 करोड़ की योजना खेल सामग्री निर्माण को बढ़ावा देगी।", "₹1,856 Cr"),
        NumberedNewsCard(14, CapsuleNewsCategory.NATIONAL, "State Milestones: Sikkim, TN & Karnataka", "राज्य विशेष: सिक्किम, तमिलनाडु, कर्नाटक", "Soreng (Sikkim): 1st organic fisheries cluster. TN topped NITI S&T scoreboard. Karnataka named Malabar Tree Toad first state amphibian.", "सिक्किम का सोरेंग प्रथम जैविक मत्स्य क्लस्टर; TN S&T में शीर्ष पर।", "State GK"),

        // International
        NumberedNewsCard(15, CapsuleNewsCategory.INTERNATIONAL, "World Bank: Extreme Poverty Falls to 2.6%", "विश्व बैंक: अत्यधिक गरीबी घटकर 2.6%", "Dropped from 27.1% (2011) to 2.6% (2023). Multidimensional poverty fell from 53.8% to 16.4% (OPHI).", "2011 के 27.1% से घटकर 2.6% हुई अत्यधिक गरीबी।", "2.6% Rate"),
        NumberedNewsCard(16, CapsuleNewsCategory.INTERNATIONAL, "Bahamas 116th ISA Member & COP31", "बहामास 116वाँ ISA सदस्य व COP31", "Bahamas joined International Solar Alliance. COP31 held in Antalya, Türkiye (9–21 Nov 2026).", "बहामास ISA में शामिल; COP31 अंताल्या (तुर्की) में आयोजित।", "116th ISA"),
        NumberedNewsCard(17, CapsuleNewsCategory.INTERNATIONAL, "49th ASEAN Summit & ITU Council", "49वाँ आसियान शिखर सम्मेलन व ITU", "ASEAN held in Manila ('Navigating Our Future, Together'). India re-elected to ITU Council (151 votes, 2027–30).", "आसियान मनीला में संपन्न; भारत ITU परिषद में पुनः निर्वाचित।", "151 Votes"),
        NumberedNewsCard(18, CapsuleNewsCategory.INTERNATIONAL, "Lonar Lake in IUGS & Words of Year", "लोनार झील IUGS में एवं वर्ष के शब्द", "Lonar Lake (MH) joined Third 100 IUGS Heritage Sites. Cambridge Word: 'Human'; Collins Word: 'Mogging'.", "लोनार झील IUGS में शामिल; कैम्ब्रिज शब्द 'Human' रहा।", "IUGS Site"),

        // Appointments
        NumberedNewsCard(19, CapsuleNewsCategory.APPOINTMENTS, "Key Defence, Corp & Sports Appointments", "प्रमुख नियुक्तियाँ (रक्षा, उद्योग व खेल)", "Vice Chief IAF: Air Marshal Inderpal S. Walia • FICCI President-Elect: Vijay Sankar • IREDA CMD: Jatin K. Nayak • GSI DG: Dinesh V. Ganvir • ICC Chair: Jay Shah (2nd term) • ADB Chief Economist: Karthik Muralidharan.", "IAF उपप्रमुख: इंद्रपाल वालिया • ICC अध्यक्ष: जय शाह • ADB मुख्य अर्थशास्त्री: कार्तिक मुरलीधरन।", "6 Key Posts"),

        // Awards
        NumberedNewsCard(20, CapsuleNewsCategory.AWARDS, "Booker Prize, Infosys Prize & National Sports", "बुकर, इन्फोसिस एवं राष्ट्रीय खेल पुरस्कार", "Booker 2026: M. John Harrison ('The End of Everything') • Indira Gandhi Peace Prize 2025: Graca Machel • Vadnagar Museum won Red Dot Best of Best • Infosys Prize 2026: 6 winners incl. Karthik Sastry & Isha Jain.", "बुकर पुरस्कार: एम. जॉन हैरिसन • इंदिरा गांधी शांति पुरस्कार: ग्रासा माशेल।", "Top Awards"),

        // Defence
        NumberedNewsCard(21, CapsuleNewsCategory.DEFENCE, "Pralay Missile, Corvettes & Sea Vigil-26", "प्रलय मिसाइल, कॉर्वेट व सी विजिल-26", "DRDO test-fired Pralay (~500 km). ₹53,866 cr signed for 8 Next-Gen Corvettes (GRSE 5, GSL 3). Navy received ASW-SWCs 'Amini' & 'Ashank'. Exercises: BIMSTEC Maritime, Tiger Triumph, MALABAR, Sea Vigil-26, Mitra Shakti, Harimau Shakti.", "प्रलय (~500 किमी) सफल परीक्षण; 8 कॉर्वेट हेतु ₹53,866 करोड़ समझौता।", "₹53,866 Cr"),

        // Sci-Tech & Environment
        NumberedNewsCard(22, CapsuleNewsCategory.SCITECH, "ISRO NVS-03, NavIC & Voyager 1", "ISRO NVS-03, NavIC व वॉयजर 1", "GSLV-F18 launched NVS-03 (restores NavIC 4-sat min). Voyager 1 reached 1 light-day (~25.9B km). BepiColombo entered Mercury orbit. IndiaAI unveiled EKA-1, Dhir 2B & 5B. SpaceX caught Starship Ship 42 mid-air.", "GSLV-F18 से NVS-03 प्रक्षेपित; वॉयजर 1 एक प्रकाश-दिन दूर पहुँचा।", "1 Light-Day"),
        NumberedNewsCard(23, CapsuleNewsCategory.SCITECH, "Biodiversity Discoveries (9 Updates)", "जैव विविधता एवं नई प्रजातियाँ", "Jingophrys tanogogo (1st snail-eating horned frog, Arunachal) • Echinorhinus roinee (deep-sea shark, Kerala) • Liocheles similipalensis (scorpion, Odisha).", "अरुणाचल में नई सींग वाली मेंढक प्रजाति व केरल में गहरे समुद्र की शार्क मिली।", "New Species"),

        // Rankings & MoUs
        NumberedNewsCard(24, CapsuleNewsCategory.SUMMITS, "Global Innovation, Climate Risk & MoUs", "वैश्विक नवाचार, जलवायु जोखिम एवं समझौते", "GII 2026: India 38th (top: Switzerland) • Climate Risk Index 2027: India 10th • Kantar BrandZ: Bharti Airtel #1 ($43.2B) • Lowy Asia Power: India 3rd • Culture Min–Google Arts MoU • NITI–TEXMIN critical minerals.", "GII 2026 में भारत 38वाँ; जलवायु जोखिम में 10वाँ; एयरटेल शीर्ष ब्रांड।", "GII #38"),

        // Apps, Books & Sports
        NumberedNewsCard(25, CapsuleNewsCategory.SPORTS, "Sports, Books & Digital Launches", "खेल, पुस्तकें एवं डिजिटल पोर्टल", "Book: 'Trust in a Time of Crisis' (Sucheta Dalal & Ritu Dewan) • Semicon 2.0 Portal launched • Kimi Antonelli youngest F1 champion (age 20) • India won 6th Asian Champions Trophy Hockey (beat Japan 4–1) • Anuj Shrivatri: India's 100th Chess GM.", "भारत ने 6वीं एशियाई चैंपियंस ट्रॉफी हॉकी जीती; अनुज श्रीवात्री 100वें GM बने।", "100th GM"),

        // Obituaries
        NumberedNewsCard(26, CapsuleNewsCategory.OBITUARIES, "Notable Personalities Remembered", "प्रमुख निधन (स्मरण योग्य तथ्य)", "Sanjit 'Bunker' Roy (81, Barefoot College, Ajmer) • William D. Nordhaus (85, 2018 Economics Nobel) • Arpita Singh (89, Padma Bhushan painter) • Pt. Manilal Nag (87, sitar maestro) • Alan Jones (80, F1 champion).", "संजित 'बंकर' रॉय (बेयरफुट कॉलेज, अजमेर) व नोबेल विजेता विलियम नॉर्डहॉस का निधन।", "Memoriam")
    )

    val importantDays: List<ImportantDayBadge> = listOf(
        ImportantDayBadge("01", "NOV", "World Vegan Day", "विश्व शाकाहारी दिवस", "Founded 1944 (UK)", "Promotes plant-based living & sustainability.", "पौध-आधारित आहार और पर्यावरण संरक्षण।"),
        ImportantDayBadge("03", "NOV", "Intl Day for Biosphere Reserves", "बायोस्फीयर रिज़र्व दिवस", "UNESCO MAB (797 sites)", "Observed across 145 countries.", "145 देशों में 797 बायोस्फीयर रिज़र्व।"),
        ImportantDayBadge("05", "NOV", "World Tsunami Awareness Day", "विश्व सुनामी जागरूकता दिवस", "Be Tsunami Ready: Resilience Starts with You", "Coordinated by UNDRR (11th observance).", "UNDRR द्वारा समन्वित।"),
        ImportantDayBadge("07", "NOV", "C.V. Raman Jayanti & Cancer Awareness", "सी.वी. रमन जयंती एवं कैंसर जागरूकता दिवस", "Birth anniv. 1888", "Also Infant Protection Day.", "नोबेल विजेता सर सी.वी. रमन की स्मृति।"),
        ImportantDayBadge("08", "NOV", "World Radiography Day", "विश्व रेडियोग्राफी दिवस", "Upholding Patient Safety", "Marks Röntgen's X-ray discovery (1895).", "रॉन्टजन की एक्स-रे खोज (1895)।"),
        ImportantDayBadge("09", "NOV", "National Legal Services Day", "राष्ट्रीय विधिक सेवा दिवस", "LSA Act 1987 (eff. 1995)", "Also National Entrepreneurship & World Freedom Day.", "निःशुल्क कानूनी सहायता जागरूकता।"),
        ImportantDayBadge("10", "NOV", "World Science Day for Peace", "शांति हेतु विश्व विज्ञान दिवस", "Common Ground Through Science Diplomacy", "Global science cooperation.", "विज्ञान कूटनीति को बढ़ावा।"),
        ImportantDayBadge("11", "NOV", "National Education Day", "राष्ट्रीय शिक्षा दिवस", "Maulana Abul Kalam Azad", "India's first Education Minister (since 2008).", "भारत के प्रथम शिक्षा मंत्री की जयंती।"),
        ImportantDayBadge("12", "NOV", "Public Service Broadcasting & Pneumonia Day", "लोक सेवा प्रसारण व निमोनिया दिवस", "A New Era of Pneumonia Control", "Gandhi's 1947 AIR broadcast.", "गांधीजी के 1947 आकाशवाणी प्रसारण की स्मृति।"),
        ImportantDayBadge("14", "NOV", "World Diabetes Day", "विश्व मधुमेह दिवस", "Early Action on Diabetes", "IDF & UN observance (since 2006).", "मधुमेह से शीघ्र बचाव जागरूकता।"),
        ImportantDayBadge("15", "NOV", "Jharkhand Foundation Day", "झारखंड स्थापना दिवस (जनजातीय गौरव दिवस)", "Formed 15 Nov 2000", "Also Birsa Munda birth anniversary.", "भगवान बिरसा मुंडा जयंती।"),
        ImportantDayBadge("19", "NOV", "World Toilet & Intl Men's Day", "विश्व शौचालय एवं अंतर्राष्ट्रीय पुरुष दिवस", "Sanitation & well-being", "Promotes safe sanitation worldwide.", "स्वच्छता एवं स्वास्थ्य जागरूकता।"),
        ImportantDayBadge("21", "NOV", "World Fisheries Day", "विश्व मत्स्य पालन दिवस", "Sustainable fisheries", "Supports coastal & fishing communities.", "संधारणीय मत्स्य पालन।"),
        ImportantDayBadge("26", "NOV", "Constitution Day of India", "भारतीय संविधान दिवस", "Adopted 26 Nov 1949", "Marks adoption of the Constitution of India.", "26 नवंबर 1949 को संविधान अंगीकृत।")
    )
}
