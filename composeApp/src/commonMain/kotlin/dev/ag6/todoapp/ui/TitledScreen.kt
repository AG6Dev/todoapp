package dev.ag6.todoapp.ui

import cafe.adriel.voyager.core.screen.Screen

interface TitledScreen : Screen {
    val title: String
}
