package com.gk.koltin

// Time Complexity: O(n)  Space Complexity: O(n)
fun String.reverseStringInBuilt(): String {
    return this.reversed()
}

// Best Approach
fun String.bestReversed():String {
    val str = StringBuilder()
    for (i in this.length-1 downTo 0){
        str.append(this[i])
    }
    return str.toString()
}

// Two pointer approach
fun String.reverseStringPointer(): String {
    val chars = this.toCharArray()
    var left = 0
    var right = chars.size - 1
    while (left < right) {
//        val temp = chars[left]
        chars[left] = chars[right].also { chars[right] = chars[left] }
//        chars[right] = temp
        left++
        right--
    }
    return String(chars)
}

// Time complexity O(n2) - Space complexity O(n)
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
    println("reverse string two pointer = ${input.bestReversed()}")
}