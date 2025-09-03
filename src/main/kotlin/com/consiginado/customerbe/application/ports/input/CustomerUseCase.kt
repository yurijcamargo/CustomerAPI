package com.consiginado.customerbe.application.ports.input

import com.consiginado.customerbe.domain.model.Customer

interface CustomerUseCase {
    fun createCustomer(customer: Customer)
    fun listAllCustomers(): List<Customer>
}