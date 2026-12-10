package co.edu.iub.incidencias.ui.state

import co.edu.iub.incidencias.domain.model.*

data class CatalogoUiState(
    val cargando: Boolean = false,
    val guardando: Boolean = false,
    val error: String? = null,
    val mensaje: String? = null,
    val edificios: List<Edificio> = emptyList(),
    val ubicaciones: List<Ubicacion> = emptyList(),
    val categorias: List<Categoria> = emptyList(),
    val prioridades: List<Prioridad> = emptyList(),
    val estados: List<EstadoIncidencia> = emptyList(),
    val qrs: List<QrUbicacion> = emptyList(),
    val roles: List<Rol> = emptyList()
)
