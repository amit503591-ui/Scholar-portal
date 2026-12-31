package com.example.data

import com.example.data.model.ExamFactTopic

data class BlisQa(
    val qEn: String,
    val qHi: String,
    val options: List<String>,
    val correctIndex: Int,
    val ansEn: String,
    val ansHi: String
)

data class BlisPaper(
    val id: String,
    val code: String,
    val type: String, // "Theory" or "Practical"
    val titleEn: String,
    val titleHi: String,
    val summaryEn: String,
    val summaryHi: String,
    val notes: List<Pair<String, String>>, // (English, Hindi)
    val snippetTitle: String = "",
    val snippet: String = "",
    val qas: List<BlisQa> = emptyList()
)

object VmouBlisCatalog {

    const val UNIVERSITY_TITLE = "Vardhman Mahaveer Open University (VMOU), Kota"
    const val PROGRAM_NOTE = "BLIS (Bachelor of Library & Information Science) — Complete BLIS-01 to BLIS-08 Bilingual Study Pack (Theory + Practical + Viva + TEE Pattern: Sec A Very Short / Sec B Short / Sec C Long)"

    val papers: List<BlisPaper> = listOf(
        BlisPaper(
            id = "vmou_blis_01",
            code = "BLIS-01",
            type = "Theory",
            titleEn = "Library and Society",
            titleHi = "पुस्तकालय एवं समाज",
            summaryEn = "Five Laws of Library Science (Dr. S.R. Ranganathan), types of libraries, library legislation in India/Rajasthan & associations.",
            summaryHi = "पुस्तकालय विज्ञान के पाँच सूत्र (रंगनाथन), पुस्तकालय प्रकार, अधिनियम एवं संघ।",
            notes = listOf(
                "Five Laws of Library Science (Dr. S.R. Ranganathan, 1931): (1) Books are for use, (2) Every reader his/her book, (3) Every book its reader, (4) Save the time of the reader, (5) The library is a growing organism." to "पुस्तकालय विज्ञान के पाँच सूत्र (1931): (1) पुस्तकें उपयोग के लिए हैं, (2) प्रत्येक पाठक को उसकी पुस्तक, (3) प्रत्येक पुस्तक को उसका पाठक, (4) पाठक का समय बचाएँ, (5) पुस्तकालय एक वर्धनशील संस्था है।",
                "Types of Libraries: Public (free access — e.g., RRRLF Kolkata 1972), Academic (School, College, University), Special (DRDO, BARC, Law), National (National Library of India, Kolkata — 1948 Act)." to "पुस्तकालय प्रकार: सार्वजनिक (RRRLF 1972), शैक्षणिक, विशिष्ट एवं राष्ट्रीय (राष्ट्रीय पुस्तकालय कोलकाता)।",
                "Library Legislation: First Indian state = Madras Public Libraries Act (1948). Rajasthan Public Libraries Act = 2006 (passed 2006). Delivery of Books Act = 1954 (amended 1956 for newspapers)." to "पुस्तकालय अधिनियम: प्रथम राज्य = मद्रास (1948)। राजस्थान सार्वजनिक पुस्तकालय अधिनियम = 2006। पुस्तक वितरण अधिनियम = 1954।"
            ),
            snippetTitle = "Key Associations & Dates",
            snippet = """
ILA  (Indian Library Association)   : 1933 (HQ: New Delhi)
IASLIC (Special Libraries)          : 1955 (HQ: Kolkata)
IFLA (International Federation)     : 1927 (HQ: The Hague)
RRRLF (Raja Rammohun Roy Lib Found) : 1972 (HQ: Kolkata)
            """.trimIndent(),
            qas = listOf(
                BlisQa(
                    "In which year was the Rajasthan Public Libraries Act enacted?",
                    "राजस्थान सार्वजनिक पुस्तकालय अधिनियम किस वर्ष लागू हुआ?",
                    listOf("1948", "1972", "2006", "2012"), 2,
                    "Rajasthan enacted its Public Libraries Act in 2006.",
                    "राजस्थान सार्वजनिक पुस्तकालय अधिनियम 2006 में पारित हुआ।"
                ),
                BlisQa(
                    "Which was the FIRST Indian state to enact a Public Libraries Act (1948)?",
                    "सार्वजनिक पुस्तकालय अधिनियम (1948) पारित करने वाला प्रथम भारतीय राज्य?",
                    listOf("Andhra Pradesh", "Madras (Tamil Nadu)", "Karnataka", "Maharashtra"), 1,
                    "Madras Public Libraries Act 1948 was championed by Dr. S.R. Ranganathan.",
                    "मद्रास सार्वजनिक पुस्तकालय अधिनियम 1948 प्रथम था।"
                )
            )
        ),
        BlisPaper(
            id = "vmou_blis_02",
            code = "BLIS-02",
            type = "Theory",
            titleEn = "Library Classification & Cataloguing (Theory)",
            titleHi = "पुस्तकालय वर्गीकरण एवं सूचीकरण (सिद्धान्त)",
            summaryEn = "Species of classification schemes, Five Fundamental Categories (PMEST), notation, normative principles, OPAC & metadata.",
            summaryHi = "वर्गीकरण पद्धतियाँ, पाँच मूलभूत श्रेणियाँ (PMEST), अंकन एवं सूचीकरण सिद्धान्त।",
            notes = listOf(
                "PMEST (Ranganathan's Five Fundamental Categories & Connecting Symbols): Personality (comma ,), Matter (semicolon ;), Energy (colon :), Space (dot .), Time (single inverted comma ')." to "PMEST एवं योजक चिह्न: व्यक्तित्व ( , ), पदार्थ ( ; ), ऊर्जा ( : ), स्थान ( . ), समय ( ' )।",
                "Modes of Subject Formation: Lamination, Loose Assemblage, Fission, Fusion, Distillation, Agglomeration, Cluster." to "विषय निर्माण की विधियाँ: पटलन, शिथिल समुच्चय, विखंडन, संलयन, आसवन, संचयन एवं पुंज।",
                "Three Planes of Work: Idea Plane → Verbal Plane → Notational Plane. Schemes: DDC (Melvil Dewey, 1876 — Enumerative/Almost-faceted), CC (Ranganathan, 1933 — Analytico-Synthetic), UDC (1905)." to "तीन धरातल: वैचारिक, शाब्दिक एवं अंकन धरातल। प्रमुख पद्धतियाँ: DDC (1876), CC (1933), UDC (1905)।"
            ),
            snippetTitle = "PMEST Symbols Mnemonic",
            snippet = """
P (Personality) ->  ,   (Comma)
M (Matter)      ->  ;   (Semicolon)
E (Energy)      ->  :   (Colon)
S (Space)       ->  .   (Dot)
T (Time)        ->  '   (Single Quote)
            """.trimIndent(),
            qas = listOf(
                BlisQa(
                    "In Colon Classification (CC), which connecting symbol represents the 'Energy' facet?",
                    "कोलन वर्गीकरण (CC) में 'ऊर्जा' (Energy) पक्ष का योजक चिह्न कौन-सा है?",
                    listOf(",", ";", ":", "."), 2,
                    "Colon (:) introduces Energy [E]; semicolon (;) is Matter; dot (.) is Space.",
                    "कोलन (:) ऊर्जा पक्ष [E] का योजक चिह्न है।"
                )
            )
        ),
        BlisPaper(
            id = "vmou_blis_03",
            code = "BLIS-03",
            type = "Practical",
            titleEn = "Library Classification (Practical)",
            titleHi = "पुस्तकालय वर्गीकरण (प्रायोगिक)",
            summaryEn = "Step-by-step Colon Classification (CC 6th Rev Ed) & DDC 19th Ed practical rules, Phase Relations & Common Isolates.",
            summaryHi = "CC 6वाँ संशोधित संस्करण एवं DDC 19वाँ संस्करण प्रायोगिक चरण, दशा संबंध व सामान्य एकल।",
            notes = listOf(
                "CC 6th Ed Steps: 1. Raw Title → 2. Expressive Title → 3. Kernel Title → 4. Analyzed Title (mark P/M/E/S/T) → 5. Transformed Title → 6. Title in Standard Terms → 7. Class Number." to "CC 6th चरण: कच्चा शीर्षक → स्पष्ट → मूल → विश्लेषित (PMEST) → रूपांतरित → मानक पद → वर्गांक।",
                "Common Isolates: ACI (Anteriorising — a=Bibliography, k=Encyclopedia, m=Periodical, n=Serial) & PCI (Posteriorising — Space/Time/Energy). Phase Relations: General, Bias, Comparison, Difference, Influencing." to "सामान्य एकल: ACI (पूर्ववर्ती: a, k, m, n) व PCI (परवर्ती)। दशा संबंध: सामान्य, झुकाव, तुलना, अंतर, प्रभाव।",
                "DDC 19th Ed (7 Tables): T1 Standard Subdivisions, T2 Areas/Geographic, T3 Literature Subdivisions, T4 Languages, T5 Racial/Ethnic, T6 Languages, T7 Persons. Minimum 3-digit base class number (e.g., 020 = Library Science)." to "DDC 19th (7 तालिकाएँ): T1 मानक उपविभाजन, T2 भौगोलिक क्षेत्र। न्यूनतम 3 अंक (जैसे 020 = पुस्तकालय विज्ञान)।"
            ),
            snippetTitle = "Sample Practical Class Numbers",
            snippet = """
CC  : History of India up to 1947 -> V44'N47
CC  : Encyclopedia of Physics     -> Ck
DDC : Library & Info Science      -> 020
DDC : History of India            -> 954
            """.trimIndent(),
            qas = listOf(
                BlisQa(
                    "In DDC 19th Edition, which main class range represents Library & Information Science?",
                    "DDC 19वें संस्करण में पुस्तकालय एवं सूचना विज्ञान का मुख्य वर्ग कौन-सा है?",
                    listOf("020", "100", "300", "620"), 0,
                    "000–099 is Generalities; 020 specifically covers Library & Information Science.",
                    "020 पुस्तकालय एवं सूचना विज्ञान के लिए निर्धारित है।"
                )
            )
        ),
        BlisPaper(
            id = "vmou_blis_04",
            code = "BLIS-04",
            type = "Practical",
            titleEn = "Library Cataloguing (Practical)",
            titleHi = "पुस्तकालय सूचीकरण (प्रायोगिक)",
            summaryEn = "CCC (5th Ed) & AACR-2R Main Entry, Added Entries, Tracing, Call Number & ISBD punctuation rules.",
            summaryHi = "CCC (5वाँ संस्करण) व AACR-2R मुख्य प्रविष्टि, सहायक प्रविष्टियाँ, संकेत एवं विराम चिह्न नियम।",
            notes = listOf(
                "CCC (Classified Catalogue Code, 5th Ed) Main Entry Sections: 1. Leading Section (Call Number), 2. Heading Section (Author), 3. Title Section, 4. Note Section, 5. Accession Number, 6. Tracing (on back of card)." to "CCC मुख्य प्रविष्टि अनुभाग: अग्र (वर्गांक), शीर्षक (लेखक), आख्या, टिप्पणी, परिग्रहण संख्या एवं संकेत (पीछे)।",
                "AACR-2R (1988) 8 Areas of Bibliographic Description: Title & statement of responsibility / Edition / Material specific / Publication / Physical desc / Series / Note / Standard number (ISBN)." to "AACR-2R के 8 क्षेत्र: आख्या/उत्तरदायित्व, संस्करण, प्रकाशन, भौतिक विवरण, माला, टिप्पणी, ISBN।",
                "Standard Card Size: 12.5 cm × 7.5 cm (5 in × 3 in) — 1st indention 8 spaces, 2nd indention 12 spaces (imaginary lines)." to "मानक सूची पत्रक आकार: 12.5 × 7.5 सेमी (5 × 3 इंच)।"
            ),
            snippetTitle = "AACR-2R ISBD Punctuation Symbols",
            snippet = """
Title : Subtitle / Author
Edition . - Place : Publisher, Year.
Pages p. : ill. ; Height cm. - (Series)
ISBN x-xxx-xxxxx-x
            """.trimIndent(),
            qas = listOf(
                BlisQa(
                    "What is the standard international dimension of a library catalogue card?",
                    "पुस्तकालय सूची पत्रक (Catalogue Card) का मानक आकार क्या होता है?",
                    listOf("10 × 6 cm", "12.5 × 7.5 cm", "15 × 10 cm", "20 × 12 cm"), 1,
                    "12.5 cm × 7.5 cm (5 inches × 3 inches) is the universal standard.",
                    "12.5 सेमी × 7.5 सेमी (5 × 3 इंच) मानक आकार है।"
                )
            )
        ),
        BlisPaper(
            id = "vmou_blis_05",
            code = "BLIS-05",
            type = "Theory",
            titleEn = "Library Management",
            titleHi = "पुस्तकालय प्रबंधन",
            summaryEn = "POSDCORB principles, acquisition, technical processing, circulation (Brown/Newark), stock verification & budgeting.",
            summaryHi = "POSDCORB, अर्जन, तकनीकी प्रक्रिया, परिसंचरण (ब्राउन/नेवार्क), भंडार सत्यापन एवं बजट।",
            notes = listOf(
                "POSDCORB (Luther Gulick, 1937): Planning, Organizing, Staffing, Directing, Coordinating, Reporting, Budgeting. Henri Fayol's 14 Principles of Management." to "POSDCORB (लूथर गुलिक 1937): नियोजन, संगठन, नियुक्ति, निर्देशन, समन्वय, प्रतिवेदन, बजट।",
                "Circulation Systems: Browne Charging System (1912 — reader pockets/tickets, fast for small/medium libraries) & Newark Charging System (book cards + date slip, used in larger libraries)." to "परिसंचरण प्रणाली: ब्राउन प्रणाली (पाठक टिकट) एवं नेवार्क प्रणाली (बुक कार्ड + तिथि पर्ची)।",
                "Budgeting Methods: Line-Item, Formula, Programme, PPBS (Planning Programming Budgeting System), Zero-Based Budgeting (ZBB — Peter Pyhrr)." to "बजट विधियाँ: मद-वार, सूत्र, कार्यक्रम, PPBS एवं शून्य-आधारित बजट (ZBB — पीटर पायर)।"
            ),
            qas = listOf(
                BlisQa(
                    "Who coined the famous management acronym 'POSDCORB'?",
                    "प्रसिद्ध प्रबंधन सूत्र 'POSDCORB' किसने दिया?",
                    listOf("Henri Fayol", "F.W. Taylor", "Luther Gulick", "Melvil Dewey"), 2,
                    "Luther Gulick introduced POSDCORB in 1937 for public administration & management.",
                    "लूथर गुलिक ने 1937 में POSDCORB सूत्र दिया।"
                )
            )
        ),
        BlisPaper(
            id = "vmou_blis_06",
            code = "BLIS-06",
            type = "Theory",
            titleEn = "Information Sources",
            titleHi = "सूचना स्रोत",
            summaryEn = "Primary, Secondary & Tertiary sources (Grogan/Hanson), Reference tools (encyclopedias, dictionaries, directories, maps).",
            summaryHi = "प्राथमिक, द्वितीयक एवं तृतीयक सूचना स्रोत तथा संदर्भ ग्रंथ।",
            notes = listOf(
                "Three Documentary Categories (Denis Grogan): PRIMARY (original: journals, patents, theses, standards, diaries) • SECONDARY (compiled: encyclopedias, indexes, abstracts, textbooks, bibliographies) • TERTIARY (guides to sources: bibliography of bibliographies, directories of libraries, guides to literature)." to "प्राथमिक (शोध पत्र, पेटेंट, शोध प्रबंध), द्वितीयक (विश्वकोश, सारकरण, पाठ्यपुस्तक), तृतीयक (ग्रंथसूचियों की ग्रंथसूची, निर्देशिका)।",
                "Ready Reference Tools: Dictionaries, Encyclopedias (Britannica, Hindi Vishwakosh), Yearbooks (Statesman's Yearbook, India Reference Annual), Almanacs, Gazetteers, Biographical sources (Who's Who)." to "संदर्भ ग्रंथ: शब्दकोश, विश्वकोश, वार्षिकी (इंडिया ईयर बुक), पंचांग, गज़ेटियर व जीवनी कोश।"
            ),
            qas = listOf(
                BlisQa(
                    "A Doctoral Thesis / Dissertation is classified as which type of information source?",
                    "शोध-प्रबंध (Thesis/Dissertation) किस श्रेणी का सूचना स्रोत है?",
                    listOf("Primary Source", "Secondary Source", "Tertiary Source", "Non-documentary"), 0,
                    "Theses present original first-hand research findings, making them Primary Sources.",
                    "शोध-प्रबंध में मौलिक शोध होता है, अतः यह प्राथमिक स्रोत है।"
                )
            )
        ),
        BlisPaper(
            id = "vmou_blis_07",
            code = "BLIS-07",
            type = "Theory",
            titleEn = "Reference and Information Services",
            titleHi = "संदर्भ एवं सूचना सेवाएँ",
            summaryEn = "Ready vs Long-range reference, CAS, SDI (H.P. Luhn), Bibliographic/Indexing/Abstracting services & user education.",
            summaryHi = "त्वरित व दीर्घकालीन संदर्भ सेवा, CAS, SDI (H.P. Luhn) एवं अनुक्रमणिका/सारकरण सेवा।",
            notes = listOf(
                "Reference Service Types: Ready Reference (short fact, quick answer in minutes) vs Long-Range Reference (in-depth research, multiple sources). Initiated by Samuel Swett Green (1876)." to "संदर्भ सेवा: त्वरित (तुरंत तथ्यात्मक उत्तर) व दीर्घकालीन (गहन शोध)। प्रारंभ: सैमुअल ग्रीन (1876)।",
                "CAS vs SDI: CAS (Current Awareness Service) keeps ALL users updated on latest arrivals/contents; SDI (Selective Dissemination of Information, coined by Hans Peter Luhn 1958) matches document profiles to individual user interest profiles." to "CAS (सामयिक जागरूकता सेवा) सभी पाठकों हेतु; SDI (चयनात्मक सूचना प्रसार — H.P. Luhn 1958) व्यक्तिगत प्रोफाइल आधारित।",
                "Document Delivery & Translation Services: INSDOC (now NIScPR), DESIDOC (DRDO), NASSDOC (ICSSR)." to "प्रलेखन केंद्र: NIScPR (पूर्व INSDOC), DESIDOC (रक्षा), NASSDOC (सामाजिक विज्ञान)।"
            ),
            qas = listOf(
                BlisQa(
                    "Who conceptualized the 'Selective Dissemination of Information (SDI)' service in 1958?",
                    "1958 में 'चयनात्मक सूचना प्रसार (SDI)' सेवा की अवधारणा किसने दी?",
                    listOf("S.R. Ranganathan", "H.P. Luhn", "Derek Austin", "Eugene Garfield"), 1,
                    "Hans Peter Luhn (IBM) introduced SDI using computer matching of user & document profiles.",
                    "IBM के हंस पीटर लुहन (H.P. Luhn) ने SDI विकसित किया।"
                )
            )
        ),
        BlisPaper(
            id = "vmou_blis_08",
            code = "BLIS-08",
            type = "Theory",
            titleEn = "Computer: Basics and Applications",
            titleHi = "कम्प्यूटर : आधार एवं अनुप्रयोग",
            summaryEn = "Hardware/Software, OS, MS Office, Library Automation (SOUL 3.0, KOHA), MARC-21, Z39.50, RFID & INFLIBNET/DELNET.",
            summaryHi = "हार्डवेयर/सॉफ्टवेयर, पुस्तकालय स्वचालन (SOUL, KOHA), MARC-21, RFID व नेटवर्किंग।",
            notes = listOf(
                "Library Automation Software: KOHA (first open-source ILS, New Zealand 1999), SOUL 3.0 (INFLIBNET, Ahmedabad — modules: Acquisition, Catalogue, Circulation, OPAC, Serials, Admin), DSpace (digital repository, MIT), Greenstone." to "पुस्तकालय सॉफ्टवेयर: KOHA (ओपन सोर्स 1999), SOUL 3.0 (INFLIBNET अहमदाबाद), DSpace (डिजिटल रिपोजिटरी)।",
                "Metadata & Standards: MARC-21 (bibliographic exchange), Z39.50 (information retrieval protocol), ISO 2709, Dublin Core (15 elements), Barcode & RFID (anti-theft + fast self-checkout)." to "मानक: MARC-21, Z39.50, ISO 2709, डबलिन कोर (15 तत्व), बारकोड व RFID।",
                "Library Networks in India: INFLIBNET (Gandhinagar, 1991 — Shodhganga, e-ShodhSindhu), DELNET (New Delhi, 1988 — ILL), NICNET, ERNET." to "पुस्तकालय नेटवर्क: INFLIBNET (गांधीनगर 1991), DELNET (दिल्ली 1988), शोधगंगा व ई-शोधसिंधु।"
            ),
            qas = listOf(
                BlisQa(
                    "Which Integrated Library System (ILS) software was developed by INFLIBNET Centre?",
                    "INFLIBNET केंद्र द्वारा कौन-सा पुस्तकालय स्वचालन सॉफ्टवेयर विकसित किया गया?",
                    listOf("KOHA", "SOUL", "DSpace", "Greenstone"), 1,
                    "SOUL (Software for University Libraries) is developed by INFLIBNET, Gandhinagar.",
                    "SOUL सॉफ्टवेयर INFLIBNET द्वारा विकसित किया गया है।"
                )
            )
        )
    )

    val asExamFactTopics: List<ExamFactTopic> by lazy {
        papers.map { p ->
            ExamFactTopic(
                id = p.id,
                subject = "Static GK",
                topic = "VMOU Kota ${p.code}: ${p.titleEn}",
                level = "State",
                examTags = listOf("VMOU Kota", "BLIS", p.code, p.type),
                facts = listOf(p.summaryEn) + p.notes.map { (en, hi) -> "$en | हिंदी: $hi" }
            )
        }
    }
}
