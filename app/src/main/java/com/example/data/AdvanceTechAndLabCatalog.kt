package com.example.data

object AdvanceTechAndLabCatalog {

    val packs: List<AdvancePackMeta> = listOf(
        AdvancePackMeta("pgdca_lab", AdvancePackDomain.TECH_LIBRARY, "PGDCA Practical & Code Lab", "PGDCA प्रैक्टिकल व कोड लैब", "SQL, DBMS, Python, C/C++, Excel, OSI & IT Act", "SQL, DBMS, Python, C/C++, Excel, OSI व IT कानून"),
        AdvancePackMeta("blis_lab", AdvancePackDomain.TECH_LIBRARY, "BLIS Cataloguing & CC/DDC", "BLIS वर्गीकरण व सूचीकरण", "CC/DDC call numbers, AACR-2, MARC-21 & Five Laws", "CC/DDC कॉल नंबर, AACR-2, MARC-21 व 5 सूत्र"),
        AdvancePackMeta("office_drafting", AdvancePackDomain.TECH_LIBRARY, "Office Drafting & Glossary", "कार्यालय लेखन व शब्दावली", "Govt letters & EN⇄HI administrative terminology", "शासकीय पत्र प्रारूप व प्रशासनिक शब्दावली")
    )

    val entries: List<AdvanceStudyEntry> = listOf(
        // PGDCA Practical Lab & Code Pack
        AdvanceStudyEntry(
            "pg_1", "pgdca_lab", "SQL",
            "DDL vs DML vs DCL vs TCL", "SQL कमांड श्रेणियाँ",
            "DDL defines schema (CREATE, ALTER, DROP, TRUNCATE). DML edits rows (SELECT, INSERT, UPDATE, DELETE). DCL controls access (GRANT, REVOKE). TCL manages transactions (COMMIT, ROLLBACK).",
            "DDL संरचना बदलता है; DML डेटा बदलता है; DCL अनुमति देता है; TCL ट्रांज़ैक्शन संभालता है।",
            "SELECT dept, COUNT(*) FROM emp WHERE sal > 25000 GROUP BY dept HAVING COUNT(*) >= 3 ORDER BY dept;"
        ),
        AdvanceStudyEntry(
            "pg_2", "pgdca_lab", "SQL",
            "SQL Joins & Second Highest Salary", "SQL JOIN व दूसरा उच्चतम वेतन",
            "INNER JOIN returns matched rows only. LEFT JOIN keeps all left-table rows. DELETE can be rolled back (WHERE allowed); TRUNCATE resets table swiftly.",
            "INNER JOIN केवल मेल खाते रिकॉर्ड दिखाता है; LEFT JOIN बाईं तालिका के सभी रिकॉर्ड रखता है।",
            "SELECT MAX(salary) FROM emp WHERE salary < (SELECT MAX(salary) FROM emp);"
        ),
        AdvanceStudyEntry(
            "pg_3", "pgdca_lab", "DBMS",
            "Normalization Rules (1NF to BCNF)", "नॉर्मलाइज़ेशन (1NF से BCNF)",
            "1NF: Atomic values only. 2NF: No partial dependency on composite PK. 3NF: No transitive dependency (non-key → non-key). BCNF: Every determinant is a candidate key.",
            "1NF: परमाणु मान; 2NF: आंशिक निर्भरता नहीं; 3NF: संक्रामक निर्भरता नहीं; BCNF: हर निर्धारक कैंडिडेट की।",
            "ACID: Atomicity | Consistency | Isolation | Durability"
        ),
        AdvanceStudyEntry(
            "pg_4", "pgdca_lab", "Python",
            "Mutable vs Immutable & Slicing", "Python म्यूटेबल व स्लाइसिंग",
            "Mutable: list, dict, set. Immutable: int, float, str, tuple. Slicing syntax [start:stop:step] excludes stop index.",
            "म्यूटेबल: list, dict, set। इम्यूटेबल: str, tuple, int।",
            "s = 'SCHOLAR'\nprint(s[::-1])      # RALOHCS\nprint(s[0:4:2])     # SH"
        ),
        AdvanceStudyEntry(
            "pg_5", "pgdca_lab", "C / C++",
            "Pointer, Static & Pre-Increment", "C/C++ पॉइंटर व आउटपुट ट्रिक",
            "Pointers hold memory addresses. 'static' local variables preserve value across function calls. Pre-increment (++x) increments before use.",
            "पॉइंटर मेमोरी एड्रेस रखता है; static वेरिएबल कॉल के बीच अपना मान बचाकर रखता है।",
            "int x = 5;\nprintf(\"%d\", ++x * 2); // Output: 12"
        ),
        AdvanceStudyEntry(
            "pg_6", "pgdca_lab", "Excel",
            "Top Competitive Exam Excel Formulas", "प्रमुख Excel फ़ॉर्मूले",
            "SUM, AVERAGE, COUNT (numbers only), COUNTA (non-empty), IF, VLOOKUP(val, table, col, FALSE), XLOOKUP, CONCAT. Cell lock uses '$' (\$A\$1).",
            "COUNT केवल संख्या गिनता है; COUNTA सभी गैर-खाली सेल। एब्सोल्यूट रेफ़रेंस के लिए $ लगाएँ।",
            "=IF(A1>=40,\"Pass\",\"Fail\") | =VLOOKUP(E2,A2:C50,3,FALSE)"
        ),
        AdvanceStudyEntry(
            "pg_7", "pgdca_lab", "Networking",
            "OSI 7 Layers & Famous Port Numbers", "OSI 7 परतें व पोर्ट नंबर",
            "Physical → Data Link → Network (IP/Router) → Transport (TCP/UDP) → Session → Presentation (SSL/Encryption) → Application. HTTP 80, HTTPS 443, FTP 21, SSH 22, DNS 53, SMTP 25.",
            "नेटवर्क परत: IP व राउटर; ट्रांसपोर्ट: TCP/UDP। HTTP 80, HTTPS 443, DNS 53, SSH 22।",
            "Please Do Not Throw Sausage Pizza Away"
        ),
        AdvanceStudyEntry(
            "pg_8", "pgdca_lab", "Cyber Law",
            "IT Act 2000 & Cyber Hygiene", "सूचना प्रौद्योगिकी अधिनियम 2000",
            "Section 43: Unauthorized access penalty; Sec 66C: Identity theft; Sec 66D: Cheating by personation using computer; Sec 67: Publishing obscene material. CERT-In is India's cyber incident agency.",
            "धारा 66C: पहचान चोरी; 66D: ऑनलाइन ठगी। CERT-In भारत की साइबर सुरक्षा नोडल एजेंसी है।",
            "National Cyber Crime Helpline: 1930 | cybercrime.gov.in"
        ),

        // BLIS Cataloguing & Classification Workbook
        AdvanceStudyEntry(
            "bl_1", "blis_lab", "5 Laws",
            "Ranganathan's Five Laws (1931)", "डॉ. रंगनाथन के पाँच सूत्र (1931)",
            "1. Books are for use. 2. Every reader his/her book. 3. Every book its reader. 4. Save the time of the reader. 5. The library is a growing organism.",
            "1. पुस्तकें उपयोग के लिए हैं। 2. प्रत्येक पाठक को उसकी पुस्तक। 3. प्रत्येक पुस्तक को उसका पाठक। 4. पाठक का समय बचाएँ। 5. पुस्तकालय वर्धनशील संस्था है।"
        ),
        AdvanceStudyEntry(
            "bl_2", "blis_lab", "CC",
            "Colon Classification (PMEST Formula)", "कोलन वर्गीकरण (PMEST सूत्र)",
            "Faceted scheme by S.R. Ranganathan (1933). Fundamental categories: Personality (,), Matter (;), Energy (:), Space (.), Time ('). Call Number = Class No + Book No + Collection No.",
            "P व्यक्तित्व (,), M पदार्थ (;), E ऊर्जा (:), S स्थान (.), T समय (')।",
            "Class No: 2 = Library Sci | O = Literature | V = History | X = Economics"
        ),
        AdvanceStudyEntry(
            "bl_3", "blis_lab", "DDC",
            "DDC 10 Main Classes (Melvil Dewey, 1876)", "DDC के 10 मुख्य वर्ग",
            "000 Computer/Generalities, 100 Philosophy, 200 Religion, 300 Social Sciences, 400 Language, 500 Science, 600 Technology, 700 Arts, 800 Literature, 900 History & Geography.",
            "000 सामान्य/कंप्यूटर, 100 दर्शन, 200 धर्म, 300 समाज विज्ञान, 400 भाषा, 500 विज्ञान, 600 प्रौद्योगिकी, 700 कला, 800 साहित्य, 900 इतिहास।",
            "Example: 020 = Library & Info Sci | 954.4 = Rajasthan History"
        ),
        AdvanceStudyEntry(
            "bl_4", "blis_lab", "MARC-21",
            "Key MARC-21 & AACR-2 Fields", "MARC-21 व AACR-2 टैग",
            "020 ISBN, 082 DDC No, 100 Personal Author, 245 Title Statement, 250 Edition, 260/264 Publication, 300 Physical Desc, 650 Subject Heading. AACR-2 has 8 areas of bibliographic description.",
            "020 ISBN, 100 मुख्य लेखक, 245 शीर्षक, 264 प्रकाशन, 650 विषय शीर्षक। AACR-2 में 8 क्षेत्र।"
        ),
        AdvanceStudyEntry(
            "bl_5", "blis_lab", "Acts",
            "Indian Library Acts & Associations", "भारत के पुस्तकालय अधिनियम व संघ",
            "Madras Public Libraries Act 1948 (1st in India). Rajasthan Public Libraries Act: 2006. Delivery of Books Act: 1954 (amended 1956 for newspapers). ILA (1933), IFLA (1927), RRRLF (1972, Kolkata).",
            "मद्रास अधिनियम 1948 (प्रथम); राजस्थान सार्वजनिक पुस्तकालय अधिनियम 2006; ILA (1933), RRRLF (1972)।"
        ),
        AdvanceStudyEntry(
            "bl_6", "blis_lab", "Automation",
            "Library Automation & Standards", "पुस्तकालय ऑटोमेशन व मानक",
            "Open-source ILS: Koha, DSpace (repository). Protocols: Z39.50 (cataloguing search), OAI-PMH (metadata harvesting), RFID (circulation & security), SOUL (by INFLIBNET, Ahmedabad).",
            "Koha व DSpace ओपन-सोर्स; SOUL (INFLIBNET, गांधीनगर); Z39.50 व RFID मानक।"
        ),

        // Office Drafting & Administrative Glossary
        AdvanceStudyEntry(
            "od_1", "office_drafting", "Draft",
            "Ardh-Shasakiya Patra (D.O. Letter)", "अर्ध-शासकीय पत्र (D.O. प्रारूप)",
            "Used for personal/urgent attention between officers of equal rank. Uses 'Dear Shri/Smt...' salutation, first-person tone ('I shall be grateful'), and 'Yours sincerely' closing.",
            "समान स्तर के अधिकारियों के मध्य व्यक्तिगत/शीघ्र कार्यवाही हेतु। संबोधन: प्रिय श्री..., समापन: भवनिष्ठ।",
            "D.O. No. / अर्ध-शा. पत्र क्र.: ____  |  दिनांक: ____\nप्रिय श्री ____,\n...\nभवनिष्ठ (Yours sincerely)"
        ),
        AdvanceStudyEntry(
            "od_2", "office_drafting", "Draft",
            "Office Memorandum (OM)", "कार्यालय ज्ञापन (OM प्रारूप)",
            "Used for correspondence between ministries/departments of the same govt. No salutation ('Sir') and no complimentary close ('Yours faithfully'). Written in third person.",
            "समान स्तर के विभागों के बीच। इसमें संबोधन (महोदय) व समापन (भवदीय) नहीं लिखा जाता; अन्य पुरुष शैली।",
            "Subject: ____\nThe undersigned is directed to refer to..."
        ),
        AdvanceStudyEntry(
            "od_3", "office_drafting", "Draft",
            "Gazette Notification / Press Release", "अधिसूचना व प्रेस विज्ञप्ति",
            "Notification announces statutory rules, appointments, or policy orders in the Official Gazette. Press Release informs the public via media with a release date/time embargo.",
            "अधिसूचना राजपत्र में वैधानिक आदेश/नियुक्ति हेतु; प्रेस विज्ञप्ति मीडिया द्वारा जन-सूचना हेतु।"
        ),
        AdvanceStudyEntry(
            "od_4", "office_drafting", "Glossary",
            "Administrative Glossary (A–M)", "प्रशासनिक शब्दावली (A–M)",
            "Abatement = उपशमन | Adjournment = स्थगन | Affidavit = शपथ-पत्र | Amendment = संशोधन | Appropriation = विनियोग | Autonomy = स्वायत्तता | Circular = परिपत्र | Corrigendum = शुद्धि-पत्र | Deputation = प्रतिनियुक्ति | Endorsement = पृष्ठांकन | Gazette = राजपत्र | Memorandum = ज्ञापन।",
            "सरकारी व RSSB/RPSC परीक्षाओं में सर्वाधिक पूछे जाने वाले हिंदी-अंग्रेज़ी प्रशासनिक शब्द।"
        ),
        AdvanceStudyEntry(
            "od_5", "office_drafting", "Glossary",
            "Administrative Glossary (N–Z)", "प्रशासनिक शब्दावली (N–Z)",
            "Noting = टिप्पण | Ordinance = अध्यादेश | Quorum = गणपूर्ति | Ratification = अनुसमर्थन | Rejoinder = प्रत्युत्तर | Reminder = अनुस्मारक | Resolution = संकल्प | Sanction = स्वीकृति | Standing Order = स्थायी आदेश | Statutory = सांविधिक | Summons = समन | Verification = सत्यापन।",
            "टिप्पण (Noting), अनुस्मारक (Reminder), गणपूर्ति (Quorum), अनुसमर्थन (Ratification)।"
        )
    )
}
