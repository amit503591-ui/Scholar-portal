package com.example.data

import com.example.data.model.ExamFactTopic

object RssbCetGradPdfCatalog {

    val weightageRows: List<Cet12WeightageRow> = listOf(
        Cet12WeightageRow("Indian History & National Movement", "12–15", "~9%", "Chronology, Acts, Social Reformers, Statement I & II"),
        Cet12WeightageRow("Rajasthan History, Art, Culture & Heritage", "22–26", "~16%", "Dynasties, Inscriptions, Forts, Match-the-Following"),
        Cet12WeightageRow("Geography (India & Rajasthan + 2011 Census)", "20–24", "~15%", "Minerals, Soils, Livestock, Census ranks, Rivers"),
        Cet12WeightageRow("Indian Polity & Rajasthan Administrative Setup", "15–18", "~11%", "Governor, CM, RPSC, HC, 73rd/74th, Amendments"),
        Cet12WeightageRow("Indian & Rajasthan Economy", "15–18", "~11%", "Economic Review, Policies, DMIC, RBI, Schemes"),
        Cet12WeightageRow("Science & Technology (Grad Applied Level)", "12–15", "~9%", "Space/Defence, Biotech, Everyday Chem, Optics"),
        Cet12WeightageRow("Computer & Information Technology", "8–10", "~6%", "RAM/ROM, OS, MS Office, Networking, Security"),
        Cet12WeightageRow("Logical Reasoning & Quantitative Aptitude", "20–24", "~15%", "DI, CI/SI, Mensuration, Ratio, Seating, Syllogism"),
        Cet12WeightageRow("General Hindi & General English", "14–16", "~10%", "Paribhashik, Sandhi/Samas, Letters, Voice/Narration")
    )

    val clusters: List<Cet12ClusterPack> = listOf(
        Cet12ClusterPack(
            id = "cetgrad_pdf_rj_hist",
            subjectArea = "Rajasthan History",
            title = "Dynasties, Inscriptions, Forts & 1857 in Rajasthan",
            hindiTitle = "राजस्थान राजवंश, शिलालेख, दुर्ग एवं 1857 की क्रांति",
            booklets = "CET Grad PDF Pattern",
            recurringPattern = "Guhila/Sisodia, Rathore, Chauhan, Kachwaha rulers; Bijolia/Ghosundi/Kumbhalgarh inscriptions; 1857 cantonments & Political Agents.",
            masterTrickEn = "1857 Agents: Mewar=Shawers, Marwar=Mac Mason, Kota=Burton, Jaipur=Eden. 6 Cantonments: Nasirabad, Neemuch, Erinpura, Deoli, Beawar, Kherwara ('N-N-E-D-B-K').",
            masterTrickHi = "1857 की 6 छावनियाँ: नसीराबाद, नीमच, एरिनपुरा, देवली, ब्यावर, खेरवाड़ा (ब्यावर व खेरवाड़ा ने भाग नहीं लिया)।",
            expectedHighlights = listOf("Ghosundi & Bijolia Inscriptions", "1857 Political Agents match", "Kumbha's titles & texts", "Hill Forts (UNESCO 2013)"),
            keyFacts = listOf(
                "Ghosundi Inscription (Chittor, 2nd c. BCE): Earliest stone evidence of Bhagavata (Vaishnava) cult in Rajasthan.",
                "Bijolia Inscription (1170 CE, Someshwar Chauhan): Composed by Gunabhadra; lists Chauhan genealogy & land terms.",
                "1857 Revolt started in Rajasthan on 28 May 1857 at Nasirabad (15th Bengal Native Infantry). Thakur Kushal Singh led Auwa (Battles of Bithora & Chelawas).",
                "Maharana Kumbha built 32 of 84 Mewar forts; composed Sangit Raj, Sangit Mimamsa & Suda Prabandh; Vijay Stambh marks Battle of Sarangpur (1437)."
            ),
            questions = listOf(
                Cet12QaItem(1, "Match List", "Match 1857 State → Political Agent: (a) Mewar, (b) Marwar, (c) Kota, (d) Jaipur", listOf("Shawers, Mac Mason, Burton, Eden", "Burton, Eden, Shawers, Mac Mason", "Eden, Shawers, Mac Mason, Burton", "Mac Mason, Burton, Eden, Shawers"), 0, "Mac Mason was beheaded at Auwa; Major Burton at Kota.", "Kota=Burton, Marwar=Mac Mason."),
                Cet12QaItem(2, "Representative PYQ", "Which two British cantonments in Rajasthan did NOT participate in the 1857 Revolt?", listOf("Nasirabad & Neemuch", "Beawar & Kherwara", "Erinpura & Deoli", "Nasirabad & Auwa"), 1, "Mer Regiment (Beawar) and Mewar Bhil Corps (Kherwara) stayed loyal.", "Remember: B & K stayed calm."),
                Cet12QaItem(3, "Statement I & II", "Statement I: Ghosundi inscription gives earliest proof of Vaishnavism in Rajasthan. Statement II: Bijolia inscription describes the Rathore dynasty.", listOf("Only I is correct", "Only II is correct", "Both correct", "Neither correct"), 0, "Bijolia inscription (1170 CE) records the Sambhar/Ajmer CHAUHAN dynasty, not Rathore.", "Bijolia = Chauhan (1170 CE)."),
                Cet12QaItem(4, "Expected Next", "Battle of Chelawas (18 Sep 1857) is also known as:", listOf("Battle of Black & White", "Battle of Haldighati", "Battle of Khanwa", "Battle of Girri-Sumel"), 0, "Fought between Thakur Kushal Singh (Auwa) and AGG George Patrick Lawrence.", "Chelawas = Kale-Goro ka Yuddha."),
                Cet12QaItem(5, "Representative PYQ", "Which famous treatise was NOT written by Maharana Kumbha?", listOf("Sangit Raj", "Sangit Mimamsa", "Rasik Priya commentary", "Prithviraj Raso"), 3, "Prithviraj Raso was composed by Chand Bardai (court poet of Prithviraj III).", "Chand Bardai → Prithviraj Raso."),
                Cet12QaItem(6, "Expected Next", "Which fort of Rajasthan is classified as a 'Jal Durg' (Water Fort) at Ahu–Kalisindh confluence?", listOf("Mehrangarh", "Gagron Fort (Jhalawar)", "Junagarh", "Taragarh"), 1, "Gagron has zero foundation; stands directly on rock surrounded by Ahu & Kalisindh.", "Gagron = Best Jal Durg."),
                Cet12QaItem(7, "Representative PYQ", "Battle of Girri-Sumel (1544) was fought between:", listOf("Sher Shah Suri & Maldev (Jaita-Kumpa)", "Akbar & Maharana Pratap", "Babur & Rana Sanga", "Alauddin & Hammir"), 0, "Sher Shah famously remarked 'I almost lost the empire of Hindustan for a handful of millet.'", "1544 = Millet quote."),
                Cet12QaItem(8, "Match List", "Match Fort → Builder/Region: (a) Kumbhalgarh, (b) Mehrangarh, (c) Junagarh, (d) Amber", listOf("Kumbha, Rao Jodha, Rai Singh, Man Singh I", "Rai Singh, Kumbha, Man Singh, Jodha", "Jodha, Man Singh, Kumbha, Rai Singh", "Man Singh, Jodha, Rai Singh, Kumbha"), 0, "Junagarh (Bikaner, 'Zameen ka Zewar') was built by Maharaja Rai Singh (1589–94).", "Kumbhalgarh=36 km wall (Great Wall of India)."),
                Cet12QaItem(9, "Expected Next", "Who led the heroic Saka of Ranthambore (1301) against Alauddin Khalji?", listOf("Ratan Singh", "Hammir Dev Chauhan", "Kanhad Dev", "Satal Dev"), 1, "First Saka of Rajasthan (1301); Queen Rang Devi performed Jal Jauhar.", "1301 Ranthambore = 1st Saka of RJ."),
                Cet12QaItem(10, "Representative PYQ", "Who founded the 'Samp Sabha' (1883) for Bhil awakening?", listOf("Motilal Tejawat", "Govind Guru", "Vijay Singh Pathik", "Arjun Lal Sethi"), 1, "Mangarh Dham Massacre (17 Nov 1913) is tied to Govind Guru's Bhagat movement.", "Samp Sabha = Govind Guru (1883).")
            )
        ),
        Cet12ClusterPack(
            id = "cetgrad_pdf_rj_geo_census",
            subjectArea = "Rajasthan Geo & Census",
            title = "Minerals, Wildlife, Livestock & 2011 Census",
            hindiTitle = "खनिज, वन्यजीव, पशुधन एवं जनगणना 2011",
            booklets = "CET Grad PDF Pattern",
            recurringPattern = "Monopoly minerals (Wollastonite, Jasper, Lead-Zinc), Tiger Reserves & Ramsar sites, 20th Livestock Census, 2011 Literacy/Sex-Ratio/Density extremes.",
            masterTrickEn = "2011 RJ Census: Pop=6.85 cr, Density=200, Sex Ratio=928 (Child 888), Literacy=66.1% (M 79.2%, F 52.1%). Max Literacy=Kota, Min=Jalore. Max Sex Ratio=Dungarpur (994).",
            masterTrickHi = "2011 जनगणना: जनसंख्या 6.85 करोड़, घनत्व 200, लिंगानुपात 928 (सर्वाधिक डूंगरपुर 994, न्यूनतम धौलपुर 846), साक्षरता 66.1% (सर्वाधिक कोटा, न्यूनतम जालौर)।",
            expectedHighlights = listOf("Monopoly minerals match", "2011 Census district extremes", "Ramsar & Tiger Reserves", "20th Livestock Census ranks"),
            keyFacts = listOf(
                "Rajasthan holds virtual monopoly (90–100%) in Wollastonite, Jasper, Lead-Zinc (Zawar/Rampura Agucha), and Selenite.",
                "Copper belts: Khetri–Singhana (Jhunjhunu/Neem ka Thana), Kho-Dariba (Alwar). Iron ore: Morija-Banol (Jaipur), Nathara ki Pal (Udaipur).",
                "Rajasthan Ramsar sites: Keoladeo National Park (Bharatpur, 1981) & Sambhar Lake (1990).",
                "20th Livestock Census: Rajasthan ranks #1 in Goats, Camels & Donkeys; #2 in Total Livestock (56.8M) & Sheep."
            ),
            questions = listOf(
                Cet12QaItem(1, "Match List", "Match Mineral → Famous Mine: (a) Lead-Zinc, (b) Copper, (c) Tungsten, (d) Rock Phosphate", listOf("Zawar, Khetri, Degana, Jhamarkotra", "Khetri, Zawar, Jhamarkotra, Degana", "Degana, Khetri, Zawar, Jhamarkotra", "Jhamarkotra, Degana, Khetri, Zawar"), 0, "Jhamarkotra (Udaipur) is India's top rock phosphate mine; Degana (Nagaur) = tungsten.", "Jhamarkotra = Phosphate!"),
                Cet12QaItem(2, "Representative PYQ", "According to Census 2011, which Rajasthan district had the LOWEST female literacy rate?", listOf("Sirohi", "Jalore", "Barmer", "Pratapgarh"), 1, "Jalore recorded ~38.5% female literacy (overall 54.9% — lowest in state).", "Max Literacy=Kota, Min=Jalore."),
                Cet12QaItem(3, "Representative PYQ", "Which district had the HIGHEST sex ratio in Rajasthan (Census 2011)?", listOf("Rajsamand", "Dungarpur (994)", "Pali", "Pratapgarh"), 1, "Dungarpur = 994, Rajsamand = 990, Pali = 987. Lowest: Dholpur (846).", "High=Dungarpur, Low=Dholpur."),
                Cet12QaItem(4, "Expected Next", "Which Rajasthan district had population density LOWER than 100 persons/km² (2011)?", listOf("Jaisalmer (17)", "Barmer (92)", "Bikaner (78)", "All of these"), 3, "Jaisalmer (17), Bikaner (78) & Barmer (92) all sit below 100 (state avg = 200).", "3 desert districts < 100!"),
                Cet12QaItem(5, "Statement I & II", "Statement I: Keoladeo and Sambhar are Rajasthan's two Ramsar sites. Statement II: Mukundra Hills is a Tiger Reserve.", listOf("Only I", "Only II", "Both I and II are correct", "Neither"), 2, "Rajasthan Tiger Reserves include Ranthambore, Sariska, Mukundra Hills, Ramgarh Vishdhari & Dholpur-Karauli.", "Both statements true."),
                Cet12QaItem(6, "Expected Next", "Which animal species gives Rajasthan the #1 rank nationally in the 20th Livestock Census?", listOf("Cattle", "Buffaloes", "Goats & Camels", "Pigs"), 2, "Rajasthan holds >80% of India's camels and top share of goats.", "Desert = Camels + Goats #1."),
                Cet12QaItem(7, "Representative PYQ", "Desert National Park (Jaisalmer–Barmer) is the primary natural sanctuary for:", listOf("Asiatic Lion", "Great Indian Bustard (Godawan)", "One-horned Rhino", "Snow Leopard"), 1, "Godawan is Rajasthan's State Bird; critically endangered.", "Godawan = Desert NP."),
                Cet12QaItem(8, "Expected Next", "Which soil type in Rajasthan is ideal for Cotton & Soybean in the Hadoti plateau?", listOf("Arid Sandy", "Medium Black (Vertisol)", "Saline", "Laterite"), 1, "Kota, Bundi, Baran & Jhalawar have fertile basalt-derived Vertisols.", "Hadoti = Black soil."),
                Cet12QaItem(9, "Representative PYQ", "Highest peak of Central Aravalli (Ajmer) is:", listOf("Guru Shikhar", "Taragarh / Todgarh (Moramji)", "Achalgarh", "Raghunathgarh"), 1, "Moramji/Goramji (933 m); Guru Shikhar = South (1722 m); Raghunathgarh = North (1055 m).", "S=Guru, C=Moramji, N=Raghunathgarh."),
                Cet12QaItem(10, "Representative PYQ", "Mawat (मावठ) winter rainfall in Rajasthan originates from:", listOf("Bay of Bengal Monsoon", "Western Disturbances (Mediterranean)", "Arabian Sea Cyclone", "Retreating NE Monsoon"), 1, "Beneficial for Rabi crops (wheat, mustard — 'Golden Drops').", "Mawat = Western Disturbances.")
            )
        ),
        Cet12ClusterPack(
            id = "cetgrad_pdf_rj_econ",
            subjectArea = "Rajasthan Economy",
            title = "Economic Review, Industrial Policies, RIICO & Tourism",
            hindiTitle = "आर्थिक समीक्षा, औद्योगिक नीतियाँ, RIICO एवं पर्यटन",
            booklets = "CET Grad PDF Pattern",
            recurringPattern = "RIICO/RFC/RAJSICO setup years, RIPS, DMIC, Solar/Wind Energy ranks, Tourism circuits & flagship state welfare schemes.",
            masterTrickEn = "Institution Years: RFC=1955, RAJSICO=1961, RIICO=1980 (split from RIMDC 1969), RUDA=1995. Solar park giant = Bhadla (Phalodi/Jodhpur).",
            masterTrickHi = "संस्थान वर्ष: RFC (1955), राजसीको (1961), रीको (1980), रूडा (1995), पर्यटन उद्योग का दर्जा (1989 — यूनुस समिति)।",
            expectedHighlights = listOf("RIICO/RFC/RAJSICO/RUDA years", "RIPS & Solar/Wind energy", "Pachpadra HPCL:RJ 74:26", "Tourism Circuits & Yunus Comm"),
            keyFacts = listOf(
                "Rajasthan became the 1st Indian state to grant Tourism 'Industry Status' in 1989 (Mohammad Yunus Committee).",
                "Pachpadra Refinery (Barmer/Balotra): Joint venture of HPCL (74%) & Rajasthan Govt (26%), BS-VI 9 MMTPA.",
                "DMIC (Delhi–Mumbai Industrial Corridor): ~38% length runs through Rajasthan; Khushkhera-Bhiwadi-Neemrana & Jodhpur-Pali-Marwar nodes.",
                "Rajasthan Energy: Leading state in installed Solar capacity (~Bhadla, Fatehgarh, Nokh, Pugal) and Rajasthan Solar Energy Policy."
            ),
            questions = listOf(
                Cet12QaItem(1, "Match List", "Match Agency → Establishment Year: (a) RFC, (b) RAJSICO, (c) RIICO, (d) RUDA", listOf("1955, 1961, 1980, 1995", "1961, 1955, 1995, 1980", "1980, 1995, 1955, 1961", "1950, 1965, 1975, 1990"), 0, "RFC finances MSMEs; RAJSICO handles marketing/dry ports; RIICO develops industrial areas; RUDA supports rural non-farm.", "55 → 61 → 80 → 95."),
                Cet12QaItem(2, "Representative PYQ", "Equity share ratio between HPCL and Rajasthan Govt in Pachpadra Refinery is:", listOf("50 : 50", "74 : 26", "60 : 40", "80 : 20"), 1, "HPCL holds 74%, Rajasthan Govt holds 26%.", "74 : 26."),
                Cet12QaItem(3, "Representative PYQ", "Tourism was granted 'Industry Status' in Rajasthan (1989) on the recommendation of:", listOf("Sarkaria Committee", "Mohammad Yunus Committee", "Kelkar Committee", "P.K. Dave Committee"), 1, "First state in India to declare Tourism an industry.", "1989 = Yunus Committee."),
                Cet12QaItem(4, "Expected Next", "What percentage of the Delhi–Mumbai Industrial Corridor (DMIC) passes through Rajasthan?", listOf("~18%", "~28%", "~38%", "~55%"), 2, "Approx. 38% (second largest share after Gujarat/Maharashtra).", "DMIC in RJ ≈ 38%."),
                Cet12QaItem(5, "Statement I & II", "Statement I: RIPS stands for Rajasthan Investment Promotion Scheme. Statement II: Bhadla Solar Park is in Phalodi/Jodhpur.", listOf("Only I", "Only II", "Both I and II are correct", "Neither"), 2, "RIPS boosts manufacturing/green hydrogen/EV capex subsidies.", "Both accurate."),
                Cet12QaItem(6, "Expected Next", "Which city houses Rajasthan's famous Japanese Industrial Investment Zone (JETRO)?", listOf("Kota", "Neemrana (Alwar/Kotputli-Behror)", "Udaipur", "Bikaner"), 1, "Second Japanese zone is at Ghiloth (Behror).", "Japanese Zone = Neemrana & Ghiloth."),
                Cet12QaItem(7, "Representative PYQ", "Inland Container Depots (Dry Ports) in Rajasthan are operated mainly by:", listOf("RFC", "RAJSICO", "NABARD", "SEBI"), 1, "RAJSICO operates ICDs at Jaipur, Jodhpur, Bhilwara, Bhiwadi, etc.", "Dry ports = RAJSICO."),
                Cet12QaItem(8, "Expected Next", "Which scheme provides financial aid for orphans & vulnerable children raised by relatives in Rajasthan?", listOf("Palanhar Yojana", "Anuprati Yojana", "Rajshri Yojana", "Chiranjeevi"), 0, "Palanhar supports schooling & monthly upkeep up to age 18.", "Palanhar = Caregiver support."),
                Cet12QaItem(9, "Representative PYQ", "Mukhyamantri Anuprati Coaching Yojana is aimed at:", listOf("Free sports kits", "Free competitive exam coaching for meritorious youth", "Solar pumps", "Crop insurance"), 1, "Covers UPSC, RPSC, IIT/NEET, CET, REET etc. for eligible income groups.", "Anuprati = Free Coaching."),
                Cet12QaItem(10, "Expected Next", "Which Rajasthan river basin is targeted for interlinking with Parbati–Kalisindh–Chambal (ERCP)?", listOf("Luni Basin", "Chambal/Eastern 13+ districts", "Ghaggar Basin", "Mahi Basin"), 1, "Modified PKC–ERCP aims to provide drinking & irrigation water across Eastern Rajasthan.", "ERCP = Eastern RJ.")
            )
        ),
        Cet12ClusterPack(
            id = "cetgrad_pdf_ind_hist",
            subjectArea = "Indian History",
            title = "Indian National Movement (1885–1947) & Social Reforms",
            hindiTitle = "भारतीय राष्ट्रीय आंदोलन (1885–1947) एवं सामाजिक सुधार",
            booklets = "CET Grad PDF Pattern",
            recurringPattern = "INC sessions, Acts (1909, 1919, 1935), Revolutionary outfits, Gandhi movements chronology & socio-religious founders.",
            masterTrickEn = "Chronology: 1905 Bengal Partition → 1907 Surat Split → 1916 Lucknow Pact → 1919 Rowlatt/Jallianwala → 1920 NCM → 1930 Dandi → 1942 Quit India → 1946 Cabinet Mission.",
            masterTrickHi = "कांग्रेस अधिवेशन: 1885 बंबई (W.C. बनर्जी), 1907 सूरत विभाजन, 1916 लखनऊ समझौता, 1924 बेलगाम (गाँधी), 1929 लाहौर (पूर्ण स्वराज), 1938 हरिपुरा (बोस)।",
            expectedHighlights = listOf("1909 / 1919 / 1935 Acts", "INC Sessions match", "Revolutionaries (HSRA/Ghadar)", "Reform Movements"),
            keyFacts = listOf(
                "Indian Councils Act 1909 (Morley-Minto): Separate electorates for Muslims. GoI Act 1919 (Montagu-Chelmsford): Provincial Dyarchy. GoI Act 1935: Provincial Autonomy & Federal Court.",
                "First woman INC President: Annie Besant (1917, Calcutta). First Indian woman INC President: Sarojini Naidu (1925, Kanpur).",
                "Ghadar Party (1913, San Francisco): Lala Hardayal & Sohan Singh Bhakna. HSRA (1928, Delhi): Chandrashekhar Azad & Bhagat Singh."
            ),
            questions = listOf(
                Cet12QaItem(1, "Match List", "Match Reform Body → Founder: (a) Brahmo Samaj, (b) Arya Samaj, (c) Satyashodhak Samaj, (d) Prarthana Samaj", listOf("Raja Ram Mohan Roy, Dayananda, Phule, Atmaram Pandurang", "Dayananda, Roy, Pandurang, Phule", "Phule, Roy, Dayananda, Vivekananda", "Vivekananda, Phule, Roy, Dayananda"), 0, "1828, 1875, 1873, 1867 respectively.", "1828–1867–1873–1875."),
                Cet12QaItem(2, "Representative PYQ", "In which INC session did Mahatma Gandhi preside as President (his only time)?", listOf("1920 Nagpur", "1924 Belgaum", "1929 Lahore", "1931 Karachi"), 1, "Belgaum (Karnataka), 1924.", "Gandhi = 1924 Belgaum ONLY."),
                Cet12QaItem(3, "Representative PYQ", "Which Act introduced 'Provincial Autonomy' and abolished Dyarchy in provinces?", listOf("Act of 1909", "Act of 1919", "Government of India Act 1935", "Act of 1858"), 2, "GoI Act 1935 shifted Dyarchy to Centre and granted Provincial Autonomy.", "1919=Prov Dyarchy, 1935=Prov Autonomy."),
                Cet12QaItem(4, "Statement I & II", "Statement I: Sarojini Naidu was first Indian woman INC President (1925). Statement II: Annie Besant was first woman INC President (1917).", listOf("Only I", "Only II", "Both I and II are correct", "Neither"), 2, "1917 Calcutta (Besant), 1925 Kanpur (Naidu).", "1917 vs 1925 (+8 yrs)."),
                Cet12QaItem(5, "Expected Next", "Who founded the Hindustan Socialist Republican Association (HSRA) at Feroz Shah Kotla (1928)?", listOf("Lala Lajpat Rai", "Bhagat Singh & Chandrashekhar Azad", "Subhas Chandra Bose", "Aurobindo Ghosh"), 1, "Transformed HRA (1924) into HSRA (1928).", "HSRA = 1928 Delhi."),
                Cet12QaItem(6, "Representative PYQ", "Poona Pact (September 1932) was signed between:", listOf("Gandhi & Jinnah", "Gandhi & Dr. B.R. Ambedkar", "Nehru & Bose", "Irwin & Gandhi"), 1, "Ended Communal Award separate electorates for Depressed Classes; increased reserved seats.", "1932 = Yerwada Jail Pact."),
                Cet12QaItem(7, "Expected Next", "Cabinet Mission Plan (1946) consisted of which three members?", listOf("Pethick-Lawrence, Stafford Cripps, A.V. Alexander", "Mountbatten, Attlee, Wavell", "Simon, Lytton, Curzon", "Linlithgow, Irwin, Reading"), 0, "Formed the framework of India's Constituent Assembly.", "P-C-A trio (1946)."),
                Cet12QaItem(8, "Representative PYQ", "Who gave the slogan 'Do or Die' during the Quit India Movement (8 Aug 1942)?", listOf("Sardar Patel", "Mahatma Gandhi", "Subhas Chandra Bose", "Tilak"), 1, "Launched at Gowalia Tank Maidan (August Kranti Maidan), Mumbai.", "8 Aug 1942 = Quit India."),
                Cet12QaItem(9, "Representative PYQ", "Arrange chronologically: 1. Dandi March, 2. Chauri Chaura, 3. Jallianwala Bagh, 4. Partition of Bengal", listOf("4, 3, 2, 1", "3, 4, 2, 1", "4, 2, 3, 1", "1, 2, 3, 4"), 0, "1905 → 1919 → 1922 → 1930.", "05 → 19 → 22 → 30."),
                Cet12QaItem(10, "Expected Next", "Who led the Bardoli Satyagraha (1928) in Gujarat?", listOf("Gandhi", "Vallabhbhai Patel", "Morarji Desai", "K.M. Munshi"), 1, "Women of Bardoli conferred the title 'Sardar' on Patel.", "Bardoli = Sardar.")
            )
        ),
        Cet12ClusterPack(
            id = "cetgrad_pdf_polity_admin",
            subjectArea = "Polity & RJ Admin",
            title = "State Executive, RPSC, High Court & Constitutional Articles",
            hindiTitle = "राज्य कार्यपालिका, RPSC, उच्च न्यायालय एवं अनुच्छेद",
            booklets = "CET Grad PDF Pattern",
            recurringPattern = "Governor discretionary powers (Art 163/200/213), Chief Minister & Council cap (15%), RPSC, Rajasthan High Court (Jodhpur/Jaipur bench), Chief Secretary.",
            masterTrickEn = "State parallels (+89/+90 rule!): President 72 → Gov 161 (Pardon); PM 74 → CM 163; AG 76 → Adv Gen 165; Ordinance 123 → 213.",
            masterTrickHi = "संघ→राज्य शॉर्टकट: राष्ट्रपति अध्यादेश 123 → राज्यपाल 213; क्षमादान 72 → 161; महान्यायवादी 76 → महाधिवक्ता 165।",
            expectedHighlights = listOf("Art 153–167 (Governor & CM)", "Rajasthan High Court benches", "RPSC composition & removal", "91st Amendment (15% cabinet cap)"),
            keyFacts = listOf(
                "Rajasthan High Court established 29 Aug 1949 at Jodhpur (Principal Seat); Jaipur Bench restored 31 Jan 1977. First Chief Justice: Kamal Kant Verma.",
                "RPSC established 20 Aug 1949 (HQ Ajmer); 1st Chair Sir S.K. Ghosh; members appointed by Governor but REMOVED ONLY by President (on SC report).",
                "91st Amendment (2003): Max Council of Ministers = 15% of Assembly strength (RJ: 15% of 200 = max 30 including CM).",
                "First Chief Secretary of Rajasthan: K. Radhakrishnan (1949); First woman Chief Secretary: Kushal Singh (2009)."
            ),
            questions = listOf(
                Cet12QaItem(1, "Representative PYQ", "Who can REMOVE a member or chairperson of RPSC (State Public Service Commission)?", listOf("Governor", "Chief Minister", "President of India", "High Court Chief Justice"), 2, "Appointed by Governor, but ONLY President can remove them (Art 317).", "Appoint=Gov; Remove=President!"),
                Cet12QaItem(2, "Representative PYQ", "Maximum strength of Council of Ministers in Rajasthan (200-seat Assembly) per 91st Amendment?", listOf("20", "25", "30 (including CM)", "36"), 2, "15% of 200 = 30 ministers maximum; minimum is 12.", "Min 12, Max 15% = 30."),
                Cet12QaItem(3, "Representative PYQ", "Which Article empowers the Governor of a State to promulgate an Ordinance?", listOf("Article 123", "Article 161", "Article 200", "Article 213"), 3, "President = Art 123; Governor = Art 213.", "Swap first 2 digits: 123 → 213."),
                Cet12QaItem(4, "Expected Next", "Who was the first Chief Justice of Rajasthan High Court?", listOf("Justice I.D. Dua", "Justice Kamal Kant Verma", "Justice Kanta Bhatnagar", "Justice Navin Sinha"), 1, "Inaugurated at Jodhpur on 29 Aug 1949.", "1st CJ RJ HC = K.K. Verma."),
                Cet12QaItem(5, "Statement I & II", "Statement I: First woman Chief Secretary of Rajasthan was Kushal Singh. Statement II: Chief Secretary is appointed by the Governor alone.", listOf("Only I is correct", "Only II is correct", "Both correct", "Neither correct"), 0, "Chief Secretary is selected/appointed by the Chief Minister (senior-most IAS).", "CS = CM's choice."),
                Cet12QaItem(6, "Expected Next", "Under Article 165, who is the highest law officer of a State?", listOf("Attorney General", "Advocate General", "Solicitor General", "Public Prosecutor"), 1, "Holds office during the pleasure of the Governor.", "Centre=AG (76), State=Adv Gen (165)."),
                Cet12QaItem(7, "Representative PYQ", "Which Article deals with reserving a State Bill by the Governor for President's consideration?", listOf("Article 155", "Article 163", "Article 200", "Article 214"), 2, "Art 200 = Assent / Withhold / Return / Reserve for President.", "Art 200 = Governor's bill options."),
                Cet12QaItem(8, "Expected Next", "Principal Seat of Rajasthan High Court is in ____ and its permanent Bench is in ____.", listOf("Jaipur, Jodhpur", "Jodhpur, Jaipur", "Ajmer, Kota", "Udaipur, Jaipur"), 1, "Jodhpur Principal Seat; Jaipur Bench (1977).", "Principal = Jodhpur."),
                Cet12QaItem(9, "Representative PYQ", "Maximum gap allowed between two consecutive sessions of a State Legislative Assembly?", listOf("3 months", "4 months", "6 months", "1 year"), 2, "Must meet at least twice a year (Art 174).", "Max gap = 6 months."),
                Cet12QaItem(10, "Expected Next", "Which Constitutional Amendment gave Constitutional status to Panchayati Raj (11th Schedule, 29 items)?", listOf("42nd", "52nd", "73rd (1992)", "74th"), 2, "Nagaur (Rajasthan, 2 Oct 1959) launched India's first 3-tier PRI.", "73rd = Rural (29), 74th = Urban (18).")
            )
        ),
        Cet12ClusterPack(
            id = "cetgrad_pdf_scitech",
            subjectArea = "Science & Tech",
            title = "ISRO, DRDO, Biotech, Energy & Applied Science",
            hindiTitle = "विज्ञान एवं तकनीक: अंतरिक्ष, रक्षा, जैव तकनीक एवं भौतिकी",
            booklets = "CET Grad PDF Pattern",
            recurringPattern = "ISRO vehicles/missions, IGMDP missiles, Renewable energy/nuclear, Biotechnology (CRISPR/GM crops/PCR), Optics & Everyday Chemistry.",
            masterTrickEn = "IGMDP 'P-A-T-N-A': Prithvi (S-to-S), Agni (Ballistic), Trishul (S-to-A), Nag (Anti-tank), Akash (S-to-A).",
            masterTrickHi = "मिसाइल ट्रिक 'P-A-T-N-A': पृथ्वी, अग्नि, त्रिशूल, नाग (टैंक रोधी), आकाश।",
            expectedHighlights = listOf("PSLV / LVM3 / Aditya-L1 / Gaganyaan", "PCR, ELISA, CRISPR, Bt-Cotton", "Nuclear plants in India", "Ohm's Law & Mirrors/Lenses"),
            keyFacts = listOf(
                "Rawatbhata Atomic Power Station (Chittorgarh, RJ) is a PHWR built with Canadian collaboration.",
                "Biotech basics: PCR amplifies DNA; ELISA detects HIV/antibodies; Bt-cotton uses Bacillus thuringiensis gene.",
                "1 kWh = 3.6 × 10⁶ Joules (1 unit of electricity). 1 HP = 746 Watts."
            ),
            questions = listOf(
                Cet12QaItem(1, "Representative PYQ", "What does the 'N' stand for in India's IGMDP missile mnemonic 'PATNA'?", listOf("Nagastra", "Nag (Fire-and-Forget Anti-Tank)", "Nirbhay", "Nandi"), 1, "Prithvi, Agni, Trishul, Nag, Akash.", "Nag = Cobra/Anti-tank."),
                Cet12QaItem(2, "Representative PYQ", "Rawatbhata Nuclear Power Plant in Rajasthan uses which reactor type?", listOf("Boiling Water Reactor", "Pressurized Heavy Water Reactor (PHWR)", "Fast Breeder", "Fusion"), 1, "Uses natural uranium fuel & heavy water (D₂O) moderator.", "Rawatbhata = PHWR (Chittorgarh)."),
                Cet12QaItem(3, "Expected Next", "Which technique is used to rapidly amplify a tiny DNA sample into millions of copies?", listOf("ELISA", "PCR (Polymerase Chain Reaction)", "ECG", "MRI"), 1, "Invented by Kary Mullis (Nobel 1993).", "PCR = DNA Photocopy."),
                Cet12QaItem(4, "Expected Next", "Commercial unit of electrical energy (1 kWh) equals how many Joules?", listOf("3.6 × 10³ J", "3.6 × 10⁵ J", "3.6 × 10⁶ J", "746 J"), 2, "1000 W × 3600 s = 3.6 × 10⁶ J.", "1 kWh = 3.6 MJ."),
                Cet12QaItem(5, "Representative PYQ", "Which metal is present at the core of Chlorophyll vs Haemoglobin?", listOf("Iron vs Magnesium", "Magnesium vs Iron", "Calcium vs Zinc", "Copper vs Iron"), 1, "Chlorophyll = Mg; Haemoglobin = Fe.", "Plant=Mg, Blood=Fe."),
                Cet12QaItem(6, "Expected Next", "Optical fibres transmit high-speed internet signals using which phenomenon?", listOf("Diffraction", "Polarization", "Total Internal Reflection (TIR)", "Scattering"), 2, "Light reflects inside glass core above critical angle.", "TIR = Optical fibre & diamond."),
                Cet12QaItem(7, "Representative PYQ", "Which ISRO mission is India's first solar observatory at Lagrange Point L1?", listOf("Chandrayaan-3", "Aditya-L1", "Mangalyaan", "XPoSat"), 1, "Launched Sep 2023 aboard PSLV-C57.", "Aditya = Sun."),
                Cet12QaItem(8, "Statement I & II", "Statement I: Bt-Cotton is genetically modified with Bacillus thuringiensis gene. Statement II: It resists bollworm pests.", listOf("Only I", "Only II", "Both I and II are correct", "Neither"), 2, "First widely approved GM crop in India (2002).", "Both correct."),
                Cet12QaItem(9, "Representative PYQ", "Which gas causes depletion of the stratospheric ozone layer?", listOf("Nitrogen", "CFCs (Chlorofluorocarbons)", "Oxygen", "Hydrogen"), 1, "Montreal Protocol (1987) phased out CFCs.", "16 Sep = Ozone Day."),
                Cet12QaItem(10, "Expected Next", "A convex mirror is preferred for vehicle rear-view mirrors because it:", listOf("Magnifies images", "Gives erect, diminished & WIDE field of view", "Inverts images", "Absorbs glare"), 1, "Always forms virtual, erect, smaller images.", "Rear-view = Convex.")
            )
        ),
        Cet12ClusterPack(
            id = "cetgrad_pdf_computer",
            subjectArea = "Computer & IT",
            title = "OS, Networking, DBMS, Cyber Security & MS Office",
            hindiTitle = "कंप्यूटर एवं IT: OS, नेटवर्किंग, DBMS, साइबर सुरक्षा",
            booklets = "CET Grad PDF Pattern",
            recurringPattern = "OSI layers & ports, IPv4/MAC, SQL DDL/DML, Excel formulas, Memory hierarchy & Malware types (Phishing/Ransomware/Trojan).",
            masterTrickEn = "Ports: FTP(21), SSH(22), SMTP(25), DNS(53), HTTP(80), HTTPS(443). Memory: Reg > Cache > RAM > SSD > HDD.",
            masterTrickHi = "पोर्ट ट्रिक: HTTP=80, HTTPS=443, FTP=21, SMTP=25, DNS=53। IPv4=32 बिट, IPv6=128 बिट, MAC=48 बिट।",
            expectedHighlights = listOf("OSI 7 Layers & Devices", "SQL DDL vs DML vs DCL", "Ransomware/Phishing/Firewall", "Excel absolute \$A\$1 & VLOOKUP"),
            keyFacts = listOf(
                "Router operates at Network Layer (L3, IP); Switch & Bridge at Data Link Layer (L2, MAC); Hub & Repeater at Physical Layer (L1).",
                "SMTP sends email (push); POP3/IMAP receive email (pull).",
                "Phishing = deceptive link stealing credentials; Ransomware = encrypts files demanding ransom; Trojan = malware disguised as useful app."
            ),
            questions = listOf(
                Cet12QaItem(1, "Match List", "Match Device → OSI Layer: (a) Hub, (b) Switch, (c) Router, (d) Gateway", listOf("Physical, Data Link, Network, Application", "Network, Physical, Data Link, Transport", "Data Link, Network, Physical, Session", "Application, Router, Switch, Physical"), 0, "Core networking table repeated across RSSB grad papers.", "H-S-R = L1-L2-L3."),
                Cet12QaItem(2, "Representative PYQ", "Which protocol securely fetches web pages on default TCP port 443?", listOf("HTTP", "FTP", "HTTPS", "SMTP"), 2, "Uses TLS/SSL encryption; HTTP uses port 80.", "S = Secure (443)."),
                Cet12QaItem(3, "Expected Next", "Which SQL command category contains CREATE, ALTER, DROP, and TRUNCATE?", listOf("DML", "DDL", "DCL", "TCL"), 1, "DDL = Data Definition Language (defines schema).", "DDL = Structure; DML = Rows."),
                Cet12QaItem(4, "Representative PYQ", "Length of an IPv4 address vs MAC address?", listOf("32-bit vs 48-bit", "128-bit vs 32-bit", "16-bit vs 64-bit", "48-bit vs 128-bit"), 0, "IPv6 is 128-bit.", "IPv4=32, MAC=48, IPv6=128."),
                Cet12QaItem(5, "Expected Next", "In MS Excel, which cell reference locks BOTH column and row when copied?", listOf("A1", "\$A1", "A\$1", "\$A\$1"), 3, "Dollar sign locks the following column/row axis.", "\$ = Lock."),
                Cet12QaItem(6, "Representative PYQ", "Malware that locks/encrypts your files and demands payment for a decryption key?", listOf("Spyware", "Adware", "Ransomware", "Cookie"), 2, "Famous example: WannaCry.", "Ransom = Extortion."),
                Cet12QaItem(7, "Expected Next", "Which protocol sends outgoing email between mail servers?", listOf("POP3", "IMAP", "SMTP", "DHCP"), 2, "Simple Mail Transfer Protocol (port 25/587).", "SMTP = Send Mail."),
                Cet12QaItem(8, "Representative PYQ", "Fastest memory situated closest to the CPU core?", listOf("RAM", "Registers", "SSD", "Optical DVD"), 1, "Registers > L1/L2/L3 Cache > RAM > SSD/HDD.", "Registers win speed."),
                Cet12QaItem(9, "Statement I & II", "Statement I: DNS translates domain names into IP addresses. Statement II: DHCP assigns dynamic IP addresses automatically.", listOf("Only I", "Only II", "Both I and II are correct", "Neither"), 2, "DNS = phonebook of web; DHCP = dynamic IP leasing.", "Both true."),
                Cet12QaItem(10, "Representative PYQ", "Primary purpose of a Firewall in a computer network?", listOf("Cool the CPU", "Filter unauthorized incoming/outgoing traffic", "Increase screen DPI", "Format disks"), 1, "Works as security gatekeeper using packet/state rules.", "Firewall = Packet filter.")
            )
        ),
        Cet12ClusterPack(
            id = "cetgrad_pdf_lang_quant",
            subjectArea = "Hindi, English & Quant",
            title = "Graduation Grammar, Paribhashik, DI, Quant & Reasoning",
            hindiTitle = "हिन्दी-अंग्रेज़ी व्याकरण, गणित (DI/ब्याज) एवं रीजनिंग",
            booklets = "CET Grad PDF Pattern",
            recurringPattern = "Advanced Paribhashik terms, Hindi Sandhi/Samas/Upsarg, English Idioms/Error-spotting, DI ratios, Percentage/Profit/CI & Analytical Reasoning.",
            masterTrickEn = "DI Ratio/Percent fast-math: always check % of denominator ('of WHICH base?'). Glossary: Quorum=गणपूर्ति, Gazette=राजपत्र, Addendum=परिशिष्ट/शुद्धिपत्र।",
            masterTrickHi = "पारिभाषिक: Notification=अधिसूचना, Gazette=राजपत्र, Quorum=गणपूर्ति, Amendment=संशोधन, Minutes=कार्यवृत्त।",
            expectedHighlights = listOf("Quorum, Gazette, Notification, Minutes", "Error spotting (Subject-Verb)", "DI % growth & Ratio", "Clock angle & Seating"),
            keyFacts = listOf(
                "Administrative terms: Notification (अधिसूचना), Circular (परिपत्र), Memorandum (ज्ञापन), Quorum (गणपूर्ति), Resolution (संकल्प), Amendment (संशोधन).",
                "Subject-Verb: 'Neither of / Either of / Each of' takes a SINGULAR verb; 'A number of' takes PLURAL, 'The number of' takes SINGULAR."
            ),
            questions = listOf(
                Cet12QaItem(1, "Representative PYQ", "Official Hindi term for 'Gazette' and 'Quorum'?", listOf("राजपत्र और गणपूर्ति", "सूचना और बैठक", "परिपत्र और कार्यवृत्त", "आदेश और निविदा"), 0, "High-frequency Rajasthan RSSB administrative pair.", "Gazette=राजपत्र, Quorum=गणपूर्ति."),
                Cet12QaItem(2, "Representative PYQ", "Official Hindi term for 'Minutes of Meeting'?", listOf("कार्यसूची", "कार्यवृत्त", "अधिसूचना", "अनुस्मारक"), 1, "Agenda = कार्यसूची (before); Minutes = कार्यवृत्त (after).", "Minutes = वृत्त (past record)."),
                Cet12QaItem(3, "Expected Next", "Spot error: 'The number of applicants (A) / have increased (B) / sharply this year (C) / No error (D).'", listOf("A", "B ('has increased')", "C", "D"), 1, "'The number of' is ALWAYS singular → has increased.", "'The number' = Singular."),
                Cet12QaItem(4, "Expected Next", "Convert to Indirect: She said to me, \"Do you like coffee?\"", listOf("She asked me if I liked coffee.", "She asked me do I like coffee.", "She told me if I like coffee.", "She asked me that I liked coffee."), 0, "Yes/No question uses 'if/whether' + statement order + past tense.", "No 'that' with 'if'!"),
                Cet12QaItem(5, "Representative PYQ", "'चन्द्रशेखर' शब्द में कौन-सा समास है?", listOf("द्विगु", "बहुव्रीहि", "द्वंद्व", "अव्ययीभाव"), 1, "अन्य अर्थ 'शिव' → बहुव्रीहि समास।", "तीसरा विशेष अर्थ = बहुव्रीहि।"),
                Cet12QaItem(6, "Expected Next", "'स्वागत' का सही संधि-विच्छेद है:", listOf("स्व + आगत", "सु + आगत", "स + आगत", "सू + गता"), 1, "उ + आ = वा (यण् स्वर संधि)।", "सु + आगत = स्वागत।"),
                Cet12QaItem(7, "Representative PYQ", "If sales rose from ₹40 Cr to ₹50 Cr in a DI bar chart, what is the % growth?", listOf("20%", "25%", "10%", "15%"), 1, "(50 − 40) / 40 × 100 = 10/40 × 100 = 25%.", "Divide by OLD base (40)."),
                Cet12QaItem(8, "Representative PYQ", "Find the angle between clock hands at 3:30.", listOf("60°", "75°", "90°", "105°"), 1, "|30(3) − 5.5(30)| = |90 − 165| = 75°.", "|30H − 5.5M|°."),
                Cet12QaItem(9, "Expected Next", "Sum of ₹10,000 doubles in 4 yrs at CI. Amount after 12 yrs?", listOf("₹40,000", "₹60,000", "₹80,000", "₹1,60,000"), 2, "12 = 3 × 4 yrs → 2³ = 8× → ₹80,000.", "Equal time = multiply by 2 each cycle."),
                Cet12QaItem(10, "Representative PYQ", "Which option is the Hindi synonym (पर्यायवाची) of 'कमल'?", listOf("जलद", "जलज", "नीरद", "वारिद"), 1, "'ज' = जन्म (कमल = जलज); 'द' = देने वाला (बादल = जलद/नीरद/वारिद)।", "ज=कमल, द=बादल, धि=समुद्र।")
            )
        )
    )

    val asExamFactTopics: List<ExamFactTopic> by lazy {
        clusters.map { it.toExamFactTopic() }
    }

    val asExpectedExamSet: ExpectedExamSet by lazy {
        val qs = clusters.flatMap { cluster ->
            cluster.questions.take(2).mapIndexed { idx, qa ->
                ExpectedQuestionItem(
                    number = 0,
                    topicTag = cluster.subjectArea,
                    priority = if (idx == 0) "VERY HIGH" else "HIGH",
                    question = "[CET Grad • ${qa.formatTag}] ${qa.question}",
                    options = qa.options,
                    correctIndex = qa.correctIndex,
                    explanation = "${qa.solution} • Trick: ${qa.shortTrick}"
                )
            }
        }.mapIndexed { i, item -> item.copy(number = i + 1) }

        ExpectedExamSet(
            id = "exp_rssb_cet_grad_pdf",
            examName = "RSSB CET Graduation Level (PDF Analysis Set)",
            category = "RSSB Rajasthan",
            targetCycle = "5-Option Series (A–E Rule)",
            positiveMarks = 2f,
            negativeMarks = 0.67f,
            trendSummary = "Graduation-depth expansion matching PDF analysis patterns: Statement I & II, Match List-I with List-II, Rajasthan Census/Minerals/Economic Review, National Movement, State Polity, Tech & Paribhashik Shabdavali.",
            highYieldTopics = clusters.map { it.subjectArea }.distinct(),
            questions = qs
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
            id = "rssb_cet_grad_pdf_archive",
            examName = "RSSB CET Graduation Level (PDF Pattern Mock)",
            year = "Grad • 5-Option (E)",
            scope = "State",
            subject = "All 9 Grad Sections (24 Mixed Qs)",
            positiveMarks = 2f,
            negativeMarks = 0.67f,
            questions = qs
        )
    }
}
