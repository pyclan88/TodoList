package ru.pyclan.todolist.presentation.todoedit

sealed interface TodoEditsState {
    data object Loading : TodoEditsState
    data class Content(
        val todoId: Int?,
        val originalText: String,
        val currentText: String,
        val isSaving: Boolean = false
    ) : TodoEditsState
    data class Error(val message: String) : TodoEditsState
}