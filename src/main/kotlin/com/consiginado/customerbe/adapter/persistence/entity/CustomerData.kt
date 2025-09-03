package com.consiginado.customerbe.adapter.persistence.entity

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "Customer")
data class CustomerData(
    @Id @GeneratedValue
    val id: Long?,
    val cpf: String,
    val name: String,
    val holder: Boolean,
    val segment: String,
    val partnership: String
)
