package dev.ag6.todoapp.ui.edittodo

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.koin.koinScreenModel
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.navigator.currentOrThrow
import dev.ag6.todoapp.model.Task
import dev.ag6.todoapp.ui.TitledScreen
import org.koin.core.parameter.parametersOf
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.time.Instant as JavaInstant


@OptIn(ExperimentalMaterial3Api::class)
class EditTaskScreen(private val taskId: Int) : TitledScreen {
    override val title: String = "Edit Task"

    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val viewModel = koinScreenModel<EditTaskScreenModel> { parametersOf(taskId) }
        val uiState by viewModel.uiState.collectAsState()

        uiState.task?.let {
            EditTaskContent(it, viewModel, navigator)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun EditTaskContent(task: Task, model: EditTaskScreenModel, navigator: Navigator) {
    var showDatePicker by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = task.title,
            onValueChange = model::onTitleChanged,
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        val localDate = task.dueDate.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT))
        OutlinedTextField(
            value = localDate,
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
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = task.description,
            onValueChange = model::onDescriptionChanged,
            label = { Text("Description") },
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            minLines = 5,
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Default
            ),
            keyboardActions = KeyboardActions(
                onAny = {

                }
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                model.updateTask()
                navigator.pop()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Task")
        }

        if (showDatePicker) {
            val datePickerState =
                rememberDatePickerState(initialSelectedDateMillis = task.dueDate.toEpochSecond() * 1000)
            DatePickerDialog(
                onDismissRequest = { showDatePicker = false },
                confirmButton = {
                    Button(onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            val newDueDate = JavaInstant.ofEpochMilli(millis).atZone(ZoneId.systemDefault())
                            model.onTimeChanged(newDueDate)
                        }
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