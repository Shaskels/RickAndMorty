package com.example.rickandmorty.domain.repository

import androidx.paging.PagingData
import com.example.rickandmorty.domain.entity.Character
import com.example.rickandmorty.domain.entity.Filters
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {

    fun getCharactersByFilters(filters: Filters): Flow<PagingData<Character>>

    suspend fun getCharacterById(id: Int): Character
}