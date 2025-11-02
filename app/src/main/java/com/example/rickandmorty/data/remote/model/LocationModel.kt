package com.example.rickandmorty.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class LocationModel(
    val name: String,
    val url: String,
)