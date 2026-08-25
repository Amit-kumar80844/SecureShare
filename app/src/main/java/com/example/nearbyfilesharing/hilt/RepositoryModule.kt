package com.example.nearbyfilesharing.hilt

import com.example.nearbyfilesharing.domain.PracticeRepository
import com.example.nearbyfilesharing.data.PracticeRepositoryImpl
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
    abstract fun bindPracticeRepository(
        implementation: PracticeRepositoryImpl
    ): PracticeRepository
}

