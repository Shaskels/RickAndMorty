package com.example.rickandmorty.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.rickandmorty.data.local.entity.RemoteKeyEntity.Companion.TABLE_NAME

@Entity(tableName = TABLE_NAME)
data class RemoteKeyEntity(
    @PrimaryKey val characterId: Int,
    val prevKey: Int?,
    val nextKey: Int?
) {
    companion object{
        const val TABLE_NAME = "remoteKey"
    }
}