package com.example.todolist

import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ToggleTodoUseCaseTest {

    @Test
    fun toggle_flipsIsCompleted() = runTest {
        val repository = FakeTodoRepository()
        val toggle = ToggleTodoUseCase(repository)
        val get = GetTodosUseCase(repository)

        assertFalse(get().first { it.id == 1 }.isCompleted)

        toggle(1)
        assertTrue(get().first { it.id == 1 }.isCompleted)

        toggle(1)
        assertFalse(get().first { it.id == 1 }.isCompleted)
    }
}