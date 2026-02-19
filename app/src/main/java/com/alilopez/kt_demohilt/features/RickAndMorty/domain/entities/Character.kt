package com.alilopez.kt_demohilt.features.RickAndMorty.domain.entities

data class Character (
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val gender: String
) {}