fun getDistinctNumbers(arr: IntArray) {
    val distinctList = mutableListOf<Int>()

    for (num in arr) {
        if (!distinctList.contains(num)) {
            distinctList.add(num)
        }
    }

    println("The number of distinct numbers is ${distinctList.size}")
    println("The distinct numbers are: ${distinctList.joinToString(" ")}")
}

fun main() {
    val numbers = intArrayOf(1, 2, 3, 2, 1, 6, 3, 4, 5, 2)
    getDistinctNumbers(numbers)
}
