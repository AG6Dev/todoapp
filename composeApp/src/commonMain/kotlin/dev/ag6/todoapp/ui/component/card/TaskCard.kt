package dev.ag6.todoapp.ui.component.card

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dev.ag6.todoapp.model.Task
import dev.ag6.todoapp.util.calculateDaysUntil
import dev.ag6.todoapp.util.formatEpochMillisToDateString

@Composable
fun TaskCard(task: Task, onClick: (Task) -> Unit = {}) {
    Card(modifier = Modifier.fillMaxSize().padding(12.dp), onClick = { onClick(task) }) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = task.title, textAlign = TextAlign.Left, maxLines = 1)
            Text(text = task.description, textAlign = TextAlign.Left, maxLines = 1)
            Row(modifier = Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                task.dueDate?.let {
                    val color = when(calculateDaysUntil(it)) {
                        in Int.MIN_VALUE..0 -> Color.Red
                        in 1..3 -> Color(0xFFFFA500)
                        else -> Color.Green
                    }

                    val localDate = formatEpochMillisToDateString(it)
                    Icon(imageVector = Icons.Filled.DateRange, contentDescription = "due date", tint = color)
                    Text(
                        text = "Due: $localDate",
                        textAlign = TextAlign.Left,
                        modifier = Modifier.padding(start = 4.dp),
                        color = color
                    )
                }
            }
        }
    }
}