package co.edu.iub.incidencias.domain.repository

import co.edu.iub.incidencias.domain.model.AuthSession
import co.edu.iub.incidencias.domain.model.User

interface AuthRepository {
    suspend fun login(correo: String, password: String): AuthSession
    suspend fun me(): User
    suspend fun saveToken(token: String)
    suspend fun logout()
    suspend fun loadToken(): String?
}
