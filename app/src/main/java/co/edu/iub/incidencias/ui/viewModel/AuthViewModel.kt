package co.edu.iub.incidencias.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.iub.incidencias.domain.usecase.auth.GetCachedTokenUseCase
import co.edu.iub.incidencias.domain.usecase.auth.GetMeUseCase
import co.edu.iub.incidencias.domain.usecase.auth.LoginUseCase
import co.edu.iub.incidencias.domain.usecase.auth.LogoutUseCase
import co.edu.iub.incidencias.domain.usecase.auth.SaveTokenUseCase
import co.edu.iub.incidencias.ui.state.AuthUiState
import co.edu.iub.incidencias.core.util.userMessage
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val getMeUseCase: GetMeUseCase,
    private val saveTokenUseCase: SaveTokenUseCase,
    private val logoutUseCase: LogoutUseCase,
    private val getCachedTokenUseCase: GetCachedTokenUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState = _uiState.asStateFlow()

    init {
        restaurarSesion()
    }

    fun onCorreoChange(value: String) = _uiState.update { it.copy(correo = value, error = null) }
    fun onPasswordChange(value: String) = _uiState.update { it.copy(password = value, error = null) }

    fun restaurarSesion() {
        viewModelScope.launch {
            val token = getCachedTokenUseCase()
            if (token.isNullOrBlank()) {
                _uiState.update { it.copy(checkingSession = false, isLoggedIn = false) }
                return@launch
            }
            try {
                val user = getMeUseCase()
                _uiState.update { it.copy(checkingSession = false, isLoggedIn = true, user = user) }
            } catch (e: Exception) {
                logout()
                _uiState.update { it.copy(checkingSession = false, isLoggedIn = false) }
            }
        }
    }

    fun login() {
        val correo = _uiState.value.correo.trim()
        val password = _uiState.value.password
        if (correo.isEmpty() || password.isEmpty()) {
            _uiState.update { it.copy(error = "Ingresa correo y contraseña") }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(loading = true, error = null) }
            try {
                val session = loginUseCase(correo, password)
                saveTokenUseCase(session.accessToken)
                val user = getMeUseCase()
                _uiState.update {
                    it.copy(loading = false, isLoggedIn = true, user = user, password = "", error = null)
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(loading = false, error = e.userMessage("No se pudo iniciar sesión"))
                }
            }
        }
    }

    fun refrescarPerfil() {
        viewModelScope.launch {
            try {
                val user = getMeUseCase()
                _uiState.update { it.copy(user = user) }
            } catch (_: Exception) { }
        }
    }

    fun logout() {
        viewModelScope.launch {
            try { logoutUseCase() } catch (_: Exception) {}
            _uiState.update { AuthUiState(checkingSession = false, isLoggedIn = false) }
        }
    }
}
