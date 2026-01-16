package dev.ag6.todoapp.ui.edittodo

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import cafe.adriel.voyager.koin.koinScreenModel
import cafe.adriel.voyager.navigator.Navigator
import dev.ag6.todoapp.ui.ActionButton
import dev.ag6.todoapp.ui.ActionableScreen
import dev.ag6.todoapp.ui.TitledScreen
import org.koin.core.parameter.parametersOf

class EditTaskScreen(private val taskId: Int) : TitledScreen, ActionableScreen {
    override val title: String = "Edit Task"

    @Composable
    override fun Content() {
        val model = koinScreenModel<EditTaskScreenModel> { parametersOf(taskId) }
        val task by model.task.collectAsState(initial = null)

        task?.let {
            EditTaskContent()
        }
    }

    override val actions: @Composable (RowScope.(navigator: Navigator) -> Unit) = { navigator ->
        val model = koinScreenModel<EditTaskScreenModel> { parametersOf(taskId) }
        val task = model.task.collectAsState(initial = null)

        ActionButton(Icons.Filled.Check, "Save") {
            model.updateTask()
            navigator.pop()
        }
    }
}

@Composable
private fun EditTaskContent() {

}