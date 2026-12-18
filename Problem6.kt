fun analyzeScores(scores: IntArray) {
    var sum = 0.0
    for (score in scores) {
        sum += score
    }
    val average = sum / scores.size

    var above = 0
    var below = 0
    var equal = 0

    for (score in scores) {
        when {
            score > average -> above++
            score < average -> below++
            else -> equal++
        }
    }

    println("Above average: $above")
    println("Below average: $below")
    println("Equal average: $equal")
}

fun main() {
    val scores = intArrayOf(8, 5, 1, 3)
    analyzeScores(scores)
}
