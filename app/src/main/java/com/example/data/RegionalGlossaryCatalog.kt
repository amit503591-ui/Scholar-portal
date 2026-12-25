package com.example.data

data class RegionalTerm(
    val english: String,
    val translated: String,
    val subject: String,
    val hint: String
)

data class RegionalLanguagePack(
    val code: String,
    val label: String,
    val nativeName: String,
    val stateGkHighlight: List<String>,
    val terms: List<RegionalTerm>
)

object RegionalGlossaryCatalog {

    val packs: List<RegionalLanguagePack> = listOf(
        RegionalLanguagePack(
            code = "mr",
            label = "Marathi",
            nativeName = "मराठी",
            stateGkHighlight = listOf(
                "MPSC Focus: Chhatrapati Shivaji Maharaj & Ashtapradhan council; social reformers Jyotirao Phule, Savitribai Phule, Dr. B.R. Ambedkar & Shahu Maharaj.",
                "Rivers & Geography: Godavari (origin Trimbakeshwar), Krishna (Mahabaleshwar), Western Ghats (Sahyadri), Lonar Crater Lake.",
                "National Parks: Tadoba-Andhari, Pench, Sanjay Gandhi, Navegaon-Nagzira, Gugamal."
            ),
            terms = listOf(
                RegionalTerm("Constitution", "राज्यघटना", "Polity", "Supreme law of India"),
                RegionalTerm("Fundamental Rights", "मूलभूत हक्क", "Polity", "Part III (Art 12–35)"),
                RegionalTerm("Inflation", "महागाई / चलनवाढ", "Economy", "Sustained price rise"),
                RegionalTerm("Photosynthesis", "प्रकाशसंश्लेषण", "Science", "Plant food synthesis"),
                RegionalTerm("Latitude", "अक्षांश", "Geography", "Angular distance north/south"),
                RegionalTerm("Parliament", "संसद", "Polity", "Lok Sabha, Rajya Sabha & President"),
                RegionalTerm("Soil Erosion", "मृदा धूप", "Geography", "Topsoil loss by wind/water"),
                RegionalTerm("Democracy", "लोकशाही", "Polity", "Rule by the people")
            )
        ),
        RegionalLanguagePack(
            code = "ta",
            label = "Tamil",
            nativeName = "தமிழ்",
            stateGkHighlight = listOf(
                "TNPSC Focus: Sangam Literature (Ettuthokai, Pattuppattu), Thirukkural ethics, Chola/Pandya/Pallava temple architecture.",
                "Rivers & Geography: Kaveri delta, Vaigai, Tamirabarani, Nilgiris (Doddabetta peak), Gulf of Mannar Biosphere Reserve.",
                "Key Reforms: Justice Party, Self-Respect Movement (Periyar), K. Kamaraj mid-day meal scheme."
            ),
            terms = listOf(
                RegionalTerm("Constitution", "அரசியலமைப்பு", "Polity", "Supreme law of India"),
                RegionalTerm("Fundamental Rights", "அடிப்படை உரிமைகள்", "Polity", "Part III (Art 12–35)"),
                RegionalTerm("Inflation", "பணவீக்கம்", "Economy", "Rise in price levels"),
                RegionalTerm("Photosynthesis", "ஒளிச்சேர்க்கை", "Science", "Light-driven food making"),
                RegionalTerm("Latitude", "அட்சரேகை", "Geography", "Horizontal map lines"),
                RegionalTerm("Parliament", "நாடாளுமன்றம்", "Polity", "Central legislature"),
                RegionalTerm("Biodiversity", "பல்லுயிர் பெருக்கம்", "Environment", "Variety of life"),
                RegionalTerm("Democracy", "மக்களாட்சி", "Polity", "Rule by the people")
            )
        ),
        RegionalLanguagePack(
            code = "te",
            label = "Telugu",
            nativeName = "తెలుగు",
            stateGkHighlight = listOf(
                "APPSC / TSPSC Focus: Satavahanas, Kakatiyas (Warangal, Ramappa Temple UNESCO), Vijayanagara Empire (Krishnadevaraya).",
                "Rivers & Geography: Godavari & Krishna basins, Nagarjuna Sagar, Polavaram, Kolleru & Pulicat lakes, Araku Valley.",
                "Culture & Reform: Kandukuri Veeresalingam, Kuchipudi dance, Bathukamma & Bonalu festivals."
            ),
            terms = listOf(
                RegionalTerm("Constitution", "రాజ్యాంగం", "Polity", "Supreme law of India"),
                RegionalTerm("Fundamental Rights", "ప్రాథమిక హక్కులు", "Polity", "Part III (Art 12–35)"),
                RegionalTerm("Inflation", "ద్రవ్యోల్బణం", "Economy", "Sustained rise in prices"),
                RegionalTerm("Photosynthesis", "కిరణజన్య సంయోగక్రియ", "Science", "Energy conversion in leaves"),
                RegionalTerm("Latitude", "అక్షాంశం", "Geography", "North-south coordinate"),
                RegionalTerm("Parliament", "పార్లమెంట్", "Polity", "Supreme law-making body"),
                RegionalTerm("Budget", "బడ్జెట్", "Economy", "Annual financial statement"),
                RegionalTerm("Democracy", "ప్రజాస్వామ్యం", "Polity", "Government by people")
            )
        ),
        RegionalLanguagePack(
            code = "bn",
            label = "Bengali",
            nativeName = "বাংলা",
            stateGkHighlight = listOf(
                "WBCS Focus: Bengal Renaissance (Raja Ram Mohan Roy, Ishwar Chandra Vidyasagar, Swami Vivekananda, Rabindranath Tagore).",
                "Rivers & Geography: Hooghly, Teesta, Damodar ('Sorrow of Bengal'), Sundarbans Mangrove UNESCO & Royal Bengal Tiger.",
                "History: Partition of Bengal (1905), Swadeshi Movement, Subhas Chandra Bose & INA."
            ),
            terms = listOf(
                RegionalTerm("Constitution", "সংবিধান", "Polity", "Supreme law of India"),
                RegionalTerm("Fundamental Rights", "মৌলিক অধিকার", "Polity", "Part III (Art 12–35)"),
                RegionalTerm("Inflation", "মুদ্রাস্ফীতি", "Economy", "General price rise"),
                RegionalTerm("Photosynthesis", "সালোকসংশ্লেষ", "Science", "Chlorophyll food synthesis"),
                RegionalTerm("Latitude", "অক্ষাংশ", "Geography", "Angular distance from equator"),
                RegionalTerm("Parliament", "সংসদ", "Polity", "Union legislature"),
                RegionalTerm("Delta", "বদ্বীপ", "Geography", "Sundarbans river delta"),
                RegionalTerm("Democracy", "গণতন্ত্র", "Polity", "Rule by citizens")
            )
        ),
        RegionalLanguagePack(
            code = "gu",
            label = "Gujarati",
            nativeName = "ગુજરાતી",
            stateGkHighlight = listOf(
                "GPSC Focus: Harappan sites (Lothal dockyard, Dholavira UNESCO), Mahatma Gandhi & Sardar Patel legacy, Bardoli Satyagraha.",
                "Wildlife & Geography: Gir National Park (Asiatic Lions), Great Rann of Kutch, longest coastline in India (~1,600 km).",
                "Rivers: Narmada (Sardar Sarovar), Tapi, Sabarmati, Mahi."
            ),
            terms = listOf(
                RegionalTerm("Constitution", "બંધારણ", "Polity", "Supreme law of India"),
                RegionalTerm("Fundamental Rights", "મૂળભૂત અધિકારો", "Polity", "Part III (Art 12–35)"),
                RegionalTerm("Inflation", "ફુગાવો / મોંઘવારી", "Economy", "Rising price index"),
                RegionalTerm("Photosynthesis", "પ્રકાશસંશ્લેષણ", "Science", "Sunlight to glucose"),
                RegionalTerm("Latitude", "અક્ષાંશ", "Geography", "Horizontal earth line"),
                RegionalTerm("Parliament", "સંસદ", "Polity", "Union legislature"),
                RegionalTerm("Coastline", "દરિયાકિનારો", "Geography", "Gujarat has the longest"),
                RegionalTerm("Democracy", "લોકશાહી", "Polity", "Rule of the people")
            )
        ),
        RegionalLanguagePack(
            code = "pa",
            label = "Punjabi",
            nativeName = "ਪੰਜਾਬੀ",
            stateGkHighlight = listOf(
                "PPSC Focus: Ten Sikh Gurus & Guru Granth Sahib, Ranjit Singh & Sikh Empire, Jallianwala Bagh (1919), Bhagat Singh.",
                "Rivers & Geography: Five rivers (Jhelum, Chenab, Ravi, Beas, Sutlej — Doabs), Bhakra Nangal Dam, Harike Wetland.",
                "Economy: Green Revolution epicenter (wheat & rice), Ludhiana & Jalandhar industrial belts."
            ),
            terms = listOf(
                RegionalTerm("Constitution", "ਸੰਵਿਧਾਨ", "Polity", "Supreme law of India"),
                RegionalTerm("Fundamental Rights", "ਮੌਲਿਕ ਅਧਿਕਾਰ", "Polity", "Part III (Art 12–35)"),
                RegionalTerm("Inflation", "ਮਹਿੰਗਾਈ", "Economy", "Rise in prices"),
                RegionalTerm("Photosynthesis", "ਪ੍ਰਕਾਸ਼ ਸੰਸ਼ਲੇਸ਼ਣ", "Science", "Food synthesis in plants"),
                RegionalTerm("Latitude", "ਅਕਸ਼ਾਂਸ਼", "Geography", "North-south coordinate"),
                RegionalTerm("Parliament", "ਸੰਸਦ", "Polity", "Union legislature"),
                RegionalTerm("Wetland", "ਜਲਗਾਹ", "Environment", "Harike / Ramsar sites"),
                RegionalTerm("Democracy", "ਲੋਕਤੰਤਰ", "Polity", "People's governance")
            )
        ),
        RegionalLanguagePack(
            code = "kn",
            label = "Kannada",
            nativeName = "ಕನ್ನಡ",
            stateGkHighlight = listOf(
                "KPSC Focus: Vijayanagara (Hampi UNESCO), Chalukyas of Badami, Hoysalas (Belur/Halebidu UNESCO), Basavanna & Vachana movement.",
                "Geography & Rivers: Kaveri, Tungabhadra, Krishna, Jog & Kunchikal Falls, Bandipur & Nagarhole Tiger Reserves.",
                "Industry: Bengaluru (Silicon Valley of India), ISRO HQ, Kolar Gold Fields history."
            ),
            terms = listOf(
                RegionalTerm("Constitution", "ಸಂವಿಧಾನ", "Polity", "Supreme law of India"),
                RegionalTerm("Fundamental Rights", "ಮೂಲಭೂತ ಹಕ್ಕುಗಳು", "Polity", "Part III (Art 12–35)"),
                RegionalTerm("Inflation", "ಹಣದುಬ್ಬರ", "Economy", "Sustained price rise"),
                RegionalTerm("Photosynthesis", "ದ್ಯುತಿ ಸಂಶ್ಲೇಷಣೆ", "Science", "Plant light synthesis"),
                RegionalTerm("Latitude", "ಅಕ್ಷಾಂಶ", "Geography", "Angular north-south line"),
                RegionalTerm("Parliament", "ಸಂಸತ್ತು", "Polity", "Central legislature"),
                RegionalTerm("Heritage", "ಪಾರಂಪರಿಕ ತಾಣ", "History", "Hampi / Pattadakal UNESCO"),
                RegionalTerm("Democracy", "ಪ್ರಜಾಪ್ರಭುತ್ವ", "Polity", "Government by people")
            )
        )
    )
}
