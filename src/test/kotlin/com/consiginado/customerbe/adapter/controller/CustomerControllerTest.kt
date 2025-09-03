package com.consiginado.customerbe.adapter.controller

import com.consiginado.customerbe.adapter.controller.model.CustomerRequest
import com.consiginado.customerbe.application.ports.input.CustomerUseCase
import com.consiginado.customerbe.domain.model.Customer
import io.mockk.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions
import org.springframework.http.HttpStatus


class CustomerControllerTest {
    private val useCaseMock = mockk<CustomerUseCase>()

    private val customerController = CustomerController(
        useCaseMock
    )

    @BeforeEach
    fun beforeEach(){
        every{ useCaseMock.createCustomer(any())} just runs
        every{ useCaseMock.listAllCustomers()} returns listOf(getCustomer())
    }

    @Test
    fun `should return success`() {
        val request = getCustomerRequest()

        val execute = customerController.createCustomer(request)

        Assertions.assertEquals(execute.statusCode, HttpStatus.CREATED)
    }

    @Test
    fun `should return a list of customers`() {
        val customerResponse = getCustomer()

        val execute = useCaseMock.listAllCustomers()

        Assertions.assertEquals(execute.size, 1)
        Assertions.assertEquals(execute[0].cpf, customerResponse.cpf)
        Assertions.assertEquals(execute[0].name, customerResponse.name)
        Assertions.assertEquals(execute[0].segment, customerResponse.segment)
        Assertions.assertEquals(execute[0].holder, customerResponse.holder)
        Assertions.assertEquals(execute[0].partnership, customerResponse.partnership)
    }

    private fun getCustomer(): Customer{
        return Customer(
            123,
            "123456789-45",
            "Maria das Dores",
            true,
            "Uniclass",
            "Inss"
        )
    }

    private fun getCustomerRequest(): CustomerRequest{
        return CustomerRequest(
            "123456789-45",
            "Maria das Dores",
            true,
            "Uniclass",
            "Inss"
        )
    }
}