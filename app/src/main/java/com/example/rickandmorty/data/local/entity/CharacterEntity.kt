package com.example.rickandmorty.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.rickandmorty.data.local.entity.CharacterEntity.Companion.TABLE_NAME

@Entity(tableName = TABLE_NAME)
data class CharacterEntity(
    @PrimaryKey
    @ColumnInfo(name = ID_COLUMN_NAME)
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val type: String,
    val gender: String,
    val image: String,
    val origin: String,
    val location: String,
) {
    companion object{
        const val TABLE_NAME = "Character"
        const val ID_COLUMN_NAME = "id"
    }
}