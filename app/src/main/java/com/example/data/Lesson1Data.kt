package com.example.data

enum class ResourceVisual {
    FOSSIL_FUEL,
    SUNLIGHT,
    MINERALS,
    WIND,
    SOIL,
    WATER
}

data class Lesson1VocabItem(
    val id: String,
    val word: String,
    val arabic: String,
    val visual: ResourceVisual,
    val dailyLifeUse: String,
    val arabicUse: String,
    val exampleSentence: String,
    val matchClue: String
)

data class BracketGrammarItem(
    val id: String,
    val number: Int,
    val promptBefore: String,
    val bracketWord: String,
    val promptAfter: String,
    val correctAnswer: String,
    val hint: String
)

data class WordOrderItem(
    val id: String,
    val number: Int,
    val scrambledWords: List<String>,
    val correctSentence: String,
    val arabicHint: String
)

data class McqItem(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class FillBlankItem(
    val id: String,
    val beforeBlank: String,
    val afterBlank: String,
    val bracketHint: String? = null,
    val correctAnswer: String,
    val explanation: String
)

data class UnscrambleItem(
    val id: String,
    val answer: String,
    val arabicClue: String,
    val englishClue: String,
    val visual: ResourceVisual? = null
)

object Lesson1Data {

    const val WARM_UP_QUESTION = "What things from nature do people use in daily life?"
    const val WARM_UP_QUESTION_AR = "ما الأشياء التي نستخدمها من الطبيعة في حياتنا اليومية؟"

    val sectionIds = listOf(
        "warmup",
        "vocabulary",
        "grammar",
        "games",
        "homework",
        "final_test"
    )

    val vocabulary: List<Lesson1VocabItem> = listOf(
        Lesson1VocabItem(
            id = "l1_water",
            word = "Water",
            arabic = "الماء",
            visual = ResourceVisual.WATER,
            dailyLifeUse = "We drink water, cook food, clean, and water crops using the Nile River.",
            arabicUse = "نشرب الماء ونطهو الطعام ونروي المحاصيل من نهر النيل.",
            exampleSentence = "The Nile River is Egypt's most important water source.",
            matchClue = "A vital liquid from the Nile River that people, animals, and plants need to live."
        ),
        Lesson1VocabItem(
            id = "l1_sunlight",
            word = "Sunlight",
            arabic = "ضوء الشمس",
            visual = ResourceVisual.SUNLIGHT,
            dailyLifeUse = "Gives us warmth, light, clean solar energy, and helps green plants grow.",
            arabicUse = "يعطينا الدفء والضوء والطاقة الشمسية ويساعد النباتات على النمو.",
            exampleSentence = "The sun provides sunlight, which is essential for plants.",
            matchClue = "Bright natural light and warmth from the sun that plants need to grow."
        ),
        Lesson1VocabItem(
            id = "l1_soil",
            word = "Soil",
            arabic = "التربة",
            visual = ResourceVisual.SOIL,
            dailyLifeUse = "Farmers grow healthy food and crops in rich, fertile soil along the Nile.",
            arabicUse = "يزرع الفلاحون المحاصيل في التربة الخصبة على ضفاف النيل.",
            exampleSentence = "Farmers grow crops in the fertile soil along the Nile.",
            matchClue = "Fertile earth along the Nile where farmers plant seeds and grow crops."
        ),
        Lesson1VocabItem(
            id = "l1_wind",
            word = "Wind",
            arabic = "الرياح",
            visual = ResourceVisual.WIND,
            dailyLifeUse = "Moving air turns wind turbines to make clean electricity and moves sailboats.",
            arabicUse = "تحرك الرياح توربينات الهواء لتوليد الكهرباء النظيفة وتحرك المراكب الشراعية.",
            exampleSentence = "Wind is a clean natural resource that helps make electricity.",
            matchClue = "Moving air in nature that can spin wind turbines and sail boats."
        ),
        Lesson1VocabItem(
            id = "l1_minerals",
            word = "Minerals",
            arabic = "المعادن",
            visual = ResourceVisual.MINERALS,
            dailyLifeUse = "Natural materials found underground used to make everyday objects and tools.",
            arabicUse = "مواد طبيعية توجد تحت الأرض تُستخدم في صناعة أشياء مفيدة.",
            exampleSentence = "Oil, natural gas, and minerals are found underground.",
            matchClue = "Valuable natural materials dug from underground."
        ),
        Lesson1VocabItem(
            id = "l1_fossil_fuel",
            word = "Fossil fuel",
            arabic = "الوقود الحفري",
            visual = ResourceVisual.FOSSIL_FUEL,
            dailyLifeUse = "Oil and natural gas found underground are used to produce energy for homes and cars.",
            arabicUse = "البترول والغاز الطبيعي تحت الأرض يُستخدمان لإنتاج الطاقة.",
            exampleSentence = "Oil and natural gas are fossil fuels used for energy.",
            matchClue = "Oil and natural gas from underground used for energy."
        )
    )

    // Exact Grammar & Language Practice exercises
    val bracketExercises: List<BracketGrammarItem> = listOf(
        BracketGrammarItem(
            id = "l1_g1",
            number = 1,
            promptBefore = "The ",
            bracketWord = "(river)",
            promptAfter = " is Egypt's most important water source.",
            correctAnswer = "river",
            hint = "Egypt's Nile is a vital ___ for water."
        ),
        BracketGrammarItem(
            id = "l1_g2",
            number = 2,
            promptBefore = "",
            bracketWord = "(Water)",
            promptAfter = " and natural gas are fossil fuels used for energy.",
            correctAnswer = "Oil",
            hint = "Which fossil fuel goes with natural gas?"
        ),
        BracketGrammarItem(
            id = "l1_g3",
            number = 3,
            promptBefore = "Farmers grow ",
            bracketWord = "(gold)",
            promptAfter = " in the fertile land along the Nile.",
            correctAnswer = "crops",
            hint = "Plants that farmers grow for food in fertile soil."
        ),
        BracketGrammarItem(
            id = "l1_g4",
            number = 4,
            promptBefore = "The sun provides ",
            bracketWord = "(wind)",
            promptAfter = ", which is essential for plants.",
            correctAnswer = "sunlight",
            hint = "Light that comes from the sun."
        ),
        BracketGrammarItem(
            id = "l1_g5",
            number = 5,
            promptBefore = "We need to protect our ",
            bracketWord = "(buildings)",
            promptAfter = " for the future.",
            correctAnswer = "resources",
            hint = "Gifts from nature that we must keep safe."
        )
    )

    // Exact Homework sentence ordering exercises
    val homeworkWordOrder: List<WordOrderItem> = listOf(
        WordOrderItem(
            id = "l1_hw1",
            number = 1,
            scrambledWords = listOf("Egypt", "has", "resources", "natural", "many", "important."),
            correctSentence = "Egypt has many important natural resources.",
            arabicHint = "تمتلك مصر العديد من الموارد الطبيعية المهمة."
        ),
        WordOrderItem(
            id = "l1_hw2",
            number = 2,
            scrambledWords = listOf("Nile", "The", "River", "water", "a", "is", "vital", "source."),
            correctSentence = "The Nile River is a vital water source.",
            arabicHint = "نهر النيل مصدر حيوي للمياه."
        ),
        WordOrderItem(
            id = "l1_hw3",
            number = 3,
            scrambledWords = listOf("Oil,", "gas,", "natural", "and", "underground.", "found", "are", "minerals"),
            correctSentence = "Oil, natural gas, and minerals are found underground.",
            arabicHint = "يوجد البترول والغاز الطبيعي والمعادن تحت الأرض."
        )
    )

    // Game 2: Choose the Correct Answer (strictly Lesson 1)
    val gameMcqQuestions: List<McqItem> = listOf(
        McqItem(
            id = "l1_mcq1",
            question = "The Nile River is Egypt's most important ______ source.",
            options = listOf("wind", "water", "oil", "fossil"),
            correctIndex = 1,
            explanation = "The Nile River is a vital water source in Egypt."
        ),
        McqItem(
            id = "l1_mcq2",
            question = "Oil and natural gas are ______ used for energy.",
            options = listOf("crops", "fossil fuels", "rivers", "sunlight"),
            correctIndex = 1,
            explanation = "Oil and natural gas are fossil fuels used for energy."
        ),
        McqItem(
            id = "l1_mcq3",
            question = "Farmers grow ______ in the fertile soil along the Nile.",
            options = listOf("crops", "wind", "fossil fuel", "sunlight"),
            correctIndex = 0,
            explanation = "Fertile soil along the Nile helps farmers grow crops."
        ),
        McqItem(
            id = "l1_mcq4",
            question = "The sun provides ______, which is essential for plants.",
            options = listOf("soil", "minerals", "sunlight", "oil"),
            correctIndex = 2,
            explanation = "Plants need sunlight from the sun to grow."
        ),
        McqItem(
            id = "l1_mcq5",
            question = "Oil, natural gas, and minerals are found ______.",
            options = listOf("in the sky", "underground", "on trees", "in clouds"),
            correctIndex = 1,
            explanation = "Oil, natural gas, and minerals are found underground."
        ),
        McqItem(
            id = "l1_mcq6",
            question = "We need to protect our natural ______ for the future.",
            options = listOf("resources", "mistakes", "clouds", "shadows"),
            correctIndex = 0,
            explanation = "We need to protect our natural resources for the future."
        )
    )

    // Game 3: Complete the Sentence (strictly Lesson 1)
    val gameFillBlanks: List<FillBlankItem> = listOf(
        FillBlankItem(
            id = "l1_fb1",
            beforeBlank = "The Nile River is a vital ",
            afterBlank = " source.",
            bracketHint = "water / wind",
            correctAnswer = "water",
            explanation = "The Nile River is a vital water source."
        ),
        FillBlankItem(
            id = "l1_fb2",
            beforeBlank = "",
            afterBlank = " and natural gas are fossil fuels used for energy.",
            bracketHint = "Oil / Soil",
            correctAnswer = "Oil",
            explanation = "Oil and natural gas are fossil fuels."
        ),
        FillBlankItem(
            id = "l1_fb3",
            beforeBlank = "The sun provides ",
            afterBlank = ", which is essential for plants.",
            bracketHint = "sunlight / minerals",
            correctAnswer = "sunlight",
            explanation = "The sun provides sunlight for plants."
        ),
        FillBlankItem(
            id = "l1_fb4",
            beforeBlank = "Farmers grow ",
            afterBlank = " in the fertile land along the Nile.",
            bracketHint = "crops / wind",
            correctAnswer = "crops",
            explanation = "Farmers grow crops in fertile soil."
        ),
        FillBlankItem(
            id = "l1_fb5",
            beforeBlank = "Egypt has many important natural ",
            afterBlank = ".",
            bracketHint = "resources / rivers",
            correctAnswer = "resources",
            explanation = "Egypt has many important natural resources."
        )
    )

    // Game 4: Unscramble the Words (strictly Lesson 1)
    val gameUnscramble: List<UnscrambleItem> = listOf(
        UnscrambleItem(
            id = "l1_u1",
            answer = "WATER",
            arabicClue = "الماء",
            englishClue = "We drink it every day from the Nile.",
            visual = ResourceVisual.WATER
        ),
        UnscrambleItem(
            id = "l1_u2",
            answer = "SUNLIGHT",
            arabicClue = "ضوء الشمس",
            englishClue = "Essential light from the sun for plants.",
            visual = ResourceVisual.SUNLIGHT
        ),
        UnscrambleItem(
            id = "l1_u3",
            answer = "SOIL",
            arabicClue = "التربة",
            englishClue = "Fertile land where farmers grow crops.",
            visual = ResourceVisual.SOIL
        ),
        UnscrambleItem(
            id = "l1_u4",
            answer = "WIND",
            arabicClue = "الرياح",
            englishClue = "Moving air in nature.",
            visual = ResourceVisual.WIND
        ),
        UnscrambleItem(
            id = "l1_u5",
            answer = "MINERALS",
            arabicClue = "المعادن",
            englishClue = "Natural resources found underground.",
            visual = ResourceVisual.MINERALS
        ),
        UnscrambleItem(
            id = "l1_u6",
            answer = "FOSSIL FUEL",
            arabicClue = "الوقود الحفري",
            englishClue = "Oil and natural gas used for energy.",
            visual = ResourceVisual.FOSSIL_FUEL
        )
    )

    // Independent Lesson 1 Final Test MCQ bank (10 strictly Lesson 1 questions)
    val finalTestQuestions: List<McqItem> = listOf(
        McqItem(
            id = "l1_ft1",
            question = "The ______ is Egypt's most important water source.",
            options = listOf("river", "wind", "soil", "fossil fuel"),
            correctIndex = 0,
            explanation = "The river (Nile River) is Egypt's most important water source."
        ),
        McqItem(
            id = "l1_ft2",
            question = "______ and natural gas are fossil fuels used for energy.",
            options = listOf("Water", "Oil", "Sunlight", "Wind"),
            correctIndex = 1,
            explanation = "Oil and natural gas are fossil fuels used for energy."
        ),
        McqItem(
            id = "l1_ft3",
            question = "Farmers grow ______ in the fertile land along the Nile.",
            options = listOf("crops", "wind", "oil", "sunlight"),
            correctIndex = 0,
            explanation = "Farmers grow crops in the fertile land along the Nile."
        ),
        McqItem(
            id = "l1_ft4",
            question = "The sun provides ______, which is essential for plants.",
            options = listOf("wind", "soil", "sunlight", "oil"),
            correctIndex = 2,
            explanation = "The sun provides sunlight, which is essential for plants."
        ),
        McqItem(
            id = "l1_ft5",
            question = "We need to protect our ______ for the future.",
            options = listOf("buildings", "resources", "shadows", "clouds"),
            correctIndex = 1,
            explanation = "We need to protect our resources for the future."
        ),
        McqItem(
            id = "l1_ft6",
            question = "Which sentence is in the correct order?",
            options = listOf(
                "Egypt has many important natural resources.",
                "Egypt many has natural resources important.",
                "Resources natural has Egypt important many.",
                "Many Egypt natural has important resources."
            ),
            correctIndex = 0,
            explanation = "Correct order: Egypt has many important natural resources."
        ),
        McqItem(
            id = "l1_ft7",
            question = "Which sentence is in the correct order?",
            options = listOf(
                "The River Nile vital is water source a.",
                "The Nile River is a vital water source.",
                "Nile The River water is vital source a.",
                "A vital water source the is Nile River."
            ),
            correctIndex = 1,
            explanation = "Correct order: The Nile River is a vital water source."
        ),
        McqItem(
            id = "l1_ft8",
            question = "Where are oil, natural gas, and minerals found?",
            options = listOf("Underground", "In the clouds", "On leaves", "In the wind"),
            correctIndex = 0,
            explanation = "Oil, natural gas, and minerals are found underground."
        ),
        McqItem(
            id = "l1_ft9",
            question = "Which natural resource helps spin turbines to generate clean energy?",
            options = listOf("Soil", "Wind", "Crops", "Minerals"),
            correctIndex = 1,
            explanation = "Wind is moving air that powers wind turbines."
        ),
        McqItem(
            id = "l1_ft10",
            question = "Which gift of nature is fertile earth used for growing plants?",
            options = listOf("Sunlight", "Fossil fuel", "Soil", "Wind"),
            correctIndex = 2,
            explanation = "Soil is the fertile earth where plants and crops grow."
        )
    )
}
