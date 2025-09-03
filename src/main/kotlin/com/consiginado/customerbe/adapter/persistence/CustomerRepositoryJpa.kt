package com.consiginado.customerbe.adapter.persistence

import com.consiginado.customerbe.adapter.persistence.entity.CustomerData
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*


interface CustomerRepositoryJpa: JpaRepository<CustomerData, Long> {
    fun findByCpf(cpf: String): Optional<CustomerData>

}