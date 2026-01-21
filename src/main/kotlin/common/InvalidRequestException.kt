package com.example.common

class InvalidRequestException(
    val errorCode: ErrorCode,
    override val message: String
): RuntimeException(message)