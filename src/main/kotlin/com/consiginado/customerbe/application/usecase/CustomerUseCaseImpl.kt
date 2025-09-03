package com.consiginado.customerbe.application.usecase

import com.consiginado.customerbe.application.errorException.CustomerException
import com.consiginado.customerbe.application.errorException.InvalidCPFException
import com.consiginado.customerbe.application.ports.input.CustomerUseCase
import com.consiginado.customerbe.application.ports.output.CustomerRepository
import com.consiginado.customerbe.domain.model.Customer
import org.springframework.stereotype.Service

@Service
class CustomerUseCaseImpl(
    private val repository: CustomerRepository
): CustomerUseCase {
    override fun createCustomer(customer: Customer) {
        if(!validateFormatCpf(customer.cpf))
                throw InvalidCPFException()
        if (!repository.findByCpf(customer.cpf))
                repository.save(customer)
        else
            throw CustomerException()
    }

    override fun listAllCustomers(): List<Customer> {
        try {
            return repository.listAll()
        }catch (ex: Exception){
            throw ex
        }
    }

    private fun validateFormatCpf(cpf: String): Boolean{
        return cpf.matches(Regex("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}"))
    }
}