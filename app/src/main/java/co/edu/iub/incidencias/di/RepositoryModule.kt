package co.edu.iub.incidencias.di

import co.edu.iub.incidencias.data.repository.AuthRepositoryImpl
import co.edu.iub.incidencias.data.repository.CatalogoRepositoryImpl
import co.edu.iub.incidencias.data.repository.IncidenciaRepositoryImpl
import co.edu.iub.incidencias.data.repository.QrRepositoryImpl
import co.edu.iub.incidencias.data.repository.UsuarioRepositoryImpl
import co.edu.iub.incidencias.domain.repository.AuthRepository
import co.edu.iub.incidencias.domain.repository.CatalogoRepository
import co.edu.iub.incidencias.domain.repository.IncidenciaRepository
import co.edu.iub.incidencias.domain.repository.QrRepository
import co.edu.iub.incidencias.domain.repository.UsuarioRepository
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
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindIncidenciaRepository(impl: IncidenciaRepositoryImpl): IncidenciaRepository

    @Binds
    @Singleton
    abstract fun bindQrRepository(impl: QrRepositoryImpl): QrRepository

    @Binds
    @Singleton
    abstract fun bindCatalogoRepository(impl: CatalogoRepositoryImpl): CatalogoRepository

    @Binds
    @Singleton
    abstract fun bindUsuarioRepository(impl: UsuarioRepositoryImpl): UsuarioRepository
}
