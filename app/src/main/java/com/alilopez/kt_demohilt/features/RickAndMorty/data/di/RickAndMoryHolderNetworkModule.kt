package com.alilopez.kt_demohilt.features.RickAndMorty.data.di

import com.alilopez.kt_demohilt.features.RickAndMorty.data.datasources.api.RickAndMortyApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RickAndMoryHolderNetworkModule {
    @Provides
    @Singleton
    fun provideRickAndMortyApi(@Named("RickAndMorty") retrofit: Retrofit): RickAndMortyApi {
        return retrofit.create(RickAndMortyApi::class.java)
    }
}
