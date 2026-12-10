package co.edu.iub.incidencias.ui.state

sealed class UiEvent {
    data class ShowMessage(val message: String) : UiEvent()
}
