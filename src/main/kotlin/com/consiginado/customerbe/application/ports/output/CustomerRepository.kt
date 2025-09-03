package com.consiginado.customerbe.application.ports.output

import com.consiginado.customerbe.domain.model.Customer

interface CustomerRepository{
    fun save(customer: Customer)
    fun listAll(): List<Customer>
    fun findByCpf(cpf: String): Boolean
}