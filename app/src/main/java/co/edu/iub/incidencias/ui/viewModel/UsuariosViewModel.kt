package co.edu.iub.incidencias.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.iub.incidencias.domain.repository.CatalogoRepository
import co.edu.iub.incidencias.domain.repository.UsuarioRepository
import co.edu.iub.incidencias.ui.state.UsuariosUiState
import co.edu.iub.incidencias.core.util.userMessage
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UsuariosViewModel @Inject constructor(
    private val repo: UsuarioRepository,
    private val catalogoRepo: CatalogoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(UsuariosUiState())
    val uiState = _uiState.asStateFlow()

    fun cargar() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            try {
                val items = repo.listar()
                val roles = runCatching { catalogoRepo.roles() }.getOrDefault(emptyList())
                _uiState.update { it.copy(cargando = false, usuarios = items, roles = roles) }
            } catch (e: Exception) {
                _uiState.update { it.copy(cargando = false, error = e.userMessage("No se pudieron cargar los usuarios")) }
            }
        }
    }

    fun seleccionar(publicId: String) {
        val u = _uiState.value.usuarios.firstOrNull { it.publicId == publicId }
        _uiState.update { it.copy(seleccionado = u, error = null) }
    }

    fun limpiarSeleccion() = _uiState.update { it.copy(seleccionado = null) }
    fun limpiarMensaje() = _uiState.update { it.copy(mensaje = null, error = null) }

    fun crear(correo: String, nombre: String, apellido: String, password: String, rolCodigo: String, onDone: () -> Unit = {}) {
        viewModelScope.launch {
            _uiState.update { it.copy(guardando = true, error = null, mensaje = null) }
            try {
                repo.crear(correo.trim(), nombre.trim(), apellido.trim(), password, rolCodigo.trim().uppercase())
                _uiState.update { it.copy(guardando = false, mensaje = "Usuario creado") }
                cargar(); onDone()
            } catch (e: Exception) {
                _uiState.update { it.copy(guardando = false, error = e.userMessage("No se pudo crear el usuario")) }
            }
        }
    }

    fun actualizar(publicId: String, correo: String?, nombre: String?, apellido: String?, password: String?, rolCodigo: String?, onDone: () -> Unit = {}) {
        viewModelScope.launch {
            _uiState.update { it.copy(guardando = true, error = null, mensaje = null) }
            try {
                val pass = password?.takeIf { it.isNotBlank() }
                repo.actualizar(publicId, correo?.trim()?.ifBlank { null }, nombre?.trim()?.ifBlank { null }, apellido?.trim()?.ifBlank { null }, pass, rolCodigo?.trim()?.uppercase()?.ifBlank { null })
                _uiState.update { it.copy(guardando = false, mensaje = "Usuario actualizado") }
                cargar(); onDone()
            } catch (e: Exception) {
                _uiState.update { it.copy(guardando = false, error = e.userMessage("No se pudo actualizar el usuario")) }
            }
        }
    }

    fun desactivar(publicId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(guardando = true, error = null, mensaje = null) }
            try {
                repo.desactivar(publicId)
                _uiState.update { it.copy(guardando = false, mensaje = "Usuario desactivado", seleccionado = null) }
                cargar()
            } catch (e: Exception) {
                _uiState.update { it.copy(guardando = false, error = e.userMessage("No se pudo desactivar el usuario")) }
            }
        }
    }
}
