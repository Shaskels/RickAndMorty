package com.example.rickandmorty.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class InfoModel(
    val count: Int,
    val pages: Int,
    val next: String?,
    val prev: String?
)