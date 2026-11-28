package com.example.baism

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculatorTest {
    private val calculator = Calculator()

    @Test
    fun addition_isCorrect() {
        assertEquals(4, calculator.add(2, 2))
    }

    @Test(expected = IllegalArgumentException::class)
    fun divisionByZero_throwsException() {
        calculator.divide(10, 0)
    }
}