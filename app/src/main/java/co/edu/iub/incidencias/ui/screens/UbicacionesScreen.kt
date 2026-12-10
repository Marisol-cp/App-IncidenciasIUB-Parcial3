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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MeetingRoom
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.edu.iub.incidencias.domain.model.Edificio
import co.edu.iub.incidencias.domain.model.Ubicacion
import co.edu.iub.incidencias.ui.components.common.AppAlert
import co.edu.iub.incidencias.ui.components.common.AlertType
import co.edu.iub.incidencias.ui.components.common.ErrorState
import co.edu.iub.incidencias.ui.components.common.LoadingState
import co.edu.iub.incidencias.ui.components.common.PageHeader
import co.edu.iub.incidencias.ui.components.common.PanelCard
import co.edu.iub.incidencias.ui.state.CatalogoUiState
import co.edu.iub.incidencias.ui.theme.Muted
import co.edu.iub.incidencias.ui.theme.Navy

@Composable
fun UbicacionesScreen(
    uiState: CatalogoUiState,
    onLoad: () -> Unit,
    onCrearEdificio: (String, String) -> Unit,
    onActualizarEdificio: (String, String?, String?, Boolean?) -> Unit,
    onEliminarEdificio: (String) -> Unit,
    onCrearUbicacion: (String, String, String, String, String) -> Unit,
    onActualizarUbicacion: (String, String?, String?, String?, String?, String?, Boolean?) -> Unit,
    onEliminarUbicacion: (String) -> Unit,
    onBack: () -> Unit
) {
    LaunchedEffect(Unit) { if (uiState.edificios.isEmpty() && uiState.ubicaciones.isEmpty()) onLoad() }
    var showEdificioForm by remember { mutableStateOf(false) }
    var editingEdificio by remember { mutableStateOf<Edificio?>(null) }
    var showUbicacionForm by remember { mutableStateOf(false) }
    var editingUbicacion by remember { mutableStateOf<Ubicacion?>(null) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        PageHeader(eyebrow = "Campus", title = "Ubicaciones", description = "Gestiona edificios y espacios del campus.", icon = Icons.Filled.LocationOn)
        if (uiState.mensaje != null) AppAlert(uiState.mensaje, AlertType.SUCCESS)
        if (uiState.error != null && (uiState.edificios.isNotEmpty() || uiState.ubicaciones.isNotEmpty())) AppAlert(uiState.error, AlertType.ERROR)
        Spacer(modifier = Modifier.height(8.dp))
        when {
            uiState.cargando && uiState.edificios.isEmpty() -> LoadingState()
            uiState.error != null && uiState.edificios.isEmpty() && uiState.ubicaciones.isEmpty() -> ErrorState(uiState.error, onLoad)
            else -> LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                item {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                        Icon(Icons.Filled.Apartment, contentDescription = null, tint = Navy, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Edificios (${uiState.edificios.size})", fontWeight = FontWeight.SemiBold, color = Navy, modifier = Modifier.weight(1f))
                        TextButton(onClick = { editingEdificio = null; showEdificioForm = true }) { Icon(Icons.Filled.Add, null); Text("Agregar") }
                    }
                }
                items(uiState.edificios, key = { "e-${it.publicId}" }) { e ->
                    PanelCard {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Apartment, contentDescription = null, tint = Muted, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text("${e.codigo} - ${e.nombre}", fontWeight = FontWeight.Medium)
                                Text(if (e.estado) "Activo" else "Inactivo", color = Muted, fontSize = 12.sp)
                            }
                            IconButton(onClick = { editingEdificio = e; showEdificioForm = true }) { Icon(Icons.Filled.Edit, contentDescription = "Editar", tint = Navy) }
                            IconButton(onClick = { onEliminarEdificio(e.publicId) }) { Icon(Icons.Filled.Delete, contentDescription = "Desactivar", tint = Muted) }
                        }
                    }
                }
                item {
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                        Icon(Icons.Filled.MeetingRoom, contentDescription = null, tint = Navy, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Ubicaciones (${uiState.ubicaciones.size})", fontWeight = FontWeight.SemiBold, color = Navy, modifier = Modifier.weight(1f))
                        TextButton(onClick = { editingUbicacion = null; showUbicacionForm = true }) { Icon(Icons.Filled.Add, null); Text("Agregar") }
                    }
                }
                items(uiState.ubicaciones, key = { "u-${it.publicId}" }) { u ->
                    PanelCard {
                        Row(verticalAlignment = Alignment.Top) {
                            Icon(Icons.Filled.MeetingRoom, contentDescription = null, tint = Muted, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text("${u.codigo} - ${u.nombre}", fontWeight = FontWeight.Medium)
                                Text("Edificio: ${u.edificioNombre}", color = Muted, fontSize = 12.sp)
                                Text("Piso: ${u.piso} | Tipo: ${u.tipo}", color = Muted, fontSize = 12.sp)
                                Text(if (u.estado) "Activo" else "Inactivo", color = Muted, fontSize = 12.sp)
                            }
                            IconButton(onClick = { editingUbicacion = u; showUbicacionForm = true }) { Icon(Icons.Filled.Edit, contentDescription = "Editar", tint = Navy) }
                            IconButton(onClick = { onEliminarUbicacion(u.publicId) }) { Icon(Icons.Filled.Delete, contentDescription = "Desactivar", tint = Muted) }
                        }
                    }
                }
            }
        }
    }

    if (showEdificioForm) {
        EdificioFormDialog(editingEdificio, uiState.guardando, onDismiss = { showEdificioForm = false }) { codigo, nombre, estado ->
            if (editingEdificio == null) onCrearEdificio(codigo, nombre) else onActualizarEdificio(editingEdificio!!.publicId, codigo, nombre, estado)
            showEdificioForm = false
        }
    }
    if (showUbicacionForm) {
        UbicacionFormDialog(editingUbicacion, uiState.edificios, uiState.guardando, onDismiss = { showUbicacionForm = false }) { edificioId, codigo, nombre, piso, tipo, estado ->
            if (editingUbicacion == null) onCrearUbicacion(edificioId, codigo, nombre, piso, tipo)
            else onActualizarUbicacion(editingUbicacion!!.publicId, edificioId, codigo, nombre, piso, tipo, estado)
            showUbicacionForm = false
        }
    }
}

@Composable
private fun EdificioFormDialog(initial: Edificio?, guardando: Boolean, onDismiss: () -> Unit, onSubmit: (String, String, Boolean?) -> Unit) {
    var codigo by remember { mutableStateOf(initial?.codigo ?: "") }
    var nombre by remember { mutableStateOf(initial?.nombre ?: "") }
    var estado by remember { mutableStateOf(initial?.estado ?: true) }
    AlertDialog(onDismissRequest = onDismiss, title = { Text(if (initial == null) "Nuevo edificio" else "Editar edificio") }, text = {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(value = codigo, onValueChange = { codigo = it }, label = { Text("Código") }, singleLine = true)
            OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") }, singleLine = true)
            if (initial != null) Row(verticalAlignment = Alignment.CenterVertically) { Text("Activo"); Spacer(Modifier.width(8.dp)); androidx.compose.material3.Switch(checked = estado, onCheckedChange = { estado = it }) }
        }
    }, confirmButton = { Button(onClick = { onSubmit(codigo, nombre, if (initial == null) null else estado) }, enabled = !guardando) { Text("Guardar") } }, dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar") } })
}

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
private fun UbicacionFormDialog(initial: Ubicacion?, edificios: List<Edificio>, guardando: Boolean, onDismiss: () -> Unit, onSubmit: (String, String, String, String, String, Boolean?) -> Unit) {
    var edificioId by remember { mutableStateOf(initial?.edificioPublicId ?: edificios.firstOrNull()?.publicId.orEmpty()) }
    var codigo by remember { mutableStateOf(initial?.codigo ?: "") }
    var nombre by remember { mutableStateOf(initial?.nombre ?: "") }
    var piso by remember { mutableStateOf(initial?.piso ?: "") }
    var tipo by remember { mutableStateOf(initial?.tipo ?: "") }
    var estado by remember { mutableStateOf(initial?.estado ?: true) }
    var expanded by remember { mutableStateOf(false) }
    val selected = edificios.firstOrNull { it.publicId == edificioId }
    AlertDialog(onDismissRequest = onDismiss, title = { Text(if (initial == null) "Nueva ubicación" else "Editar ubicación") }, text = {
        Column(modifier = Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
                OutlinedTextField(
                    value = selected?.let { "${it.codigo} - ${it.nombre}" } ?: "Selecciona edificio",
                    onValueChange = {}, readOnly = true, label = { Text("Edificio") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable).fillMaxWidth()
                )
                ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    edificios.forEach { e -> DropdownMenuItem(text = { Text("${e.codigo} - ${e.nombre}") }, onClick = { edificioId = e.publicId; expanded = false }) }
                }
            }
            OutlinedTextField(value = codigo, onValueChange = { codigo = it }, label = { Text("Código") }, singleLine = true)
            OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") }, singleLine = true)
            OutlinedTextField(value = piso, onValueChange = { piso = it }, label = { Text("Piso") }, singleLine = true)
            OutlinedTextField(value = tipo, onValueChange = { tipo = it }, label = { Text("Tipo") }, singleLine = true)
            if (initial != null) Row(verticalAlignment = Alignment.CenterVertically) { Text("Activo"); Spacer(Modifier.width(8.dp)); androidx.compose.material3.Switch(checked = estado, onCheckedChange = { estado = it }) }
        }
    }, confirmButton = { Button(onClick = { onSubmit(edificioId, codigo, nombre, piso, tipo, if (initial == null) null else estado) }, enabled = !guardando && edificioId.isNotBlank() && codigo.isNotBlank() && nombre.isNotBlank()) { Text("Guardar") } }, dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar") } })
}
