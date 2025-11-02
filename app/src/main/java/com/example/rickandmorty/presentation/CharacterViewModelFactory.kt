package com.example.rickandmorty.presentation

import dagger.assisted.AssistedFactory

@AssistedFactory
interface CharacterViewModelFactory {
    fun create(characterId: Int): CharacterViewModel
}