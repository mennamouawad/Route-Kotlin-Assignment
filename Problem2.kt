fun getSecondSmallest(arr: IntArray): Int {
    var smallest = Int.MAX_VALUE
    var secondSmallest = Int.MAX_VALUE

    for (num in arr) {
        if (num < smallest) {
            secondSmallest = smallest
            smallest = num
        } else if (num < secondSmallest && num != smallest) {
            secondSmallest = num
        }
    }
    return secondSmallest
}

fun main() {
    val numbers = intArrayOf(1, 9, 0, 5, 4, 2)
    println(getSecondSmallest(numbers)) // Output: 1
}
