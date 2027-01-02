package com.example.data

/**
 * Extended multi-year solved previous-year papers for:
 * 1. VMOU Kota PGDCA (PGDCA-101 to PGDCA-107 Practical, 2022–2025 TEE)
 * 2. VGU Online PGDCA (Vivekananda Global University Online, 2023 & 2025 TEE)
 * 3. VMOU Kota BLIS (BLIS-01 to BLIS-08, Dec 2022 / June 2023 / June 2025 TEE)
 *
 * Includes official university PDF archive portal links (zero Firebase dependency).
 */
data class UniversityPortalLink(
    val label: String,
    val url: String
)

object VmouVguExtendedOldPapersCatalog {

    val pgdcaPortals: List<UniversityPortalLink> = listOf(
        UniversityPortalLink("VMOU Old Papers PDF", "https://www.vmou.ac.in/oldqpaper"),
        UniversityPortalLink("VMOU OneView Portal", "https://online.vmou.ac.in/StudentPortal.aspx"),
        UniversityPortalLink("VGU Online Portal", "https://onlinevgu.com"),
        UniversityPortalLink("VGU Jaipur Official", "https://www.vgu.ac.in")
    )

    val blisPortals: List<UniversityPortalLink> = listOf(
        UniversityPortalLink("VMOU Old Papers PDF", "https://www.vmou.ac.in/oldqpaper"),
        UniversityPortalLink("VMOU OneView Portal", "https://online.vmou.ac.in/StudentPortal.aspx"),
        UniversityPortalLink("VMOU BLIS Syllabus", "https://www.vmou.ac.in")
    )

    // ==================== VMOU KOTA PGDCA (7 SOLVED PAPERS: 2022–2025) ====================
    val vmouPgdcaOldPapers: List<SolvedOldPaper> = listOf(
        SolvedOldPaper(
            id = "old_vmou_pgdca_101",
            track = OldPaperTrack.PGDCA,
            examGroup = "VMOU PGDCA",
            titleEn = "VMOU PGDCA-101: Computer Fundamentals & PC Software — TEE Solved",
            titleHi = "VMOU PGDCA-101: कंप्यूटर मूल बातें एवं पीसी सॉफ्टवेयर — हल पत्र",
            yearAndShift = "June 2024 • VMOU Kota TEE",
            durationAndMarks = "70 Marks • 3 Hrs • Sec A/B/C",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Sec A", "Which unit performs arithmetic and logical comparisons inside the CPU?", "CPU के अंदर अंकगणितीय व तार्किक गणनाएँ कौन-सी इकाई करती है?", listOf("CU", "ALU", "Registers", "Cache"), listOf("CU", "ALU", "रजिस्टर", "कैश"), 1, "ALU (Arithmetic Logic Unit) executes calculations & comparisons; CU directs control signals.", "ALU गणनाएँ व तुलनाएँ करता है; CU नियंत्रण संकेत देता है।"),
                SolvedOldPaperQuestion(2, "Sec B • Short Answer", "Explain primary vs secondary memory with volatile and non-volatile examples.", "प्राथमिक एवं द्वितीयक मेमोरी में अंतर (वोलेटाइल व नॉन-वोलेटाइल उदाहरण सहित) लिखिए।", solutionEn = "Primary (Main): Directly accessed by CPU, faster, limited size. RAM (DRAM/SRAM) is volatile; ROM/PROM/EPROM are non-volatile.\nSecondary (Auxiliary): Persistent mass storage, slower per byte. Examples: SSD, HDD, Optical DVD, USB flash drive.", solutionHi = "प्राथमिक मेमोरी सीधे CPU द्वारा प्रयुक्त होती है (तेज़, सीमित): RAM (अस्थायी/वोलेटाइल) व ROM (स्थायी)। द्वितीयक मेमोरी स्थायी भंडारण है: SSD, HDD, DVD, पेनड्राइव।"),
                SolvedOldPaperQuestion(3, "Sec C • Long Answer", "Describe MS Word Mail Merge, MS Excel Lookup functions, and MS PowerPoint Slide Master.", "MS Word मेल मर्ज, Excel Lookup फ़ंक्शन व PowerPoint स्लाइड मास्टर समझाइए।", solutionEn = "Mail Merge links a template document to an Excel/CSV recipient list to generate personalized letters/labels.\nVLOOKUP/XLOOKUP searches a key value in a table and returns matching column data.\nSlide Master enforces uniform fonts, logos, headers/footers, and colors across every slide in a presentation.", solutionHi = "मेल मर्ज: एक पत्र टेम्पलेट को प्राप्तकर्ता सूची से जोड़कर अनेक व्यक्तिगत पत्र बनाना। VLOOKUP/XLOOKUP: तालिका से मान खोजना। स्लाइड मास्टर: सभी स्लाइडों पर एक समान फ़ॉन्ट, लोगो व थीम लागू करना।")
            )
        ),
        SolvedOldPaper(
            id = "old_vmou_pgdca_102",
            track = OldPaperTrack.PGDCA,
            examGroup = "VMOU PGDCA",
            titleEn = "VMOU PGDCA-102: Operating Systems (DOS, Windows & Linux) — TEE Solved",
            titleHi = "VMOU PGDCA-102: ऑपरेटिंग सिस्टम (DOS, Windows, Linux) — हल पत्र",
            yearAndShift = "Dec 2023 • VMOU Kota TEE",
            durationAndMarks = "70 Marks • 3 Hrs • Sec A/B/C",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Sec A", "Which Linux command displays the current working directory?", "Linux में वर्तमान निर्देशिका (directory) दिखाने की कमांड कौन-सी है?", listOf("ls", "pwd", "cd", "chmod"), listOf("ls", "pwd", "cd", "chmod"), 1, "pwd = Print Working Directory; ls lists files; chmod changes permissions.", "pwd = वर्तमान कार्यरत निर्देशिका; ls = फाइल सूची; chmod = अनुमति बदलना।"),
                SolvedOldPaperQuestion(2, "Sec B • Short Answer", "Differentiate between Internal and External DOS commands with 4 examples each.", "आंतरिक (Internal) व बाह्य (External) DOS कमांड में 4-4 उदाहरण सहित अंतर लिखिए।", solutionEn = "Internal (built into COMMAND.COM): DIR, CLS, COPY, MD, RD, DEL, DATE.\nExternal (separate executable files on disk): FORMAT, CHKDSK, XCOPY, ATTRIB, FDISK, TREE.", solutionHi = "आंतरिक कमांड (COMMAND.COM में निहित): DIR, CLS, COPY, MD, DEL। बाह्य कमांड (अलग फाइलें): FORMAT, CHKDSK, XCOPY, ATTRIB, TREE।"),
                SolvedOldPaperQuestion(3, "Sec C • Long Answer", "Explain Process Scheduling algorithms (FCFS, SJF, Round Robin) and Deadlock conditions.", "प्रोसेस शेड्यूलिंग (FCFS, SJF, Round Robin) और डेडलॉक की 4 शर्तें समझाइए।", solutionEn = "FCFS runs jobs in arrival order (convoy effect possible). SJF chooses shortest burst time (optimal average wait). Round Robin assigns equal time quantum (best for interactive systems).\nCoffman's 4 deadlock conditions: Mutual Exclusion, Hold and Wait, No Preemption, Circular Wait.", solutionHi = "FCFS: आगमन क्रम में। SJF: सबसे छोटे कार्य को पहले। Round Robin: समान समय क्वांटम।\nडेडलॉक की 4 शर्तें: Mutual Exclusion, Hold and Wait, No Preemption, Circular Wait।")
            )
        ),
        SolvedOldPaper(
            id = "old_vmou_pgdca_103",
            track = OldPaperTrack.PGDCA,
            examGroup = "VMOU PGDCA",
            titleEn = "VMOU PGDCA-103: Programming in C — TEE Solved",
            titleHi = "VMOU PGDCA-103: C भाषा में प्रोग्रामिंग — हल पत्र",
            yearAndShift = "June 2023 • VMOU Kota TEE",
            durationAndMarks = "70 Marks • 3 Hrs • Sec A/B/C",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Sec A", "Which operator returns the memory address of a variable in C?", "C भाषा में किसी वेरिएबल का मेमोरी पता कौन-सा ऑपरेटर देता है?", listOf("*", "&", "->", "%"), listOf("*", "&", "->", "%"), 1, "'&' is address-of operator; '*' is dereference/indirection operator.", "'&' एड्रेस-ऑफ ऑपरेटर है; '*' डीरेफरेंस ऑपरेटर है।"),
                SolvedOldPaperQuestion(2, "Sec C • Program", "Write a C program to check whether a number is Palindrome using a while loop.", "C भाषा में while लूप की सहायता से पैलिंड्रोम संख्या जाँचने का प्रोग्राम लिखिए।", solutionEn = "Reverse the digits using %10 and /10, then compare reversed number with the original saved value.", solutionHi = "%10 व /10 से अंकों को उल्टा करके मूल संख्या से तुलना करें।", codeSnippet = "#include <stdio.h>\nint main() {\n    int n, orig, rev = 0;\n    scanf(\"%d\", &n);\n    orig = n;\n    while (n > 0) {\n        rev = rev * 10 + (n % 10);\n        n /= 10;\n    }\n    printf(orig == rev ? \"Palindrome\" : \"Not Palindrome\");\n    return 0;\n}")
            )
        ),
        SolvedOldPaper(
            id = "old_vmou_pgdca_104",
            track = OldPaperTrack.PGDCA,
            examGroup = "VMOU PGDCA",
            titleEn = "VMOU PGDCA-104: DBMS, SQL & RDBMS — TEE Solved",
            titleHi = "VMOU PGDCA-104: DBMS, SQL व RDBMS — हल पत्र",
            yearAndShift = "Dec 2022 • VMOU Kota TEE",
            durationAndMarks = "70 Marks • 3 Hrs • Sec A/B/C",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Sec A", "Which key uniquely identifies a tuple and cannot contain NULL values?", "कौन-सी कुंजी पंक्ति को अद्वितीय रूप से पहचानती है और NULL नहीं ले सकती?", listOf("Foreign Key", "Primary Key", "Alternate Key", "Composite Non-key"), listOf("फॉरेन की", "प्राइमरी की", "अल्टरनेट की", "कंपोजिट"), 1, "Primary Key enforces Entity Integrity (UNIQUE + NOT NULL).", "प्राइमरी की Entity Integrity (अद्वितीय + NOT NULL) सुनिश्चित करती है।"),
                SolvedOldPaperQuestion(2, "Sec B • Short Answer", "Explain ER Diagram symbols and 1NF, 2NF, 3NF normalization.", "ER आरेख के प्रतीक एवं 1NF, 2NF, 3NF नॉर्मलाइज़ेशन समझाइए।", solutionEn = "ER symbols: Rectangle = Entity, Oval = Attribute, Diamond = Relationship, Underlined Oval = Key.\n1NF: Atomic values (no repeating groups). 2NF: Full functional dependency on PK. 3NF: No transitive dependency (non-key → non-key removed).", solutionHi = "ER प्रतीक: आयत = Entity, अंडाकार = Attribute, हीरा = Relationship।\n1NF: परमाणु मान। 2NF: आंशिक निर्भरता समाप्त। 3NF: संक्रामक निर्भरता समाप्त।")
            )
        ),
        SolvedOldPaper(
            id = "old_vmou_pgdca_105",
            track = OldPaperTrack.PGDCA,
            examGroup = "VMOU PGDCA",
            titleEn = "VMOU PGDCA-105: Internet, Web Design (HTML/CSS/JS) — TEE Solved",
            titleHi = "VMOU PGDCA-105: इंटरनेट एवं वेब डिज़ाइन (HTML/CSS/JS) — हल पत्र",
            yearAndShift = "June 2025 • VMOU Kota TEE",
            durationAndMarks = "70 Marks • 3 Hrs • Sec A/B/C",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Sec A", "Which protocol securely encrypts web traffic over port 443?", "पोर्ट 443 पर वेब ट्रैफ़िक को सुरक्षित रूप से कौन-सा प्रोटोकॉल एन्क्रिप्ट करता है?", listOf("HTTP", "FTP", "HTTPS", "SMTP"), listOf("HTTP", "FTP", "HTTPS", "SMTP"), 2, "HTTPS uses TLS/SSL encryption on TCP port 443 (HTTP uses 80).", "HTTPS पोर्ट 443 पर TLS/SSL एन्क्रिप्शन का उपयोग करता है।"),
                SolvedOldPaperQuestion(2, "Sec B • Short Answer", "Write an HTML table showing 2 students with borders, heading row, and CSS styling.", "CSS स्टाइलिंग व बॉर्डर सहित 2 छात्रों की HTML तालिका लिखिए।", solutionEn = "Use <table>, <thead>, <tr>, <th> for headers and <td> for cells with border-collapse: collapse.", solutionHi = "<table>, <tr>, <th>, <td> टैग और border-collapse CSS गुण का उपयोग करें।", codeSnippet = "<table style=\"border-collapse:collapse; width:100%\">\n  <tr><th style=\"border:1px solid #333\">Roll</th><th style=\"border:1px solid #333\">Name</th></tr>\n  <tr><td style=\"border:1px solid #333\">101</td><td style=\"border:1px solid #333\">Asha</td></tr>\n  <tr><td style=\"border:1px solid #333\">102</td><td style=\"border:1px solid #333\">Rohan</td></tr>\n</table>")
            )
        ),
        SolvedOldPaper(
            id = "old_vmou_pgdca_106",
            track = OldPaperTrack.PGDCA,
            examGroup = "VMOU PGDCA",
            titleEn = "VMOU PGDCA-106: System Analysis & Design / DFD — TEE Solved",
            titleHi = "VMOU PGDCA-106: सिस्टम विश्लेषण एवं डिज़ाइन (SAD) — हल पत्र",
            yearAndShift = "Dec 2024 • VMOU Kota TEE",
            durationAndMarks = "70 Marks • 3 Hrs • Sec A/B/C",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "Sec B • Short Answer", "Explain all phases of SDLC and compare Waterfall vs Spiral models.", "SDLC के सभी चरण बताकर Waterfall और Spiral मॉडल की तुलना कीजिए।", solutionEn = "SDLC phases: Feasibility Study → Requirements Analysis → Design → Coding → Testing → Deployment → Maintenance.\nWaterfall is linear/sequential (best for fixed requirements). Spiral is iterative & risk-driven (best for large evolving projects).", solutionHi = "SDLC चरण: संभाव्यता → आवश्यकता → डिज़ाइन → कोडिंग → परीक्षण → तैनाती → रखरखाव।\nWaterfall रैखिक है; Spiral आवर्ती व जोखिम-आधारित है।")
            )
        ),
        SolvedOldPaper(
            id = "old_vmou_pgdca_107_lab",
            track = OldPaperTrack.PGDCA,
            examGroup = "VMOU PGDCA",
            titleEn = "VMOU PGDCA-107: Practical Lab (C + SQL + HTML + Office) — Solved",
            titleHi = "VMOU PGDCA-107: प्रायोगिक परीक्षा व वाइवा — हल पत्र",
            yearAndShift = "2024–2025 • Practical TEE",
            durationAndMarks = "100 Marks • Lab + Viva",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "Viva • SQL", "Differentiate DELETE, TRUNCATE, and DROP commands in SQL.", "SQL में DELETE, TRUNCATE एवं DROP कमांड में अंतर बताइए।", solutionEn = "DELETE (DML): Removes selected rows via WHERE; rollback possible.\nTRUNCATE (DDL): Removes ALL rows fast, resets identity, retains table schema.\nDROP (DDL): Permanently deletes the entire table schema and data.", solutionHi = "DELETE (DML): शर्त के साथ पंक्तियाँ हटाता है (रोलबैक संभव)। TRUNCATE (DDL): सभी पंक्तियाँ तेज़ी से हटाता है (ढाँचा सुरक्षित)। DROP (DDL): संपूर्ण तालिका समाप्त करता है।")
            )
        )
    )

    // ==================== VGU ONLINE PGDCA EXTRA ARCHIVE (6 SOLVED PAPERS: 2023 & 2025) ====================
    val vguPgdcaExtraOldPapers: List<SolvedOldPaper> = listOf(
        SolvedOldPaper(
            id = "old_vgu_pgdca_2025_it",
            track = OldPaperTrack.PGDCA,
            examGroup = "VGU Online",
            titleEn = "VGU Online PGDCA: IT & Digital Systems — Solved TEE",
            titleHi = "VGU ऑनलाइन PGDCA: IT व डिजिटल सिस्टम — हल परीक्षा पत्र",
            yearAndShift = "Jan 2025 • VGU Online TEE",
            durationAndMarks = "70 Marks • 3 Hrs • Part A + B",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Part A", "Which cloud model provides ready-to-use apps like Google Docs & Microsoft 365 over the internet?", "इंटरनेट पर तैयार ऐप (जैसे Google Docs) कौन-सा क्लाउड मॉडल देता है?", listOf("IaaS", "PaaS", "SaaS", "DaaS"), listOf("IaaS", "PaaS", "SaaS", "DaaS"), 2, "SaaS = Software as a Service; PaaS = Platform; IaaS = Infrastructure.", "SaaS = सॉफ्टवेयर ऐज़ ए सर्विस; PaaS = प्लेटफ़ॉर्म; IaaS = इन्फ़्रास्ट्रक्चर।"),
                SolvedOldPaperQuestion(2, "Long Answer • Part B", "Explain Cloud Computing service models (IaaS, PaaS, SaaS) and Cyber Security threats.", "क्लाउड कंप्यूटिंग के मॉडल (IaaS, PaaS, SaaS) एवं साइबर खतरों को समझाइए।", solutionEn = "IaaS (rent virtual servers/storage: AWS EC2), PaaS (dev/runtime platform: App Engine, Heroku), SaaS (end-user web apps: Gmail, Canva).\nMajor threats: Phishing, Ransomware, DDoS, SQL Injection, Man-in-the-Middle. Mitigations: 2FA, TLS/HTTPS, regular backups, parameterized queries.", solutionHi = "IaaS: वर्चुअल सर्वर व स्टोरेज। PaaS: ऐप विकास प्लेटफ़ॉर्म। SaaS: तैयार वेब ऐप।\nप्रमुख खतरे: फ़िशिंग, रैनसमवेयर, DDoS, SQL इंजेक्शन। बचाव: 2FA, HTTPS, नियमित बैकअप।")
            )
        ),
        SolvedOldPaper(
            id = "old_vgu_pgdca_2025_dbms",
            track = OldPaperTrack.PGDCA,
            examGroup = "VGU Online",
            titleEn = "VGU Online PGDCA: DBMS & SQL Queries — Solved TEE",
            titleHi = "VGU ऑनलाइन PGDCA: DBMS एवं SQL क्वेरी — हल पत्र",
            yearAndShift = "Jan 2025 • VGU Online TEE",
            durationAndMarks = "70 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Part A", "Which SQL clause filters aggregated groups produced by GROUP BY?", "GROUP BY के बाद समूहित परिणामों को कौन-सा क्लॉज़ फ़िल्टर करता है?", listOf("WHERE", "HAVING", "ORDER BY", "DISTINCT"), listOf("WHERE", "HAVING", "ORDER BY", "DISTINCT"), 1, "WHERE filters rows before grouping; HAVING filters groups after aggregation.", "WHERE समूह से पहले पंक्तियाँ और HAVING समूह के बाद परिणाम फ़िल्टर करता है।"),
                SolvedOldPaperQuestion(2, "Long Answer • SQL", "Write SQL to find departments having more than 5 employees along with average salary.", "5 से अधिक कर्मचारियों वाले विभागों व औसत वेतन की SQL क्वेरी लिखिए।", solutionEn = "Combine GROUP BY dept_id with HAVING COUNT(*) > 5 and AVG(salary).", solutionHi = "GROUP BY व HAVING COUNT(*) > 5 का उपयोग करें।", codeSnippet = "SELECT dept_id, COUNT(*) AS emp_cnt, AVG(salary) AS avg_sal\nFROM Employees\nGROUP BY dept_id\nHAVING COUNT(*) > 5\nORDER BY avg_sal DESC;")
            )
        ),
        SolvedOldPaper(
            id = "old_vgu_pgdca_2023_c",
            track = OldPaperTrack.PGDCA,
            examGroup = "VGU Online",
            titleEn = "VGU Online PGDCA: C Programming & Pointers — Solved TEE",
            titleHi = "VGU ऑनलाइन PGDCA: C प्रोग्रामिंग व पॉइंटर्स — हल पत्र",
            yearAndShift = "July 2023 • VGU Online TEE",
            durationAndMarks = "70 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Part A", "What is the output size of `sizeof(char)` in standard C?", "मानक C में `sizeof(char)` का मान कितना होता है?", listOf("1 byte", "2 bytes", "4 bytes", "8 bytes"), listOf("1 बाइट", "2 बाइट", "4 बाइट", "8 बाइट"), 0, "By C standard, sizeof(char) is guaranteed to be exactly 1 byte.", "C मानक के अनुसार sizeof(char) सदैव 1 बाइट होता है।"),
                SolvedOldPaperQuestion(2, "Short Answer • Part B", "Compare struct vs union in C with memory allocation example.", "C भाषा में struct व union की मेमोरी आवंटन सहित तुलना कीजिए।", solutionEn = "In a struct, every member gets its own separate memory (sum of sizes + padding). In a union, ALL members share the same memory location (size equals the largest member).", solutionHi = "struct में प्रत्येक सदस्य को अलग मेमोरी मिलती है। union में सभी सदस्य एक ही मेमोरी साझा करते हैं (आकार = सबसे बड़ा सदस्य)।")
            )
        ),
        SolvedOldPaper(
            id = "old_vgu_pgdca_2023_oop",
            track = OldPaperTrack.PGDCA,
            examGroup = "VGU Online",
            titleEn = "VGU Online PGDCA: OOP (C++ / Java) — Solved TEE",
            titleHi = "VGU ऑनलाइन PGDCA: OOP (C++ / Java) — हल पत्र",
            yearAndShift = "Dec 2023 • VGU Online TEE",
            durationAndMarks = "70 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Part A", "Which C++ feature resolves the Diamond Problem in multiple inheritance?", "C++ में मल्टीपल इनहेरिटेंस की Diamond Problem कौन-सी सुविधा हल करती है?", listOf("virtual base class", "static variable", "friend function", "inline function"), listOf("virtual base class", "static वेरिएबल", "friend फ़ंक्शन", "inline फ़ंक्शन"), 0, "Declaring virtual base classes ensures only one shared copy of the grandparent class.", "virtual base class से आधार वर्ग की केवल एक प्रति साझा होती है।"),
                SolvedOldPaperQuestion(2, "Short Answer • Part B", "Explain Constructor Overloading vs Method Overriding.", "कन्स्ट्रक्टर ओवरलोडिंग एवं मेथड ओवरराइडिंग में अंतर बताइए।", solutionEn = "Constructor Overloading: Multiple constructors in the same class with different parameter lists (compile-time). Method Overriding: Subclass redefines a superclass method with exact same signature (runtime polymorphism).", solutionHi = "कन्स्ट्रक्टर ओवरलोडिंग: एक ही कक्षा में भिन्न पैरामीटर के कई कन्स्ट्रक्टर। मेथड ओवरराइडिंग: उपकक्षा द्वारा समान हस्ताक्षर से मेथड पुनर्परिभाषा।")
            )
        ),
        SolvedOldPaper(
            id = "old_vgu_pgdca_2025_net",
            track = OldPaperTrack.PGDCA,
            examGroup = "VGU Online",
            titleEn = "VGU Online PGDCA: Computer Networks & Security — Solved TEE",
            titleHi = "VGU ऑनलाइन PGDCA: कंप्यूटर नेटवर्क व सुरक्षा — हल पत्र",
            yearAndShift = "June 2025 • VGU Online TEE",
            durationAndMarks = "70 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Part A", "Which OSI layer handles logical IP addressing and packet routing?", "कौन-सी OSI परत IP एड्रेसिंग व राउटिंग संभालती है?", listOf("Data Link", "Network", "Transport", "Session"), listOf("डेटा लिंक", "नेटवर्क", "ट्रांसपोर्ट", "सेशन"), 1, "Layer 3 (Network): IP, ICMP, routers. Layer 4 (Transport): TCP/UDP ports.", "परत 3 (नेटवर्क): IP व राउटर। परत 4 (ट्रांसपोर्ट): TCP/UDP।"),
                SolvedOldPaperQuestion(2, "Long Answer • Part B", "Compare TCP vs UDP and describe Star, Ring, Bus, and Mesh topologies.", "TCP बनाम UDP की तुलना करके Star, Ring, Bus, Mesh टोपोलॉजी समझाइए।", solutionEn = "TCP: Connection-oriented, reliable, ordered delivery (HTTP, FTP, email). UDP: Connectionless, faster, low latency (video calls, DNS, gaming).\nStar uses central switch (easy fault isolation). Mesh connects every node (highest redundancy). Bus shares single backbone. Ring passes tokens in loop.", solutionHi = "TCP: विश्वसनीय व कनेक्शन-आधारित। UDP: तेज़ व कनेक्शन-रहित। Star में केंद्रीय स्विच; Mesh में सर्वाधिक विश्वसनीयता।")
            )
        ),
        SolvedOldPaper(
            id = "old_vgu_pgdca_2025_py",
            track = OldPaperTrack.PGDCA,
            examGroup = "VGU Online",
            titleEn = "VGU Online PGDCA: Python Basics & Project Viva — Solved",
            titleHi = "VGU ऑनलाइन PGDCA: Python व प्रोजेक्ट वाइवा — हल पत्र",
            yearAndShift = "June 2025 • VGU Online Viva",
            durationAndMarks = "70 Marks • Viva + Practical",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Part A", "Which Python collection is immutable and preserves order?", "कौन-सा Python संग्रह अपरिवर्तनीय (immutable) व क्रमबद्ध है?", listOf("list", "tuple", "dict", "set"), listOf("list", "tuple", "dict", "set"), 1, "Tuple uses parentheses () and cannot be modified in place.", "Tuple अपरिवर्तनीय व क्रमबद्ध होता है; list परिवर्तनीय है।"),
                SolvedOldPaperQuestion(2, "Viva • Code", "Write a Python function returning word frequency counts using a dictionary.", "डिक्शनरी का उपयोग कर शब्द आवृत्ति गिनने का Python फ़ंक्शन लिखिए।", solutionEn = "Split sentence on whitespace and accumulate counts with dict.get(word, 0) + 1.", solutionHi = "वाक्य को शब्दों में तोड़कर dict.get(w, 0) + 1 से गिनें।", codeSnippet = "def word_freq(text):\n    counts = {}\n    for w in text.lower().split():\n        counts[w] = counts.get(w, 0) + 1\n    return counts")
            )
        )
    )

    // ==================== VMOU KOTA BLIS EXTRA ARCHIVE (8 PAPERS: DEC 2022, JUNE 2023, JUNE 2025) ====================
    val vmouBlisExtraOldPapers: List<SolvedOldPaper> = listOf(
        SolvedOldPaper(
            id = "old_blis_01_2023",
            track = OldPaperTrack.BLIS,
            examGroup = "BLIS 2022–2023",
            titleEn = "BLIS-01: Library & Society — Dec 2022 / June 2023 Solved",
            titleHi = "BLIS-01: पुस्तकालय एवं समाज — दिस. 2022 / जून 2023 हल पत्र",
            yearAndShift = "June 2023 • VMOU Kota TEE",
            durationAndMarks = "70 Marks • 3 Hrs • Sec A/B/C",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Sec A", "Which was the first Indian state to enact a Public Libraries Act?", "सार्वजनिक पुस्तकालय अधिनियम पारित करने वाला भारत का प्रथम राज्य?", listOf("Rajasthan", "Madras (Tamil Nadu)", "Maharashtra", "Karnataka"), listOf("राजस्थान", "मद्रास (तमिलनाडु)", "महाराष्ट्र", "कर्नाटक"), 1, "Madras Public Libraries Act (1948) was first; Rajasthan enacted its Act in 2006.", "मद्रास (1948) प्रथम राज्य; राजस्थान अधिनियम 2006 में पारित हुआ।"),
                SolvedOldPaperQuestion(2, "Sec C • Long Answer", "Explain types of libraries (Public, Academic, Special, National) and their objectives.", "पुस्तकालयों के प्रकार (सार्वजनिक, शैक्षणिक, विशिष्ट, राष्ट्रीय) एवं उद्देश्य बताइए।", solutionEn = "Public: Free access for all citizens (supported by tax/grants). Academic: School/College/University libraries supporting curriculum & research. Special: R&D, corporate, hospital, or parliamentary specialized collections. National: Depository preserving national publications & compiling National Bibliography (INB).", solutionHi = "सार्वजनिक: सभी नागरिकों हेतु निःशुल्क। शैक्षणिक: विद्यालय/विश्वविद्यालय। विशिष्ट: शोध/औद्योगिक संस्थान। राष्ट्रीय: राष्ट्रीय धरोहर व राष्ट्रीय ग्रंथसूची (INB) का संकलन।")
            )
        ),
        SolvedOldPaper(
            id = "old_blis_02_2023",
            track = OldPaperTrack.BLIS,
            examGroup = "BLIS 2022–2023",
            titleEn = "BLIS-02: Classification & Cataloguing Theory — Dec 2022 Solved",
            titleHi = "BLIS-02: वर्गीकरण एवं सूचीकरण सिद्धान्त — दिस. 2022 हल पत्र",
            yearAndShift = "Dec 2022 • VMOU Kota TEE",
            durationAndMarks = "70 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Sec A", "In which year was the first edition of Dewey Decimal Classification (DDC) published?", "ड्यूई दशमलव वर्गीकरण (DDC) का प्रथम संस्करण कब प्रकाशित हुआ?", listOf("1876", "1905", "1933", "1951"), listOf("1876", "1905", "1933", "1951"), 0, "Melvil Dewey published DDC 1st ed. in 1876 (Amherst College); CC 1st ed. in 1933.", "मेल्विल ड्यूई ने DDC प्रथम संस्करण 1876 में प्रकाशित किया; CC = 1933।"),
                SolvedOldPaperQuestion(2, "Sec B • Short Answer", "Explain APUPA pattern and Call Number components (Class, Book, Collection Number).", "APUPA प्रतिरूप एवं क्रमांक अंक (वर्गांक, ग्रंथांक, संग्रहंक) समझाइए।", solutionEn = "APUPA = Alien, Penumbral, Umbral, Penumbral, Alien — arranges closely related books beside core topic on shelves.\nCall Number = Class Number + Book Number + Collection Number (gives each book a unique shelf address).", solutionHi = "APUPA: संबंधित विषयों को एक-दूसरे के पास व्यवस्थित करना।\nक्रमांक अंक = वर्गांक + ग्रंथांक + संग्रहंक।")
            )
        ),
        SolvedOldPaper(
            id = "old_blis_03_2025",
            track = OldPaperTrack.BLIS,
            examGroup = "BLIS 2025 TEE",
            titleEn = "BLIS-03: Classification Practical (CC 6th & DDC 19th) — 2025 Solved",
            titleHi = "BLIS-03: वर्गीकरण प्रायोगिक (CC व DDC) — जून 2025 हल पत्र",
            yearAndShift = "June 2025 • VMOU Practical",
            durationAndMarks = "70 Marks • Practical",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "Practical • CC 6th", "Construct CC 6th Ed class numbers for 'Cataloguing in University Libraries' and 'Geography of Rajasthan'.", "'विश्वविद्यालय पुस्तकालयों में सूचीकरण' और 'राजस्थान का भूगोल' के CC 6वाँ वर्गांक बनाइए।", solutionEn = "1. University Libraries Cataloguing → 2 (Library Science), 34 (University Library):55 (Cataloguing) → 234:55.\n2. Geography of Rajasthan → U (Geography).4437 (Rajasthan) → U.4437.", solutionHi = "1. विश्वविद्यालय पुस्तकालय सूचीकरण → 234:55।\n2. राजस्थान का भूगोल → U.4437।", codeSnippet = "Title 1 : Cataloguing in University Libraries  => 234:55\nTitle 2 : Geography of Rajasthan                => U.4437\nTitle 3 : DDC - Education in India              => 370.954")
            )
        ),
        SolvedOldPaper(
            id = "old_blis_04_2025",
            track = OldPaperTrack.BLIS,
            examGroup = "BLIS 2025 TEE",
            titleEn = "BLIS-04: Cataloguing Practical (CCC & AACR-II) — 2025 Solved",
            titleHi = "BLIS-04: सूचीकरण प्रायोगिक (CCC व AACR-II) — जून 2025 हल पत्र",
            yearAndShift = "June 2025 • VMOU Practical",
            durationAndMarks = "70 Marks • Practical",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "Practical • CCC", "Write the six sections of a Classified Catalogue Code (CCC) Main Entry.", "CCC मुख्य प्रविष्टि के छह अनुभाग क्रम से लिखिए।", solutionEn = "1. Leading Section (Call Number)\n2. Heading Section (Author / Collaborator)\n3. Title Section (Title, Sub-title, Edition, Collaborators)\n4. Note Section (Series note, if any)\n5. Accession Number Section\n6. Tracing Section (recorded on back of card).", solutionHi = "1. अग्र अनुभाग (क्रमांक अंक) 2. शीर्षक अनुभाग (लेखक) 3. आख्या अनुभाग 4. टिप्पणी अनुभाग 5. परिग्रहण संख्या 6. संकेत अनुभाग (कार्ड के पीछे)।")
            )
        ),
        SolvedOldPaper(
            id = "old_blis_05_2023",
            track = OldPaperTrack.BLIS,
            examGroup = "BLIS 2022–2023",
            titleEn = "BLIS-05: Library Management & Budgeting — June 2023 Solved",
            titleHi = "BLIS-05: पुस्तकालय प्रबंधन एवं बजट — जून 2023 हल पत्र",
            yearAndShift = "June 2023 • VMOU Kota TEE",
            durationAndMarks = "70 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "Sec B • Short Answer", "Explain Zero-Base Budgeting (ZBB) vs PPBS and Stock Verification methods.", "शून्य-आधारित बजट (ZBB), PPBS और भंडार सत्यापन विधियाँ लिखिए।", solutionEn = "ZBB justifies every expense from zero each fiscal year (Peter Pyhrr, 1970). PPBS = Planning, Programming, Budgeting System.\nStock verification: Shelf-list card method, accession register tally, sampling, and RFID/barcode scanning.", solutionHi = "ZBB: प्रत्येक वर्ष शून्य से प्रत्येक व्यय का औचित्य। सत्यापन विधियाँ: शेल्फ-लिस्ट कार्ड, परिग्रहण पंजिका, बारकोड/RFID स्कैनिंग।")
            )
        ),
        SolvedOldPaper(
            id = "old_blis_06_2023",
            track = OldPaperTrack.BLIS,
            examGroup = "BLIS 2022–2023",
            titleEn = "BLIS-06: Information Sources — Dec 2022 Solved",
            titleHi = "BLIS-06: सूचना स्रोत — दिस. 2022 हल पत्र",
            yearAndShift = "Dec 2022 • VMOU Kota TEE",
            durationAndMarks = "70 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "Sec B • Short Answer", "Explain Primary, Secondary & Tertiary sources with 3 examples each (Ranganathan vs Grogan).", "प्राथमिक, द्वितीयक एवं तृतीयक सूचना स्रोतों को 3-3 उदाहरणों सहित समझाइए।", solutionEn = "Primary: Research journals, patents, theses/dissertations, conference proceedings.\nSecondary: Encyclopedias, textbooks, abstracting journals, bibliographies.\nTertiary: Directories, yearbooks, bibliography of bibliographies, guides to literature.", solutionHi = "प्राथमिक: शोध पत्र, पेटेंट, शोध प्रबंध। द्वितीयक: विश्वकोश, पाठ्यपुस्तक, सार पत्रिकाएँ। तृतीयक: निर्देशिका, ग्रंथसूचियों की ग्रंथसूची।")
            )
        ),
        SolvedOldPaper(
            id = "old_blis_07_2025",
            track = OldPaperTrack.BLIS,
            examGroup = "BLIS 2025 TEE",
            titleEn = "BLIS-07: Reference & Info Services — June 2025 Solved",
            titleHi = "BLIS-07: संदर्भ एवं सूचना सेवाएँ — जून 2025 हल पत्र",
            yearAndShift = "June 2025 • VMOU Kota TEE",
            durationAndMarks = "70 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "Sec B • Short Answer", "Describe Documentation Services: Abstracting, Indexing, Translation & Reprography.", "प्रलेखन सेवाएँ: सारकरण, अनुक्रमणिका, अनुवाद एवं प्रतिलिपिकरण समझाइए।", solutionEn = "Abstracting creates concise summaries (indicative vs informative). Indexing assigns subject tags for retrieval. Translation removes language barriers (NIScPR/INSDOC). Reprography provides photocopies/microfilms/digital scans.", solutionHi = "सारकरण: संक्षिप्त सारांश। अनुक्रमणिका: खोज हेतु विषय टैग। अनुवाद: भाषा अवरोध दूर करना। प्रतिलिपिकरण: फ़ोटोकॉपी/डिजिटल स्कैन सेवा।")
            )
        ),
        SolvedOldPaper(
            id = "old_blis_08_2025",
            track = OldPaperTrack.BLIS,
            examGroup = "BLIS 2025 TEE",
            titleEn = "BLIS-08: Library Automation, Koha, SOUL & Networks — 2025 Solved",
            titleHi = "BLIS-08: पुस्तकालय स्वचालन (Koha, SOUL, नेटवर्क) — जून 2025 हल पत्र",
            yearAndShift = "June 2025 • VMOU Kota TEE",
            durationAndMarks = "70 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Sec A", "Which national library network connects Indian universities & promotes Shodhganga/e-ShodhSindhu?", "कौन-सा नेटवर्क भारतीय विश्वविद्यालयों को जोड़कर शोधगंगा व ई-शोधसिंधु चलाता है?", listOf("DELNET", "INFLIBNET", "NICNET", "CALIBNET"), listOf("DELNET", "INFLIBNET", "NICNET", "CALIBNET"), 1, "INFLIBNET Centre (Gandhinagar, IUC of UGC) manages SOUL, Shodhganga, e-ShodhSindhu & Vidwan.", "INFLIBNET (गांधीनगर, UGC) SOUL, शोधगंगा व ई-शोधसिंधु संचालित करता है।"),
                SolvedOldPaperQuestion(2, "Sec C • Long Answer", "Compare Koha vs SOUL and explain OPAC, Web-OPAC & Digital Library initiatives in India.", "Koha व SOUL की तुलना करके OPAC, Web-OPAC व भारत की डिजिटल लाइब्रेरी पहल समझाइए।", solutionEn = "Koha: Free open-source ILMS (Perl/MySQL, MARC-21, Z39.50). SOUL: INFLIBNET commercial/subsidized ILMS widely adopted in Indian universities.\nNational initiatives: NDLI (National Digital Library of India, IIT Kharagpur), Shodhganga (ETDs), e-PG Pathshala.", solutionHi = "Koha: निःशुल्क ओपन-सोर्स ILMS। SOUL: INFLIBNET द्वारा विकसित भारतीय विश्वविद्यालयों हेतु ILMS।\nराष्ट्रीय पहल: NDLI (IIT खड़गपुर), शोधगंगा, ई-पीजी पाठशाला।")
            )
        )
    )
}
