package com.consiginado.customerbe.domain.model

data class Customer (
    val id: Long? = null,
    val cpf: String,
    val name: String,
    val holder: Boolean,
    val segment: String,
    val partnership: String
)