package com.example.plugins

import com.example.todo.TodoRepository
import com.example.todo.TodoService
import com.example.todo.todoRoutes
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    val repository = TodoRepository()
    val service = TodoService(repository)

    routing {
        get("/") {
            call.respondText("Hello World!!!")
        }

        todoRoutes(service)
    }
}