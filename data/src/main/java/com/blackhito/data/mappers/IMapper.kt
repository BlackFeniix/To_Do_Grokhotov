package com.blackhito.data.mappers

interface IMapper<F, T> {
    fun mapFrom(from: F): T
}