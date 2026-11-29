package com.example.todolist

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.todolist.navigation.TodoApp
import com.example.todolist.ui.theme.TodoListTheme
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class TodoListUiTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Before
    fun setUp() {
        composeRule.setContent {
            TodoListTheme { TodoApp() }
        }
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithText("Купить молоко")
                .fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test
    fun allThreeTasks_areDisplayed() {
        composeRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    @Test
    fun checkbox_togglesStatus() {
        val checkbox = composeRule.onNodeWithContentDescription("Отметить: Купить молоко")

        checkbox.assertIsOff()
        checkbox.performClick()
        checkbox.assertIsOn()
    }

    @Test
    fun navigation_listToDetailAndBack() {
        composeRule.onNodeWithText("Купить молоко").performClick()

        composeRule.onNodeWithText("Задача №1").assertIsDisplayed()
        composeRule.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()

        composeRule.onNodeWithText("Назад").performClick()

        composeRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
    }
}