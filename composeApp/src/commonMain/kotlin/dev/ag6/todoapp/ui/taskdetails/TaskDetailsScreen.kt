package dev.ag6.todoapp.ui.taskdetails

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.koin.koinScreenModel
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.navigator.currentOrThrow
import dev.ag6.todoapp.model.Task
import dev.ag6.todoapp.ui.ActionButton
import dev.ag6.todoapp.ui.ActionableScreen
import dev.ag6.todoapp.ui.TitledScreen
import dev.ag6.todoapp.ui.edittodo.EditTaskScreen
import org.koin.core.parameter.parametersOf
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

class TaskDetailsScreen(val taskId: Int) : TitledScreen, ActionableScreen {
    override val title: String = "Task Details"

    override val actions: @Composable (RowScope.(navigator: Navigator) -> Unit) = { navigator ->
        val viewModel = koinScreenModel<TaskDetailsScreenModel> { parametersOf(taskId) }
        val state by viewModel.uiState.collectAsState(initial = TaskDetailsUiState())
        val task = remember(state.task) { state.task }

        ActionButton(
            if (task.isCompleted) Icons.Filled.Clear else Icons.Filled.Done, "Toggle Completion"
        ) {
            viewModel.toggleCompletion(task)
        }
        ActionButton(Icons.Filled.Delete, "Delete") {
            viewModel.deleteTask(task) { navigator.pop() }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val viewModel = koinScreenModel<TaskDetailsScreenModel> { parametersOf(taskId) }
        val uiState by viewModel.uiState.collectAsState(initial = TaskDetailsUiState())

        val task = uiState.task

        Scaffold(floatingActionButton = {
            FloatingActionButton(onClick = { navigator.push(EditTaskScreen(taskId)) }) {
                Icon(Icons.Filled.Edit, contentDescription = "Edit task")
            }
        }) { _ ->
            TaskDetailsContent(
                modifier = Modifier.fillMaxSize().padding(16.dp), task = task
            )
        }
    }
}

@Composable
private fun TaskDetailsContent(
    modifier: Modifier = Modifier, task: Task
) {
    Column(
        modifier = modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = task.title,
            style = MaterialTheme.typography.headlineLarge,
        )

        Row(
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(Icons.Default.DateRange, contentDescription = "Due date")
            val formattedDate = remember(task.dueDate) {
                task.dueDate.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM))
            }
            Text(text = "Due: $formattedDate", style = MaterialTheme.typography.bodyMedium)
        }

        Row(
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            val statusIcon = if (task.isCompleted) Icons.Default.Done else Icons.Default.Clear
            Icon(
                imageVector = statusIcon, contentDescription = "Status"
            )
            Text(
                text = if (task.isCompleted) "Completed" else "Pending",
                style = MaterialTheme.typography.bodyMedium,
                color = if (task.isCompleted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
            )
        }

        HorizontalDivider()

        if (task.description.isNotBlank()) {
            Text(
                text = task.description,
                style = MaterialTheme.typography.bodyLarge,
            )
        }


    }
}