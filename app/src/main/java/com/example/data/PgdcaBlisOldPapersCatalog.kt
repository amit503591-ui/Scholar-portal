package com.example.data

object PgdcaBlisOldPapersCatalog {

    // ==================== VGU ONLINE PGDCA (ALL 10 MODULES) ====================
    val pgdcaOldPapers: List<SolvedOldPaper> = listOf(
        SolvedOldPaper(
            id = "old_pgdca_s1_it",
            track = OldPaperTrack.PGDCA,
            examGroup = "Sem 1",
            titleEn = "Introduction to IT & E-Commerce — End-Term Solved",
            titleHi = "सूचना प्रौद्योगिकी एवं ई-कॉमर्स — हल परीक्षा पत्र",
            yearAndShift = "2024 • Sem-1 TEE",
            durationAndMarks = "70 Marks • 3 Hrs • Part A + B",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Part A", "Which memory sits closest to the CPU core and offers fastest access?", "CPU कोर के सबसे निकट और सबसे तेज़ मेमोरी कौन-सी है?", listOf("RAM", "CPU Registers", "SSD", "Optical DVD"), listOf("RAM", "CPU रजिस्टर", "SSD", "DVD"), 1, "Registers > L1/L2/L3 Cache > RAM > SSD/HDD.", "रजिस्टर > कैश > RAM > SSD/HDD।"),
                SolvedOldPaperQuestion(2, "MCQ • Part A", "Convert decimal number 26 into binary.", "दशमलव संख्या 26 को बाइनरी में बदलिए।", listOf("10110", "11010", "11001", "10101"), listOf("10110", "11010", "11001", "10101"), 1, "16 + 8 + 2 = 11010₂.", "16 + 8 + 2 = 11010₂।"),
                SolvedOldPaperQuestion(3, "Long Answer • Part B", "Explain E-Commerce models (B2B, B2C, C2C, G2C) with Indian examples and security measures.", "ई-कॉमर्स मॉडल (B2B, B2C, C2C, G2C) को भारतीय उदाहरणों व सुरक्षा उपायों सहित समझाइए।", solutionEn = "1. B2B (Business-to-Business): Wholesale transactions (e.g., IndiaMART, Alibaba).\n2. B2C (Business-to-Consumer): Retail platforms (Amazon, Flipkart).\n3. C2C (Consumer-to-Consumer): Peer resale (OLX, Quikr).\n4. G2C (Government-to-Citizen): Public portals (e-Mitra, UMANG, DigiLocker).\nSecurity: HTTPS/TLS encryption, 2FA/OTP, UPI PIN tokenization, SSL certificates, and PCI-DSS compliance.", solutionHi = "1. B2B: व्यापार-से-व्यापार (IndiaMART)।\n2. B2C: व्यापार-से-उपभोक्ता (Amazon, Flipkart)।\n3. C2C: उपभोक्ता-से-उपभोक्ता (OLX)।\n4. G2C: सरकार-से-नागरिक (ई-मित्र, UMANG)।\nसुरक्षा: HTTPS/TLS एन्क्रिप्शन, OTP/2FA, SSL प्रमाणपत्र एवं डिजिटल हस्ताक्षर।")
            )
        ),
        SolvedOldPaper(
            id = "old_pgdca_s1_c",
            track = OldPaperTrack.PGDCA,
            examGroup = "Sem 1",
            titleEn = "Computer Programming using C — End-Term Solved",
            titleHi = "C भाषा में प्रोग्रामिंग — हल परीक्षा पत्र",
            yearAndShift = "2024 • Sem-1 TEE",
            durationAndMarks = "70 Marks • 3 Hrs • Part A + B",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Part A", "Which loop executes at least once even if the condition is initially false?", "प्रारंभ में शर्त असत्य होने पर भी कौन-सा लूप कम-से-कम एक बार चलता है?", listOf("for", "while", "do-while", "switch"), listOf("for", "while", "do-while", "switch"), 2, "do-while is exit-controlled: body runs first, condition checked after.", "do-while एग्जिट-कंट्रोल्ड लूप है।"),
                SolvedOldPaperQuestion(2, "Long Answer • Part B", "Differentiate between Call by Value and Call by Reference with a C swap program.", "Call by Value एवं Call by Reference में अंतर बताकर C में swap प्रोग्राम लिखिए।", solutionEn = "Call by Value copies the value; changes inside the function do NOT affect original variables. Call by Reference passes pointers (&a, &b); changes modify the caller's actual memory.", solutionHi = "Call by Value में मान की प्रति भेजी जाती है (मूल मान नहीं बदलता)। Call by Reference में पॉइंटर द्वारा पता भेजा जाता है (मूल मान बदल जाता है)।", codeSnippet = "void swap(int *a, int *b) {\n    int t = *a;\n    *a = *b;\n    *b = t;\n}")
            )
        ),
        SolvedOldPaper(
            id = "old_pgdca_s1_os_office",
            track = OldPaperTrack.PGDCA,
            examGroup = "Sem 1",
            titleEn = "Windows OS & Office Automation — End-Term Solved",
            titleHi = "विंडोज़ OS व ऑफिस ऑटोमेशन — हल परीक्षा पत्र",
            yearAndShift = "2024 • Sem-1 TEE",
            durationAndMarks = "70 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Part A", "Which Word feature sends one letter template to hundreds of recipients using an Excel list?", "Excel सूची से सैकड़ों प्राप्तकर्ताओं को एक साथ पत्र भेजने की Word सुविधा?", listOf("Track Changes", "Mail Merge", "Macro", "SmartArt"), listOf("Track Changes", "Mail Merge", "Macro", "SmartArt"), 1, "Mail Merge combines a main document with a data source (CSV/Excel/Access).", "मेल मर्ज मुख्य दस्तावेज़ को डेटा स्रोत से जोड़ता है।"),
                SolvedOldPaperQuestion(2, "Short Answer • Part B", "Explain Absolute vs Relative cell referencing in MS Excel with formulas.", "MS Excel में Absolute एवं Relative सेल रेफरेंसिंग को उदाहरण सहित समझाइए।", solutionEn = "Relative (A1): Adjusts automatically when copied across rows/columns (e.g., =A2*B2).\nAbsolute (\$A\$1): Locked with dollar signs so reference stays fixed during fill-down (e.g., =B2*\$D\$1 for fixed GST%).", solutionHi = "Relative (A1): कॉपी करने पर स्वतः बदलता है। Absolute (\$A\$1): डॉलर चिह्न से स्थिर रहता है (जैसे निश्चित GST% गुणा करना)।")
            )
        ),
        SolvedOldPaper(
            id = "old_pgdca_s1_dbms",
            track = OldPaperTrack.PGDCA,
            examGroup = "Sem 1",
            titleEn = "DBMS & SQL — End-Term Solved",
            titleHi = "डेटाबेस प्रबंधन प्रणाली (DBMS) एवं SQL — हल पत्र",
            yearAndShift = "2024 • Sem-1 TEE",
            durationAndMarks = "70 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Part A", "Which normal form removes partial functional dependency?", "कौन-सा नॉर्मल फॉर्म आंशिक निर्भरता (Partial Dependency) हटाता है?", listOf("1NF", "2NF", "3NF", "BCNF"), listOf("1NF", "2NF", "3NF", "BCNF"), 1, "1NF=Atomic values, 2NF=No partial dependency, 3NF=No transitive dependency.", "1NF=परमाणु मान, 2NF=आंशिक निर्भरता नहीं, 3NF=संक्रामक निर्भरता नहीं।"),
                SolvedOldPaperQuestion(2, "Long Answer • Part B", "Explain ACID properties of a transaction and write an SQL INNER JOIN query.", "ट्रांज़ैक्शन के ACID गुणों को समझाइए व SQL INNER JOIN क्वेरी लिखिए।", solutionEn = "Atomicity (all-or-nothing), Consistency (valid state transitions), Isolation (concurrent transactions do not interfere), Durability (committed data survives crashes).", solutionHi = "Atomicity (पूर्ण या शून्य), Consistency (वैध अवस्था), Isolation (स्वतंत्र निष्पादन), Durability (स्थायी संग्रह)।", codeSnippet = "SELECT s.name, d.dept_name\nFROM Students s\nINNER JOIN Departments d ON s.dept_id = d.id\nORDER BY s.name;")
            )
        ),
        SolvedOldPaper(
            id = "old_pgdca_s1_lab",
            track = OldPaperTrack.PGDCA,
            examGroup = "Sem 1",
            titleEn = "Sem-1 Practical Lab (C + Office + DBMS) — Solved",
            titleHi = "सेम-1 प्रायोगिक लैब (C + Office + DBMS) — हल पत्र",
            yearAndShift = "2024 • Practical Viva",
            durationAndMarks = "100 Marks • Viva + Lab",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "Practical • SQL", "Write SQL to create a Students table with Primary Key and find average marks.", "Students तालिका बनाकर औसत अंक ज्ञात करने की SQL क्वेरी लिखिए।", solutionEn = "Use PRIMARY KEY constraint for roll_no and AVG(marks) aggregate function.", solutionHi = "roll_no पर PRIMARY KEY व AVG(marks) एग्रीगेट फ़ंक्शन का प्रयोग करें।", codeSnippet = "CREATE TABLE Students(roll_no INT PRIMARY KEY, name TEXT, marks INT);\nSELECT AVG(marks) AS avg_score FROM Students;")
            )
        ),
        SolvedOldPaper(
            id = "old_pgdca_s2_oop",
            track = OldPaperTrack.PGDCA,
            examGroup = "Sem 2",
            titleEn = "Object-Oriented Programming (C++ / Java) — Solved",
            titleHi = "OOP (C++ / Java) — हल परीक्षा पत्र",
            yearAndShift = "2024 • Sem-2 TEE",
            durationAndMarks = "70 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Part A", "Which OOP pillar allows the same method name to behave differently at runtime?", "कौन-सा OOP सिद्धान्त रनटाइम पर एक ही मेथड नाम को अलग व्यवहार करने देता है?", listOf("Encapsulation", "Polymorphism", "Abstraction", "Serialization"), listOf("Encapsulation", "Polymorphism", "Abstraction", "Serialization"), 1, "Method overriding achieves runtime polymorphism using dynamic dispatch.", "मेथड ओवरराइडिंग रनटाइम पॉलीमॉर्फ़िज़्म देती है।"),
                SolvedOldPaperQuestion(2, "Long Answer • Part B", "Explain the four pillars of OOP with a real-world example.", "OOP के चारों स्तंभों को वास्तविक उदाहरण सहित समझाइए।", solutionEn = "Encapsulation (wrapping data + methods in a class), Inheritance (reusing base class properties), Polymorphism (one interface, many forms), Abstraction (hiding internal complexity via abstract classes/interfaces).", solutionHi = "Encapsulation (डेटा सुरक्षा), Inheritance (विरासत), Polymorphism (बहुरूपता), Abstraction (आंतरिक जटिलता छिपाना)।")
            )
        ),
        SolvedOldPaper(
            id = "old_pgdca_s2_dsa",
            track = OldPaperTrack.PGDCA,
            examGroup = "Sem 2",
            titleEn = "Data Structures & Algorithms (DSA) — Solved",
            titleHi = "डेटा स्ट्रक्चर एवं एल्गोरिथ्म (DSA) — हल पत्र",
            yearAndShift = "2024 • Sem-2 TEE",
            durationAndMarks = "70 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Part A", "What is the time complexity of Binary Search on a sorted array of n items?", "क्रमबद्ध ऐरे में बाइनरी सर्च की समय जटिलता क्या होती है?", listOf("O(1)", "O(log n)", "O(n)", "O(n log n)"), listOf("O(1)", "O(log n)", "O(n)", "O(n log n)"), 1, "Search space halves each step → O(log₂ n).", "प्रत्येक चरण में खोज आधी होती है → O(log n)।"),
                SolvedOldPaperQuestion(2, "Short Answer • Part B", "Compare Stack (LIFO) vs Queue (FIFO) with applications.", "स्टैक (LIFO) और कतार (FIFO) की तुलना उपयोगों सहित कीजिए।", solutionEn = "Stack (Last-In First-Out): push/pop at top — Undo stack, function call stack, DFS.\nQueue (First-In First-Out): enqueue rear / dequeue front — Printer spooler, OS scheduling, BFS.", solutionHi = "स्टैक (LIFO): Undo, कॉल स्टैक, DFS। कतार (FIFO): प्रिंटर क्यू, OS शेड्यूलिंग, BFS।")
            )
        ),
        SolvedOldPaper(
            id = "old_pgdca_s2_web",
            track = OldPaperTrack.PGDCA,
            examGroup = "Sem 2",
            titleEn = "Web Technologies (HTML5, CSS3 & JS) — Solved",
            titleHi = "वेब तकनीक (HTML5, CSS3 एवं JS) — हल पत्र",
            yearAndShift = "2024 • Sem-2 TEE",
            durationAndMarks = "70 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Part A", "Which semantic HTML5 tag defines navigation links?", "कौन-सा HTML5 टैग नेविगेशन लिंक दर्शाता है?", listOf("<header>", "<nav>", "<aside>", "<article>"), listOf("<header>", "<nav>", "<aside>", "<article>"), 1, "<nav> groups primary site navigation links cleanly for accessibility & SEO.", "<nav> मुख्य नेविगेशन लिंक हेतु प्रयुक्त होता है।"),
                SolvedOldPaperQuestion(2, "Short Answer • Part B", "Explain the CSS Box Model layers from inside out.", "CSS बॉक्स मॉडल की परतों को अंदर से बाहर क्रम में समझाइए।", solutionEn = "Content → Padding (inner spacing) → Border → Margin (outer spacing). box-sizing: border-box keeps width predictable.", solutionHi = "Content → Padding → Border → Margin।")
            )
        ),
        SolvedOldPaper(
            id = "old_pgdca_s2_net",
            track = OldPaperTrack.PGDCA,
            examGroup = "Sem 2",
            titleEn = "Computer Networks & Security — Solved",
            titleHi = "कंप्यूटर नेटवर्क एवं सुरक्षा — हल पत्र",
            yearAndShift = "2024 • Sem-2 TEE",
            durationAndMarks = "70 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Part A", "Which OSI layer handles logical IP addressing and routing?", "कौन-सी OSI लेयर तार्किक IP एड्रेसिंग और रूटिंग करती है?", listOf("Data Link (L2)", "Network (L3)", "Transport (L4)", "Session (L5)"), listOf("Data Link (L2)", "Network (L3)", "Transport (L4)", "Session (L5)"), 1, "Routers operate at Layer 3 (Network); Switches at Layer 2 (MAC).", "राउटर लेयर 3 (नेटवर्क) पर कार्य करता है।"),
                SolvedOldPaperQuestion(2, "Long Answer • Part B", "Compare IPv4 vs IPv6 and define Firewall & Phishing.", "IPv4 व IPv6 की तुलना करें और फ़ायरवॉल एवं फ़िशिंग को परिभाषित करें।", solutionEn = "IPv4 = 32-bit dotted decimal (~4.3B addresses); IPv6 = 128-bit hexadecimal. Firewall filters unauthorized packet traffic; Phishing tricks users into revealing credentials via fake emails/sites.", solutionHi = "IPv4 = 32-बिट; IPv6 = 128-बिट। फ़ायरवॉल अनधिकृत ट्रैफिक रोकता है; फ़िशिंग नकली संदेशों से पासवर्ड चुराती है।")
            )
        ),
        SolvedOldPaper(
            id = "old_pgdca_s2_project",
            track = OldPaperTrack.PGDCA,
            examGroup = "Sem 2",
            titleEn = "Sem-2 Practical & Project Viva — Model Paper",
            titleHi = "सेम-2 प्रायोगिक व प्रोजेक्ट वाइवा — मॉडल हल पत्र",
            yearAndShift = "2024 • Project Viva",
            durationAndMarks = "100 Marks • Viva + Synopsis",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "Viva • Long Answer", "Describe the standard PGDCA Project Report chapter structure.", "PGDCA प्रोजेक्ट रिपोर्ट के मानक अध्यायों की संरचना लिखिए।", solutionEn = "1. Title, Certificate & Acknowledgement\n2. Abstract & Problem Statement\n3. Literature Review & Objectives\n4. System Design (DFD, ER Diagram, Schema)\n5. Implementation (Key Code & Screenshots)\n6. Testing (Test Cases Table)\n7. Conclusion & Future Scope + Bibliography.", solutionHi = "1. शीर्षक व प्रमाणपत्र\n2. सारांश व समस्या कथन\n3. उद्देश्य\n4. सिस्टम डिज़ाइन (DFD, ER डायग्राम)\n5. कोडिंग व स्क्रीनशॉट\n6. परीक्षण तालिका\n7. निष्कर्ष व संदर्भ सूची।")
            )
        )
    )

    // ==================== VMOU KOTA BLIS (ALL 8 PAPERS: BLIS-01 TO BLIS-08) ====================
    val blisOldPapers: List<SolvedOldPaper> = listOf(
        SolvedOldPaper(
            id = "old_blis_01_tee",
            track = OldPaperTrack.BLIS,
            examGroup = "Theory",
            titleEn = "BLIS-01: Library and Society — TEE Solved",
            titleHi = "BLIS-01: पुस्तकालय एवं समाज — हल परीक्षा पत्र",
            yearAndShift = "June 2024 • VMOU TEE",
            durationAndMarks = "70 Marks • 3 Hrs • Sec A/B/C",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Quick Check", "When was the Rajasthan Public Libraries Act enacted?", "राजस्थान सार्वजनिक पुस्तकालय अधिनियम किस वर्ष लागू हुआ?", listOf("1948", "1972", "2006", "2012"), listOf("1948", "1972", "2006", "2012"), 2, "Passed in 2006; Madras Act (1948) was India's first.", "2006 में पारित; मद्रास अधिनियम (1948) प्रथम था।"),
                SolvedOldPaperQuestion(2, "Sec A • Very Short", "List Dr. S.R. Ranganathan's Five Laws of Library Science (1931).", "डॉ. एस.आर. रंगनाथन के पुस्तकालय विज्ञान के पाँच सूत्र लिखिए।", solutionEn = "1. Books are for use.\n2. Every reader his/her book.\n3. Every book its reader.\n4. Save the time of the reader.\n5. The library is a growing organism.", solutionHi = "1. पुस्तकें उपयोग के लिए हैं।\n2. प्रत्येक पाठक को उसकी पुस्तक।\n3. प्रत्येक पुस्तक को उसका पाठक।\n4. पाठक का समय बचाएँ।\n5. पुस्तकालय एक वर्धनशील संस्था है।"),
                SolvedOldPaperQuestion(3, "Sec C • Long Answer", "Describe the role of RRRLF, ILA, and National Library of India in library development.", "पुस्तकालय विकास में RRRLF, ILA एवं राष्ट्रीय पुस्तकालय की भूमिका समझाइए।", solutionEn = "RRRLF (Kolkata, 1972): Central agency promoting public libraries via matching grants. ILA (New Delhi, 1933): National professional body holding conferences & journals. National Library (Kolkata, 1948 Act): Depository under Delivery of Books Act 1954 preserving national heritage.", solutionHi = "RRRLF (कोलकाता, 1972): सार्वजनिक पुस्तकालयों हेतु अनुदान। ILA (दिल्ली, 1933): व्यावसायिक संघ। राष्ट्रीय पुस्तकालय (कोलकाता, 1948): राष्ट्रीय धरोहर संरक्षण एवं पुस्तक वितरण अधिनियम 1954 के तहत प्राप्ति।")
            )
        ),
        SolvedOldPaper(
            id = "old_blis_02_tee",
            track = OldPaperTrack.BLIS,
            examGroup = "Theory",
            titleEn = "BLIS-02: Classification & Cataloguing Theory — TEE Solved",
            titleHi = "BLIS-02: वर्गीकरण एवं सूचीकरण सिद्धान्त — हल पत्र",
            yearAndShift = "June 2024 • VMOU TEE",
            durationAndMarks = "70 Marks • 3 Hrs • Sec A/B/C",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Quick Check", "In Colon Classification, which symbol introduces the Matter [M] facet?", "कोलन वर्गीकरण में 'पदार्थ' [M] पक्ष का योजक चिह्न कौन-सा है?", listOf(",", ";", ":", "."), listOf(",", ";", ":", "."), 1, "PMEST = , ; : . ' (Comma=P, Semicolon=M, Colon=E, Dot=S, Quote=T).", "PMEST = , ; : . '।"),
                SolvedOldPaperQuestion(2, "Sec B • Short Answer", "Differentiate between Enumerative (DDC) and Analytico-Synthetic (CC) schemes.", "परिगणनात्मक (DDC) एवं विश्लेषणात्मक-संश्लेषणात्मक (CC) पद्धति में अंतर लिखिए।", solutionEn = "DDC (Melvil Dewey, 1876) lists ready-made numbers across 10 main classes. CC (Ranganathan, 1933) provides facet formulae & isolates allowing synthesis of compound subjects on demand.", solutionHi = "DDC (1876) में तैयार वर्गांक सूचीबद्ध हैं। CC (1933) में पक्ष सूत्रों (PMEST) द्वारा नए मिश्रित विषयों के वर्गांक बनाए जाते हैं।")
            )
        ),
        SolvedOldPaper(
            id = "old_blis_03_tee",
            track = OldPaperTrack.BLIS,
            examGroup = "Practical",
            titleEn = "BLIS-03: Library Classification (Practical) — Solved",
            titleHi = "BLIS-03: पुस्तकालय वर्गीकरण (प्रायोगिक) — हल पत्र",
            yearAndShift = "June 2024 • Practical TEE",
            durationAndMarks = "70 Marks • CC 6th & DDC 19th",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "Practical • CC 6th Ed", "Build the CC 6th Ed class number for 'History of India up to 1947'.", "'1947 तक भारत का इतिहास' का CC 6वाँ संस्करण वर्गांक बनाइए।", solutionEn = "Main Class V (History) + Space [S] 44 (India) + Time [T] 'N47 (1947) → V44'N47.", solutionHi = "मुख्य वर्ग V (इतिहास) + स्थान 44 (भारत) + समय 'N47 (1947) → V44'N47।", codeSnippet = "Raw Title       : History of India up to 1947\nAnalyzed Title  : History (V) [P]India (44) [T]1947 (N47)\nClass Number    : V44'N47"),
                SolvedOldPaperQuestion(2, "Practical • DDC 19th Ed", "Give DDC 19th Ed class numbers for 'Library Science' and 'History of India'.", "'पुस्तकालय विज्ञान' एवं 'भारत का इतिहास' के DDC 19th वर्गांक दीजिए।", solutionEn = "Library & Information Science = 020.\nHistory of India = 954 (900 History + 54 India from Table 2).", solutionHi = "पुस्तकालय विज्ञान = 020।\nभारत का इतिहास = 954 (900 + तालिका-2 से 54)।")
            )
        ),
        SolvedOldPaper(
            id = "old_blis_04_tee",
            track = OldPaperTrack.BLIS,
            examGroup = "Practical",
            titleEn = "BLIS-04: Library Cataloguing (Practical) — Solved",
            titleHi = "BLIS-04: पुस्तकालय सूचीकरण (प्रायोगिक) — हल पत्र",
            yearAndShift = "June 2024 • Practical TEE",
            durationAndMarks = "70 Marks • CCC & AACR-II",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "Practical • AACR-II", "Prepare a standard AACR-II Main Entry card format for a single-author book.", "एकल लेखक पुस्तक हेतु मानक AACR-II मुख्य प्रविष्टि कार्ड प्रारूप लिखिए।", solutionEn = "Call number at top-left indent. Author inverted (Surname, Forename) on first line; Title : subtitle / Statement of responsibility. — Edition. — Place : Publisher, Year. Pagination ; size. ISBN & Tracing at bottom.", solutionHi = "बाईं ओर क्रमांक अंक, प्रथम पंक्ति पर लेखक (उपनाम, नाम), द्वितीय पंक्ति पर शीर्षक / लेखक, संस्करण, प्रकाशन स्थल : प्रकाशक, वर्ष, पृष्ठ संख्या एवं ट्रेसिंग।", codeSnippet = "020\nRAN   Ranganathan, S.R.\n        Five laws of library science / S.R. Ranganathan. —\n        2nd ed. — Bangalore : Sarada Ranganathan Endowment,\n        1988.\n        449 p. ; 22 cm.\n\n        1. Library science. I. Title.")
            )
        ),
        SolvedOldPaper(
            id = "old_blis_05_tee",
            track = OldPaperTrack.BLIS,
            examGroup = "Theory",
            titleEn = "BLIS-05: Library Management — TEE Solved",
            titleHi = "BLIS-05: पुस्तकालय प्रबंधन — हल परीक्षा पत्र",
            yearAndShift = "June 2024 • VMOU TEE",
            durationAndMarks = "70 Marks • 3 Hrs • Sec A/B/C",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Quick Check", "What does 'P' stand for in Luther Gulick's POSDCORB acronym?", "लूथर गुलिक के POSDCORB में 'P' का अर्थ क्या है?", listOf("Printing", "Planning", "Purchasing", "Processing"), listOf("Printing", "Planning", "Purchasing", "Processing"), 1, "Planning, Organizing, Staffing, Directing, Coordinating, Reporting, Budgeting.", "Planning, Organizing, Staffing, Directing, Coordinating, Reporting, Budgeting।"),
                SolvedOldPaperQuestion(2, "Sec B • Short Answer", "Compare Browne vs Newark circulation charging systems.", "ब्राउन एवं नेवार्क परिचालन (Charging) प्रणालियों की तुलना कीजिए।", solutionEn = "Browne uses a reader's pocket-ticket paired with book card (fast, suits small/Indian libraries). Newark records borrower ID & due date on the book card directly (tracks reading history & overdue control).", solutionHi = "ब्राउन प्रणाली में पाठक टिकट व पुस्तक कार्ड जोड़ा जाता है (तेज़, भारतीय पुस्तकालयों हेतु उपयुक्त)। नेवार्क में कार्ड पर पाठक संख्या व तिथि लिखी जाती है।")
            )
        ),
        SolvedOldPaper(
            id = "old_blis_06_tee",
            track = OldPaperTrack.BLIS,
            examGroup = "Theory",
            titleEn = "BLIS-06: Information Sources — TEE Solved",
            titleHi = "BLIS-06: सूचना स्रोत — हल परीक्षा पत्र",
            yearAndShift = "June 2024 • VMOU TEE",
            durationAndMarks = "70 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Quick Check", "Into which category of information sources does an 'Encyclopedia' fall?", "विश्वकोश (Encyclopedia) किस श्रेणी का सूचना स्रोत है?", listOf("Primary", "Secondary", "Tertiary", "Non-documentary"), listOf("प्राथमिक", "द्वितीयक", "तृतीयक", "अ-प्रलेखीय"), 1, "Primary = original research (theses, patents); Secondary = compiled/digested (encyclopedias, bibliographies); Tertiary = guides to secondary (directories, bibliography of bibliographies).", "प्राथमिक = मौलिक शोध; द्वितीयक = विश्वकोश/सार; तृतीयक = निर्देशिका/ग्रंथसूची की ग्रंथसूची।"),
                SolvedOldPaperQuestion(2, "Sec B • Short Answer", "Differentiate between Dictionary, Gazetteer, and Yearbook with examples.", "शब्दकोश, गज़ेटियर एवं ईयरबुक में अंतर उदाहरण सहित लिखिए।", solutionEn = "Dictionary: Meanings/spelling (Oxford English Dictionary). Gazetteer: Geographical names/places (Imperial Gazetteer of India). Yearbook: Annual current facts & statistics (India: A Reference Annual / Manorama Yearbook).", solutionHi = "शब्दकोश: शब्दों के अर्थ। गज़ेटियर: भौगोलिक स्थानों का विवरण। ईयरबुक: वार्षिक आँकड़े (मनोरमा ईयरबुक, इंडिया रेफरेंस)।")
            )
        ),
        SolvedOldPaper(
            id = "old_blis_07_tee",
            track = OldPaperTrack.BLIS,
            examGroup = "Theory",
            titleEn = "BLIS-07: Reference & Information Services — TEE Solved",
            titleHi = "BLIS-07: संदर्भ एवं सूचना सेवाएँ — हल परीक्षा पत्र",
            yearAndShift = "June 2024 • VMOU TEE",
            durationAndMarks = "70 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Quick Check", "Who pioneered the concept of SDI (Selective Dissemination of Information) in 1958?", "1958 में SDI सेवा की संकल्पना किसने दी?", listOf("S.R. Ranganathan", "H.P. Luhn", "Melvil Dewey", "Eugene Garfield"), listOf("एस.आर. रंगनाथन", "एच.पी. लुहन", "मेल्विल ड्यूई", "यूजीन गारफील्ड"), 1, "Hans Peter Luhn (IBM, 1958) introduced SDI matching user profiles against new documents.", "एच.पी. लुहन (1958) ने उपयोगकर्ता प्रोफाइल आधारित SDI सेवा शुरू की।"),
                SolvedOldPaperQuestion(2, "Sec C • Long Answer", "Compare CAS (Current Awareness Service) and SDI, and Ready vs Long-range Reference.", "CAS व SDI तथा तत्पर व दीर्घकालीन संदर्भ सेवाओं में अंतर बताइए।", solutionEn = "CAS keeps all users updated on recent arrivals (e.g., New Arrivals List). SDI sends personalized alerts matching each user's research profile. Ready Reference answers factual queries in minutes (using Yearbooks/Almanacs); Long-Range Reference takes hours/days involving literature searches.", solutionHi = "CAS सभी पाठकों हेतु नवीन आगमन सूची देता है; SDI व्यक्तिगत रुचि के अनुसार अलर्ट देता है। तत्पर संदर्भ कुछ मिनटों में तथ्यात्मक उत्तर देता है; दीर्घकालीन संदर्भ विस्तृत खोज माँगता है।")
            )
        ),
        SolvedOldPaper(
            id = "old_blis_08_tee",
            track = OldPaperTrack.BLIS,
            examGroup = "Theory",
            titleEn = "BLIS-08: Computer Basics & Applications — TEE Solved",
            titleHi = "BLIS-08: कंप्यूटर मूल बातें एवं अनुप्रयोग — हल पत्र",
            yearAndShift = "June 2024 • VMOU TEE",
            durationAndMarks = "70 Marks • 3 Hrs",
            negativeMarking = "No negative marking",
            positiveMarks = 2f,
            negativeMarksFloat = 0f,
            questions = listOf(
                SolvedOldPaperQuestion(1, "MCQ • Quick Check", "Which is India's open-source integrated library management software promoted by INFLIBNET?", "INFLIBNET द्वारा विकसित/प्रचारित पुस्तकालय प्रबंधन सॉफ्टवेयर कौन-सा है?", listOf("SOUL", "Photoshop", "VLC", "AutoCAD"), listOf("SOUL", "Photoshop", "VLC", "AutoCAD"), 0, "SOUL (Software for University Libraries) by INFLIBNET; Koha is globally popular open-source ILMS.", "SOUL (INFLIBNET) तथा Koha प्रमुख पुस्तकालय प्रबंधन सॉफ्टवेयर हैं।"),
                SolvedOldPaperQuestion(2, "Sec B • Short Answer", "Explain MARC-21, Z39.50, and Barcode/RFID automation in modern libraries.", "आधुनिक पुस्तकालयों में MARC-21, Z39.50 व बारकोड/RFID की भूमिका समझाइए।", solutionEn = "MARC-21: Machine-Readable Cataloging standard for bibliographic record exchange (Tag 100=Author, 245=Title). Z39.50: Client-server protocol for federated OPAC searching. RFID: Contactless smart tags enabling fast self-checkout and anti-theft gates.", solutionHi = "MARC-21: मानक ग्रंथपरक रिकॉर्ड प्रारूप (टैग 100=लेखक, 245=शीर्षक)। Z39.50: OPAC खोज प्रोटोकॉल। RFID: संपर्क-रहित तीव्र निर्गम एवं सुरक्षा प्रणाली।")
            )
        )
    )
}
