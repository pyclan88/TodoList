package ru.pyclan.todolist.presentation.todoedit

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import ru.pyclan.todolist.presentation.components.ErrorScreen
import ru.pyclan.todolist.presentation.components.LoadingScreen

@Composable
fun TodoEditRoute(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: TodoEditViewModel = hiltViewModel(),
) {
    val state = viewModel.state.collectAsState()

    when (val value = state.value) {
        is TodoEditsState.Error -> ErrorScreen(
            modifier = modifier,
            message = value.message
        )

        is TodoEditsState.Loading -> LoadingScreen(modifier = modifier)
        is TodoEditsState.Content -> TodoEditsScreen(
            modifier = modifier,
            text = value.currentText,
            canSave = value.currentText.isNotBlank() && value.originalText != value.currentText && !value.isSaving,
            onTextChange = viewModel::onTextChange,
            onSaveClick = viewModel::saveTodo,
            onBackClick = onBackClick,
        )
    }
}