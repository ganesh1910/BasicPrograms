package com.gk.koltin

fun main() {
    val str = "Welcome to Pune"
    println("Vowels in String = ${str.countVowels()}")
    println("Vowels in String = ${str.countVowel()}")
}

fun String.countVowels(): Int {
    return this.count { it in "aeiouAEIOU" }
}

fun String.countVowel(): Map<Char, Int> {
    return this.filter { it in "aeiouAEIOU" }.groupingBy { it }.eachCount()
}