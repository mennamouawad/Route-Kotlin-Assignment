fun reverseArray(arr: IntArray) {
    for (i in arr.size - 1 downTo 0) {
        print("${arr[i]} ")
    }
    println()
}

fun main() {
    val numbers = intArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
    reverseArray(numbers) // Output: 10 9 8 7 6 5 4 3 2 1
}
