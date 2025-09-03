package com.consiginado.customerbe.domain.enums

enum class SegmentType {
    Varejo,
    Uniclass,
    Person;


    companion object {
        fun getValue(name: String) = when(name) {
            Varejo.name -> 2.2
            Uniclass.name -> 1.1
            Person.name -> 1.2
            else -> 0
        }
    }
}