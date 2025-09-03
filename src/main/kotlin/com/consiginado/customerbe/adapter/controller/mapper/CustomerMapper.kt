package com.consiginado.customerbe.adapter.controller.mapper

import com.consiginado.customerbe.adapter.controller.model.CustomerRequest
import com.consiginado.customerbe.adapter.controller.model.CustomerResponse
import com.consiginado.customerbe.domain.model.Customer

class CustomerMapper {
    fun requestToDomain(request: CustomerRequest) =Customer(
        name = request.nome,
        cpf = request.cpf,
        partnership = request.partnership,
        segment = request.segment,
        holder = request.holder
    )

    fun requestToDomain(domain: Customer) = CustomerResponse(
        id= domain.id,
        cpf = domain.cpf,
        nome = domain.name,
        partnership = domain.partnership,
        segment = domain.segment,
        holder = domain.holder
    )


}