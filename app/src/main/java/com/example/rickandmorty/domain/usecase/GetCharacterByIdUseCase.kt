package com.example.rickandmorty.domain.usecase

import com.example.rickandmorty.domain.entity.Character
import com.example.rickandmorty.domain.repository.CharacterRepository
import javax.inject.Inject

class GetCharacterByIdUseCase @Inject constructor(private val characterRepository: CharacterRepository) :
    suspend (Int) -> Character by characterRepository::getCharacterById