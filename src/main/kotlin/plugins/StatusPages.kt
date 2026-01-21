package com.example.plugins

import com.example.common.ApiResponse
import com.example.common.ErrorCode
import com.example.common.InvalidRequestException
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.plugins.statuspages.StatusPages
import io.ktor.server.plugins.statuspages.exception
import io.ktor.server.response.respond

fun Application.configureStatusPages() {
    install(StatusPages) {
        exception<InvalidRequestException> { call, exception ->
            call.respond(
                HttpStatusCode.BadRequest,
                ApiResponse.error(
                    exception.errorCode.code,
                    exception.message
                )
            )
        }

        exception<NoSuchElementException> { call, _ ->
            call.respond(
                HttpStatusCode.NotFound,
                ApiResponse.error(
                    ErrorCode.TODO_NOT_FOUND.code,
                    ErrorCode.TODO_NOT_FOUND.message
                )
            )
        }

        exception<Throwable> { call, _ ->
            call.respond(
                HttpStatusCode.InternalServerError,
                ApiResponse.error(
                    ErrorCode.INTERNAL_ERROR.code,
                    ErrorCode.INTERNAL_ERROR.message
                )
            )
        }

    }
}