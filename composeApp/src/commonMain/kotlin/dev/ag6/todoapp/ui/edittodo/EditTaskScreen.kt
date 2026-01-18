package dev.ag6.todoapp.ui.edittodo

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.koin.koinScreenModel
import cafe.adriel.voyager.navigator.Navigator
import dev.ag6.todoapp.model.Task
import dev.ag6.todoapp.ui.ActionButton
import dev.ag6.todoapp.ui.ActionableScreen
import dev.ag6.todoapp.ui.TitledScreen
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import org.koin.core.parameter.parametersOf
import kotlin.time.Instant

@OptIn(ExperimentalMaterial3Api::class)
class EditTaskScreen(private val taskId: Int) : TitledScreen, ActionableScreen {
    override val title: String = "Edit Task"

    @Composable
    override fun Content() {
        val model = koinScreenModel<EditTaskScreenModel> { parametersOf(taskId) }
        val task by model.task.collectAsState(initial = null)

        task?.let {
            EditTaskContent(it, model)
        }
    }

    override val actions: @Composable (RowScope.(navigator: Navigator) -> Unit) = { navigator ->
        val model = koinScreenModel<EditTaskScreenModel> { parametersOf(taskId) }

        ActionButton(Icons.Filled.Check, "Save") {
            model.updateTask()
            navigator.pop()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun EditTaskContent(task: Task, model: EditTaskScreenModel) {
    var title by remember { mutableStateOf(task.title) }
    var description by remember { mutableStateOf(task.description) }
    var dueDate by remember { mutableStateOf(task.dueDate) }
    var showDatePicker by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = title,
            onValueChange = {
                title = it
                model.onTaskChanged(task.copy(title = it))
            },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = description,
            onValueChange = {
                description = it
                model.onTaskChanged(task.copy(description = it))
            },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = dueDate?.let { date ->
                val localDate = Instant.fromEpochMilliseconds(date)
                    .toLocalDateTime(TimeZone.currentSystemDefault())
                "${localDate.day}/${localDate.month.ordinal + 1}/${localDate.year}"
            } ?: "",
            onValueChange = {},
            label = { Text("Due Date") },
            modifier = Modifier.fillMaxWidth(),
            readOnly = true,
            trailingIcon = {
                IconButton(onClick = { showDatePicker = true }) {
                    Icon(Icons.Filled.DateRange, contentDescription = "Select Due Date")
                }
            }
        )

        if (showDatePicker) {
            val datePickerState = rememberDatePickerState(initialSelectedDateMillis = dueDate)
            DatePickerDialog(
                onDismissRequest = { showDatePicker = false },
                confirmButton = {
                    Button(onClick = {
                        dueDate = datePickerState.selectedDateMillis
                        model.onTaskChanged(task.copy(dueDate = dueDate))
                        showDatePicker = false
                    }) {
                        Text("OK")
                    }
                },
                dismissButton = {
                    Button(onClick = { showDatePicker = false }) {
                        Text("Cancel")
                    }
                }
            ) {
                DatePicker(state = datePickerState)
            }
        }
    }
}