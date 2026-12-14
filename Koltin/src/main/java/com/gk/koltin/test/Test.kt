package com.gk.koltin.test

fun main() {

    /*val list = mutableListOf(mutableListOf(1,31,3), mutableListOf(36,9,6,7))
    val list2 = list.toMutableList()
    list2.add(mutableListOf(4))
    list2.add(mutableListOf(5))
    println(list)*/

    val list = mutableListOf(1,2,3,4)
    val list5 = list.toMutableList()
//    val list2 = list.toMutableList()
    list5.add(4)
    println(list)

   /* val person: Person? = null
    person?.let {
        println(it.name)
    }

    person?.let {
        println(it.name)
    }

    person!!.let {
        println(it.name)
    }*/

    val add = calculate(1,3) { 1 + 3 }
    val mult = calculate(1,3) { 1 * 3 }

    val arr = arrayOf("Ins",1,2,3,4, "Helo")
    val arrInt = arrayOf(1,2,3,4)
    arr.forEach {
        println(it)
    }
    arrInt.forEachIndexed { index, i ->
        println("$index $i")
    }

    for((index, value) in arr.withIndex()) {
        println("$index $value")
    }

    val a = B()
    a.area()
    a.calculate()
//    Singleton.area()
//    Singleton.area()
    println(sampleAdd(1,2,3,4))

    val sam = Sam {
    }

    val enumsAdd = Operations.PLUS.calculate(5,6)
    println("enuma = $enumsAdd")

    val money = BlackMoney()
    money.paisa()
}

abstract class Money {
    open fun paisa() {
        println("No money")
    }
}

class BlackMoney: Money() {
    override fun paisa() {
//        super.paisa()
        println("Black Money")
    }
}

enum class Operations{
    PLUS {
        override fun calculate(x: Int, y: Int):Int = x+y
    },
    MINUS {
        override fun calculate(x: Int, y: Int):Int = x-y
    };

    abstract fun calculate(x: Int, y: Int): Int
}

fun interface Sam {
    fun sam()
}

class Test2: Sam {
    override fun sam() {
        // Hello
    }
}

fun sampleAdd(vararg args: Int) : Int {
    return args.sum()
}

data class Person(
    val name: String
)

fun calculate(a: Int, b: Int, operator:()-> Unit) {
    operator()
}

open class A {
    open fun area() {
        println("Area of A")
    }
}

class B: A() {

    val amount = 0
    fun calculate() {
        println("Calculate")
    }

    fun demo() {

    }

    companion object {

    }
}

interface BaseInterface {
    fun area()
}

object Singleton {
}

enum class Cal {
    PLUS {
        override fun calculate(a: Int, b: Int): Int {
            return a+b
        }
    },
    MINUS {
        override fun calculate(a: Int, b: Int): Int {
            return a*b
        }
    };
    abstract fun calculate(a: Int, b: Int): Int

    companion object {

    }
}



open class Empolyee {
    open fun salary(){
        println("helllo")
    }
}

open class IT : Empolyee() {

    fun hello() {

    }
    override fun salary() {
//       super.salary()
    }
}

class MobileTesting: IT() {

}

abstract class Mahi(val abs: String){
    val asb = abs
    abstract fun fast()

    companion object {

    }
}
 interface Sachin {
    val strike: String
        get() = ""

     fun hello()
   companion object {
     val STR = "String"
   }
}