package com.example.rickandmorty.data.local.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.rickandmorty.data.local.entity.CharacterEntity

@Dao
interface CharacterDao {

    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    suspend fun insertAll(recipes: List<CharacterEntity>)

    @Update
    suspend fun updateRecipe(recipe: CharacterEntity)

    @Query(
        "SELECT * FROM ${CharacterEntity.Companion.TABLE_NAME} WHERE id = :id"
    )
    suspend fun getByApiId(id: Int): CharacterEntity

    @Query(
        "SELECT * FROM ${CharacterEntity.Companion.TABLE_NAME} WHERE name LIKE '%' || :name || '%' " +
                "AND status LIKE :status || '%' " +
                "AND species LIKE '%' || :species || '%' " +
                "AND type LIKE '%' || :type || '%' " +
                "AND gender LIKE :gender || '%' ORDER BY id ASC"
    )
    fun getAllByFilters(name: String, status: String, species: String, type: String, gender: String): PagingSource<Int, CharacterEntity>

    @Query("DELETE FROM ${CharacterEntity.Companion.TABLE_NAME}")
    suspend fun deleteAll()
}