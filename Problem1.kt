fun getMin(arr: IntArray): Int {
    var min = arr[0]
    for (num in arr) {
        if (num < min) {
            min = num
        }
    }
    return min
}

fun main() {
    val numbers = intArrayOf(8, 0, 1, 5)
    println(getMin(numbers)) // Output: 0
}
