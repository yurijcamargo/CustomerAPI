package com.consiginado.customerbe.adapter.handler

import com.consiginado.customerbe.application.errorException.CustomerException
import com.consiginado.customerbe.application.errorException.InvalidCPFException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.context.request.WebRequest
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler

@RestControllerAdvice
class HandlerHttp() : ResponseEntityExceptionHandler() {
    @ExceptionHandler(Exception::class)
    fun handlerExceptionResolver(request: WebRequest, exception: Exception): ResponseEntity<*> {
        return responseError(request, exception)
    }
    fun responseError(request:WebRequest?, exception: Throwable?): ResponseEntity<Any> {
        if (exception == null) return ResponseEntity.noContent().build()
        val http = when (exception) {
            is CustomerException -> HttpStatus.NOT_FOUND
            is InvalidCPFException -> HttpStatus.NOT_ACCEPTABLE

            else -> HttpStatus.INTERNAL_SERVER_ERROR
        }

        val response = ErrorResponse(
            http.value(),
            exception.message!!
        )

        return when(http){
            HttpStatus.NOT_FOUND -> ResponseEntity(response, HttpStatus.NOT_FOUND)
            else -> ResponseEntity( HttpStatus.INTERNAL_SERVER_ERROR)
        }
    }
}