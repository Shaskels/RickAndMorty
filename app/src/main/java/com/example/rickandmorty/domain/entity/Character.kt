package com.example.rickandmorty.domain.entity

data class Character(
    val id: Int,
    val name: String,
    val gender: Gender,
    val status: Status,
    val type: String,
    val species: String,
    val image: String,
    val origin: String,
    val location: String,
)