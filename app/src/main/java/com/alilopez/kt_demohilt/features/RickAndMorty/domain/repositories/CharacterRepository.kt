package com.alilopez.kt_demohilt.features.RickAndMorty.domain.repositories

import com.alilopez.kt_demohilt.features.RickAndMorty.domain.entities.Character

interface CharacterRepository {
    suspend fun getCharacter(): List<Character>
}