package com.example.todo

class TodoRepository {

    private val todos = mutableListOf<Todo>()
    private var nextId = 1L

    fun findAll(): List<Todo> = todos

    fun findById(id: Long): Todo? = todos.find { it.id == id }

    fun save(title: String): Todo {
        val todo = Todo(
            id = nextId++,
            title = title,
            completed = false
        )
        todos.add(todo)

        return todo
    }

    fun update(
        id: Long,
        title: String,
        completed: Boolean
    ): Todo? {
        val index = todos.indexOfFirst { it.id == id }
        if (index == -1) return null

        val updated = todos[index].copy(
            title = title,
            completed = completed
        )
        todos[index] = updated

        return updated
    }

    fun delete(id: Long): Boolean = todos.removeIf { it.id == id }

}