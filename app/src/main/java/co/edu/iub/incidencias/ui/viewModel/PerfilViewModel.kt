package co.edu.iub.incidencias.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.iub.incidencias.domain.usecase.auth.GetMeUseCase
import co.edu.iub.incidencias.ui.state.PerfilUiState
import co.edu.iub.incidencias.core.util.userMessage
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PerfilViewModel @Inject constructor(
    private val getMeUseCase: GetMeUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(PerfilUiState())
    val uiState = _uiState.asStateFlow()

    init { cargar() }

    fun cargar() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            try {
                val user = getMeUseCase()
                _uiState.update { it.copy(cargando = false, usuario = user) }
            } catch (e: Exception) {
                _uiState.update { it.copy(cargando = false, error = e.userMessage("No se pudo cargar el perfil")) }
            }
        }
    }
}
