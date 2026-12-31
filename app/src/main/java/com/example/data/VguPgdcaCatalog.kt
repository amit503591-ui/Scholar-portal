package com.example.data

import com.example.data.model.ExamFactTopic

data class PgdcaQa(
    val qEn: String,
    val qHi: String,
    val options: List<String>,
    val correctIndex: Int,
    val ansEn: String,
    val ansHi: String
)

data class PgdcaModule(
    val id: String,
    val semester: Int, // 1 or 2
    val codeHint: String,
    val titleEn: String,
    val titleHi: String,
    val summaryEn: String,
    val summaryHi: String,
    val notes: List<Pair<String, String>>, // (English, Hindi)
    val snippetTitle: String = "",
    val snippet: String = "",
    val qas: List<PgdcaQa> = emptyList()
)

object VguPgdcaCatalog {

    const val UNIVERSITY_TITLE = "Vivekananda Global University (VGU), Jaipur — Online / CDOE"
    const val PROGRAM_NOTE = "1-Year (2-Semester) PGDCA • Theory + Practical Lab + Project Blueprint (Note: Check official VGU LMS for your batch's exact subject codes.)"

    val modules: List<PgdcaModule> = listOf(
        // ==================== SEMESTER 1 (5) ====================
        PgdcaModule(
            id = "vgu_pgdca_s1_it",
            semester = 1,
            codeHint = "Sem 1 • Core Theory",
            titleEn = "Introduction to IT & E-Commerce",
            titleHi = "सूचना प्रौद्योगिकी एवं ई-कॉमर्स का परिचय",
            summaryEn = "Computer fundamentals, memory hierarchy, I/O devices, number systems, software types & e-commerce models.",
            summaryHi = "कंप्यूटर मूल बातें, मेमोरी पदानुक्रम, इनपुट/आउटपुट उपकरण, संख्या पद्धति एवं ई-कॉमर्स मॉडल।",
            notes = listOf(
                "Computer Generations: 1st Vacuum Tubes (ENIAC) → 2nd Transistors → 3rd Integrated Circuits (IC) → 4th Microprocessors (VLSI) → 5th AI/ULSI." to "कंप्यूटर पीढ़ियाँ: प्रथम (वैक्यूम ट्यूब) → द्वितीय (ट्रांजिस्टर) → तृतीय (IC) → चतुर्थ (माइक्रोप्रोसेसर/VLSI) → पंचम (AI/ULSI)।",
                "Memory Hierarchy (Fastest → Largest): CPU Registers → L1/L2/L3 Cache → RAM (DRAM/SRAM) → SSD/HDD → Optical/Magnetic Tape." to "मेमोरी क्रम (तेज़ → बड़ी): रजिस्टर → कैश → RAM (अस्थायी) → SSD/HDD → टेप।",
                "Number Systems: Decimal (base 10), Binary (base 2), Octal (base 8), Hexadecimal (base 16: 0–9, A–F). 1 Byte = 8 bits; 1 Nibble = 4 bits." to "संख्या पद्धति: दशमलव (10), बाइनरी (2), ऑक्टल (8), हेक्साडेसिमल (16)। 1 बाइट = 8 बिट; 1 निबल = 4 बिट।",
                "E-Commerce Models: B2B (Alibaba/IndiaMART), B2C (Amazon/Flipkart), C2C (OLX/eBay), C2B (freelance/influencer), G2C (e-Mitra, UMANG). Payment modes: UPI, NEFT, RTGS, IMPS, SSL/TLS." to "ई-कॉमर्स मॉडल: B2B, B2C (अमेज़न), C2C (OLX), C2B, G2C (ई-मित्र/उमंग)। सुरक्षित भुगतान: UPI, NEFT, RTGS, SSL/TLS।"
            ),
            snippetTitle = "Quick Conversion Reference",
            snippet = """
Decimal 26  -> Binary: 11010  |  Octal: 32  |  Hex: 1A
1 KB = 1024 Bytes  |  1 MB = 1024 KB  |  1 GB = 1024 MB
Software: System (OS, Compiler) vs Application (Word, DBMS)
            """.trimIndent(),
            qas = listOf(
                PgdcaQa(
                    "Which type of memory is volatile and directly accessed by the CPU during program execution?",
                    "कौन-सी मेमोरी अस्थायी (volatile) होती है और प्रोग्राम चलने पर CPU द्वारा सीधे उपयोग होती है?",
                    listOf("ROM", "Hard Disk", "RAM", "DVD"), 2,
                    "RAM loses data when power is switched off and holds active programs/data.",
                    "RAM बिजली बंद होने पर डेटा खो देती है और सक्रिय प्रोग्राम रखती है।"
                ),
                PgdcaQa(
                    "Selling goods directly from one consumer to another on platforms like OLX represents:",
                    "OLX जैसे प्लेटफॉर्म पर एक उपभोक्ता द्वारा दूसरे उपभोक्ता को सामान बेचना कौन-सा मॉडल है?",
                    listOf("B2B", "B2C", "C2C", "G2C"), 2,
                    "C2C = Consumer-to-Consumer e-commerce model.",
                    "C2C अर्थात् उपभोक्ता-से-उपभोक्ता ई-कॉमर्स मॉडल।"
                )
            )
        ),
        PgdcaModule(
            id = "vgu_pgdca_s1_c",
            semester = 1,
            codeHint = "Sem 1 • Core Programming",
            titleEn = "Computer Programming using C",
            titleHi = "C भाषा में कंप्यूटर प्रोग्रामिंग",
            summaryEn = "Algorithms, flowcharts, data types, control loops, arrays, strings, functions, pointers, structures & file I/O.",
            summaryHi = "एल्गोरिथ्म, फ्लोचार्ट, डेटा टाइप, लूप, ऐरे, स्ट्रिंग, फ़ंक्शन, पॉइंटर, स्ट्रक्चर व फाइल हैंडलिंग।",
            notes = listOf(
                "Core Building Blocks: Tokens, Keywords (32 in ANSI C), Data Types (int, float, double, char), Format specifiers (%d, %f, %lf, %c, %s), Storage classes (auto, static, extern, register)." to "मुख्य घटक: कीवर्ड (32), डेटा टाइप (int, float, char), फॉर्मेट स्पेसीफायर (%d, %f, %c, %s), स्टोरेज क्लास (auto, static, extern, register)।",
                "Control Structures: if-else, switch-case, loops (for, while, do-while — exit controlled), jump statements (break, continue, goto, return)." to "नियंत्रण संरचना: if-else, switch, for/while/do-while (कम-से-कम 1 बार चलता है), break/continue।",
                "Pointers & Memory: Pointer stores memory address (& = address-of, * = dereference). Dynamic memory: malloc(), calloc(), realloc(), free() in <stdlib.h>." to "पॉइंटर: मेमोरी पता संग्रहीत करता है (& पता, * मान)। डायनामिक मेमोरी: malloc, calloc, realloc, free।",
                "Structure vs Union: struct allocates separate memory for every member (sum + padding); union shares the SAME memory equal to its largest member." to "Structure प्रत्येक सदस्य को अलग मेमोरी देता है; Union सबसे बड़े सदस्य के बराबर साझा मेमोरी देता है।"
            ),
            snippetTitle = "C Viva Template — Recursive Factorial & Pointer Swap",
            snippet = """
#include <stdio.h>
int fact(int n) { return (n <= 1) ? 1 : n * fact(n - 1); }
void swap(int *a, int *b) { int t = *a; *a = *b; *b = t; }
int main() {
    int x = 5, y = 9;
    swap(&x, &y);
    printf("Fact(5)=%d, x=%d, y=%d\n", fact(5), x, y);
    return 0;
}
            """.trimIndent(),
            qas = listOf(
                PgdcaQa(
                    "Which loop in C guarantees execution of its body at least once?",
                    "C में कौन-सा लूप कम-से-कम एक बार अवश्य चलता है?",
                    listOf("for loop", "while loop", "do-while loop", "nested if"), 2,
                    "do-while is an exit-controlled loop that evaluates the condition after the body.",
                    "do-while एक एग्जिट-कंट्रोल्ड लूप है जो शर्त बाद में जाँचता है।"
                ),
                PgdcaQa(
                    "Which library function frees dynamically allocated heap memory in C?",
                    "C में डायनामिक रूप से आवंटित मेमोरी को मुक्त करने का फ़ंक्शन कौन-सा है?",
                    listOf("delete()", "clear()", "free()", "release()"), 2,
                    "free(ptr) releases memory allocated by malloc/calloc/realloc.",
                    "free(ptr) फ़ंक्शन malloc/calloc की मेमोरी वापस लौटाता है।"
                )
            )
        ),
        PgdcaModule(
            id = "vgu_pgdca_s1_os_office",
            semester = 1,
            codeHint = "Sem 1 • Productivity",
            titleEn = "Windows OS & Office Automation",
            titleHi = "विंडोज़ ऑपरेटिंग सिस्टम व ऑफिस ऑटोमेशन",
            summaryEn = "OS functions, file systems (NTFS/FAT32), MS Word Mail Merge, Excel formulas/Pivot Tables & PowerPoint.",
            summaryHi = "OS कार्य, फाइल सिस्टम (NTFS/FAT32), MS Word मेल मर्ज, Excel सूत्र/पिवट टेबल व PowerPoint।",
            notes = listOf(
                "OS Fundamentals: Process scheduling, memory management, deadlock (4 Coffman conditions: Mutual Exclusion, Hold & Wait, No Preemption, Circular Wait), NTFS vs FAT32." to "OS कार्य: प्रोसेस शेड्यूलिंग, मेमोरी प्रबंधन, डेडलॉक (4 शर्तें), NTFS (बड़ी फाइल व सुरक्षा समर्थित) बनाम FAT32।",
                "MS Word (.docx): Mail Merge (Main doc + Data source), Header/Footer, Styles, Track Changes, Table of Contents. Shortcuts: Ctrl+J Justify, Ctrl+Shift+N Normal, Ctrl+H Replace." to "MS Word (.docx): मेल मर्ज, हेडर-फ़ुटर, ट्रैक चेंजेस, विषय-सूची। Ctrl+J (Justify), Ctrl+H (Replace)।",
                "MS Excel (.xlsx): Cell references (Relative A1, Absolute \$A\$1, Mixed \$A1). Core formulas: SUM, AVERAGE, IF, COUNTIF, VLOOKUP, XLOOKUP, INDEX-MATCH, PivotTable." to "MS Excel (.xlsx): सापेक्ष (A1) व निरपेक्ष (\$A\$1) संदर्भ। सूत्र: SUM, IF, COUNTIF, VLOOKUP, PivotTable।",
                "MS PowerPoint (.pptx): Slide Master (uniform design), Transitions (between slides) vs Animations (objects inside slide), F5 (from start), Shift+F5 (from current)." to "MS PowerPoint (.pptx): स्लाइड मास्टर, ट्रांज़िशन (स्लाइडों के बीच) बनाम एनीमेशन (ऑब्जेक्ट पर)। F5 से प्रारंभ।"
            ),
            snippetTitle = "Essential Excel Formulas Cheat-Sheet",
            snippet = """
=IF(B2>=40, "Pass", "Fail")
=COUNTIF(C2:C50, "Pass")
=VLOOKUP(101, A2:D20, 3, FALSE)
=SUMIFS(D2:D50, B2:B50, "Jaipur", C2:C50, "Sem1")
            """.trimIndent(),
            qas = listOf(
                PgdcaQa(
                    "In MS Excel, which symbol locks a row/column reference to make it absolute (e.g. \$A\$1)?",
                    "MS Excel में सेल संदर्भ को निरपेक्ष (absolute) बनाने हेतु किस चिह्न का उपयोग होता है?",
                    listOf("#", "\$", "&", "@"), 1,
                    "The dollar sign (\$) fixes column and/or row while copying formulas.",
                    "डॉलर चिह्न (\$) सूत्र कॉपी करते समय पंक्ति व स्तंभ को स्थिर रखता है।"
                )
            )
        ),
        PgdcaModule(
            id = "vgu_pgdca_s1_dbms",
            semester = 1,
            codeHint = "Sem 1 • Core Data",
            titleEn = "Database Management Systems (DBMS) & SQL",
            titleHi = "डेटाबेस प्रबंधन प्रणाली (DBMS) एवं SQL",
            summaryEn = "ER modeling, Keys, Normalization (1NF–BCNF), ACID transactions, Relational Algebra & SQL commands.",
            summaryHi = "ER मॉडल, कुंजियाँ, नॉर्मलाइज़ेशन (1NF–BCNF), ACID गुण एवं SQL कमांड।",
            notes = listOf(
                "3-Schema Architecture & Independence: External (View), Conceptual (Logical), Internal (Physical). Keys: Super, Candidate, Primary (unique + NOT NULL), Foreign (referential integrity)." to "3-स्तर वास्तुकला: बाह्य, तार्किक, आंतरिक। कुंजियाँ: प्राइमरी (अद्वितीय + NOT NULL), कैंडिडेट, फॉरेन की।",
                "Normalization: 1NF (atomic values) → 2NF (no partial dependency) → 3NF (no transitive dependency) → BCNF (every determinant is a candidate key)." to "नॉर्मलाइज़ेशन: 1NF (परमाणु मान) → 2NF (आंशिक निर्भरता नहीं) → 3NF (सकर्मक निर्भरता नहीं) → BCNF।",
                "ACID Properties: Atomicity (all or nothing), Consistency, Isolation, Durability. Concurrency control via 2PL (Two-Phase Locking)." to "ACID गुण: परमाणुता, संगति, पृथक्करण, स्थायित्व। समवर्तीता नियंत्रण: 2PL लॉकिंग।",
                "SQL Sub-languages: DDL (CREATE, ALTER, DROP, TRUNCATE), DML (SELECT, INSERT, UPDATE, DELETE), DCL (GRANT, REVOKE), TCL (COMMIT, ROLLBACK, SAVEPOINT)." to "SQL प्रकार: DDL (संरचना), DML (डेटा), DCL (अनुमति), TCL (ट्रांज़ैक्शन नियंत्रण)।"
            ),
            snippetTitle = "Core SQL Queries (Lab & Exam Favorite)",
            snippet = """
CREATE TABLE Students (
  roll INT PRIMARY KEY, name VARCHAR(50) NOT NULL,
  marks INT CHECK (marks BETWEEN 0 AND 100), dept_id INT
);
SELECT dept_id, AVG(marks) AS avg_m FROM Students
GROUP BY dept_id HAVING AVG(marks) >= 60 ORDER BY avg_m DESC;
            """.trimIndent(),
            qas = listOf(
                PgdcaQa(
                    "Which normal form removes transitive functional dependency?",
                    "कौन-सा नॉर्मल फॉर्म सकर्मक (transitive) निर्भरता को समाप्त करता है?",
                    listOf("1NF", "2NF", "3NF", "UNF"), 2,
                    "Third Normal Form (3NF) eliminates non-key → non-key dependencies.",
                    "3NF गैर-कुंजी से गैर-कुंजी निर्भरता को हटाता है।"
                ),
                PgdcaQa(
                    "Which SQL command permanently removes ALL rows while keeping table structure, and cannot usually be rolled back?",
                    "कौन-सा SQL कमांड तालिका की संरचना रखकर सभी पंक्तियाँ तेज़ी से हटाता है?",
                    listOf("DELETE", "TRUNCATE", "DROP", "ALTER"), 1,
                    "TRUNCATE is a DDL command that deallocates data pages but preserves schema.",
                    "TRUNCATE एक DDL कमांड है जो स्कीमा सुरक्षित रखकर डेटा हटाता है।"
                )
            )
        ),
        PgdcaModule(
            id = "vgu_pgdca_s1_lab",
            semester = 1,
            codeHint = "Sem 1 • Practical / Viva",
            titleEn = "Sem-1 Practical Lab (C + Office + DBMS)",
            titleHi = "सेमेस्टर-1 प्रायोगिक एवं मौखिकी (C + ऑफिस + DBMS)",
            summaryEn = "Top 10 C lab exercises, Mail Merge/Pivot steps, SQL JOIN viva & online submission checklist.",
            summaryHi = "शीर्ष 10 C लैब प्रोग्राम, मेल मर्ज/पिवट चरण एवं SQL JOIN मौखिकी प्रश्न।",
            notes = listOf(
                "Must-Practice C Programs: (1) Prime/Palindrome/Armstrong, (2) Fibonacci series, (3) Matrix addition & transpose, (4) Bubble Sort & Binary Search, (5) String reverse without strrev, (6) File copy using fgetc/fputc." to "महत्वपूर्ण C प्रोग्राम: अभाज्य/पैलिंड्रोम/आर्मस्ट्रांग, फिबोनाची, मैट्रिक्स गुणन, बबल सॉर्ट, बाइनरी सर्च व फाइल कॉपी।",
                "DBMS Practical Tasks: Create normalized Student/Library schema, insert records, run INNER/LEFT JOIN, GROUP BY + HAVING, Views & Triggers demo." to "DBMS कार्य: छात्र/पुस्तकालय तालिका निर्माण, INNER/LEFT JOIN, GROUP BY, View एवं Trigger।"
            ),
            snippetTitle = "C File Copy & SQL INNER JOIN",
            snippet = """
FILE *in = fopen("a.txt","r"), *out = fopen("b.txt","w");
int ch; while ((ch = fgetc(in)) != EOF) fputc(ch, out);
fclose(in); fclose(out);

-- SQL INNER JOIN:
SELECT s.name, d.dept_name FROM Students s
INNER JOIN Departments d ON s.dept_id = d.id;
            """.trimIndent()
        ),

        // ==================== SEMESTER 2 (5) ====================
        PgdcaModule(
            id = "vgu_pgdca_s2_oop",
            semester = 2,
            codeHint = "Sem 2 • Core Programming",
            titleEn = "Object-Oriented Programming (C++ / Java)",
            titleHi = "ऑब्जेक्ट-ओरिएंटेड प्रोग्रामिंग (C++ / Java)",
            summaryEn = "4 OOP pillars, constructors/destructors, overloading vs overriding, inheritance, interfaces & exceptions.",
            summaryHi = "OOP के 4 स्तंभ, कंस्ट्रक्टर, ओवरलोडिंग बनाम ओवरराइडिंग, इनहेरिटेंस एवं अपवाद हैंडलिंग।",
            notes = listOf(
                "4 OOP Pillars: Encapsulation (data + methods bundled), Abstraction (hiding complexity), Inheritance (code reuse via IS-A), Polymorphism (one interface, many forms)." to "OOP के 4 स्तंभ: एनकैप्सुलेशन, एब्स्ट्रैक्शन, इनहेरिटेंस (पुनर्उपयोग), पॉलीमॉर्फिज़्म (बहुरूपता)।",
                "Overloading vs Overriding: Method Overloading = compile-time polymorphism (same name, different params); Overriding = runtime polymorphism (subclass redefines superclass method; virtual in C++)." to "ओवरलोडिंग = कंपाइल-टाइम पॉलीमॉर्फिज़्म; ओवरराइडिंग = रनटाइम पॉलीमॉर्फिज़्म।",
                "Java Key Facts: Platform independent via JVM/bytecode; supports single class inheritance + multiple interfaces; Garbage Collection runs automatically; try-catch-finally for exceptions." to "Java: JVM व बाइटकोड से प्लेटफॉर्म स्वतंत्र; मल्टीपल इंटरफेस समर्थित; ऑटोमैटिक गार्बेज कलेक्शन।"
            ),
            snippetTitle = "Java Polymorphism + Exception Handling",
            snippet = """
class Shape { void draw() { System.out.println("Shape"); } }
class Circle extends Shape {
    @Override void draw() { System.out.println("Circle"); }
}
// Runtime polymorphism: Shape s = new Circle(); s.draw();
            """.trimIndent(),
            qas = listOf(
                PgdcaQa(
                    "Which OOP feature allows a subclass to provide a specific implementation of a parent class method?",
                    "कौन-सी OOP विशेषता उप-वर्ग को पैतृक वर्ग की विधि को पुनः परिभाषित करने देती है?",
                    listOf("Method Overloading", "Method Overriding", "Encapsulation", "Constructor Chaining"), 1,
                    "Method Overriding implements runtime polymorphism.",
                    "मेथड ओवरराइडिंग रनटाइम पॉलीमॉर्फिज़्म लागू करता है।"
                )
            )
        ),
        PgdcaModule(
            id = "vgu_pgdca_s2_dsa",
            semester = 2,
            codeHint = "Sem 2 • Core Algorithms",
            titleEn = "Data Structures & Algorithms (DSA)",
            titleHi = "डेटा स्ट्रक्चर एवं एल्गोरिथ्म (DSA)",
            summaryEn = "Time/space complexity (Big-O), arrays, stacks, queues, linked lists, trees, graphs, sorting & searching.",
            summaryHi = "समय/स्थान जटिलता (Big-O), स्टैक, क्यू, लिंक्ड लिस्ट, ट्री, ग्राफ, सॉर्टिंग व सर्चिंग।",
            notes = listOf(
                "Linear Structures: Stack (LIFO — undo, recursion, infix→postfix), Queue (FIFO — CPU scheduling, BFS), Linked List (dynamic nodes, O(1) head insert)." to "रैखिक संरचनाएँ: स्टैक (LIFO), क्यू (FIFO), लिंक्ड लिस्ट (डायनामिक नोड्स)।",
                "Trees & Traversals: Binary Search Tree (BST) gives O(log n) avg search; Inorder traversal (L-Root-R) of BST outputs SORTED order! Preorder (Root-L-R), Postorder (L-R-Root)." to "BST इनऑर्डर ट्रैवर्सल (L-Root-R) क्रमबद्ध (sorted) आउटपुट देता है।",
                "Sorting Complexities: Merge Sort O(n log n) guaranteed stable; Quick Sort O(n log n) avg / O(n²) worst; Bubble/Insertion/Selection O(n²). Binary Search = O(log n) on sorted array." to "मर्ज सॉर्ट O(n log n) स्थिर; क्विक सॉर्ट औसत O(n log n); बबल/इंसर्शन O(n²); बाइनरी सर्च O(log n)।"
            ),
            snippetTitle = "Infix to Postfix & Complexity Quick Table",
            snippet = """
Infix:   A + B * C       -> Postfix: A B C * +
Linear Search: O(n)      |  Binary Search: O(log n)
BFS (Graph): Queue       |  DFS (Graph): Stack / Recursion
            """.trimIndent(),
            qas = listOf(
                PgdcaQa(
                    "Which traversal of a Binary Search Tree (BST) prints elements in ascending sorted order?",
                    "बाइनरी सर्च ट्री (BST) का कौन-सा ट्रैवर्सल मानों को आरोही क्रम में देता है?",
                    listOf("Preorder", "Inorder", "Postorder", "Level-order"), 1,
                    "Inorder visits Left → Root → Right, producing sorted order in a BST.",
                    "इनऑर्डर (Left → Root → Right) आरोही क्रम देता है।"
                )
            )
        ),
        PgdcaModule(
            id = "vgu_pgdca_s2_web",
            semester = 2,
            codeHint = "Sem 2 • Web Development",
            titleEn = "Web Technologies (HTML5, CSS3 & JavaScript)",
            titleHi = "वेब प्रौद्योगिकी (HTML5, CSS3 एवं JavaScript)",
            summaryEn = "Semantic HTML5, forms, CSS Box Model/Flexbox/Grid, JS DOM events, HTTP/HTTPS & client-server model.",
            summaryHi = "HTML5 टैग, फॉर्म, CSS बॉक्स मॉडल/फ्लेक्सबॉक्स, JS DOM इवेंट्स एवं क्लाइंट-सर्वर मॉडल।",
            notes = listOf(
                "HTML5 Semantic Tags: <header>, <nav>, <main>, <article>, <section>, <aside>, <footer>; forms use <input>, <select>, GET (URL query) vs POST (request body, secure)." to "HTML5 टैग: header, nav, main, article, footer। फॉर्म: GET (URL में दिखता है) बनाम POST (सुरक्षित बॉडी)।",
                "CSS3 Essentials: Box Model (Content → Padding → Border → Margin). Layouts: Flexbox (1D row/col) & CSS Grid (2D). Selectors: #id > .class > tag." to "CSS बॉक्स मॉडल: Content → Padding → Border → Margin। Flexbox (1D), Grid (2D)।",
                "JavaScript & DOM: let/const/var, arrow functions, document.querySelector(), addEventListener(), form validation, JSON.parse()/stringify(), fetch() API." to "JavaScript: let/const, DOM इवेंट्स, फॉर्म वैलिडेशन, JSON व fetch()।"
            ),
            snippetTitle = "Minimal Responsive Form + JS Validation",
            snippet = """
<form id="f">
  <input id="email" type="email" required placeholder="Email">
  <button type="submit">Submit</button>
</form>
<script>
document.getElementById('f').addEventListener('submit', e => {
  if (!email.value.includes('@')) { e.preventDefault(); alert('Invalid'); }
});
</script>
            """.trimIndent(),
            qas = listOf(
                PgdcaQa(
                    "Which HTTP form method sends sensitive login credentials inside the request body instead of the URL?",
                    "कौन-सी HTTP विधि पासवर्ड जैसी संवेदनशील जानकारी URL की जगह रिक्वेस्ट बॉडी में भेजती है?",
                    listOf("GET", "POST", "HEAD", "TRACE"), 1,
                    "POST places payload in the HTTP body (pair with HTTPS for encryption).",
                    "POST डेटा को रिक्वेस्ट बॉडी में भेजती है (एन्क्रिप्शन हेतु HTTPS के साथ)।"
                )
            )
        ),
        PgdcaModule(
            id = "vgu_pgdca_s2_net",
            semester = 2,
            codeHint = "Sem 2 • Networking & Security",
            titleEn = "Computer Networks & Internet Security",
            titleHi = "कंप्यूटर नेटवर्क एवं इंटरनेट सुरक्षा",
            summaryEn = "Topologies, LAN/MAN/WAN, OSI 7-Layer & TCP/IP models, IPv4/IPv6, protocols, firewalls & cyber threats.",
            summaryHi = "टोपोलॉजी, OSI 7-लेयर मॉडल, TCP/IP, IPv4/IPv6, प्रोटोकॉल, फ़ायरवॉल एवं साइबर सुरक्षा।",
            notes = listOf(
                "OSI 7 Layers (Bottom→Top): Physical (Bits) → Data Link (Frames, Switch/MAC) → Network (Packets, Router/IP) → Transport (Segments, TCP/UDP) → Session → Presentation → Application (HTTP, FTP, DNS, SMTP)." to "OSI 7 परतें: Physical → Data Link (Switch/MAC) → Network (Router/IP) → Transport (TCP/UDP) → Session → Presentation → Application।",
                "Key Ports & Protocols: HTTP (80), HTTPS (443), FTP (20/21), SSH (22), Telnet (23), SMTP (25), DNS (53), POP3 (110), IMAP (143). TCP = connection-oriented reliable; UDP = fast connectionless." to "पोर्ट: HTTP 80, HTTPS 443, FTP 21, SSH 22, SMTP 25, DNS 53। TCP विश्वसनीय; UDP तेज़।",
                "IP Addressing & Security: IPv4 (32-bit, e.g., 192.168.1.1) vs IPv6 (128-bit hex). Threats: Phishing, Ransomware, SQL Injection, XSS, DDoS. Defenses: Firewall, TLS/SSL, 2FA, Antivirus, Backups." to "IPv4 (32-bit) बनाम IPv6 (128-bit)। खतरे: फ़िशिंग, रैंसमवेयर, SQLi, XSS, DDoS। सुरक्षा: फ़ायरवॉल, TLS, 2FA।"
            ),
            snippetTitle = "OSI Memory Mnemonic",
            snippet = """
Top -> Bottom: All People Seem To Need Data Processing
(Application, Presentation, Session, Transport, Network, Data Link, Physical)
            """.trimIndent(),
            qas = listOf(
                PgdcaQa(
                    "Which OSI layer is responsible for logical IP addressing and packet routing?",
                    "OSI की कौन-सी परत लॉजिकल IP एड्रेसिंग और पैकेट राउटिंग के लिए ज़िम्मेदार है?",
                    listOf("Data Link Layer", "Network Layer", "Transport Layer", "Session Layer"), 1,
                    "Layer 3 (Network Layer) uses routers and IP addresses to forward packets.",
                    "परत 3 (नेटवर्क लेयर) राउटर व IP पते से पैकेट भेजती है।"
                )
            )
        ),
        PgdcaModule(
            id = "vgu_pgdca_s2_project",
            semester = 2,
            codeHint = "Sem 2 • Lab & Project",
            titleEn = "Sem-2 Practical & Minor/Major Project Blueprint",
            titleHi = "सेमेस्टर-2 प्रायोगिक व प्रोजेक्ट रिपोर्ट मार्गदर्शिका",
            summaryEn = "Ready-to-use VGU Online PGDCA project report structure, SDLC diagrams, high-scoring project ideas & viva prep.",
            summaryHi = "प्रोजेक्ट रिपोर्ट प्रारूप, SDLC आरेख, प्रोजेक्ट विचार एवं मौखिकी तैयारी।",
            notes = listOf(
                "Recommended Project Topics: (1) Student Attendance & Fee Portal, (2) Library Management System (SQL + Web/Java), (3) Clinic Appointment Scheduler, (4) Inventory & GST Billing App, (5) Online Quiz & Result Dashboard." to "उत्कृष्ट प्रोजेक्ट विषय: छात्र उपस्थिति पोर्टल, पुस्तकालय प्रबंधन प्रणाली, क्लिनिक अपॉइंटमेंट, GST बिलिंग व ऑनलाइन क्विज़ पोर्टल।",
                "Standard Report Chapters (40–60 pages): 1. Title & Certificate, 2. Abstract & Acknowledgement, 3. Problem Statement & Objectives, 4. SRS (Hardware/Software), 5. System Design (DFD L0/L1, ER Diagram, Flowcharts), 6. Database Schema & Code Highlights, 7. Screenshots & Test Cases, 8. Conclusion & Future Scope." to "रिपोर्ट अध्याय: प्रमाण-पत्र, सारांश, समस्या कथन, SRS, DFD/ER आरेख, डेटाबेस स्कीमा, कोड, स्क्रीनशॉट, टेस्ट केस एवं निष्कर्ष।",
                "Top Viva Tips: Explain WHY you normalized tables to 3NF, trace one login/insert flow end-to-end, know every library/API used, and keep a 3-slide backup PPT ready." to "मौखिकी टिप्स: 3NF क्यों चुना यह स्पष्ट करें, एक पूरा लॉगिन/डेटा प्रवाह समझाएँ एवं सभी प्रयुक्त लाइब्रेरी याद रखें।"
            )
        )
    )

    val asExamFactTopics: List<ExamFactTopic> by lazy {
        modules.map { m ->
            ExamFactTopic(
                id = m.id,
                subject = "Computer & IT",
                topic = "VGU Online PGDCA (Sem ${m.semester}): ${m.titleEn}",
                level = "National",
                examTags = listOf("VGU Jaipur", "PGDCA", "Online", "Sem ${m.semester}"),
                facts = listOf(m.summaryEn) + m.notes.map { (en, hi) -> "$en | हिंदी: $hi" }
            )
        }
    }
}
