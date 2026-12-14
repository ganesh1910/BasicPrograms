package com.gk.koltin

fun main() {
    val array = arrayOf(1, 2, 3, 6, 5, 98, 8, 8, 6, 4, 2, 3, 3, 3)
    val map = mutableMapOf<Int, Int?>()
    array.forEach {
        map[it] = (map[it] ?: 0) + 1
    }
    println(map.toString())
}