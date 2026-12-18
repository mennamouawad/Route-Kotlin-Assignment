fun containsValue(arr: IntArray, target: Int) {
    var found = false
    for (num in arr) {
        if (num == target) {
            found = true
            break
        }
    }
    if (found) {
        println("Yes")
    } else {
        println("No")
    }
}

fun main() {
    val numbers = intArrayOf(8, 0, 1, 5)
    containsValue(numbers, 1) // Output: Yes
}
