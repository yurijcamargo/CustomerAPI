package com.consiginado.customerbe.adapter.controller.model

import com.fasterxml.jackson.annotation.JsonIgnoreProperties

@JsonIgnoreProperties(ignoreUnknown = true)
data class CustomerResponse(
    val id: Long?,
    val cpf: String,
    val nome: String,
    val holder: Boolean,
    val segment: String,
    val partnership: String
)
