package com.consiginado.customerbe.adapter.persistence

import com.consiginado.customerbe.adapter.persistence.mapper.CustomerMapper
import com.consiginado.customerbe.application.ports.output.CustomerRepository
import com.consiginado.customerbe.domain.model.Customer
import org.springframework.stereotype.Repository
import java.util.Objects.isNull

@Repository
class CustomerRepositoryImpl(
    private val repository: CustomerRepositoryJpa
): CustomerRepository {
    override fun save(customer: Customer) {
        val mapper = CustomerMapper().domainToEntity(customer)
        repository.save(mapper)
    }

    override fun listAll(): List<Customer> {
        val customers = repository.findAll()

        return customers.map {
            CustomerMapper().entityToDomain(it)}
    }

    override fun findByCpf(cpf: String): Boolean{
        return repository.findByCpf(cpf).isPresent
    }
}