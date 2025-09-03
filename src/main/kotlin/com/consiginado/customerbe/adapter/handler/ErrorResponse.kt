package com.consiginado.customerbe.adapter.handler

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty

@JsonInclude(JsonInclude.Include.NON_EMPTY)
data class ErrorResponse(
    @JsonProperty("code")
    val code: Int,
    @JsonProperty("message")
    val message: String = ""
)
