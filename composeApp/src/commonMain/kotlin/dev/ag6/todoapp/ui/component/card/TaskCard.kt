package dev.ag6.todoapp.ui.component.card

import androidx.compose.foundation.layout.*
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
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.time.temporal.ChronoUnit

@Composable
fun TaskCard(task: Task, onClick: (Task) -> Unit = {}) {
    Card(modifier = Modifier.fillMaxSize().padding(12.dp), onClick = { onClick(task) }) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(text = task.title, textAlign = TextAlign.Left, maxLines = 1)
            Text(text = task.description, textAlign = TextAlign.Left, maxLines = 1)
            Row(verticalAlignment = Alignment.CenterVertically) {
                task.dueDate.let {

                    val color = when (ZonedDateTime.now().until(it, ChronoUnit.DAYS)) {
                        in Int.MIN_VALUE..0 -> Color.Red
                        in 1..3 -> Color(0xFFFFA500)
                        else -> Color.Unspecified
                    }

                    val localDate = it.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT))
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