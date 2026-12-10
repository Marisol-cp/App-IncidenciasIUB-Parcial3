package co.edu.iub.incidencias.ui.state

import co.edu.iub.incidencias.domain.model.Rol
import co.edu.iub.incidencias.domain.model.User

data class UsuariosUiState(
    val cargando: Boolean = false,
    val guardando: Boolean = false,
    val error: String? = null,
    val mensaje: String? = null,
    val usuarios: List<User> = emptyList(),
    val roles: List<Rol> = emptyList(),
    val seleccionado: User? = null
)
