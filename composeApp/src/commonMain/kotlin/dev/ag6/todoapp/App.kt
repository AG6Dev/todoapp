package dev.ag6.todoapp

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.transitions.SlideTransition
import dev.ag6.todoapp.ui.ActionableScreen
import dev.ag6.todoapp.ui.TitledScreen
import dev.ag6.todoapp.ui.overview.OverviewScreen
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun App() {
    Navigator(screen = OverviewScreen()) { navigator ->
        val title = (navigator.lastItem as? TitledScreen)?.title ?: "TodoApp"

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(title) },
                    navigationIcon = {
                        if (navigator.canPop) {
                            IconButton(onClick = navigator::pop) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Back",
                                )
                            }
                        }
                    },
                    actions = {
                        (navigator.lastItem as? ActionableScreen)?.actions(this, navigator)
                    }
                )
            },
        ) { paddingValues ->
            //FIXME: when holding buttons which trigger navigation, the new content overlaps for a brief moment
            SlideTransition(
                navigator = navigator,
                modifier = Modifier.padding(paddingValues),
            )
        }
    }
}
