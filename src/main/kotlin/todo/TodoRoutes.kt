package com.example.todo

import com.example.common.ApiResponse
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.put
import io.ktor.server.routing.route

// http 처리 담당
fun Route.todoRoutes(service: TodoService) {
    route("/todos") {
        get {
            val todos = service.getTodos()
            call.respond(ApiResponse.success(todos))
        }

        post {
            val request = call.receive<CreateTodoRequest>()
            val todo = service.createTodo(request)

            call.respond(HttpStatusCode.Created, ApiResponse.success(todo))
        }

        get("/{id}") {
            val id = call.parameters["id"]?.toLong() ?: 0L
            val todo = service.getTodo(id)

            call.respond(ApiResponse.success(todo))
        }

        put("/{id}") {
            val id = call.parameters["id"]?.toLong() ?: 0L
            val request = call.receive<UpdateTodoRequest>()
            val todo = service.updateTodo(id, request)

            call.respond(ApiResponse.success(todo))
        }

        delete("/{id}") {
            val id = call.parameters["id"]?.toLong() ?: 0L
            service.deleteTodo(id)

            call.respond(HttpStatusCode.NoContent, ApiResponse.success(Unit))
        }
    }
}