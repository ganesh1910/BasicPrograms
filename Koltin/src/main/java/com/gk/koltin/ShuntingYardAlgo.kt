package com.gk.koltin

import java.util.Stack

object ShuntingYardCalculator {

    private val precedence = mapOf(
        "+" to 1,
        "-" to 1,
        "*" to 2,
        "/" to 2,
        "u-" to 3
    )

    private fun isOperator(token: String): Boolean {
        return token in precedence
    }

    // Step 1: Convert infix expression to postfix
    fun toPostfix(expression: String): List<String> {

        val output = mutableListOf<String>()
        val operators = Stack<String>()

        val tokens = tokenize(expression)

        var expectOperand = true

        for (token in tokens) {

            when {
                token.toDoubleOrNull() != null -> {
                    require(expectOperand) {
                        "Unexpected number: $token"
                    }

                    output.add(token)
                    expectOperand = false
                }

                token == "(" -> {
                    require(expectOperand) {
                        "Unexpected '('"
                    }

                    operators.push(token)
                }

                token == ")" -> {
                    require(!expectOperand) {
                        "Unexpected ')'"
                    }

                    while (
                        operators.isNotEmpty() &&
                        operators.peek() != "("
                    ) {
                        output.add(operators.pop())
                    }

                    require(
                        operators.isNotEmpty() &&
                                operators.peek() == "("
                    ) {
                        "Mismatched parentheses"
                    }

                    operators.pop()
                    expectOperand = false
                }

                isOperator(token) -> {

                    var operator = token

                    // Handle unary minus: -5 or 3 * -2
                    if (expectOperand) {
                        require(token == "-") {
                            "Unexpected operator: $token"
                        }

                        operator = "u-"
                    } else {
                        expectOperand = true
                    }

                    while (
                        operators.isNotEmpty() &&
                        operators.peek() != "(" &&
                        precedence[operators.peek()]!! >=
                        precedence[operator]!!
                    ) {
                        output.add(operators.pop())
                    }

                    operators.push(operator)
                }

                else -> error("Invalid token: $token")
            }
        }

        require(!expectOperand) {
            "Expression cannot end with an operator"
        }

        while (operators.isNotEmpty()) {

            val operator = operators.pop()

            require(operator != "(") {
                "Mismatched parentheses"
            }

            output.add(operator)
        }

        return output
    }

    // Tokenize numbers, operators, and parentheses
    private fun tokenize(expression: String): List<String> {

        val tokens = mutableListOf<String>()
        var i = 0

        while (i < expression.length) {

            val ch = expression[i]

            when {
                ch.isWhitespace() -> i++

                ch.isDigit() || ch == '.' -> {

                    val start = i
                    var dotCount = 0

                    while (
                        i < expression.length &&
                        (expression[i].isDigit() ||
                                expression[i] == '.')
                    ) {
                        if (expression[i] == '.') {
                            dotCount++
                        }

                        require(dotCount <= 1) {
                            "Invalid number"
                        }

                        i++
                    }

                    val number = expression.substring(start, i)

                    require(number.toDoubleOrNull() != null) {
                        "Invalid number: $number"
                    }

                    tokens.add(number)
                }

                ch in "+-*/()" -> {
                    tokens.add(ch.toString())
                    i++
                }

                else -> error("Invalid character: $ch")
            }
        }

        return tokens
    }

    // Step 2: Evaluate postfix expression
    fun evaluatePostfix(postfix: List<String>): Double {

        val stack = Stack<Double>()

        for (token in postfix) {

            when {
                token.toDoubleOrNull() != null -> {
                    stack.push(token.toDouble())
                }

                token == "u-" -> {
                    require(stack.isNotEmpty()) {
                        "Invalid unary minus"
                    }

                    stack.push(-stack.pop())
                }

                isOperator(token) -> {

                    require(stack.size >= 2) {
                        "Invalid expression"
                    }

                    val b = stack.pop()
                    val a = stack.pop()

                    val result = when (token) {
                        "+" -> a + b
                        "-" -> a - b
                        "*" -> a * b

                        "/" -> {
                            require(b != 0.0) {
                                "Division by zero"
                            }

                            a / b
                        }

                        else -> error("Unknown operator")
                    }

                    stack.push(result)
                }

                else -> error("Invalid postfix token")
            }
        }

        require(stack.size == 1) {
            "Invalid expression"
        }

        return stack.pop()
    }

    // Complete calculator
    fun calculate(expression: String): Double {

        val postfix = toPostfix(expression)

        return evaluatePostfix(postfix)
    }
}

fun main() {

    val expression = "3 + 4 - -2"

    val postfix =
        ShuntingYardCalculator.toPostfix(expression)

    val result =
        ShuntingYardCalculator.calculate(expression)

    println("Infix: $expression")
    println("Postfix: ${postfix.joinToString(" ")}")
    println("Result: $result")
}