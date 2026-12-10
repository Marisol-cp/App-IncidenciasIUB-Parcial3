package co.edu.iub.incidencias.ui.state

import co.edu.iub.incidencias.domain.model.User

data class AuthUiState(
    val checkingSession: Boolean = true,
    val isLoggedIn: Boolean = false,
    val loading: Boolean = false,
    val error: String? = null,
    val correo: String = "",
    val password: String = "",
    val user: User? = null
)
