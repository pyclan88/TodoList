package ru.pyclan.todolist.presentation.todolist

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import ru.pyclan.todolist.presentation.components.ErrorScreen
import ru.pyclan.todolist.presentation.components.LoadingScreen

@Composable
fun TodoListRoute(
    onEditClick: (Int) -> Unit,
    onAddClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: TodoListViewModel = hiltViewModel(),
) {
    val state = viewModel.state.collectAsState()

    when (val value = state.value) {
        is TodoListState.Error -> ErrorScreen(
            modifier = modifier,
            message = value.message
        )

        is TodoListState.Loading -> LoadingScreen(modifier = modifier)
        is TodoListState.Content -> TodoListScreen(
            modifier = modifier,
            todos = value.todos,
            onEditClick = onEditClick,
            onAddClick = onAddClick
        )
    }
}