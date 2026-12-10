package co.edu.iub.incidencias.ui.state

import co.edu.iub.incidencias.domain.model.User

data class PerfilUiState(
    val cargando: Boolean = false,
    val error: String? = null,
    val usuario: User? = null
)
