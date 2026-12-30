package com.example.myapplication

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.myapplication.view.Calculator1Activity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CalculatorUiTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<Calculator1Activity>()

    @Test
    fun testAdditionFlow() {
        composeTestRule.onNodeWithTag("num1Field").performTextInput("5")
        composeTestRule.onNodeWithTag("num2Field").performTextInput("5")
        composeTestRule.onNodeWithTag("addButton").performClick()
        composeTestRule.onNodeWithTag("resultText").assertTextEquals("Result: 10")
    }
}
