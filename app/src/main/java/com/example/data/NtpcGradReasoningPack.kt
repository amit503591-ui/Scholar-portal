package com.example.data

object NtpcGradReasoningPack {
    val topics: List<NtpcPdfTopicPack> = listOf(
        NtpcPdfTopicPack(
            id = "ntpc_pdf_r1_circular",
            section = "Reasoning",
            title = "Circular Seating Arrangement",
            hindiTitle = "वृत्ताकार बैठक व्यवस्था",
            frequency = "Every Shift (1–2 Qs)",
            patternSummary = "7 people facing centre; asks who sits 2nd/3rd/4th to left or right of a given person.",
            masterTrickEn = "Facing centre: Left = Clockwise, Right = Anti-clockwise. Always place the person with maximum direct links first, then draw 7 evenly spaced slots.",
            masterTrickHi = "केंद्र की ओर मुख: बायाँ = घड़ी की दिशा, दायाँ = विपरीत दिशा। पहले सबसे अधिक संबंध वाले व्यक्ति को बैठाएँ।",
            keyFacts = listOf(
                "In a 7-person circle, opposite faces do NOT exist (odd count).",
                "3rd to left of X = 4th to right of X (since 3 + 4 = 7).",
                "Anchor negative clues ('does not sit next to') last to eliminate remaining slots."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "In a circle of 7 facing centre: A is 2nd right of B; C is 3rd left of A. Who is between B and C if clock order is A→C→B?", "Place B at 6 o'clock. A is 2nd anti-clockwise. C is 3rd clockwise from A, landing adjacent to B.", "Convert '3rd left' = +3 CW; '2nd right' = −2 CCW."),
                NtpcWorkedExample(2, "7 friends A–G face centre. P is immediate right of Q; R is 2nd left of P. If Q is at slot 1, where is R?", "P = slot 7 (right/CCW of 1). 2nd left (CW) from 7 → slot 2.", "Slot arithmetic mod 7: Right = −1, Left = +1."),
                NtpcWorkedExample(3, "If 7 people sit facing centre, what is '4th to the left' expressed from the right?", "Total 7 − 4 = 3rd to the right.", "k-th left = (N − k)-th right."),
                NtpcWorkedExample(4, "D is 3rd right of E; F is immediate left of E. How many people sit between D and F (shorter arc)?", "F(+1), E(0), D(−3 → +4). Shorter arc between +1 and +4 has 2 people (+2, +3).", "Use signed offsets mod 7, pick min(|d|, 7−|d|) − 1."),
                NtpcWorkedExample(5, "In circle facing centre, K is 2nd left of L; M is 2nd right of K. Where is M relative to L?", "L=0 → K=+2 → M=+2−2=0? Wait: M cannot be L! So '2nd right of K' must be non-conflicting unless facing differs — recheck seating clue.", "Offset sum checks clue consistency instantly."),
                NtpcWorkedExample(6, "7 people A–G: A is 3rd right of B, C is immediate right of A, D is 2nd left of B. Order CW from B(0)?", "B=0, D=2, A=4, C=3. Filled: B(0),_,D(2),C(3),A(4),_,_.", "Assign numbers 0–6 clockwise to avoid redrawing."),
                NtpcWorkedExample(7, "If X faces centre and moves 2 seats left then 5 seats right, where does X end up?", "+2 − 5 = −3 ≡ +4 (3rd right = 4th left).", "Sum all left (+) and right (−) steps mod 7."),
                NtpcWorkedExample(8, "In a 7-seat circle, how many distinct pairs sit immediately adjacent to each other?", "7 adjacent pairs (each seat has 2 neighbours, 7×2/2 = 7).", "For any N-cycle, adjacent pairs = N."),
                NtpcWorkedExample(9, "A, B, C, D, E, F, G face centre. G sits between A and E. B is 2nd right of E. If A is slot 0, G=1, E=2, where is B?", "Right (CCW) of E(2) by 2 → B is at slot 0 (conflicts A); so flip A–G–E to E(0), G(1), A(2) → B at 5!", "If a clash occurs, immediately mirror the 3-person block."),
                NtpcWorkedExample(10, "What is the angle between two adjacent people in a 7-person circular table?", "360° ÷ 7 ≈ 51.43°.", "Divide 360° by N."),
                NtpcWorkedExample(11, "P sits 3rd left of Q. R sits 2nd left of P. Where is R from Q?", "+3 + 2 = +5 left = 2nd right of Q.", "5 left in 7-seat circle = 2 right."),
                NtpcWorkedExample(12, "If 6 of 7 friends are seated and only slot 3 is empty, who occupies slot 3?", "The single unplaced person (fast elimination).", "Tick off names as placed; last name fills last gap."),
                NtpcWorkedExample(13, "M is NOT adjacent to N or O. In a 7-seat circle, if N is slot 0 and O is slot 2, which slots remain valid for M?", "Blocked: 6,0,1,2,3. Valid for M: slots 4 and 5 only.", "Cross out (pos−1, pos, pos+1) for each restriction."),
                NtpcWorkedExample(14, "Which direction is 'immediate left' for a person seated at the South (6 o'clock) position facing centre?", "West (towards 7–8 o'clock, clockwise).", "Facing North (at South seat) → left hand points West."),
                NtpcWorkedExample(15, "If all 7 people turn 180° to face OUTWARD, what happens to '2nd left of A'?", "It reverses to the person who was earlier '2nd right of A'.", "Outward flip swaps every Left ↔ Right clue.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_r2_floor",
            section = "Reasoning",
            title = "Floor / Box / Day Puzzles",
            hindiTitle = "मंज़िल, बॉक्स एवं सप्ताह पहेलियाँ",
            frequency = "Every Shift (1–2 Qs)",
            patternSummary = "6 floors (1–6) with math clues (product=15, sum=7), 7 stacked boxes, or 7 days Mon–Sun.",
            masterTrickEn = "Draw a vertical table numbered 6→1 (or Mon→Sun). Factor math clues first (e.g., product 15 → only {3,5}; product 12 → {2,6} or {3,4}).",
            masterTrickHi = "6 से 1 (या सोम–रवि) की सीधी तालिका बनाएँ। गणितीय संकेतों के गुणनखंड पहले निकालें (जैसे गुणनफल 15 → केवल 3 व 5)।",
            keyFacts = listOf(
                "Numbered floor bottom = 1, top = 6 unless stated otherwise.",
                "'Two floors between A and B' means |Floor(A) − Floor(B)| = 3.",
                "Odd floors in 1–6: {1, 3, 5}; Even floors: {2, 4, 6}; Prime floors: {2, 3, 5}."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "6 floors (1–6): Product of A's and B's floors is 15. Possible floors?", "Only factors in 1–6 giving 15 are (3, 5).", "Prime×Prime product pins exact pair immediately."),
                NtpcWorkedExample(2, "Sum of C's and D's floors is 7, and C is on an even floor above D. Find (C, D).", "Pairs summing to 7: (1,6),(2,5),(3,4). C>D & C even → (4,3) or (6,1).", "Filter sum pairs using parity + order."),
                NtpcWorkedExample(3, "7 boxes stacked: 3 boxes between X and Y; X is above Y; Z is immediately below Y. Lowest possible position of X?", "Z=1, Y=2 → X=2+4=6.", "3 between = index difference of 4."),
                NtpcWorkedExample(4, "7 exams Mon–Sun: Maths is 2 days after Physics; Chem is immediately before Maths. If Physics=Tue, Chem=?", "Maths=Thu → Chem=Wed.", "'2 days after' = +2 day index."),
                NtpcWorkedExample(5, "In floors 1–6, P lives on a prime-numbered even floor. Which floor?", "Only even prime number is 2.", "Always floor 2."),
                NtpcWorkedExample(6, "Only 2 people live above R in a 6-floor building. R's floor?", "6 − 2 = floor 4.", "Above k people → floor = N − k."),
                NtpcWorkedExample(7, "Product of floors of E & F is 6, both odd? Is it possible?", "No! Product of two odd numbers is always odd.", "Use odd/even parity to eliminate instantly."),
                NtpcWorkedExample(8, "7 days Mon–Sun: Exactly as many exams before Wed as after which day?", "2 before Wed (Mon, Tue) → 2 after Fri (Sat, Sun) → Fri.", "Mirror day index: idx ↔ (8 − idx)."),
                NtpcWorkedExample(9, "Box A is placed immediately above B; 2 boxes between B and C. If C is at bottom (1), A is at?", "B = 1+3 = 4 → A = 5.", "Bottom-up stack addition."),
                NtpcWorkedExample(10, "Sum of squares of floors of M and N is 13 (1–6). Find floors.", "2² + 3² = 4 + 9 = 13 → {2, 3}.", "List squares 1,4,9,16,25,36 first."),
                NtpcWorkedExample(11, "7 exams Mon–Sun: Bio is not on Mon/Sun, after Thu, and before Sun. Days possible?", "Fri or Sat.", "Write slot list 1–7 and cross forbidden ends."),
                NtpcWorkedExample(12, "Floor of K is double floor of L, both in 1–6. Possible (L,K)?", "(1,2), (2,4), (3,6).", "Test L = 1, 2, 3 until 2L > 6."),
                NtpcWorkedExample(13, "In a 7-box stack, Q is middle box. Which position?", "(7+1)/2 = 4th from top and 4th from bottom.", "Middle of odd N = (N+1)/2."),
                NtpcWorkedExample(14, "3 floors between P and Q, P on floor 6. Q's floor?", "6 − 4 = floor 2.", "k floors between ⇒ diff = k + 1."),
                NtpcWorkedExample(15, "Difference of two prime floors (1–6) is 3. Which pair?", "Primes: 2,3,5 → 5 − 2 = 3 → {2, 5}.", "Only 2+3=5 gives odd prime diff > 2.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_r3_alphanumeric",
            section = "Reasoning",
            title = "Alphanumeric & Symbol Series",
            hindiTitle = "अल्फ़ान्यूमेरिक एवं प्रतीक श्रृंखला",
            frequency = "Every Shift (2–3 Qs)",
            patternSummary = "Counting symbols/numbers immediately preceded or followed by specific types; dropping symbols/numbers to locate nth element.",
            masterTrickEn = "Underline ONLY the target centre type first, then check left (preceded) and right (followed). For 'nth from left after dropping symbols', simply skip symbols while counting!",
            masterTrickHi = "पहले केवल मध्य लक्ष्य तत्व खोजें, फिर बायाँ (पहले) और दायाँ (बाद) जांचें। प्रतीक हटाने पर गिनती में उन्हें छोड़ते जाएँ।",
            keyFacts = listOf(
                "'Immediately preceded by X' = X directly to the LEFT.",
                "'Immediately followed by Y' = Y directly to the RIGHT.",
                "nth from left after dropping symbols: count only letters & numbers left→right."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "In 'A 3 @ K 7 # M 2 % 9', how many symbols are immediately preceded by a digit and followed by a letter?", "@ (3@K) and # (7#M) → 2. (% has 2 before, 9 after).", "Template: [Digit][Symbol][Letter]."),
                NtpcWorkedExample(2, "Drop all symbols from 'R # 4 * P 2 @ 8 & T'. 3rd element from left?", "Remaining: R 4 P 2 8 T → 3rd is P.", "Never rewrite — just skip symbols while pointing."),
                NtpcWorkedExample(3, "In '4 B @ 6 C # 8 D %', count numbers preceded by a letter and followed by a symbol.", "6 (B? no, @ before 6). None! (4 is start, 6 preceded by @, 8 by #).", "Check STRICT adjacency only."),
                NtpcWorkedExample(4, "Which element is 4th to the left of the 9th element from the left?", "9 − 4 = 5th from left.", "Same direction (L & L) → Subtract."),
                NtpcWorkedExample(5, "Which element is 3rd to the right of the 6th element from the left?", "6 + 3 = 9th from left.", "Opposite directions (L & R) → Add."),
                NtpcWorkedExample(6, "Which element is 2nd to the right of the 5th element from the right?", "5 − 2 = 3rd from right.", "Same direction (R & R) → Subtract."),
                NtpcWorkedExample(7, "In 'K 2 @ 5 L 8 & 1 # P', sum of all single digits immediately followed by a symbol?", "2 (followed by @) and 1 (followed by #) → 2 + 1 = 3.", "Filter [Digit][Symbol], then sum."),
                NtpcWorkedExample(8, "Drop all vowels from 'A E 3 B I 5 C O 7 D'. 4th from right?", "Remaining: 3 B 5 C 7 D → 4th from right is 5.", "Count backwards skipping A,E,I,O,U."),
                NtpcWorkedExample(9, "In '@ # 2 4 A B $ 6 C', how many letters are immediately preceded by a symbol?", "C ($? no, 6 before C). None!", "Scan only [Symbol][Letter] pairs."),
                NtpcWorkedExample(10, "In '7 P 3 Q 9 R 2 S 5', count odd digits followed by a consonant.", "7(P), 3(Q), 9(R), 5(end) → 3.", "Last element can never be 'followed by' anything."),
                NtpcWorkedExample(11, "After reversing the first half of a 10-element series, position of 2nd element from left?", "Original 1–5 becomes 5–1 → 2nd is originally 4th.", "For reversed half of size k: pos p ↔ k+1−p."),
                NtpcWorkedExample(12, "In 'A 1 B 2 C 3 D 4', count consonants between two digits.", "B (1_2), C (2_3), D (3_4) → 3.", "Look for [Digit][Consonant][Digit]."),
                NtpcWorkedExample(13, "How many symbols are NOT followed by a digit in '# 5 @ A % 3 & B'?", "@ (A) and & (B) → 2.", "Check negation carefully: NOT followed."),
                NtpcWorkedExample(14, "Find the 2nd vowel from right in 'A 2 E 4 I 6 O 8 U'.", "U (1st), O (2nd) → O.", "Scan right→left for A,E,I,O,U only."),
                NtpcWorkedExample(15, "Drop all digits from '1 @ 2 # A 3 B % 4 C'. Middle element?", "Remaining: @ # A B % C (6 items — no single middle; middle pair A, B).", "Count remaining length first.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_r4_analogy",
            section = "Reasoning",
            title = "Letter-Cluster Analogy & Odd-One-Out",
            hindiTitle = "अक्षर-समूह सादृश्य एवं विजातीय",
            frequency = "Every Shift (3–4 Qs)",
            patternSummary = "Positional shifts (# : IGC :: TRN : %), mixed letter-number series (VPG 7, ZTK 11...), and odd-one-out gaps.",
            masterTrickEn = "Write EJOTY (5,10,15,20,25) values above letters immediately. Opposite pairs always sum to 27 (A↔Z, B↔Y, C↔X...).",
            masterTrickHi = "अक्षरों के ऊपर EJOTY (5,10,15,20,25) मान लिखें। विपरीत अक्षरों का योग सदैव 27 होता है।",
            keyFacts = listOf(
                "Wrap-around alphabet: Z+1 = A (26+1 ≡ 1), A−1 = Z.",
                "Common gaps: +2/+3/+4 constant, prime steps (+2,+3,+5,+7), or opposite-letter swap.",
                "Odd-one-out tests 3 clusters sharing exact gap deltas vs 1 intruder."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "ACE : BDF :: GIK : ?", "Each letter +1 → HJL.", "Check letter-to-letter shift first."),
                NtpcWorkedExample(2, "Odd one out: BDF, HJL, NPR, TVY", "BDF(+2,+2), HJL(+2,+2), NPR(+2,+2), TVY(+2,+3) → TVY.", "Write gap tuple next to each cluster."),
                NtpcWorkedExample(3, "AZ : BY :: CX : ?", "Opposite pairs: D(4)+W(23)=27 → DW.", "Recognize sum-27 pairs instantly."),
                NtpcWorkedExample(4, "Next term: B2, E5, H8, K11, ?", "Letters +3 (K→N), numbers = letter rank (14) → N14.", "Number often equals letter position or sum."),
                NtpcWorkedExample(5, "VPG 7, ZTK 11, ?, HBS 19 — missing?", "Letters +4 each: Z+4=D, T+4=X, K+4=O; num +4 = 15 → DXO 15.", "Track each column independently."),
                NtpcWorkedExample(6, "CAT : 24 :: DOG : ?", "3+1+20=24; 4+15+7=26.", "Sum letter positions first."),
                NtpcWorkedExample(7, "Odd one out: E5, J10, O15, U20", "U is 21, not 20 → U20.", "Verify EJOTY exactness."),
                NtpcWorkedExample(8, "MAN : NBO :: PEN : ?", "Each +1 → QFO.", "Parallel shift check."),
                NtpcWorkedExample(9, "Reverse shift: ZXV : YWU :: QOM : ?", "Each −1 → PNL.", "Check small −1/−2 deltas."),
                NtpcWorkedExample(10, "KMO : MQS :: BDF : ?", "K+2=M, M+4=Q, O+4? Wait: +2,+4,+4 → B+2=D, D+4=H, F+4=J → DHJ.", "Apply exact delta tuple per position."),
                NtpcWorkedExample(11, "Sum check: A-C-E = 9. B-D-F = ?", "1+3+5=9; 2+4+6=12.", "Shifting 3 letters +1 adds +3 to sum."),
                NtpcWorkedExample(12, "Odd one out: AEIO, UYEA, BFJN, OAEI", "BFJN has no vowels → BFJN.", "Check vowel/consonant property if gaps differ."),
                NtpcWorkedExample(13, "IGC : TRN :: ? : % (if IGC→+11 shift?)", "I(9)+11=T(20), G(7)+11=R(18), C(3)+11=N(14) — constant +11 shift!", "Always check constant +k offset when pairs look far."),
                NtpcWorkedExample(14, "Series: AB, DE, GH, JK, ?", "Skip 1 letter between pairs (+3 start) → MN.", "Look at starting-letter jump."),
                NtpcWorkedExample(15, "If A=26, B=25... then DOG = ?", "27×3 − (4+15+7) = 81 − 26 = 55.", "Reverse rank sum = 27×n − normal sum.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_r5_bodmas",
            section = "Reasoning",
            title = "Mathematical Operators & BODMAS",
            hindiTitle = "गणितीय संक्रियाएँ एवं BODMAS",
            frequency = "Every Shift (1–2 Qs)",
            patternSummary = "Interchanging signs (+↔−, ×↔÷) or letter-coded operators (A=+, B=×) to evaluate or balance equations.",
            masterTrickEn = "Test ONLY sign swaps where the ÷ sign gives an exact integer (no messy fractions)! Apply strict B-O-D-M-A-S.",
            masterTrickHi = "केवल वही विकल्प पहले जांचें जहाँ '÷' से पूरा-पूरा भाग (पूर्णांक) आए। हमेशा B-O-D-M-A-S क्रम रखें।",
            keyFacts = listOf(
                "BODMAS: Brackets → Orders → Division/Multiplication (L→R) → Addition/Subtraction (L→R).",
                "In 'which swap makes equation correct', locate ÷ first to eliminate 2 options in 3 seconds."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "If + means ×, × means −, − means ÷, ÷ means +: 12 − 3 + 4 ÷ 2 × 5 = ?", "12 ÷ 3 × 4 + 2 − 5 = 4 × 4 + 2 − 5 = 13.", "Rewrite full expression with real signs first."),
                NtpcWorkedExample(2, "If A=+, B=−, C=×, D=÷: 24 D 6 C 3 A 5 B 2 = ?", "24÷6×3+5−2 = 4×3+5−2 = 15.", "Evaluate ÷ then × left→right."),
                NtpcWorkedExample(3, "Swap which signs in 8 + 4 ÷ 2 − 3 × 1 = 11?", "Swap + and ×? 8×4÷2−3+1 = 16−3+1=14. Swap ÷ and −? 8+4−2÷3(no). Swap + and −? 8−4÷2+3×1 = 8−2+3=9. Swap × and ÷? 8+4×2−3÷1 = 8+8−3=13. Keep integer checks fast!", "Eliminate any option making non-integer division."),
                NtpcWorkedExample(4, "Evaluate: 18 ÷ 3 × 2 + 5 − 4", "6 × 2 + 5 − 4 = 12 + 1 = 13.", "Never do 3×2 before 18÷3!"),
                NtpcWorkedExample(5, "If + and ÷ swap in 16 + 4 × 3 − 2 = 10?", "16 ÷ 4 × 3 − 2 = 12 − 2 = 10 ✓.", "Direct integer check confirms instantly."),
                NtpcWorkedExample(6, "If # = ×, @ = ÷, find (20 @ 4) # (12 @ 3).", "5 × 4 = 20.", "Solve brackets first."),
                NtpcWorkedExample(7, "Make 6 _ 3 _ 2 = 10 using +, −, ×, ÷ once.", "6 + 2×2? Using given: 6 × 2 − 2 = 10 (or check options: 6 ÷ 3 = 2).", "Estimate target magnitude (+/− small, × big)."),
                NtpcWorkedExample(8, "Swap 2 and 6? Check 6 ÷ 2 + 4 = 7 vs 2 ÷ 6 + 4.", "6 ÷ 2 + 4 = 7 is integer; 2÷6 is fractional → skip.", "Number-swap questions also hinge on divisibility."),
                NtpcWorkedExample(9, "Evaluate: 40 − [12 + {6 × (4 − 2)}]", "40 − [12 + 12] = 40 − 24 = 16.", "Innermost bracket first: () → {} → []."),
                NtpcWorkedExample(10, "If P=÷, Q=×, R=+, S=−: 36 P 6 Q 2 R 4 S 3", "6 × 2 + 4 − 3 = 13.", "Map letters cleanly before solving."),
                NtpcWorkedExample(11, "Which swap balances 15 + 5 × 2 − 10 = 10?", "Swap + & ÷: 15÷5=3×2=6−10=−4. Swap × & −: 15+5−2×10=0. Target 10 check: 15 − 5 = 10 → check +,− swap: 15−5×2+10 = 15 ✓.", "Check magnitude delta to narrow swaps."),
                NtpcWorkedExample(12, "Evaluate: 5 + 5 × 5 ÷ 5 − 5", "5 + (25 ÷ 5) − 5 = 5 + 5 − 5 = 5.", "× and ÷ cancel out cleanly."),
                NtpcWorkedExample(13, "If 'a * b' means a² − b, find 5 * 7.", "25 − 7 = 18.", "Substitute carefully keeping order."),
                NtpcWorkedExample(14, "Evaluate: 100 ÷ 10 ÷ 2", "(100 ÷ 10) ÷ 2 = 10 ÷ 2 = 5 (NOT 20!).", "Chained divisions run strictly LEFT → RIGHT."),
                NtpcWorkedExample(15, "If 'a @ b' = (a+b)/2, find (8 @ 12) @ 6.", "(10) @ 6 = 8.", "Evaluate nested operator inside-out.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_r6_blood",
            section = "Reasoning",
            title = "Coded Blood Relations",
            hindiTitle = "कूटबद्ध रक्त संबंध",
            frequency = "Every Shift (1 Q)",
            patternSummary = "Deciphering relationship chains like 'E + R @ D % N # B' to find how first person relates to last.",
            masterTrickEn = "Use standard symbols: Male = [+], Female = [−], Couple = [=], Generation gap = vertical arrow ↓. Solve from the RIGHT end when checking 'How is E related to B?'",
            masterTrickHi = "पुरुष [+], महिला [−], पति-पत्नी [=], पीढ़ी अंतर = ऊपर/नीचे तीर। प्रश्न में अंतिम व्यक्ति से उल्टे क्रम में रिश्ता जोड़ें।",
            keyFacts = listOf(
                "Never assume gender from a person's name alone!",
                "Watch 'of' phrasing: 'A is mother of B' vs 'A's mother is B' flips direction."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "A+B=father, A−B=sister, A×B=brother. Find P+Q×R−S: P to S?", "P(+) is father of Q(+), who is brother of R(−), sister of S → P is Father of S.", "Trace generation level: +1, 0, 0."),
                NtpcWorkedExample(2, "If X @ Y means X is wife of Y, X # Y means X is son of Y: M @ N # O → M to O?", "N is son of O; M is wife of N → Daughter-in-law.", "Son's wife = Daughter-in-law."),
                NtpcWorkedExample(3, "Pointing to a boy, Neha said: 'He is the only son of my father's only daughter.'", "Neha's father's only daughter = Neha → boy is Neha's Son.", "Substitute 'my father's only daughter' = speaker (if female)."),
                NtpcWorkedExample(4, "E+R (mother), R@D (father), D%N (sister): E to N?", "E(−) mother of R(+) father of D(−) sister of N → Grandmother (Paternal).", "Total gen gap = +1 +1 +0 = +2."),
                NtpcWorkedExample(5, "A\$B = B is father of A (REVERSE coding!). P\$Q\$R means?", "R is father of Q, who is father of P → R is Paternal Grandfather.", "Always circle if legend defines RIGHT-to-LEFT relation!"),
                NtpcWorkedExample(6, "Is 'A is uncle of B' deterministic without knowing if A is maternal or paternal?", "Check options: if both exist, verify whether bridge parent is male/female.", "Track parent's gender tag carefully."),
                NtpcWorkedExample(7, "P is brother of Q; Q is mother of R; R is sister of S. P to S?", "Mother's brother = Maternal Uncle.", "Gen +1, maternal side."),
                NtpcWorkedExample(8, "A is married to B; C is A's father; D is B's mother. C to D?", "Children's parents are Co-parents-in-law (Samdhi).", "Draw couple A=B in middle."),
                NtpcWorkedExample(9, "If 'A & B' = A is daughter of B, which means 'M is granddaughter of K'?", "M & P & K (M daughter of P, P daughter/son of K).", "2 downward gen steps, M female."),
                NtpcWorkedExample(10, "A+B (wife), B−C (brother), C×D (father): A to D?", "B is uncle of D; A is B's wife → Aunt (Paternal).", "Uncle's wife = Aunt."),
                NtpcWorkedExample(11, "How is my mother's sister's husband related to me?", "Maternal Uncle (Mausa).", "Replace chain stepwise from 'I'."),
                NtpcWorkedExample(12, "In A×B=sister, A÷B=son: find P÷Q×R.", "P is son of Q, who is sister of R → Nephew.", "Sister's son = Nephew."),
                NtpcWorkedExample(13, "No sibling clue: 'A is father of B, B is father of C' — can A be mother?", "No, gender explicitly fixed as male (+).", "Count explicit +/− only."),
                NtpcWorkedExample(14, "Which generation gap represents 'First Cousin'?", "0 (same generation, different parents who are siblings).", "Gen gap 0 = siblings/cousins/spouse."),
                NtpcWorkedExample(15, "If A+B means A is brother of B, B+C, C+D: how is A related to D?", "A(+) is brother of D (even if D's gender unknown!).", "You only need gender of the FIRST person asked.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_r7_syllogism",
            section = "Reasoning",
            title = "Syllogisms & Data Sufficiency",
            hindiTitle = "न्याय निगमन एवं डेटा पर्याप्तता",
            frequency = "Every Shift (1–2 Qs)",
            patternSummary = "3-statement syllogisms (All/Some/No) and 2-statement Data Sufficiency ranking height/marks/weight among 5 people.",
            masterTrickEn = "Draw minimum-overlap Venn circles. For Data Sufficiency, NEVER calculate the exact answer — just check if I alone, II alone, or I+II together give ONE unique value!",
            masterTrickHi = "न्यूनतम ओवरलैप वाला वेन आरेख बनाएँ। डेटा पर्याप्तता में पूरा उत्तर न निकालें — केवल देखें कि क्या एक अद्वितीय उत्तर संभव है!",
            keyFacts = listOf(
                "'All A are B' ⇒ 'Some B are A' ALWAYS holds; 'All B are A' does NOT.",
                "'Either I or II' requires: both individually uncertain + same terms + complementary pair (Some + No / Some + Some not).",
                "In 5-person ranking DS, both upper & lower bounds must lock the exact rank."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "All A are B. All B are C. Conclusion: All A are C?", "True (A ⊂ B ⊂ C).", "Subset transitivity holds."),
                NtpcWorkedExample(2, "Some pens are books. No book is bag. Conclusion: Some pens are not bags?", "True (the pens inside books cannot be bags).", "Some + No ⇒ Some not."),
                NtpcWorkedExample(3, "All cats are dogs. Some dogs are rats. Conclusion: Some cats are rats?", "False (no direct overlap forced).", "Two unconnected circles = uncertain."),
                NtpcWorkedExample(4, "Some A are B. Concl I: Some A are C. Concl II: No A is C. (No C info).", "Either I or II follows!", "Complementary pair (Some + No) on same terms."),
                NtpcWorkedExample(5, "No X is Y. All Y are Z. Concl: Some Z are not X?", "True (the Z part inside Y can never be X).", "Read from inside Y outward."),
                NtpcWorkedExample(6, "DS: Who is tallest among A,B,C,D,E? (I) A>B>C. (II) D<E<C.", "Combine: A>B>C>E>D → A is tallest! Both needed.", "Check if order chain connects all 5."),
                NtpcWorkedExample(7, "DS: What is Rohit's rank from top? (I) 12th from bottom. (II) Total 40 students.", "40 − 12 + 1 = 29th. Both needed.", "Rank needs BOTH total & opposite rank."),
                NtpcWorkedExample(8, "All M are N. All N are O. Concl: Some O are M?", "True (M sits inside O).", "If All A are B, Some B are A holds."),
                NtpcWorkedExample(9, "Some keys are locks. Some locks are doors. Concl: Some keys are doors?", "False (uncertain).", "Some + Some yields NO definite conclusion!"),
                NtpcWorkedExample(10, "DS: Is x > 5? (I) x² = 36. (II) x < 0.", "From I alone: x = +6 or −6 (ambiguous). With II: x = −6 → NOT >5 (definite NO!). Both needed.", "Definite 'No' still counts as SUFFICIENT!"),
                NtpcWorkedExample(11, "Only a few A are B means?", "BOTH 'Some A are B' AND 'Some A are NOT B' hold.", "Crucial modern RRB syllogism rule!"),
                NtpcWorkedExample(12, "No tea is coffee. No coffee is milk. Concl: No tea is milk?", "False (No + No gives no definite relation).", "Two negative statements yield nothing definite."),
                NtpcWorkedExample(13, "DS: What is A's weight? (I) A+B=100 kg. (II) A−B=20 kg.", "Add I+II: 2A=120 → A=60 kg. Both needed.", "2 linear independent equations = unique solution."),
                NtpcWorkedExample(14, "All roses are flowers. Some flowers are red. Possibility: All roses are red?", "True (possibility holds if no contradiction!).", "Anything not forbidden is a valid Possibility."),
                NtpcWorkedExample(15, "DS: Who is shortest of 5 friends? (I) A is taller than 4 friends. (II) B is shorter than 3 friends.", "I fixes tallest; II puts B at 4th (1 below B). Still unknown who is 5th → Data Insufficient!", "Check exact slot index for all 5.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_r8_direction",
            section = "Reasoning",
            title = "Direction & Distance",
            hindiTitle = "दिशा एवं दूरी",
            frequency = "Every Shift (1 Q)",
            patternSummary = "Multi-turn 90° driving paths from Point A to P, asking shortest distance and direction back to Point A.",
            masterTrickEn = "Track (Δx, Δy) coordinates: North (+y), South (−y), East (+x), West (−x). Shortest distance = √(Δx² + Δy²). Notice 'direction of A FROM P' reverses the vector!",
            masterTrickHi = "(x, y) निर्देशांक रखें: उत्तर +y, दक्षिण −y, पूर्व +x, पश्चिम −x। न्यूनतम दूरी = √(x²+y²)। 'P से A की दिशा' पूछने पर चिह्न उल्टें।",
            keyFacts = listOf(
                "Pythagorean triples: (3,4,5), (5,12,13), (6,8,10), (8,15,17), (7,24,25), (9,40,41).",
                "Morning shadow falls West; Evening shadow falls East."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "Walk 3 km North, then 4 km East. Shortest distance from start?", "√(3²+4²) = 5 km North-East.", "Instant 3-4-5 triple."),
                NtpcWorkedExample(2, "Walk 5 km East, 12 km South. Distance & direction BACK to start?", "13 km North-West (reverse of South-East!).", "Reverse both signs for 'back to start'."),
                NtpcWorkedExample(3, "Start facing North. Turn Right 90°, Right 90°, Left 90°. Now facing?", "R + R + L = 1 net Right from North → East.", "Cancel each L with R before turning."),
                NtpcWorkedExample(4, "8 km West, 6 km North, 8 km East. Where from start?", "x=0, y=+6 → 6 km North.", "Opposite axes cancel directly."),
                NtpcWorkedExample(5, "A drives 15 m North, 8 m East. Shortest distance?", "√(15²+8²) = 17 m.", "8-15-17 triple."),
                NtpcWorkedExample(6, "At 7 AM sunrise, Ravi's shadow falls directly to his LEFT. Which direction is he facing?", "Shadow is West. West is to left → facing North!", "Morning: Facing N → shadow L; Facing S → shadow R."),
                NtpcWorkedExample(7, "Walk 7 m South, 24 m West. Shortest distance?", "√(49+576) = √625 = 25 m.", "7-24-25 triple."),
                NtpcWorkedExample(8, "If North becomes East (90° CW), what does South-West become?", "Rotate SW by 90° CW → North-West.", "Rotate entire compass uniformly."),
                NtpcWorkedExample(9, "10 km North, 2 km West, 10 km South, 7 km East. Net shift?", "Δx = +5, Δy = 0 → 5 km East.", "Keep running (x, y) sums."),
                NtpcWorkedExample(10, "3 turns left from East = ?", "3 Left = 1 Right → South.", "3L ≡ 1R; 3R ≡ 1L; 2L/2R ≡ opposite."),
                NtpcWorkedExample(11, "Point A is 4 km North of B; C is 3 km East of B. Direction of A from C?", "Δ(A−C) = (−3, +4) → North-West.", "Subtract target − reference!"),
                NtpcWorkedExample(12, "At 5 PM sunset, Priya faces South. Where is her shadow?", "Sun West → shadow East → to her LEFT.", "Evening sun is West, shadow is East."),
                NtpcWorkedExample(13, "Drive 12 km N, 5 km E, 2 km S, 19 km E? No, 12−2=10, 5+19=24 → dist?", "√(10²+24²) = √676 = 26 km.", "Double of 5-12-13 triple!"),
                NtpcWorkedExample(14, "Turn 135° clockwise from North.", "90° (E) + 45° → South-East.", "Each 45° = 1 compass sector."),
                NtpcWorkedExample(15, "A walks 6 m South, 8 m West, 6 m North. Shortest back to start?", "8 m East.", "Vertical legs cancelled out.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_r9_digits",
            section = "Reasoning",
            title = "Digit Manipulation & 3-Digit Numbers",
            hindiTitle = "अंक रूपांतरण एवं 3-अंकीय संख्याएँ",
            frequency = "Every Shift (2 Qs)",
            patternSummary = "Adding/subtracting 1 or 2 to even/odd digits of a 7-digit number, or operating on digits of highest/lowest among five 3-digit numbers.",
            masterTrickEn = "Write modified digits directly beneath original digits — never do it in your head. For 'highest/lowest' 3-digit questions, ONLY inspect the hundreds digit first!",
            masterTrickHi = "बदले हुए अंक मूल अंकों के ठीक नीचे लिखें। सबसे बड़ी/छोटी 3-अंकीय संख्या के लिए केवल सैकड़े का अंक पहले देखें।",
            keyFacts = listOf(
                "Note: 0 is treated as an EVEN digit in RRB NTPC.",
                "Ascending/descending sort of digits inside a 7-digit number: tally counts of 0..9."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "Add 1 to odd digits & subtract 2 from even digits in 5472839. New number?", "5→6, 4→2, 7→8, 2→0, 8→6, 3→4, 9→10 (or mod rule stated). Follow exact prompt rule.", "Check whether digit wraps or increments."),
                NtpcWorkedExample(2, "In 8246153, subtract 1 from odd, add 2 to even. How many digits appear more than once?", "Odd(−1): 1→0,5→4,3→2. Even(+2): 8→10(or drop),2→4,4→6,6→8. Check duplicates.", "Count frequency array [0..9]."),
                NtpcWorkedExample(3, "Five numbers: 482, 739, 561, 294, 815. Sum of 1st digit of highest & 3rd digit of lowest?", "Highest=815 (1st=8); Lowest=294 (3rd=4) → 8+4 = 12.", "Only scan 1st digits to pick max/min."),
                NtpcWorkedExample(4, "If 1st & 3rd digits of 482, 739, 561, 294, 815 are swapped, which becomes highest?", "Last digits become new 1st: 2, 9, 1, 4, 5 → 739 (937) wins!", "Only inspect the original UNITS digits!"),
                NtpcWorkedExample(5, "In 6394172, arrange digits ascending. Which stays in the SAME position?", "Orig: 6 3 9 4 1 7 2; Asc: 1 2 3 4 6 7 9 → 4 and 7 stay (2 digits).", "Align columns cleanly."),
                NtpcWorkedExample(6, "Subtract 1 from middle digit of each: 482, 739, 561. How many become divisible by 3?", "472(sum13), 729(sum18 ✓), 551(sum11) → 1.", "Test digit sum mod 3."),
                NtpcWorkedExample(7, "In 9482756, sum of all digits at EVEN positions from left?", "2nd(4)+4th(2)+6th(5) = 11.", "Mark positions 1..7 above digits."),
                NtpcWorkedExample(8, "Sort digits of 5831942 descending. Difference between 2nd left & 2nd right?", "9 8 5 4 3 2 1 → 8 − 2 = 6.", "Sort descending carefully."),
                NtpcWorkedExample(9, "In 324, 516, 789, 245: product of digits of the 2nd lowest number?", "2nd lowest = 324 → 3×2×4 = 24.", "Compare hundreds digits: 2, 3, 5, 7."),
                NtpcWorkedExample(10, "Add 2 to every odd digit of 437258. Sum of new odd digits?", "Odd: 3→5, 7→9, 5→7 → 5+9+7 = 21.", "Adding 2 keeps odd digits odd!"),
                NtpcWorkedExample(11, "How many pairs of digits in 52841 have same count of digits between them as in 0–9?", "Check |dᵢ−dⱼ| = |i−j|: 5 & 2 (diff 3, gap 1 no), 5 & 4 (diff 1, gap 3 no), 2 & 4 (diff 2, gap 2 yes → 2,8,4!).", "Scan right AND left!"),
                NtpcWorkedExample(12, "If 2 is subtracted from the largest digit & 1 added to smallest in 583912?", "9→7, 1→2.", "Find min/max digit first."),
                NtpcWorkedExample(13, "In 418, 629, 375, 504: which number has highest sum of digits?", "418(13), 629(17), 375(15), 504(9) → 629.", "Sum quickly left to right."),
                NtpcWorkedExample(14, "Reverse the digits of 739, 561, 294. Lowest resulting number?", "937, 165, 492 → 165 (from 561).", "Smallest original units digit wins."),
                NtpcWorkedExample(15, "In 8042519, count even digits immediately followed by an odd digit (0 is even).", "2→5, 8→0(no), 0→4(no), 4→2(no) → 1 pair (25).", "Remember 0 is EVEN!")
            )
        )
    )
}
