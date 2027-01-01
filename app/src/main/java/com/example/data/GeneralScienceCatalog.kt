package com.example.data

data class GeneralSciTopic(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val pointsEn: List<String>,
    val pointsHi: List<String>
)

data class GeneralSciUnit(
    val id: String,
    val unitNo: Int,
    val subject: String, // "Physics", "Chemistry", "Biology", "Tech"
    val titleEn: String,
    val titleHi: String,
    val topics: List<GeneralSciTopic>,
    val examTip: String
)

object GeneralScienceCatalog {

    val subjects = listOf("All", "Physics", "Chemistry", "Biology", "Tech")

    val units: List<GeneralSciUnit> = listOf(
        GeneralSciUnit(
            id = "gs_1", unitNo = 1, subject = "Physics",
            titleEn = "Units, Measurements & Scientific Instruments",
            titleHi = "मात्रक, मापन एवं प्रमुख वैज्ञानिक उपकरण",
            topics = listOf(
                GeneralSciTopic(
                    "gs_1_t1", "7 SI Base Units & Key Derived Units", "7 मूल SI मात्रक एवं प्रमुख व्युत्पन्न मात्रक",
                    listOf(
                        "Length: Metre (m) | Mass: Kilogram (kg) | Time: Second (s) | Temp: Kelvin (K).",
                        "Electric Current: Ampere (A) | Luminous Intensity: Candela (cd) | Amount: Mole (mol).",
                        "Force: Newton (N) | Work/Energy: Joule (J) | Power: Watt (W) | Pressure: Pascal (Pa) | Frequency: Hertz (Hz).",
                        "Charge: Coulomb (C) | Voltage: Volt (V) | Resistance: Ohm (Ω) | Magnetic Flux: Weber (Wb) | Sound: Decibel (dB).",
                        "Distance astronomy: Light Year (9.46 × 10¹⁵ m) & Parsec (3.26 ly — largest unit of distance)."
                    ),
                    listOf(
                        "लंबाई: मीटर (m) | द्रव्यमान: किलोग्राम (kg) | समय: सेकंड (s) | ताप: केल्विन (K)।",
                        "विद्युत धारा: एम्पीयर (A) | ज्योति तीव्रता: कैंडेला (cd) | पदार्थ की मात्रा: मोल (mol)।",
                        "बल: न्यूटन (N) | कार्य/ऊर्जा: जूल (J) | शक्ति: वाट (W) | दाब: पास्कल (Pa) | आवृत्ति: हर्ट्ज़ (Hz)।",
                        "आवेश: कूलॉम (C) | विभवांतर: वोल्ट (V) | प्रतिरोध: ओम (Ω) | चुंबकीय फ्लक्स: वेबर (Wb) | ध्वनि: डेसिबल (dB)।",
                        "खगोलीय दूरी: प्रकाश वर्ष (9.46 × 10¹⁵ मी.) व पारसेक (3.26 प्रकाश वर्ष — दूरी की सबसे बड़ी इकाई)।"
                    )
                ),
                GeneralSciTopic(
                    "gs_1_t2", "Scalars, Vectors & Measuring Instruments", "अदिश-सदिश राशियाँ एवं मापक यंत्र",
                    listOf(
                        "Scalar (magnitude only): Mass, Speed, Distance, Work, Energy, Power, Time, Temp, Pressure.",
                        "Vector (magnitude + direction): Displacement, Velocity, Acceleration, Force, Momentum, Impulse, Weight.",
                        "Barometer (atmospheric pressure) | Hygrometer (humidity) | Anemometer (wind speed) | Altimeter (altitude).",
                        "Lactometer (milk purity) | Sphygmomanometer (BP) | Seismograph (earthquake) | Hydrometer (liquid density).",
                        "Ammeter (current, series) | Voltmeter (voltage, parallel) | Galvanometer (detects small current) | Fathometer (ocean depth)."
                    ),
                    listOf(
                        "अदिश राशियाँ (केवल परिमाण): द्रव्यमान, चाल, दूरी, कार्य, ऊर्जा, शक्ति, समय, ताप, दाब।",
                        "सदिश राशियाँ (परिमाण + दिशा): विस्थापन, वेग, त्वरण, बल, संवेग, आवेग, भार।",
                        "बैरोमीटर (वायुमंडलीय दाब) | हाइग्रोमीटर (आर्द्रता) | एनीमोमीटर (वायु वेग) | अल्टीमीटर (ऊँचाई)।",
                        "लैक्टोमीटर (दूध शुद्धता) | स्फिग्मोमैनोमीटर (रक्तचाप) | सिस्मोग्राफ (भूकंप) | हाइड्रोमीटर (द्रव घनत्व)।",
                        "अमीटर (धारा, श्रेणीक्रम) | वोल्टमीटर (वोल्टेज, समांतर) | गैल्वेनोमीटर (सूक्ष्म धारा) | फैदोमीटर (समुद्र की गहराई)।"
                    )
                )
            ),
            examTip = "1 Horsepower (HP) = 746 Watt • 1 Astronomical Unit (AU) = 1.496 × 10¹¹ m • 1 Nautical Mile = 1.852 km."
        ),
        GeneralSciUnit(
            id = "gs_2", unitNo = 2, subject = "Physics",
            titleEn = "Motion, Force, Energy, Gravitation & Fluids",
            titleHi = "गति, बल, ऊर्जा, गुरुत्वाकर्षण एवं द्रव यांत्रिकी",
            topics = listOf(
                GeneralSciTopic(
                    "gs_2_t1", "Newton's Laws, Momentum & Work-Energy", "न्यूटन के नियम, संवेग एवं कार्य-ऊर्जा",
                    listOf(
                        "1st Law (Inertia/Galileo): Body stays at rest/motion until external force acts (seat belt, dust from carpet).",
                        "2nd Law (F = ma): Force = rate of change of momentum (catching a ball by pulling hands back).",
                        "3rd Law (Action–Reaction): Equal & opposite forces on different bodies (rocket propulsion, swimming, gun recoil).",
                        "Kinetic Energy = ½mv² | Potential Energy = mgh | Power = Work / Time (1 kWh = 3.6 × 10⁶ J).",
                        "Law of Conservation of Energy: Energy can neither be created nor destroyed, only transformed."
                    ),
                    listOf(
                        "प्रथम नियम (जड़त्व): बाह्य बल बिना वस्तु अपनी स्थिति बनाए रखती है (सीट बेल्ट, कंबल से धूल झड़ना)।",
                        "द्वितीय नियम (F = ma): बल = संवेग परिवर्तन की दर (कैच लेते समय हाथ पीछे खींचना)।",
                        "तृतीय नियम (क्रिया–प्रतिक्रिया): बराबर व विपरीत बल (रॉकेट उड़ान, तैरना, बंदूक का पीछे हटना)।",
                        "गतिज ऊर्जा = ½mv² | स्थितिज ऊर्जा = mgh | शक्ति = कार्य/समय (1 kWh = 3.6 × 10⁶ जूल)।",
                        "ऊर्जा संरक्षण नियम: ऊर्जा न उत्पन्न होती है न नष्ट, केवल रूप परिवर्तित होता है।"
                    )
                ),
                GeneralSciTopic(
                    "gs_2_t2", "Gravitation, Satellites & Fluid Laws", "गुरुत्वाकर्षण, उपग्रह एवं द्रव के नियम",
                    listOf(
                        "g (Earth) = 9.8 m/s² (max at poles, min at equator, 0 at centre) | G = 6.67 × 10⁻¹¹ N·m²/kg².",
                        "Moon's gravity = g/6 (weight becomes 1/6th, mass remains constant). Escape velocity (Earth) = 11.2 km/s.",
                        "Geostationary satellite height ≈ 36,000 km (time period 24 hrs) | LEO satellites: 200–2,000 km.",
                        "Archimedes' Principle: Buoyant force = weight of displaced fluid. Pascal's Law: Hydraulic brakes & lifts.",
                        "Surface Tension makes raindrops spherical & allows insects to walk on water; Capillarity raises oil in wick."
                    ),
                    listOf(
                        "g (पृथ्वी) = 9.8 m/s² (ध्रुवों पर अधिकतम, भूमध्य रेखा पर न्यूनतम, केंद्र पर शून्य) | G = 6.67 × 10⁻¹¹ N·m²/kg²।",
                        "चंद्रमा पर गुरुत्व = g/6 (भार 1/6, द्रव्यमान अपरिवर्तित)। पलायन वेग (पृथ्वी) = 11.2 किमी/सेकंड।",
                        "भू-स्थिर उपग्रह ऊँचाई ≈ 36,000 किमी (आवर्तकाल 24 घंटे) | LEO उपग्रह: 200–2,000 किमी।",
                        "आर्किमिडीज सिद्धांत: उत्प्लावन बल = हटाए गए द्रव का भार। पास्कल नियम: हाइड्रोलिक ब्रेक व लिफ्ट।",
                        "पृष्ठ तनाव के कारण वर्षा की बूँद गोल होती है; केशिकत्व से बत्ती में तेल ऊपर चढ़ता है।"
                    )
                )
            ),
            examTip = "Mass is constant everywhere; Weight (W = mg) changes with gravity • Bernoulli's theorem explains aeroplane lift."
        ),
        GeneralSciUnit(
            id = "gs_3", unitNo = 3, subject = "Physics",
            titleEn = "Light, Optics, Human Eye & Sound Waves",
            titleHi = "प्रकाश, प्रकाशिकी, मानव नेत्र एवं ध्वनि तरंगें",
            topics = listOf(
                GeneralSciTopic(
                    "gs_3_t1", "Optics, Mirrors, Lenses & Eye Defects", "प्रकाश घटनाएँ, दर्पण-लेंस एवं दृष्टि दोष",
                    listOf(
                        "Speed of light in vacuum = 3 × 10⁸ m/s (Sun to Earth ≈ 8 min 20 sec). Transverse electromagnetic wave.",
                        "Total Internal Reflection (TIR): Diamond sparkle, Mirage, Optical fibre. Scattering (Rayleigh): Blue sky, red sunrise/sunset.",
                        "Concave Mirror: Shaving, dental, headlights, solar cooker. Convex Mirror: Vehicle rear-view (wider field, virtual erect).",
                        "Power of Lens (Dioptre, D) = 1 / f (in metres). Convex (+D) | Concave (−D).",
                        "Myopia (near-sighted): Concave lens | Hypermetropia (far-sighted): Convex lens | Presbyopia: Bifocal | Astigmatism: Cylindrical."
                    ),
                    listOf(
                        "निर्वात में प्रकाश की चाल = 3 × 10⁸ m/s (सूर्य से पृथ्वी ≈ 8 मिनट 20 सेकंड)। अनुप्रस्थ विद्युत-चुंबकीय तरंग।",
                        "पूर्ण आंतरिक परावर्तन (TIR): हीरे की चमक, मृगमरीचिका, ऑप्टिकल फाइबर। प्रकीर्णन: नीला आकाश, लाल सूर्योदय/सूर्यास्त।",
                        "अवतल दर्पण: शेविंग, दंत चिकित्सा, हेडलाइट, सोलर कुकर। उत्तल दर्पण: वाहन रियर-व्यू मिरर (विस्तृत क्षेत्र, सीधा आभासी)।",
                        "लेंस की क्षमता (डायोप्टर, D) = 1 / f (मीटर में)। उत्तल (+D) | अवतल (−D)।",
                        "निकट दृष्टि दोष (Myopia): अवतल लेंस | दूर दृष्टि (Hypermetropia): उत्तल | जरादृष्टि: द्विफोकसी | अबिंदुकता: बेलनाकार लेंस।"
                    )
                ),
                GeneralSciTopic(
                    "gs_3_t2", "Sound Waves, Echo, Sonar & Frequency Ranges", "ध्वनि तरंगें, प्रतिध्वनि, सोनार एवं आवृत्ति सीमा",
                    listOf(
                        "Sound is a longitudinal mechanical wave — CANNOT travel in vacuum. Speed: Solids > Liquids > Gases (332 m/s in air at 0°C).",
                        "Audible range: 20 Hz – 20,000 Hz | Infrasonic: < 20 Hz (elephants, earthquakes) | Ultrasonic: > 20 kHz (bats, SONAR, ECG/ultrasound).",
                        "Minimum distance for Echo = ~17 metres (persistence of hearing = 0.1 s). SONAR uses ultrasonic waves.",
                        "Pitch depends on Frequency | Loudness depends on Amplitude (unit: Decibel, dB). Normal talk ≈ 60 dB.",
                        "Doppler Effect: Apparent change in pitch/frequency due to relative motion (ambulance siren)."
                    ),
                    listOf(
                        "ध्वनि अनुदैर्ध्य यांत्रिक तरंग है — निर्वात में नहीं चलती। चाल: ठोस > द्रव > गैस (0°C वायु में 332 m/s)।",
                        "श्रव्य सीमा: 20 Hz – 20,000 Hz | अवश्रव्य: < 20 Hz (हाथी, भूकंप) | पराश्रव्य: > 20 kHz (चमगादड़, सोनार, अल्ट्रासाउंड)।",
                        "प्रतिध्वनि हेतु न्यूनतम दूरी ≈ 17 मीटर (ध्वनि का प्रभाव = 0.1 सेकंड)। SONAR में पराश्रव्य तरंगें प्रयुक्त होती हैं।",
                        "तारत्व (Pitch) आवृत्ति पर व प्रबलता (Loudness) आयाम पर निर्भर (इकाई: डेसिबल, dB)। सामान्य बातचीत ≈ 60 dB।",
                        "डॉपलर प्रभाव: सापेक्ष गति के कारण ध्वनि की आवृत्ति में आभासी परिवर्तन (एम्बुलेंस सायरन)।"
                    )
                )
            ),
            examTip = "Rainbow involves Refraction + Dispersion + Total Internal Reflection • Red light bends least, Violet bends most."
        ),
        GeneralSciUnit(
            id = "gs_4", unitNo = 4, subject = "Physics",
            titleEn = "Heat, Electricity, Magnetism & Nuclear Physics",
            titleHi = "ऊष्मा, विद्युत, चुंबकत्व एवं नाभिकीय भौतिकी",
            topics = listOf(
                GeneralSciTopic(
                    "gs_4_t1", "Temperature Scales, Heat Transfer & Electricity", "ताप पैमाने, ऊष्मा संचरण एवं विद्युत धारा",
                    listOf(
                        "Formula: C/5 = (F − 32)/9 = (K − 273.15)/5. −40°C = −40°F. Absolute zero = 0 K (−273.15°C).",
                        "Heat transfer: Conduction (solids), Convection (liquids/gases, sea breeze), Radiation (no medium, Sun).",
                        "Ohm's Law: V = IR | Electric Power: P = VI = I²R = V²/R | Heating effect: H = I²Rt (Joule's law).",
                        "Household wiring is Parallel (same voltage 220V, 50Hz AC in India). Fuse wire: Tin + Lead (low melting point, high resistance).",
                        "Best conductor of electricity: Silver > Copper > Aluminium. Filament of bulb: Tungsten (high MP ~3,400°C). Heater coil: Nichrome."
                    ),
                    listOf(
                        "सूत्र: C/5 = (F − 32)/9 = (K − 273.15)/5। −40°C = −40°F। परम शून्य = 0 K (−273.15°C)।",
                        "ऊष्मा संचरण: चालन (ठोस), संवहन (द्रव/गैस, समुद्री समीर), विकिरण (माध्यम नहीं, सूर्य)।",
                        "ओम का नियम: V = IR | शक्ति: P = VI = I²R = V²/R | ऊष्मा प्रभाव: H = I²Rt (जूल का नियम)।",
                        "घरेलू वायरिंग समांतर क्रम में (भारत: 220V, 50Hz AC)। फ्यूज तार: टिन + सीसा (कम गलनांक, उच्च प्रतिरोध)।",
                        "सर्वोत्तम चालक: चाँदी > ताँबा > एल्युमिनियम। बल्ब फिलामेंट: टंगस्टन (~3,400°C)। हीटर कॉइल: नाइक्रोम।"
                    )
                ),
                GeneralSciTopic(
                    "gs_4_t2", "Magnetism, Radioactivity & Nuclear Reactions", "चुंबकत्व, रेडियोधर्मिता एवं नाभिकीय अभिक्रियाएँ",
                    listOf(
                        "AC→DC: Rectifier (Diode) | DC→AC: Inverter | Step-up/down AC voltage: Transformer (mutual induction).",
                        "Radioactivity discovered by Henri Becquerel (unit: Becquerel/Curie). Marie & Pierre Curie isolated Radium & Polonium.",
                        "α-rays (He²⁺, high ionising, low penetration) | β-rays (electrons) | γ-rays (EM waves, highest penetration, no charge).",
                        "Nuclear Fission: Heavy nucleus splits (U-235, atom bomb, reactors). Moderator: Heavy water (D₂O) / Graphite. Control rods: Boron / Cadmium.",
                        "Nuclear Fusion: Light nuclei fuse (H→He in Sun & stars, Hydrogen bomb — huge energy)."
                    ),
                    listOf(
                        "AC→DC: रेक्टिफायर (डायोड) | DC→AC: इन्वर्टर | वोल्टेज बदलना: ट्रांसफार्मर (अन्योन्य प्रेरण)।",
                        "रेडियोधर्मिता खोजकर्ता: हेनरी बेकेरल (इकाई: बेकेरल/क्यूरी)। मैरी व पियरे क्यूरी: रेडियम व पोलोनियम।",
                        "α-किरणें (उच्च आयनन, कम वेधन) | β-किरणें (इलेक्ट्रॉन) | γ-किरणें (अधिकतम वेधन, आवेश रहित)।",
                        "नाभिकीय विखंडन: भारी नाभिक का टूटना (U-235, परमाणु बम, रिएक्टर)। मंदक: भारी जल (D₂O)/ग्रेफाइट। नियंत्रक छड़: बोरोन/कैडमियम।",
                        "नाभिकीय संलयन: हल्के नाभिकों का जुड़ना (सूर्य व तारे, हाइड्रोजन बम — अत्यधिक ऊर्जा)।"
                    )
                )
            ),
            examTip = "Water has maximum density (1 g/cm³) and minimum volume at 4°C — why lakes freeze only at the top."
        ),
        GeneralSciUnit(
            id = "gs_5", unitNo = 5, subject = "Chemistry",
            titleEn = "Atomic Structure, Periodic Table & Bonding",
            titleHi = "परमाणु संरचना, आवर्त सारणी एवं रासायनिक बंधन",
            topics = listOf(
                GeneralSciTopic(
                    "gs_5_t1", "Sub-Atomic Particles, Isotopes & Isobars", "मौलिक कण, समस्थानिक एवं समभारिक",
                    listOf(
                        "Electron (−, J.J. Thomson, 1897) | Proton (+, Goldstein/Rutherford) | Neutron (0, James Chadwick, 1932).",
                        "Atomic Number (Z) = Protons | Mass Number (A) = Protons + Neutrons. Nucleus discovered by Rutherford (gold foil).",
                        "Isotopes (same Z, diff A): C-12/C-14 (carbon dating), U-235 (fuel), Co-60 (cancer), I-131 (thyroid).",
                        "Isobars (same A, diff Z): Ar-40, K-40, Ca-40 | Isotones (same Neutrons).",
                        "Avogadro's Number = 6.022 × 10²³ particles/mol."
                    ),
                    listOf(
                        "इलेक्ट्रॉन (−, जे.जे. थॉमसन) | प्रोटॉन (+, गोल्डस्टीन/रदरफोर्ड) | न्यूट्रॉन (0, जेम्स चैडविक)।",
                        "परमाणु क्रमांक (Z) = प्रोटॉन | द्रव्यमान संख्या (A) = प्रोटॉन + न्यूट्रॉन। नाभिक खोजकर्ता: रदरफोर्ड।",
                        "समस्थानिक (समान Z, भिन्न A): C-14 (जीवाश्म आयु), U-235 (ईंधन), Co-60 (कैंसर), I-131 (थायरॉयड)।",
                        "समभारिक (समान A, भिन्न Z): Ar-40, K-40, Ca-40 | समन्यूट्रॉनिक (समान न्यूट्रॉन)।",
                        "अवोगाद्रो संख्या = 6.022 × 10²³ कण/मोल।"
                    )
                ),
                GeneralSciTopic(
                    "gs_5_t2", "Modern Periodic Table & Carbon Allotropes", "आधुनिक आवर्त सारणी एवं कार्बन के अपररूप",
                    listOf(
                        "Mendeleev grouped by atomic mass; Henry Moseley (1913) created Modern Periodic Table by atomic number (Z): 18 Groups, 7 Periods.",
                        "Most electronegative: Fluorine | Highest electron affinity: Chlorine | Lightest metal: Lithium | Densest element: Osmium.",
                        "Liquid at room temp: Mercury (metal) & Bromine (non-metal). Most abundant in Earth crust: Oxygen > Silicon > Aluminium.",
                        "Noble gases (Group 18): He, Ne, Ar, Kr, Xe, Rn (Radon is radioactive & absent in air).",
                        "Carbon Allotropes: Diamond (hardest, sp³ insulator), Graphite (lubricant, sp² conductor), Fullerene (C₆₀), Graphene."
                    ),
                    listOf(
                        "मेंडेलीफ (परमाणु भार) | हेनरी मोज़ले (1913, आधुनिक सारणी — परमाणु क्रमांक Z): 18 वर्ग, 7 आवर्त।",
                        "सर्वाधिक विद्युत ऋणात्मक: फ्लोरीन | सर्वाधिक इलेक्ट्रॉन बंधुता: क्लोरीन | सबसे हल्की धातु: लिथियम | सबसे भारी तत्व: ऑस्मियम।",
                        "कमरे के ताप पर द्रव: पारा (धातु), ब्रोमीन (अधातु)। भूपर्पटी पर सर्वाधिक: ऑक्सीजन > सिलिकॉन > एल्युमिनियम।",
                        "अक्रिय गैसें (वर्ग 18): He, Ne, Ar, Kr, Xe, Rn (रेडॉन रेडियोधर्मी, वायु में अनुपस्थित)।",
                        "कार्बन के अपररूप: हीरा (कठोरतम, कुचालक), ग्रेफाइट (स्नेहक, सुचालक), फुलरीन (C₆₀), ग्रैफीन।"
                    )
                )
            ),
            examTip = "PEN mnemonic = Proton (Goldstein/Rutherford), Electron (Thomson), Neutron (Chadwick) • Most abundant gas in air: N₂ (78%), O₂ (21%), Ar (0.93%), CO₂ (0.04%)."
        ),
        GeneralSciUnit(
            id = "gs_6", unitNo = 6, subject = "Chemistry",
            titleEn = "Acids, Bases, Salts, pH Scale & Alloys",
            titleHi = "अम्ल, क्षार, लवण, pH पैमाना एवं मिश्र धातुएँ",
            topics = listOf(
                GeneralSciTopic(
                    "gs_6_t1", "Acids, pH Values & Everyday Chemical Formulas", "अम्ल, pH मान एवं दैनिक जीवन के रासायनिक सूत्र",
                    listOf(
                        "Natural acids: Vinegar (Acetic), Lemon/Orange (Citric), Curd (Lactic), Tamarind/Grapes (Tartaric), Ant sting (Formic/Methanoic), Tomato (Oxalic).",
                        "pH values: Gastric juice 1.2–2 | Lemon 2.2 | Vinegar 3 | Rain 5.6 (acid rain < 5.6) | Pure water 7 | Blood 7.35–7.45 | Sea water 8.4 | Milk of Magnesia 10.",
                        "Aqua Regia (Royal water) = 3 HCl : 1 HNO₃ (dissolves gold & platinum).",
                        "Baking Soda: NaHCO₃ | Washing Soda: Na₂CO₃·10H₂O | Bleaching Powder: CaOCl₂ | Plaster of Paris: CaSO₄·½H₂O.",
                        "Gypsum: CaSO₄·2H₂O | Quicklime: CaO | Slaked Lime: Ca(OH)₂ | Laughing Gas: N₂O | Dry Ice: Solid CO₂."
                    ),
                    listOf(
                        "प्राकृतिक अम्ल: सिरका (एसीटिक), नींबू (सिट्रिक), दही (लैक्टिक), इमली (टार्टरिक), चींटी डंक (फॉर्मिक), टमाटर (ऑक्सालिक)।",
                        "pH मान: जठर रस 1.2–2 | नींबू 2.2 | अम्लीय वर्षा < 5.6 | शुद्ध जल 7 | रक्त 7.4 | मिल्क ऑफ मैग्नीशिया 10।",
                        "अम्लराज (Aqua Regia) = 3 भाग सांद्र HCl + 1 भाग सांद्र HNO₃ (सोना-प्लैटिनम घोलता है)।",
                        "बेकिंग सोडा: NaHCO₃ | धावन सोडा: Na₂CO₃·10H₂O | विरंजक चूर्ण: CaOCl₂ | POP: CaSO₄·½H₂O।",
                        "जिप्सम: CaSO₄·2H₂O | बिना बुझा चूना: CaO | बुझा चूना: Ca(OH)₂ | हँसाने वाली गैस: N₂O | शुष्क बर्फ: ठोस CO₂।"
                    )
                ),
                GeneralSciTopic(
                    "gs_6_t2", "Metals, Ores & Important Alloys", "धातुएँ, प्रमुख अयस्क एवं मिश्र धातुएँ",
                    listOf(
                        "Key Ores: Bauxite (Al), Haematite/Magnetite (Fe), Galena (Pb), Cinnabar (Hg), Pitchblende (U), Calamine (Zn), Copper Pyrites (Cu).",
                        "Brass = Cu + Zn | Bronze = Cu + Sn | German Silver = Cu + Zn + Ni (0% silver!) | Solder = Pb + Sn.",
                        "Stainless Steel = Fe + Cr + Ni + C | Duralumin (aircraft) = Al + Cu + Mg + Mn | Nichrome = Ni + Cr + Fe.",
                        "Galvanisation coats iron with Zinc (Zn) to stop rusting. Amalgam always contains Mercury (Hg).",
                        "Sodium & Potassium stored in Kerosene oil; White Phosphorus stored in water."
                    ),
                    listOf(
                        "प्रमुख अयस्क: बॉक्साइट (Al), हेमेटाइट (Fe), गैलेना (Pb), सिनेबार (Hg), पिचब्लेंड (U), कैलामाइन (Zn)।",
                        "पीतल = Cu + Zn | काँसा = Cu + Sn | जर्मन सिल्वर = Cu + Zn + Ni (0% चाँदी!) | सोल्डर = Pb + Sn।",
                        "स्टेनलेस स्टील = Fe + Cr + Ni + C | ड्यूरालुमिन (विमान) = Al + Cu + Mg + Mn | नाइक्रोम = Ni + Cr + Fe।",
                        "गैल्वनीकरण: लोहे पर जस्ते (Zn) की परत। अमलगम में पारा (Hg) अनिवार्य होता है।",
                        "सोडियम व पोटैशियम को मिट्टी के तेल (केरोसिन) में व श्वेत फॉस्फोरस को जल में रखते हैं।"
                    )
                )
            ),
            examTip = "Brass (पीतल) = 'पिताजी' (पीतल = ताँबा + जिंक) • Bronze = ताँबा + टिन • Bleaching powder smells of Chlorine."
        ),
        GeneralSciUnit(
            id = "gs_7", unitNo = 7, subject = "Chemistry",
            titleEn = "Everyday Chemistry, Gases, Polymers & Fuels",
            titleHi = "दैनिक रसायन, गैसें, बहुलक एवं ईंधन",
            topics = listOf(
                GeneralSciTopic(
                    "gs_7_t1", "Gases, Fuels & Water Hardness", "प्रमुख गैसें, ईंधन एवं जल की कठोरता",
                    listOf(
                        "LPG: Butane + Propane (smell added via Ethyl Mercaptan). CNG & Biogas/Marsh gas: Methane (CH₄).",
                        "Producer gas: CO + N₂ | Water gas: CO + H₂ | Tear gas: Chloropicrin | Bhopal Gas (1984): Methyl Isocyanate (MIC).",
                        "Permanent hardness of water (Ca/Mg chlorides & sulphates): removed by Washing soda/Permutit. Temporary (bicarbonates): boiling.",
                        "Greenhouse gases: CO₂, CH₄, N₂O, CFCs, Ozone, Water vapour. Ozone depletion: CFCs/Freons (Montreal Protocol, 1987)."
                    ),
                    listOf(
                        "LPG: ब्यूटेन + प्रोपेन (गंध हेतु एथिल मर्केप्टन)। CNG व गोबर/मार्श गैस: मीथेन (CH₄)।",
                        "प्रोड्यूसर गैस: CO + N₂ | वाटर गैस: CO + H₂ | अश्रु गैस: क्लोरोपिक्रिन | भोपाल गैस (1984): मिथाइल आइसोसाइनेट (MIC)।",
                        "स्थायी कठोरता (Ca/Mg क्लोराइड व सल्फेट): धावन सोडा/पर्म्यूटिट से। अस्थायी (बाइकार्बोनेट): उबालने से।",
                        "ग्रीनहाउस गैसें: CO₂, CH₄, N₂O, CFCs, ओज़ोन, जलवाष्प। ओज़ोन क्षरण: CFC (मॉन्ट्रियल प्रोटोकॉल, 1987)।"
                    )
                ),
                GeneralSciTopic(
                    "gs_7_t2", "Polymers, Glass & Common Uses", "बहुलक, काँच के प्रकार एवं प्रमुख उपयोग",
                    listOf(
                        "Natural rubber monomer: Isoprene (Vulcanisation adds Sulphur). Teflon (non-stick): PTFE.",
                        "Bakelite (thermosetting switches): Phenol + Formaldehyde. First synthetic fibre: Nylon-6,6.",
                        "Silver Iodide (AgI): Artificial rain | Silver Bromide (AgBr): Photography | Silver Nitrate (AgNO₃): Voter ink.",
                        "Borosilicate/Pyrex glass: Labware (heat resistant) | Flint glass: Optical lenses | Crookes glass: UV sunglasses."
                    ),
                    listOf(
                        "प्राकृतिक रबर एकलक: आइसोप्रीन (वल्कनीकरण में सल्फर)। टेफ्लॉन (नॉन-स्टिक): PTFE।",
                        "बैकेलाइट (स्विच, थर्मोसेटिंग): फिनॉल + फॉर्मेल्डिहाइड। प्रथम कृत्रिम रेशा: नायलॉन-6,6।",
                        "सिल्वर आयोडाइड (AgI): कृत्रिम वर्षा | सिल्वर ब्रोमाइड (AgBr): फोटोग्राफी | सिल्वर नाइट्रेट (AgNO₃): मतदाता स्याही।",
                        "पायरेक्स काँच: प्रयोगशाला उपकरण | फ्लिंट काँच: लेंस | क्रुक्स काँच: धूप के चश्मे (UV रोकता है)।"
                    )
                )
            ),
            examTip = "AgI (Rain), AgBr (Photo), AgNO₃ (Voter Ink) — trio asked in almost every CET/SSC/RRB exam."
        ),
        GeneralSciUnit(
            id = "gs_8", unitNo = 8, subject = "Biology",
            titleEn = "Cell, Tissues, Genetics & Blood Groups",
            titleHi = "कोशिका, ऊतक, आनुवंशिकी एवं रक्त समूह",
            topics = listOf(
                GeneralSciTopic(
                    "gs_8_t1", "Cell Organelles & Division", "कोशिकांग एवं कोशिका विभाजन",
                    listOf(
                        "Cell discovered by Robert Hooke (1665, dead cork); Living cell: Antonie van Leeuwenhoek. Cell Theory: Schleiden & Schwann.",
                        "Powerhouse: Mitochondria (ATP) | Protein factory: Ribosome | Suicide bag: Lysosome | Traffic police: Golgi body.",
                        "Control centre: Nucleus (Robert Brown) | Kitchen of plant cell: Chloroplast (Mg in chlorophyll) | Plant cell wall: Cellulose.",
                        "Mitosis (growth, 2 identical cells) | Meiosis (gametes, 4 haploid cells). Longest cell: Neuron | Largest single cell: Ostrich egg."
                    ),
                    listOf(
                        "कोशिका खोज: रॉबर्ट हुक (1665, मृत); जीवित कोशिका: ल्यूवेनहॉक। कोशिका सिद्धांत: श्लाइडेन व श्वान।",
                        "पावरहाउस: माइटोकॉन्ड्रिया (ATP) | प्रोटीन फैक्ट्री: राइबोसोम | आत्मघाती थैली: लाइसोसोम | यातायात प्रबंधक: गॉल्जीकाय।",
                        "नियंत्रण केंद्र: केंद्रक (रॉबर्ट ब्राउन) | रसोईघर: हरित लवक (क्लोरोफिल में Mg) | पादप भित्ति: सेलुलोज़।",
                        "समसूत्री (वृद्धि, 2 कोशिकाएँ) | अर्धसूत्री (युग्मक, 4 कोशिकाएँ)। सबसे लंबी कोशिका: न्यूरॉन | सबसे बड़ी: शुतुरमुर्ग का अंडा।"
                    )
                ),
                GeneralSciTopic(
                    "gs_8_t2", "DNA, RNA, Plant Tissues & Blood Groups", "DNA, RNA, पादप ऊतक एवं रक्त समूह",
                    listOf(
                        "DNA double helix (Watson & Crick, 1953): Sugar deoxyribose, bases A–T, G–C. RNA: Ribose, Uracil (U) replaces Thymine.",
                        "Humans have 46 chromosomes (23 pairs: 22 autosomes + 1 sex pair XX/XY). Father of Genetics: Gregor Mendel (pea plant).",
                        "Plant vascular tissue: Xylem (water/minerals, unidirectional) | Phloem (food, bidirectional).",
                        "ABO blood groups (Karl Landsteiner) | Rh factor (Landsteiner & Wiener). Universal Donor: O− | Universal Acceptor: AB+."
                    ),
                    listOf(
                        "DNA द्विकुंडलित (वॉटसन-क्रिक, 1953): A–T, G–C। RNA में थाइमिन के स्थान पर यूरेसिल (U)।",
                        "मनुष्य में 46 गुणसूत्र (23 जोड़े: 22 कायिक + 1 लिंग XX/XY)। आनुवंशिकी के जनक: ग्रेगर मेंडल (मटर)।",
                        "पादप संवहन ऊतक: जाइलम (जल/खनिज, एकदिशीय) | फ्लोएम (भोजन, द्विदिशीय)।",
                        "ABO रक्त समूह (कार्ल लैंडस्टीनर) | Rh कारक (लैंडस्टीनर व वीनर)। सर्वदाता: O− | सर्वग्राही: AB+।"
                    )
                )
            ),
            examTip = "Chlorophyll contains Magnesium (Mg); Haemoglobin contains Iron (Fe); Vitamin B12 contains Cobalt (Co)."
        ),
        GeneralSciUnit(
            id = "gs_9", unitNo = 9, subject = "Biology",
            titleEn = "Human Body Systems, Hormones & Skeleton",
            titleHi = "मानव शरीर तंत्र, हार्मोन एवं कंकाल",
            topics = listOf(
                GeneralSciTopic(
                    "gs_9_t1", "Digestive, Circulatory, Excretory & Nervous", "पाचन, परिसंचरण, उत्सर्जन एवं तंत्रिका तंत्र",
                    listOf(
                        "Digestion starts in Mouth (Salivary Amylase/Ptyalin). Gastric juice: HCl + Pepsin. Bile (made in Liver, stored in Gallbladder) emulsifies fat.",
                        "Human Heart: 4 chambers | Normal BP: 120/80 mmHg | Pulse: 72/min | RBC life: 120 days (graveyard: Spleen).",
                        "Functional unit of Kidney: Nephron | Lung unit: Alveoli | Nervous unit: Neuron.",
                        "Brain: Cerebrum (memory/thinking), Cerebellum (balance), Medulla oblongata (breathing/heartbeat, involuntary)."
                    ),
                    listOf(
                        "पाचन मुख से शुरू (टायलिन/एमाइलेज़)। जठर रस: HCl + पेप्सिन। पित्त (यकृत में निर्मित, पित्ताशय में संचित) वसा पायसीकरण करता है।",
                        "मानव हृदय: 4 कक्ष | सामान्य रक्तचाप: 120/80 mmHg | RBC आयु: 120 दिन (कब्रिस्तान: प्लीहा/Spleen)।",
                        "वृक्क (किडनी) की इकाई: नेफ्रॉन | फेफड़े: एल्वियोली | तंत्रिका तंत्र: न्यूरॉन।",
                        "मस्तिष्क: सेरीब्रम (स्मृति/बुद्धि), सेरीबेलम (संतुलन), मेडुला ऑब्लोंगाटा (श्वसन/हृदय गति नियंत्रण)।"
                    )
                ),
                GeneralSciTopic(
                    "gs_9_t2", "Endocrine Glands, Hormones & Bones", "अंतःस्रावी ग्रंथियाँ, हार्मोन एवं अस्थियाँ",
                    listOf(
                        "Master gland: Pituitary (Growth hormone). Largest gland: Liver. Mixed gland: Pancreas (Insulin β-cells, Glucagon α-cells).",
                        "Thyroid: Thyroxine (needs Iodine → Goitre). Adrenal: Adrenaline ('Fight or Flight'). Pineal: Melatonin (sleep).",
                        "Adult skeleton: 206 bones (Newborn ~300). Longest/strongest: Femur (thigh). Smallest: Stapes (ear).",
                        "Largest external organ: Skin | Hardest substance: Tooth Enamel (Calcium phosphate)."
                    ),
                    listOf(
                        "मास्टर ग्रंथि: पीयूष/पिट्यूटरी। सबसे बड़ी ग्रंथि: यकृत (Liver)। मिश्रित ग्रंथि: अग्न्याशय (इंसुलिन, ग्लूकैगन)।",
                        "थायरॉयड: थायरॉक्सिन (आयोडीन → घेंघा)। एड्रिनल: एड्रिनेलिन ('लड़ो या उड़ो')। पीनियल: मेलाटोनिन।",
                        "वयस्क कंकाल: 206 हड्डियाँ (शिशु ~300)। सबसे लंबी: फीमर (जाँघ)। सबसे छोटी: स्टेपीज़ (कान)।",
                        "सबसे बड़ा अंग: त्वचा | सबसे कठोर पदार्थ: दाँत का इनेमल।"
                    )
                )
            ),
            examTip = "Blood is a fluid connective tissue (~5–6 L in adults, 7–8% body weight). Platelets + Vitamin K help blood clotting."
        ),
        GeneralSciUnit(
            id = "gs_10", unitNo = 10, subject = "Biology",
            titleEn = "Vitamins, Nutrition & Human Diseases",
            titleHi = "विटामिन, पोषण एवं प्रमुख मानव रोग",
            topics = listOf(
                GeneralSciTopic(
                    "gs_10_t1", "Vitamins, Chemical Names & Deficiency", "विटामिन, रासायनिक नाम एवं कमी से होने वाले रोग",
                    listOf(
                        "Fat-soluble: A, D, E, K ('KEDA') | Water-soluble: B-complex, C ('WBC').",
                        "A (Retinol): Night blindness/Xerophthalmia | D (Calciferol): Rickets/Osteomalacia | E (Tocopherol): Sterility | K (Phylloquinone): Delayed clotting.",
                        "B1 (Thiamine): Beri-beri | B2 (Riboflavin): Cheilosis | B3 (Niacin): Pellagra | B9 (Folic acid) & B12 (Cyanocobalamin): Anaemia.",
                        "C (Ascorbic acid): Scurvy (bleeding gums; destroyed by heat). Minerals: Fe (Anaemia), I (Goitre), Ca (Osteoporosis)."
                    ),
                    listOf(
                        "वसा में घुलनशील: A, D, E, K | जल में घुलनशील: B-कॉम्प्लेक्स एवं C।",
                        "A (रेटिनॉल): रतौंधी | D (कैल्सीफेरॉल): रिकेट्स | E (टोकोफेरॉल): बाँझपन | K (फिलोक्विनोन): रक्त का थक्का न बनना।",
                        "B1 (थायमिन): बेरी-बेरी | B3 (नियासिन): पेलाग्रा | B9/B12 (सायनोकोबालामीन): एनीमिया।",
                        "C (एस्कॉर्बिक अम्ल): स्कर्वी (मसूड़ों से खून)। खनिज: Fe (एनीमिया), I (घेंघा), Ca (हड्डियाँ कमजोर)।"
                    )
                ),
                GeneralSciTopic(
                    "gs_10_t2", "Diseases by Pathogen & Vectors", "रोगजनक के अनुसार प्रमुख रोग एवं वाहक",
                    listOf(
                        "Bacterial: TB (BCG vaccine), Cholera, Typhoid (Widal test), Tetanus, Plague, Leprosy, Diphtheria, Pertussis.",
                        "Viral: Polio, Measles, Dengue (Aedes), Chikungunya, AIDS (HIV — ELISA test), Rabies (dog bite), Hepatitis, COVID-19.",
                        "Protozoan: Malaria (Plasmodium, female Anopheles, Quinine/Artemisinin), Kala-azar (Sandfly), Sleeping sickness (Tsetse fly).",
                        "Fungal: Ringworm, Athlete's foot, Asthma (Aspergillus). Genetic: Haemophilia, Colour blindness, Down syndrome (Trisomy 21)."
                    ),
                    listOf(
                        "जीवाणु (Bacterial): टीबी (BCG), हैज़ा, टाइफाइड (विडाल टेस्ट), टिटनेस, प्लेग, कुष्ठ रोग, डिप्थीरिया।",
                        "विषाणु (Viral): पोलियो, खसरा, डेंगू (एडीज़ मच्छर), एड्स (HIV — ELISA), रेबीज़, हेपेटाइटिस, कोविड-19।",
                        "प्रोटोज़ोआ: मलेरिया (मादा एनोफिलीज़, प्लाज़्मोडियम), काला-अजार (सैंडफ्लाई), निद्रा रोग (सी-सी मक्खी)।",
                        "कवक (Fungal): दाद, एथलीट फुट। आनुवंशिक: हीमोफीलिया, वर्णांधता, डाउन सिंड्रोम (ट्राइसोमी 21)।"
                    )
                )
            ),
            examTip = "DPT vaccine = Diphtheria, Pertussis, Tetanus • MMR = Measles, Mumps, Rubella • ORS combats dehydration."
        ),
        GeneralSciUnit(
            id = "gs_11", unitNo = 11, subject = "Biology",
            titleEn = "Plant Kingdom, Photosynthesis & Ecology",
            titleHi = "पादप जगत, प्रकाश संश्लेषण एवं पारिस्थितिकी",
            topics = listOf(
                GeneralSciTopic(
                    "gs_11_t1", "Photosynthesis & Plant Hormones", "प्रकाश संश्लेषण एवं पादप हार्मोन",
                    listOf(
                        "6CO₂ + 12H₂O → C₆H₁₂O₆ + 6O₂ + 6H₂O (Chlorophyll + Sunlight). Oxygen comes from water photolysis; max in Red light.",
                        "Auxin (phototropism, cell elongation) | Gibberellin (stem growth, seed germination) | Cytokinin (cell division).",
                        "Abscisic Acid / ABA (stress hormone, inhibits growth, closes stomata) | Ethylene (gaseous hormone — fruit ripening).",
                        "Artificial fruit ripening: Calcium Carbide / Ethephon. Insectivorous plants (Pitcher plant) eat insects for Nitrogen."
                    ),
                    listOf(
                        "6CO₂ + 12H₂O → C₆H₁₂O₆ + 6O₂ + 6H₂O। ऑक्सीजन जल के अपघटन से बनती है; सर्वाधिक दर लाल प्रकाश में।",
                        "ऑक्सिन (शीर्ष वृद्धि) | जिबरेलिन (तने की वृद्धि, अंकुरण) | साइटोकाइनिन (कोशिका विभाजन)।",
                        "एब्सिसिक एसिड/ABA (वृद्धि रोधक, रंध्र बंद करना) | एथिलीन (गैसीय हार्मोन — फल पकाने वाला)।",
                        "कृत्रिम रूप से फल पकाना: कैल्शियम कार्बाइड/एथेफोन। कीटभक्षी पौधे (घटपर्णी) नाइट्रोजन हेतु कीट खाते हैं।"
                    )
                ),
                GeneralSciTopic(
                    "gs_11_t2", "Ecosystem, Food Chain & Biodiversity", "पारिस्थितिकी तंत्र, खाद्य श्रृंखला एवं जैव विविधता",
                    listOf(
                        "Term 'Ecosystem': A.G. Tansley (1935) | 'Ecology': Ernst Haeckel. Lindeman's 10% Law: only 10% energy transfers per trophic level.",
                        "Lichen (Algae + Fungi symbiosis) is a natural SO₂ air-pollution indicator. Mycorrhiza = Fungi + Roots.",
                        "Ozone layer lies in Stratosphere (unit: Dobson Unit). Minamata disease: Mercury | Itai-Itai: Cadmium | Blue Baby: Nitrate.",
                        "India has 4 Biodiversity Hotspots: Himalayas, Western Ghats, Indo-Burma, Sundaland (Nicobar)."
                    ),
                    listOf(
                        "'पारिस्थितिकी तंत्र' शब्द: ए.जी. टैन्सले (1935) | 'पारिस्थितिकी': अर्न्स्ट हेकल। लिंडेमैन का 10% ऊर्जा नियम।",
                        "लाइकेन (शैवाल + कवक) वायु प्रदूषण (SO₂) का प्राकृतिक सूचक है।",
                        "ओज़ोन परत समताप मंडल में (इकाई: डॉबसन)। मिनामाता: पारा (Hg) | इटाई-इटाई: कैडमियम | ब्लू बेबी: नाइट्रेट।",
                        "भारत के 4 जैव विविधता हॉटस्पॉट: हिमालय, पश्चिमी घाट, इंडो-बर्मा, सुंडालैंड (निकोबार)।"
                    )
                )
            ),
            examTip = "Chipko Movement (1973, Uttarakhand — Sunderlal Bahuguna) • Silent Valley Movement (Kerala) • Project Tiger (1973)."
        ),
        GeneralSciUnit(
            id = "gs_12", unitNo = 12, subject = "Tech",
            titleEn = "Biotech, Space Milestones & Famous Scientists",
            titleHi = "जैव प्रौद्योगिकी, अंतरिक्ष एवं प्रमुख वैज्ञानिक",
            topics = listOf(
                GeneralSciTopic(
                    "gs_12_t1", "Biotechnology & India's Space–Nuclear Milestones", "जैव प्रौद्योगिकी एवं भारत की अंतरिक्ष-परमाणु उपलब्धियाँ",
                    listOf(
                        "CRISPR-Cas9: Gene editing ('molecular scissors'). First cloned mammal: Dolly sheep (1996, Ian Wilmut). Bt Cotton: Bacillus thuringiensis.",
                        "First Indian satellite: Aryabhata (1975) | First lunar mission: Chandrayaan-1 (2008) | Mars: Mangalyaan/MOM (2013).",
                        "Chandrayaan-3 (23 Aug 2023): First soft landing near lunar south pole (Shiv Shakti Point; National Space Day).",
                        "Aditya-L1 (Solar mission, Lagrange-1) | Gaganyaan (human spaceflight) | Pokhran-I (1974 Smiling Buddha) & II (1998 Shakti)."
                    ),
                    listOf(
                        "CRISPR-Cas9: जीन संपादन ('आण्विक कैंची')। प्रथम क्लोन स्तनधारी: डॉली भेड़ (1996)। Bt कॉटन: बैसिलस थुरिंजिएंसिस।",
                        "प्रथम भारतीय उपग्रह: आर्यभट्ट (1975) | चंद्रयान-1 (2008) | मंगलयान/MOM (2013)।",
                        "चंद्रयान-3 (23 अगस्त 2023): चंद्रमा के दक्षिणी ध्रुव पर प्रथम सफल लैंडिंग (शिव शक्ति पॉइंट; राष्ट्रीय अंतरिक्ष दिवस)।",
                        "आदित्य-L1 (सूर्य मिशन) | गगनयान (मानव मिशन) | पोखरण-I (1974, स्माइलिंग बुद्धा) व II (1998, ऑपरेशन शक्ति)।"
                    )
                ),
                GeneralSciTopic(
                    "gs_12_t2", "Inventions & Indian Nobel/Iconic Scientists", "महत्वपूर्ण आविष्कार एवं भारतीय वैज्ञानिक",
                    listOf(
                        "Penicillin: Alexander Fleming | Smallpox vaccine: Edward Jenner | Polio vaccine: Jonas Salk (oral: Albert Sabin).",
                        "Telephone: Graham Bell | Dynamite: Alfred Nobel | X-ray: W.C. Röntgen | Electron microscope: Knoll & Ruska.",
                        "C.V. Raman: Raman Effect (Nobel Physics 1930; 28 Feb = National Science Day).",
                        "Har Gobind Khorana (Genetic code, Nobel 1968) | S. Chandrasekhar (Black holes, 1983) | V. Ramakrishnan (Ribosome, 2009) | J.C. Bose (Crescograph)."
                    ),
                    listOf(
                        "पेनिसिलिन: अलेक्जेंडर फ्लेमिंग | चेचक टीका: एडवर्ड जेनर | पोलियो टीका: जोनास साल्क (ओरल: अल्बर्ट साबिन)।",
                        "टेलीफोन: ग्राहम बेल | डायनामाइट: अल्फ्रेड नोबेल | एक्स-रे: डब्ल्यू.सी. रॉन्टजन।",
                        "सी.वी. रमन: रमन प्रभाव (भौतिकी नोबेल 1930; 28 फरवरी = राष्ट्रीय विज्ञान दिवस)।",
                        "हरगोबिंद खुराना (आनुवंशिक कूट, 1968) | एस. चंद्रशेखर (1983) | वी. रामकृष्णन (2009) | जे.सी. बोस (क्रेस्कोग्राफ)।"
                    )
                )
            ),
            examTip = "National Science Day = 28 February (Raman Effect discovery, 1928) • Missile Man of India = Dr. A.P.J. Abdul Kalam."
        )
    )

    val practiceMcqs: List<BilingualMcq> = listOf(
        BilingualMcq("gsq_1", "General Science", "Which is the largest unit used to measure astronomical distances?", "खगोलीय दूरी मापने की सबसे बड़ी इकाई कौन-सी है?", listOf("Light Year", "Parsec", "Astronomical Unit", "Nautical Mile"), 1, "1 Parsec = 3.26 Light Years.", "1 पारसेक = 3.26 प्रकाश वर्ष।"),
        BilingualMcq("gsq_2", "General Science", "At which temperature do Celsius and Fahrenheit scales read the same?", "किस तापमान पर सेल्सियस और फारेनहाइट पैमाने का मान समान होता है?", listOf("0°", "−40°", "−32°", "100°"), 1, "−40°C = −40°F.", "−40°C = −40°F।"),
        BilingualMcq("gsq_3", "General Science", "Which lens corrects Myopia (near-sightedness)?", "निकट दृष्टि दोष (Myopia) के निवारण हेतु किस लेंस का उपयोग होता है?", listOf("Convex", "Concave", "Cylindrical", "Bifocal"), 1, "Concave (diverging) lens corrects Myopia.", "अवतल लेंस निकट दृष्टि दोष दूर करता है।"),
        BilingualMcq("gsq_4", "General Science", "Minimum distance required to hear a distinct echo in air is roughly:", "स्पष्ट प्रतिध्वनि सुनने के लिए न्यूनतम दूरी लगभग कितनी होती है?", listOf("10 m", "17 m", "34 m", "50 m"), 1, "v×0.1/2 ≈ 340×0.1/2 = 17 m.", "340×0.1/2 ≈ 17 मीटर।"),
        BilingualMcq("gsq_5", "General Science", "Which acid is naturally found in ant stings?", "चींटी के डंक में कौन-सा अम्ल पाया जाता है?", listOf("Acetic Acid", "Citric Acid", "Formic Acid", "Lactic Acid"), 2, "Formic (Methanoic) acid.", "फॉर्मिक (मेथेनोइक) अम्ल।"),
        BilingualMcq("gsq_6", "General Science", "Which alloy contains NO silver?", "निम्न में से किस मिश्र धातु में चाँदी बिल्कुल नहीं होती?", listOf("Sterling Silver", "German Silver", "Coin Silver", "Britannia Silver"), 1, "German Silver = Cu + Zn + Ni.", "जर्मन सिल्वर = Cu + Zn + Ni (0% चाँदी)।"),
        BilingualMcq("gsq_7", "General Science", "Chemical formula of Plaster of Paris is:", "प्लास्टर ऑफ पेरिस (POP) का रासायनिक सूत्र है:", listOf("CaSO₄·2H₂O", "CaSO₄·½H₂O", "NaHCO₃", "CaOCl₂"), 1, "Calcium sulphate hemihydrate.", "कैल्शियम सल्फेट हेमीहाइड्रेट।"),
        BilingualMcq("gsq_8", "General Science", "Which chemical is used for artificial rain (cloud seeding)?", "कृत्रिम वर्षा के लिए किस रसायन का उपयोग होता है?", listOf("Silver Bromide", "Silver Iodide", "Silver Nitrate", "Sodium Chloride"), 1, "Silver Iodide (AgI).", "सिल्वर आयोडाइड (AgI)।"),
        BilingualMcq("gsq_9", "General Science", "Which cell organelle is called the 'Suicide Bag'?", "किस कोशिकांग को 'आत्मघाती थैली' कहा जाता है?", listOf("Ribosome", "Mitochondria", "Lysosome", "Golgi Body"), 2, "Lysosome holds digestive enzymes.", "लाइसोसोम में पाचक एंजाइम होते हैं।"),
        BilingualMcq("gsq_10", "General Science", "Which blood group is the Universal Donor?", "कौन-सा रक्त समूह सर्वदाता (Universal Donor) कहलाता है?", listOf("AB+", "AB−", "O+", "O−"), 3, "O− lacks A, B and Rh antigens.", "O− में A, B व Rh एंटीजन नहीं होते।"),
        BilingualMcq("gsq_11", "General Science", "Which vitamin is essential for blood clotting?", "रक्त का थक्का बनाने के लिए कौन-सा विटामिन आवश्यक है?", listOf("Vitamin A", "Vitamin C", "Vitamin D", "Vitamin K"), 3, "Vitamin K (Phylloquinone).", "विटामिन K (फिलोक्विनोन)।"),
        BilingualMcq("gsq_12", "General Science", "Deficiency of which mineral causes Goitre?", "किस खनिज की कमी से घेंघा (Goitre) रोग होता है?", listOf("Iron", "Iodine", "Calcium", "Cobalt"), 1, "Iodine deficiency enlarges thyroid.", "आयोडीन की कमी से थायरॉयड बढ़ जाता है।"),
        BilingualMcq("gsq_13", "General Science", "Which gaseous plant hormone helps in fruit ripening?", "फलों को पकाने वाला गैसीय पादप हार्मोन कौन-सा है?", listOf("Auxin", "Gibberellin", "Cytokinin", "Ethylene"), 3, "Ethylene is the ripening hormone.", "एथिलीन फल पकाने वाला हार्मोन है।"),
        BilingualMcq("gsq_14", "General Science", "Minamata disease is caused by pollution of:", "मिनामाता रोग किस तत्व के प्रदूषण से होता है?", listOf("Cadmium", "Lead", "Mercury", "Arsenic"), 2, "Mercury (Hg) poisoning.", "पारा (Hg) विषाक्तता से।"),
        BilingualMcq("gsq_15", "General Science", "National Science Day (28 Feb) commemorates the discovery of:", "राष्ट्रीय विज्ञान दिवस (28 फरवरी) किस खोज की स्मृति में मनाया जाता है?", listOf("Radioactivity", "Raman Effect", "Penicillin", "Crescograph"), 1, "C.V. Raman's Raman Effect (1928).", "सी.वी. रमन का रमन प्रभाव (1928)।")
    )
}
