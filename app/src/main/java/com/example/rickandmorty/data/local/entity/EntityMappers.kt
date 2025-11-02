package com.example.rickandmorty.data.local.entity

import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.text.toLowerCase
import com.example.rickandmorty.domain.entity.Character
import com.example.rickandmorty.domain.entity.Gender
import com.example.rickandmorty.domain.entity.Status

fun CharacterEntity.toDomainEntity(): Character = Character(
    this.id,
    this.name,
    getGender(this.gender),
    getStatus(this.status),
    this.type,
    this.species,
    this.image,
    this.origin,
    this.location,
)
fun getStatus(status: String): Status {
    return when (status.toLowerCase(Locale.current)) {
        "alive" -> Status.ALIVE
        "dead" -> Status.DEAD
        "unknown" -> Status.UNKNOWN
        else -> Status.UNKNOWN
    }
}
fun getGender(gender: String): Gender {
    return when(gender.toLowerCase(Locale.current)) {
        "male" -> Gender.MALE
        "female" -> Gender.FEMALE
        "unknown" -> Gender.UNKNOWN
        else -> Gender.UNKNOWN
    }
}