package com.example.rickandmorty.data.remote.model

import com.example.rickandmorty.data.local.entity.CharacterEntity
import com.example.rickandmorty.data.local.entity.getGender
import com.example.rickandmorty.data.local.entity.getStatus
import com.example.rickandmorty.domain.entity.Character

fun CharacterModel.toDatabaseEntity(): CharacterEntity = CharacterEntity(
    this.id,
    this.name,
    this.status,
    this.species,
    this.type,
    this.gender,
    this.image,
    this.origin.name,
    this.location.name,
)

fun CharacterModel.toDomainEntity(): Character = Character(
    this.id,
    this.name,
    getGender(this.gender),
    getStatus(this.status),
    this.type,
    this.species,
    this.image,
    this.origin.name,
    this.location.name,

)