package ru.pyclan.todolist.presentation.todoedit

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.pyclan.todolist.presentation.mockTodo
import javax.inject.Inject

@HiltViewModel
class TodoEditViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {
    private val todoId: Int? = savedStateHandle["todoId"]

    private val _state = MutableStateFlow<TodoEditsState>(TodoEditsState.Loading)
    val state: StateFlow<TodoEditsState> = _state

    init {
        if (todoId == null) {
            createNewTodo()
        } else {
            getTodo(todoId = todoId)
        }
    }

    fun onTextChange(newText: String) {
        _state.update { current ->
            if (current is TodoEditsState.Content) {
                current.copy(currentText = newText)
            } else {
                current
            }
        }
    }

    fun saveTodo() {
        val current = _state.value
        if (current !is TodoEditsState.Content) return

        val textToSave = current.currentText

        viewModelScope.launch {
            _state.value = current.copy(isSaving = true)

            //saving todo to DB
            if (current.todoId == null) {
                // create
            } else {
                // update
            }

            _state.value = current.copy(
                originalText = current.currentText,
                isSaving = false
            )
        }
    }

    private fun createNewTodo() {
        _state.value = TodoEditsState.Content(
            todoId = null,
            originalText = "",
            currentText = ""
        )
    }

    private fun getTodo(todoId: Int) {
        viewModelScope.launch {
            // loading todo from DB using todoId

            delay(500)

            val item = mockTodo

            _state.value = TodoEditsState.Content(
                todoId = todoId,
                originalText = item.text,
                currentText = item.text
            )
        }
    }
}