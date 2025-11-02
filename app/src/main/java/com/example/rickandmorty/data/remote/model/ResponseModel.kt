package com.example.rickandmorty.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class ResponseModel(
    val info: InfoModel,
    val results: List<CharacterModel>
)