package com.alilopez.kt_demohilt.features.RickAndMorty.data.datasources.mapper

import com.alilopez.kt_demohilt.features.RickAndMorty.data.datasources.models.PersonajeDto
import com.alilopez.kt_demohilt.features.RickAndMorty.domain.entities.Character

fun PersonajeDto.toDomain(): Character {
    return Character(
       id = this.id,
       name = this.name,
       status = this.status,
       species = this.species,
       gender = this.gender,
    )
}