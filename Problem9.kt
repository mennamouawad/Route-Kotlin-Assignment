fun countGeneral(arr: IntArray) {
    val visited = BooleanArray(arr.size)

    for (i in arr.indices) {
        if (visited[i]) continue

        var count = 1
        for (j in i + 1 until arr.size) {
            if (arr[i] == arr[j]) {
                visited[j] = true
                count++
            }
        }
        println("${arr[i]}->$count")
    }
}

fun main() {
    val numbers = intArrayOf(1, 2, 3, 1, 3, 6)
    countGeneral(numbers)
}
