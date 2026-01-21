package com.example.common

enum class ErrorCode(
    val code: String,
    val message: String,
) {
    TODO_NOT_FOUND("TODO_NOT_FOUND", "Todo를 찾을 수 없습니다"),
    INVALID_REQUEST("INVALID_REQUEST", "Invalid request"),
    INTERNAL_ERROR("INTERNAL_ERROR", "Internal server error")
}