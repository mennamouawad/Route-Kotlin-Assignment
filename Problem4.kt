fun calculateEven(arr: IntArray): Int {
    var sum = 0
    for (num in arr) {
        if (num % 2 == 0) {
            sum += num
        }
    }
    return sum
}

fun main() {
    val numbers = intArrayOf(1, 4, 2, 5, -1, 8)
    println(calculateEven(numbers)) // Output: 14
}
