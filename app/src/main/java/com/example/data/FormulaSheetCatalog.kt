package com.example.data

data class FormulaCategory(
    val id: String,
    val subject: String,
    val title: String,
    val items: List<FormulaEntry>
)

data class FormulaEntry(
    val name: String,
    val expression: String,
    val shortcut: String
)

data class BilingualTerm(
    val subject: String,
    val english: String,
    val hindi: String,
    val quickNote: String
)

object FormulaSheetCatalog {

    val formulaSubjects: List<String> = listOf(
        "All", "Quant", "Mensuration", "Geometry", "Trigonometry", "Physics", "Chemistry", "Reasoning"
    )

    val categories: List<FormulaCategory> = listOf(
        FormulaCategory(
            id = "quant_core",
            subject = "Quant",
            title = "Arithmetic, Percentage & Profit/Loss",
            items = listOf(
                FormulaEntry("Percentage Change", "((New − Old) / Old) × 100", "Successive x%, y%: x + y + (xy / 100)"),
                FormulaEntry("Profit / Loss %", "(Profit or Loss / CP) × 100", "SP = CP × (100 ± P/L) / 100"),
                FormulaEntry("Markup & Discount", "SP = MP × (100 − D) / 100", "Net discount of d₁, d₂ = d₁ + d₂ − (d₁d₂ / 100)"),
                FormulaEntry("Simple Interest", "SI = (P × R × T) / 100", "Amount A = P(1 + RT/100)"),
                FormulaEntry("Compound Interest", "A = P(1 + R/100)^n", "2-yr CI − SI = P(R/100)²; 3-yr = P(R/100)²(3 + R/100)"),
                FormulaEntry("Time & Work", "Work = Rate × Time", "A & B together = (ab) / (a + b) days"),
                FormulaEntry("Pipes & Cisterns", "Net rate = Fill rate − Leak rate", "Use LCM of times as total tank capacity"),
                FormulaEntry("Average Speed", "Total Distance / Total Time", "Equal distances: 2xy / (x + y)"),
                FormulaEntry("Relative Speed", "Opposite: u + v  |  Same: |u − v|", "Train crossing pole: t = L / v"),
                FormulaEntry("Boat & Stream", "Down = b + s  |  Up = b − s", "b = (D + U)/2,  s = (D − U)/2"),
                FormulaEntry("Alligation Rule", "Ratio = (d − m) : (m − c)", "c = cheaper, d = dearer, m = mean price"),
                FormulaEntry("Ratio & Partnership", "Profit share ∝ Capital × Time", "If a/b = c/d, componendo-dividendo: (a+b)/(a−b) = (c+d)/(c−d)")
            )
        ),
        FormulaCategory(
            id = "quant_algebra",
            subject = "Quant",
            title = "Algebra, Series & Number System",
            items = listOf(
                FormulaEntry("Quadratic Roots", "x = (−b ± √(b² − 4ac)) / 2a", "Sum = −b/a,  Product = c/a"),
                FormulaEntry("Cubic Identities", "a³ + b³ = (a + b)(a² − ab + b²)", "If a + b + c = 0, then a³ + b³ + c³ = 3abc"),
                FormulaEntry("Reciprocal Shortcut", "x + 1/x = k ⇒ x² + 1/x² = k² − 2", "x³ + 1/x³ = k³ − 3k"),
                FormulaEntry("Arithmetic Progression", "aₙ = a + (n − 1)d", "Sₙ = (n/2)(2a + (n − 1)d) = n × average"),
                FormulaEntry("Geometric Progression", "aₙ = a × r^(n−1)", "S∞ = a / (1 − r) for |r| < 1"),
                FormulaEntry("Sum of First n Terms", "Σn = n(n+1)/2", "Σn² = n(n+1)(2n+1)/6; Σn³ = [n(n+1)/2]²"),
                FormulaEntry("HCF × LCM", "HCF(a, b) × LCM(a, b) = a × b", "Fractions: HCF = HCF(num)/LCM(den)"),
                FormulaEntry("Unit Digit Cycle", "2, 3, 7, 8 repeat every 4 powers", "4, 9 repeat every 2; 0, 1, 5, 6 always same"),
                FormulaEntry("Number of Factors", "If N = pᵃ qᵇ rᶜ, count = (a+1)(b+1)(c+1)", "Perfect squares always have an odd number of factors"),
                FormulaEntry("Permutation & Combination", "nPr = n!/(n−r)!  |  nCr = n!/(r!(n−r)!)", "Circular seating of n people = (n−1)!"),
                FormulaEntry("Probability Basics", "P(A) = Favorable / Total", "P(A ∪ B) = P(A) + P(B) − P(A ∩ B)")
            )
        ),
        FormulaCategory(
            id = "mensuration_2d_3d",
            subject = "Mensuration",
            title = "2D Areas & 3D Volumes / Surface Areas",
            items = listOf(
                FormulaEntry("Triangle (Heron)", "Area = √[s(s−a)(s−b)(s−c)]", "s = (a+b+c)/2; Equilateral = (√3/4)a²"),
                FormulaEntry("Rectangle & Square", "Rect: lb, diag √(l²+b²)", "Square: a², diag a√2, perimeter 4a"),
                FormulaEntry("Rhombus & Trapezium", "Rhombus: ½ d₁d₂", "Trapezium: ½ (a + b) × h"),
                FormulaEntry("Circle & Sector", "Area = πr², Circum = 2πr", "Sector Area = (θ/360)πr²; Arc = (θ/360)2πr"),
                FormulaEntry("Cube & Cuboid", "Cube: V = a³, TSA = 6a², diag = a√3", "Cuboid: V = lbh, TSA = 2(lb+bh+hl)"),
                FormulaEntry("Cylinder", "V = πr²h, CSA = 2πrh", "TSA = 2πr(r + h)"),
                FormulaEntry("Cone", "V = ⅓ πr²h, CSA = πrl", "Slant height l = √(r² + h²); TSA = πr(r + l)"),
                FormulaEntry("Sphere & Hemisphere", "Sphere: V = ⁴⁄₃ πr³, SA = 4πr²", "Hemisphere: V = ⅔ πr³, TSA = 3πr²"),
                FormulaEntry("Frustum of Cone", "V = ⅓ πh(R² + r² + Rr)", "CSA = πl(R + r), l = √(h² + (R−r)²)"),
                FormulaEntry("Regular Polygon", "Interior = (n−2)×180°/n", "Sum of exterior angles = 360° always; Diagonals = n(n−3)/2")
            )
        ),
        FormulaCategory(
            id = "geometry_core",
            subject = "Geometry",
            title = "Triangles, Circles & Coordinate Geometry",
            items = listOf(
                FormulaEntry("Triangle Centers", "Centroid divides median 2:1", "Inradius r = Δ/s; Circumradius R = abc/(4Δ)"),
                FormulaEntry("Pythagorean Triplets", "(3,4,5), (5,12,13), (8,15,17)", "(7,24,25), (9,40,41), (20,21,29)"),
                FormulaEntry("Angle Bisector Theorem", "AB / AC = BD / DC", "Internal bisector angle at I = 90° + ∠A/2"),
                FormulaEntry("Similarity Rule", "Area₁ / Area₂ = (Side₁ / Side₂)²", "Perimeter ratio = Side ratio"),
                FormulaEntry("Circle Chords & Tangents", "PA × PB = PC × PD", "Tangent-secant: PT² = PA × PB"),
                FormulaEntry("Cyclic Quadrilateral", "Opposite angles sum to 180°", "Exterior angle = opposite interior angle"),
                FormulaEntry("Distance & Midpoint", "d = √[(x₂−x₁)² + (y₂−y₁)²]", "Slope m = (y₂−y₁)/(x₂−x₁); perp ⇒ m₁m₂ = −1"),
                FormulaEntry("Section Formula", "((mx₂+nx₁)/(m+n), (my₂+ny₁)/(m+n))", "Area of triangle = ½|x₁(y₂−y₃)+x₂(y₃−y₁)+x₃(y₁−y₂)|")
            )
        ),
        FormulaCategory(
            id = "trigo_core",
            subject = "Trigonometry",
            title = "Identities, Heights & Distances",
            items = listOf(
                FormulaEntry("Pythagorean Identities", "sin²θ + cos²θ = 1", "1 + tan²θ = sec²θ; 1 + cot²θ = cosec²θ"),
                FormulaEntry("Standard Values", "sin30°=½, sin45°=1/√2, sin60°=√3/2", "tan30°=1/√3, tan45°=1, tan60°=√3"),
                FormulaEntry("Double Angle", "sin2θ = 2sinθcosθ", "cos2θ = cos²θ − sin²θ = 2cos²θ − 1"),
                FormulaEntry("Sum & Difference", "sin(A±B) = sinAcosB ± cosAsinB", "tan(A+B) = (tanA + tanB)/(1 − tanAtanB)"),
                FormulaEntry("Max / Min Values", "a sinθ + b cosθ ∈ [−√(a²+b²), +√(a²+b²)]", "a tan²θ + b cot²θ ≥ 2√(ab)"),
                FormulaEntry("Heights & Distances", "30°−60°−90° sides: 1 : √3 : 2", "45°−45°−90° sides: 1 : 1 : √2")
            )
        ),
        FormulaCategory(
            id = "physics_core",
            subject = "Physics",
            title = "Mechanics, Optics, Electricity & Units",
            items = listOf(
                FormulaEntry("Equations of Motion", "v = u + at; s = ut + ½at²", "v² = u² + 2as; Free fall g ≈ 9.8 m/s²"),
                FormulaEntry("Newton's 2nd Law & Work", "F = ma; p = mv; W = Fs cosθ", "KE = ½mv² = p²/2m; PE = mgh"),
                FormulaEntry("Power & Pressure", "P = W/t = Fv; Pressure = F/A", "Hydrostatic P = ρgh; Buoyant F = ρVg"),
                FormulaEntry("Gravitation", "F = Gm₁m₂/r²; g = GM/R²", "Escape velocity vₑ = √(2gR) ≈ 11.2 km/s"),
                FormulaEntry("Mirrors & Lenses", "Mirror: 1/f = 1/v + 1/u", "Lens: 1/f = 1/v − 1/u; Power P = 1/f(m) Dioptre"),
                FormulaEntry("Snell's Law & Sound", "n = sin i / sin r = c / v", "Wave speed v = fλ; Echo min distance ≈ 17.2 m"),
                FormulaEntry("Ohm's Law & Circuits", "V = IR; P = VI = I²R = V²/R", "Series: R₁+R₂; Parallel: 1/R = 1/R₁ + 1/R₂"),
                FormulaEntry("Heat & Gas Laws", "Q = mcΔT; PV = nRT", "C/5 = (F − 32)/9 = (K − 273)/5"),
                FormulaEntry("Key SI Units", "Force: N, Energy: J, Power: W", "Charge: C, Freq: Hz, Mag Flux: Weber, Inductance: Henry")
            )
        ),
        FormulaCategory(
            id = "chem_core",
            subject = "Chemistry",
            title = "Common Formulas, pH & Gas/Periodic Rules",
            items = listOf(
                FormulaEntry("Daily-Life Compounds", "Baking Soda: NaHCO₃; Washing Soda: Na₂CO₃·10H₂O", "Bleaching Powder: CaOCl₂; Plaster of Paris: CaSO₄·½H₂O"),
                FormulaEntry("Acids & Bases", "Aqua Regia = 3 HCl : 1 HNO₃", "Vinegar: CH₃COOH; Ant sting: HCOOH (Formic acid)"),
                FormulaEntry("pH Scale Benchmarks", "Blood 7.4 | Pure water 7 | Lemon 2.2", "Tooth decay begins below pH 5.5"),
                FormulaEntry("Important Alloys", "Brass: Cu+Zn | Bronze: Cu+Sn", "Solder: Pb+Sn | Stainless Steel: Fe+Cr+Ni+C"),
                FormulaEntry("Mole Concept", "n = Mass/Molar Mass = V(STP)/22.4 L", "Avogadro Nₐ = 6.022 × 10²³ mol⁻¹"),
                FormulaEntry("Periodic Trends", "Left→Right: Size ↓, Ionization ↑", "Top→Bottom: Size ↑, Metallic character ↑")
            )
        ),
        FormulaCategory(
            id = "reasoning_core",
            subject = "Reasoning",
            title = "Clocks, Calendars, Cubes & Coding Shortcuts",
            items = listOf(
                FormulaEntry("Clock Angle Formula", "θ = |30H − 5.5M|", "Reflex angle = 360° − θ; overlap 11 times in 12 hrs"),
                FormulaEntry("Mirror Image of Clock", "Subtract time from 11:60 (or 23:60)", "Water image: subtract from 18:30 (or 17:90)"),
                FormulaEntry("Calendar Odd Days", "100y=5, 200y=3, 300y=1, 400y=0", "Same calendar repeats after +6/+11/+28 years"),
                FormulaEntry("Cube Painting Cuts", "n = Side / Small side", "3-face: 8; 2-face: 12(n−2); 1-face: 6(n−2)²; 0-face: (n−2)³"),
                FormulaEntry("Alphabet Positions", "EJOTY = 5, 10, 15, 20, 25", "Opposite letter sum = 27 (A↔Z, B↔Y, M↔N)"),
                FormulaEntry("Seating & Ranking", "Total = Left + Right − 1", "Between two people (non-overlap) = T − (L + R)")
            )
        )
    )

    val bilingualSubjects: List<String> = listOf(
        "All", "Polity", "History", "Geography", "Economy", "Science", "Pedagogy"
    )

    val bilingualTerms: List<BilingualTerm> = listOf(
        // Polity
        BilingualTerm("Polity", "Preamble", "प्रस्तावना / उद्देशिका", "Soul of the Constitution; amended once (42nd, 1976)."),
        BilingualTerm("Polity", "Fundamental Rights", "मौलिक अधिकार", "Part III (Art 12–35), justiciable, borrowed from USA."),
        BilingualTerm("Polity", "Directive Principles (DPSP)", "राज्य के नीति निदेशक तत्व", "Part IV (Art 36–51), non-justiciable, Ireland."),
        BilingualTerm("Polity", "Fundamental Duties", "मौलिक कर्तव्य", "Part IV-A (Art 51A), Swaran Singh Committee."),
        BilingualTerm("Polity", "Writ Jurisdiction", "रिट अधिकार क्षेत्र", "Art 32 (SC) & Art 226 (HC) — 5 constitutional writs."),
        BilingualTerm("Polity", "Ordinance", "अध्यादेश", "Art 123 (President) & Art 213 (Governor)."),
        BilingualTerm("Polity", "Impeachment", "महाभियोग", "Removal of President under Article 61."),
        BilingualTerm("Polity", "Judicial Review", "न्यायिक पुनरावलोकन", "Power of courts to test constitutionality of laws."),
        BilingualTerm("Polity", "Money Bill", "धन विधेयक", "Article 110; certified solely by Lok Sabha Speaker."),
        BilingualTerm("Polity", "Quorum", "गणपूर्ति", "1/10th of total house strength required to sit."),
        BilingualTerm("Polity", "Attorney General", "महान्यायवादी", "Article 76; highest law officer of India."),
        BilingualTerm("Polity", "Comptroller & Auditor General", "नियंत्रक एवं महालेखा परीक्षक (CAG)", "Article 148; guardian of public purse."),
        // History
        BilingualTerm("History", "Indus Valley Civilization", "सिंधु घाटी सभ्यता", "Bronze age urban planning, dockyard at Lothal."),
        BilingualTerm("History", "Subsidiary Alliance", "सहायक संधि", "Introduced by Lord Wellesley (1798)."),
        BilingualTerm("History", "Doctrine of Lapse", "व्यपगत का सिद्धांत (हड़प नीति)", "Lord Dalhousie; annexed Satara, Jhansi, Nagpur."),
        BilingualTerm("History", "Permanent Settlement", "स्थायी बंदोबस्त", "Lord Cornwallis (1793) in Bengal & Bihar."),
        BilingualTerm("History", "Non-Cooperation Movement", "असहयोग आंदोलन", "1920–1922; withdrawn after Chauri Chaura incident."),
        BilingualTerm("History", "Civil Disobedience Movement", "सविनय अवज्ञा आंदोलन", "1930; launched with Dandi Salt March."),
        BilingualTerm("History", "Quit India Movement", "भारत छोड़ो आंदोलन", "8 August 1942; 'Do or Die' call."),
        BilingualTerm("History", "Vernacular Press Act", "वर्नाक्यूलर प्रेस अधिनियम", "Lord Lytton (1878); repealed by Lord Ripon."),
        // Geography
        BilingualTerm("Geography", "Latitude & Longitude", "अक्षांश एवं देशांतर", "IST = 82°30′ E (+5:30 GMT)."),
        BilingualTerm("Geography", "Equinox & Solstice", "विषुव एवं संक्रांति", "Equinox: 21 Mar & 23 Sep (equal day/night)."),
        BilingualTerm("Geography", "Estuary & Delta", "ज्वारनदमुख (एस्चुअरी) एवं डेल्टा", "Narmada/Tapi form estuaries; Ganga forms delta."),
        BilingualTerm("Geography", "Alluvial Soil", "जलोढ़ मिट्टी", "Khadar (new, fertile) & Bhangar (old alluvial)."),
        BilingualTerm("Geography", "Black (Regur) Soil", "काली (रेगुर) मिट्टी", "Ideal for cotton; self-ploughing lava soil."),
        BilingualTerm("Geography", "Drainage Divide", "जल विभाजक", "Line separating two adjacent river basins."),
        BilingualTerm("Geography", "Albedo", "अल्बेडो (परावर्तन क्षमता)", "Fraction of solar radiation reflected by a surface."),
        // Economy
        BilingualTerm("Economy", "Gross Domestic Product (GDP)", "सकल घरेलू उत्पाद", "Total final goods/services produced domestically."),
        BilingualTerm("Economy", "Inflation", "मुद्रास्फीति", "Sustained rise in general price level; measured via CPI/WPI."),
        BilingualTerm("Economy", "Repo Rate", "रेपो दर", "Rate at which RBI lends short-term funds to banks."),
        BilingualTerm("Economy", "Fiscal Deficit", "राजकोषीय घाटा", "Total expenditure minus total receipts (excl. borrowing)."),
        BilingualTerm("Economy", "Monetary Policy", "मौद्रिक नीति", "Controlled by RBI Monetary Policy Committee (6 members)."),
        BilingualTerm("Economy", "Disinvestment", "विनिवेश", "Govt selling stake in Public Sector Undertakings (PSUs)."),
        BilingualTerm("Economy", "Stagflation", "मुद्रास्फीतिजनित मंदी", "High inflation combined with stagnant growth & unemployment."),
        // Science
        BilingualTerm("Science", "Photosynthesis", "प्रकाश संश्लेषण", "6CO₂ + 6H₂O → C₆H₁₂O₆ + 6O₂ in chloroplasts."),
        BilingualTerm("Science", "Refraction", "अपवर्तन", "Bending of light across media; causes twinkling of stars."),
        BilingualTerm("Science", "Total Internal Reflection", "पूर्ण आंतरिक परावर्तन", "Optical fibres, mirages, brilliance of diamond."),
        BilingualTerm("Science", "Osmosis", "परासरण", "Water moving across semi-permeable membrane."),
        BilingualTerm("Science", "Isotopes & Isobars", "समस्थानिक एवं समभारिक", "Same Z (isotopes) vs Same A (isobars)."),
        BilingualTerm("Science", "Oxidation & Reduction", "ऑक्सीकरण एवं अपचयन", "OIL RIG: Oxidation Is Loss, Reduction Is Gain of e⁻."),
        // Pedagogy
        BilingualTerm("Pedagogy", "Scaffolding", "मचान / पाड़ (सहारा देना)", "Vygotsky: temporary guided support in ZPD."),
        BilingualTerm("Pedagogy", "Zone of Proximal Development", "समीपस्थ विकास का क्षेत्र (ZPD)", "Gap between independent & assisted learning."),
        BilingualTerm("Pedagogy", "Formative Assessment", "रचनात्मक मूल्यांकन", "Ongoing feedback during learning (for learning)."),
        BilingualTerm("Pedagogy", "Summative Assessment", "योगात्मक मूल्यांकन", "End-of-term evaluation (of learning)."),
        BilingualTerm("Pedagogy", "Inclusive Education", "समावेशी शिक्षा", "All diverse learners studying together equitably."),
        BilingualTerm("Pedagogy", "Dyslexia / Dyscalculia", "पठन विकार / गणना विकार", "Reading difficulty / Number processing difficulty.")
    )
}
