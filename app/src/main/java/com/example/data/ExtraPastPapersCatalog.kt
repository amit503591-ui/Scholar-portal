package com.example.data

object ExtraPastPapersCatalog {
    val papers: List<PastQuestionPaper> = listOf(
        PastQuestionPaper(
            id = "ssc_chsl_mts_pyq",
            examName = "SSC CHSL / MTS Tier-I Archive",
            year = "2022–2024",
            scope = "National",
            subject = "GK, Quant, Reasoning & English",
            positiveMarks = 2f,
            negativeMarks = 0.5f,
            questions = listOf(
                PastPaperQuestion(1, "Which Article of the Indian Constitution abolishes Untouchability?", listOf("Article 15", "Article 16", "Article 17", "Article 18"), 2, "Article 17 abolishes untouchability and forbids its practice in any form."),
                PastPaperQuestion(2, "If the cost price is 80% of the selling price, what is the profit percentage?", listOf("20%", "25%", "30%", "40%"), 1, "Profit = (100 − 80)/80 × 100 = 20/80 × 100 = 25%."),
                PastPaperQuestion(3, "Which gas is primarily responsible for the 'greenhouse effect'?", listOf("Nitrogen", "Oxygen", "Carbon dioxide", "Argon"), 2, "CO₂ traps outgoing infrared radiation, warming Earth's lower atmosphere."),
                PastPaperQuestion(4, "Select the synonym of 'Ephemeral'.", listOf("Permanent", "Short-lived", "Enormous", "Hostile"), 1, "Ephemeral means lasting for a very short time; antonym is permanent."),
                PastPaperQuestion(5, "In which year was the Battle of Plassey fought?", listOf("1757", "1764", "1773", "1857"), 0, "Battle of Plassey (23 June 1757) saw Robert Clive defeat Nawab Siraj-ud-Daulah."),
                PastPaperQuestion(6, "Which planet is known as the 'Morning Star' and 'Evening Star'?", listOf("Mars", "Mercury", "Venus", "Jupiter"), 2, "Venus is the brightest natural planet visible from Earth near sunrise and sunset."),
                PastPaperQuestion(7, "Find the missing number in the series: 2, 6, 12, 20, 30, ?", listOf("38", "40", "42", "44"), 2, "Pattern is n(n+1): 1×2, 2×3, 3×4, 4×5, 5×6, 6×7 = 42.")
            )
        ),
        PastQuestionPaper(
            id = "rrb_alp_groupd_pyq",
            examName = "RRB ALP / Group D Science Archive",
            year = "2022–2024",
            scope = "National",
            subject = "Physics, Chemistry & Biology",
            positiveMarks = 1f,
            negativeMarks = 0.33f,
            questions = listOf(
                PastPaperQuestion(1, "According to Ohm's Law, at constant temperature, current (I) is:", listOf("Directly proportional to R", "Directly proportional to V", "Inversely proportional to V", "Independent of V"), 1, "V = IR ⇒ I = V/R, so I is directly proportional to potential difference V."),
                PastPaperQuestion(2, "What is the chemical name of Plaster of Paris?", listOf("Calcium carbonate", "Calcium sulphate hemihydrate", "Calcium oxide", "Sodium carbonate"), 1, "Plaster of Paris is CaSO₄·½H₂O, obtained by heating gypsum (CaSO₄·2H₂O)."),
                PastPaperQuestion(3, "Which blood vessel carries oxygenated blood from the lungs to the heart?", listOf("Pulmonary artery", "Pulmonary vein", "Vena cava", "Aorta"), 1, "Pulmonary vein is the only vein carrying oxygenated blood (lungs → left atrium)."),
                PastPaperQuestion(4, "A convex lens always forms a real, inverted image of an object placed:", listOf("Between F and O", "At Focus", "Beyond Focus (F)", "Inside optical centre"), 2, "Beyond F, a convex lens converges rays to produce a real inverted image."),
                PastPaperQuestion(5, "Which metal has the highest electrical conductivity?", listOf("Gold", "Copper", "Silver", "Aluminium"), 2, "Silver (Ag) has the highest electrical and thermal conductivity among metals."),
                PastPaperQuestion(6, "Which organelle is called the 'suicide bag' of the cell?", listOf("Ribosome", "Lysosome", "Golgi body", "Vacuole"), 1, "Lysosomes contain hydrolytic enzymes capable of digesting worn-out cell components.")
            )
        ),
        PastQuestionPaper(
            id = "state_police_si_pyq",
            examName = "State Police Constable / SI Archive",
            year = "2022–2024",
            scope = "State",
            subject = "Law, Polity & State GK",
            positiveMarks = 2f,
            negativeMarks = 0.5f,
            questions = listOf(
                PastPaperQuestion(1, "Which writ is issued to release a person who has been illegally detained?", listOf("Mandamus", "Certiorari", "Habeas Corpus", "Quo Warranto"), 2, "Habeas Corpus protects personal liberty against unlawful detention."),
                PastPaperQuestion(2, "Minimum age required to become a member of the Lok Sabha is:", listOf("18 years", "21 years", "25 years", "30 years"), 2, "25 years for Lok Sabha / Vidhan Sabha; 30 years for Rajya Sabha / Vidhan Parishad."),
                PastPaperQuestion(3, "Which Fundamental Right is guaranteed under Article 21A?", listOf("Right to Property", "Right to Free & Compulsory Education (6–14 yrs)", "Right to Privacy", "Right to Vote"), 1, "Inserted by the 86th Constitutional Amendment Act, 2002."),
                PastPaperQuestion(4, "Who was the Chairman of the Drafting Committee of the Indian Constitution?", listOf("Dr. Rajendra Prasad", "Dr. B.R. Ambedkar", "Jawaharlal Nehru", "Sardar Patel"), 1, "Dr. B.R. Ambedkar chaired the 7-member Drafting Committee appointed in August 1947."),
                PastPaperQuestion(5, "Emergency number '112' in India integrates:", listOf("Only Police", "Police, Fire & Ambulance (ERSS)", "Only Highway Help", "Railway Helpline only"), 1, "Emergency Response Support System (ERSS 112) unifies police, fire, and medical dispatch.")
            )
        ),
        PastQuestionPaper(
            id = "upsssc_pet_pyq",
            examName = "UPSSSC PET / State Group-C Archive",
            year = "2022–2024",
            scope = "State",
            subject = "History, Economy, DI & Hindi/English",
            positiveMarks = 1f,
            negativeMarks = 0.25f,
            questions = listOf(
                PastPaperQuestion(1, "Who founded the 'Forward Bloc' in 1939?", listOf("Bhagat Singh", "Subhas Chandra Bose", "Lala Lajpat Rai", "Bal Gangadhar Tilak"), 1, "Subhas Chandra Bose founded the Forward Bloc after resigning as INC President."),
                PastPaperQuestion(2, "In India, the 'Green Revolution' was spearheaded by:", listOf("Dr. Verghese Kurien", "Dr. M.S. Swaminathan", "Dr. C.V. Raman", "Dr. Homi Bhabha"), 1, "M.S. Swaminathan led the Green Revolution; Verghese Kurien led the White Revolution (Operation Flood)."),
                PastPaperQuestion(3, "Which river flows through the city of Ayodhya?", listOf("Gomti", "Saryu", "Betwa", "Chambal"), 1, "Ayodhya lies on the banks of the Saryu (Ghaghara) river in Uttar Pradesh."),
                PastPaperQuestion(4, "The 'Panchayati Raj' system in India is a three-tier structure recommended by:", listOf("Sarkaria Commission", "Balwant Rai Mehta Committee", "Ashok Mehta Committee", "Kelkar Committee"), 1, "Balwant Rai Mehta (1957) recommended Gram Panchayat, Panchayat Samiti & Zila Parishad."),
                PastPaperQuestion(5, "If A : B = 2 : 3 and B : C = 4 : 5, what is A : B : C?", listOf("2 : 3 : 5", "8 : 12 : 15", "6 : 9 : 15", "4 : 6 : 15"), 1, "Scale to common B=12: A:B = 8:12 and B:C = 12:15 ⇒ 8 : 12 : 15.")
            )
        ),
        PastQuestionPaper(
            id = "clat_legal_gk_pyq",
            examName = "CLAT / Law Entrance GK & Polity Set",
            year = "2023–2024",
            scope = "National",
            subject = "Legal GK & Constitutional Law",
            positiveMarks = 1f,
            negativeMarks = 0.25f,
            questions = listOf(
                PastPaperQuestion(1, "The maxim 'Audi alteram partem' means:", listOf("Ignorance of law is no excuse", "Hear the other side", "Things speak for themselves", "Let the buyer beware"), 1, "A core principle of Natural Justice requiring fair hearing before any decision."),
                PastPaperQuestion(2, "Which Amendment lowered the voting age in India from 21 to 18 years?", listOf("42nd Amendment", "44th Amendment", "61st Amendment", "73rd Amendment"), 2, "61st Constitutional Amendment Act (1988), effective March 1989."),
                PastPaperQuestion(3, "Where is the seat of the International Court of Justice (ICJ)?", listOf("Geneva", "New York", "The Hague", "Vienna"), 2, "The ICJ sits at the Peace Palace in The Hague, Netherlands."),
                PastPaperQuestion(4, "Which Indian Constitutional doctrine bars Parliament from altering core constitutional principles?", listOf("Doctrine of Eclipse", "Basic Structure Doctrine", "Doctrine of Severability", "Pith & Substance"), 1, "Established by the Supreme Court in Kesavananda Bharati (1973)."),
                PastPaperQuestion(5, "The Uniform Civil Code is mentioned under which Directive Principle Article?", listOf("Article 40", "Article 44", "Article 48", "Article 50"), 1, "Article 44 of Part IV (DPSP) directs the State to endeavour to secure a Uniform Civil Code.")
            )
        ),
        PastQuestionPaper(
            id = "ugc_net_paper1_pyq",
            examName = "UGC NET Paper-I Aptitude Archive",
            year = "2022–2024",
            scope = "National",
            subject = "Teaching, Research & ICT",
            positiveMarks = 2f,
            negativeMarks = 0f,
            questions = listOf(
                PastPaperQuestion(1, "Which type of research tests cause-and-effect relationships under controlled conditions?", listOf("Historical", "Experimental", "Ex-post facto", "Ethnographic"), 1, "Experimental research manipulates an independent variable to observe its effect on a dependent variable."),
                PastPaperQuestion(2, "SWAYAM in Indian higher education refers to:", listOf("A scholarship portal", "A MOOC online learning platform", "A research grant body", "A hostel scheme"), 1, "Study Webs of Active-Learning for Young Aspiring Minds delivers free online courses."),
                PastPaperQuestion(3, "Which protocol is used for secure encrypted web browsing?", listOf("FTP", "HTTP", "HTTPS", "SMTP"), 2, "HTTPS uses TLS/SSL encryption over TCP port 443."),
                PastPaperQuestion(4, "In communication, 'semantic barrier' arises due to:", listOf("Loud traffic noise", "Ambiguous words or language mismatch", "Poor internet", "Fatigue"), 1, "Semantic barriers involve differences in vocabulary, jargon, or word meaning."),
                PastPaperQuestion(5, "The Kyoto Protocol mainly aimed at reducing:", listOf("Ozone-depleting CFCs", "Greenhouse gas emissions", "Acid rain only", "Marine plastics"), 1, "Kyoto Protocol (1997) targeted GHG emissions; Montreal Protocol (1987) targeted CFCs.")
            )
        ),
        PastQuestionPaper(
            id = "bpsc_mppsc_rpsc_pyq",
            examName = "BPSC / MPPSC / RPSC Prelims Archive",
            year = "2022–2024",
            scope = "State",
            subject = "State History, Geography & Economy",
            positiveMarks = 1f,
            negativeMarks = 0.25f,
            questions = listOf(
                PastPaperQuestion(1, "The ancient university of Nalanda was located in which present-day state?", listOf("Uttar Pradesh", "Bihar", "Odisha", "West Bengal"), 1, "Nalanda flourished in Bihar from the 5th to 12th century CE (Gupta period onwards)."),
                PastPaperQuestion(2, "Which Tiger Reserve in Madhya Pradesh is famous for being the inspiration for 'The Jungle Book'?", listOf("Panna", "Pench", "Satpura", "Madhav"), 1, "Pench National Park inspired Rudyard Kipling's classic The Jungle Book."),
                PastPaperQuestion(3, "The Aravalli range is primarily known as an example of:", listOf("Young Fold Mountains", "Old Residual Fold Mountains", "Block Mountains", "Volcanic Mountains"), 1, "Aravalli is one of the world's oldest fold mountain ranges (highest peak: Guru Shikhar, Mount Abu)."),
                PastPaperQuestion(4, "The Tropic of Cancer passes through how many Indian states?", listOf("6", "7", "8", "9"), 2, "GJ, RJ, MP, CG, JH, WB, TR, MZ (8 states)."),
                PastPaperQuestion(5, "Where did Mahatma Gandhi launch his first Satyagraha in India (1917)?", listOf("Kheda", "Ahmedabad", "Champaran", "Bardoli"), 2, "Champaran Satyagraha (Bihar, 1917) protested the Tinkathia indigo system.")
            )
        ),
        PastQuestionPaper(
            id = "gate_aptitude_pyq",
            examName = "GATE / Engineering General Aptitude",
            year = "2022–2024",
            scope = "National",
            subject = "Quantitative, Verbal & Logic",
            positiveMarks = 1f,
            negativeMarks = 0.33f,
            questions = listOf(
                PastPaperQuestion(1, "Two dice are rolled together. What is the probability that the sum is 7?", listOf("1/12", "1/6", "1/9", "5/36"), 1, "Favourable pairs = 6 ((1,6),(2,5),(3,4),(4,3),(5,2),(6,1)) out of 36 ⇒ 6/36 = 1/6."),
                PastPaperQuestion(2, "If 5 workers finish a task in 12 days, how many days will 10 workers take at the same rate?", listOf("3 days", "6 days", "8 days", "24 days"), 1, "Total work = 5 × 12 = 60 worker-days ⇒ 60 / 10 = 6 days."),
                PastPaperQuestion(3, "What is the remainder when 2^10 is divided by 5?", listOf("1", "2", "3", "4"), 3, "2^10 = 1024; 1024 mod 5 = 4."),
                PastPaperQuestion(4, "In binary, the decimal number 25 is represented as:", listOf("10101", "11001", "11011", "10011"), 1, "16 + 8 + 1 = 11001₂."),
                PastPaperQuestion(5, "Choose the odd one out: 121, 144, 169, 196, 210.", listOf("121", "169", "196", "210"), 3, "121 (11²), 144 (12²), 169 (13²), 196 (14²) are perfect squares; 210 is not.")
            )
        )
    )
}
