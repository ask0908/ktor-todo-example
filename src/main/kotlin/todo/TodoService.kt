package com.example.todo

import com.example.common.ErrorCode
import com.example.common.InvalidRequestException

// service : 비즈니스 로직만 담당, http 응답 포맷은 routing에서
class TodoService(private val repository: TodoRepository) {

    fun getTodos(): List<Todo> = repository.findAll()

    fun getTodo(id: Long): Todo = repository.findById(id) ?: throw NoSuchElementException("Todo를 찾을 수 없습니다")

    fun createTodo(request: CreateTodoRequest): Todo {
        validateTitle(request.title)

        return repository.save(request.title)
    }

    fun updateTodo(id: Long, request: UpdateTodoRequest): Todo {
        validateTitle(request.title)

        return repository.update(id, request.title, request.completed) ?: throw NoSuchElementException("Todo를 찾을 수 없습니다")
    }

    fun deleteTodo(id: Long) {
        val deleted = repository.delete(id)
        if (!deleted) throw NoSuchElementException("Todo를 찾을 수 없습니다")
    }

    private fun validateTitle(title: String) {
        if (title.isBlank()) {
            throw InvalidRequestException(
                ErrorCode.INVALID_REQUEST,
                "title은 공백일 수 없습니다"
            )
        }

        if (title.length > 50) {
            throw InvalidRequestException(
                ErrorCode.INVALID_REQUEST,
                "title은 50자 미만으로 작성해야 합니다"
            )
        }
    }

}