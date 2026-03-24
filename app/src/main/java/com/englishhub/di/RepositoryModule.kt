package com.englishhub.di

import com.englishhub.repository.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

// Nota: Como los repositorios tienen @Inject constructor, 
// no es estrictamente necesario un Provide a menos que sean interfaces.
// Este modulo se queda como placeholder si se necesitan implementaciones de interfaces en el futuro.
@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    // @Provides
    // @Singleton
    // fun provideSomething(): Interface = Implementation()
}
