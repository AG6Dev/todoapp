package dev.ag6.todoapp.ui.taskdetails

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.koin.koinScreenModel
import cafe.adriel.voyager.navigator.Navigator
import dev.ag6.todoapp.model.Task
import dev.ag6.todoapp.ui.ActionableScreen
import dev.ag6.todoapp.ui.TitledScreen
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
        IconButton(onClick = {
            viewModel.deleteTask { navigator.pop() }
        }) {
            Icon(
                imageVector = Icons.Filled.Delete,
                contentDescription = "Delete",
            )
        }
    }
}


@Composable
private fun TaskDetailsContent(
    modifier: Modifier = Modifier,
    task: Task
) {
    Column(modifier = modifier) {
        Text(text = task.title, style = MaterialTheme.typography.headlineMedium)
        Text(text = task.description, style = MaterialTheme.typography.bodyLarge)
    }
}
