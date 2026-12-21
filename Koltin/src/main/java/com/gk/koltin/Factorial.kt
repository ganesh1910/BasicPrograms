package com.gk.koltin

// Time Complexity: O(n) Complexity: O(n), due to recursion stack.
fun factorial(n: Int): Int {
    return if (n <= 1) 1 else n * (factorial(n - 1))
}

// Time Complexity: O(n) Space Complexity: O(1)
fun factorial2(n: Int): Int {
    var result = 1
    for (i in 1..n) {
        result *= i
    }
    /*
    * while(n>=1) {
    * result*=n
    * }
    * */

    return result
}

// Time Complexity: O(n) Space Complexity: O(1)
fun factFold(n: Int): Int {
    return (1..n).fold(1) { acc, i ->
        acc * i
    }
}

// 0! and 1! factorial always 1
fun main() {
    val result = factorial(5)
    val result2 = factorial2(5)
    println("Factorial of 5 is $result")
    println("Factorial of 5 is $result2")
    println("Factorial of 5 is ${factFold(5)}")
}