package com.alilopez.kt_demohilt.features.RickAndMorty.domain.usecases

import com.alilopez.kt_demohilt.features.RickAndMorty.domain.entities.Character
import com.alilopez.kt_demohilt.features.RickAndMorty.domain.repositories.CharacterRepository
import javax.inject.Inject

class GetCharacterUseCase @Inject constructor(
    private val repository: CharacterRepository
){

    suspend operator fun invoke(): Result<List<Character>> {
        return try {
            val characters = repository.getCharacter()
            Result.success(characters)
        } catch (e: Exception) {
            Result.failure(e)
        }

    }

}