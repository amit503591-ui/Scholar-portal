package com.example.data

data class GeneralComputerTopic(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val pointsEn: List<String>,
    val pointsHi: List<String>
)

data class GeneralComputerUnit(
    val id: String,
    val unitNo: Int,
    val category: String, // "Hardware", "Office & OS", "Networking", "Security & Tech"
    val titleEn: String,
    val titleHi: String,
    val topics: List<GeneralComputerTopic>,
    val examTip: String
)

object GeneralComputerCatalog {

    val categories = listOf("All", "Hardware", "Office & OS", "Networking", "Security & Tech")

    val units: List<GeneralComputerUnit> = listOf(
        GeneralComputerUnit(
            id = "gc_1", unitNo = 1, category = "Hardware",
            titleEn = "Computer Fundamentals, Generations & Types",
            titleHi = "कंप्यूटर मूलभूत बातें, पीढ़ियाँ एवं प्रकार",
            topics = listOf(
                GeneralComputerTopic(
                    "gc_1_t1", "Pioneers & 5 Generations of Computers", "जनक एवं कंप्यूटर की 5 पीढ़ियाँ",
                    listOf(
                        "Father of Computer: Charles Babbage (Analytical Engine) | Modern Computer: Alan Turing | First Programmer: Lady Ada Lovelace.",
                        "1st Gen (1940–56): Vacuum Tubes, Machine language (ENIAC, UNIVAC) | 2nd Gen (1956–63): Transistors, Assembly/COBOL/FORTRAN.",
                        "3rd Gen (1964–71): Integrated Circuits (IC — Jack Kilby & Robert Noyce) | 4th Gen (1971–Present): Microprocessors / VLSI (Intel 4004).",
                        "5th Gen (Present & Future): ULSI, Artificial Intelligence, Parallel Processing & Quantum Computing."
                    ),
                    listOf(
                        "कंप्यूटर के जनक: चार्ल्स बैबेज (एनालिटिकल इंजन) | आधुनिक कंप्यूटर: एलन ट्यूरिंग | प्रथम प्रोग्रामर: लेडी एडा लवलेस।",
                        "प्रथम पीढ़ी: वैक्यूम ट्यूब (ENIAC, UNIVAC) | द्वितीय: ट्रांजिस्टर (असेंबली/COBOL/FORTRAN)।",
                        "तृतीय: IC चिप (जैक किल्बी) | चतुर्थ: माइक्रोप्रोसेसर/VLSI (Intel 4004)।",
                        "पंचम पीढ़ी: ULSI, आर्टिफिशियल इंटेलिजेंस (AI) एवं क्वांटम कंप्यूटिंग।"
                    )
                ),
                GeneralComputerTopic(
                    "gc_1_t2", "Supercomputers, India & Von Neumann Model", "सुपरकंप्यूटर, भारत की उपलब्धियाँ एवं वॉन न्यूमैन मॉडल",
                    listOf(
                        "India's 1st Supercomputer: PARAM 8000 (1991, C-DAC Pune, Dr. Vijay Bhatkar). Fastest Indian AI Supercomputer: AIRAWAT.",
                        "Speed unit: Supercomputers measured in FLOPS | Microprocessors in GHz / MIPS.",
                        "Von Neumann Architecture (stored-program): Input → CPU (CU + ALU + Registers) + Memory → Output."
                    ),
                    listOf(
                        "भारत का प्रथम सुपरकंप्यूटर: परम 8000 (1991, C-DAC पुणे, डॉ. विजय भटकर)। प्रमुख AI सुपरकंप्यूटर: ऐरावत।",
                        "सुपरकंप्यूटर गति: FLOPS में मापी जाती है | सामान्य प्रोसेसर: GHz/MIPS में।",
                        "वॉन न्यूमैन आर्किटेक्चर (संग्रहित प्रोग्राम): इनपुट → CPU (CU+ALU+रजिस्टर) + मेमोरी → आउटपुट।"
                    )
                )
            ),
            examTip = "ENIAC = Electronic Numerical Integrator and Computer • C-DAC HQ = Pune • IC chips are made of Silicon (semiconductor)."
        ),
        GeneralComputerUnit(
            id = "gc_2", unitNo = 2, category = "Hardware",
            titleEn = "CPU, Memory Hierarchy & Storage Units",
            titleHi = "CPU, मेमोरी पदानुक्रम एवं भंडारण इकाइयाँ",
            topics = listOf(
                GeneralComputerTopic(
                    "gc_2_t1", "Memory Hierarchy & RAM vs ROM", "मेमोरी पदानुक्रम एवं RAM बनाम ROM",
                    listOf(
                        "Fastest → Slowest: CPU Registers > Cache (L1/L2/L3, SRAM) > Main RAM (DRAM) > SSD/HDD > Optical/Magnetic Tape.",
                        "Volatile (loses data on power off): Registers, Cache, RAM | Non-volatile: ROM, BIOS/UEFI, Flash, SSD, HDD.",
                        "SRAM (flip-flops, fast, cache) vs DRAM (capacitors, needs refresh). ROM types: PROM, EPROM (UV erase), EEPROM (electrical erase — flash)."
                    ),
                    listOf(
                        "सबसे तेज़ → धीमी: रजिस्टर > कैश (SRAM) > RAM (DRAM) > SSD/HDD > चुंबकीय टेप।",
                        "अस्थायी (Volatile): रजिस्टर, कैश, RAM | स्थायी (Non-volatile): ROM, SSD, HDD, पेन ड्राइव।",
                        "SRAM (तेज़, कैश में) बनाम DRAM (रिफ्रेश जरूरी)। ROM: PROM, EPROM (UV से मिटना), EEPROM (विद्युत से मिटना)।"
                    )
                ),
                GeneralComputerTopic(
                    "gc_2_t2", "Binary Memory Measurement Units", "मेमोरी मापन इकाइयाँ",
                    listOf(
                        "1 Bit (0 or 1) | 4 Bits = 1 Nibble | 8 Bits = 1 Byte (stores 1 ASCII character).",
                        "1 KB = 1,024 B | 1 MB = 1,024 KB | 1 GB = 1,024 MB | 1 TB = 1,024 GB | 1 PB = 1,024 TB.",
                        "Ascending order: Bit < Nibble < Byte < KB < MB < GB < TB < PB < EB < ZB < YB."
                    ),
                    listOf(
                        "1 बिट (0 या 1) | 4 बिट = 1 निबल | 8 बिट = 1 बाइट (1 अक्षर संग्रहित करता है)।",
                        "1 KB = 1,024 B | 1 MB = 1,024 KB | 1 GB = 1,024 MB | 1 TB = 1,024 GB | 1 PB = 1,024 TB।",
                        "बढ़ता क्रम: Bit < Nibble < Byte < KB < MB < GB < TB < PB < EB < ZB < YB।"
                    )
                )
            ),
            examTip = "BIOS stands for Basic Input Output System (stored in ROM/Flash) • POST = Power-On Self-Test."
        ),
        GeneralComputerUnit(
            id = "gc_3", unitNo = 3, category = "Hardware",
            titleEn = "Input, Output Devices, Printers & Ports",
            titleHi = "इनपुट-आउटपुट उपकरण, प्रिंटर एवं पोर्ट",
            topics = listOf(
                GeneralComputerTopic(
                    "gc_3_t1", "Specialized Input Devices & Printers", "विशेष इनपुट डिवाइस एवं प्रिंटर के प्रकार",
                    listOf(
                        "Optical readers: OMR (bubble sheets/exams), OCR (printed text to editable), MICR (bank cheques, magnetic ink), BCR (barcode).",
                        "Input + Output (both): Touch screen, Modem, Headset, Network Card (NIC), Fax machine.",
                        "Impact Printers (ribbon strike, noisy): Dot Matrix, Daisy Wheel, Drum/Line. Non-Impact (fast, quiet): Inkjet, Laser (toner), Thermal (POS bills)."
                    ),
                    listOf(
                        "ऑप्टिकल रीडर: OMR (परीक्षा शीट), OCR (टेक्स्ट स्कैन), MICR (बैंक चेक), BCR (बारकोड)।",
                        "इनपुट व आउटपुट दोनों: टच स्क्रीन, मॉडेम, हेडसेट, NIC, फैक्स।",
                        "इम्पैक्ट प्रिंटर (शोर वाले): डॉट मैट्रिक्स, डेज़ी व्हील। नॉन-इम्पैक्ट (तेज़): इंकजेट, लेज़र (टोनर), थर्मल (रसीद)।"
                    )
                ),
                GeneralComputerTopic(
                    "gc_3_t2", "Display Quality, Plotters & Ports", "डिस्प्ले गुणवत्ता, प्लॉटर एवं पोर्ट",
                    listOf(
                        "Printer speed: CPS (char/s), LPM (lines/m), PPM (pages/m) | Resolution: DPI (Dots Per Inch).",
                        "Plotter: Vector output for architectural blueprints/maps. Monitors: LCD, LED, OLED, AMOLED.",
                        "Ports: USB (Universal Serial Bus — Plug & Play), HDMI (digital audio+video), VGA (analog video), RJ-45 (Ethernet LAN)."
                    ),
                    listOf(
                        "प्रिंटर गति: CPS, LPM, PPM | गुणवत्ता: DPI (डॉट्स प्रति इंच)।",
                        "प्लॉटर: बड़े नक्शे व ब्लूप्रिंट प्रिंट करने हेतु। मॉनिटर: LCD, LED, OLED।",
                        "पोर्ट: USB (प्लग एंड प्ले), HDMI (ऑडियो+वीडियो), VGA (केवल वीडियो), RJ-45 (ईथरनेट LAN)।"
                    )
                )
            ),
            examTip = "Laser printer uses dry Toner & static electricity • MICR bank cheque code is 9 digits (City + Bank + Branch)."
        ),
        GeneralComputerUnit(
            id = "gc_4", unitNo = 4, category = "Office & OS",
            titleEn = "Operating Systems, Software & File Systems",
            titleHi = "ऑपरेटिंग सिस्टम, सॉफ्टवेयर एवं फाइल सिस्टम",
            topics = listOf(
                GeneralComputerTopic(
                    "gc_4_t1", "System vs Application Software & OS Types", "सिस्टम-एप्लिकेशन सॉफ्टवेयर एवं OS प्रकार",
                    listOf(
                        "System Software: OS (Windows, Linux, macOS, Android, iOS), Device Drivers, Compilers/Interpreters/Assemblers, Utilities.",
                        "Compiler (translates whole program at once, C/C++) vs Interpreter (line-by-line, Python/JS).",
                        "Booting: Cold Boot (power on from OFF) vs Warm Boot (Restart / Ctrl+Alt+Del). Linux kernel created by Linus Torvalds (1991, open source)."
                    ),
                    listOf(
                        "सिस्टम सॉफ्टवेयर: OS (Windows, Linux, Android), ड्राइवर, कंपाइलर/इंटरप्रेटर, यूटिलिटी।",
                        "कंपाइलर (पूरा प्रोग्राम एक साथ) बनाम इंटरप्रेटर (एक-एक पंक्ति)।",
                        "बूटिंग: कोल्ड बूट (बंद से चालू) बनाम वॉर्म बूट (रीस्टार्ट)। लिनक्स (ओपन सोर्स): लिनस टोरवाल्ड्स (1991)।"
                    )
                ),
                GeneralComputerTopic(
                    "gc_4_t2", "Common File Extensions & File Systems", "फाइल एक्सटेंशन एवं फाइल सिस्टम",
                    listOf(
                        "Windows file systems: NTFS (modern, large files, security), FAT32 (4 GB max file), exFAT | Linux: ext4.",
                        "Extensions: .docx (Word), .xlsx (Excel), .pptx (PowerPoint), .pdf (Portable Doc), .jpg/.png (Image), .mp3 (Audio), .mp4 (Video), .exe (Windows app), .apk (Android).",
                        "Trash/Recycle Bin: Delete moves to Bin; Shift + Delete permanently deletes (bypasses Recycle Bin)."
                    ),
                    listOf(
                        "फाइल सिस्टम: NTFS (विंडोज आधुनिक), FAT32 (अधिकतम 4GB फाइल), ext4 (लिनक्स)।",
                        "एक्सटेंशन: .docx, .xlsx, .pptx, .pdf, .jpg/.png, .mp3, .mp4, .exe, .apk (एंड्रॉयड)।",
                        "सामान्य Delete → रीसायकल बिन | Shift + Delete → स्थायी रूप से हटती है।"
                    )
                )
            ),
            examTip = "Open-source OS = Linux, Ubuntu, Android • Closed-source/Proprietary = Windows, macOS, iOS."
        ),
        GeneralComputerUnit(
            id = "gc_5", unitNo = 5, category = "Office & OS",
            titleEn = "MS Office: Word, Excel & PowerPoint",
            titleHi = "MS ऑफिस: वर्ड, एक्सेल एवं पॉवरपॉइंट",
            topics = listOf(
                GeneralComputerTopic(
                    "gc_5_t1", "MS Word & PowerPoint Essentials", "MS वर्ड एवं पॉवरपॉइंट महत्वपूर्ण तथ्य",
                    listOf(
                        "MS Word: Header/Footer, Mail Merge (bulk personalised letters), Track Changes, Watermark, Drop Cap, Gutter Margin (binding side).",
                        "Default Font/Margins, Page orientation: Portrait (default) & Landscape. Superscript (Ctrl+Shift++) / Subscript (Ctrl+=).",
                        "MS PowerPoint: Slide Master (consistent theme), Transitions (between slides) vs Animations (on objects). Start show: F5 | Current slide: Shift+F5."
                    ),
                    listOf(
                        "MS वर्ड: मेल मर्ज (सामूहिक पत्र), हेडर/फुटर, ड्रॉप कैप, गटर मार्जिन (बाइंडिंग हेतु)।",
                        "ओरिएंटेशन: पोर्ट्रेट (डिफ़ॉल्ट) व लैंडस्केप। सुपरस्क्रिप्ट (Ctrl+Shift++) / सबस्क्रिप्ट (Ctrl+=)।",
                        "पॉवरपॉइंट: स्लाइड मास्टर, ट्रांजिशन (स्लाइड के बीच), एनीमेशन (टेक्स्ट/चित्र)। स्लाइड शो: F5 | वर्तमान स्लाइड: Shift+F5।"
                    )
                ),
                GeneralComputerTopic(
                    "gc_5_t2", "MS Excel Formulas & Cell References", "MS एक्सेल सूत्र एवं सेल संदर्भ",
                    listOf(
                        "Every formula starts with '='. Workbook contains Worksheets (max 1,048,576 rows × 16,384 columns; last col XFD).",
                        "Key functions: SUM, AVERAGE, COUNT (numbers only), COUNTA (non-empty), MIN/MAX, IF, VLOOKUP/XLOOKUP, CONCAT.",
                        "Cell Reference: Relative (A1), Absolute (\$A\$1 — toggle with F4), Mixed (\$A1 or A\$1). Chart shortcut: F11. Fill Handle copies patterns."
                    ),
                    listOf(
                        "प्रत्येक सूत्र '=' से शुरू होता है। 10,48,576 पंक्तियाँ × 16,384 कॉलम (अंतिम कॉलम XFD)।",
                        "मुख्य सूत्र: SUM, AVERAGE, COUNT (केवल संख्या), COUNTA (गैर-रिक्त), IF, VLOOKUP।",
                        "सेल संदर्भ: सापेक्ष (A1), निरपेक्ष (\$A\$1 — F4 कुंजी से), मिश्रित (\$A1/A\$1)। चार्ट शॉर्टकट: F11।"
                    )
                )
            ),
            examTip = "In Excel, #### means column is too narrow • #DIV/0! = divided by zero • #REF! = invalid cell reference."
        ),
        GeneralComputerUnit(
            id = "gc_6", unitNo = 6, category = "Office & OS",
            titleEn = "DBMS, SQL Basics & Number Systems",
            titleHi = "DBMS, SQL एवं संख्या पद्धति (Number System)",
            topics = listOf(
                GeneralComputerTopic(
                    "gc_6_t1", "DBMS Keys, Normalization & SQL Commands", "DBMS कुंजियाँ, नॉर्मलाइज़ेशन एवं SQL",
                    listOf(
                        "Primary Key (unique + NOT NULL), Foreign Key (links tables), Candidate Key (minimal unique).",
                        "SQL Categories: DDL (CREATE, ALTER, DROP, TRUNCATE), DML (SELECT, INSERT, UPDATE, DELETE), DCL (GRANT, REVOKE), TCL (COMMIT, ROLLBACK).",
                        "ACID properties of transactions: Atomicity, Consistency, Isolation, Durability."
                    ),
                    listOf(
                        "प्राइमरी की (अद्वितीय + रिक्त नहीं), फॉरेन की (तालिकाएँ जोड़ने हेतु), कैंडिडेट की।",
                        "SQL: DDL (CREATE/ALTER/DROP), DML (SELECT/INSERT/UPDATE/DELETE), DCL (GRANT/REVOKE), TCL (COMMIT/ROLLBACK)।",
                        "लेनदेन के ACID गुण: परमाणुता, संगतता, पृथक्करण, स्थायित्व।"
                    )
                ),
                GeneralComputerTopic(
                    "gc_6_t2", "Binary, Octal, Hex & Character Encoding", "बाइनरी, ऑक्टल, हेक्साडेसिमल एवं एन्कोडिंग",
                    listOf(
                        "Bases: Binary (2: 0–1), Octal (8: 0–7), Decimal (10: 0–9), Hexadecimal (16: 0–9, A–F where A=10…F=15).",
                        "Quick conversion: Decimal 10 = Binary 1010 = Hex A | Decimal 255 = Binary 11111111 = Hex FF.",
                        "ASCII: 7-bit (128 chars) / Extended 8-bit (256 chars) | Unicode (UTF-8/16): Supports Hindi/Devanagari & all global scripts."
                    ),
                    listOf(
                        "आधार: बाइनरी (2), ऑक्टल (8), डेसिमल (10), हेक्साडेसिमल (16: 0–9 व A–F)।",
                        "उदाहरण: दशमलव 10 = बाइनरी 1010 = हेक्स A | दशमलव 255 = हेक्स FF।",
                        "ASCII: 7-बिट (128 अक्षर) | यूनिकोड (UTF-8/16): हिंदी/देवनागरी व विश्व की सभी भाषाएँ समर्थित।"
                    )
                )
            ),
            examTip = "Mnemonic: DELETE removes rows (can ROLLBACK), TRUNCATE empties fast, DROP removes the entire table structure."
        ),
        GeneralComputerUnit(
            id = "gc_7", unitNo = 7, category = "Networking",
            titleEn = "Computer Networks, OSI Model & Protocols",
            titleHi = "कंप्यूटर नेटवर्क, OSI मॉडल एवं प्रोटोकॉल",
            topics = listOf(
                GeneralComputerTopic(
                    "gc_7_t1", "Network Types, Topologies & Devices", "नेटवर्क प्रकार, टोपोलॉजी एवं डिवाइस",
                    listOf(
                        "Scale: PAN (Bluetooth, ~10m) < LAN (building, Ethernet/Wi-Fi) < MAN (city) < WAN (Internet — largest).",
                        "Topologies: Bus, Star (central Hub/Switch — most common), Ring, Mesh (highest reliability), Tree.",
                        "Devices: Repeater (boosts signal), Hub (broadcasts, Layer 1), Switch (MAC table, Layer 2), Router (IP routing, Layer 3), Gateway (different protocols)."
                    ),
                    listOf(
                        "आकार: PAN (ब्लूटूथ) < LAN (ऑफिस/इमारत) < MAN (शहर) < WAN (इंटरनेट)।",
                        "टोपोलॉजी: बस, स्टार (सबसे प्रचलित), रिंग, मेश (सर्वाधिक विश्वसनीय), ट्री।",
                        "उपकरण: रिपीटर (सिग्नल बढ़ाना), हब (L1), स्विच (MAC, L2), राउटर (IP, L3), गेटवे।"
                    )
                ),
                GeneralComputerTopic(
                    "gc_7_t2", "7 OSI Layers, Ports & IPv4 vs IPv6", "7 OSI परतें, पोर्ट एवं IPv4 बनाम IPv6",
                    listOf(
                        "OSI Layers (Top→Bottom): Application, Presentation, Session, Transport, Network, Data Link, Physical ('All People Seem To Need Data Processing').",
                        "Protocols/Ports: HTTP (80), HTTPS (443, encrypted), FTP (21), SSH (22), Telnet (23), SMTP (25, send mail), DNS (53), POP3 (110), IMAP (143).",
                        "IPv4 = 32-bit (4 octets, e.g., 192.168.1.1) | IPv6 = 128-bit (hexadecimal) | MAC address = 48-bit (physical hardware)."
                    ),
                    listOf(
                        "7 OSI परतें (ऊपर→नीचे): Application, Presentation, Session, Transport, Network, Data Link, Physical।",
                        "प्रोटोकॉल/पोर्ट: HTTP (80), HTTPS (443), FTP (21), SMTP (25, ईमेल भेजना), DNS (53), POP3 (110), IMAP (143)।",
                        "IPv4 = 32-बिट | IPv6 = 128-बिट | MAC एड्रेस = 48-बिट (भौतिक पता)।"
                    )
                )
            ),
            examTip = "SMTP sends emails (Simple Mail Transfer); POP3/IMAP receive emails • DNS translates domain names into IP addresses."
        ),
        GeneralComputerUnit(
            id = "gc_8", unitNo = 8, category = "Networking",
            titleEn = "Internet, Email & India/Rajasthan E-Governance",
            titleHi = "इंटरनेट, ईमेल एवं ई-गवर्नेंस सेवाएँ",
            topics = listOf(
                GeneralComputerTopic(
                    "gc_8_t1", "Web Basics, Browsers & Email Terms", "वेब मूलभूत, ब्राउज़र एवं ईमेल शब्दावली",
                    listOf(
                        "WWW invented by Tim Berners-Lee (1989). First email: Ray Tomlinson (1971, '@' symbol). Father of Internet: Vint Cerf & Bob Kahn.",
                        "URL = Protocol + Domain + Path. Cache speeds up loading; Cookies store session/preference data locally.",
                        "Email: TO (primary), CC (Carbon Copy — visible to all), BCC (Blind Carbon Copy — hidden from other recipients). Spam = unsolicited junk mail."
                    ),
                    listOf(
                        "WWW के आविष्कारक: टिम बर्नर्स-ली (1989)। प्रथम ईमेल: रे टॉमलिंसन (1971, '@' चिह्न)। इंटरनेट के जनक: विंट सर्फ।",
                        "URL = प्रोटोकॉल + डोमेन + पाथ। कैश (तेज़ लोडिंग) | कुकीज़ (उपयोगकर्ता डेटा संग्रहण)।",
                        "ईमेल: TO, CC (सबको दिखता है), BCC (अन्य प्राप्तकर्ताओं से गुप्त)। स्पैम = अनचाहे जंक ईमेल।"
                    )
                ),
                GeneralComputerTopic(
                    "gc_8_t2", "Digital India & Rajasthan E-Services", "डिजिटल इंडिया एवं राजस्थान की ई-सेवाएँ",
                    listOf(
                        "National E-Services: DigiLocker (paperless docs), UMANG (unified govt app), UPI/NPCI (2016), BHIM, GeM, SWAYAM, Aarogya Setu.",
                        "Rajasthan E-Services: e-Mitra (G2C kiosk network), SSO Rajasthan (Single Sign-On), Jan Aadhaar, Raj e-Vault, RajSampark (181 helpline).",
                        "E-Governance models: G2C (Govt to Citizen), G2B (Business), G2G (Govt), G2E (Employee)."
                    ),
                    listOf(
                        "राष्ट्रीय सेवाएँ: डिजिलॉकर, उमंग, UPI/NPCI (2016), भीम, GeM, स्वयं।",
                        "राजस्थान सेवाएँ: ई-मित्र (G2C कियोस्क), SSO राजस्थान, जन आधार, राज ई-वॉल्ट, राजसंपर्क (181)।",
                        "ई-गवर्नेंस प्रकार: G2C (नागरिक), G2B (व्यापार), G2G (सरकार), G2E (कर्मचारी)।"
                    )
                )
            ),
            examTip = "Web Browser (Chrome, Firefox, Edge, Safari) opens websites; Search Engine (Google, Bing, DuckDuckGo) searches them."
        ),
        GeneralComputerUnit(
            id = "gc_9", unitNo = 9, category = "Security & Tech",
            titleEn = "Cyber Security, Malware & IT Act 2000",
            titleHi = "साइबर सुरक्षा, मैलवेयर एवं IT एक्ट 2000",
            topics = listOf(
                GeneralComputerTopic(
                    "gc_9_t1", "Malware Types & Cyber Attacks", "मैलवेयर के प्रकार एवं साइबर हमले",
                    listOf(
                        "Virus (needs host file/human action) | Worm (self-replicates across network without host) | Trojan Horse (disguised as legitimate app).",
                        "Ransomware (encrypts files, demands ransom — WannaCry) | Spyware/Keylogger (secretly tracks keystrokes) | Adware (pop-up ads).",
                        "Phishing (fake emails/links stealing OTP/passwords), Spoofing (faking IP/sender), DDoS (overloading server with bot traffic), SQL Injection."
                    ),
                    listOf(
                        "वायरस (होस्ट फाइल आवश्यक) | वॉर्म (स्वयं नेटवर्क में फैलता है) | ट्रोजन हॉर्स (वैध ऐप जैसा छद्म)।",
                        "रैनसमवेयर (डेटा लॉक कर फिरौती — WannaCry) | स्पाइवेयर/कीलॉगर (चुपके से डेटा/कीस्ट्रोक्स चुराना)।",
                        "फ़िशिंग (फर्जी लिंक/ईमेल से पासवर्ड चोरी), स्पूफिंग, DDoS (सर्वर ओवरलोड), SQL इंजेक्शन।"
                    )
                ),
                GeneralComputerTopic(
                    "gc_9_t2", "Defences, Encryption & Indian Cyber Law", "बचाव उपाय, एन्क्रिप्शन एवं भारतीय साइबर कानून",
                    listOf(
                        "Defences: Firewall (filters network traffic), Antivirus, 2FA/MFA, Strong passphrases, Regular backups, HTTPS/SSL-TLS.",
                        "Encryption: Symmetric (1 shared key, AES) vs Asymmetric (Public + Private key pair, RSA). Digital Signature verifies authenticity.",
                        "IT Act 2000 (amended 2008) governs cybercrime & electronic records in India. CERT-In is India's nodal cyber incident response agency. Helpline: 1930."
                    ),
                    listOf(
                        "बचाव: फायरवॉल, एंटीवायरस, 2FA, मजबूत पासवर्ड, नियमित बैकअप, HTTPS/SSL।",
                        "एन्क्रिप्शन: सममित (AES — एक कुंजी) बनाम असममित (RSA — पब्लिक+प्राइवेट कुंजी)। डिजिटल हस्ताक्षर।",
                        "IT एक्ट 2000 (2008 संशोधन): भारत का साइबर कानून। CERT-In (साइबर आपात एजेंसी)। हेल्पलाइन: 1930।"
                    )
                )
            ),
            examTip = "National Cyber Crime Helpline = 1930 (cybercrime.gov.in) • First computer virus in history: Creeper (1971)."
        ),
        GeneralComputerUnit(
            id = "gc_10", unitNo = 10, category = "Security & Tech",
            titleEn = "AI, Cloud Computing, Shortcuts & Full Forms",
            titleHi = "AI, क्लाउड कंप्यूटिंग, शॉर्टकट्स एवं फुल फॉर्म्स",
            topics = listOf(
                GeneralComputerTopic(
                    "gc_10_t1", "Cloud, AI, IoT & Blockchain", "क्लाउड, AI, IoT एवं ब्लॉकचेन",
                    listOf(
                        "Cloud Models: IaaS (raw servers/VMs), PaaS (dev platform), SaaS (ready apps like Gmail/Docs). Public, Private & Hybrid clouds.",
                        "AI (John McCarthy coined term, 1956), Machine Learning (pattern learning), Deep Learning (neural networks), NLP & Generative AI/LLMs.",
                        "IoT (smart connected sensors/appliances) | Blockchain (decentralised immutable ledger)."
                    ),
                    listOf(
                        "क्लाउड मॉडल: IaaS (सर्वर), PaaS (प्लेटफॉर्म), SaaS (तैयार ऐप जैसे Gmail/Docs)।",
                        "AI शब्द जनक: जॉन मैकार्थी (1956)। ML, डीप लर्निंग, NLP एवं जनरेटिव AI।",
                        "IoT (स्मार्ट सेंसर उपकरण) | ब्लॉकचेन (विकेंद्रीकृत अपरिवर्तनीय बहीखाता)।"
                    )
                ),
                GeneralComputerTopic(
                    "gc_10_t2", "Top Keyboard Shortcuts & Must-Know Full Forms", "प्रमुख शॉर्टकट कुंजियाँ एवं फुल फॉर्म्स",
                    listOf(
                        "Ctrl+C/X/V (Copy/Cut/Paste) | Ctrl+Z/Y (Undo/Redo) | Ctrl+F/H (Find/Replace) | Ctrl+K (Hyperlink) | Win+D (Desktop) | Win+L (Lock).",
                        "F2 (Rename) | F5 (Refresh / Slideshow) | F7 (Spell Check) | F12 (Save As) | Alt+Tab (Switch app) | Ctrl+Shift+Esc (Task Manager).",
                        "Full forms: ALU (Arithmetic Logic Unit), CPU (Central Processing Unit), GPU (Graphics), USB (Universal Serial Bus), PDF (Portable Document Format), VPN (Virtual Private Network), QR (Quick Response), CAPTCHA (Turing test)."
                    ),
                    listOf(
                        "Ctrl+C/X/V | Ctrl+Z/Y (Undo/Redo) | Ctrl+F/H (खोजें/बदलें) | Ctrl+K (हाइपरलिंक) | Win+L (लॉक)।",
                        "F2 (नाम बदलें) | F5 (रिफ्रेश) | F7 (स्पेल चेक) | F12 (Save As) | Alt+Tab (स्विच) | Ctrl+Shift+Esc (टास्क मैनेजर)।",
                        "फुल फॉर्म: ALU, CPU, GPU, USB, PDF, VPN, QR (Quick Response), GUI (Graphical User Interface)।"
                    )
                )
            ),
            examTip = "Shift + F3 toggles UPPERCASE / lowercase / Title Case in MS Word • Ctrl + Home jumps to start of document."
        )
    )

    val practiceMcqs: List<BilingualMcq> = listOf(
        BilingualMcq("gcq_1", "Computer Knowledge", "Who is regarded as the Father of the Modern Computer?", "आधुनिक कंप्यूटर के जनक किसे माना जाता है?", listOf("Charles Babbage", "Alan Turing", "Tim Berners-Lee", "Von Neumann"), 1, "Alan Turing laid the theoretical foundation; Charles Babbage is Father of Computer.", "एलन ट्यूरिंग आधुनिक कंप्यूटर के जनक हैं।"),
        BilingualMcq("gcq_2", "Computer Knowledge", "Which component was used in 3rd-generation computers?", "तीसरी पीढ़ी के कंप्यूटरों में किस तकनीक का प्रयोग हुआ?", listOf("Vacuum Tubes", "Transistors", "Integrated Circuits (IC)", "VLSI"), 2, "3rd Gen (1964–71) used ICs invented by Jack Kilby.", "तीसरी पीढ़ी में IC चिप प्रयुक्त हुए।"),
        BilingualMcq("gcq_3", "Computer Knowledge", "1 Nibble is equal to how many bits?", "1 निबल कितने बिट के बराबर होता है?", listOf("2 bits", "4 bits", "8 bits", "16 bits"), 1, "4 bits = 1 Nibble; 8 bits = 1 Byte.", "4 बिट = 1 निबल; 8 बिट = 1 बाइट।"),
        BilingualMcq("gcq_4", "Computer Knowledge", "Which memory is volatile and loses content when power turns off?", "कौन-सी मेमोरी अस्थायी (Volatile) होती है?", listOf("ROM", "SSD", "RAM", "EEPROM"), 2, "RAM loses stored data when power is switched off.", "बिजली बंद होते ही RAM का डेटा मिट जाता है।"),
        BilingualMcq("gcq_5", "Computer Knowledge", "Which device reads bank cheque numbers printed with magnetic ink?", "बैंक चेक पर चुंबकीय स्याही से लिखे नंबर कौन-सा उपकरण पढ़ता है?", listOf("OMR", "OCR", "MICR", "BCR"), 2, "Magnetic Ink Character Recognition (MICR).", "MICR (मैग्नेटिक इंक कैरेक्टर रिकॉग्निशन)।"),
        BilingualMcq("gcq_6", "Computer Knowledge", "Which shortcut permanently deletes a file bypassing Recycle Bin?", "रीसायकल बिन में भेजे बिना फाइल को स्थायी रूप से हटाने की शॉर्टकट कुंजी?", listOf("Ctrl+D", "Alt+Del", "Shift+Delete", "Ctrl+Shift+D"), 2, "Shift + Delete permanently deletes selected items.", "Shift + Delete से फाइल स्थायी रूप से हटती है।"),
        BilingualMcq("gcq_7", "Computer Knowledge", "In MS Excel, every formula begins with which symbol?", "MS एक्सेल में प्रत्येक सूत्र किस चिह्न से शुरू होता है?", listOf("#", "=", "@", "$"), 1, "Excel formulas always start with '='.", "सूत्र हमेशा '=' से आरंभ होते हैं।"),
        BilingualMcq("gcq_8", "Computer Knowledge", "Which key toggles Absolute Reference (\$A\$1) in Excel?", "एक्सेल में एब्सोल्यूट सेल रेफरेंस (\$A\$1) के लिए कौन-सी कुंजी दबाई जाती है?", listOf("F2", "F4", "F7", "F11"), 1, "F4 cycles through A1, \$A\$1, A\$1, \$A1.", "F4 कुंजी सेल संदर्भ बदलती है।"),
        BilingualMcq("gcq_9", "Computer Knowledge", "Which SQL command removes the entire table structure permanently?", "कौन-सा SQL कमांड पूरी तालिका की संरचना हटा देता है?", listOf("DELETE", "TRUNCATE", "DROP", "ALTER"), 2, "DROP is a DDL command that removes both rows and structure.", "DROP पूरी तालिका की संरचना समाप्त कर देता है।"),
        BilingualMcq("gcq_10", "Computer Knowledge", "What is the bit length of an IPv6 address?", "IPv6 एड्रेस की लंबाई कितने बिट की होती है?", listOf("32-bit", "48-bit", "64-bit", "128-bit"), 3, "IPv4 = 32-bit, MAC = 48-bit, IPv6 = 128-bit.", "IPv6 = 128-बिट; IPv4 = 32-बिट।"),
        BilingualMcq("gcq_11", "Computer Knowledge", "Which protocol is used specifically to SEND emails?", "ईमेल भेजने के लिए मुख्यतः किस प्रोटोकॉल का प्रयोग होता है?", listOf("POP3", "IMAP", "SMTP", "FTP"), 2, "SMTP (Port 25) sends mail; POP3/IMAP receive mail.", "SMTP ईमेल भेजने हेतु प्रयुक्त होता है।"),
        BilingualMcq("gcq_12", "Computer Knowledge", "Which email field keeps other recipients' addresses hidden?", "ईमेल का कौन-सा फील्ड अन्य प्राप्तकर्ताओं के पते गुप्त रखता है?", listOf("TO", "CC", "BCC", "Subject"), 2, "BCC = Blind Carbon Copy.", "BCC (ब्लाइंड कार्बन कॉपी)।"),
        BilingualMcq("gcq_13", "Computer Knowledge", "Which malware self-replicates across networks without needing a host file?", "बिना होस्ट फाइल के नेटवर्क में स्वयं फैलने वाला मैलवेयर कौन-सा है?", listOf("Virus", "Worm", "Spyware", "Adware"), 1, "Worms self-propagate across networks autonomously.", "वॉर्म नेटवर्क पर स्वयं फैलता है।"),
        BilingualMcq("gcq_14", "Computer Knowledge", "India's National Cyber Crime Helpline number is:", "भारत का राष्ट्रीय साइबर अपराध हेल्पलाइन नंबर है:", listOf("1098", "181", "1930", "112"), 2, "Call 1930 or report at cybercrime.gov.in.", "1930 (cybercrime.gov.in)।"),
        BilingualMcq("gcq_15", "Computer Knowledge", "Which shortcut checks spelling and grammar in MS Word?", "MS वर्ड में स्पेलिंग व ग्रामर चेक करने की शॉर्टकट कुंजी कौन-सी है?", listOf("F2", "F5", "F7", "F12"), 2, "F7 opens Spelling & Grammar; F12 is Save As.", "F7 से स्पेल चेक और F12 से Save As खुलता है।")
    )
}
