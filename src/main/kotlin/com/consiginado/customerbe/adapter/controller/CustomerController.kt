package com.consiginado.customerbe.adapter.controller

import com.consiginado.customerbe.adapter.controller.mapper.CustomerMapper
import com.consiginado.customerbe.adapter.controller.model.CustomerRequest
import com.consiginado.customerbe.application.ports.input.CustomerUseCase
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("api/v1/customer")
@Validated
class CustomerController (
    private val useCase: CustomerUseCase
){
    @PostMapping
    fun createCustomer(@RequestBody request: CustomerRequest): ResponseEntity<Any> {
        val mapper = CustomerMapper().requestToDomain(request)
        useCase.createCustomer(mapper)
        return ResponseEntity.status(HttpStatus.CREATED).build()
    }
    @GetMapping("/clientes")
    fun getAllCustomer(): ResponseEntity<Any> {
        val customers = useCase.listAllCustomers().map {
            CustomerMapper().requestToDomain(it)
        }

        return ResponseEntity.status(HttpStatus.OK).body(customers)
    }
}