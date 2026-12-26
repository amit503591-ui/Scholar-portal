package com.example.data

import com.example.data.model.ExamFactTopic

object BasicComputerInstructorCatalog {
    val topics: List<ExamFactTopic> = listOf(
        ExamFactTopic(
            id = "bci_fundamentals_digital_logic",
            subject = "Computer & IT",
            topic = "BCI Notes: Number Systems, Boolean Algebra & Digital Logic",
            level = "State",
            examTags = listOf("RSSB", "BCI", "Basic Computer Instructor", "Computer Anudeshak", "IA"),
            facts = listOf(
                "Number System Bases: Binary (base 2), Octal (base 8), Decimal (base 10), Hexadecimal (base 16: 0–9, A–F). Group 3 binary bits for Octal and 4 bits for Hexadecimal.",
                "Signed Representation: 2's complement = 1's complement + 1; gives a unique zero and wider negative range (−2^(n−1) to +2^(n−1) − 1).",
                "Character Codes: ASCII (7-bit = 128 chars; Extended 8-bit = 256), Unicode (UTF-8 variable 1–4 bytes, supports global scripts including Devanagari).",
                "Logic Gates & Universal Gates: NAND and NOR are Universal Gates (can realize ANY Boolean function). XOR outputs 1 when inputs differ; XNOR when inputs match.",
                "De Morgan's Theorems: (A·B)' = A' + B' and (A + B)' = A'·B'. K-Map groups powers of 2 (1, 2, 4, 8, 16) in Gray code order to minimize SOP/POS expressions.",
                "Combinational vs Sequential Circuits: Combinational (no memory — Adder, Subtractor, MUX, DEMUX, Encoder, Decoder). Sequential (has memory/clock — SR, JK, D, T Flip-Flops, Registers, Counters)."
            )
        ),
        ExamFactTopic(
            id = "bci_memory_office",
            subject = "Computer & IT",
            topic = "BCI Notes: Computer Architecture, Memory & MS Office",
            level = "State",
            examTags = listOf("RSSB", "BCI", "Basic Computer Instructor", "IA", "CET"),
            facts = listOf(
                "Memory Speed Hierarchy: Registers → L1/L2/L3 Cache (SRAM) → Main Memory (DRAM) → SSD (NVMe/SATA) → HDD → Optical/Tape.",
                "SRAM vs DRAM: SRAM uses flip-flops (faster, costlier, no refresh — used in Cache). DRAM uses capacitors (slower, denser, needs periodic refresh — used in RAM).",
                "ROM Variants: PROM (one-time programmable), EPROM (UV-light erasable), EEPROM (electrically erasable — basis of Flash/BIOS).",
                "CPU Registers: PC (next instruction address), IR (current instruction), MAR (memory address), MDR/MBR (data fetched/written), Accumulator (ALU intermediate results).",
                "MS Excel Essentials: Relative (A1), Absolute (\$A\$1), Mixed (\$A1/A\$1) references; key functions: =SUM(), =AVERAGE(), =COUNT(), =COUNTA(), =IF(), =VLOOKUP(), =INDEX()/MATCH().",
                "MS Word & PowerPoint: Mail Merge combines Main Document + Data Source; Ctrl+H (Replace), Ctrl+K (Hyperlink), F5 (Slideshow from start), Shift+F5 (from current slide)."
            )
        ),
        ExamFactTopic(
            id = "bci_programming_oop",
            subject = "Computer & IT",
            topic = "BCI Notes: C, C++, Java & Python Programming + OOP",
            level = "State",
            examTags = listOf("RSSB", "BCI", "Basic Computer Instructor", "Computer Anudeshak"),
            facts = listOf(
                "C Storage Classes: auto (stack, garbage default), register (CPU register hint), static (retains value across calls, default 0), extern (global linkage).",
                "Pointers & Dynamic Memory in C: malloc() allocates uninitialized bytes, calloc() zero-initializes, realloc() resizes, free() releases heap memory (prevents memory leaks).",
                "4 Pillars of OOP: Encapsulation (bundling data + methods with access control), Abstraction (hiding implementation), Inheritance (code reuse, IS-A), Polymorphism (compile-time overloading / runtime overriding).",
                "C++ Virtual Functions: Declared with 'virtual' keyword for dynamic/late binding via vtable/vptr. Pure virtual function (= 0) makes a class Abstract.",
                "Java Architecture: Source (.java) → javac → Bytecode (.class) → JVM interprets/JIT-compiles (WORA). String is immutable; StringBuilder is mutable (non-synchronized).",
                "Python Essentials: Dynamically typed, indented blocks; mutable types (list, dict, set) vs immutable types (int, float, str, tuple, frozenset). List comprehension: [x*x for x in range(5)]."
            )
        ),
        ExamFactTopic(
            id = "bci_dsa_algorithms",
            subject = "Computer & IT",
            topic = "BCI Notes: Data Structures, Trees, Graphs & Complexity",
            level = "State",
            examTags = listOf("RSSB", "BCI", "Basic Computer Instructor", "Computer Anudeshak"),
            facts = listOf(
                "Linear Structures: Array (O(1) random access, fixed/contiguous), Linked List (O(1) head insert, dynamic), Stack (LIFO — recursion, infix→postfix, undo), Queue (FIFO — CPU scheduling, BFS).",
                "Tree Traversals: Preorder (Root-L-R), Inorder (L-Root-R — gives sorted output for BST!), Postorder (L-R-Root — expression evaluation / deletion).",
                "Special Trees & Heaps: Max-Heap root holds largest key (Priority Queue / Heap Sort). AVL Tree keeps balance factor ∈ {−1, 0, +1} via LL, RR, LR, RL rotations.",
                "Graph Traversals: BFS uses Queue (shortest path in unweighted graph); DFS uses Stack/Recursion (cycle detection, topological sort). MST: Kruskal's & Prim's.",
                "Sorting Time Complexities: Merge Sort O(n log n) always (stable, O(n) space); Quick Sort O(n log n) avg / O(n²) worst; Heap Sort O(n log n) always (in-place); Insertion Sort O(n) best (nearly sorted).",
                "Searching: Linear Search O(n); Binary Search O(log n) — requires sorted array."
            )
        ),
        ExamFactTopic(
            id = "bci_operating_systems",
            subject = "Computer & IT",
            topic = "BCI Notes: Operating Systems, Scheduling & Deadlocks",
            level = "State",
            examTags = listOf("RSSB", "BCI", "Basic Computer Instructor", "Computer Anudeshak"),
            facts = listOf(
                "Process States: New → Ready → Running → Waiting/Blocked → Terminated. PCB (Process Control Block) stores PID, PC, registers, scheduling & memory info.",
                "CPU Scheduling: FCFS (non-preemptive, convoy effect), SJF (minimum avg waiting time, starvation risk), Round Robin (preemptive, time quantum), Priority Scheduling (aging fixes starvation).",
                "4 Coffman Deadlock Conditions (ALL must hold): Mutual Exclusion, Hold and Wait, No Preemption, Circular Wait. Banker's Algorithm performs deadlock avoidance (safe state check).",
                "Synchronization: Critical section rules — Mutual Exclusion, Progress, Bounded Waiting. Binary Semaphore (Mutex) handles locking; Counting Semaphore controls resource pool.",
                "Memory Management: Paging avoids external fragmentation (causes minor internal fragmentation). TLB speeds up page-table lookup. Virtual memory uses Demand Paging + Page Fault handling.",
                "Page Replacement & Thrashing: FIFO (suffers Belady's anomaly — more frames can increase faults), LRU & Optimal (do NOT suffer Belady's anomaly). Thrashing occurs when CPU spends more time swapping than executing."
            )
        ),
        ExamFactTopic(
            id = "bci_dbms_sql",
            subject = "Computer & IT",
            topic = "BCI Notes: DBMS, Normalization, ACID & SQL Queries",
            level = "State",
            examTags = listOf("RSSB", "BCI", "Basic Computer Instructor", "Computer Anudeshak", "IA"),
            facts = listOf(
                "Database Keys: Super Key (unique identifier), Candidate Key (minimal super key), Primary Key (chosen candidate key, NOT NULL & UNIQUE), Foreign Key (enforces referential integrity).",
                "Normalization Forms: 1NF (atomic values), 2NF (no partial dependency on composite key), 3NF (no transitive dependency), BCNF (every determinant is a candidate key — stricter than 3NF).",
                "ACID Properties: Atomicity (all or nothing), Consistency (valid state invariants), Isolation (concurrent transactions don't interfere), Durability (committed data survives crashes).",
                "SQL Sub-languages: DDL (CREATE, ALTER, DROP, TRUNCATE), DML (SELECT, INSERT, UPDATE, DELETE), DCL (GRANT, REVOKE), TCL (COMMIT, ROLLBACK, SAVEPOINT).",
                "DELETE vs TRUNCATE vs DROP: DELETE removes rows (can use WHERE, rollbackable, keeps schema); TRUNCATE clears all rows fast (DDL); DROP deletes table structure & data.",
                "WHERE vs HAVING & Joins: WHERE filters rows BEFORE grouping; HAVING filters groups AFTER GROUP BY. INNER JOIN returns matches only; LEFT/RIGHT/FULL OUTER include unmatched rows with NULLs."
            )
        ),
        ExamFactTopic(
            id = "bci_networks_cyber",
            subject = "Computer & IT",
            topic = "BCI Notes: Computer Networks, OSI/TCP-IP & Cyber Security",
            level = "State",
            examTags = listOf("RSSB", "BCI", "Basic Computer Instructor", "IA", "CET"),
            facts = listOf(
                "OSI 7 Layers (Bottom → Top): Physical (Bits/Hub) → Data Link (Frames/Switch/MAC) → Network (Packets/Router/IP) → Transport (Segments/TCP-UDP) → Session → Presentation (Encryption/Compression) → Application (HTTP/FTP/SMTP/DNS).",
                "IPv4 Classes (First Octet): Class A (1–126, /8), Class B (128–191, /16), Class C (192–223, /24), Class D (224–239, Multicast), Class E (240–255, Research). 127.x.x.x = Loopback.",
                "TCP vs UDP: TCP is connection-oriented, reliable, ordered, 3-way handshake (SYN → SYN-ACK → ACK). UDP is connectionless, faster, low overhead (DNS, streaming, VoIP).",
                "Key Ports: FTP (20/21), SSH (22), Telnet (23), SMTP (25), DNS (53), DHCP (67/68), HTTP (80), POP3 (110), IMAP (143), HTTPS (443).",
                "CIA Triad & Cryptography: Confidentiality, Integrity, Availability. Symmetric (AES, DES — shared key, fast) vs Asymmetric (RSA, ECC — public/private key pair, digital signatures).",
                "Threats & Defences: Phishing, SQL Injection, XSS, Ransomware, MitM, DDoS. Firewall filters traffic; IDS detects threats; IPS blocks threats; VPN encrypts tunnel."
            )
        ),
        ExamFactTopic(
            id = "bci_se_web_tech",
            subject = "Computer & IT",
            topic = "BCI Notes: Software Engineering, Testing & Web Technologies",
            level = "State",
            examTags = listOf("RSSB", "BCI", "Basic Computer Instructor", "Computer Anudeshak"),
            facts = listOf(
                "SDLC Models: Waterfall (linear, fixed specs), Prototype (early UI feedback), Spiral (Barry Boehm — risk-driven), Agile/Scrum (short sprints, continuous delivery).",
                "Design Quality Rule: High Cohesion (focused single module purpose) + Low Coupling (minimal inter-module dependency) produces maintainable software.",
                "Testing Types: Black-Box (functional — equivalence partitioning, boundary value analysis) vs White-Box (structural — branch/path coverage, cyclomatic complexity). Levels: Unit → Integration → System → Acceptance (UAT).",
                "HTML5 & CSS3: Semantic tags (<header>, <nav>, <main>, <article>, <section>, <footer>); CSS Box Model (Content → Padding → Border → Margin); specificity order: Inline > ID > Class > Element.",
                "HTTP Status Codes: 200 OK, 201 Created, 301 Moved Permanently, 400 Bad Request, 401 Unauthorized, 403 Forbidden, 404 Not Found, 500 Internal Server Error.",
                "XML vs JSON: XML is tag-based, verbose, supports schemas (XSD) & namespaces. JSON is lightweight key-value pairs, native to JavaScript/REST APIs."
            )
        ),
        ExamFactTopic(
            id = "bci_sad_co",
            subject = "Computer & IT",
            topic = "BCI Notes: System Analysis & Design (SAD) & Pipelining",
            level = "State",
            examTags = listOf("RSSB", "BCI", "Basic Computer Instructor", "Computer Anudeshak"),
            facts = listOf(
                "DFD (Data Flow Diagram): 4 symbols — External Entity (rectangle), Process (circle/rounded box), Data Store (open-ended box), Data Flow (arrow). Level-0 DFD is called the Context Diagram.",
                "Feasibility Study (TELOS): Technical, Economic (cost-benefit/ROI), Legal, Operational, Schedule feasibility.",
                "Instruction Cycle & Addressing: Fetch → Decode → Execute → Store. Modes: Immediate (constant in instruction), Direct (memory address), Indirect (pointer to address), Register, Indexed.",
                "RISC vs CISC: RISC (fixed-length instructions, load/store architecture, few modes, easy pipelining) vs CISC (variable-length, rich instructions, microprogrammed control).",
                "Pipeline Hazards: Structural (hardware conflict), Data (RAW/WAR/WAW dependency), Control (branch instruction stalls — mitigated by branch prediction).",
                "DMA (Direct Memory Access): Transfers bulk data directly between I/O device and RAM without continuous CPU intervention (Cycle Stealing / Burst mode)."
            )
        ),
        ExamFactTopic(
            id = "bci_pedagogy_ict",
            subject = "Pedagogy",
            topic = "BCI Notes: Computer Pedagogy, TPACK & Cyber Ethics",
            level = "State",
            examTags = listOf("RSSB", "BCI", "Basic Computer Instructor", "REET", "CTET"),
            facts = listOf(
                "TPACK Framework (Mishra & Koehler): Integrates Technological, Pedagogical, and Content Knowledge for effective ICT-based teaching.",
                "Bloom's Revised Taxonomy in CS: Remember (syntax) → Understand (trace code) → Apply (write loop) → Analyze (debug/complexity) → Evaluate (compare algorithms) → Create (build software project).",
                "Teaching Methods for CS: Lab Demonstration, Project-Based Learning (PBL), Pair Programming, Debugging Clinics, Flipped Classroom, Micro-teaching (short skill cycle).",
                "Assessment Types: Diagnostic (find prior gaps), Formative (continuous feedback during coding), Summative (final lab/exam rubric), Criterion-referenced vs Norm-referenced.",
                "Digital India Education Initiatives: SWAYAM (MOOCs), DIKSHA (school e-content), NPTEL (engineering/CS courses), e-Pathshala (NCERT textbooks), National Digital Library (NDLI).",
                "IT Act 2000 (amended 2008): Legal recognition to digital signatures & e-records; Sec 43/66 cover hacking & data theft; Sec 66C identity theft; Sec 66D cheating by personation."
            )
        )
    )

    val papers: List<PastQuestionPaper> = listOf(
        PastQuestionPaper(
            id = "rssb_bci_paper2_pyq",
            examName = "RSSB Basic Computer Instructor (Paper-II) Archive",
            year = "2022–2024",
            scope = "State",
            subject = "Computer Science, DBMS, OS & Networks",
            positiveMarks = 1f,
            negativeMarks = 0.33f,
            questions = listOf(
                PastPaperQuestion(1, "Which pair of logic gates is known as 'Universal Gates'?", listOf("AND and OR", "XOR and XNOR", "NAND and NOR", "AND and NOT"), 2, "NAND and NOR alone can construct any Boolean function or other gate."),
                PastPaperQuestion(2, "Which traversal of a Binary Search Tree (BST) always produces keys in sorted ascending order?", listOf("Preorder", "Inorder", "Postorder", "Level-order"), 1, "Inorder (Left → Root → Right) visits BST nodes in non-decreasing sorted order."),
                PastPaperQuestion(3, "Which Normal Form removes transitive dependency of non-key attributes on a candidate key?", listOf("1NF", "2NF", "3NF", "4NF"), 2, "2NF removes partial dependency; 3NF removes transitive dependency."),
                PastPaperQuestion(4, "Which of the following is NOT one of the four Coffman conditions for deadlock?", listOf("Mutual Exclusion", "Hold and Wait", "Circular Wait", "Preemption"), 3, "Deadlock requires 'No Preemption' (not Preemption)."),
                PastPaperQuestion(5, "In the OSI model, at which layer does a network Router primarily operate?", listOf("Physical Layer", "Data Link Layer", "Network Layer", "Transport Layer"), 2, "Routers forward packets using IP addresses at Layer 3 (Network Layer)."),
                PastPaperQuestion(6, "Which CPU scheduling algorithm is prone to the 'Convoy Effect'?", listOf("Round Robin", "FCFS", "SRTF", "Multilevel Queue"), 1, "In FCFS, short processes stuck behind one long CPU-bound process cause high average wait time."),
                PastPaperQuestion(7, "In SQL, which clause is used to filter grouped records after a GROUP BY operation?", listOf("WHERE", "HAVING", "ORDER BY", "DISTINCT"), 1, "WHERE filters individual rows before grouping; HAVING filters aggregated groups."),
                PastPaperQuestion(8, "Which sorting algorithm guarantees O(n log n) time complexity in the best, average, AND worst cases?", listOf("Quick Sort", "Insertion Sort", "Merge Sort", "Bubble Sort"), 2, "Merge Sort divides evenly every time, giving guaranteed O(n log n) (with O(n) auxiliary space)."),
                PastPaperQuestion(9, "Which HTTP status code indicates 'Not Found' on a web server?", listOf("301", "401", "403", "404"), 3, "404 Not Found means the requested resource could not be located on the server."),
                PastPaperQuestion(10, "Which of the following page replacement algorithms suffers from Belady's anomaly?", listOf("LRU", "Optimal", "FIFO", "LFU-Exact"), 2, "FIFO can paradoxically produce more page faults when allocated more memory frames.")
            )
        )
    )

    val expectedSets: List<ExpectedExamSet> = listOf(
        ExpectedExamSet(
            id = "exp_rssb_bci",
            examName = "RSSB Basic Computer Instructor (Paper-II)",
            category = "RSSB Rajasthan",
            targetCycle = "Next Paper 2025–26",
            positiveMarks = 1f,
            negativeMarks = 0.33f,
            trendSummary = "Strong emphasis on 2's complement/K-Map, C pointers & OOP, DBMS normalization/SQL, OS deadlock/paging, IPv4 subnetting, and CS Pedagogy.",
            highYieldTopics = listOf("DBMS & SQL", "OS & Deadlocks", "DSA & Trees", "Networking & OSI", "Digital Logic", "CS Pedagogy"),
            questions = listOf(
                ExpectedQuestionItem(1, "Digital Logic", "VERY HIGH", "What is the 2's complement of the 8-bit binary number 00001010?", listOf("11110101", "11110110", "11110111", "00001011"), 1, "1's complement is 11110101; adding 1 gives 11110110 (represents −10)."),
                ExpectedQuestionItem(2, "DBMS", "VERY HIGH", "Which SQL command removes all rows from a table quickly without deleting the table structure?", listOf("DROP", "TRUNCATE", "ALTER", "REVOKE"), 1, "TRUNCATE (DDL) empties the table and keeps its schema; DROP deletes the table itself."),
                ExpectedQuestionItem(3, "DSA", "HIGH", "Which data structure is best suited for evaluating a Postfix (Reverse Polish) arithmetic expression?", listOf("Queue", "Stack", "Graph", "Heap"), 1, "Operands are pushed onto a Stack and popped when an operator is encountered."),
                ExpectedQuestionItem(4, "Operating System", "VERY HIGH", "Which algorithm is used for deadlock AVOIDANCE by checking whether the system stays in a 'safe state'?", listOf("Round Robin", "Banker's Algorithm", "LRU Algorithm", "Prim's Algorithm"), 1, "Dijkstra's Banker's Algorithm checks resource allocation safety before granting requests."),
                ExpectedQuestionItem(5, "Networking", "HIGH", "Which IPv4 address block is reserved specifically for loopback testing (localhost)?", listOf("10.0.0.0/8", "127.0.0.0/8", "169.254.0.0/16", "224.0.0.0/4"), 1, "127.0.0.1 (within 127.0.0.0/8) is the loopback address for local self-testing."),
                ExpectedQuestionItem(6, "OOP / C++", "HIGH", "Which feature allows a C++ derived class to override a base class method resolved dynamically at runtime?", listOf("Function Overloading", "Virtual Function", "Inline Function", "Friend Function"), 1, "Virtual functions implement runtime polymorphism via dynamic binding (vtable)."),
                ExpectedQuestionItem(7, "Software Engg", "HIGH", "Which combination of module properties indicates the BEST maintainable software design?", listOf("High Coupling, Low Cohesion", "Low Coupling, High Cohesion", "High Coupling, High Cohesion", "Low Coupling, Low Cohesion"), 1, "Each module should do one focused task (high cohesion) with minimal dependencies (low coupling)."),
                ExpectedQuestionItem(8, "CS Pedagogy", "TRENDING", "In the TPACK framework for teaching Computer Science, the 'C' stands for:", listOf("Coding", "Content Knowledge", "Curriculum", "Computation"), 1, "TPACK = Technological, Pedagogical, and Content Knowledge.")
            )
        )
    )
}
