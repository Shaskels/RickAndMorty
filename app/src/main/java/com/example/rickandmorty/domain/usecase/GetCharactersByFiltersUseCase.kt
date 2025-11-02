package com.example.rickandmorty.domain.usecase

import androidx.paging.PagingData
import com.example.rickandmorty.domain.entity.Character
import com.example.rickandmorty.domain.entity.Filters
import com.example.rickandmorty.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCharactersByFiltersUseCase @Inject constructor(private val characterRepository: CharacterRepository) :
        (Filters) -> Flow<PagingData<Character>> by characterRepository::getCharactersByFilters
