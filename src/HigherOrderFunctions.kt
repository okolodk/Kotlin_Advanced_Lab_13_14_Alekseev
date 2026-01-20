fun main() {
    val action1 = selectAction(1)
    println(action1(8, 5))
    val action2 = selectAction(2)
    println(action2(8, 5))
}

fun selectAction(key : Int): (Int, Int) -> Int {
    return  when(key) {
        1 -> ::sum
        2 -> ::subtract
        3 -> ::multiply
        else -> ::empty
    }
}
fun empty (a: Int, b : Int) : Int {
    return 0
}
fun sum(a: Int, b: Int): Int {
    return a + b
}

fun subtract(a: Int, b: Int): Int {
    return a - b
}

fun multiply(a: Int, b: Int): Int {
    return a * b
}