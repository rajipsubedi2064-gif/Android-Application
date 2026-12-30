package com.example.myapplication

import org.junit.Test
import org.junit.Assert.assertEquals

class CalculatorUnitTest {
    @Test
    fun addTest() {
        //given
        val calculate = Calculate()
        //when
        val result = calculate.add(5, 5)

        //then
        assertEquals(10, result)
    }
}
