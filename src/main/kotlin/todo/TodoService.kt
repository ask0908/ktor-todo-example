package com.example.todo

// service : 비즈니스 로직만 담당, http 응답 포맷은 routing에서
class TodoService(private val repository: TodoRepository) {

    fun getTodos(): List<Todo> = repository.findAll()

    fun getTodo(id: Long): Todo = repository.findById(id) ?: throw NoSuchElementException("Todo를 찾을 수 없습니다")

    fun createTodo(request: CreateTodoRequest): Todo = repository.save(request.title)

    fun updateTodo(id: Long, request: UpdateTodoRequest): Todo =
        repository.update(id, request.title, request.completed) ?: throw NoSuchElementException("Todo를 찾을 수 없습니다")

    fun deleteTodo(id: Long) {
        val deleted = repository.delete(id)
        if (!deleted) throw NoSuchElementException("Todo를 찾을 수 없습니다")
    }

}