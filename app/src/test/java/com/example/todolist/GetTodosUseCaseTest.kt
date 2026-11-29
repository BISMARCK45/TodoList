package com.example.todolist

import com.example.todolist.domain.usecase.GetTodosUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetTodosUseCaseTest {

    @Test
    fun getTodos_returnsThreeTasks() = runTest {
        val useCase = GetTodosUseCase(FakeTodoRepository())

        val todos = useCase()

        assertEquals(3, todos.size)
        assertEquals("Купить молоко", todos[0].title)
    }
}