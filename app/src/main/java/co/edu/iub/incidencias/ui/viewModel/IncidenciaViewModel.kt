package co.edu.iub.incidencias.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.iub.incidencias.domain.model.IncidenciaInput
import co.edu.iub.incidencias.domain.repository.IncidenciaRepository
import co.edu.iub.incidencias.domain.repository.CatalogoRepository
import co.edu.iub.incidencias.domain.usecase.incidencia.CrearIncidenciaUseCase
import co.edu.iub.incidencias.domain.usecase.incidencia.ListarIncidenciasUseCase
import co.edu.iub.incidencias.domain.usecase.incidencia.ObtenerIncidenciaUseCase
import co.edu.iub.incidencias.domain.usecase.incidencia.ObtenerOpcionesIncidenciaUseCase
import co.edu.iub.incidencias.domain.usecase.qr.ObtenerContextoQrUseCase
import co.edu.iub.incidencias.ui.state.IncidenciaUiState
import co.edu.iub.incidencias.core.util.userMessage
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class IncidenciaViewModel @Inject constructor(
    private val listarIncidenciasUseCase: ListarIncidenciasUseCase,
    private val obtenerIncidenciaUseCase: ObtenerIncidenciaUseCase,
    private val crearIncidenciaUseCase: CrearIncidenciaUseCase,
    private val obtenerOpcionesUseCase: ObtenerOpcionesIncidenciaUseCase,
    private val obtenerContextoQrUseCase: ObtenerContextoQrUseCase,
    private val repo: IncidenciaRepository,
    private val catalogoRepo: CatalogoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(IncidenciaUiState())
    val uiState = _uiState.asStateFlow()

    fun limpiarMensaje() = _uiState.update { it.copy(mensaje = null, error = null) }

    fun onBusquedaChange(value: String) = _uiState.update { it.copy(busqueda = value) }
    fun onTituloChange(value: String) = _uiState.update { it.copy(titulo = value) }
    fun onDescripcionChange(value: String) = _uiState.update { it.copy(descripcion = value) }
    fun onCategoriaChange(id: String) = _uiState.update { it.copy(categoriaSeleccionadaId = id) }
    fun onPrioridadChange(id: String) = _uiState.update { it.copy(prioridadSeleccionadaId = id) }

    fun cargarIncidencias() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargandoLista = true, error = null) }
            try {
                val items = listarIncidenciasUseCase()
                _uiState.update { it.copy(cargandoLista = false, incidencias = items) }
            } catch (e: Exception) {
                _uiState.update { it.copy(cargandoLista = false, error = e.userMessage("No se pudieron cargar las incidencias")) }
            }
        }
    }

    fun cargarDetalle(publicId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(cargandoDetalle = true, error = null) }
            try {
                val item = obtenerIncidenciaUseCase(publicId)
                _uiState.update { it.copy(cargandoDetalle = false, incidenciaSeleccionada = item) }
            } catch (e: Exception) {
                _uiState.update { it.copy(cargandoDetalle = false, error = e.userMessage("No se pudo cargar la incidencia")) }
            }
        }
    }

    fun cargarOpciones() {
        if (_uiState.value.opciones != null) return
        viewModelScope.launch {
            _uiState.update { it.copy(cargandoOpciones = true, error = null) }
            try {
                val opciones = obtenerOpcionesUseCase()
                _uiState.update { it.copy(cargandoOpciones = false, opciones = opciones) }
            } catch (e: Exception) {
                _uiState.update { it.copy(cargandoOpciones = false, error = e.userMessage("No se pudieron cargar las opciones")) }
            }
        }
    }

    fun resolverQr(raw: String) {
        val publicId = extraerPublicId(raw)
        if (publicId.isNullOrBlank()) {
            _uiState.update { it.copy(error = "El QR no contiene un identificador válido") }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(cargandoOpciones = true, error = null) }
            try {
                val ctx = obtenerContextoQrUseCase(publicId)
                _uiState.update { it.copy(cargandoOpciones = false, qrContext = ctx, error = null) }
            } catch (e: Exception) {
                _uiState.update { it.copy(cargandoOpciones = false, error = e.userMessage("No se pudo validar el QR")) }
            }
        }
    }

    fun limpiarQr() = _uiState.update { it.copy(qrContext = null) }

    fun crearIncidencia(onSuccess: (String) -> Unit) {
        val s = _uiState.value
        val qr = s.qrContext
        val categoriaId = s.categoriaSeleccionadaId
        val prioridadId = s.prioridadSeleccionadaId
        val titulo = s.titulo.trim()
        val descripcion = s.descripcion.trim()

        if (qr == null) { _uiState.update { it.copy(error = "Debes escanear un QR de ubicación") }; return }
        if (categoriaId.isNullOrBlank()) { _uiState.update { it.copy(error = "Selecciona una categoría") }; return }
        if (prioridadId.isNullOrBlank()) { _uiState.update { it.copy(error = "Selecciona una prioridad") }; return }
        if (titulo.isEmpty()) { _uiState.update { it.copy(error = "El título es obligatorio") }; return }
        if (descripcion.isEmpty()) { _uiState.update { it.copy(error = "La descripción es obligatoria") }; return }

        viewModelScope.launch {
            _uiState.update { it.copy(enviando = true, error = null) }
            try {
                val creada = crearIncidenciaUseCase(
                    IncidenciaInput(
                        solicitudId = UUID.randomUUID().toString(),
                        qrPublicId = qr.qrPublicId,
                        categoriaPublicId = categoriaId,
                        prioridadPublicId = prioridadId,
                        titulo = titulo,
                        descripcion = descripcion
                    )
                )
                _uiState.update {
                    it.copy(
                        enviando = false,
                        mensaje = "Incidencia creada. Folio: ${creada.folio}",
                        titulo = "",
                        descripcion = "",
                        categoriaSeleccionadaId = null,
                        prioridadSeleccionadaId = null,
                        qrContext = null
                    )
                }
                onSuccess(creada.publicId)
            } catch (e: Exception) {
                _uiState.update { it.copy(enviando = false, error = e.userMessage("No se pudo crear la incidencia")) }
            }
        }
    }

    fun cargarGestion() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargandoGestion = true, error = null) }
            try {
                val disponibles = runCatching { repo.disponibles() }.getOrDefault(emptyList())
                val asignadas = runCatching { repo.asignadas() }.getOrDefault(emptyList())
                val areas = runCatching { repo.areas() }.getOrDefault(emptyList())
                val estados = runCatching { catalogoRepo.estados() }.getOrDefault(emptyList())
                _uiState.update { it.copy(cargandoGestion = false, disponibles = disponibles, asignadas = asignadas, areas = areas, estadosCatalogo = estados) }
            } catch (e: Exception) {
                _uiState.update { it.copy(cargandoGestion = false, error = e.userMessage("No se pudo cargar la gestión")) }
            }
        }
    }

    fun cargarGestionDetalle(publicId: String) {
        viewModelScope.launch {
            try {
                val estado = runCatching { repo.estadoActual(publicId) }.getOrNull()
                val historial = runCatching { repo.historial(publicId) }.getOrDefault(emptyList())
                val asignaciones = runCatching { repo.asignacionesDeIncidencia(publicId) }.getOrDefault(emptyList())
                val areas = runCatching { repo.areas() }.getOrDefault(emptyList())
                val estados = runCatching { catalogoRepo.estados() }.getOrDefault(emptyList())
                _uiState.update { it.copy(estadoActual = estado, historial = historial, asignacionesIncidencia = asignaciones, areas = areas, estadosCatalogo = estados) }
            } catch (_: Exception) {
                // no bloquear detalle principal
            }
        }
    }

    fun tomarIncidencia(publicId: String) = accionGestion("Incidencia tomada") { repo.tomar(publicId); cargarGestion(); cargarGestionDetalle(publicId) }

    fun asignarIncidencia(publicId: String, responsablePublicId: String, areaPublicId: String?, observacion: String?) =
        accionGestion("Incidencia asignada") { repo.asignar(publicId, responsablePublicId, areaPublicId, observacion); cargarGestion(); cargarGestionDetalle(publicId) }

    fun cambiarEstado(publicId: String, estadoIncidenciaPublicId: String, observacion: String?) =
        accionGestion("Estado actualizado") { repo.cambiarEstado(publicId, estadoIncidenciaPublicId, observacion); cargarGestion(); cargarGestionDetalle(publicId); cargarDetalle(publicId) }

    private fun accionGestion(mensaje: String, block: suspend () -> Unit) {
        viewModelScope.launch {
            _uiState.update { it.copy(accionEnCurso = true, error = null, mensaje = null) }
            try {
                block()
                _uiState.update { it.copy(accionEnCurso = false, mensaje = mensaje) }
            } catch (e: Exception) {
                _uiState.update { it.copy(accionEnCurso = false, error = e.userMessage("No se pudo completar la acción")) }
            }
        }
    }

    private fun extraerPublicId(raw: String): String? {
        val trimmed = raw.trim()
        val uuidRegex = Regex("[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}")
        return uuidRegex.find(trimmed)?.value
    }
}
