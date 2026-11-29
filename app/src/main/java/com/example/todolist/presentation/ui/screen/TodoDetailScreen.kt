package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem

@Composable
fun TodoDetailScreen(
    todo: TodoItem?,
    onBack: () -> Unit,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        if (todo == null) {
            Text("Задача не найдена", style = MaterialTheme.typography.headlineSmall)
        } else {
            Text(
                text = "Задача №${todo.id}",
                style = MaterialTheme.typography.headlineMedium,
            )
            Text(text = todo.title, style = MaterialTheme.typography.titleLarge)
            Text(
                text = if (todo.isCompleted) "Статус: выполнена" else "Статус: в работе",
                style = MaterialTheme.typography.bodyLarge,
                color = if (todo.isCompleted)
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(text = todo.description, style = MaterialTheme.typography.bodyLarge)

            Spacer(Modifier.height(8.dp))

            Button(onClick = onToggle, modifier = Modifier.fillMaxWidth()) {
                Text(if (todo.isCompleted) "Вернуть в работу" else "Отметить выполненной")
            }
        }

        OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
            Text("Назад")
        }
    }
}