package ru.pyclan.todolist.presentation.todolist

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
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
    Scaffold(
        modifier = modifier.fillMaxSize(),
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