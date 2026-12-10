package co.edu.iub.incidencias.di

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/**
 * Los casos de uso usan @Inject constructor, por lo que Hilt los provee automáticamente.
 * Este módulo se mantiene para conservar la estructura del proyecto.
 */
@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule
