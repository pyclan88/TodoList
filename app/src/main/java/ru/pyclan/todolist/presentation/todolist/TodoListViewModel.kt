package ru.pyclan.todolist.presentation.todolist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.pyclan.todolist.presentation.todolist.TodoListState.Content
import ru.pyclan.todolist.presentation.todolist.TodoListState.Loading
import ru.pyclan.todolist.presentation.mockTodo
import javax.inject.Inject

@HiltViewModel
class TodoListViewModel @Inject constructor(): ViewModel() {

    private val _state = MutableStateFlow<TodoListState>(Loading)
    val state: StateFlow<TodoListState> = _state.asStateFlow()

    init {
        getTodos()
    }

    private fun getTodos() {
        viewModelScope.launch {
            delay(500)

            val items = listOf(
                mockTodo
            )

            _state.value = Content(todos = items)
        }
    }
}