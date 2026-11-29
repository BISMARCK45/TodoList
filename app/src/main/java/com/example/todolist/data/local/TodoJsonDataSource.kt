package com.example.todolist.data.local

import android.content.Context
import com.example.todolist.data.model.TodoItemDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class TodoJsonDataSource(private val context: Context) {

    private val gson = Gson()
    private var cache: MutableList<TodoItemDto>? = null

    fun getTodos(): List<TodoItemDto> {
        cache?.let { return it.toList() }
        val json = context.assets.open("todos.json").bufferedReader().use { it.readText() }
        val type = object : TypeToken<List<TodoItemDto>>() {}.type
        val loaded: List<TodoItemDto> = gson.fromJson(json, type)
        cache = loaded.toMutableList()
        return loaded
    }

    fun toggleTodo(id: Int) {
        if (cache == null) getTodos()
        val list = cache ?: return
        val index = list.indexOfFirst { it.id == id }
        if (index != -1) {
            val old = list[index]
            list[index] = old.copy(isCompleted = !old.isCompleted)
        }
    }
}