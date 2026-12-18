fun selectionSort(arr: IntArray) {
    val n = arr.size
    for (i in 0 until n - 1) {
        var minIndex = i
        for (j in i + 1 until n) {
            if (arr[j] < arr[minIndex]) {
                minIndex = j
            }
        }
        val temp = arr[minIndex]
        arr[minIndex] = arr[i]
        arr[i] = temp
    }
    println(arr.contentToString())
}

fun main() {
    val numbers = intArrayOf(1, 0, 3, 6, 2, 5)
    selectionSort(numbers) // Output: [0, 1, 2, 3, 5, 6]
}
