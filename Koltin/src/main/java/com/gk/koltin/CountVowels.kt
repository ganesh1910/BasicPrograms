package com.gk.koltin

fun main() {
    val str = "Welcome to Pune"
    println("Vowels in String = ${str.countVowels()}")
    println("Vowels in String = ${str.countVowel()}")
}

// Time Complexity: O(n)  Space Complexity: O(1)
fun String.countVowels(): Int {
    return this.count { it in "aeiouAEIOU" }
}

// Time Complexity: O(n)  Space Complexity: O(n)
@JvmName("countVowelExt")
fun String.countVowel(): Map<Char, Int> {
    return this.filter { it in "aeiouAEIOU" }.groupingBy { it }.eachCount()
}

// Time Complexity: O(n)  Space Complexity: O(1)
fun countVowel(str: String): Map<Char, Int> {
    val map = mutableMapOf<Char, Int>()
    str.forEach {
        if(it in "aeiouAEIOU") map[it] = (map[it] ?: 0) + 1
    }
    return map
}

// Time Complexity: O(n)  Space Complexity: O(1)
fun countVowelSimple(str: String): Int {
    var cnt = 0
    str.forEach {
        if(it in "aeiouAEIOU") cnt++
    }
    return cnt
}