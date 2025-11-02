package com.example.rickandmorty.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class OriginModel(
    val name: String,
    val url: String,
)