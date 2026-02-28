package com.example.translater
data class Word (
    val original: String,
    val translate: String,
    var isLearned: Boolean = false,
)

data class Question (
    val variants: List<Word>,
    val correctAnswer: Word,
)

class LearnWordsTrainer {

    private val dictionary = listOf(
        Word("galaxy", "галактика"),
        Word("star", "звезда"),
        Word("planet", "планета"),
        Word("moon", "луна"),
        Word("sun", "солнце"),
        Word("sky", "небо"),
        Word("cloud", "облако"),
        Word("wind", "ветер"),
        Word("fire", "огонь"),
        Word("water", "вода"),
        Word("house", "дом"),
        Word("door", "дверь"),
        Word("window", "окно"),
        Word("table", "стол"),
        Word("chair", "стул"),
        Word("phone", "телефон"),
        Word("computer", "компьютер"),
        Word("book", "книга"),
        Word("pen", "ручка"),
        Word("bag", "сумка"),
        Word("time", "время"),
        Word("day", "день"),
        Word("night", "ночь"),
        Word("friend", "друг"),
        Word("family", "семья"),
        Word("work", "работа"),
        Word("school", "школа"),
        Word("love", "любовь"),
        Word("dream", "мечта"),
        Word("world", "мир")
    )

    private var currentQuestion: Question? = null

    fun getNextQuestion(): Question? {

        val notLearnedList = dictionary.filter { !it.isLearned }
        if (notLearnedList.isEmpty()) return null

        val questionWords = if (notLearnedList.size < NUMBERS_OF_ANSWERS) {
            val learnedList = dictionary.filter { it.isLearned }
            notLearnedList.shuffled()
                .take(NUMBERS_OF_ANSWERS) + learnedList
                .take(NUMBERS_OF_ANSWERS - notLearnedList.size)
        } else {
            notLearnedList.shuffled().take(NUMBERS_OF_ANSWERS)
        }.shuffled()

        val correctAnswer = questionWords.random()
        currentQuestion = Question(
            variants = questionWords,
            correctAnswer = correctAnswer
        )
        return currentQuestion
    }

    fun checkAnswer(userAnswerId: Int): Boolean {
        return currentQuestion?.let {
            val correctAnswerId = it.variants.indexOf(it.correctAnswer)
            if (correctAnswerId == userAnswerId) {
                it.correctAnswer.isLearned = true
                true
            }
            else false
        } ?: false
    }
}

const val NUMBERS_OF_ANSWERS = 4