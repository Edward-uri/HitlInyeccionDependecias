package com.alilopez.kt_demohilt.features.RickAndMorty.data.repositories

import android.util.Log
import com.alilopez.kt_demohilt.features.RickAndMorty.data.datasources.api.RickAndMortyApi
import com.alilopez.kt_demohilt.features.RickAndMorty.data.datasources.mapper.toDomain
import com.alilopez.kt_demohilt.features.RickAndMorty.domain.entities.Character
import com.alilopez.kt_demohilt.features.RickAndMorty.domain.repositories.CharacterRepository
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val api: RickAndMortyApi
) : CharacterRepository {

    override suspend fun getCharacter(): List<Character> {
        val response = api.getCharacter()
        return response.results.map { it.toDomain() }
    }
}