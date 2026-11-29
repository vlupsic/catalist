package com.example.catalist.di

import com.example.catalist.repository.CatRepository
import com.example.catalist.repository.CatRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindCatRepository(
        impl: CatRepositoryImpl
    ): CatRepository
}


