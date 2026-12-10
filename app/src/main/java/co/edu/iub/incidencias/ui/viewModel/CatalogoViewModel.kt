package co.edu.iub.incidencias.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.iub.incidencias.domain.repository.CatalogoRepository
import co.edu.iub.incidencias.ui.state.CatalogoUiState
import co.edu.iub.incidencias.core.util.userMessage
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CatalogoViewModel @Inject constructor(
    private val repo: CatalogoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CatalogoUiState())
    val uiState = _uiState.asStateFlow()

    fun cargarTodo() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            try {
                val edificios = repo.edificios()
                val ubicaciones = repo.ubicaciones()
                val categorias = repo.categorias()
                val prioridades = repo.prioridades()
                val estados = repo.estados()
                val qrs = runCatching { repo.qrs() }.getOrDefault(emptyList())
                val roles = runCatching { repo.roles() }.getOrDefault(emptyList())
                _uiState.update { it.copy(cargando = false, edificios = edificios, ubicaciones = ubicaciones, categorias = categorias, prioridades = prioridades, estados = estados, qrs = qrs, roles = roles) }
            } catch (e: Exception) {
                _uiState.update { it.copy(cargando = false, error = e.userMessage("No se pudieron cargar los catálogos")) }
            }
        }
    }

    fun limpiarMensaje() = _uiState.update { it.copy(mensaje = null, error = null) }

    private fun <T> op(mensajeOk: String, block: suspend () -> T) {
        viewModelScope.launch {
            _uiState.update { it.copy(guardando = true, error = null, mensaje = null) }
            try {
                block()
                _uiState.update { it.copy(guardando = false, mensaje = mensajeOk) }
                cargarTodo()
            } catch (e: Exception) {
                _uiState.update { it.copy(guardando = false, error = e.userMessage("Operación no completada")) }
            }
        }
    }

    fun crearEdificio(codigo: String, nombre: String) = op("Edificio creado") { repo.crearEdificio(codigo, nombre) }
    fun actualizarEdificio(id: String, codigo: String?, nombre: String?, estado: Boolean?) = op("Edificio actualizado") { repo.actualizarEdificio(id, codigo, nombre, estado) }
    fun eliminarEdificio(id: String) = op("Edificio desactivado") { repo.eliminarEdificio(id) }

    fun crearUbicacion(edificioPublicId: String, codigo: String, nombre: String, piso: String, tipo: String) = op("Ubicación creada") { repo.crearUbicacion(edificioPublicId, codigo, nombre, piso, tipo) }
    fun actualizarUbicacion(id: String, edificioPublicId: String?, codigo: String?, nombre: String?, piso: String?, tipo: String?, estado: Boolean?) = op("Ubicación actualizada") { repo.actualizarUbicacion(id, edificioPublicId, codigo, nombre, piso, tipo, estado) }
    fun eliminarUbicacion(id: String) = op("Ubicación desactivada") { repo.eliminarUbicacion(id) }

    fun crearCategoria(codigo: String, nombre: String, descripcion: String?) = op("Categoría creada") { repo.crearCategoria(codigo, nombre, descripcion?.ifBlank { null }) }
    fun actualizarCategoria(id: String, codigo: String?, nombre: String?, descripcion: String?, estado: Boolean?) = op("Categoría actualizada") { repo.actualizarCategoria(id, codigo, nombre, descripcion, estado) }
    fun eliminarCategoria(id: String) = op("Categoría desactivada") { repo.eliminarCategoria(id) }

    fun crearPrioridad(codigo: String, nombre: String, nivel: Int) = op("Prioridad creada") { repo.crearPrioridad(codigo, nombre, nivel) }
    fun actualizarPrioridad(id: String, codigo: String?, nombre: String?, nivel: Int?, estado: Boolean?) = op("Prioridad actualizada") { repo.actualizarPrioridad(id, codigo, nombre, nivel, estado) }
    fun eliminarPrioridad(id: String) = op("Prioridad desactivada") { repo.eliminarPrioridad(id) }

    fun crearEstado(codigo: String, nombre: String, orden: Int, esFinal: Boolean) = op("Estado creado") { repo.crearEstado(codigo, nombre, orden, esFinal) }
    fun actualizarEstado(id: String, codigo: String?, nombre: String?, orden: Int?, esFinal: Boolean?, estado: Boolean?) = op("Estado actualizado") { repo.actualizarEstado(id, codigo, nombre, orden, esFinal, estado) }
    fun eliminarEstado(id: String) = op("Estado desactivado") { repo.eliminarEstado(id) }

    fun crearQr(ubicacionPublicId: String, etiqueta: String, venceEn: String?) = op("QR creado") { repo.crearQr(ubicacionPublicId, etiqueta, venceEn?.ifBlank { null }) }
    fun actualizarQr(id: String, ubicacionPublicId: String?, etiqueta: String?, venceEn: String?, estado: Boolean?) = op("QR actualizado") { repo.actualizarQr(id, ubicacionPublicId, etiqueta, venceEn, estado) }
    fun eliminarQr(id: String) = op("QR desactivado") { repo.eliminarQr(id) }

    fun crearRol(codigo: String, nombre: String) = op("Rol creado") { repo.crearRol(codigo, nombre) }
    fun actualizarRol(id: String, codigo: String?, nombre: String?, estado: Boolean?) = op("Rol actualizado") { repo.actualizarRol(id, codigo, nombre, estado) }
    fun eliminarRol(id: String) = op("Rol desactivado") { repo.eliminarRol(id) }
}
