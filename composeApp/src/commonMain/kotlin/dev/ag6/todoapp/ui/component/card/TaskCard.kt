package dev.ag6.todoapp.ui.component.card

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.ag6.todoapp.model.Task

@Composable
fun TaskCard(task: Task, onClick: (Task) -> Unit = {}) {
    Button(modifier = Modifier.fillMaxSize(), onClick = { onClick(task) }) {
        Column {
            Text(text = task.title)
            Text(text = task.description)
        }
    }
}