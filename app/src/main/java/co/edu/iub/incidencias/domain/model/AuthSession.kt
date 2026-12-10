package co.edu.iub.incidencias.domain.model

data class AuthSession(
    val accessToken: String,
    val tokenType: String,
    val expiresIn: Int
)
