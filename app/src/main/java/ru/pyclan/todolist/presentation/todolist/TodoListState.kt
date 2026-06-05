package ru.pyclan.todolist.presentation.todolist

sealed interface TodoListState {
    data object Loading : TodoListState
    data class Content(val todos: List<Todo>) : TodoListState
    data class Error(val message: String) : TodoListState
}
