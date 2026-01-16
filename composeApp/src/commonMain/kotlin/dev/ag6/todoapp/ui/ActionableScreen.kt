package dev.ag6.todoapp.ui

import androidx.compose.foundation.layout.RowScope
import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.Navigator

interface ActionableScreen : Screen {
    val actions: @Composable RowScope.(navigator: Navigator) -> Unit
}
