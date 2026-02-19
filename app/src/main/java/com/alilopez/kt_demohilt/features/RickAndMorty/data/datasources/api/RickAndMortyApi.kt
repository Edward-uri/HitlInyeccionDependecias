package com.alilopez.kt_demohilt.features.RickAndMorty.data.datasources.api

import com.alilopez.kt_demohilt.features.RickAndMorty.data.datasources.models.CharacterResponse
import retrofit2.http.GET

interface RickAndMortyApi {
    @GET("character")
    suspend fun getCharacter(): CharacterResponse
}
