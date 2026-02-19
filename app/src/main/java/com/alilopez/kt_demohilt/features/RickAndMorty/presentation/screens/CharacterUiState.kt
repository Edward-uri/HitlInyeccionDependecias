package com.alilopez.kt_demohilt.features.RickAndMorty.presentation.screens

import com.alilopez.kt_demohilt.features.RickAndMorty.domain.entities.Character

data class CharacterUiState(
    val isLoading: Boolean = false,
    val characters: List<Character> = emptyList(),
    val error: String? = null
)
