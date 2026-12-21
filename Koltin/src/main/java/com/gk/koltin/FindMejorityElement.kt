package com.gk.koltin

// Time complexity - O(n) and Space complexity - O(1)
private fun findMajorityElement(arr: Array<Int>): Int {
    if (arr.isEmpty()) return -1
    var count = 0
    var candidate = -1

    arr.forEach { num ->
        if(count == 0){
            candidate = num
        }
        count += if (candidate == num) 1 else -1
    }

    return if ( arr.count { it == candidate } > arr.size / 2) candidate else -1
}

// Time complexity - O(n2) and Space complexity - O(1)
private fun findMajorityElement2(arr: Array<Int>): Int? {
    return arr.groupingBy { it }.eachCount().maxByOrNull { it.value }?.key
}


fun main() {

    println("Majority Element ${findMajorityElement(arrayOf(6, 2, 2, 1,1, 2, 2))}")
    println("Majority Element ${findMajorityElement2(arrayOf(5,2, 2, 1, 1, 1, 2, 2))}")
}