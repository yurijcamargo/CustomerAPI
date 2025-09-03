package com.consiginado.customerbe.adapter.persistence.mapper

import com.consiginado.customerbe.adapter.persistence.entity.CustomerData
import com.consiginado.customerbe.domain.model.Customer

class CustomerMapper {
    fun domainToEntity(from: Customer): CustomerData =
        CustomerData(
            id = from.id,
            name = from.name,
            cpf = from.cpf,
            partnership = from.partnership,
            segment = from.segment,
            holder = from.holder
        )

    fun entityToDomain(from: CustomerData): Customer =
        Customer(
            id = from.id,
            name = from.name,
            cpf = from.cpf,
            partnership = from.partnership,
            segment = from.segment,
            holder = from.holder
        )
}