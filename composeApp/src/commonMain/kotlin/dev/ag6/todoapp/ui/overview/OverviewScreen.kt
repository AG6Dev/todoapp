package dev.ag6.todoapp.ui.overview

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.koinScreenModel
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import dev.ag6.todoapp.ui.TitledScreen
import dev.ag6.todoapp.ui.addtodo.AddTaskScreen
import dev.ag6.todoapp.ui.component.card.TaskCard
import dev.ag6.todoapp.ui.taskdetails.TaskDetailsScreen

//TODO: Add sort by due date, filter, and search functionality
class OverviewScreen : TitledScreen, Screen {
    override val title: String = "Overview"

    @Suppress("UnusedMaterial3ScaffoldPaddingParameter")
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val viewModel = koinScreenModel<OverviewScreenModel>()
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()

        Scaffold(
            floatingActionButton = {
                FloatingActionButton(onClick = { navigator.push(AddTaskScreen()) }) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = "Add task")
                }
            }
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize(),
                contentPadding = PaddingValues(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(uiState.tasks) { task ->
                    TaskCard(task = task, onClick = { navigator.push(TaskDetailsScreen(task.id)) })
                }
            }
        }

    }
}