package ru.pyclan.todolist.presentation

import ru.pyclan.todolist.presentation.todolist.Todo

val mockTodo: Todo = Todo(
    id = 1,
    text = """
    УТРОМ
    1. ПРЕСС КАЧАТЬ
    2. БЕГИТ
    3. ТУРНИК
    4. АНЖУМАНЯ

    ВЕЧЕРОМ
    1. ПРЕСС КАЧАТЬ
    2. БЕГИТ
    3. ТУРНИК
    4. АНЖУМАНЯ
""".trimIndent()
)