package co.edu.iub.incidencias.data.repository

import co.edu.iub.incidencias.core.session.SessionManager
import co.edu.iub.incidencias.data.mapper.response.toDomain
import co.edu.iub.incidencias.data.remote.AuthApi
import co.edu.iub.incidencias.domain.model.AuthSession
import co.edu.iub.incidencias.domain.model.User
import co.edu.iub.incidencias.domain.repository.AuthRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val api: AuthApi,
    private val sessionManager: SessionManager
) : AuthRepository {
    override suspend fun login(correo: String, password: String): AuthSession {
        return api.login(correo, password).toDomain()
    }

    override suspend fun me(): User = api.me().toDomain()

    override suspend fun saveToken(token: String) {
        sessionManager.saveToken(token)
        sessionManager.updateCache(token)
    }

    override suspend fun logout() {
        sessionManager.clear()
        sessionManager.updateCache(null)
    }

    override suspend fun loadToken(): String? = sessionManager.loadToken()
}
