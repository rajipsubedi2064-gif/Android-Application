//package com.example.myapplication
//
//import androidx.compose.ui.test.junit4.createAndroidComposeRule
//import androidx.compose.ui.test.*
//import androidx.test.ext.junit.runners.AndroidJUnit4
//import org.junit.Rule
//import org.junit.Test
//import org.junit.runner.RunWith
//
//@RunWith(AndroidJUnit4::class)
//class CalculatorUnitTest {
//
//    @get:Rule
//    val composeTestRule =
//        createAndroidComposeRule<Calculator1Activity>()
//
//    @Test
//    fun calculatorTest() {
//        // Your test code here
//    }
//}
//
//    @get:Rule
//    val composeTestRule = createAndroidComposeRule<Calculator1Activity>()
//
//    @Test
//    fun testAdditionFlow() {
//        composeTestRule.onNodeWithTag("num1Field").performTextInput("5")
//        composeTestRule.onNodeWithTag("num2Field").performTextInput("5")
//        composeTestRule.onNodeWithTag("addButton").performClick()
//        composeTestRule.onNodeWithTag("resultText").assertTextEquals("Result: 10")
//    }
//}
