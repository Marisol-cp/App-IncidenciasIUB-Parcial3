package co.edu.iub.incidencias.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.edu.iub.incidencias.ui.components.common.AppAlert
import co.edu.iub.incidencias.ui.components.common.AlertType
import co.edu.iub.incidencias.ui.components.common.LoadingState
import co.edu.iub.incidencias.ui.components.common.PageHeader
import co.edu.iub.incidencias.ui.components.common.PanelCard
import co.edu.iub.incidencias.ui.state.IncidenciaUiState
import co.edu.iub.incidencias.ui.theme.Line
import co.edu.iub.incidencias.ui.theme.Muted
import co.edu.iub.incidencias.ui.theme.Navy

@Composable
fun CrearIncidenciaScreen(
    uiState: IncidenciaUiState,
    onLoadOpciones: () -> Unit,
    onScanQr: () -> Unit,
    onTituloChange: (String) -> Unit,
    onDescripcionChange: (String) -> Unit,
    onCategoriaChange: (String) -> Unit,
    onPrioridadChange: (String) -> Unit,
    onEnviar: () -> Unit,
    onBack: () -> Unit
) {
    LaunchedEffect(Unit) { onLoadOpciones() }
    Column(modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        PageHeader(eyebrow = "Incidencias", title = "Registrar incidencia", description = "Escanea el QR del lugar y describe lo que está ocurriendo.", icon = Icons.Filled.EditNote)

        PanelCard {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Place, contentDescription = null, tint = Navy, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("1. Ubicación (QR)", fontWeight = FontWeight.SemiBold, color = Navy)
            }
            Spacer(modifier = Modifier.height(8.dp))
            if (uiState.qrContext == null) {
                Text("No hay ubicación seleccionada.", color = Muted, fontSize = 13.sp)
                Spacer(modifier = Modifier.height(10.dp))
                Button(onClick = onScanQr, colors = ButtonDefaults.buttonColors(containerColor = Navy, contentColor = Color.White), shape = RoundedCornerShape(7.dp)) {
                    Icon(Icons.Filled.QrCodeScanner, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Escanear QR")
                }
            } else {
                Text("${uiState.qrContext.edificioNombre} - ${uiState.qrContext.ubicacionNombre}", fontWeight = FontWeight.Medium)
                Text("Código: ${uiState.qrContext.ubicacionCodigo} | Piso: ${uiState.qrContext.piso}", color = Muted, fontSize = 12.sp)
                TextButton(onClick = onScanQr) {
                    Icon(Icons.Filled.QrCodeScanner, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Cambiar QR")
                }
            }
        }

        PanelCard {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.EditNote, contentDescription = null, tint = Navy, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("2. Datos del reporte", fontWeight = FontWeight.SemiBold, color = Navy)
            }
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(value = uiState.titulo, onValueChange = onTituloChange, label = { Text("Título") }, singleLine = true, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(7.dp), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Navy, unfocusedBorderColor = Line))
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(value = uiState.descripcion, onValueChange = onDescripcionChange, label = { Text("Descripción") }, modifier = Modifier.fillMaxWidth(), minLines = 3, shape = RoundedCornerShape(7.dp), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Navy, unfocusedBorderColor = Line))

            if (uiState.cargandoOpciones && uiState.opciones == null) {
                Spacer(modifier = Modifier.height(10.dp))
                LoadingState("Cargando opciones...")
            }
            val opciones = uiState.opciones
            if (opciones != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Text("Categoría", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    opciones.categorias.forEach { cat ->
                        FilterChip(selected = uiState.categoriaSeleccionadaId == cat.publicId, onClick = { onCategoriaChange(cat.publicId) }, label = { Text(cat.nombre) })
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text("Prioridad", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    opciones.prioridades.forEach { pr ->
                        FilterChip(selected = uiState.prioridadSeleccionadaId == pr.publicId, onClick = { onPrioridadChange(pr.publicId) }, label = { Text("${pr.nombre} (nivel ${pr.nivel})") })
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text("Estado inicial: ${opciones.estadoInicial.nombre}", color = Muted, fontSize = 12.sp)
            }
        }

        if (uiState.error != null) AppAlert(uiState.error, AlertType.ERROR)
        if (uiState.mensaje != null) AppAlert(uiState.mensaje, AlertType.SUCCESS)

        Button(onClick = onEnviar, enabled = !uiState.enviando, modifier = Modifier.fillMaxWidth().height(48.dp), shape = RoundedCornerShape(7.dp), colors = ButtonDefaults.buttonColors(containerColor = Navy, contentColor = Color.White)) {
            Icon(Icons.Filled.Send, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(if (uiState.enviando) "Enviando..." else "Registrar incidencia", fontWeight = FontWeight.SemiBold)
        }
    }
}
