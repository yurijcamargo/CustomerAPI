package com.consiginado.customerbe.application.usecase

import com.consiginado.customerbe.application.errorException.CustomerException
import com.consiginado.customerbe.application.errorException.InvalidCPFException
import com.consiginado.customerbe.application.ports.output.CustomerRepository
import com.consiginado.customerbe.domain.model.Customer
import io.mockk.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions

class CustomerUseCaseTest {
    private val repositoryMock = mockk<CustomerRepository>()
    private val useCase = CustomerUseCaseImpl(repositoryMock)

    private fun getCustomer(): Customer {
        return Customer(
            123,
            "123.457.890-45",
            "Maria das Dores",
            true,
            "Uniclass",
            "Inss"
        )
    }

    @BeforeEach
    fun beforeEach(){
        every { repositoryMock.save(any()) } just runs
        every { repositoryMock.findByCpf(any()) } returns false
    }
    @Test
    fun `Should create customer with success`() {
        useCase.createCustomer(getCustomer())

        verify (exactly = 1) {repositoryMock.findByCpf(any())}
        verify(exactly = 1) { repositoryMock.save(any()) }
    }

    @Test
    fun `should return error invalid cpf`() {
        every{ repositoryMock.save(any())} throws InvalidCPFException()

        Assertions.assertThrows(InvalidCPFException::class.java) {
            useCase.createCustomer(getCustomer().copy(
                cpf = "123.1233.213-33"
            ))
        }
    }

    @Test
    fun `should return error `() {
        every{ repositoryMock.findByCpf(any())} throws CustomerException()

        Assertions.assertThrows(CustomerException::class.java) {
            useCase.createCustomer(getCustomer())
        }
    }
}