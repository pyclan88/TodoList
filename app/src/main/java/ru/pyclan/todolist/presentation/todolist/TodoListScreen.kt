package ru.pyclan.todolist.presentation.todolist

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.pyclan.todolist.R
import ru.pyclan.todolist.presentation.ui.theme.TodoListTheme
import ru.pyclan.todolist.presentation.mockTodo

@Composable
fun TodoListScreen(
    todos: List<Todo>,
    onEditClick: (Int) -> Unit,
    onAddClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val animationSpec = infiniteRepeatable(
        animation = keyframes {
            durationMillis = 9000
            Color.Red at 0
            Color.Blue at 3000
            Color.Green at 6000
        },
        repeatMode = RepeatMode.Restart
    )

    val infiniteTransition = rememberInfiniteTransition(label = "")
    val backgroundColor by infiniteTransition.animateColor(
        initialValue = Color.Red,
        targetValue = Color.Red,
        animationSpec = animationSpec,
        label = "backgroundCycle"
    )

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = backgroundColor,
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddClick,
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_add),
                    contentDescription = "Add"
                )
            }
        }
    ) { padding ->
        TodoListContent(
            modifier = Modifier.padding(padding),
            todos = todos,
            onTodoClick = onEditClick
        )

    }
}

@Composable
private fun TodoListContent(
    todos: List<Todo>,
    onTodoClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.padding(horizontal = 16.dp)
    ) {
        items(todos) { todo ->
            TodoListItem(
                todo = todo,
                onItemClick = onTodoClick,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TodoListScreenPreview() {
    TodoListTheme {
        TodoListScreen(
            todos = listOf(
                mockTodo,
            ),
            onEditClick = {},
            onAddClick = {}
        )
    }
}