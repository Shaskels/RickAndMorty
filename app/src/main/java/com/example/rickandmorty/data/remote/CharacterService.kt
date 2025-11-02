package com.example.rickandmorty.data.remote

import com.example.rickandmorty.data.remote.model.ResponseModel
import retrofit2.http.GET
import retrofit2.http.Query

interface CharacterService {
    @GET("character/")
    suspend fun getCharacters(
        @Query("page")
        page: Int,
    ): ResponseModel

    @GET("character/")
    suspend fun getCharactersByFilters(
        @Query("page")
        page: Int,
        @Query("name")
        characterName: String?,
        @Query("status")
        characterStatus: String?,
        @Query("species")
        characterSpecies: String?,
        @Query("type")
        characterType: String?,
        @Query("gender")
        characterGender: String?
    ): ResponseModel
}