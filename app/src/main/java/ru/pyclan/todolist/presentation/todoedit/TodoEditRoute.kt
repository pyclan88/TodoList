package ru.pyclan.todolist.presentation.todoedit

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ru.pyclan.todolist.presentation.components.ErrorScreen
import ru.pyclan.todolist.presentation.components.LoadingScreen

@Composable
fun TodoEditRoute(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: TodoEditViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Crossfade(targetState = state, animationSpec = tween(5000)) { targetState -> // make 300
        when (targetState) {
            is TodoEditState.Loading -> LoadingScreen(modifier = modifier)

            is TodoEditState.Error -> ErrorScreen(
                modifier = modifier,
                message = targetState.message
            )

            is TodoEditState.Content -> {
                val canSave = targetState.currentText.isNotBlank() &&
                        targetState.originalText != targetState.currentText &&
                        !targetState.isSaving
                TodoEditScreen(
                    modifier = modifier,
                    text = targetState.currentText,
                    canSave = canSave,
                    onTextChange = viewModel::onTextChange,
                    onSaveClick = viewModel::saveTodo,
                    onBackClick = onBackClick,
                )
            }
        }
    }
}
