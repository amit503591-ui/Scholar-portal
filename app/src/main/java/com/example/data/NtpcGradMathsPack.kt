package com.example.data

object NtpcGradMathsPack {
    val topics: List<NtpcPdfTopicPack> = listOf(
        NtpcPdfTopicPack(
            id = "ntpc_pdf_m1_discount",
            section = "Mathematics",
            title = "Successive Discount & Markup",
            hindiTitle = "क्रमिक छूट, अंकित मूल्य एवं बेईमान दुकानदार",
            frequency = "Every Shift (2 Qs)",
            patternSummary = "Marking goods X% above CP and giving discount(s), single vs successive discounts, and false-weight profit %.",
            masterTrickEn = "Net % = M − D − (M×D)/100. Successive discount of a%, b% = a + b − (ab/100). False weight Gain% = [(True − False) / False] × 100.",
            masterTrickHi = "शुद्ध लाभ% = M − D − (M×D)/100। क्रमिक छूट = a + b − (ab/100)। कम तौल लाभ% = [(सही − गलत) / गलत] × 100।",
            keyFacts = listOf(
                "Single equivalent of 2 discounts a% and b% is always LESS than a + b.",
                "MP/CP = (100 + Profit%) / (100 − Discount%).",
                "If a shopkeeper sells at claimed loss x% AND uses false weight, multiply both ratio factors: (SP/CP) = ((100−x)/100) × (True/False)."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "Goods marked 40% above CP and sold at 20% discount. Find profit %.", "Net = 40 − 20 − (40×20)/100 = 20 − 8 = 12% profit.", "M − D − MD/100 gives profit in 2 seconds."),
                NtpcWorkedExample(2, "Find single equivalent discount for 20% and 10% successive discounts.", "20 + 10 − (20×10)/100 = 30 − 2 = 28%.", "Always subtract ab/100 from a + b."),
                NtpcWorkedExample(3, "Single equivalent of 10%, 20%, and 25% discounts?", "Remaining factor = 0.9 × 0.8 × 0.75 = 0.54 → Discount = 46%.", "Multiply remaining fractions: (9/10)(4/5)(3/4) = 27/50."),
                NtpcWorkedExample(4, "A shopkeeper uses 800 g instead of 1 kg and claims to sell at CP. Profit %?", "Gain% = [(1000 − 800) / 800] × 100 = 200/800 × 100 = 25%.", "Denominator is ALWAYS the FALSE weight used."),
                NtpcWorkedExample(5, "A trader marks up 50%, offers 20% discount, AND weighs 900 g for 1 kg. Net profit %?", "Ratio = 1.5 × 0.8 × (1000/900) = 1.2 × 10/9 = 4/3 → 33.33% profit.", "Chain ratio factors instead of computing ₹ values."),
                NtpcWorkedExample(6, "Claimed loss 10% but uses 750 g for 1 kg. Actual profit or loss %?", "Ratio = 0.9 × (1000/750) = 0.9 × 4/3 = 1.2 → 20% profit.", "Even claimed loss turns into profit when ratio > 1."),
                NtpcWorkedExample(7, "After 15% discount, a trader still earns 19% profit. Goods were marked how much % above CP?", "MP/CP = 119 / 85 = 7/5 = 1.4 → 40% above CP.", "MP/CP = (100+P)/(100−D) skips assuming CP=100."),
                NtpcWorkedExample(8, "Which is better for a buyer: single 30% discount or successive 20% & 12%?", "20 + 12 − 2.4 = 29.6% < 30%. So single 30% is better.", "Bigger single value wins when sums are close."),
                NtpcWorkedExample(9, "An item with MP ₹2,000 is sold for ₹1,440 after two equal discounts. Find each discount %.", "1440/2000 = 0.72? If ₹1,280 → 0.64 → √0.64 = 0.8 → 20%. For 1440/2000 = 18/25 = 0.72 → 1 − √0.72 ≈ 15.15%.", "For 2 equal discounts: d = 1 − √(SP/MP)."),
                NtpcWorkedExample(10, "CP = ₹400, marked up 25%, sold at 10% discount. Find SP.", "MP = 400 × 1.25 = 500; SP = 500 × 0.9 = ₹450.", "1.25 × 0.9 = 1.125 → 400 × 1.125 = 450."),
                NtpcWorkedExample(11, "Buy 3 Get 1 Free — what is the effective discount %?", "Free items / Total items = 1 / (3+1) = 1/4 = 25%.", "Discount% = Free / (Bought + Free) × 100."),
                NtpcWorkedExample(12, "Buy 4 Get 2 Free + 10% extra cash discount. Effective discount %?", "Remaining = (4/6) × 0.9 = 0.6 → 40% total discount.", "Multiply paid fraction by (1 − cash discount)."),
                NtpcWorkedExample(13, "Difference between a single 35% discount and successive 20% & 15% on ₹4,000?", "Difference = ab/100 % = (20×15)/100 = 3% of 4000 = ₹120.", "When a+b equals single D, gap = (ab/100)% of MP."),
                NtpcWorkedExample(14, "Trader sells at CP using 960 g instead of 1 kg. Profit %?", "(40 / 960) × 100 = 100/24 = 4.17% (4⅙%).", "Error / (1000 − Error) × 100."),
                NtpcWorkedExample(15, "Marked 25% above CP; what max discount % gives no profit no loss?", "Discount = 25 / 125 × 100 = 20%.", "Break-even discount on markup x% = x/(100+x) × 100.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_m2_cisi",
            section = "Mathematics",
            title = "CI & SI (Difference & Equal Amount)",
            hindiTitle = "चक्रवृद्धि एवं साधारण ब्याज (अंतर व समान राशि)",
            frequency = "Every Shift (1–2 Qs)",
            patternSummary = "Finding Principal from 2-year CI−SI difference, or splitting a sum between two sons at 10% CI for t and t+1 years.",
            masterTrickEn = "2-yr CI−SI = P(R/100)². 3-yr CI−SI = P(R/100)²(3 + R/100). Equal-amount split at r% for t & t+k yrs → ratio (1+r/100)ᵏ : 1.",
            masterTrickHi = "2 वर्ष का CI−SI = P(R/100)²। समान राशि विभाजन (t व t+k वर्ष) → अनुपात = (1+r/100)ᵏ : 1 (कम समय वाले को अधिक हिस्सा)।",
            keyFacts = listOf(
                "At 10% CI, ratio for 1-year age gap is 11 : 10 (younger gets smaller share, older gets larger share).",
                "Rule of 72 gives approximate doubling years at CI: 72 / R.",
                "CI half-yearly: Rate = R/2, Time = 2T. Quarterly: Rate = R/4, Time = 4T."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "CI − SI for 2 years at 10% p.a. is ₹85. Find Principal P.", "85 = P(10/100)² = P/100 → P = ₹8,500.", "At 10%, P = 100 × (CI−SI)."),
                NtpcWorkedExample(2, "CI − SI for 2 years at 5% p.a. is ₹15. Find P.", "15 = P × (1/20)² = P/400 → P = ₹6,000.", "Memorize: 5% = 1/20 → square = 1/400."),
                NtpcWorkedExample(3, "P = ₹12,500, CI−SI for 2 years is ₹45. Find rate R.", "45/12500 = 9/2500 = (3/50)² → R = 3/50 × 100 = 6%.", "R% = 100 × √(Diff / P)."),
                NtpcWorkedExample(4, "Divide ₹21,000 between two sons aged 14 & 15 at 10% CI so both get equal amounts at age 18.", "Time gap = 1 yr → share ratio = 11 : 10. Shares = ₹11,000 (15 yr) & ₹10,000 (14 yr).", "Older son gets 11 parts, younger gets 10 parts."),
                NtpcWorkedExample(5, "Divide ₹25,220 between A & B for 2 yrs and 4 yrs at 5% CI for equal amounts. Find A's share.", "Gap = 2 yrs, 5%=1/20 → (21/20)² = 441:400. Total=841 parts. 25220? Wait 25230/841=30 → A(shorter time)=441×30=₹13,230.", "Shorter-time share takes (1+r/100)^gap numerator."),
                NtpcWorkedExample(6, "3-year CI − SI on ₹10,000 at 10% p.a.?", "Diff = 10000 × (1/100) × (3 + 0.1) = 100 × 3.1 = ₹310.", "At 10%, 3-yr diff = 3.1% of P."),
                NtpcWorkedExample(7, "A sum doubles in 5 years at CI. In how many years will it become 8 times?", "8 = 2³ → 3 × 5 = 15 years.", "Power k multiplies the time by k."),
                NtpcWorkedExample(8, "A sum triples in 4 years at SI. In how many years will it become 7 times?", "(3−1)=2 in 4 yrs → 1 in 2 yrs. For 7 times: (7−1)=6 → 12 yrs.", "SI uses (n−1) proportional to time."),
                NtpcWorkedExample(9, "Effective CI rate for 2 years at 12% p.a.?", "12 + 12 + (12×12)/100 = 24 + 1.44 = 25.44%.", "Use 2r + r²/100 for 2-year CI%."),
                NtpcWorkedExample(10, "Find CI on ₹8,000 at 10% p.a. for 1.5 years compounded half-yearly.", "Half-yearly: r = 5%, n = 3. Factor = (21/20)³ = 9261/8000 → CI = 9261 − 8000 = ₹1,261.", "Check denominator match: 20³ = 8000!"),
                NtpcWorkedExample(11, "SI on ₹5,000 for 2 years is ₹800. What is CI on same sum & rate for 2 years?", "1-yr SI = 400. R = 400/5000 = 8%. Extra CI = 8% of 400 = 32 → CI = ₹832.", "2-yr CI = 2-yr SI + r% of 1-yr SI."),
                NtpcWorkedExample(12, "If 2nd-year CI is ₹220 and 1st-year CI is ₹200, find rate R.", "R = (220 − 200)/200 × 100 = 10%.", "Ratio of consecutive year CIs = 1 + R/100."),
                NtpcWorkedExample(13, "At 20% CI for 2 years, CI − SI = ₹160. Find P.", "160 = P × (1/5)² = P/25 → P = ₹4,000.", "20% = 1/5 → multiply diff by 25."),
                NtpcWorkedExample(14, "SI on ₹X for 3 yrs at 8% equals SI on ₹Y for 4 yrs at 9%. Find X : Y.", "24X = 36Y → X : Y = 3 : 2.", "Inverse ratio of (R×T)."),
                NtpcWorkedExample(15, "CI − SI for 2 yrs at 4% is ₹8. Find Principal.", "8 = P × (1/25)² = P/625 → P = ₹5,000.", "4% = 1/25 → multiply diff by 625.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_m3_stats",
            section = "Mathematics",
            title = "Statistics (Empirical Formula & Grouped Data)",
            hindiTitle = "सांख्यिकी (बहुलक, माध्यिका एवं माध्य)",
            frequency = "Every Shift (1–2 Qs)",
            patternSummary = "Empirical formula Mode = 3·Median − 2·Mean (~40% shifts), weighted group averages, and grouped class Mode/Median.",
            masterTrickEn = "Mode = 3·Median − 2·Mean (memory: M-3M-2M). Median splits sorted data in half. Grouped Mode = l + [(f₁−f₀)/(2f₁−f₀−f₂)] × h.",
            masterTrickHi = "बहुलक = 3 × माध्यिका − 2 × माध्य (~40% शिफ्ट में पूछा जाता है)। हमेशा डेटा को पहले आरोही क्रम में सजाएँ।",
            keyFacts = listOf(
                "Empirical formula holds for moderately skewed distributions (~40% of RRB NTPC shifts!).",
                "Weighted Mean = (n₁x₁ + n₂x₂) / (n₁ + n₂).",
                "Variance σ² = Σ(x − μ)² / n; Standard Deviation σ = √Variance; Range = Max − Min."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "Mean = 24, Median = 26. Find Mode.", "Mode = 3(26) − 2(24) = 78 − 48 = 30.", "Instant plug-in: 3·Med − 2·Mean."),
                NtpcWorkedExample(2, "Mode = 35, Mean = 29. Find Median.", "3·Med = Mode + 2·Mean = 35 + 58 = 93 → Med = 31.", "Median = (Mode + 2·Mean) / 3."),
                NtpcWorkedExample(3, "Mode = 18, Median = 20. Find Mean.", "2·Mean = 3(20) − 18 = 42 → Mean = 21.", "Mean = (3·Med − Mode) / 2."),
                NtpcWorkedExample(4, "Find Median of: 14, 7, 22, 9, 18, 11, 15.", "Sorted: 7, 9, 11, 14, 15, 18, 22 → 4th value = 14.", "For odd N, pick (N+1)/2-th sorted term."),
                NtpcWorkedExample(5, "Find Median of: 10, 4, 8, 16, 12, 6.", "Sorted: 4, 6, 8, 10, 12, 16 → avg of 3rd & 4th = (8+10)/2 = 9.", "For even N, average the two middle values."),
                NtpcWorkedExample(6, "Class A (20 students) avg = 65; Class B (30 students) avg = 75. Combined avg?", "(20×65 + 30×75)/50 = (1300+2250)/50 = 71.", "Weighted shift: 65 + (3/5)(10) = 71."),
                NtpcWorkedExample(7, "8 friends' avg bill is ₹450. 9th friend spends ₹80 more than the new avg. Total bill?", "Let new avg = A. 8×450 + (A+80) = 9A → 8A = 3680 → A = 460 → Total = ₹4,140.", "Extra ₹80 splits across 8 others (+₹10 each)!"),
                NtpcWorkedExample(8, "Mean of 5 observations is 12. If each is multiplied by 3 and increased by 5, new mean?", "12 × 3 + 5 = 41.", "Mean shifts AND scales identically to data."),
                NtpcWorkedExample(9, "If Standard Deviation of data is 4, and every value increases by 10, new SD?", "Still 4! Adding a constant never changes SD or variance.", "SD ignores addition/subtraction; only scales with ×/÷."),
                NtpcWorkedExample(10, "If Variance = 49, what is Coefficient of Variation when Mean = 20?", "SD = √49 = 7. CV = (7/20) × 100 = 35%.", "CV% = (SD / Mean) × 100."),
                NtpcWorkedExample(11, "Grouped Mode: modal class 20–30, f₀ = 8, f₁ = 14, f₂ = 10, h = 10.", "Mode = 20 + [(14−8)/(28−8−10)] × 10 = 20 + (6/10)×10 = 26.", "Numerator = f₁−f₀; Denom = (f₁−f₀)+(f₁−f₂)."),
                NtpcWorkedExample(12, "Find Range of: −5, 12, 3, 27, 0, 19.", "Range = Max − Min = 27 − (−5) = 32.", "Watch out for negative minimum values."),
                NtpcWorkedExample(13, "In a set of 10 numbers, one value 30 is misread as 80, giving mean 45. True mean?", "Correction = −50/10 = −5 → True mean = 40.", "Divide error by N directly."),
                NtpcWorkedExample(14, "Find Mode of: 4, 7, 4, 9, 7, 4, 2, 9.", "4 appears 3 times (highest) → Mode = 4.", "Simple frequency tally."),
                NtpcWorkedExample(15, "If Mean − Mode = 15, find Mean − Median.", "Mean − Mode = 3(Mean − Median) → 15/3 = 5.", "Always remember: (Mean−Mode) = 3(Mean−Median).")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_m4_ratio",
            section = "Mathematics",
            title = "Ratio & Proportion (Mean/Third/Fourth)",
            hindiTitle = "अनुपात एवं समानुपात (मध्यानुपाती, तृतीयानुपाती, चतुर्थानुपाती)",
            frequency = "Every Shift (1–2 Qs)",
            patternSummary = "Mean proportional (√ab), third proportional (b²/a), fourth proportional (bc/a), and adding x to 4 numbers.",
            masterTrickEn = "Mean = √(ab). Third = b²/a. Fourth = bc/a. Adding x to (a,b,c,d): x = (bc − ad) / [(a+d) − (b+c)].",
            masterTrickHi = "मध्यानुपाती = √(ab), तृतीयानुपाती = b²/a, चतुर्थानुपाती = bc/a। x जोड़ने का शॉर्टकट: x = (bc−ad)/((a+d)−(b+c))।",
            keyFacts = listOf(
                "Cross-ratio shortcut solves 'what must be added/subtracted to make proportional' in 5 seconds.",
                "If A:B = 2:3 and B:C = 4:5, chain as A:B:C = 8:12:15.",
                "Duplicate ratio of a:b = a²:b²; Sub-duplicate = √a:√b; Triplicate = a³:b³."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "Find mean proportional between 16 and 25.", "√(16 × 25) = 4 × 5 = 20.", "Square-root factors separately before multiplying."),
                NtpcWorkedExample(2, "Find mean proportional between 0.09 and 0.64.", "√0.09 × √0.64 = 0.3 × 0.8 = 0.24.", "Count total decimals and halve them."),
                NtpcWorkedExample(3, "Find third proportional to 12 and 18.", "b²/a = 18² / 12 = 324 / 12 = 27.", "Write 18 × (18/12) = 18 × 1.5 = 27."),
                NtpcWorkedExample(4, "Find fourth proportional to 6, 8, and 15.", "bc/a = (8 × 15) / 6 = 120 / 6 = 20.", "Cancel common factors with 'a' first."),
                NtpcWorkedExample(5, "What number x must be added to 10, 18, 22, 38 so they are in proportion?", "x = (18×22 − 10×38) / [(10+38)−(18+22)] = (396−380)/(48−40) = 16/8 = 2.", "Check: 12/20 = 24/40 = 3/5!"),
                NtpcWorkedExample(6, "What number subtracted from 14, 17, 34, 42 makes them proportional?", "x = (14×42 − 17×34) / [(14+42)−(17+34)] = (588−578)/(56−51) = 10/5 = 2.", "Same formula; take absolute value for subtraction."),
                NtpcWorkedExample(7, "Ratio of third proportional to (8, 12) and mean proportional of (4, 9)?", "Third = 144/8 = 18; Mean = √36 = 6 → Ratio = 18:6 = 3:1.", "Compute each separately and reduce."),
                NtpcWorkedExample(8, "If A:B = 3:4 and B:C = 5:6, find A:B:C.", "Multiply: 15 : 20 : 24.", "Reverse-N pattern: 3×5, 4×5, 4×6."),
                NtpcWorkedExample(9, "Divide ₹1,200 in the ratio 1/2 : 1/3 : 1/4.", "LCM=12 → ratio 6:4:3 (sum 13). Or for ₹1,300 → ₹600, ₹400, ₹300.", "Multiply fractional ratios by LCM of denominators."),
                NtpcWorkedExample(10, "A sum splits between A, B, C as 2:3:5. If C gets ₹600 more than A, find total.", "5−2 = 3 parts = 600 → 1 part = 200 → Total 10 parts = ₹2,000.", "Map difference directly to parts."),
                NtpcWorkedExample(11, "Find x if 0.75 : x :: 5 : 8.", "5x = 0.75 × 8 = 6 → x = 1.2.", "Product of extremes = Product of means."),
                NtpcWorkedExample(12, "In a mixture of 60 L (milk:water = 2:1), how much water makes ratio 1:2?", "Milk=40, Water=20. Need 1:2 → Water must be 80 → add 60 L.", "Keep unchanged quantity (milk) constant."),
                NtpcWorkedExample(13, "Incomes of A & B are 5:4, expenses 3:2, each saves ₹2,000. Find A's income.", "Gap = 5−3 = 2 and 4−2 = 2 → 2 parts = 2000 → 1 part = 1000 → A = ₹5,000.", "Equal part gaps mean instant unit value."),
                NtpcWorkedExample(14, "Find mean proportional between (3 + √2) and (12 − √32).", "12 − 4√2 = 4(3 − √2). Product = 4(9−2) = 28 → √28 = 2√7.", "Factor out constants to reveal (a+b)(a−b)."),
                NtpcWorkedExample(15, "If 2A = 3B = 4C, find A : B : C.", "LCM(2,3,4)=12 → A=6, B=4, C=3 → 6:4:3.", "Divide LCM by each coefficient.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_m5_pipes",
            section = "Mathematics",
            title = "Pipes, Cisterns & Time-Work",
            hindiTitle = "नल, टंकी एवं समय-कार्य",
            frequency = "Every Shift (2 Qs)",
            patternSummary = "Fill + empty pipes, alternate-day work cycles, and (A+B+C) efficiency / remaining work.",
            masterTrickEn = "LCM Method: Total Work = LCM of all times. Efficiency = Work / Time. Emptying pipe has NEGATIVE efficiency.",
            masterTrickHi = "LCM विधि: कुल कार्य = सभी समय का ल.स.। क्षमता = कुल कार्य / समय। खाली करने वाले नल की क्षमता ऋणात्मक (−) लें।",
            keyFacts = listOf(
                "Alternate-day rule: Count full 2-day/3-day cycles up to (Total − Max single-day work) so you never overshoot!",
                "M₁ × D₁ × H₁ / W₁ = M₂ × D₂ × H₂ / W₂ (Chain Rule).",
                "Efficiency is inversely proportional to time taken."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "Pipe A fills in 12 hrs, B fills in 15 hrs, C empties in 20 hrs. Time together?", "LCM=60. Eff: A=+5, B=+4, C=−3 → Net=+6/hr → 60/6 = 10 hrs.", "Sign-tag every pipe immediately."),
                NtpcWorkedExample(2, "A works in 10 days, B in 15 days. Working alternately starting with A, total days?", "LCM=30. A=3, B=2 → 2-day cycle = 5 units. 6 cycles = 30 → 12 days.", "Exact multiple of cycle sum = zero remainder."),
                NtpcWorkedExample(3, "A takes 12 days, B takes 18 days. Alternately starting with A, total days?", "LCM=36. A=3, B=2 → 2-day=5. 7 cycles (14 days)=35. Left=1 → A takes 1/3 day → 14⅓ days.", "Stop cycle before hitting 36; finish with starter."),
                NtpcWorkedExample(4, "A+B in 12 days, B+C in 15 days, C+A in 20 days. Time for A+B+C together?", "LCM=60. 2(A+B+C) = 5+4+3 = 12 → (A+B+C)=6 → 60/6 = 10 days.", "Always halve the summed pair efficiencies."),
                NtpcWorkedExample(5, "In Ex 4, how long does A alone take?", "(A+B+C)−(B+C) = 6−4 = 2/day → 60/2 = 30 days.", "Subtract the pair missing A."),
                NtpcWorkedExample(6, "A is twice as efficient as B. Together they finish in 14 days. A alone?", "Eff A=2, B=1 → Total work = 3×14 = 42 → A = 42/2 = 21 days.", "Total work = (Sum of eff) × Combined days."),
                NtpcWorkedExample(7, "A pipe fills a tank in 8 hrs, but due to a leak it takes 12 hrs. Leak empties full tank in?", "LCM=24. Pipe=+3, Pipe+Leak=+2 → Leak=−1 → 24 hrs.", "xy / (y−x) = 96/4 = 24 hrs."),
                NtpcWorkedExample(8, "A & B finish in 20 & 30 days. A leaves after 6 days. B finishes remaining in?", "LCM=60. A=3, B=2. 6 days = 30 work. Left 30 → B takes 30/2 = 15 days.", "Deduct joint work first, then divide by solo eff."),
                NtpcWorkedExample(9, "12 men do a work in 16 days (6 hrs/day). How many days for 8 men at 8 hrs/day?", "(12×16×6) / (8×8) = 18 days.", "Single-line MDH cancellation."),
                NtpcWorkedExample(10, "A fills in 20 min, B empties in 30 min, opened alternately (A first). Time to fill?", "LCM=60. A=+3, B=−2 → 2-min=+1. Reach 57 in 57×2=114 min → A fills last 3 in 1 min → 115 min!", "Classic trap: subtract A's fill FIRST: (60−3)=57 cycles!"),
                NtpcWorkedExample(11, "A, B, C paid ₹1,800 for a job done in eff ratio 3:4:2. Find B's share.", "Total 9 parts = 1800 → B (4 parts) = ₹800.", "Wages split by work done (eff × days)."),
                NtpcWorkedExample(12, "If 3 men or 6 women finish a work in 20 days, time for 2 men + 4 women?", "1 man = 2 women → 2M+4W = 8W. 6×20 / 8 = 15 days.", "Convert everyone into the smaller unit (women)."),
                NtpcWorkedExample(13, "Pipe A fills 2/5 of a tank in 8 min. Time for full tank?", "8 × (5/2) = 20 min.", "Invert the fraction and multiply."),
                NtpcWorkedExample(14, "A can do 1/3 work in 5 days, B does 2/5 in 10 days. Together?", "A=15d, B=25d. LCM=75. Eff 5+3=8 → 75/8 = 9⅜ days.", "Normalize each to full work before LCM."),
                NtpcWorkedExample(15, "A tank is filled by A in 10 h, B in 15 h. C empties in 12 h. After 4 h A & B run alone, C opens. Extra time?", "LCM=60. 4 h of (6+4)=40 work. Left=20. Net=(6+4−5)=5/h → 4 more hrs.", "Total = 8 hrs; read carefully if 'extra' is asked.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_m6_mensuration",
            section = "Mathematics",
            title = "3D Mensuration (Melting & Recasting)",
            hindiTitle = "3D क्षेत्रमिति (पिघलाना एवं पुनर्गठन)",
            frequency = "Every Shift (1–2 Qs)",
            patternSummary = "Sphere melted into wire/smaller spheres, revolving right triangle into a cone, cylinder/hemisphere TSA & CSA.",
            masterTrickEn = "Melting/Recasting ALWAYS conserves VOLUME (π cancels!). Count of small spheres = (R/r)³. Wire length L = (4R³)/(3r²).",
            masterTrickHi = "पिघलाने पर हमेशा आयतन समान रहता है (π कट जाता है)। छोटे गोलों की संख्या = (R/r)³। तार की लंबाई L = 4R³/(3r²)।",
            keyFacts = listOf(
                "Revolving right triangle about side 'h' makes a Cone of height h and radius b (base).",
                "Hemisphere TSA = 3πr², CSA = 2πr², Volume = (2/3)πr³.",
                "Watch for the 11-divisibility trick: volume/surface area answers with π = 22/7 are almost always divisible by 11!"
            ),
            examples = listOf(
                NtpcWorkedExample(1, "A sphere of radius 6 cm is melted into small spheres of radius 2 cm. How many?", "n = (R/r)³ = (6/2)³ = 3³ = 27 spheres.", "Ignore 4/3 and π completely!"),
                NtpcWorkedExample(2, "Sphere of radius 3 cm melted into wire of radius 0.1 cm. Find wire length.", "(4/3)π(27) = π(0.01)L → 36 = 0.01L → L = 3,600 cm = 36 m.", "Watch unit conversion: cm → m (÷100)."),
                NtpcWorkedExample(3, "Right triangle (sides 3, 4, 5 cm) revolved around the 4 cm side. Cone volume?", "h = 4, r = 3 → V = (1/3)π(3²)(4) = 12π cm³.", "Axis of revolution is ALWAYS the height h."),
                NtpcWorkedExample(4, "If cone's radius doubles and height halves, new volume vs old?", "V ∝ r²h → (2)² × (1/2) = 2× (increases by 100%).", "Proportionality scaling beats full formula."),
                NtpcWorkedExample(5, "Find Total Surface Area of a solid hemisphere of radius 7 cm.", "TSA = 3πr² = 3 × (22/7) × 49 = 462 cm².", "For r = 7, πr² = 154 (memorize!)."),
                NtpcWorkedExample(6, "A cylinder (r=7, h=10) is melted into a cone of r=7. Cone height?", "Same r → h_cone = 3 × h_cyl = 30 cm.", "Equal radius means cone is 3× taller."),
                NtpcWorkedExample(7, "3 spheres of radii 3, 4, 5 cm melted into one sphere. New radius?", "R³ = 27 + 64 + 125 = 216 → R = 6 cm.", "Memorize 3³+4³+5³ = 6³!"),
                NtpcWorkedExample(8, "Diagonal of a cube is 6√3 cm. Find its volume.", "a√3 = 6√3 → a = 6 → V = 6³ = 216 cm³.", "Cube diagonal = a√3."),
                NtpcWorkedExample(9, "Max-volume cylinder cut from a cube of side 14 cm?", "d=14 → r=7, h=14 → V = (22/7)×49×14 = 2,156 cm³.", "πr²h with r = h/2."),
                NtpcWorkedExample(10, "Find longest rod fitting inside a 12 m × 9 m × 8 m room.", "√(144 + 81 + 64) = √289 = 17 m.", "Cuboid space diagonal = √(l²+b²+h²)."),
                NtpcWorkedExample(11, "CSA of a cone with r = 7 cm and h = 24 cm?", "Slant height l = √(7²+24²) = 25 → CSA = πrl = (22/7)×7×25 = 550 cm².", "Use Pythagorean triple (7, 24, 25)."),
                NtpcWorkedExample(12, "If surface area of a sphere increases by 44%, volume increases by?", "Area ∝ r² → 1.44 → r = 1.2× → V ∝ r³ = 1.728 → 72.8%.", "Area factor 1.2² → Volume factor 1.2³."),
                NtpcWorkedExample(13, "Ratio of volumes of cylinder, cone, and hemisphere of same r and h = r?", "πr³ : (1/3)πr³ : (2/3)πr³ = 3 : 1 : 2.", "Classic ratio: 3 : 1 : 2."),
                NtpcWorkedExample(14, "Volume of a hollow cylindrical shell (R=5, r=3, h=7)?", "π(R²−r²)h = (22/7)(25−9)(7) = 22 × 16 = 352 cm³.", "Difference of squares (R−r)(R+r)."),
                NtpcWorkedExample(15, "A metal cube of side 11 cm melted into spheres of r = 3.5 cm (take π=22/7). Count?", "1331 / [(4/3)(22/7)(7/2)³] = 1331 / (539/3) ≈ 7.4 → 7 complete spheres.", "Always floor to complete spheres.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_m7_number",
            section = "Mathematics",
            title = "Number System & Divisibility",
            hindiTitle = "संख्या पद्धति एवं विभाज्यता नियम",
            frequency = "Every Shift (1–2 Qs)",
            patternSummary = "Max/min digit A for divisibility by 3, 4, 7, 38, 41, 71, plus HCF/LCM remainder questions.",
            masterTrickEn = "Factor composite divisors (38 = 2×19, 72 = 8×9, 88 = 8×11). For 3/9: digit sum. For 11: |odd − even pos sum| = 0 or 11k.",
            masterTrickHi = "भाजक के सह-अभाज्य गुणनखंड करें (72=8×9, 88=8×11, 38=2×19)। 3/9 के लिए अंकों का योग, 11 के लिए सम-विषम अंतर देखें।",
            keyFacts = listOf(
                "3-digit rule for 7: Split last 3 digits minus rest; or use alternating blocks of 3 (also works for 11 & 13!).",
                "Largest number leaving same remainder R when dividing a, b, c = HCF(|a−b|, |b−c|, |c−a|).",
                "Smallest number leaving remainder R for a, b, c = LCM(a, b, c) + R."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "Find max digit A so 5A42 is divisible by 3.", "Sum = 5+A+4+2 = 11+A → Max A = 7 (sum 18).", "Start testing from 9 downward for MAX."),
                NtpcWorkedExample(2, "Find min digit A so 73A4 is divisible by 4.", "Last 2 digits A4 div by 4 → A ∈ {0,2,4,6,8} → min A = 0.", "For 4, check only last 2 digits."),
                NtpcWorkedExample(3, "Find A so 6-digit number 4A3B2 is divisible by 72 (max A).", "Div by 8 → 3B2 → B=1,5,9 (try 9: 392÷8=49). Div by 9 → 4+A+3+9+2=18+A → A=9.", "Solve last-digit rule (8) BEFORE sum rule (9)."),
                NtpcWorkedExample(4, "Is 1001 divisible by 7, 11, and 13?", "Yes! 7 × 11 × 13 = 1001 (any abcabc number is div by all three).", "Memorize 1001 = 7×11×13."),
                NtpcWorkedExample(5, "Find remainder when 71² + 71 is divided by 71.", "71(71+1)/71 → remainder = 0.", "Factor out the divisor immediately."),
                NtpcWorkedExample(6, "Is 418 divisible by 38?", "38 = 2×19. Even ✓. 418 = 380+38 = 19×22 ✓ → Yes!", "Split 38 into 2 × 19."),
                NtpcWorkedExample(7, "Find least number leaving remainder 3 when divided by 12, 15, and 20.", "LCM(12,15,20) = 60 → 60 + 3 = 63.", "LCM + R."),
                NtpcWorkedExample(8, "Find greatest number dividing 43, 91, 183 leaving SAME remainder.", "HCF(91−43, 183−91) = HCF(48, 92) = 4.", "Difference-HCF kills unknown remainder R."),
                NtpcWorkedExample(9, "HCF × LCM = 432, and one number is 18. Find the other.", "432 / 18 = 24.", "a × b = HCF × LCM."),
                NtpcWorkedExample(10, "Find unit digit of 7⁴³.", "43 mod 4 = 3 → 7³ = 343 → unit digit = 3.", "Cyclicity of 2,3,7,8 is 4."),
                NtpcWorkedExample(11, "Smallest digit X so 5X2 is divisible by 7?", "502 mod 7 = 5; X×10 mod 7 = 3X → 5+3X ≡ 0 → X=3 (532÷7=76).", "Replace 10 with 3 (mod 7)."),
                NtpcWorkedExample(12, "Find digit A so 52A48 is divisible by 11.", "(5+A+8) − (2+4) = 7+A → 7+A = 11 → A = 4.", "Odd sum − Even sum = 0 or 11."),
                NtpcWorkedExample(13, "How many zeros at the end of 50! ?", "⌊50/5⌋ + ⌊50/25⌋ = 10 + 2 = 12 zeros.", "Count factors of 5 using successive ÷5."),
                NtpcWorkedExample(14, "Check if 284 is divisible by 41 (closest multiple)?", "41 × 7 = 287 → remainder = −3 ≡ 38.", "Subtract nearby multiple to see exact gap."),
                NtpcWorkedExample(15, "If 3n+1 is divisible by 7, what is least positive n?", "Try n=2: 7÷7=1 → n = 2.", "Quick plug-in beats linear congruence.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_m8_speed",
            section = "Mathematics",
            title = "Speed, Time, Distance & Boats",
            hindiTitle = "चाल, समय, दूरी, रेलगाड़ी एवं नाव-धारा",
            frequency = "Every Shift (1–2 Qs)",
            patternSummary = "Trains crossing opposite/same directions, 3-segment average speed, and upstream/downstream boat times.",
            masterTrickEn = "km/h → m/s: × 5/18. Opposite speeds ADD, same direction SUBTRACT. Boat speed B = (D+U)/2, Stream S = (D−U)/2.",
            masterTrickHi = "km/h को m/s बनाने हेतु ×5/18 करें। विपरीत चाल जुड़ती है, समान दिशा घटती है। नाव = (D+U)/2, धारा = (D−U)/2।",
            keyFacts = listOf(
                "3 equal-distance segments avg speed = 3xyz / (xy + yz + zx).",
                "When two trains cross each other, total distance = L₁ + L₂ (both directions).",
                "With fixed distance, Speed ∝ 1/Time."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "Two trains (150 m, 200 m) move opposite at 54 & 36 km/h. Crossing time?", "Rel speed = 90 × 5/18 = 25 m/s. Dist = 350 m → 350/25 = 14 s.", "Add lengths AND add speeds first."),
                NtpcWorkedExample(2, "Same trains moving in SAME direction. Crossing time?", "Rel speed = 18 × 5/18 = 5 m/s → 350/5 = 70 s.", "Lengths still ADD, speeds subtract."),
                NtpcWorkedExample(3, "3 equal distances at 10, 15, 30 km/h. Find average speed.", "LCM=30 km each → Times: 3, 2, 1 h → 90/6 = 15 km/h.", "LCM distance trick avoids ugly fractions!"),
                NtpcWorkedExample(4, "A boat goes 24 km downstream in 2 h and back in 3 h. Find boat & stream speed.", "D = 12, U = 8 → B = 10 km/h, S = 2 km/h.", "Average for boat, half-difference for stream."),
                NtpcWorkedExample(5, "A 180 m train crosses a pole in 9 s. Speed in km/h?", "20 m/s × 18/5 = 72 km/h.", "Memorize: 10 m/s = 36, 20 m/s = 72 km/h."),
                NtpcWorkedExample(6, "Train at 54 km/h crosses a 250 m platform in 30 s. Train length?", "Speed = 15 m/s. Total = 450 m → Train = 450−250 = 200 m.", "Total dist = Speed×Time − Platform."),
                NtpcWorkedExample(7, "Go 20 km at 40 km/h, 30 km at 60 km/h, 50 km at 50 km/h. Avg speed?", "Total dist = 100 km. Times = 0.5+0.5+1 = 2 h → 50 km/h.", "Total Distance ÷ Total Time always works."),
                NtpcWorkedExample(8, "Walking at 4/5 usual speed makes a man 12 min late. Usual time?", "Time ratio 5:4 → 1 part = 12 → usual 4 parts = 48 min.", "Late time × numerator / (diff)."),
                NtpcWorkedExample(9, "A thief runs at 8 km/h; police chases at 10 km/h from 200 m behind. Catch time?", "Rel speed = 2 km/h = 5/9 m/s → 200/(5/9) = 360 s = 6 min.", "0.2 km ÷ 2 km/h = 0.1 h = 6 min!"),
                NtpcWorkedExample(10, "Boat speed 15 km/h, stream 3 km/h. Total time for 36 km round trip?", "36/18 + 36/12 = 2 + 3 = 5 hrs.", "Compute D and U times separately."),
                NtpcWorkedExample(11, "Ratio of speeds is 3:4. If A takes 20 min more than B, A's time?", "Time ratio 4:3 → 1 part = 20 → A = 80 min.", "Invert speed ratio for time ratio."),
                NtpcWorkedExample(12, "Distance between A & B is 300 km. Trains start at 8 AM (40 km/h) & 9 AM (60 km/h). Meet time?", "By 9 AM, A covers 40 km. Left 260 km / 100 = 2.6 h → 11:36 AM.", "Sync clocks to the later departure time."),
                NtpcWorkedExample(13, "Car averages 40 km/h going and 60 km/h returning. Avg speed?", "2(40)(60)/100 = 48 km/h.", "Harmonic mean 2xy/(x+y) < arithmetic mean."),
                NtpcWorkedExample(14, "Convert 108 km/h to m/s.", "108 × 5/18 = 6 × 5 = 30 m/s.", "Multiples of 18 map cleanly to multiples of 5."),
                NtpcWorkedExample(15, "With stoppages, bus speed is 45 km/h; without is 54 km/h. Stoppage minutes/hr?", "(54−45)/54 × 60 = 1/6 × 60 = 10 min/hr.", "(Fast − Slow) / Fast × 60.")
            )
        ),
        NtpcPdfTopicPack(
            id = "ntpc_pdf_m9_algebra",
            section = "Mathematics",
            title = "Algebra & Quadratic Equations",
            hindiTitle = "बीजगणित, द्विघात समीकरण एवं चक्रीय चतुर्भुज",
            frequency = "Every Shift (1–2 Qs)",
            patternSummary = "Common roots of quadratics, x ± 1/x cubic/5th powers, a³+b³+c³−3abc, and cyclic quadrilateral exterior angle.",
            masterTrickEn = "Both roots common: a₁/a₂ = b₁/b₂ = c₁/c₂. If x+1/x=k: x²+1/x² = k²−2, x³+1/x³ = k³−3k. Cyclic quad exterior = opposite interior angle.",
            masterTrickHi = "दोनों मूल समान: a₁/a₂ = b₁/b₂ = c₁/c₂। यदि x+1/x=k → x²+1/x²=k²−2, x³+1/x³=k³−3k। चक्रीय चतुर्भुज बाह्य कोण = सम्मुख अंतः कोण।",
            keyFacts = listOf(
                "x⁵ + 1/x⁵ = (x² + 1/x²)(x³ + 1/x³) − (x + 1/x).",
                "When a + b + c = 0, a³ + b³ + c³ = 3abc.",
                "For ax² + bx + c = 0: Sum of roots = −b/a, Product = c/a, Discriminant D = b² − 4ac."
            ),
            examples = listOf(
                NtpcWorkedExample(1, "If 2x² + 3x + k = 0 and 4x² + 6x + 10 = 0 have both roots common, find k.", "2/4 = 3/6 = k/10 → k = 5.", "Ratio match a₁/a₂ = b₁/b₂ = c₁/c₂."),
                NtpcWorkedExample(2, "If x + 1/x = 4, find x² + 1/x².", "4² − 2 = 14.", "Square and subtract 2."),
                NtpcWorkedExample(3, "If x − 1/x = 5, find x² + 1/x².", "5² + 2 = 27.", "Minus sign flips −2 to +2!"),
                NtpcWorkedExample(4, "If x + 1/x = 3, find x³ + 1/x³.", "3³ − 3(3) = 27 − 9 = 18.", "Cube minus 3k."),
                NtpcWorkedExample(5, "If x − 1/x = 3, find x³ − 1/x³.", "3³ + 3(3) = 27 + 9 = 36.", "Cube plus 3k."),
                NtpcWorkedExample(6, "If x + 1/x = 3, find x⁵ + 1/x⁵.", "(7)(18) − 3 = 126 − 3 = 123.", "Pair (2)(3) − (1)."),
                NtpcWorkedExample(7, "Evaluate 25³ − 15³ − 10³.", "Sum = 25+(−15)+(−10) = 0 → 3(25)(−15)(−10) = +11,250.", "Spot a+b+c = 0 → multiply 3abc!"),
                NtpcWorkedExample(8, "If a=98, b=99, c=100, find a²+b²+c²−ab−bc−ca.", "½[(a−b)²+(b−c)²+(c−a)²] = ½[1+1+4] = 3.", "For AP with diff d, always equals 3d²!"),
                NtpcWorkedExample(9, "In a cyclic quadrilateral ABCD, ∠B = 72°. Find exterior angle at opposite vertex D.", "Exterior angle at D = interior opposite ∠B = 72°.", "Direct PDF cheat-sheet theorem!"),
                NtpcWorkedExample(10, "Sum and product of roots of 3x² − 12x + 7 = 0?", "Sum = 12/3 = 4; Product = 7/3.", "Watch the minus on −b/a."),
                NtpcWorkedExample(11, "For what k does x² + kx + 9 = 0 have equal roots?", "D = k² − 36 = 0 → k = ±6.", "Equal roots means b² = 4ac."),
                NtpcWorkedExample(12, "If x + 1/x = 2, find x¹⁰⁰ + 1/x¹⁰⁰.", "x = 1 → 1 + 1 = 2.", "Whenever x+1/x = ±2, set x = ±1 instantly."),
                NtpcWorkedExample(13, "If x + 1/x = −2, find x⁹⁹ + 1/x¹⁰⁰.", "x = −1 → −1 + 1 = 0.", "Check odd vs even exponents of −1."),
                NtpcWorkedExample(14, "Find value of a³+b³+c³−3abc if a+b+c = 10 and ab+bc+ca = 30.", "10 × (10² − 3×30) = 10 × 10 = 100.", "Use (a+b+c)[(a+b+c)² − 3(ab+bc+ca)]."),
                NtpcWorkedExample(15, "If x² − 5x + 1 = 0, find x + 1/x.", "Divide by x: x − 5 + 1/x = 0 → x + 1/x = 5.", "Divide quadratic by x to reveal x+1/x.")
            )
        )
    )
}
