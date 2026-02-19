package com.alilopez.kt_demohilt.features.RickAndMorty.data.di

import com.alilopez.kt_demohilt.features.RickAndMorty.data.repositories.CharacterRepositoryImpl
import com.alilopez.kt_demohilt.features.RickAndMorty.domain.repositories.CharacterRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindCharacterRepository(
        characterRepositoryImpl: CharacterRepositoryImpl
    ): CharacterRepository
}
