package com.gk.koltin

// Time Complexity: O(n)  Space Complexity: O(n)
fun String.reverseStringInBuilt(): String {
    return this.reversed()
}

// Two pointer approach
fun String.reverseStringPointer(): String {
    val chars = this.toCharArray()
    var left = 0
    var right = chars.size - 1
    while (left < right) {
        val temp = chars[left]
        chars[left] = chars[right]
        chars[right] = temp
        left++
        right--
    }
    return String(chars)
}

// Time complexity O(n2) - Space complexity O(n2)
// Time Complexity: O(n²) because strings are immutable and each concatenation creates a new string.
fun reverseString(input: String): String {
    var reverse = ""
    val count = input.length - 1
    for (i in count downTo 0) {
        reverse += input[i]
    }
    return reverse
}

fun main() {
    val input = "Hello"
//    println(input.reverseString())
    println(reverseString(input))
    println("reverse string reverseStringInBuilt = ${input.reverseStringInBuilt()}")
    println("reverse string two pointer = ${input.reverseStringPointer()}")
}