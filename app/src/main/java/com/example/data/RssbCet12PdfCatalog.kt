package com.example.data

import com.example.data.model.ExamFactTopic

data class Cet12WeightageRow(
    val section: String,
    val approxQuestions: String,
    val weightage: String,
    val coreFormats: String
)

data class Cet12QaItem(
    val num: Int,
    val formatTag: String, // "Match List", "Statement I & II", "Representative PYQ", "Expected Next"
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val solution: String,
    val shortTrick: String
)

data class Cet12ClusterPack(
    val id: String,
    val subjectArea: String,
    val title: String,
    val hindiTitle: String,
    val booklets: String,
    val recurringPattern: String,
    val masterTrickEn: String,
    val masterTrickHi: String,
    val expectedHighlights: List<String>,
    val keyFacts: List<String>,
    val questions: List<Cet12QaItem>
) {
    fun toExamFactTopic(): ExamFactTopic = ExamFactTopic(
        id = id,
        subject = when {
            subjectArea.contains("Polity", true) -> "Polity"
            subjectArea.contains("Economy", true) -> "Economy"
            subjectArea.contains("Science", true) -> "Science & Tech"
            subjectArea.contains("Computer", true) -> "Computer & IT"
            subjectArea.contains("Maths", true) -> "Quant & Reasoning"
            subjectArea.contains("Hindi", true) || subjectArea.contains("English", true) -> "English & Laws"
            else -> "State Special"
        },
        topic = "RSSB CET 10+2 PDF: $title",
        level = "State",
        examTags = listOf("RSSB", "CET", "CET 10+2", "RSMSSB", "Rajasthan"),
        facts = listOf("Booklets: $booklets — $recurringPattern") + keyFacts
    )
}

object RssbCet12PdfCatalog {
    val olderSeriesSummary = "Older Series (131A, 131B, 131C, 131D): 4 options (A–D), no negative marking, grouped subject sections."
    val newerSeriesSummary = "Newer Series (A11, A15, A17, B23): 5 options (A–E, where E = Question Not Attempted), 1/3 negative mark for blank circles, shuffled order."

    val weightageRows: List<Cet12WeightageRow> = listOf(
        Cet12WeightageRow("Rajasthan History, Art, Culture & Geo", "40–45", "~28%", "Match Forts/Chhatris/Projects, Not-matched pairs, Statement I & II"),
        Cet12WeightageRow("Indian History, Polity & Geography", "25–30", "~18%", "Articles/Amendments, Commissions, Rivers/Biospheres, Freedom chronology"),
        Cet12WeightageRow("Indian & Rajasthan Economy", "15–20", "~12%", "Flagship State/Central schemes (years & share ratios), FYPs, RBI terms"),
        Cet12WeightageRow("General Science & Computer", "20–25", "~15%", "Everyday chemistry formulas, Physics, MS Office shortcuts, extensions, gens"),
        Cet12WeightageRow("Reasoning & Quantitative Aptitude", "20–25", "~15%", "Series, Coding, Blood rel, Direction, 2D/3D Mensuration, SI/CI, Avg & Ratio"),
        Cet12WeightageRow("General English", "10–12", "~7%", "Unseen passage (3–4 Qs), Voice, Narration, Idioms, Prepositions, Letter terms"),
        Cet12WeightageRow("General Hindi", "10–12", "~7%", "Sandhi/Samas, Shuddh-Ashuddh, Paryayvachi/Vilom, Muhavare, Paribhashik Shabdavali")
    )

    val keyTakeaways: List<String> = listOf(
        "Master 'Statement I & II' and 'Match List-I with List-II': ~20–25% of GK questions in the newer 5-option booklets (A11, A15, A17, B23) pair two facts at once.",
        "Respect the 5th Option (E) Rule: Leaving >10% of questions completely blank (all 5 circles empty) causes DISQUALIFICATION, and any single blank question deducts 1/3 mark. Darken (E) if skipping!"
    )

    val clusters: List<Cet12ClusterPack> = listOf(
        Cet12ClusterPack(
            id = "cet12_rj_geo_irr",
            subjectArea = "Rajasthan Geography",
            title = "Rajasthan Geography, IGNP & Irrigation",
            hindiTitle = "राजस्थान भूगोल, इंदिरा गांधी नहर एवं सिंचाई परियोजनाएँ",
            booklets = "A15, A17, B23, 131B, 131D",
            recurringPattern = "IGNP start/end points, lift canals & districts, Chambal 4 dams sequence, Mahi project, Saline vs Freshwater lakes & Köppen climate zones.",
            masterTrickEn = "Chambal 4 dams (South→North): Gandhi Sagar (MP) → Rana Pratap (Chittor) → Jawahar (Kota) → Kota Barrage ('G-R-J-K'). Lakes: 'Sambhar-Didwana-Pachpadra = Saline'.",
            masterTrickHi = "चंबल बाँध क्रम (दक्षिण→उत्तर): 'गाँ-रा-ज-को' (गाँधी सागर → राणा प्रताप → जवाहर → कोटा बैराज)। खारी झीलें: साँभर, डीडवाना, पचपदरा, लूणकरणसर।",
            expectedHighlights = listOf("IGNP lift canals & districts", "Chambal 4 dams power capacity", "Saline vs Freshwater lakes", "Köppen Aw/BWhw/BShw/Cwg"),
            keyFacts = listOf(
                "IGNP originates at Harike Barrage (Sutlej–Beas confluence, Punjab) and terminates at Gadra Road (Barmer); Rajasthan Feeder = 204 km.",
                "IGNP has 7 major lift canals (Chaudhary Kumbha Ram, Kanwar Sen, Panna Lal Barupal, Veer Teja, Dr. Karni Singh, Guru Jambheshwar, Jai Narayan Vyas).",
                "Mahi Bajaj Sagar is a joint project of Rajasthan (45%) and Gujarat (55%).",
                "Köppen Rajasthan: BWhw (Extreme West arid), BShw (Semi-arid steppe), Cwg (East plains), Aw (South humid — Banswara/Dungarpur/Jhalawar)."
            ),
            questions = listOf(
                Cet12QaItem(1, "Representative PYQ", "Where does the Indira Gandhi Canal (IGNP) originate and what is its tail-end point?", listOf("Harike Barrage → Gadra Road (Barmer)", "Bhakra Dam → Jaisalmer", "Pong Dam → Bikaner", "Ranjit Sagar → Hanumangarh"), 0, "IGNP starts at Harike Barrage (Punjab) and runs through NW Rajasthan to Gadra Road (Barmer).", "Harike → Gadra Road (Barmer)."),
                Cet12QaItem(2, "Match List", "Match Chambal Valley Dams with State/District: (a) Gandhi Sagar, (b) Rana Pratap Sagar, (c) Jawahar Sagar, (d) Kota Barrage", listOf("MP, Chittorgarh, Kota/Bundi, Kota", "Kota, MP, Chittorgarh, Bundi", "Chittorgarh, MP, Kota, Baran", "Bundi, Chittorgarh, MP, Kota"), 0, "Only Gandhi Sagar is in MP (Mandsaur); other 3 are in Rajasthan (Rana Pratap=Rawatbhata/Chittor).", "Remember: 1 in MP, 3 in Rajasthan (G-R-J-K)."),
                Cet12QaItem(3, "Statement I & II", "Statement I: Chambal project is a 50:50 joint venture of Rajasthan & MP. Statement II: Mahi Bajaj Sagar is a 45:55 venture of Rajasthan & Gujarat.", listOf("Only I is correct", "Only II is correct", "Both I and II are correct", "Neither is correct"), 2, "Chambal = 50:50 (RJ:MP); Mahi Bajaj Sagar = 45:55 (RJ:GJ).", "Chambal 50:50; Mahi 45:55."),
                Cet12QaItem(4, "Expected Next", "Which power capacity belongs to Rana Pratap Sagar Dam (Rawatbhata)?", listOf("115 MW", "172 MW", "99 MW", "0 MW (Irrigation only)"), 1, "Gandhi Sagar = 115 MW, Rana Pratap Sagar = 172 MW, Jawahar Sagar = 99 MW, Kota Barrage = irrigation only.", "115 – 172 – 99 – 0 (Total 386 MW)."),
                Cet12QaItem(5, "Representative PYQ", "Which of the following is NOT a freshwater lake of Rajasthan?", listOf("Pichola", "Udai Sagar", "Didwana", "Fateh Sagar"), 2, "Didwana (Nagaur/Didwana-Kuchaman) is a saltwater lake; Pichola, Udai Sagar, Fateh Sagar are freshwater (Udaipur).", "Saline clue: Sambhar, Didwana, Pachpadra, Lunkaransar."),
                Cet12QaItem(6, "Expected Next", "Which Köppen climate code represents the humid southern districts (Banswara, Dungarpur, Jhalawar)?", listOf("BWhw", "BShw", "Cwg", "Aw"), 3, "Aw = Tropical Savanna / Humid South Rajasthan; BWhw = Arid West; BShw = Semi-arid; Cwg = East plains.", "West→East: BWhw → BShw → Cwg (+ South Aw)."),
                Cet12QaItem(7, "Representative PYQ", "How many major lift canals are currently operational under IGNP?", listOf("5", "6", "7", "9"), 2, "IGNP has 7 major lift canals constructed mainly on the left (eastern) higher bank.", "7 lift canals (mnemonic: K-K-P-V-K-G-J)."),
                Cet12QaItem(8, "Match List", "Match Lift Canal → Beneficiary District: (a) Kanwar Sen, (b) Jai Narayan Vyas, (c) Chaudhary Kumbha Ram", listOf("Bikaner, Jaisalmer/Jodhpur, Hanumangarh/Churu", "Jodhpur, Bikaner, Udaipur", "Ajmer, Kota, Alwar", "Jaipur, Sikar, Barmer"), 0, "Kanwar Sen is oldest lift canal (Bikaner–Lunkaransar); JNV feeds Jodhpur–Jaisalmer.", "Oldest lift canal = Kanwar Sen."),
                Cet12QaItem(9, "Representative PYQ", "Sambhar Lake produces roughly what share of India's inland salt?", listOf("About 2%", "About 8.7%", "About 25%", "About 40%"), 1, "Sambhar is India's largest inland saltwater lake (~8.7% of India's salt output).", "Sambhar = ~8.7% salt."),
                Cet12QaItem(10, "Expected Next", "Mahi River is uniquely famous in India because it:", listOf("Is perennial desert river", "Crosses the Tropic of Cancer TWICE", "Forms largest delta", "Flows only in MP"), 1, "Mahi enters Banswara from MP, bends North-West and crosses 23°30'N twice.", "Mahi = Inverted U crossing Cancer twice."),
                Cet12QaItem(11, "Representative PYQ", "Which district holds the Mahi Bajaj Sagar Dam?", listOf("Dungarpur", "Banswara (Borkheda)", "Udaipur", "Pratapgarh"), 1, "Mahi Bajaj Sagar is at Borkheda, Banswara (longest dam in Rajasthan: 3,109 m).", "Longest dam in RJ = Mahi Bajaj Sagar."),
                Cet12QaItem(12, "Statement I & II", "Statement I: Luni river is sweet till Balotra and turns saline thereafter. Statement II: Luni drains into the Gulf of Khambhat.", listOf("Only I is correct", "Only II is correct", "Both correct", "Neither correct"), 0, "Luni ends in the Rann of Kutch (inland drainage), NOT Gulf of Khambhat.", "Sweet→Salty at Balotra (ends in Kutch).")
            )
        ),
        Cet12ClusterPack(
            id = "cet12_rj_hist_cult",
            subjectArea = "Rajasthan History & Culture",
            title = "Freedom Struggle, Integration, Chhatris & Folk Arts",
            hindiTitle = "राजस्थान इतिहास: आंदोलन, एकीकरण, छतरियाँ एवं लोक कलाएँ",
            booklets = "A11, A15, B23, 131A, 131C",
            recurringPattern = "Bijolia & Bindulal Bhattacharya Commission, Neemuchana/Katrathal, Praja Mandals, 7 integration phases & 19 Riyasats, Chhatri matching, Folk deities & artists.",
            masterTrickEn = "7 Phases Dates: 18 Mar 48, 25 Mar 48, 18 Apr 48, 30 Mar 49 (Rajasthan Day!), 15 May 49, 26 Jan 50, 1 Nov 56. Riyasats=19, Thikanas=3, Chief Comm=1 (Ajmer-Merwara).",
            masterTrickHi = "एकीकरण: 19 रियासत, 3 ठिकाने (लावा, कुशलगढ़, नीमराना), 1 केंद्र शासित प्रदेश (अजमेर-मेरवाड़ा)। प्रमुख छतरियाँ: 84 खंभों=बूँदी, मूसी महारानी=अलवर (80 खंभे)।",
            expectedHighlights = listOf("Praja Mandal leaders & newspapers", "Bijolia/Neemuchana/Katrathal", "Chhatris match-the-following", "Allah Jilai Bai, Janki Lal Bhand, Gavari Bai"),
            keyFacts = listOf(
                "Bijolia Peasant Movement (1897–1941): Longest non-violent agrarian movement (44 yrs); led by Sadhu Sitaram Das, Vijay Singh Pathik, Manikya Lal Verma.",
                "Bindulal Bhattacharya Commission (1919) probed Bijolia grievances under Mewar Maharana Fateh Singh.",
                "Neemuchana Massacre (14 May 1925, Alwar): Called 'Double Dyrism' by Mahatma Gandhi. Katrathal Women's Conference (25 April 1934): led by Kishori Devi.",
                "Chhatris: Musi Maharani (80-pillar, Alwar), 84-Pillar Chhatri (Bundi), Gatore ki Chhatriyan (Jaipur), Bada Bagh (Jaisalmer)."
            ),
            questions = listOf(
                Cet12QaItem(1, "Representative PYQ", "Bindulal Bhattacharya Commission (1919) was appointed to investigate which movement?", listOf("Begun", "Bijolia", "Shekhawati", "Sikar"), 1, "Formed in April 1919 by Maharana Fateh Singh to probe Bijolia peasants' demands.", "Bindulal = Bijolia (1919)."),
                Cet12QaItem(2, "Match List", "Match Memorial/Chhatri → District: (a) Musi Maharani, (b) 84-Pillared, (c) Gatore, (d) Bada Bagh", listOf("Alwar, Bundi, Jaipur, Jaisalmer", "Jaipur, Alwar, Bundi, Jaisalmer", "Bundi, Jaisalmer, Alwar, Jaipur", "Udaipur, Kota, Jaipur, Barmer"), 0, "Musi Maharani (80 pillars)=Alwar; 84-pillar=Bundi; Gatore (Kachwaha)=Jaipur; Bada Bagh (Bhati)=Jaisalmer.", "80 Alwar, 84 Bundi!"),
                Cet12QaItem(3, "Representative PYQ", "At unification completion (1 Nov 1956), Rajasthan had how many Riyasats and Thikanas?", listOf("18 Riyasats, 2 Thikanas", "19 Riyasats, 3 Thikanas, 1 UT", "21 Riyasats, 3 Thikanas", "19 Riyasats, 4 Thikanas"), 1, "19 princely states, 3 chiefships (Neemrana, Kushalgarh, Lawa) + Ajmer-Merwara.", "19 + 3 + 1."),
                Cet12QaItem(4, "Expected Next", "Who presided over the historic Katrathal Women's Conference (25 April 1934, Sikar)?", listOf("Anjana Devi Chaudhary", "Kishori Devi", "Ratan Shastri", "Narayani Devi Verma"), 1, "~10,000 Jat women gathered at Katrathal protesting Sihot Thakur's atrocities; main speaker: Uttama Devi.", "Katrathal (1934) = Kishori Devi."),
                Cet12QaItem(5, "Representative PYQ", "Which iconic artist popularized Rajasthan's Maand singing ('Kesariya Balam')?", listOf("Gavari Bai", "Allah Jilai Bai", "Janki Lal Bhand", "Teejan Bai"), 1, "Allah Jilai Bai (Bikaner, Padma Shri 1982); Gavari Bai is 'Maru Kokila' (Pali/Jodhpur).", "Allah Jilai Bai = Kesariya Balam (Bikaner)."),
                Cet12QaItem(6, "Expected Next", "Janki Lal Bhand (Bhilwara, Padma Shri 2024) is world-famous as 'Monkey Man' for which folk art?", listOf("Phad Painting", "Behrupia / Swang", "Bhavai Dance", "Khayal"), 1, "He is a master of Rajasthan's traditional Behrupia/Swang performance art.", "Janki Lal Bhand = Behrupia."),
                Cet12QaItem(7, "Representative PYQ", "Which newspaper did Vijay Singh Pathik edit from Wardha / Ajmer during Bijolia?", listOf("Rajasthan Kesari & Naveen Rajasthan", "Tarun Rajasthan only", "Pratap only", "Kesari (Pune)"), 0, "Vijay Singh Pathik launched Rajasthan Kesari (Wardha 1920) & Naveen Rajasthan (Ajmer 1921).", "Pathik = RJ Kesari / Naveen RJ."),
                Cet12QaItem(8, "Match List", "Match Folk Deity / Kuldevi → Association: (a) Karni Mata, (b) Jeen Mata, (c) Pabuji, (d) Tejaji", listOf("Deshnok (Rats), Sikar (Chauhan), Camels, Snakes/Cows", "Sikar, Deshnok, Horses, Rats", "Ajmer, Pali, Camels, Lions", "Barmer, Alwar, Snakes, Rats"), 0, "Karni Mata (Rathores/Bikaner), Jeen Mata (Rewasa, Sikar), Pabuji (plague/camels), Tejaji (Parbatsar).", "Match deity with animal/shrine first."),
                Cet12QaItem(9, "Statement I & II", "Statement I: Greater Rajasthan (4th phase) was inaugurated on 30 March 1949. Statement II: Sardar Patel inaugurated it at Jaipur.", listOf("Only I is correct", "Only II is correct", "Both I and II are correct", "Neither is correct"), 2, "Jaipur, Jodhpur, Jaisalmer & Bikaner merged; 30 March is celebrated as Rajasthan Day.", "30 Mar 1949 = Rajasthan Day."),
                Cet12QaItem(10, "Expected Next", "Who founded the Mewar Praja Mandal (1938)?", listOf("Jamnalal Bajaj", "Manikya Lal Verma", "Jai Narayan Vyas", "Bhogilal Pandya"), 1, "Founded April 1938 at Udaipur; President was Balwant Singh Mehta.", "Mewar=Verma, Marwar=Vyas, Wagad=Pandya."),
                Cet12QaItem(11, "Representative PYQ", "Which event did Mahatma Gandhi condemn as 'Dyrism Double Distilled'?", listOf("Mangarh Dham", "Neemuchana Massacre (1925)", "Dabi Incident", "Katrathal"), 1, "14 May 1925 firing on Rajput farmers in Alwar (Nimuchana).", "Neemuchana = Double Dyrism."),
                Cet12QaItem(12, "Expected Next", "What is the famous Lok Natya (folk drama) of Bhil tribe lasting ~40 days post-Raksha Bandhan?", listOf("Tamasha", "Gavari (Rai)", "Rammat", "Nautanki"), 1, "Gavari is performed in Mewar exclusively by Bhil men during daytime for 40 days.", "Gavari = 40-day Bhil dance-drama.")
            )
        ),
        Cet12ClusterPack(
            id = "cet12_polity",
            subjectArea = "Indian & State Polity",
            title = "Constitutional Bodies, State Commissions & First Women",
            hindiTitle = "भारतीय एवं राजस्थान राजव्यवस्था: आयोग, संशोधन एवं प्रथम महिलाएँ",
            booklets = "A11, A15, A17, B23, 131A, 131D",
            recurringPattern = "SIC/Lokayukta/SHRC formation & tenure, First Women officials of Rajasthan, Governor as Chancellor, Emergency Art 352/356/360 & 73rd/74th Amendments.",
            masterTrickEn = "RJ President's Rule (4 times): 1967, 1977, 1980, 1992. First Women RJ: Gov=Pratibha Patil, CM=Vasundhara Raje, Dy CM=Kamla Beniwal, RS MP=Sharda Bhargava.",
            masterTrickHi = "राजस्थान में राष्ट्रपति शासन 4 बार: 1967, 1977, 1980, 1992। प्रथम राज्यपाल (महिला)=प्रतिभा पाटिल, प्रथम उपमुख्यमंत्री (महिला)=कमला बेनीवाल।",
            expectedHighlights = listOf("SHRC & SIC appointment committees", "4 President's Rule tenures in RJ", "First Women officials in RJ", "Art 243 series (73rd/74th)"),
            keyFacts = listOf(
                "Rajasthan State Information Commission (SIC): Formed 18 April 2006 (under RTI Act 2005); 1st Chief: M.D. Korani; 3 yrs / 65 yrs (2019 amendment rules).",
                "Rajasthan Lokayukta: Act 1973; 1st Lokayukta Justice I.D. Dua; Up-Lokayukta K.P.U. Menon; tenure 5 yrs or 65 yrs.",
                "State Human Rights Commission (SHRC): Formed 1999 (operational March 2000); 1st Chair Justice Kanta Bhatnagar; tenure 3 yrs or 70 yrs (2019 Amend).",
                "Governor is the ex-officio Chancellor of State Universities in Rajasthan (NOT Central Universities!)."
            ),
            questions = listOf(
                Cet12QaItem(1, "Representative PYQ", "Who was the first woman Governor of Rajasthan?", listOf("Margaret Alva", "Pratibha Patil", "Prabha Rau", "Sarojini Naidu"), 1, "Pratibha Patil (2004–07), who later became India's 12th President.", "Pratibha Patil (1st woman Gov RJ)."),
                Cet12QaItem(2, "Representative PYQ", "Who was the first woman Deputy Chief Minister of Rajasthan?", listOf("Kamla Beniwal", "Diya Kumari", "Vasundhara Raje", "Girija Vyas"), 0, "Kamla Beniwal (2003, Ashok Gehlot govt). Diya Kumari is 2nd woman Dy CM (2023).", "1st = Kamla Beniwal."),
                Cet12QaItem(3, "Representative PYQ", "Who was the first woman Rajya Sabha MP from Rajasthan?", listOf("Gayatri Devi", "Sharda Bhargava", "Sumitra Singh", "Yashoda Devi"), 1, "Sharda Bhargava (1952). Sumitra Singh was 1st woman Assembly Speaker; Yashoda Devi 1st woman MLA.", "RS=Sharda, Speaker=Sumitra, MLA=Yashoda."),
                Cet12QaItem(4, "Representative PYQ", "When was Rajasthan's State Information Commission constituted?", listOf("12 Oct 2005", "18 April 2006", "1 Jan 2000", "26 Nov 1999"), 1, "Formed 18 April 2006 under RTI Act 2005 (1st Chief Information Commissioner: M.D. Korani).", "18 April 2006 (Korani)."),
                Cet12QaItem(5, "Expected Next", "Who chairs the selection committee recommending SHRC Chairperson & members?", listOf("Governor", "Chief Minister", "Chief Justice of HC", "Speaker"), 1, "CM (Chair) + Home Minister + Speaker + Leader of Opposition in Assembly (+ Council if exists).", "Selection = CM; Appointment = Governor."),
                Cet12QaItem(6, "Representative PYQ", "Which of the following is NOT a Constitutional Body?", listOf("Election Commission (Art 324)", "State Public Service Commission (Art 315)", "State Human Rights Commission", "State Finance Commission (Art 243I)"), 2, "SHRC is a STATUTORY body (Protection of Human Rights Act, 1993).", "No Article = Non-constitutional."),
                Cet12QaItem(7, "Expected Next", "How many times has President's Rule (Article 356) been imposed in Rajasthan?", listOf("2 times", "3 times", "4 times", "6 times"), 2, "4 times: 1967, 1977, 1980, and 1992 (longest was 1992–93).", "Remember 67–77–80–92."),
                Cet12QaItem(8, "Representative PYQ", "Under the Constitution & State Acts, who is the ex-officio Chancellor of State Universities in Rajasthan?", listOf("Chief Minister", "Governor", "Education Minister", "High Court Chief Justice"), 1, "Governor acts as Chancellor of State-run universities and appoints Vice-Chancellors.", "State Univ Chancellor = Governor."),
                Cet12QaItem(9, "Statement I & II", "Statement I: First Lokayukta of Rajasthan was Justice I.D. Dua. Statement II: Lokayukta is a Constitutional Body.", listOf("Only I is correct", "Only II is correct", "Both correct", "Neither correct"), 0, "Lokayukta is a Statutory body (1973 Act), not constitutional.", "I.D. Dua ✓, Constitutional ✗."),
                Cet12QaItem(10, "Expected Next", "Which Article provides for reservation of seats in Panchayati Raj (incl. women 1/3 min)?", listOf("Article 243A", "Article 243D", "Article 243G", "Article 243K"), 1, "243D = Reservation; 243G = Powers; 243I = Finance Comm; 243K = State Election Comm.", "D=Dalit/Women Quota, K=Election."),
                Cet12QaItem(11, "Expected Next", "What is the current maximum age limit for State Human Rights Commission Chairperson?", listOf("65 years", "68 years", "70 years", "72 years"), 2, "3 years or 70 years age (whichever is earlier) after 2019 Amendment Act.", "SHRC = 3 yrs / 70 yrs."),
                Cet12QaItem(12, "Representative PYQ", "Articles 352, 356, and 360 deal respectively with:", listOf("Financial, State, National Emergency", "National, President's Rule, Financial Emergency", "Ordinance, Money Bill, Budget", "Panchayats, Municipalities, Co-ops"), 1, "+4 step rule: 352 National, 356 State/President's Rule, 360 Financial (never imposed in India).", "352 → +4 → 356 → +4 → 360.")
            )
        ),
        Cet12ClusterPack(
            id = "cet12_economy_schemes",
            subjectArea = "Economy & Govt. Schemes",
            title = "Planning, GST, Schemes & Rajasthan GSVA",
            hindiTitle = "अर्थव्यवस्था: नीति आयोग, GST, फ्लैगशिप योजनाएँ एवं RBI",
            booklets = "A11, A15, B23, 131B, 131C",
            recurringPattern = "NITI Aayog vs Planning Comm, IG Urban Credit Card, Indira Rasoi, Raj Neer, Handicraft Policy, GST Art 279A & GSTIN, GSVA shares & RBI tools.",
            masterTrickEn = "Planning Comm: 15 Mar 1950 (Nehru). NITI Aayog: 1 Jan 2015 (Modi). GST: 101st Amend, Art 279A, 15-digit GSTIN (first 2 = State Code; RJ = 08).",
            masterTrickHi = "GSTIN = 15 अंक (पहले 2 राज्य कोड; राजस्थान = 08, अगले 10 PAN)। GST परिषद = अनुच्छेद 279A। GST से बाहर: पेट्रोल, डीज़ल, शराब, बिजली।",
            expectedHighlights = listOf("Scheme launch years & budgets", "GSTIN 15 digits & excluded items", "Rajasthan GSVA sectoral share", "RBI Repo/Reverse Repo/CRR/SLR"),
            keyFacts = listOf(
                "Indira Gandhi Urban Credit Card Scheme (Aug 2021): Interest-free loan up to ₹50,000 for urban street vendors/unemployed youth.",
                "Indira Rasoi Yojana (20 Aug 2020, later Annapurna Rasoi): ₹8 per meal subsidized plate (govt grant increased).",
                "Rajasthan Handicraft Policy 2022 (17 Sep 2022) & Raj Neer (water management / conservation initiative).",
                "Items outside GST: Alcohol for human consumption (constitutional exclusion), Petroleum crude, Petrol, Diesel, ATF, Natural gas, Electricity."
            ),
            questions = listOf(
                Cet12QaItem(1, "Representative PYQ", "When was NITI Aayog established and who was its first Chairperson?", listOf("15 Mar 1950, J.L. Nehru", "1 Jan 2015, PM Narendra Modi", "1 Apr 2015, Arvind Panagariya", "26 Jan 2014, Manmohan Singh"), 1, "Replaced Planning Commission on 1 Jan 2015; PM is ex-officio Chair (1st Vice-Chair: Arvind Panagariya).", "1 Jan 2015 = NITI (PM Chair)."),
                Cet12QaItem(2, "Representative PYQ", "Which Article of the Constitution establishes the GST Council?", listOf("Article 269A", "Article 279A", "Article 280", "Article 300A"), 1, "Inserted by 101st Constitutional Amendment Act (2016); chaired by Union Finance Minister.", "279A = GST Council."),
                Cet12QaItem(3, "Expected Next", "How many digits/characters are in a GSTIN and what do the first 2 digits represent?", listOf("12 digits; Bank code", "15 alphanumeric; State Code (RJ = 08)", "10 chars; PAN", "16 digits; District Code"), 1, "2-digit State Code + 10-char PAN + 1 entity code + 'Z' + 1 checksum digit.", "2 + 10 + 1 + 1 + 1 = 15 (RJ=08)."),
                Cet12QaItem(4, "Representative PYQ", "Which item is currently kept OUTSIDE the GST regime?", listOf("Gold jewellery", "Mobile phones", "Alcohol for human consumption", "Packaged biscuits"), 2, "Alcohol for human consumption & 5 petro products remain outside GST.", "State excise = Alcohol & Petrol."),
                Cet12QaItem(5, "Representative PYQ", "Indira Gandhi Urban Credit Card Scheme provides interest-free loans up to:", listOf("₹10,000", "₹25,000", "₹50,000", "₹1,00,000"), 2, "Launched Aug 2021 for urban informal workers/youth (aged 18–60 in amended rules).", "IG Urban Credit Card = ₹50,000."),
                Cet12QaItem(6, "Representative PYQ", "Indira Rasoi Yojana (now Annapurna Rasoi) provides cooked meals to beneficiaries at:", listOf("₹5", "₹8", "₹12", "₹15"), 1, "Beneficiary pays ₹8 per plate; State Govt bears remaining subsidy.", "₹8 nutritious thali."),
                Cet12QaItem(7, "Representative PYQ", "Rajasthan Handicraft Policy was launched in which year?", listOf("2019", "2021", "2022 (17 Sep)", "2024"), 2, "Launched 17 Sep 2022 alongside MSME Policy 2022; targets export & artisan branding.", "Handicraft & MSME Policy = Sep 2022."),
                Cet12QaItem(8, "Expected Next", "Which sector contributes the largest share to Rajasthan's GSVA?", listOf("Agriculture & Allied", "Industry / Mining", "Services Sector", "Forestry"), 2, "Services leads (~42–45%), followed by Industry (~27–28%) and Agriculture (~27–29%) — always check latest Econ Review!", "Services > Industry ≈ Agriculture."),
                Cet12QaItem(9, "Expected Next", "If RBI INCREASES the Repo Rate, what is the immediate impact on market liquidity?", listOf("Liquidity increases", "Loans become costlier & inflation cools", "SLR becomes zero", "Rupee notes stop printing"), 1, "Higher Repo raises banks' borrowing cost → curbs credit & inflation.", "Repo ↑ = Liquidity ↓ = Inflation ↓."),
                Cet12QaItem(10, "Representative PYQ", "First Five-Year Plan (1951–56) of India prioritized:", listOf("Heavy Industry", "Agriculture & Irrigation", "IT Exports", "Telecom"), 1, "Harrod-Domar model focusing on agriculture, Bhakra/Hirakud dams.", "1st = Agri; 2nd = Industry."),
                Cet12QaItem(11, "Statement I & II", "Statement I: Planning Commission was set up on 15 March 1950. Statement II: It was a Constitutional body.", listOf("Only I is correct", "Only II is correct", "Both correct", "Neither correct"), 0, "Both Planning Commission & NITI Aayog are non-constitutional (executive resolution).", "Executive body, NOT Constitutional."),
                Cet12QaItem(12, "Expected Next", "Difference between CRR and SLR?", listOf("CRR kept with RBI (cash); SLR kept by bank (liquid assets)", "CRR earns 8% interest", "SLR is sent to IMF", "Both are identical"), 0, "CRR earns no interest; SLR may be cash, gold, or govt securities.", "C=Cash with RBI, S=Self (Bank).")
            )
        ),
        Cet12ClusterPack(
            id = "cet12_science",
            subjectArea = "General Science",
            title = "Everyday Chemistry, Physics & Human Biology",
            hindiTitle = "सामान्य विज्ञान: दैनिक रसायन, नेत्र दोष एवं मानव जीवविज्ञान",
            booklets = "A15, A17, B23, 131A, 131B, 131C, 131D",
            recurringPattern = "Chemical formulas (Baking/Washing Soda, Bleaching Powder, POP), Physical vs Chemical changes, Eye defects & lenses, Blood groups & Vitamins.",
            masterTrickEn = "Formulas: Bake=NaHCO₃, Wash=Na₂CO₃·10H₂O, Bleach=CaOCl₂, POP=CaSO₄·½H₂O, Gypsum=CaSO₄·2H₂O. Lenses: Myopia=Concave, Hypermetropia=Convex, Presbyopia=Bifocal.",
            masterTrickHi = "बेकिंग=NaHCO₃, धोवन=Na₂CO₃·10H₂O, ब्लीचिंग=CaOCl₂, POP=CaSO₄·½H₂O। निकट दृष्टि=अवतल, दूर दृष्टि=उत्तल, जरा-दृष्टि=द्विफोकसी।",
            expectedHighlights = listOf("Salts/acids match-the-following", "Physical vs Chemical changes", "Blood genotypes & universal donor", "Glands & Vitamin deficiencies"),
            keyFacts = listOf(
                "Natural acids: Vinegar (Acetic), Nettle/Ant sting (Methanoic/Formic), Lemon (Citric), Curd (Lactic), Tamarind (Tartaric), Tomato (Oxalic).",
                "Heating Gypsum (CaSO₄·2H₂O) at 373 K gives Plaster of Paris (CaSO₄·½H₂O).",
                "Physical change = reversible, no new substance (melting ice, dissolution of salt). Chemical = new substance (rusting iron, digestion, curdling)."
            ),
            questions = listOf(
                Cet12QaItem(1, "Match List", "Match Formula → Common Name: (a) NaHCO₃, (b) Na₂CO₃·10H₂O, (c) CaOCl₂, (d) CaSO₄·½H₂O", listOf("Baking soda, Washing soda, Bleaching powder, POP", "POP, Baking, Washing, Gypsum", "Washing, Baking, Gypsum, Bleach", "Bleach, POP, Baking, Vinegar"), 0, "Exact recurring table across booklets A15, A17, 131A & 131B.", "H in NaHCO₃ = Heat/Bake!"),
                Cet12QaItem(2, "Representative PYQ", "Which defect occurs due to weakening of ciliary muscles in old age & uses bifocal lens?", listOf("Myopia", "Hypermetropia", "Presbyopia", "Cataract"), 2, "Presbyopia loses accommodation for both near & far vision → Bifocal lens.", "Old age = Presbyopia = Bifocal."),
                Cet12QaItem(3, "Representative PYQ", "Which of the following is a PHYSICAL change?", listOf("Rusting of iron", "Digestion of food", "Dissolving sugar in water", "Burning of candle wick/wax"), 2, "Dissolving sugar forms no new chemical substance and is reversible by evaporation.", "No new substance = Physical."),
                Cet12QaItem(4, "Expected Next", "Which acid causes burning pain in a nettle leaf sting?", listOf("Acetic acid", "Methanoic (Formic) acid", "Tartaric acid", "Oxalic acid"), 1, "Soothed by rubbing dock leaf or baking soda (mild base).", "Nettle/Ant = Formic/Methanoic."),
                Cet12QaItem(5, "Representative PYQ", "Blood group AB⁺ can safely receive blood from:", listOf("Only AB⁺", "Only O⁻", "All blood groups (Universal Recipient)", "Only A⁺ and B⁺"), 2, "Lacks anti-A, anti-B & anti-Rh antibodies → Universal Recipient; O⁻ is Universal Donor.", "AB+ = Accepts all; O− = Offers all."),
                Cet12QaItem(6, "Expected Next", "If mother is O (ii) and father is AB (IᴬIᴮ), possible blood groups of children?", listOf("Only O and AB", "Only A and B", "All four", "Only A"), 1, "Gametes i × (Iᴬ, Iᴮ) → Iᴬi (A) or Iᴮi (B) — 50% each!", "AB × O NEVER produces AB or O children!"),
                Cet12QaItem(7, "Representative PYQ", "Deficiency of Vitamin D causes which bone disorder in children?", listOf("Scurvy", "Rickets", "Beriberi", "Night blindness"), 1, "Rickets in children, Osteomalacia in adults.", "D = Daylight/Bones (Rickets)."),
                Cet12QaItem(8, "Expected Next", "Which gland acts as both an exocrine and endocrine gland ('mixed gland')?", listOf("Pituitary", "Thyroid", "Pancreas", "Adrenal"), 2, "Pancreas secretes digestive enzymes + hormones Insulin & Glucagon.", "Pancreas = Mixed gland."),
                Cet12QaItem(9, "Representative PYQ", "Which lens corrects Myopia (nearsightedness)?", listOf("Convex", "Concave", "Bifocal", "Cylindrical"), 1, "Image forms before retina → diverging Concave lens pushes it back.", "Myopia = Concave ('M-C')."),
                Cet12QaItem(10, "Statement I & II", "Statement I: Bleaching powder is made by passing Cl₂ over dry slaked lime. Statement II: Its formula is Ca(OH)₂.", listOf("Only I is correct", "Only II is correct", "Both correct", "Neither correct"), 0, "Formula of bleaching powder is CaOCl₂; Ca(OH)₂ is slaked lime.", "Cl₂ + Ca(OH)₂ → CaOCl₂ + H₂O."),
                Cet12QaItem(11, "Expected Next", "Gypsum differs from Plaster of Paris by how many water molecules?", listOf("1", "1.5 (3/2)", "2", "5"), 1, "2 − 0.5 = 1.5 molecules of water of crystallization.", "Gypsum(2) − POP(½) = 1.5."),
                Cet12QaItem(12, "Representative PYQ", "Which vitamin is essential for blood clotting?", listOf("Vitamin A", "Vitamin B12", "Vitamin C", "Vitamin K"), 3, "Vitamin K activates prothrombin clotting factors in the liver.", "K = Klotting.")
            )
        ),
        Cet12ClusterPack(
            id = "cet12_computer",
            subjectArea = "Computer Awareness",
            title = "Generations, MS Office Shortcuts & File Formats",
            hindiTitle = "कंप्यूटर जागरूकता: पीढ़ियाँ, शॉर्टकट, एक्सटेंशन एवं मेमोरी",
            booklets = "A15, A17, B23, 131A, 131C, 131D",
            recurringPattern = "1st–5th generations, MS Word/Excel shortcuts (Ctrl+Shift+8, Shift+F5), Excel =POWER(), extensions (.pptx, .wav, .rar, .bmp), I/O devices, Bit/Nibble.",
            masterTrickEn = "Memory ladder: 1 Bit → 4 Bits = 1 Nibble → 8 Bits = 1 Byte → 1024 Bytes = 1 KB. Generations: V-T-I-M-A (Vacuum, Transistor, IC, Microprocessor, AI).",
            masterTrickHi = "पीढ़ी ट्रिक 'V-T-I-M-A': 1st वैक्यूम ट्यूब, 2nd ट्रांजिस्टर, 3rd IC, 4th माइक्रोप्रोसेसर, 5th AI। 1 निबल = 4 बिट, 1 बाइट = 8 बिट।",
            expectedHighlights = listOf("Excel =POWER() & cell navigation", "Ctrl+Shift+8 & Shift+F5 shortcuts", "Audio/Image/Archive extensions", "Input vs Output devices"),
            keyFacts = listOf(
                "Ctrl+Shift+8 (Ctrl+*) toggles Show/Hide non-printing formatting marks (¶) in MS Word.",
                "Shift+F5 starts PowerPoint slideshow from CURRENT slide (F5 = from beginning); in MS Word, Shift+F5 cycles last edit spots.",
                ".wav = Audio, .bmp = Bitmap Image, .rar = Compressed Archive, .pptx = PowerPoint XML Presentation."
            ),
            questions = listOf(
                Cet12QaItem(1, "Representative PYQ", "Which hardware defined 1st, 2nd, and 3rd computer generations respectively?", listOf("IC, Transistor, Vacuum tube", "Vacuum tube, Transistor, IC", "Microprocessor, IC, Transistor", "AI, Vacuum, IC"), 1, "Exact recurring triplet across A15 & 131C.", "V → T → I → M → A."),
                Cet12QaItem(2, "Representative PYQ", "How many bits make 1 Nibble?", listOf("2 bits", "4 bits", "8 bits", "16 bits"), 1, "1 Nibble = 4 bits (half a byte); 1 Byte = 8 bits.", "Nibble = 4, Byte = 8."),
                Cet12QaItem(3, "Expected Next", "What does =POWER(3, 4) return in MS Excel?", listOf("12", "64", "81", "27"), 2, "3⁴ = 3×3×3×3 = 81.", "=POWER(base, exponent)."),
                Cet12QaItem(4, "Expected Next", "In MS Word, Ctrl + Shift + 8 toggles:", listOf("Track Changes", "Show/Hide formatting symbols (¶)", "Font size 8 pt", "Insert Table"), 1, "Displays spaces, tabs & paragraph breaks for clean editing.", "Ctrl+Shift+8 = ¶ marks."),
                Cet12QaItem(5, "Expected Next", "In MS PowerPoint, Shift + F5 starts the slide show from:", listOf("First slide", "Current slide", "Last slide", "Slide Master"), 1, "F5 = Beginning; Shift+F5 = Current slide.", "Shift = 'Start here'."),
                Cet12QaItem(6, "Match List", "Match Extension → File Type: (a) .pptx, (b) .wav, (c) .rar, (d) .bmp", listOf("Presentation, Audio, Archive, Image", "Audio, Image, Presentation, Archive", "Video, Text, Audio, Image", "Image, Archive, Audio, Excel"), 0, "Tested verbatim in A17, B23, 131A, 131C & 131D.", "wav=wave audio, bmp=bitmap."),
                Cet12QaItem(7, "Representative PYQ", "Which of the following is an OUTPUT-only device?", listOf("MICR", "OMR", "Plotter", "Barcode Reader"), 2, "Plotter prints large vector graphics/blueprints; MICR/OMR/Barcode are Input.", "Plotter = large Printer (Output)."),
                Cet12QaItem(8, "Representative PYQ", "Key difference between RAM and ROM?", listOf("RAM is volatile (temporary); ROM is non-volatile (permanent)", "ROM is faster than registers", "RAM stores BIOS permanently", "Both erase on power off"), 0, "RAM holds active apps/data; ROM stores boot firmware (BIOS/UEFI).", "RAM = Random/Temporary; ROM = Read-Only."),
                Cet12QaItem(9, "Expected Next", "What is the Excel shortcut to jump directly to the last filled cell in a row/column?", listOf("Ctrl + Arrow key", "Shift + Tab", "Alt + F1", "Ctrl + E"), 0, "Ctrl + Arrow jumps across contiguous data; Ctrl + Home goes to A1.", "Ctrl+Arrow = Edge jump."),
                Cet12QaItem(10, "Representative PYQ", "What does 'OCR' stand for in input devices?", listOf("Optical Character Recognition", "Output Control Register", "Online Code Reader", "Optical Card RAM"), 0, "Converts printed/scanned text into editable digital characters.", "Character Recognition."),
                Cet12QaItem(11, "Expected Next", "Which of these is a valid uncompressed IMAGE file format?", listOf(".mp3", ".bmp", ".zip", ".docx"), 1, ".bmp (Bitmap) stores raw pixels; .jpg/.png are compressed.", "bmp = Bitmap picture."),
                Cet12QaItem(12, "Statement I & II", "Statement I: 1 KB = 1024 Bytes in binary memory. Statement II: Bit is the smallest unit of data.", listOf("Only I", "Only II", "Both I and II are correct", "Neither"), 2, "Both are foundational facts verified in A15, A17 & B23.", "Bit = 0/1; 1024 = 2¹⁰.")
            )
        ),
        Cet12ClusterPack(
            id = "cet12_maths_reas",
            subjectArea = "Maths & Reasoning",
            title = "Mensuration, SI/CI, Ratios, Coding & Seating",
            hindiTitle = "गणित एवं रीजनिंग: क्षेत्रमिति, ब्याज, अनुपात, कोडिंग एवं बैठक",
            booklets = "A11, A15, A17, B23, 131A, 131B",
            recurringPattern = "Melting sphere/cylinder into wire/coins, SI rate changes & CI−SI diff, Ratio income/exp, Letter-number coding, Dictionary order, Seating, Direction & Syllogisms.",
            masterTrickEn = "Melting = equate Volume! Sphere→Coins: n = (4/3 R³)/(r²h). SI change = P×ΔR×T/100. Letter code: EJOTY (5,10,15,20,25). Opposite = 27−pos.",
            masterTrickHi = "पिघलाने में हमेशा आयतन बराबर रखें। SI अंतर = P×ΔR×T/100। विपरीत अक्षर योग = 27 (A↔Z, B↔Y)।",
            expectedHighlights = listOf("Sphere/Cylinder → Coins/Wire", "SI rate change & CI−SI", "Income–Expenditure ratios", "Dictionary order & Syllogisms"),
            keyFacts = listOf(
                "2-year CI−SI = P(R/100)².",
                "Always check unit conversion before dividing volumes (e.g., cm vs mm, m vs cm).",
                "In dictionary order, compare letter-by-letter left to right until the first mismatch."
            ),
            questions = listOf(
                Cet12QaItem(1, "Representative PYQ", "Sphere of radius 6 cm melted into small cylinders (coins) of r=2 cm, h=1 cm. Number of coins?", listOf("36", "72", "54", "108"), 1, "[(4/3)π(216)] / [π(4)(1)] = 288 / 4 = 72 coins.", "Cancel π immediately!"),
                Cet12QaItem(2, "Representative PYQ", "If SI rate rises by 3% p.a., interest on ₹4,000 for 2 years rises by:", listOf("₹120", "₹240", "₹360", "₹180"), 1, "ΔSI = 4000 × 3 × 2 / 100 = ₹240.", "Multiply P × ΔR × T / 100 directly."),
                Cet12QaItem(3, "Representative PYQ", "CI − SI for 2 years at 10% on ₹5,000 is:", listOf("₹25", "₹50", "₹100", "₹75"), 1, "5000 × (10/100)² = 5000 / 100 = ₹50.", "At 10%, 2-yr diff = 1% of P."),
                Cet12QaItem(4, "Expected Next", "Incomes of A:B = 5:4, expenses = 3:2, each saves ₹4,000. Find A's income.", listOf("₹8,000", "₹10,000", "₹12,000", "₹6,000"), 1, "Gap = 2 parts = 4000 → 1 part = 2000 → A = 5×2000 = ₹10,000.", "Equal part gaps give 1-second answer."),
                Cet12QaItem(5, "Representative PYQ", "If CAT = 24 (3+1+20), find DOG.", listOf("24", "26", "28", "30"), 1, "D(4) + O(15) + G(7) = 26.", "Use EJOTY anchors."),
                Cet12QaItem(6, "Representative PYQ", "Arrange in Dictionary Order: 1. Plane, 2. Plan, 3. Planet, 4. Plank", listOf("2,1,3,4", "2,4,1,3", "1,2,3,4", "4,2,1,3"), 0, "Plan < Plane < Planet < Plank (shorter prefix first; 'e' < 'k').", "Shorter identical prefix ALWAYS comes first."),
                Cet12QaItem(7, "Expected Next", "A man walks 6 km North, then 8 km East. Shortest distance to start?", listOf("10 km", "14 km", "12 km", "9 km"), 0, "√(6² + 8²) = √100 = 10 km (North-East).", "Memorize triple (6, 8, 10)."),
                Cet12QaItem(8, "Representative PYQ", "All pens are books. Some books are pencils. Valid conclusion?", listOf("All pens are pencils", "Some pencils are pens", "Some books are pens", "No pen is pencil"), 2, "Reverse of 'All A are B' is always 'Some B are A'.", "Universal → Particular conversion."),
                Cet12QaItem(9, "Expected Next", "Cylinder (r=3 cm, h=14 cm) melted into a wire of r=1 cm. Wire length?", listOf("42 cm", "126 cm", "84 cm", "63 cm"), 1, "π(9)(14) = π(1)L → L = 126 cm.", "Cancel π directly."),
                Cet12QaItem(10, "Representative PYQ", "Pointing to a photo, Ram says 'His mother is my father's daughter-in-law.' If Ram is only son:", listOf("Nephew", "Son", "Brother", "Uncle"), 1, "Only son's father's DIL = Ram's wife → boy's mother is Ram's wife → Son.", "Substitute 'father's only DIL' = my wife."),
                Cet12QaItem(11, "Expected Next", "Average of 5 consecutive odd numbers is 27. Largest number?", listOf("29", "31", "33", "25"), 1, "Middle term = 27 → sequence 23, 25, 27, 29, 31 → max = 31.", "Average of odd/AP series = middle term."),
                Cet12QaItem(12, "Representative PYQ", "5 people in a row facing North: A left of B, C right of B, D left of A, E right of C. Middle?", listOf("A", "B", "C", "D"), 1, "Order: D – A – B – C – E → B is middle.", "Anchor B first, expand left & right.")
            )
        ),
        Cet12ClusterPack(
            id = "cet12_hindi_english",
            subjectArea = "General Hindi & English",
            title = "Official Glossary (Paribhashik), Letters, Voice & Grammar",
            hindiTitle = "हिन्दी व अंग्रेज़ी: पारिभाषिक शब्दावली, पत्र, संधि-समास एवं Voice/Narration",
            booklets = "A11, A15, A17, B23, 131A, 131D (All Booklets)",
            recurringPattern = "Paribhashik Shabdavali (Endorsement, Deputation, Agenda, Allocation, Contempt), Official letters (Adholekh, Karyalaya Gyapan), Shuddh-Ashuddh, Voice, Narration & Passage.",
            masterTrickEn = "Official Glossary: Endorsement=पृष्ठांकन, Deputation=प्रतिनियुक्ति, Agenda=कार्यसूची, Allocation=आवंटन, Contempt=अवमानना। Passive ALWAYS = be + V3.",
            masterTrickHi = "कार्यालयी पत्र: 'अधोलेख' = नीचे हस्ताक्षर व पदनाम। 'कार्यालय ज्ञापन' में संबोधन (महोदय) व स्वनिर्देश (भवदीय) नहीं होते।",
            expectedHighlights = listOf("EN↔HI official glossary", "Adholekh & Karyalaya Gyapan", "Shuddh-Ashuddh & Sandhi-Samas", "Active-Passive & Narration"),
            keyFacts = listOf(
                "Core Paribhashik Shabdavali: Endorsement (पृष्ठांकन), Deputation (प्रतिनियुक्ति), Agenda (कार्यसूची), Allocation (आवंटन), Contempt (अवमानना), Notification (अधिसूचना), Gazette (राजपत्र), Quorum (गणपूर्ति).",
                "Karyalaya Gyapan (Office Memorandum) is written in 3rd person; NO salutation ('Dear Sir') or complimentary close ('Yours faithfully').",
                "Adholekh (अधोलेख / Subscription) refers to the closing/signature block at the bottom right of an official letter."
            ),
            questions = listOf(
                Cet12QaItem(1, "Representative PYQ", "Exact Hindi official term for 'Endorsement'?", listOf("अधिसूचना", "पृष्ठांकन", "प्रतिनियुक्ति", "आवंटन"), 1, "Verified across A11, A15, A17, 131A & 131D.", "Endorsement = Back/Page-mark = पृष्ठांकन."),
                Cet12QaItem(2, "Representative PYQ", "Exact Hindi official term for 'Deputation'?", listOf("अवमानना", "प्रतिनियुक्ति", "कार्यसूची", "निलंबन"), 1, "Temporary transfer of an employee to another department/post.", "Deputation = प्रतिनियुक्ति."),
                Cet12QaItem(3, "Representative PYQ", "Exact Hindi official term for 'Agenda'?", listOf("कार्यवृत्त", "कार्यसूची", "परिपत्र", "ज्ञापन"), 1, "Agenda = कार्यसूची (list to discuss); Minutes = कार्यवृत्त (record after meeting).", "Agenda=सूची, Minutes=वृत्त."),
                Cet12QaItem(4, "Representative PYQ", "Exact Hindi official terms for 'Allocation' and 'Contempt'?", listOf("आवंटन और अवमानना", "स्वीकृति और दंड", "नियुक्ति और आदेश", "जाँच और अपील"), 0, "Allocation = आवंटन; Contempt of Court = न्यायालय की अवमानना.", "Pair tested in 5 booklets!"),
                Cet12QaItem(5, "Representative PYQ", "Which element is ABSENT in a 'Karyalaya Gyapan' (Office Memorandum)?", listOf("पत्र संख्या", "दिनांक", "संबोधन व स्वनिर्देश (महोदय/भवदीय)", "हस्ताक्षर"), 2, "OM uses 3rd-person formal style without salutation/complimentary close.", "OM = No Mahoday / No Bhavadiya."),
                Cet12QaItem(6, "Expected Next", "In official Hindi letter writing, 'Adholekh' (अधोलेख) means:", listOf("शीर्षक", "पत्र के अंत में दाईं ओर स्वनिर्देश/हस्ताक्षर भाग", "विषय", "प्रेषक पता"), 1, "'Adho' = below → bottom subscription block.", "अधो = नीचे का लेख।"),
                Cet12QaItem(7, "Expected Next", "Identify the correctly spelled Hindi word (शुद्ध वर्तनी):", listOf("कवियित्री", "कवयित्री", "कवीयत्री", "कवयत्री"), 1, "Most repeated RSSB spelling trap: कवयित्री, उज्ज्वल, आशीर्वाद।", "क-व-यि-त्री।"),
                Cet12QaItem(8, "Representative PYQ", "Active → Passive: 'She is writing a letter.'", listOf("A letter is written by her.", "A letter is being written by her.", "A letter was written by her.", "A letter has been written by her."), 1, "Present Continuous adds 'being' + V3.", "is + V-ing → is being + V3."),
                Cet12QaItem(9, "Representative PYQ", "Direct → Indirect: He said, \"I am busy today.\"", listOf("He said that he is busy today.", "He said that he was busy that day.", "He said he will be busy that day.", "He told that I was busy."), 1, "Past reporting verb shifts am→was and today→that day.", "today → that day."),
                Cet12QaItem(10, "Expected Next", "'यथाशक्ति' में कौन-सा समास है?", listOf("तत्पुरुष", "अव्ययीभाव", "द्विगु", "बहुव्रीहि"), 1, "'यथा' अव्यय है → अव्ययीभाव समास ('शक्ति के अनुसार')।", "यथा/प्रति/आ/बे = अव्ययीभाव।"),
                Cet12QaItem(11, "Expected Next", "'विद्यालय' में संधि भेद पहचानें:", listOf("गुण संधि", "दीर्घ स्वर संधि", "वृद्धि संधि", "यण् संधि"), 1, "विद्या + आलय (आ + आ = आ) → दीर्घ स्वर संधि।", "आ/ई/ऊ मिलन = दीर्घ।"),
                Cet12QaItem(12, "Representative PYQ", "Choose the correct idiom meaning for 'Once in a blue moon':", listOf("Very rarely", "Every night", "Always happy", "In danger"), 0, "Occurs very infrequently.", "Blue moon = rare event.")
            )
        )
    )

    val asExamFactTopics: List<ExamFactTopic> by lazy {
        clusters.map { it.toExamFactTopic() }
    }

    val asExpectedExamSet: ExpectedExamSet by lazy {
        val mixed = clusters.flatMap { cluster ->
            cluster.questions.take(2).mapIndexed { idx, qa ->
                ExpectedQuestionItem(
                    number = 0, // renumbered below
                    topicTag = cluster.subjectArea,
                    priority = if (idx == 0) "VERY HIGH" else "HIGH",
                    question = "[${qa.formatTag}] ${qa.question}",
                    options = qa.options,
                    correctIndex = qa.correctIndex,
                    explanation = "${qa.solution} • Trick: ${qa.shortTrick}"
                )
            }
        }.mapIndexed { i, item -> item.copy(number = i + 1) }

        ExpectedExamSet(
            id = "exp_rssb_cet12_pdf",
            examName = "RSMSSB CET 10+2 (PDF Analysis Set)",
            category = "RSSB Rajasthan",
            targetCycle = "5-Option Series (A–E Rule)",
            positiveMarks = 2f,
            negativeMarks = 0.67f,
            trendSummary = "Covers all 8 high-frequency booklet clusters (A11, A15, A17, B23, 131A–D). Includes Match-List & Statement I/II styles. Remember: blank circle = −1/3 mark; >10% blank = disqualification (mark E).",
            highYieldTopics = clusters.map { it.subjectArea }.distinct(),
            questions = mixed
        )
    }

    val asPastPaper: PastQuestionPaper by lazy {
        val qs = clusters.flatMap { cluster ->
            cluster.questions.take(3).map { qa ->
                PastPaperQuestion(
                    number = 0,
                    question = "[${cluster.subjectArea} • ${qa.formatTag}] ${qa.question}",
                    options = qa.options,
                    correctIndex = qa.correctIndex,
                    explanation = "${qa.solution} (Trick: ${qa.shortTrick})"
                )
            }
        }.mapIndexed { i, q -> q.copy(number = i + 1) }

        PastQuestionPaper(
            id = "rssb_cet12_pdf_archive",
            examName = "RSMSSB CET 10+2 (8-Booklet Archive)",
            year = "A11/A15/A17/B23 & 131A–D",
            scope = "State",
            subject = "All 7 CET Sections (24 Mixed Qs)",
            positiveMarks = 2f,
            negativeMarks = 0.67f,
            questions = qs
        )
    }
}
