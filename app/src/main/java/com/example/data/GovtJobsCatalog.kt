package com.example.data

import com.example.data.model.GovtJobInfo

val GOVT_JOB_CATEGORIES = listOf(
    "All",
    "Civil Services",
    "SSC",
    "Banking",
    "Railways",
    "Defence",
    "Engineering & PSU",
    "Teaching",
    "Healthcare",
    "Police & Security",
    "Law & Judiciary",
    "Science & Space",
    "Insurance & Postal",
    "Agriculture",
    "State PSC",
    "Federal / Global"
)

object GovtJobsCatalog {
    val allJobs: List<GovtJobInfo> = listOf(
        GovtJobInfo(
            id = "upsc_cse",
            title = "Civil Services (IAS / IPS / IFS / IRS)",
            organization = "UPSC",
            category = "Civil Services",
            qualificationTags = listOf("Graduate", "Any Degree", "B.A.", "B.Sc.", "B.Com.", "B.Tech", "MBBS", "LLB", "Master's"),
            educationDetail = "Bachelor's degree in any discipline from a recognized university (final-year students eligible).",
            ageLimit = "21 – 32 years (General)",
            ageRelaxation = "OBC: +3 yrs (35) • SC/ST: +5 yrs (37) • PwBD: +10 yrs (42) • Attempt limits apply by category.",
            examPattern = listOf(
                "Stage 1 — Prelims: GS Paper I (200 marks, 2 hrs) + CSAT Paper II (200 marks, qualifying 33%).",
                "Stage 2 — Mains: 9 descriptive papers (2 qualifying languages + Essay + 4 GS + 2 Optional = 1750 marks).",
                "Stage 3 — Personality Test (Interview): 275 marks. Final merit out of 2025."
            ),
            markingScheme = "Prelims: +2 per correct (GS I), +2.5 (CSAT), −1/3 negative marking. Mains: Descriptive evaluation, no negative marking.",
            salaryRange = "₹56,100 – ₹2,50,000/month basic (starting in-hand ~₹90,000 – ₹1.15 Lakh)",
            payLevel = "Pay Level 10 (entry) to Level 18 (Cabinet Secretary)",
            perks = listOf(
                "Official residence / high-tier HRA & subsidized utilities",
                "Official vehicle with driver (role-dependent) & security",
                "CGHS full medical cover for self & dependents",
                "Pension/NPS, Leave Travel Concession (LTC), study leave abroad",
                "Unmatched administrative authority & job security"
            ),
            selectionNote = "National annual cycle; heavy focus on current affairs, ethics, essay writing & analytical depth."
        ),
        GovtJobInfo(
            id = "ssc_cgl",
            title = "SSC CGL (ASO, Inspector, Auditor, JSO)",
            organization = "Staff Selection Commission",
            category = "SSC",
            qualificationTags = listOf("Graduate", "Any Degree", "B.A.", "B.Sc.", "B.Com.", "BBA", "BCA", "B.Tech"),
            educationDetail = "Bachelor's degree in any discipline (specific roles like JSO/AAO require Stats/Economics/Commerce preference).",
            ageLimit = "18 – 30 / 32 years (post-wise)",
            ageRelaxation = "OBC: +3 yrs • SC/ST: +5 yrs • PwBD: +10 to +15 yrs • Ex-Servicemen: +3 yrs after service.",
            examPattern = listOf(
                "Tier I (Qualifying CBT): Reasoning, GK, Quant, English — 100 Qs, 200 marks, 60 mins.",
                "Tier II (Merit CBT): Math & Reasoning (60 Qs), English & GA (70 Qs), Computer (20 Qs) + Typing Test.",
                "Special papers for JSO (Statistics) and AAO (Finance & Economics) where applicable."
            ),
            markingScheme = "Tier I: +2 correct, −0.50 wrong. Tier II: +3 correct, −1.00 wrong (negative marking applies).",
            salaryRange = "₹25,500 – ₹1,51,100 basic (in-hand ~₹48,000 – ₹85,000/month)",
            payLevel = "Pay Level 4 to Level 8",
            perks = listOf(
                "Central govt HRA, DA & Transport Allowance",
                "CGHS medical benefits for family",
                "LTC, paid annual & medical leave, NPS contribution",
                "Predictable desk hours & metropolitan postings for most ministries"
            ),
            selectionNote = "High speed + accuracy game in Quant and English."
        ),
        GovtJobInfo(
            id = "ssc_chsl",
            title = "SSC CHSL (LDC, JSA, DEO)",
            organization = "Staff Selection Commission",
            category = "SSC",
            qualificationTags = listOf("12th", "12th Science", "12th Commerce", "12th Arts", "Diploma", "Graduate"),
            educationDetail = "12th Standard (Intermediate) pass from a recognized board (Science with Math for specific DEO posts).",
            ageLimit = "18 – 27 years",
            ageRelaxation = "OBC: +3 yrs • SC/ST: +5 yrs • PwBD: +10 yrs.",
            examPattern = listOf(
                "Tier I CBT (Qualifying): 100 Qs, 200 marks, 60 mins (English, Reasoning, Quant, GA).",
                "Tier II CBT (Merit): Reasoning + Math (60 Qs), English + GA (60 Qs), Computer (15 Qs) + Skill/Typing Test."
            ),
            markingScheme = "Tier I: +2, −0.50 negative. Tier II: +3, −1 negative.",
            salaryRange = "₹19,900 – ₹81,100 basic (in-hand ~₹33,000 – ₹52,000/month)",
            payLevel = "Pay Level 2 to Level 5",
            perks = listOf(
                "Central government allowances (DA, HRA, TA)",
                "Medical cover, paid holidays & departmental promotions to UDC/ASO",
                "Opportunity to prepare for CGL/UPSC alongside stable schedule"
            ),
            selectionNote = "Strong stepping stone right after 12th standard."
        ),
        GovtJobInfo(
            id = "ssc_mts",
            title = "SSC MTS & Havaldar",
            organization = "Staff Selection Commission",
            category = "SSC",
            qualificationTags = listOf("10th", "12th", "ITI"),
            educationDetail = "10th Standard (Matriculation) pass from a recognized board.",
            ageLimit = "18 – 25 / 27 years",
            ageRelaxation = "OBC: +3 yrs • SC/ST: +5 yrs • PwBD: +10 yrs.",
            examPattern = listOf(
                "Session 1 (Qualifying): Numerical Ability (20 Qs) + Reasoning (20 Qs), 45 mins.",
                "Session 2 (Merit): General Awareness (25 Qs) + English (25 Qs), 45 mins.",
                "PET/PST physical test only for Havaldar posts."
            ),
            markingScheme = "Session 1: +3, NO negative marking. Session 2: +3, −1 negative marking.",
            salaryRange = "₹18,000 – ₹56,900 basic (in-hand ~₹28,000 – ₹36,000/month)",
            payLevel = "Pay Level 1",
            perks = listOf("DA, HRA, TA, medical & pension benefits", "Safe permanent Central govt employment", "Internal promotion exams"),
            selectionNote = "Merit depends entirely on GK + English in Session 2."
        ),
        GovtJobInfo(
            id = "ibps_po",
            title = "Bank Probationary Officer (IBPS / SBI PO)",
            organization = "IBPS / State Bank of India",
            category = "Banking",
            qualificationTags = listOf("Graduate", "Any Degree", "B.Com.", "BBA", "B.Sc.", "B.A.", "B.Tech", "BCA"),
            educationDetail = "Graduation in any discipline from a recognized university.",
            ageLimit = "20 – 30 years (IBPS) • 21 – 30 years (SBI)",
            ageRelaxation = "OBC: +3 yrs • SC/ST: +5 yrs • PwBD: +10 yrs.",
            examPattern = listOf(
                "Prelims (1 hr): English (30), Quant (35), Reasoning (35) — 100 marks.",
                "Mains (3 hrs + 30 min descriptive): Reasoning/Computer, Banking GA, Data Analysis, English + Essay/Letter.",
                "Interview / Group Exercise (100 marks)."
            ),
            markingScheme = "+1 per question generally (varies by weight in Mains), −0.25 negative marking for MCQs.",
            salaryRange = "Starting basic ~₹48,480 (gross ~₹75,000 – ₹92,000/month; SBI higher)",
            payLevel = "Junior Management Grade Scale I (JMGS-I)",
            perks = listOf(
                "Leased accommodation / quarters allowance in metro cities",
                "100% medical cover (employee) & 75% (family)",
                "Newspaper, petrol, furniture & mobile reimbursement",
                "Low-interest home & vehicle staff loans + fast promotions to GM/CMD"
            ),
            selectionNote = "Fastest recruitment cycle (6–8 months end-to-end) with strong growth."
        ),
        GovtJobInfo(
            id = "rbi_grade_b",
            title = "RBI Grade B Officer",
            organization = "Reserve Bank of India",
            category = "Banking",
            qualificationTags = listOf("Graduate", "B.Com.", "B.Sc.", "B.Tech", "BBA", "Master's"),
            educationDetail = "Graduation with 60% marks (50% SC/ST/PwBD) or Post-Graduation with 55% (Economics/Finance for DEPR/DSIM).",
            ageLimit = "21 – 30 years (up to 32/34 for M.Phil/Ph.D.)",
            ageRelaxation = "OBC: +3 yrs • SC/ST: +5 yrs • PwBD: +10 yrs.",
            examPattern = listOf(
                "Phase I: GA (80), Reasoning (60), English (30), Quant (30) — 200 marks, 2 hrs.",
                "Phase II: Economic & Social Issues, English Writing, Finance & Management (100 marks each).",
                "Interview: 75 marks."
            ),
            markingScheme = "Objective sections: −0.25 (1/4th) negative marking. Descriptive typed on screen.",
            salaryRange = "Starting basic ₹55,200 (gross ~₹1,20,000 – ₹1,45,000/month)",
            payLevel = "Central Bank Grade B Officer",
            perks = listOf(
                "Metro flat/leased housing & full medical care",
                "Education allowance for children & annual book/briefcase grant",
                "Concessional housing/car loans & 5-day work week",
                "Top-tier economic policy prestige & research opportunities"
            ),
            selectionNote = "Premier central banking career with excellent work-life balance."
        ),
        GovtJobInfo(
            id = "ibps_clerk",
            title = "Bank Clerk / Customer Service (IBPS / SBI)",
            organization = "IBPS / SBI",
            category = "Banking",
            qualificationTags = listOf("Graduate", "Any Degree", "B.Com.", "B.A.", "B.Sc.", "BBA", "BCA"),
            educationDetail = "Bachelor's degree in any discipline + basic computer literacy & local state language proficiency.",
            ageLimit = "20 – 28 years",
            ageRelaxation = "OBC: +3 yrs • SC/ST: +5 yrs • PwBD: +10 yrs.",
            examPattern = listOf(
                "Prelims (1 hr): English (30), Numerical Ability (35), Reasoning (35) — 100 marks.",
                "Mains (2 hrs 40 min): General/Financial Awareness, English, Reasoning & Computer, Quant — 190 Qs, 200 marks.",
                "NO Interview — final selection purely on Mains score + language check."
            ),
            markingScheme = "−0.25 negative marking for each wrong objective answer.",
            salaryRange = "₹38,000 – ₹48,000/month gross (depending on city)",
            payLevel = "Clerical Cadre (Bipartite Settlement)",
            perks = listOf("Home-state postings", "Fixed desk hours", "Medical, festival & housing allowances", "Fast internal promotion to PO"),
            selectionNote = "Great entry point for graduates seeking stability near home."
        ),
        GovtJobInfo(
            id = "rrb_ntpc",
            title = "RRB NTPC (Station Master, Goods Guard, Clerk)",
            organization = "Railway Recruitment Boards",
            category = "Railways",
            qualificationTags = listOf("12th", "Graduate", "Any Degree", "B.A.", "B.Sc.", "B.Com.", "B.Tech", "Diploma"),
            educationDetail = "12th pass for Undergraduate posts (Clerk/Typist); Graduation in any stream for Station Master/Goods Guard.",
            ageLimit = "18 – 30 yrs (UG) • 18 – 33 yrs (Graduate)",
            ageRelaxation = "OBC: +3 yrs • SC/ST: +5 yrs • PwBD: +10 to +15 yrs.",
            examPattern = listOf(
                "CBT 1 (Qualifying): GA (40), Math (30), Reasoning (30) — 100 marks, 90 mins.",
                "CBT 2 (Merit): GA (50), Math (35), Reasoning (35) — 120 marks, 90 mins.",
                "CBAT (Aptitude for Station Master) or Typing Skill Test (Clerks)."
            ),
            markingScheme = "+1 per correct answer, −1/3 negative marking per wrong answer.",
            salaryRange = "₹19,900 – ₹35,400 basic (in-hand ~₹32,000 – ₹62,000/month with running/night allowances)",
            payLevel = "Pay Level 2 to Level 6",
            perks = listOf(
                "Free / heavily subsidized Railway Passes for family",
                "Railway Hospital comprehensive medical care",
                "Railway quarters & Night Duty / Running Allowances",
                "Educational assistance & strong job security"
            ),
            selectionNote = "Massive vacancies across India; strong emphasis on static GK & science."
        ),
        GovtJobInfo(
            id = "rrb_alp",
            title = "RRB ALP & Technician (Loco Pilot)",
            organization = "Indian Railways (RRB)",
            category = "Railways",
            qualificationTags = listOf("10th", "ITI", "Diploma", "B.Tech"),
            educationDetail = "10th + ITI OR 3-year Diploma in Mechanical/Electrical/Electronics/Automobile OR Engineering Degree.",
            ageLimit = "18 – 30 / 33 years",
            ageRelaxation = "OBC: +3 yrs • SC/ST: +5 yrs.",
            examPattern = listOf(
                "CBT 1 (Screening): 75 Qs, 60 mins (Math, Reasoning, Science, CA).",
                "CBT 2 Part A (Merit): 100 Qs, 90 mins + Part B (Relevant Trade, 75 Qs, qualifying 35%).",
                "CBAT Psycho Test (for ALP only)."
            ),
            markingScheme = "+1 correct, −1/3 negative marking in CBTs.",
            salaryRange = "Basic ₹19,900 (in-hand ₹42,000 – ₹75,000/month including running/mileage allowance)",
            payLevel = "Pay Level 2 (Technician/ALP)",
            perks = listOf("Mileage / running allowances boost pay sharply", "Free train passes & railway housing", "Full medical coverage"),
            selectionNote = "Top technical career path for ITI and Diploma students."
        ),
        GovtJobInfo(
            id = "rrb_group_d",
            title = "RRB Group D (Track Maintainer, Pointsman)",
            organization = "Indian Railways",
            category = "Railways",
            qualificationTags = listOf("10th", "ITI"),
            educationDetail = "10th pass (plus National Apprenticeship Certificate or ITI where notified).",
            ageLimit = "18 – 33 years",
            ageRelaxation = "OBC: +3 yrs • SC/ST: +5 yrs.",
            examPattern = listOf(
                "Single CBT (90 mins, 100 Qs): General Science (25), Math (25), Reasoning (30), GA & CA (20).",
                "Physical Efficiency Test (PET) + Document Verification."
            ),
            markingScheme = "+1 correct, −1/3 negative marking.",
            salaryRange = "Basic ₹18,000 (in-hand ₹28,000 – ₹36,000/month)",
            payLevel = "Pay Level 1",
            perks = listOf("Free railway passes, DA, HRA, medical benefits & risk/night allowances", "Internal GDCE promotion exams"),
            selectionNote = "Accessible entry exam focusing heavily on Class 9–10 NCERT Science."
        ),
        GovtJobInfo(
            id = "nda_cds",
            title = "Defence Officers (NDA & CDS)",
            organization = "UPSC (Army / Navy / Air Force)",
            category = "Defence",
            qualificationTags = listOf("12th", "12th Science", "Graduate", "B.Tech", "B.Sc.", "B.A.", "B.Com."),
            educationDetail = "NDA: 12th pass (PCM for Air Force/Navy). CDS: Graduation in any stream (B.Tech/Physics-Math for AFA/INA).",
            ageLimit = "NDA: 16.5 – 19.5 yrs • CDS: 19 – 25 yrs (academy-wise)",
            ageRelaxation = "Unmarried candidates only for entry; no standard caste relaxation for officer entry.",
            examPattern = listOf(
                "NDA Written: Math (300) + GAT (600) = 900 marks. SSB Interview: 900 marks.",
                "CDS Written: English, GK, Elementary Math (100 marks each; 200 total for OTA). SSB Interview: 5-day assessment."
            ),
            markingScheme = "Objective with −1/3 negative marking.",
            salaryRange = "Stipend during training; Lt. starting basic ₹56,100 (in-hand ₹90,000 – ₹1.10 Lakh + MSP ₹15,500)",
            payLevel = "Pay Level 10 (Commissioned Officer) up to Level 18",
            perks = listOf(
                "Military Service Pay (MSP), field & flying/submarine allowances",
                "Subsidized canteen (CSD), mess, club, golf & sports facilities",
                "Top military hospital care, accommodation & lifetime veteran pension",
                "Honor, leadership & global travel opportunities"
            ),
            selectionNote = "Evaluates Officer-Like Qualities (OLQs) alongside academics."
        ),
        GovtJobInfo(
            id = "afcat_capf",
            title = "CAPF Assistant Commandant / AFCAT",
            organization = "UPSC / Indian Air Force",
            category = "Defence",
            qualificationTags = listOf("Graduate", "Any Degree", "B.Tech", "B.Sc.", "B.A.", "B.Com."),
            educationDetail = "Graduation in any discipline (60% + PCM in 12th for AFCAT Flying/Technical).",
            ageLimit = "20 – 25 years (CAPF) • 20 – 24 / 26 years (AFCAT)",
            ageRelaxation = "CAPF: OBC +3 yrs, SC/ST +5 yrs.",
            examPattern = listOf(
                "CAPF: Paper I Objective (250 marks) + Paper II Essay/Comprehension (200 marks) + Physical & Interview (150).",
                "AFCAT: Online CBT (100 Qs, 300 marks, 2 hrs) + AFSB Interview."
            ),
            markingScheme = "CAPF Paper I: +2, −1/3 negative. AFCAT: +3, −1 negative.",
            salaryRange = "Basic ₹56,100 (in-hand ₹85,000 – ₹1.10 Lakh/month)",
            payLevel = "Pay Level 10 (Group A Gazetted Officer)",
            perks = listOf("Ration, uniform, hardship & flying allowances", "Medical, housing, LTC & prestigious Group A officer rank"),
            selectionNote = "Ideal for graduates passionate about national security."
        ),
        GovtJobInfo(
            id = "gate_psu",
            title = "GATE PSU Engineers (ONGC, NTPC, IOCL, BHEL)",
            organization = "PSUs via GATE",
            category = "Engineering & PSU",
            qualificationTags = listOf("B.Tech", "Master's"),
            educationDetail = "B.E. / B.Tech / Integrated M.Tech in relevant engineering branch (often 60–65% min).",
            ageLimit = "21 – 26 / 28 / 30 years (PSU-wise)",
            ageRelaxation = "OBC: +3 yrs • SC/ST: +5 yrs • PwBD: +10 yrs.",
            examPattern = listOf(
                "GATE Exam (3 hrs, 65 Qs, 100 marks): General Aptitude (15) + Engineering Math & Core Subject (85).",
                "Shortlisted candidates face Group Discussion + Personal Interview at respective PSUs."
            ),
            markingScheme = "MCQ: −1/3 (1-mark) & −2/3 (2-mark) negative. MSQ & NAT: NO negative marking.",
            salaryRange = "CTC ₹12 – ₹22 LPA (in-hand ₹78,000 – ₹1,20,000/month)",
            payLevel = "Executive / E1–E2 Grade (Maharatna/Navratna)",
            perks = listOf(
                "Performance-related pay (PRP) annual bonuses",
                "Township housing, full medical, car/fuel reimbursement",
                "Concessional loans & M.Tech sponsorship options"
            ),
            selectionNote = "Same GATE score also unlocks IIT/NIT M.Tech & Ph.D. admissions with stipend."
        ),
        GovtJobInfo(
            id = "ssc_je",
            title = "SSC JE (Junior Engineer — Civil, Mech, Electrical)",
            organization = "Staff Selection Commission",
            category = "Engineering & PSU",
            qualificationTags = listOf("Diploma", "B.Tech"),
            educationDetail = "3-year Diploma OR B.E./B.Tech in Civil, Electrical, or Mechanical Engineering.",
            ageLimit = "Up to 30 / 32 years (dept-wise)",
            ageRelaxation = "OBC: +3 yrs • SC/ST: +5 yrs • PwBD: +10 yrs.",
            examPattern = listOf(
                "Paper I CBT (2 hrs, 200 marks): Reasoning (50), GA (50), Core Engg (100).",
                "Paper II CBT (2 hrs, 300 marks): 100 Core Engineering MCQs (calculator allowed)."
            ),
            markingScheme = "Paper I: +1, −0.25 negative. Paper II: +3, −1 negative.",
            salaryRange = "Basic ₹35,400 – ₹1,12,400 (in-hand ~₹54,000 – ₹68,000/month)",
            payLevel = "Pay Level 6 (Group B Non-Gazetted)",
            perks = listOf("Central DA, HRA, CGHS medical, pension, paid leave & project allowances", "Prestigious postings in CPWD, MES, BRO & CWC"),
            selectionNote = "Best central government engineering exam directly open to Diploma holders."
        ),
        GovtJobInfo(
            id = "ese_ies",
            title = "UPSC Engineering Services (IES / ESE)",
            organization = "UPSC",
            category = "Engineering & PSU",
            qualificationTags = listOf("B.Tech", "Master's"),
            educationDetail = "Engineering degree in Civil, Mechanical, Electrical, or Electronics & Telecom.",
            ageLimit = "21 – 30 years",
            ageRelaxation = "OBC: +3 yrs • SC/ST: +5 yrs • PwBD: +10 yrs.",
            examPattern = listOf(
                "Prelims (500 marks): GS & Engg Aptitude (200) + Core Engg (300).",
                "Mains (600 marks): 2 conventional descriptive engineering papers.",
                "Personality Test / Interview (200 marks)."
            ),
            markingScheme = "Prelims: −1/3 negative marking. Mains: descriptive.",
            salaryRange = "Basic ₹56,100 (in-hand ₹90,000 – ₹1.15 Lakh/month)",
            payLevel = "Pay Level 10 (Group A Central Engineering Officer)",
            perks = listOf("Bungalow/HRA, CGHS, vehicle support, national infrastructure leadership & NPS/pension"),
            selectionNote = "Topmost technical Class-I officer career in central government."
        ),
        GovtJobInfo(
            id = "ctet_kvs",
            title = "Central Teacher (CTET / KVS / NVS TGT, PGT, PRT)",
            organization = "CBSE / Kendriya & Navodaya Vidyalaya",
            category = "Teaching",
            qualificationTags = listOf("12th", "Diploma", "B.Ed", "Graduate", "Master's"),
            educationDetail = "PRT: 12th + D.El.Ed + CTET I. TGT: Graduation + B.Ed + CTET II. PGT: Master's + B.Ed.",
            ageLimit = "PRT: up to 30 yrs • TGT: 35 yrs • PGT: 40 yrs",
            ageRelaxation = "Women: +10 yrs (KVS) • OBC: +3 yrs • SC/ST: +5 yrs.",
            examPattern = listOf(
                "CTET: 150 MCQs, 2.5 hrs (Child Pedagogy, Languages, Subject).",
                "KVS/NVS: 180 MCQs, 3 hrs + Demo Teaching (30) & Interview (30)."
            ),
            markingScheme = "CTET: +1, NO negative marking. KVS/NVS: check latest notification (historically no negative in CBT).",
            salaryRange = "PRT: ₹35,400 • TGT: ₹44,900 • PGT: ₹47,600 basic (in-hand ₹55,000 – ₹85,000/month)",
            payLevel = "Pay Level 6 to Level 8",
            perks = listOf("Summer & winter vacations", "School staff quarters, medical & LTC", "Meaningful work-life balance & student impact"),
            selectionNote = "Women candidates enjoy generous age relaxation in KVS."
        ),
        GovtJobInfo(
            id = "ugc_net",
            title = "UGC NET (Assistant Professor & JRF)",
            organization = "NTA / UGC",
            category = "Teaching",
            qualificationTags = listOf("Master's", "Ph.D."),
            educationDetail = "Master's degree with 55% marks (50% reserved categories) in relevant subject.",
            ageLimit = "JRF: max 30 yrs • Assistant Professor: No upper age limit",
            ageRelaxation = "OBC/SC/ST/PwBD/Women: +5 yrs for JRF.",
            examPattern = listOf(
                "Single 3-hr CBT (300 marks): Paper I General Teaching & Research Aptitude (50 Qs, 100 marks) + Paper II Subject (100 Qs, 200 marks)."
            ),
            markingScheme = "+2 per correct answer, NO negative marking.",
            salaryRange = "JRF Stipend: ₹37,000+/mo + HRA. Asst. Prof.: Basic ₹57,700 (gross ₹85,000 – ₹1.1 Lakh/mo)",
            payLevel = "Academic Pay Level 10",
            perks = listOf("Funded Ph.D. fellowship & research grants", "University housing, sabbatical leaves & academic autonomy"),
            selectionNote = "Held twice yearly; unlocks university lectureships & funded research."
        ),
        GovtJobInfo(
            id = "aiims_norcet",
            title = "AIIMS NORCET Nursing Officer & Medical Officer",
            organization = "AIIMS / ESIC / Central Hospitals",
            category = "Healthcare",
            qualificationTags = listOf("Diploma", "B.Pharm", "MBBS"),
            educationDetail = "Nursing Officer: B.Sc. Nursing OR GNM Diploma + 2 yrs experience. Medical Officer: MBBS + internship.",
            ageLimit = "18 – 30 / 35 years",
            ageRelaxation = "OBC: +3 yrs • SC/ST: +5 yrs • PwBD: +10 yrs.",
            examPattern = listOf(
                "NORCET Prelims: 100 MCQs, 90 mins (Nursing + GA/Aptitude).",
                "NORCET Mains: 100 scenario-based clinical MCQs, 90 mins."
            ),
            markingScheme = "+1 per correct answer, −1/3 negative marking.",
            salaryRange = "Basic ₹44,900 (in-hand ₹72,000 – ₹88,000/month) • MO: ₹56,100+ basic + NPA",
            payLevel = "Pay Level 7 (Nursing) • Level 10 (Medical Officer)",
            perks = listOf("Hospital quarters, free healthcare, Nursing/Uniform/NPA allowances & top clinical prestige"),
            selectionNote = "Conducted twice a year with large central hospital openings."
        ),
        GovtJobInfo(
            id = "judiciary_pcsj",
            title = "Judicial Services (Civil Judge / PCS-J / APP)",
            organization = "State High Courts / PSC",
            category = "Law & Judiciary",
            qualificationTags = listOf("LLB"),
            educationDetail = "LLB (3-year or 5-year integrated) from a Bar Council recognized university (some states require practice experience).",
            ageLimit = "21 / 22 – 35 years (varies by state)",
            ageRelaxation = "OBC/SC/ST: +3 to +5 yrs depending on state rules.",
            examPattern = listOf(
                "Prelims: Objective law & GK screening.",
                "Mains: Descriptive Civil Law, Criminal Law, Language & Judgment Writing.",
                "Viva-Voce / Interview."
            ),
            markingScheme = "Varies by state (many use −1/3 or −1/4 negative in Prelims; descriptive in Mains).",
            salaryRange = "Starting basic ₹77,840+ (Revised SNJPC; in-hand ₹1.10 – ₹1.40 Lakh/month)",
            payLevel = "Entry Judicial Cadre (Civil Judge Junior Division)",
            perks = listOf("Official bungalow, vehicle/fuel allowance, library grant, domestic help allowance & high constitutional respect"),
            selectionNote = "Ideal prestigious career immediately rewarding focused LLB graduates."
        ),
        GovtJobInfo(
            id = "ssc_cpo_police",
            title = "Police Sub-Inspector (SSC CPO / State SI)",
            organization = "SSC / State Police Boards",
            category = "Police & Security",
            qualificationTags = listOf("Graduate", "Any Degree", "B.A.", "B.Sc.", "B.Com.", "BBA", "B.Tech"),
            educationDetail = "Bachelor's degree in any discipline (valid LMV driving license often required for Delhi Police SI).",
            ageLimit = "20 – 25 years (SSC CPO) • 21 – 28 yrs (many State SI)",
            ageRelaxation = "OBC: +3 yrs • SC/ST: +5 yrs.",
            examPattern = listOf(
                "Paper I CBT: Reasoning, GK, Quant, English (200 Qs, 200 marks, 2 hrs).",
                "PET / PST Physical Endurance & Standard Test.",
                "Paper II CBT: English Language & Comprehension (200 marks, 2 hrs)."
            ),
            markingScheme = "−0.25 negative marking in Paper I & Paper II.",
            salaryRange = "Basic ₹35,400 (in-hand ₹56,000 – ₹68,000/month)",
            payLevel = "Pay Level 6 (Group B/C uniformed officer)",
            perks = listOf("Uniform, ration, risk & housing allowances", "Authority, community impact & fast promotion path to Inspector/DSP"),
            selectionNote = "Requires balanced fitness training alongside English & GA."
        ),
        GovtJobInfo(
            id = "isro_drdo",
            title = "Scientist / Engineer (ISRO, DRDO, BARC)",
            organization = "ISRO / DRDO / BARC",
            category = "Science & Space",
            qualificationTags = listOf("B.Tech", "B.Sc.", "Master's"),
            educationDetail = "B.E./B.Tech (65%+ / 6.84 CGPA) in CS/ECE/Mech/Civil/Aerospace OR M.Sc. in Physics/Chemistry/Math.",
            ageLimit = "28 – 30 years (General)",
            ageRelaxation = "OBC: +3 yrs • SC/ST: +5 yrs.",
            examPattern = listOf(
                "Written Test / GATE score shortlisting (80–100 core technical MCQs).",
                "In-depth Technical Interview focusing on fundamentals & projects."
            ),
            markingScheme = "ISRO: +1 correct, −1/3 negative marking. BARC: +3, −1 negative.",
            salaryRange = "Basic ₹56,100 (in-hand ₹95,000 – ₹1.18 Lakh/month)",
            payLevel = "Pay Level 10 (Scientist / Engineer 'SC')",
            perks = listOf("ISRO/DRDO campus housing, CHSS medical, annual PRIS bonuses, world-class R&D labs & space/defence missions"),
            selectionNote = "Dream career for deep engineering & physics enthusiasts."
        ),
        GovtJobInfo(
            id = "lic_aao",
            title = "LIC AAO / NIACL Administrative Officer",
            organization = "LIC / Public Sector Insurers",
            category = "Insurance & Postal",
            qualificationTags = listOf("Graduate", "Any Degree", "B.Com.", "BBA", "B.Sc.", "B.Tech", "Master's", "Professional Cert"),
            educationDetail = "Bachelor's degree in any discipline (CA/CS/Actuarial/IT/Law for Specialist posts).",
            ageLimit = "21 – 30 years",
            ageRelaxation = "OBC: +3 yrs • SC/ST: +5 yrs.",
            examPattern = listOf(
                "Prelims (1 hr): Reasoning (35), Quant (35), English (30 — qualifying).",
                "Mains (300 marks): Reasoning, GK, Data Analysis, Insurance Awareness + Descriptive English.",
                "Interview (60 marks)."
            ),
            markingScheme = "Historically NO negative marking in LIC AAO; verify exact insurer notification (NIACL uses −1/4).",
            salaryRange = "Starting basic ₹53,600 (gross ~₹92,000 – ₹1.10 Lakh/month)",
            payLevel = "Class I Administrative Officer",
            perks = listOf("5-day work week, leased housing, meal coupons, cashless mediclaim, LTC & excellent work-life balance"),
            selectionNote = "Often preferred over Bank PO due to lower customer-facing pressure."
        ),
        GovtJobInfo(
            id = "nabard_afo",
            title = "NABARD Grade A & IBPS AFO (Agriculture)",
            organization = "NABARD / Public Sector Banks",
            category = "Agriculture",
            qualificationTags = listOf("B.Sc. Agriculture", "Graduate", "Master's"),
            educationDetail = "NABARD Generalist: Graduation 60% in any stream. Specialist & IBPS AFO: Degree in Agriculture / Horticulture / Forestry / Vet Science.",
            ageLimit = "21 – 30 years (NABARD) • 20 – 30 yrs (AFO)",
            ageRelaxation = "OBC: +3 yrs • SC/ST: +5 yrs.",
            examPattern = listOf(
                "Prelims: 200 marks (includes ARD & ESI sections in NABARD).",
                "Mains: Objective + Descriptive English & Rural Development papers.",
                "Interview."
            ),
            markingScheme = "−0.25 negative marking in objective papers.",
            salaryRange = "NABARD Grade A gross ~₹1,00,000+/month • AFO ~₹65,000 – ₹75,000/month",
            payLevel = "Grade A Development Officer / Scale I",
            perks = listOf("Subsidized metro housing, medical, education grants, policy impact on rural growth & 5-day week"),
            selectionNote = "High-roi target for B.Sc. Agriculture and economics graduates."
        ),
        GovtJobInfo(
            id = "state_psc",
            title = "State PSC / PCS (SDM, DSP, BDO, Tehsildar)",
            organization = "State Public Service Commissions",
            category = "State PSC",
            qualificationTags = listOf("Graduate", "Any Degree", "B.A.", "B.Sc.", "B.Com.", "B.Tech", "MBBS", "LLB"),
            educationDetail = "Graduation in any discipline + knowledge of the state's official language/culture.",
            ageLimit = "21 – 35 / 40 years (varies widely by state)",
            ageRelaxation = "Generous state domicile relaxations for OBC/SC/ST/Women (often up to 43–45 yrs).",
            examPattern = listOf(
                "Prelims: State-specific GK + General Studies + Aptitude.",
                "Mains: Descriptive GS papers, Essay, State Language & optional (where applicable).",
                "Interview."
            ),
            markingScheme = "Varies by state (−1/3 negative common in UPPSC/RPSC/MPSC; some states have no negative).",
            salaryRange = "Basic ₹56,100 (starting in-hand ₹78,000 – ₹98,000/month)",
            payLevel = "Pay Level 10 (Group A/B State Civil Service)",
            perks = listOf("Lifetime posting inside home state", "Official residence, vehicle, security & district leadership"),
            selectionNote = "Combines very well with UPSC preparation."
        ),
        GovtJobInfo(
            id = "postal_gds",
            title = "India Post GDS / Postman / Mail Guard",
            organization = "Department of Posts",
            category = "Insurance & Postal",
            qualificationTags = listOf("10th", "12th"),
            educationDetail = "10th Standard pass with Math & English + local language + cycling/computer basics.",
            ageLimit = "18 – 40 years",
            ageRelaxation = "OBC: +3 yrs • SC/ST: +5 yrs • PwBD: +10 yrs.",
            examPattern = listOf(
                "GDS: Direct merit selection based on 10th board marks (no written exam).",
                "Postman / Mail Guard: Departmental exam or SSC-routed selection."
            ),
            markingScheme = "GDS uses automated Class 10 percentage merit list.",
            salaryRange = "GDS: ₹12,000 – ₹29,380 (TRCA + DA) • Postman: Basic ₹21,700 (in-hand ~₹34,000/mo)",
            payLevel = "GDS / Pay Level 3 (Postman)",
            perks = listOf("Home-village posting, minimal commute, promotion exams to Postal Assistant & Inspector"),
            selectionNote = "Zero-exam pathway into the postal system for 10th pass students."
        ),
        GovtJobInfo(
            id = "us_federal_cs",
            title = "Federal / Public Service Merit Jobs (USAJOBS, Civil Service)",
            organization = "US Federal / Global Civil Service",
            category = "Federal / Global",
            qualificationTags = listOf("12th", "Diploma", "Graduate", "B.Tech", "Master's", "Professional Cert", "LLB"),
            educationDetail = "GS-5/GS-7 entry: Bachelor's degree or 3 yrs experience. Technical/policy roles accept Master's, JD, or industry certs.",
            ageLimit = "18+ (no upper age cap for most civilian roles; 37 max for some law enforcement)",
            ageRelaxation = "Veterans' preference points (5 or 10 points) & special hiring paths for recent grads.",
            examPattern = listOf(
                "Structured Federal Resume screening + USA Hire Occupational Assessments (cognitive, situational judgment, writing).",
                "Panel behavioral interview (STAR method)."
            ),
            markingScheme = "Weighted competency & rating rubric (typically 70+ passing threshold, top 3 referred).",
            salaryRange = "$45,000 – $125,000+/year (GS-5 to GS-13 + locality pay)",
            payLevel = "GS Pay Scale (General Schedule)",
            perks = listOf("TSP retirement match (5%) + FERS pension", "13–26 paid vacation days + 11 federal holidays", "FEHB health insurance & student loan forgiveness eligibility (PSLF)"),
            selectionNote = "Tailor resumes strictly to KSAs (Knowledge, Skills & Abilities) in the job notice."
        )
    )

    fun matchesQualifications(job: GovtJobInfo, selectedQualifications: Set<String>): Boolean {
        if (selectedQualifications.isEmpty()) return true
        return selectedQualifications.any { selected ->
            val lower = selected.lowercase()
            job.qualificationTags.any { tag ->
                val t = tag.lowercase()
                lower.contains(t) ||
                    (t == "graduate" && isDegreeLevel(lower)) ||
                    (t == "any degree" && isDegreeLevel(lower)) ||
                    (t == "12th" && lower.contains("12th")) ||
                    (t == "10th" && lower.contains("10th")) ||
                    (t == "master's" && (lower.contains("master") || lower.contains("ph.d"))) ||
                    (t == "b.tech" && lower.contains("b.tech")) ||
                    (t == "b.sc. agriculture" && lower.contains("agriculture")) ||
                    (t == "professional cert" && lower.contains("professional cert"))
            }
        }
    }

    private fun isDegreeLevel(lower: String): Boolean =
        lower.contains("b.a.") ||
            lower.contains("b.sc") ||
            lower.contains("b.com") ||
            lower.contains("bba") ||
            lower.contains("bca") ||
            lower.contains("b.tech") ||
            lower.contains("llb") ||
            lower.contains("b.ed") ||
            lower.contains("b.pharm") ||
            lower.contains("mbbs") ||
            lower.contains("master") ||
            lower.contains("ph.d")
}
