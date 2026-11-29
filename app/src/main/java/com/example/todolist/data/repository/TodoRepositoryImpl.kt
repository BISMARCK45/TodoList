package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource,
) : TodoRepository {

    override suspend fun getTodos(): List<TodoItem> = withContext(Dispatchers.IO) {
        dataSource.getTodos().map { it.toDomain() }
    }

    override suspend fun toggleTodo(id: Int) = withContext(Dispatchers.IO) {
        dataSource.toggleTodo(id)
    }

    private fun TodoItemDto.toDomain() = TodoItem(
        id = id,
        title = title,
        description = description,
        isCompleted = isCompleted,
    )
}