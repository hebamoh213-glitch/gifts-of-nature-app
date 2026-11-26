package com.example.data

enum class MineralVisual {
    GOLD,
    DIAMOND,
    COPPER,
    IRON,
    MINERAL_RESOURCES,
    ELECTRICAL_WIRES,
    MINERS,
    COINS,
    TOOLS,
    PIPES,
    NON_RENEWABLE,
    RING,
    AIRPLANE,
    HIDDEN_TREASURES,
    MATERIALS,
    SHIP,
    BRIDGE,
    EASTERN_DESERT,
    SPARKLE
}

enum class Lesson2VocabCategory(val title: String, val arabicTitle: String) {
    KEY_VOCABULARY("Key Vocabulary", "المفردات الأساسية"),
    ADJECTIVES("Adjectives", "الصفات"),
    MINERALS("Minerals", "المعادن"),
    EXTRA_VOCABULARY("Extra Vocabulary", "مفردات إضافية")
}

data class Lesson2VocabItem(
    val id: String,
    val word: String,
    val arabic: String,
    val category: Lesson2VocabCategory,
    val visual: MineralVisual,
    val example: String
)

data class VerbFormItem(
    val present: String,
    val past: String,
    val arabic: String,
    val isRegular: Boolean
)

data class ExpressionItem(
    val phrase: String,
    val arabic: String
)

data class ReadingParagraph(
    val index: Int,
    val text: String,
    val visual: MineralVisual,
    val caption: String,
    val highlightedWords: List<String>
)

data class ComparativeExample(
    val base: String,
    val comparative: String,
    val note: String
)

object Lesson2Data {

    const val WARM_UP_QUESTION = "What is jewelry made of?"
    const val WARM_UP_QUESTION_AR = "ممَّ تُصنع المجوهرات؟"

    val sectionIds = listOf(
        "warmup",
        "vocabulary",
        "reading",
        "grammar",
        "practice",
        "homework",
        "final_test"
    )

    // Warm-up exploration showcase items
    val warmUpShowcases = listOf(
        Triple("Gold Rings & Jewelry", "خواتم ومجوهرات ذهبية", MineralVisual.RING to "Gold is soft, shiny, and easy to shape, so people use it for rings, coins, and jewelry."),
        Triple("Rare Diamonds", "الألماس النادر", MineralVisual.DIAMOND to "Diamond is a sparkling, rare mineral — even more valuable than gold!"),
        Triple("Strong Copper", "النحاس القوي", MineralVisual.COPPER to "Copper is a strong metal used for electrical wires, pipes, and tools."),
        Triple("Super Strong Iron", "الحديد القوي جداً", MineralVisual.IRON to "Iron is super strong! It helps make cars, ships, airplanes, and bridges.")
    )

    val vocabulary: List<Lesson2VocabItem> = listOf(
        // KEY VOCABULARY
        Lesson2VocabItem("l2_v1", "Mineral resources", "موارد معدنية", Lesson2VocabCategory.KEY_VOCABULARY, MineralVisual.MINERAL_RESOURCES, "Under the earth, we find precious mineral resources."),
        Lesson2VocabItem("l2_v2", "Electrical wires", "أسلاك كهربائية", Lesson2VocabCategory.KEY_VOCABULARY, MineralVisual.ELECTRICAL_WIRES, "We use copper for electrical wires."),
        Lesson2VocabItem("l2_v3", "Miners", "عمال المناجم", Lesson2VocabCategory.KEY_VOCABULARY, MineralVisual.MINERS, "To get minerals, miners dig deep into the ground."),
        Lesson2VocabItem("l2_v4", "Coins", "عملات معدنية", Lesson2VocabCategory.KEY_VOCABULARY, MineralVisual.COINS, "People use gold for coins and jewelry."),
        Lesson2VocabItem("l2_v5", "Tools", "أدوات", Lesson2VocabCategory.KEY_VOCABULARY, MineralVisual.TOOLS, "Copper is used for pipes and tools."),
        Lesson2VocabItem("l2_v6", "Pipes", "أنابيب / مواسير", Lesson2VocabCategory.KEY_VOCABULARY, MineralVisual.PIPES, "Water flows through strong copper pipes."),
        Lesson2VocabItem("l2_v7", "Non-renewable", "غير متجدد", Lesson2VocabCategory.KEY_VOCABULARY, MineralVisual.NON_RENEWABLE, "Minerals are non-renewable – they take millions of years to form!"),

        // ADJECTIVES
        Lesson2VocabItem("l2_a1", "Precious", "ثمين / نفيس", Lesson2VocabCategory.ADJECTIVES, MineralVisual.SPARKLE, "Gold and diamond are precious minerals."),
        Lesson2VocabItem("l2_a2", "Valuable", "قيّم", Lesson2VocabCategory.ADJECTIVES, MineralVisual.DIAMOND, "Diamond is even more valuable than gold!"),
        Lesson2VocabItem("l2_a3", "Expensive", "غالي الثمن", Lesson2VocabCategory.ADJECTIVES, MineralVisual.GOLD, "Gold is more expensive than silver."),
        Lesson2VocabItem("l2_a4", "Bright / Shiny", "لامع / ساطع", Lesson2VocabCategory.ADJECTIVES, MineralVisual.SPARKLE, "Gold is bright, soft, and shiny."),
        Lesson2VocabItem("l2_a5", "Rare", "نادر", Lesson2VocabCategory.ADJECTIVES, MineralVisual.DIAMOND, "Diamond is a rare mineral."),
        Lesson2VocabItem("l2_a6", "Super strong", "قوي جداً", Lesson2VocabCategory.ADJECTIVES, MineralVisual.IRON, "Iron is super strong."),

        // MINERALS
        Lesson2VocabItem("l2_m1", "Gold", "ذهب", Lesson2VocabCategory.MINERALS, MineralVisual.GOLD, "Gold is soft, shiny, and easy to shape."),
        Lesson2VocabItem("l2_m2", "Copper", "نحاس", Lesson2VocabCategory.MINERALS, MineralVisual.COPPER, "Copper is cheaper than gold."),
        Lesson2VocabItem("l2_m3", "Diamond", "ألماس", Lesson2VocabCategory.MINERALS, MineralVisual.DIAMOND, "Diamond is a rare mineral."),
        Lesson2VocabItem("l2_m4", "Iron", "حديد", Lesson2VocabCategory.MINERALS, MineralVisual.IRON, "Iron helps make cars, ships, airplanes, and bridges."),

        // EXTRA VOCABULARY
        Lesson2VocabItem("l2_e1", "Ring", "خاتم", Lesson2VocabCategory.EXTRA_VOCABULARY, MineralVisual.RING, "I love gold rings!"),
        Lesson2VocabItem("l2_e2", "Airplane", "طائرة", Lesson2VocabCategory.EXTRA_VOCABULARY, MineralVisual.AIRPLANE, "Iron helps make airplanes."),
        Lesson2VocabItem("l2_e3", "Hidden treasures", "كنوز مخفية", Lesson2VocabCategory.EXTRA_VOCABULARY, MineralVisual.HIDDEN_TREASURES, "Minerals under the earth are hidden treasures."),
        Lesson2VocabItem("l2_e4", "Materials", "مواد خام", Lesson2VocabCategory.EXTRA_VOCABULARY, MineralVisual.MATERIALS, "Minerals are precious materials that we find underground."),
        Lesson2VocabItem("l2_e5", "Ship", "سفينة", Lesson2VocabCategory.EXTRA_VOCABULARY, MineralVisual.SHIP, "The ship is bigger than the boat."),
        Lesson2VocabItem("l2_e6", "Cheaper", "أرخص", Lesson2VocabCategory.EXTRA_VOCABULARY, MineralVisual.COINS, "Copper is cheaper than gold."),
        Lesson2VocabItem("l2_e7", "Bridge", "جسر / كوبري", Lesson2VocabCategory.EXTRA_VOCABULARY, MineralVisual.BRIDGE, "Iron helps build strong bridges."),
        Lesson2VocabItem("l2_e8", "The Eastern Desert", "الصحراء الشرقية", Lesson2VocabCategory.EXTRA_VOCABULARY, MineralVisual.EASTERN_DESERT, "Egypt gets most of its copper and gold from the Eastern Desert.")
    )

    val verbs: List<VerbFormItem> = listOf(
        // Regular
        VerbFormItem("Shape", "Shaped", "يشكّل", isRegular = true),
        VerbFormItem("Form", "Formed", "يكوّن / يتكوّن", isRegular = true),
        VerbFormItem("Waste", "Wasted", "يهدر / يسرف", isRegular = true),
        // Irregular
        VerbFormItem("Dig", "Dug", "يحفر", isRegular = false),
        VerbFormItem("Cost", "Cost", "يكلّف", isRegular = false),
        VerbFormItem("Get", "Got", "يحصل على", isRegular = false)
    )

    val expressions: List<ExpressionItem> = listOf(
        ExpressionItem("Dig deep into the ground.", "يحفر عميقاً في الأرض."),
        ExpressionItem("Easy to shape.", "سهل التشكيل."),
        ExpressionItem("Use wisely.", "يستخدم بحكمة."),
        ExpressionItem("Take millions of years.", "يستغرق ملايين السنين.")
    )

    // VERBATIM TEXTBOOK PASSAGE: HIDDEN TREASURES (exact sentences, never modified)
    const val READING_TITLE = "HIDDEN TREASURES"

    val readingParagraphs: List<ReadingParagraph> = listOf(
        ReadingParagraph(
            index = 0,
            text = "Under the earth, we find precious mineral resources like gold, diamond, copper, and iron. These are used every day to make important things.",
            visual = MineralVisual.HIDDEN_TREASURES,
            caption = "Precious Mineral Resources Underground",
            highlightedWords = listOf("precious", "mineral resources", "gold", "diamond", "copper", "iron")
        ),
        ReadingParagraph(
            index = 1,
            text = "Gold is soft, shiny, and easy to shape. People use it for coins and jewelry. I love gold rings!",
            visual = MineralVisual.RING,
            caption = "Gold: Coins & Jewelry",
            highlightedWords = listOf("Gold", "shiny", "easy to shape", "coins", "jewelry", "gold rings")
        ),
        ReadingParagraph(
            index = 2,
            text = "Diamond is a rare mineral – even more valuable than gold!",
            visual = MineralVisual.DIAMOND,
            caption = "Diamond: Rare & Valuable",
            highlightedWords = listOf("Diamond", "rare", "valuable", "gold")
        ),
        ReadingParagraph(
            index = 3,
            text = "Copper is a strong metal which we use for electrical wires, pipes, and tools. It's cheaper than gold. Egypt gets most of its copper and gold from the Eastern Desert.",
            visual = MineralVisual.ELECTRICAL_WIRES,
            caption = "Copper & The Eastern Desert",
            highlightedWords = listOf("Copper", "electrical wires", "pipes", "tools", "cheaper", "Eastern Desert")
        ),
        ReadingParagraph(
            index = 4,
            text = "Iron is super strong. It helps make cars, ships, airplanes, and bridges. It's found in many places in Egypt.",
            visual = MineralVisual.BRIDGE,
            caption = "Iron: Cars, Ships, Airplanes & Bridges",
            highlightedWords = listOf("Iron", "super strong", "ships", "airplanes", "bridges")
        ),
        ReadingParagraph(
            index = 5,
            text = "To get minerals, miners dig deep into the ground. But minerals are non-renewable – they take millions of years to form! So we must use them wisely and never waste them.",
            visual = MineralVisual.MINERS,
            caption = "Miners & Using Minerals Wisely",
            highlightedWords = listOf("miners", "dig deep", "non-renewable", "millions of years", "wisely", "waste")
        )
    )

    val fullReadingPassage: String = readingParagraphs.joinToString(" ") { it.text }

    val readingGlossary: Map<String, String> = mapOf(
        "precious" to "ثمين / نفيس — Very valuable and special",
        "mineral resources" to "موارد معدنية — Useful minerals from under the earth",
        "gold" to "ذهب — Soft, shiny yellow metal",
        "diamond" to "ألماس — Rare, sparkling mineral",
        "copper" to "نحاس — Strong metal for electrical wires and pipes",
        "iron" to "حديد — Super strong metal for cars and bridges",
        "shiny" to "لامع — Bright and reflecting light",
        "easy to shape" to "سهل التشكيل — Can be formed into rings or coins easily",
        "coins" to "عملات معدنية — Round metal money",
        "jewelry" to "مجوهرات — Rings, necklaces, and bracelets",
        "gold rings" to "خواتم ذهبية — Rings made of gold",
        "rare" to "نادر — Not easy to find",
        "valuable" to "قيّم — Worth a lot of money",
        "electrical wires" to "أسلاك كهربائية — Wires that carry electricity",
        "pipes" to "أنابيب / مواسير — Tubes for water or gas",
        "tools" to "أدوات — Things used to make or fix objects",
        "cheaper" to "أرخص — Costs less money",
        "Eastern Desert" to "الصحراء الشرقية — Where Egypt gets most of its copper and gold",
        "super strong" to "قوي جداً — Extremely tough and durable",
        "ships" to "سفن — Large boats that cross seas",
        "airplanes" to "طائرات — Vehicles that fly in the sky",
        "bridges" to "جسور / كباري — Structures built across rivers or roads",
        "miners" to "عمال المناجم — Workers who dig underground for minerals",
        "dig deep" to "يحفر عميقاً — Dig far down into the earth",
        "non-renewable" to "غير متجدد — Takes millions of years to form and can run out",
        "millions of years" to "ملايين السنين — A very, very long time",
        "wisely" to "بحكمة — Carefully and smartly",
        "waste" to "يهدر — Use carelessly or throw away"
    )

    // Exact 5 Main Reading Points
    val mainReadingPoints: List<String> = listOf(
        "Minerals are precious materials that we find underground.",
        "Gold is soft, shiny, perfect for jewelry.",
        "Copper is great for making electrical wires.",
        "Iron is used to make cars, ships, airplanes and bridges.",
        "We must use minerals wisely because they are non-renewable."
    )

    // Reading comprehension questions
    val readingComprehension: List<McqItem> = listOf(
        McqItem(
            id = "l2_rc1",
            question = "Where does Egypt get most of its copper and gold from?",
            options = listOf("The Nile River", "The Eastern Desert", "The sea", "The forest"),
            correctIndex = 1,
            explanation = "Egypt gets most of its copper and gold from the Eastern Desert."
        ),
        McqItem(
            id = "l2_rc2",
            question = "Why must we use minerals wisely and never waste them?",
            options = listOf(
                "Because they are non-renewable and take millions of years to form",
                "Because they grow on trees",
                "Because they are soft",
                "Because they are cheap"
            ),
            correctIndex = 0,
            explanation = "Minerals are non-renewable – they take millions of years to form!"
        ),
        McqItem(
            id = "l2_rc3",
            question = "How do miners get minerals from under the earth?",
            options = listOf(
                "They swim in rivers",
                "They dig deep into the ground",
                "They plant seeds",
                "They climb mountains"
            ),
            correctIndex = 1,
            explanation = "To get minerals, miners dig deep into the ground."
        ),
        McqItem(
            id = "l2_rc4",
            question = "Which mineral is described as 'even more valuable than gold'?",
            options = listOf("Iron", "Copper", "Diamond", "Water"),
            correctIndex = 2,
            explanation = "Diamond is a rare mineral – even more valuable than gold!"
        )
    )

    // Comparative Adjectives Grammar Tables (exact textbook examples)
    val shortAdjectiveExamples: List<ComparativeExample> = listOf(
        ComparativeExample("Long", "Longer", "+ er"),
        ComparativeExample("Fast", "Faster", "+ er"),
        ComparativeExample("Cheap", "Cheaper", "+ er"),
        ComparativeExample("Safe", "Safer", "ends in -e → + r"),
        ComparativeExample("Nice", "Nicer", "ends in -e → + r"),
        ComparativeExample("Big", "Bigger", "double last letter + er"),
        ComparativeExample("Thin", "Thinner", "double last letter + er"),
        ComparativeExample("Hot", "Hotter", "double last letter + er"),
        ComparativeExample("Fit", "Fitter", "double last letter + er"),
        ComparativeExample("Healthy", "Healthier", "y → ier"),
        ComparativeExample("Happy", "Happier", "y → ier"),
        ComparativeExample("Heavy", "Heavier", "y → ier")
    )

    val longAdjectiveExamples: List<ComparativeExample> = listOf(
        ComparativeExample("Valuable", "More valuable than", "more + adj + than"),
        ComparativeExample("Expensive", "Less expensive than", "less + adj + than"),
        ComparativeExample("Interesting", "More interesting than", "more + adj + than"),
        ComparativeExample("Exciting", "More exciting than", "more + adj + than")
    )

    val irregularComparativeExamples: List<ComparativeExample> = listOf(
        ComparativeExample("Bad", "Worse than", "Irregular"),
        ComparativeExample("Good", "Better than", "Irregular"),
        ComparativeExample("Little", "Less than", "Irregular"),
        ComparativeExample("Many / Much", "More than", "Irregular")
    )

    // SECTION 4: LESSON 2 ASSESSMENT QUESTION BANK (ALL 13 EXACT MCQs)
    val questionBankMcq: List<McqItem> = listOf(
        McqItem(
            id = "l2_qb1",
            question = "1. Gold is bright and ______.",
            options = listOf("fresh", "shiny", "colorful", "liquid"),
            correctIndex = 1,
            explanation = "Gold is bright and shiny."
        ),
        McqItem(
            id = "l2_qb2",
            question = "2. Diamond is ______. It costs much money.",
            options = listOf("valuable", "cheap", "renewable", "delicious"),
            correctIndex = 0,
            explanation = "Diamond is valuable because it is rare and costs much money."
        ),
        McqItem(
            id = "l2_qb3",
            question = "3. They ______ deep into the ground to find minerals.",
            options = listOf("grow", "build", "dig", "climb"),
            correctIndex = 2,
            explanation = "Miners dig deep into the ground to find minerals."
        ),
        McqItem(
            id = "l2_qb4",
            question = "4. Don't ______ water. It's very important.",
            options = listOf("use", "shape", "save", "waste"),
            correctIndex = 3,
            explanation = "We should never waste important resources."
        ),
        McqItem(
            id = "l2_qb5",
            question = "5. ______ is soft, shiny, and easy to shape, often used for jewelry.",
            options = listOf("Iron", "Plastic Copper", "Diamond", "Gold"),
            correctIndex = 3,
            explanation = "Gold is soft, shiny, and easy to shape, often used for jewelry."
        ),
        McqItem(
            id = "l2_qb6",
            question = "6. Copper is a strong metal used for ______.",
            options = listOf("Cars", "jewelry", "electrical wires", "bridges"),
            correctIndex = 2,
            explanation = "Copper is a strong metal used for electrical wires, pipes, and tools."
        ),
        McqItem(
            id = "l2_qb7",
            question = "7. Gold and diamond are ______ metals.",
            options = listOf("cheap", "weak", "useless", "precious"),
            correctIndex = 3,
            explanation = "Gold and diamond are precious."
        ),
        McqItem(
            id = "l2_qb8",
            question = "8. Gold, diamond, copper and ______ are mineral resources.",
            options = listOf("iron", "water", "sand", "rocks"),
            correctIndex = 0,
            explanation = "Gold, diamond, copper, and iron are mineral resources."
        ),
        McqItem(
            id = "l2_qb9",
            question = "9. Precious mineral resources like gold and copper are found ______.",
            options = listOf("on trees", "in rivers", "under the earth", "in the sky"),
            correctIndex = 2,
            explanation = "Under the earth, we find precious mineral resources like gold and copper."
        ),
        McqItem(
            id = "l2_qb10",
            question = "10. ______ is soft, shiny, and easy to shape, often used for coins and jewelry.",
            options = listOf("Iron", "Copper", "Diamond", "Gold"),
            correctIndex = 3,
            explanation = "Gold is soft, shiny, and easy to shape, used for coins and jewelry."
        ),
        McqItem(
            id = "l2_qb11",
            question = "11. ______ is even more valuable than gold.",
            options = listOf("Copper", "Iron", "Diamond", "Silver"),
            correctIndex = 2,
            explanation = "Diamond is a rare mineral – even more valuable than gold!"
        ),
        McqItem(
            id = "l2_qb12",
            question = "12. Copper is a strong metal used for ______.",
            options = listOf("jewelry", "electrical wires", "cars", "bridges"),
            correctIndex = 1,
            explanation = "Copper is used for electrical wires, pipes, and tools."
        ),
        McqItem(
            id = "l2_qb13",
            question = "13. What is iron mainly used to make because of its super strength?",
            options = listOf("necklaces", "electrical wires", "cars and bridges", "coins"),
            correctIndex = 2,
            explanation = "Iron is super strong and helps make cars, ships, airplanes, and bridges."
        )
    )

    // SECTION 5: COMPARATIVE ADJECTIVES ASSESSMENT – CHOOSE THE CORRECT ANSWER (ALL 9 EXACT)
    val comparativeChooseQuestions: List<McqItem> = listOf(
        McqItem("l2_cc1", "1. The ship is ______ than the boat.", listOf("big", "bigger", "biggest", "more big"), 1, "Big → bigger (short CVC adjective)."),
        McqItem("l2_cc2", "2. Gold is ______ than silver.", listOf("expensive", "expensiver", "more expensive", "most expensive"), 2, "Long adjective → more expensive than."),
        McqItem("l2_cc3", "3. Winter is ______ than summer.", listOf("cold", "colder", "coldest", "more cold"), 1, "Cold → colder than."),
        McqItem("l2_cc4", "4. The chair is smaller ______ the table.", listOf("then", "that", "than", "the"), 2, "Use 'than' after comparative adjectives."),
        McqItem("l2_cc5", "5. Yara is ______ careful than her sister.", listOf("most", "more", "many", "much"), 1, "Long adjective 'careful' uses 'more'."),
        McqItem("l2_cc6", "6. Mountains are higher ______ hills.", listOf("then", "than", "from", "to"), 1, "Use 'than' to compare two things."),
        McqItem("l2_cc7", "7. Your new tablet is ______ than your old tablet.", listOf("good", "gooder", "better", "best"), 2, "Irregular comparative: good → better than."),
        McqItem("l2_cc8", "8. The lion is ______ than the fox.", listOf("strong", "stronger", "strongest", "more strong"), 1, "Strong → stronger than."),
        McqItem("l2_cc9", "9. He is ______ at math than his sister.", listOf("bad", "badder", "worse", "worst"), 2, "Irregular comparative: bad → worse than.")
    )

    // SECTION 6: COMPLETE THE SENTENCES (ALL 12 EXACT)
    val comparativeCompleteQuestions: List<FillBlankItem> = listOf(
        FillBlankItem("l2_cs1", "1. Zainab is ", " than Marwa.", "(young)", "younger", "young → younger"),
        FillBlankItem("l2_cs2", "2. His new bag is ", " valuable than my bag.", "(most)", "more", "Use 'more' for comparatives with 'than'."),
        FillBlankItem("l2_cs3", "3. The Nile River is ", " than the other rivers.", "(long)", "longer", "long → longer"),
        FillBlankItem("l2_cs4", "4. Video games are ", " than flying kites.", "(exciting)", "more exciting", "Long adjective: exciting → more exciting"),
        FillBlankItem("l2_cs5", "5. Fresh fruits are healthier ", " sweets.", "(then)", "than", "Comparative conjunction is 'than' (not 'then')."),
        FillBlankItem("l2_cs6", "6. Droughts are ", " than floods.", "(bad)", "worse", "Irregular: bad → worse"),
        FillBlankItem("l2_cs7", "7. She is ", " today than yesterday.", "(happy)", "happier", "Ends in -y: happy → happier"),
        FillBlankItem("l2_cs8", "8. Gold is ", " than diamond.", "(cheap)", "cheaper", "cheap → cheaper"),
        FillBlankItem("l2_cs9", "9. Reading is ", " than watching TV.", "(good)", "better", "Irregular: good → better"),
        FillBlankItem("l2_cs10", "10. Towns are ", " than cities.", "(small)", "smaller", "small → smaller"),
        FillBlankItem("l2_cs11", "11. Copper is ", " than diamond.", "(valuable)", "less valuable", "Copper costs less than diamond → less valuable."),
        FillBlankItem("l2_cs12", "12. Beds are ", " than chairs.", "(heavy)", "heavier", "Ends in -y: heavy → heavier")
    )

    // SECTION 7A: COMPLETE THE TEXT
    val completeTextWordBox: List<String> = listOf("Gold", "non-renewable", "iron", "earth", "wisely")
    val completeTextAnswers: List<String> = listOf("Gold", "Iron", "non-renewable", "wisely")

    // SECTION 7B: CORRECT THE FORM
    val generalCorrectForm: List<FillBlankItem> = listOf(
        FillBlankItem("l2_gf1", "1. My new phone is ", " than my old one.", "(expensive)", "more expensive", "Long adjective → more expensive."),
        FillBlankItem("l2_gf2", "2. He runs ", " than his brother.", "(more fast)", "faster", "Short adjective: fast → faster (never 'more fast').")
    )

    // SECTION 7C: REORDER THE WORDS
    val generalWordOrder: List<WordOrderItem> = listOf(
        WordOrderItem(
            id = "l2_ro1",
            number = 1,
            scrambledWords = listOf("get", "do", "How", "we", "resources", "mineral?"),
            correctSentence = "How do we get mineral resources?",
            arabicHint = "كيف نحصل على الموارد المعدنية؟"
        ),
        WordOrderItem(
            id = "l2_ro2",
            number = 2,
            scrambledWords = listOf("is", "cars.", "make", "Iron", "to", "used"),
            correctSentence = "Iron is used to make cars.",
            arabicHint = "يُستخدم الحديد لصناعة السيارات."
        )
    )

    // SECTION 7D: WRITING
    const val WRITING_TOPIC = "Treasures of Egypt"
    const val WRITING_TARGET_WORDS = 40
    val writingGuidingElements = listOf(
        "What are the famous treasures?",
        "Why are they important?",
        "How can we keep them safe?"
    )
    const val WRITING_SAMPLE_ANSWER =
        "Egypt has many famous treasures under the earth, like gold, diamond, copper, and iron. These precious mineral resources are very important because we use them every day to make jewelry, electrical wires, cars, and bridges. Since minerals are non-renewable and take millions of years to form, we must use them wisely and never waste them."

    // Lesson 2 Vocabulary Matching Mini-Game pairs
    val vocabMatchPairs: List<Pair<String, String>> = listOf(
        "Gold" to "Soft, shiny metal used for coins and jewelry",
        "Diamond" to "A rare mineral even more valuable than gold",
        "Copper" to "Strong metal used for electrical wires, pipes, and tools",
        "Iron" to "Super strong metal used for cars, ships, airplanes, and bridges",
        "Miners" to "People who dig deep into the ground to get minerals",
        "Non-renewable" to "Resources that take millions of years to form"
    )
}
