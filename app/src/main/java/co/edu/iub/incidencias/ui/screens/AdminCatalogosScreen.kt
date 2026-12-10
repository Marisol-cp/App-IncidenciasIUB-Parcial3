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
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.edu.iub.incidencias.domain.model.*
import co.edu.iub.incidencias.ui.components.common.AppAlert
import co.edu.iub.incidencias.ui.components.common.AlertType
import co.edu.iub.incidencias.ui.components.common.ErrorState
import co.edu.iub.incidencias.ui.components.common.LoadingState
import co.edu.iub.incidencias.ui.components.common.PageHeader
import co.edu.iub.incidencias.ui.components.common.PanelCard
import co.edu.iub.incidencias.ui.components.common.QrDialog as QrImageDialog
import co.edu.iub.incidencias.ui.components.common.StatusBadge
import co.edu.iub.incidencias.ui.state.CatalogoUiState
import co.edu.iub.incidencias.ui.theme.Muted
import co.edu.iub.incidencias.ui.theme.Navy

private enum class CatalogTab(val label: String) { CATEGORIAS("Categorías"), PRIORIDADES("Prioridades"), ESTADOS("Estados"), QRS("QRs"), ROLES("Roles") }

@Composable
fun AdminCatalogosScreen(
    uiState: CatalogoUiState,
    onLoad: () -> Unit,
    onCrearCategoria: (String, String, String?) -> Unit,
    onActualizarCategoria: (String, String?, String?, String?, Boolean?) -> Unit,
    onEliminarCategoria: (String) -> Unit,
    onCrearPrioridad: (String, String, Int) -> Unit,
    onActualizarPrioridad: (String, String?, String?, Int?, Boolean?) -> Unit,
    onEliminarPrioridad: (String) -> Unit,
    onCrearEstado: (String, String, Int, Boolean) -> Unit,
    onActualizarEstado: (String, String?, String?, Int?, Boolean?, Boolean?) -> Unit,
    onEliminarEstado: (String) -> Unit,
    onCrearQr: (String, String, String?) -> Unit,
    onActualizarQr: (String, String?, String?, String?, Boolean?) -> Unit,
    onEliminarQr: (String) -> Unit,
    onCrearRol: (String, String) -> Unit,
    onActualizarRol: (String, String?, String?, Boolean?) -> Unit,
    onEliminarRol: (String) -> Unit,
    onBack: () -> Unit
) {
    LaunchedEffect(Unit) { onLoad() }
    var tab by remember { mutableIntStateOf(0) }
    var showCat by remember { mutableStateOf(false) }; var editCat by remember { mutableStateOf<Categoria?>(null) }
    var showPri by remember { mutableStateOf(false) }; var editPri by remember { mutableStateOf<Prioridad?>(null) }
    var showEst by remember { mutableStateOf(false) }; var editEst by remember { mutableStateOf<EstadoIncidencia?>(null) }
    var showQr by remember { mutableStateOf(false) }; var editQr by remember { mutableStateOf<QrUbicacion?>(null) }
    var qrPreview by remember { mutableStateOf<QrUbicacion?>(null) }
    var showRol by remember { mutableStateOf(false) }; var editRol by remember { mutableStateOf<Rol?>(null) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        PageHeader(eyebrow = "Administración", title = "Catálogos", description = "Gestiona la información base del sistema.", icon = Icons.Filled.Settings)
        if (uiState.mensaje != null) AppAlert(uiState.mensaje, AlertType.SUCCESS)
        if (uiState.error != null && (uiState.categorias.isNotEmpty() || uiState.prioridades.isNotEmpty())) AppAlert(uiState.error, AlertType.ERROR)
        Spacer(modifier = Modifier.height(8.dp))
        ScrollableTabRow(selectedTabIndex = tab, edgePadding = 0.dp) {
            CatalogTab.entries.forEachIndexed { i, t -> Tab(selected = tab == i, onClick = { tab = i }, text = { Text(t.label) }) }
        }
        Spacer(modifier = Modifier.height(10.dp))
        when {
            uiState.cargando && uiState.categorias.isEmpty() -> LoadingState()
            uiState.error != null && uiState.categorias.isEmpty() && uiState.prioridades.isEmpty() && uiState.estados.isEmpty() -> ErrorState(uiState.error, onLoad)
            else -> LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxSize()) {
                when (CatalogTab.entries[tab]) {
                    CatalogTab.CATEGORIAS -> {
                        item { HeaderRow(Icons.Filled.Category, "Categorías (${uiState.categorias.size})") { editCat = null; showCat = true } }
                        items(uiState.categorias, key = { "c-${it.publicId}" }) { c ->
                            CrudCard(title = "${c.nombre} (${c.codigo})", subtitle = c.descripcion ?: "Sin descripción", active = c.estado, onEdit = { editCat = c; showCat = true }, onDelete = { onEliminarCategoria(c.publicId) })
                        }
                    }
                    CatalogTab.PRIORIDADES -> {
                        item { HeaderRow(Icons.Filled.Flag, "Prioridades (${uiState.prioridades.size})") { editPri = null; showPri = true } }
                        items(uiState.prioridades, key = { "p-${it.publicId}" }) { p ->
                            CrudCard(title = "${p.nombre} (${p.codigo})", subtitle = "Nivel: ${p.nivel}", active = p.estado, onEdit = { editPri = p; showPri = true }, onDelete = { onEliminarPrioridad(p.publicId) })
                        }
                    }
                    CatalogTab.ESTADOS -> {
                        item { HeaderRow(Icons.Filled.Timeline, "Estados (${uiState.estados.size})") { editEst = null; showEst = true } }
                        items(uiState.estados, key = { "s-${it.publicId}" }) { e ->
                            CrudCard(title = "${e.nombre} (${e.codigo})", subtitle = "Final: ${if (e.esFinal) "Sí" else "No"}", active = e.estado, onEdit = { editEst = e; showEst = true }, onDelete = { onEliminarEstado(e.publicId) })
                        }
                    }
                    CatalogTab.QRS -> {
                        item { HeaderRow(Icons.Filled.QrCode2, "QRs (${uiState.qrs.size})") { editQr = null; showQr = true } }
                        items(uiState.qrs, key = { "q-${it.publicId}" }) { q ->
                            PanelCard {
                                Row(verticalAlignment = Alignment.Top) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(q.etiqueta, fontWeight = FontWeight.Medium)
                                        Text("Ubicación: ${q.ubicacionNombre}", color = Muted, fontSize = 12.sp)
                                        Text("ID: ${q.publicId}", color = Muted, fontSize = 11.sp)
                                        Text("Vigente: ${if (q.vigente) "Sí" else "No"}${q.venceEn?.let { " | Vence: $it" } ?: ""}", color = Muted, fontSize = 12.sp)
                                        Spacer(modifier = Modifier.height(6.dp))
                                        StatusBadge(if (q.estado) "Activo" else "Inactivo", if (q.estado) "success" else "neutral")
                                        Spacer(modifier = Modifier.height(4.dp))
                                        TextButton(onClick = { qrPreview = q }) { Text("Ver QR") }
                                    }
                                    IconButton(onClick = { editQr = q; showQr = true }) { Icon(Icons.Filled.Edit, contentDescription = "Editar", tint = Navy) }
                                    IconButton(onClick = { onEliminarQr(q.publicId) }) { Icon(Icons.Filled.Delete, contentDescription = "Desactivar", tint = Muted) }
                                }
                            }
                        }
                    }

                    CatalogTab.ROLES -> {
                        item { HeaderRow(Icons.Filled.Settings, "Roles (${uiState.roles.size})") { editRol = null; showRol = true } }
                        items(uiState.roles, key = { "r-${it.publicId}" }) { r ->
                            CrudCard(title = "${r.nombre} (${r.codigo})", subtitle = "Rol del sistema", active = r.estado, onEdit = { editRol = r; showRol = true }, onDelete = { onEliminarRol(r.publicId) })
                        }
                    }
                }
            }
        }
    }

    if (showCat) CategoriaDialog(editCat, uiState.guardando, { showCat = false }) { codigo, nombre, desc, estado ->
        if (editCat == null) onCrearCategoria(codigo, nombre, desc) else onActualizarCategoria(editCat!!.publicId, codigo, nombre, desc, estado)
        showCat = false
    }
    if (showPri) PrioridadDialog(editPri, uiState.guardando, { showPri = false }) { codigo, nombre, nivel, estado ->
        if (editPri == null) onCrearPrioridad(codigo, nombre, nivel) else onActualizarPrioridad(editPri!!.publicId, codigo, nombre, nivel, estado)
        showPri = false
    }
    if (showEst) EstadoDialog(editEst, uiState.guardando, { showEst = false }) { codigo, nombre, orden, esFinal, estado ->
        if (editEst == null) onCrearEstado(codigo, nombre, orden, esFinal) else onActualizarEstado(editEst!!.publicId, codigo, nombre, orden, esFinal, estado)
        showEst = false
    }
    if (showQr) QrDialog(editQr, uiState.ubicaciones, uiState.guardando, { showQr = false }) { ubicacionId, etiqueta, venceEn, estado ->
        if (editQr == null) onCrearQr(ubicacionId, etiqueta, venceEn) else onActualizarQr(editQr!!.publicId, ubicacionId, etiqueta, venceEn, estado)
        showQr = false
    }
    if (qrPreview != null) {
        QrImageDialog(title = qrPreview!!.etiqueta, value = qrPreview!!.publicId, onDismiss = { qrPreview = null })
    }
    if (showRol) RolDialog(editRol, uiState.guardando, { showRol = false }) { codigo, nombre, estado ->
        if (editRol == null) onCrearRol(codigo, nombre) else onActualizarRol(editRol!!.publicId, codigo, nombre, estado)
        showRol = false
    }
}

@Composable
private fun HeaderRow(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, onAdd: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        Icon(icon, contentDescription = null, tint = Navy, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(title, fontWeight = FontWeight.SemiBold, color = Navy, modifier = Modifier.weight(1f))
        TextButton(onClick = onAdd) { Icon(Icons.Filled.Add, null); Text("Agregar") }
    }
}

@Composable
private fun CrudCard(title: String, subtitle: String, active: Boolean, onEdit: () -> Unit, onDelete: () -> Unit) {
    PanelCard {
        Row(verticalAlignment = Alignment.Top) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Medium)
                Text(subtitle, color = Muted, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(6.dp))
                StatusBadge(if (active) "Activo" else "Inactivo", if (active) "success" else "neutral")
            }
            IconButton(onClick = onEdit) { Icon(Icons.Filled.Edit, contentDescription = "Editar", tint = Navy) }
            IconButton(onClick = onDelete) { Icon(Icons.Filled.Delete, contentDescription = "Desactivar", tint = Muted) }
        }
    }
}

@Composable
private fun CategoriaDialog(initial: Categoria?, guardando: Boolean, onDismiss: () -> Unit, onSubmit: (String, String, String?, Boolean?) -> Unit) {
    var codigo by remember { mutableStateOf(initial?.codigo ?: "") }
    var nombre by remember { mutableStateOf(initial?.nombre ?: "") }
    var descripcion by remember { mutableStateOf(initial?.descripcion ?: "") }
    var estado by remember { mutableStateOf(initial?.estado ?: true) }
    AlertDialog(onDismissRequest = onDismiss, title = { Text(if (initial == null) "Nueva categoría" else "Editar categoría") }, text = {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(value = codigo, onValueChange = { codigo = it }, label = { Text("Código") }, singleLine = true)
            OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") }, singleLine = true)
            OutlinedTextField(value = descripcion, onValueChange = { descripcion = it }, label = { Text("Descripción") })
            if (initial != null) Row(verticalAlignment = Alignment.CenterVertically) { Text("Activo"); Spacer(Modifier.width(8.dp)); Switch(checked = estado, onCheckedChange = { estado = it }) }
        }
    }, confirmButton = { Button(onClick = { onSubmit(codigo, nombre, descripcion, if (initial == null) null else estado) }, enabled = !guardando) { Text("Guardar") } }, dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar") } })
}

@Composable
private fun PrioridadDialog(initial: Prioridad?, guardando: Boolean, onDismiss: () -> Unit, onSubmit: (String, String, Int, Boolean?) -> Unit) {
    var codigo by remember { mutableStateOf(initial?.codigo ?: "") }
    var nombre by remember { mutableStateOf(initial?.nombre ?: "") }
    var nivel by remember { mutableStateOf(initial?.nivel?.toString() ?: "1") }
    var estado by remember { mutableStateOf(initial?.estado ?: true) }
    AlertDialog(onDismissRequest = onDismiss, title = { Text(if (initial == null) "Nueva prioridad" else "Editar prioridad") }, text = {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(value = codigo, onValueChange = { codigo = it }, label = { Text("Código") }, singleLine = true)
            OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") }, singleLine = true)
            OutlinedTextField(value = nivel, onValueChange = { nivel = it.filter { c -> c.isDigit() } }, label = { Text("Nivel") }, singleLine = true)
            if (initial != null) Row(verticalAlignment = Alignment.CenterVertically) { Text("Activo"); Spacer(Modifier.width(8.dp)); Switch(checked = estado, onCheckedChange = { estado = it }) }
        }
    }, confirmButton = { Button(onClick = { onSubmit(codigo, nombre, nivel.toIntOrNull() ?: 1, if (initial == null) null else estado) }, enabled = !guardando) { Text("Guardar") } }, dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar") } })
}

@Composable
private fun EstadoDialog(initial: EstadoIncidencia?, guardando: Boolean, onDismiss: () -> Unit, onSubmit: (String, String, Int, Boolean, Boolean?) -> Unit) {
    var codigo by remember { mutableStateOf(initial?.codigo ?: "") }
    var nombre by remember { mutableStateOf(initial?.nombre ?: "") }
    var ordenStr by remember { mutableStateOf(initial?.orden?.toString() ?: "0") }
    var esFinal by remember { mutableStateOf(initial?.esFinal ?: false) }
    var estado by remember { mutableStateOf(initial?.estado ?: true) }
    AlertDialog(onDismissRequest = onDismiss, title = { Text(if (initial == null) "Nuevo estado" else "Editar estado") }, text = {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(value = codigo, onValueChange = { codigo = it }, label = { Text("Código") }, singleLine = true)
            OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") }, singleLine = true)
            OutlinedTextField(value = ordenStr, onValueChange = { ordenStr = it.filter { c -> c.isDigit() || c == '-' } }, label = { Text("Orden") }, singleLine = true)
            Row(verticalAlignment = Alignment.CenterVertically) { Text("Es final"); Spacer(Modifier.width(8.dp)); Switch(checked = esFinal, onCheckedChange = { esFinal = it }) }
            if (initial != null) Row(verticalAlignment = Alignment.CenterVertically) { Text("Activo"); Spacer(Modifier.width(8.dp)); Switch(checked = estado, onCheckedChange = { estado = it }) }
        }
    }, confirmButton = { Button(onClick = { onSubmit(codigo, nombre, ordenStr.toIntOrNull() ?: 0, esFinal, if (initial == null) null else estado) }, enabled = !guardando) { Text("Guardar") } }, dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar") } })
}

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
private fun QrDialog(initial: QrUbicacion?, ubicaciones: List<Ubicacion>, guardando: Boolean, onDismiss: () -> Unit, onSubmit: (String, String, String?, Boolean?) -> Unit) {
    var ubicacionId by remember { mutableStateOf(initial?.ubicacionPublicId ?: ubicaciones.firstOrNull()?.publicId.orEmpty()) }
    var etiqueta by remember { mutableStateOf(initial?.etiqueta ?: "") }
    var venceEn by remember { mutableStateOf(initial?.venceEn ?: "") }
    var estado by remember { mutableStateOf(initial?.estado ?: true) }
    var expanded by remember { mutableStateOf(false) }
    val selected = ubicaciones.firstOrNull { it.publicId == ubicacionId }
    AlertDialog(onDismissRequest = onDismiss, title = { Text(if (initial == null) "Nuevo QR" else "Editar QR") }, text = {
        Column(modifier = Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
                OutlinedTextField(
                    value = selected?.let { "${it.codigo} - ${it.nombre}" } ?: if (ubicacionId.isBlank()) "Selecciona ubicación" else ubicacionId,
                    onValueChange = {}, readOnly = true, label = { Text("Ubicación") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable).fillMaxWidth()
                )
                ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    ubicaciones.forEach { u ->
                        DropdownMenuItem(text = { Text("${u.codigo} - ${u.nombre} (${u.edificioNombre})") }, onClick = { ubicacionId = u.publicId; expanded = false })
                    }
                }
            }
            OutlinedTextField(value = etiqueta, onValueChange = { etiqueta = it }, label = { Text("Etiqueta") }, singleLine = true)
            OutlinedTextField(value = venceEn, onValueChange = { venceEn = it }, label = { Text("Vence en (ISO, opcional)") }, singleLine = true, supportingText = { Text("Ej: 2026-12-31T23:59:00Z (puedes dejarlo vacío)") })
            if (initial != null) Row(verticalAlignment = Alignment.CenterVertically) { Text("Activo"); Spacer(Modifier.width(8.dp)); Switch(checked = estado, onCheckedChange = { estado = it }) }
        }
    }, confirmButton = { Button(onClick = { onSubmit(ubicacionId, etiqueta, venceEn.ifBlank { null }, if (initial == null) null else estado) }, enabled = !guardando && ubicacionId.isNotBlank() && etiqueta.isNotBlank()) { Text("Guardar") } }, dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar") } })
}


@Composable
private fun RolDialog(initial: Rol?, guardando: Boolean, onDismiss: () -> Unit, onSubmit: (String, String, Boolean?) -> Unit) {
    var codigo by remember { mutableStateOf(initial?.codigo ?: "") }
    var nombre by remember { mutableStateOf(initial?.nombre ?: "") }
    var estado by remember { mutableStateOf(initial?.estado ?: true) }
    AlertDialog(onDismissRequest = onDismiss, title = { Text(if (initial == null) "Nuevo rol" else "Editar rol") }, text = {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(value = codigo, onValueChange = { codigo = it }, label = { Text("Código") }, singleLine = true)
            OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") }, singleLine = true)
            if (initial != null) Row(verticalAlignment = Alignment.CenterVertically) { Text("Activo"); Spacer(Modifier.width(8.dp)); Switch(checked = estado, onCheckedChange = { estado = it }) }
        }
    }, confirmButton = { Button(onClick = { onSubmit(codigo, nombre, if (initial == null) null else estado) }, enabled = !guardando) { Text("Guardar") } }, dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar") } })
}
