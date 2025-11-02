package com.example.rickandmorty.ui.screen

import kotlinx.serialization.Serializable

sealed interface Routes {
    @Serializable
    object CharacterList: Routes

    @Serializable
    object FiltersList: Routes

    @Serializable
    data class Character(val id: Int): Routes

}