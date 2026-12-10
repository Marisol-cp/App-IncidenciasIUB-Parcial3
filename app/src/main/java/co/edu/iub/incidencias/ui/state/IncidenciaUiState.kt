package co.edu.iub.incidencias.ui.state

import co.edu.iub.incidencias.domain.model.*

data class IncidenciaUiState(
    val cargandoLista: Boolean = false,
    val cargandoDetalle: Boolean = false,
    val cargandoOpciones: Boolean = false,
    val enviando: Boolean = false,
    val error: String? = null,
    val mensaje: String? = null,
    val incidencias: List<Incidencia> = emptyList(),
    val incidenciaSeleccionada: Incidencia? = null,
    val opciones: IncidenciaOpciones? = null,
    val qrContext: QrContext? = null,
    val busqueda: String = "",
    // formulario
    val titulo: String = "",
    val descripcion: String = "",
    val categoriaSeleccionadaId: String? = null,
    val prioridadSeleccionadaId: String? = null,

    // gestion/asignacion
    val disponibles: List<IncidenciaGestion> = emptyList(),
    val asignadas: List<IncidenciaGestion> = emptyList(),
    val areas: List<AreaResponsable> = emptyList(),
    val estadosCatalogo: List<EstadoIncidencia> = emptyList(),
    val asignacionesIncidencia: List<Asignacion> = emptyList(),
    val historial: List<HistorialEstado> = emptyList(),
    val estadoActual: EstadoActual? = null,
    val cargandoGestion: Boolean = false,
    val accionEnCurso: Boolean = false
)
