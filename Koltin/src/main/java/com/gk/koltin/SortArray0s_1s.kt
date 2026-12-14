package com.gk.koltin

fun main() {
    val arr = intArrayOf(0, 1, 0, 1, 0, 0, 1, 1, 1, 0, 0, 1)
    println("Original Array = ${arr.contentToString()}")
    println("Sorted Array = ${sortArray(arr = arr).contentToString()}")

    val arr2s = intArrayOf(2, 1, 0, 1, 0, 0, 2, 1, 1, 2, 0, 1)
    println("Original Array = ${arr2s.contentToString()}")
    println("Sorted Array = ${sortArray2s(arr = arr2s).contentToString()}")

}

// Time Complexity - O(n) and Space Complexity O(1)
fun sortArray(arr: IntArray): IntArray {
    var left = 0
    var right = arr.size - 1

    while (left < right) {
        when {
            arr[left] == 0 -> left++
            arr[right] == 1 -> right--
            else -> {
                arr[left] = arr[right].also { arr[right] = arr[left] }
                left++
                right--
            }
        }
    }
    return arr
}


// Time Complexity - O(n) and Space Complexity O(1)
fun sortArray2s(arr: IntArray): IntArray {
    var low = 0
    var mid = 0
    var high = arr.size - 1

    while (mid <= high) {
        when {
            arr[mid] == 0 -> {
                arr[low] = arr[mid].also { arr[mid] = arr[low] }
                low++
                mid++
            }
            arr[mid] == 1 -> {
                mid++
            }
            else -> {
                arr[mid] = arr[high].also { arr[high] = arr[mid] }
                high--
            }
        }
    }

    return arr
}