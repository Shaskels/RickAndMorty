package com.example.rickandmorty.domain.entity

data class Filters (
    val name: String = "",
    val status: Status? = null,
    val species: String = "",
    val type: String = "",
    val gender: Gender? = null
)