package ru.pyclan.todolist.presentation.todoedit

sealed interface TodoEditState {
    data object Loading : TodoEditState
    data class Content(
        val todoId: Int?,
        val originalText: String,
        val currentText: String,
        val isSaving: Boolean = false
    ) : TodoEditState
    data class Error(val message: String) : TodoEditState
}