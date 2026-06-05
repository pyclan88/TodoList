package ru.pyclan.todolist.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
object TodoListDestination

@Serializable
data class TodoDetailsDestination(
    val todoId: Int?
)
