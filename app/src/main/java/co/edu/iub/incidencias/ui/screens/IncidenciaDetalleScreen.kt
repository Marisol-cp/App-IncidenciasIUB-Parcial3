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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.ManageAccounts
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SyncAlt
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.edu.iub.incidencias.ui.components.common.AppAlert
import co.edu.iub.incidencias.ui.components.common.AlertType
import co.edu.iub.incidencias.ui.components.common.ErrorState
import co.edu.iub.incidencias.ui.components.common.LoadingState
import co.edu.iub.incidencias.ui.components.common.PageHeader
import co.edu.iub.incidencias.ui.components.common.PanelCard
import co.edu.iub.incidencias.ui.components.common.StatusBadge
import co.edu.iub.incidencias.ui.state.IncidenciaUiState
import co.edu.iub.incidencias.ui.theme.Muted
import co.edu.iub.incidencias.ui.theme.Navy

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun IncidenciaDetalleScreen(
    publicId: String,
    uiState: IncidenciaUiState,
    onLoad: (String) -> Unit,
    onLoadGestion: (String) -> Unit,
    onLoadOpciones: () -> Unit,
    onTomar: (String) -> Unit,
    onAsignar: (String, String, String?, String?) -> Unit,
    onCambiarEstado: (String, String, String?) -> Unit,
    onBack: () -> Unit
) {
    LaunchedEffect(publicId) { onLoad(publicId); onLoadGestion(publicId); onLoadOpciones() }
    var responsableId by remember { mutableStateOf("") }
    var areaId by remember { mutableStateOf<String?>(null) }
    var obsAsignacion by remember { mutableStateOf("") }
    var estadoId by remember { mutableStateOf<String?>(null) }
    var obsEstado by remember { mutableStateOf("") }
    var showAsignar by remember { mutableStateOf(false) }
    var showEstado by remember { mutableStateOf(false) }
    var areaExpanded by remember { mutableStateOf(false) }
    var estadoExpanded by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        PageHeader(eyebrow = "Incidencias", title = "Detalle de incidencia", description = "Información del reporte y su seguimiento.", icon = Icons.Filled.Description)
        if (uiState.mensaje != null) AppAlert(uiState.mensaje, AlertType.SUCCESS)
        if (uiState.error != null && uiState.incidenciaSeleccionada != null) AppAlert(uiState.error, AlertType.ERROR)
        when {
            uiState.cargandoDetalle -> LoadingState()
            uiState.error != null && uiState.incidenciaSeleccionada == null -> ErrorState(uiState.error) { onLoad(publicId); onLoadGestion(publicId) }
            uiState.incidenciaSeleccionada != null -> {
                val inc = uiState.incidenciaSeleccionada
                PanelCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Assignment, contentDescription = null, tint = Navy, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(inc.folio, color = Navy, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    StatusBadge(uiState.estadoActual?.nombre ?: inc.estadoNombre, if ((uiState.estadoActual?.esFinal ?: inc.esFinal)) "success" else "warning")
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(inc.titulo, fontWeight = FontWeight.SemiBold, fontSize = 18.sp, color = Navy)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(inc.descripcion, color = Navy)
                    Spacer(modifier = Modifier.height(12.dp))
                    DetailRow(Icons.Filled.Info, "Categoría: ${inc.categoriaNombre}")
                    DetailRow(Icons.Filled.Info, "Prioridad: ${inc.prioridadNombre} (nivel ${inc.prioridadNivel})")
                    DetailRow(Icons.Filled.Info, "Ubicación: ${inc.edificioNombre} / ${inc.ubicacionNombre} (${inc.ubicacionCodigo})")
                    DetailRow(Icons.Filled.Info, "Piso/Tipo: ${inc.piso} / ${inc.tipo}")
                    DetailRow(Icons.Filled.Info, "Reportado por: ${inc.reportadoPorNombre} (${inc.reportadoPorCorreo})")
                    DetailRow(Icons.Filled.Info, "Creado: ${inc.creado}")
                    DetailRow(Icons.Filled.Info, "Actualizado: ${uiState.estadoActual?.actualizado ?: inc.actualizado}")
                    DetailRow(Icons.Filled.Info, "Resuelta en: ${(uiState.estadoActual?.resueltaEn ?: inc.resueltaEn) ?: "-"}")
                    val asig = uiState.estadoActual?.asignacion ?: uiState.asignacionesIncidencia.firstOrNull()?.let { a -> co.edu.iub.incidencias.domain.model.AsignacionResumen(a.publicId,a.areaPublicId,a.areaCodigo,a.areaNombre,a.responsablePublicId,a.responsableNombre,a.responsableCorreo,a.asignadoEn,a.finalizadoEn,a.observaciones) }
                    DetailRow(Icons.Filled.Info, "Responsable vigente: ${asig?.responsableNombre ?: "Sin asignar"}")
                    DetailRow(Icons.Filled.Info, "Área responsable: ${asig?.areaNombre ?: "-"}")
                }

                PanelCard {
                    SectionTitle(Icons.Filled.ManageAccounts, "Gestión / Asignación")
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = { onTomar(publicId) }, enabled = !uiState.accionEnCurso) {
                            Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp)); Spacer(Modifier.width(6.dp)); Text("Tomar")
                        }
                        OutlinedButton(onClick = { showAsignar = !showAsignar }) { Icon(Icons.Filled.PersonAdd, null, modifier = Modifier.size(16.dp)); Spacer(Modifier.width(6.dp)); Text("Asignar") }
                        OutlinedButton(onClick = { showEstado = !showEstado }) { Icon(Icons.Filled.SyncAlt, null, modifier = Modifier.size(16.dp)); Spacer(Modifier.width(6.dp)); Text("Estado") }
                    }
                    if (showAsignar) {
                        Spacer(Modifier.height(10.dp))
                        OutlinedTextField(value = responsableId, onValueChange = { responsableId = it }, label = { Text("Responsable public_id (UUID)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                        Spacer(Modifier.height(8.dp))
                        ExposedDropdownMenuBox(expanded = areaExpanded, onExpandedChange = { areaExpanded = !areaExpanded }) {
                            OutlinedTextField(value = uiState.areas.firstOrNull { it.publicId == areaId }?.let { "${it.nombre} (${it.codigo})" } ?: "Área (opcional)", onValueChange = {}, readOnly = true, label = { Text("Área") }, trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = areaExpanded) }, modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable).fillMaxWidth())
                            ExposedDropdownMenu(expanded = areaExpanded, onDismissRequest = { areaExpanded = false }) {
                                DropdownMenuItem(text = { Text("Sin área (deducir por categoría)") }, onClick = { areaId = null; areaExpanded = false })
                                uiState.areas.forEach { a -> DropdownMenuItem(text = { Text("${a.nombre} (${a.codigo})") }, onClick = { areaId = a.publicId; areaExpanded = false }) }
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(value = obsAsignacion, onValueChange = { obsAsignacion = it }, label = { Text("Observación (opcional)") }, modifier = Modifier.fillMaxWidth())
                        Spacer(Modifier.height(8.dp))
                        Button(onClick = { if (responsableId.isNotBlank()) onAsignar(publicId, responsableId.trim(), areaId, obsAsignacion) }, enabled = !uiState.accionEnCurso && responsableId.isNotBlank()) { Text("Confirmar asignación") }
                    }
                    if (showEstado) {
                        Spacer(Modifier.height(10.dp))
                        val estados = uiState.estadosCatalogo
                        ExposedDropdownMenuBox(expanded = estadoExpanded, onExpandedChange = { estadoExpanded = !estadoExpanded }) {
                            OutlinedTextField(value = estados.firstOrNull { it.publicId == estadoId }?.nombre ?: "Selecciona estado", onValueChange = {}, readOnly = true, label = { Text("Nuevo estado") }, trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = estadoExpanded) }, modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable).fillMaxWidth())
                            ExposedDropdownMenu(expanded = estadoExpanded, onDismissRequest = { estadoExpanded = false }) {
                                estados.forEach { e -> DropdownMenuItem(text = { Text(e.nombre) }, onClick = { estadoId = e.publicId; estadoExpanded = false }) }
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(value = obsEstado, onValueChange = { obsEstado = it }, label = { Text("Observación (opcional)") }, modifier = Modifier.fillMaxWidth())
                        Spacer(Modifier.height(8.dp))
                        Button(onClick = { estadoId?.let { onCambiarEstado(publicId, it, obsEstado) } }, enabled = !uiState.accionEnCurso && estadoId != null) { Text("Actualizar estado") }
                    }
                }

                PanelCard {
                    SectionTitle(Icons.Filled.History, "Historial de estados")
                    Spacer(modifier = Modifier.height(6.dp))
                    if (uiState.historial.isEmpty()) {
                        Text("No hay historial visible (o no tienes permiso para consultarlo).", color = Muted, fontSize = 13.sp)
                    } else {
                        uiState.historial.forEach { h ->
                            Column(modifier = Modifier.padding(vertical = 6.dp)) {
                                Text("${h.estadoAnteriorNombre ?: "Inicio"} → ${h.estadoNuevoNombre}", fontWeight = FontWeight.Medium, color = Navy, fontSize = 13.sp)
                                Text("Por: ${h.cambiadoPorNombre} • ${h.creado}", color = Muted, fontSize = 12.sp)
                                if (!h.observacion.isNullOrBlank()) Text("Obs: ${h.observacion}", color = Muted, fontSize = 12.sp)
                            }
                        }
                    }
                }

                PanelCard {
                    SectionTitle(Icons.Filled.PersonAdd, "Asignaciones")
                    Spacer(modifier = Modifier.height(6.dp))
                    if (uiState.asignacionesIncidencia.isEmpty()) {
                        Text("No hay asignaciones registradas.", color = Muted, fontSize = 13.sp)
                    } else {
                        uiState.asignacionesIncidencia.forEach { a ->
                            Column(modifier = Modifier.padding(vertical = 6.dp)) {
                                Text(a.responsableNombre ?: "Sin responsable", fontWeight = FontWeight.Medium, color = Navy, fontSize = 13.sp)
                                Text("Área: ${a.areaNombre} • ${a.asignadoEn}", color = Muted, fontSize = 12.sp)
                                if (!a.observaciones.isNullOrBlank()) Text("Obs: ${a.observaciones}", color = Muted, fontSize = 12.sp)
                            }
                        }
                    }
                }

                PanelCard {
                    SectionTitle(Icons.Filled.ChatBubbleOutline, "Comentarios y evidencias")
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("No hay endpoints de comentarios/evidencias en el backend actual. Esta sección queda lista para conectarse cuando existan.", color = Muted, fontSize = 13.sp)
                }
            }
        }
    }
}

@Composable
private fun SectionTitle(icon: ImageVector, title: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = Navy, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(title, fontWeight = FontWeight.SemiBold, color = Navy)
    }
}

@Composable
private fun DetailRow(icon: ImageVector, text: String) {
    Row(modifier = Modifier.padding(vertical = 3.dp), verticalAlignment = Alignment.Top) {
        Icon(icon, contentDescription = null, tint = Muted, modifier = Modifier.size(15.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(text, color = Muted, fontSize = 13.sp)
    }
}
