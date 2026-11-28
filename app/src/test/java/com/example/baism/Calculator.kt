package com.example.baism

class Calculator {
    fun add(a: Int, b: Int): Int = a + b
    fun divide(a: Int, b: Int): Int {
        require(b != 0) { "Nie można dzielić przez zero" }
        return a / b
    }
}