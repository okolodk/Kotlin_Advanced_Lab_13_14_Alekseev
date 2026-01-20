class FillInTheBlankQuestion(
    val questionText: String,
    val answer: String,
    val difficulty: String
)

class TrueOrFalseQuestion(
    val questionText: String,
    val answer: Boolean,
    val difficulty: String
)

class NumericQuestion(
    val questionText: String,
    val answer: Int,
    val difficulty: String
)
data class Question <T> (
    val questionText: String,
    val answer: T,
    val difficulty: Difficulty
)
enum class Difficulty {
    EASY,
    MEDIUM,
    HARD
}
interface ProgressPrintable {
    val  progressText: String
    fun printProgressBar()
}
class Quiz : ProgressPrintable {
    override val progressText: String
        get() = "${answered} of ${total} answered"

    override fun printProgressBar() {
        repeat(Quiz.answered) {print("▓")}
        repeat(Quiz.total - Quiz.answered) {print("▒")}
        println()
        println(progressText)
    }
    fun printQuiz() {
        question1.let {
            println(it.questionText)
            println(it.answer)
            println(it.difficulty)
        }
        println()

        question2.let {
            println(it.questionText)
            println(it.answer)
            println(it.difficulty)
        }
        println()

        question3.let {
            println(it.questionText)
            println(it.answer)
            println(it.difficulty)
        }
        println()
    }
    val question1 = Question<String>(
        questionText = "Речка спятила с ума — По домам пошла сама. ___",
        answer = "водопровод",
        difficulty = Difficulty.EASY
    )

    val question2 = Question<Boolean>(
        questionText = "Небо зелёное. Правда или ложь",
        answer = false,
        Difficulty.MEDIUM
    )

    val question3 = Question<Int>(
        questionText = "Сколько дней между полнолуниями?",
        answer = 28,
        difficulty = Difficulty.HARD
    )
    companion object StudentProgress {
        var total : Int = 10
        var answered: Int = 3
    }
}
fun main() {
//    Quiz().printProgressBar()
//    println(question1.toString())
//    println(question2.toString())
//    println(question3.toString())

//    println("${Quiz.answered} of ${Quiz.total} answered")
    Quiz().apply { printQuiz()}
}
