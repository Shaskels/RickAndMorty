package com.example.rickandmorty.presentation

import com.example.rickandmorty.domain.entity.Character

sealed interface CharacterState {
    data object Error: CharacterState
    data object Initial: CharacterState
    data object Loading: CharacterState
    data class Content(val character: Character): CharacterState
}