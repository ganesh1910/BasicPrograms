package com.gk.koltin

// Time complexity: O(n) & Space complexity: O(1)
private fun findMissingNumber(arr: Array<Int>, n: Int): Int {
    val totalSumOf = (n * (n+1)) / 2
    val arrSum = arr.sum()
    var arrSum2 = 0
    arr.forEach { arrSum2 += it }
    println("$totalSumOf $arrSum $arrSum2")
    return totalSumOf - arrSum
}

fun main() {
    val arr = arrayOf(1, 2, 4, 5)
    val missingNumber = findMissingNumber(arr, 5)
    println("Missing number is $missingNumber")

    val result = findMissingNumber(intArrayOf(15, 16, 17, 19, 20))
    println(result)
}

// Time complexity: O(n) & Space complexity: O(1)
fun findMissingNumber(arr: IntArray): Int {
    val n = arr.size
    val actual = ((arr.first() + arr.last())* (n + 1)) / 2
    val expected = arr.sum()
    return actual - expected

   /* var result = arr.size

    for (i in arr.indices){
        result = result xor i xor arr[i]
    }
    return result*/
}

