package dev.ag6.todoapp.ui.taskdetails

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.koin.koinScreenModel
import cafe.adriel.voyager.navigator.Navigator
import dev.ag6.todoapp.model.Task
import dev.ag6.todoapp.ui.ActionButton
import dev.ag6.todoapp.ui.ActionableScreen
import dev.ag6.todoapp.ui.TitledScreen
import dev.ag6.todoapp.ui.edittodo.EditTaskScreen
import org.koin.core.parameter.parametersOf

class TaskDetailsScreen(val taskId: Int) : TitledScreen, ActionableScreen {
    override val title: String = "Task Details"

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        val viewModel = koinScreenModel<TaskDetailsScreenModel> { parametersOf(taskId) }
        val task by viewModel.task.collectAsState(initial = null)

        task?.let {
            TaskDetailsContent(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                task = it
            )
        }

    }

    override val actions: @Composable (RowScope.(navigator: Navigator) -> Unit) = { navigator ->
        val viewModel = koinScreenModel<TaskDetailsScreenModel> { parametersOf(taskId) }
        val task by viewModel.task.collectAsState(initial = null)

        ActionButton(if (task?.isCompleted == true) Icons.Filled.Clear else Icons.Filled.Done, "Toggle Completion") {
            viewModel.toggleCompletion()
        }

        ActionButton(Icons.Filled.Delete, "Delete") {
            viewModel.deleteTask { navigator.pop() }
        }

        ActionButton(Icons.Filled.Edit, "Edit") {
            navigator.push(EditTaskScreen(taskId))
        }

    }
}

@Composable
private fun TaskDetailsContent(
    modifier: Modifier = Modifier,
    task: Task
) {
    Column(modifier = modifier) {
        Text(
            text = if (task.isCompleted) "Completed" else "Pending",
            style = MaterialTheme.typography.bodyMedium,
            color = if (task.isCompleted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
        )

        Text(text = task.title, style = MaterialTheme.typography.headlineMedium)
        Text(text = task.description, style = MaterialTheme.typography.bodyLarge)
    }
}
