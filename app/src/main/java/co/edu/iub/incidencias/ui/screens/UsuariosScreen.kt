package co.edu.iub.incidencias.ui.screens

import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.People
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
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
import co.edu.iub.incidencias.domain.model.User
import co.edu.iub.incidencias.ui.components.common.AppAlert
import co.edu.iub.incidencias.ui.components.common.AlertType
import co.edu.iub.incidencias.ui.components.common.ErrorState
import co.edu.iub.incidencias.ui.components.common.LoadingState
import co.edu.iub.incidencias.ui.components.common.PageHeader
import co.edu.iub.incidencias.ui.components.common.PanelCard
import co.edu.iub.incidencias.ui.components.common.StatusBadge
import co.edu.iub.incidencias.ui.state.UsuariosUiState
import co.edu.iub.incidencias.ui.theme.Muted
import co.edu.iub.incidencias.ui.theme.Navy

@Composable
fun UsuariosScreen(
    uiState: UsuariosUiState,
    onLoad: () -> Unit,
    onSelect: (String) -> Unit,
    onClearSelection: () -> Unit,
    onCrear: (String, String, String, String, String, () -> Unit) -> Unit,
    onActualizar: (String, String?, String?, String?, String?, String?, () -> Unit) -> Unit,
    onDesactivar: (String) -> Unit,
    onBack: () -> Unit
) {
    LaunchedEffect(Unit) { onLoad() }
    var showForm by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<User?>(null) }
    var confirmDeleteId by remember { mutableStateOf<String?>(null) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { editing = null; showForm = true }, containerColor = Navy) {
                Icon(Icons.Filled.Add, contentDescription = "Nuevo usuario", tint = androidx.compose.ui.graphics.Color.White)
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            PageHeader(eyebrow = "Comunidad", title = "Usuarios", description = "Gestiona los usuarios registrados.", icon = Icons.Filled.People)
            if (uiState.mensaje != null) AppAlert(uiState.mensaje, AlertType.SUCCESS)
            if (uiState.error != null && uiState.usuarios.isNotEmpty()) AppAlert(uiState.error, AlertType.ERROR)
            uiState.seleccionado?.let { u ->
                PanelCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.AccountCircle, contentDescription = null, tint = Navy, modifier = Modifier.size(22.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Detalle de usuario", fontWeight = FontWeight.SemiBold, color = Navy)
                        Spacer(modifier = Modifier.weight(1f))
                        IconButton(onClick = { editing = u; showForm = true }) { Icon(Icons.Filled.Edit, contentDescription = "Editar", tint = Navy) }
                        IconButton(onClick = { confirmDeleteId = u.publicId }) { Icon(Icons.Filled.Delete, contentDescription = "Desactivar", tint = Muted) }
                    }
                    Text(u.nombreCompleto, fontWeight = FontWeight.Medium)
                    Text(u.correo, color = Muted, fontSize = 13.sp)
                    Text("Rol: ${u.rolPrincipal}", color = Muted, fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    StatusBadge(if (u.estado) "Activo" else "Inactivo", if (u.estado) "success" else "neutral")
                    TextButton(onClick = onClearSelection) { Text("Cerrar detalle") }
                }
            }
            when {
                uiState.cargando && uiState.usuarios.isEmpty() -> LoadingState()
                uiState.error != null && uiState.usuarios.isEmpty() -> ErrorState(uiState.error, onLoad)
                else -> LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(uiState.usuarios, key = { it.publicId }) { u ->
                        PanelCard(modifier = Modifier.clickable { onSelect(u.publicId) }) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.AccountCircle, contentDescription = null, tint = Navy, modifier = Modifier.size(36.dp))
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(u.nombreCompleto, fontWeight = FontWeight.Medium)
                                    Text(u.correo, color = Muted, fontSize = 12.sp)
                                    Text("Rol: ${u.rolPrincipal}", color = Muted, fontSize = 12.sp)
                                }
                                StatusBadge(if (u.estado) "Activo" else "Inactivo", if (u.estado) "success" else "neutral")
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(Icons.Filled.ChevronRight, contentDescription = null, tint = Muted)
                            }
                        }
                    }
                }
            }
        }
    }

    if (showForm) {
        UsuarioFormDialog(
            initial = editing,
            roles = uiState.roles,
            guardando = uiState.guardando,
            onDismiss = { showForm = false },
            onSubmit = { correo, nombre, apellido, password, rol ->
                if (editing == null) {
                    onCrear(correo, nombre, apellido, password, rol) { showForm = false }
                } else {
                    onActualizar(editing!!.publicId, correo, nombre, apellido, password, rol) { showForm = false }
                }
            }
        )
    }
    if (confirmDeleteId != null) {
        AlertDialog(
            onDismissRequest = { confirmDeleteId = null },
            title = { Text("Desactivar usuario") },
            text = { Text("¿Seguro que deseas desactivar este usuario?") },
            confirmButton = { Button(onClick = { onDesactivar(confirmDeleteId!!); confirmDeleteId = null }) { Text("Desactivar") } },
            dismissButton = { TextButton(onClick = { confirmDeleteId = null }) { Text("Cancelar") } }
        )
    }
}

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
private fun UsuarioFormDialog(
    initial: User?,
    roles: List<co.edu.iub.incidencias.domain.model.Rol>,
    guardando: Boolean,
    onDismiss: () -> Unit,
    onSubmit: (String, String, String, String, String) -> Unit
) {
    var correo by remember { mutableStateOf(initial?.correo ?: "") }
    var nombre by remember { mutableStateOf(initial?.nombre ?: "") }
    var apellido by remember { mutableStateOf(initial?.apellido ?: "") }
    var password by remember { mutableStateOf("") }
    var rolCodigo by remember { mutableStateOf(initial?.rolPrincipal ?: roles.firstOrNull()?.codigo.orEmpty()) }
    var expanded by remember { mutableStateOf(false) }
    val isEdit = initial != null
    val canSubmit = correo.isNotBlank() && nombre.isNotBlank() && apellido.isNotBlank() && rolCodigo.isNotBlank() && (isEdit || password.isNotBlank())

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isEdit) "Editar usuario" else "Nuevo usuario") },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = correo, onValueChange = { correo = it }, label = { Text("Correo") }, singleLine = true)
                OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") }, singleLine = true)
                OutlinedTextField(value = apellido, onValueChange = { apellido = it }, label = { Text("Apellido") }, singleLine = true)
                OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text(if (isEdit) "Contraseña (opcional)" else "Contraseña") }, singleLine = true)
                ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
                    OutlinedTextField(
                        value = roles.firstOrNull { it.codigo.equals(rolCodigo, true) }?.let { "${it.nombre} (${it.codigo})" } ?: rolCodigo,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Rol") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                        modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable).fillMaxWidth()
                    )
                    ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                        roles.filter { it.estado }.forEach { r ->
                            DropdownMenuItem(text = { Text("${r.nombre} (${r.codigo})") }, onClick = { rolCodigo = r.codigo; expanded = false })
                        }
                    }
                }
                if (!isEdit) Text("El rol se asignará al crear el usuario.", color = Muted, fontSize = 12.sp)
            }
        },
        confirmButton = {
            Button(onClick = { onSubmit(correo, nombre, apellido, password, rolCodigo) }, enabled = !guardando && canSubmit) {
                Text(if (guardando) "Guardando..." else "Guardar")
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar") } }
    )
}
