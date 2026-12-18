fun assignGrades(scores: IntArray) {
    var best = scores[0]
    for (score in scores) {
        if (score > best) {
            best = score
        }
    }

    for (i in scores.indices) {
        val grade = when {
            scores[i] >= best - 10 -> 'A'
            scores[i] >= best - 20 -> 'B'
            scores[i] >= best - 30 -> 'C'
            scores[i] >= best - 40 -> 'D'
            else -> 'F'
        }
        println("Student ${i + 1} score is ${scores[i]} and grade is $grade")
    }
}

fun main() {
    val scores = intArrayOf(40, 55, 70, 58)
    assignGrades(scores)
}
