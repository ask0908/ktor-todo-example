package com.example.todo

import kotlinx.serialization.Serializable

@Serializable
data class Todo(
    val id: Long,
    val title: String,
    val completed: Boolean,
)

@Serializable
data class CreateTodoRequest(
    val title: String
)

@Serializable
data class UpdateTodoRequest(
    val title: String,
    val completed: Boolean
)