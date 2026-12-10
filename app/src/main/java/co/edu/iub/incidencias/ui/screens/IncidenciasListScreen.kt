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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.edu.iub.incidencias.domain.model.IncidenciaGestion
import co.edu.iub.incidencias.ui.components.common.AppAlert
import co.edu.iub.incidencias.ui.components.common.AlertType
import co.edu.iub.incidencias.ui.components.common.EmptyState
import co.edu.iub.incidencias.ui.components.common.ErrorState
import co.edu.iub.incidencias.ui.components.common.LoadingState
import co.edu.iub.incidencias.ui.components.common.PageHeader
import co.edu.iub.incidencias.ui.components.common.PanelCard
import co.edu.iub.incidencias.ui.components.common.StatusBadge
import co.edu.iub.incidencias.ui.state.IncidenciaUiState
import co.edu.iub.incidencias.ui.theme.Line
import co.edu.iub.incidencias.ui.theme.Muted
import co.edu.iub.incidencias.ui.theme.Navy

private enum class IncTab(val label: String) { TODAS("Todas"), DISPONIBLES("Disponibles"), ASIGNADAS("Mis asignadas") }

@Composable
fun IncidenciasListScreen(
    uiState: IncidenciaUiState,
    onLoad: () -> Unit,
    onLoadGestion: () -> Unit,
    onBusquedaChange: (String) -> Unit,
    onIncidenciaClick: (String) -> Unit,
    onBack: () -> Unit
) {
    LaunchedEffect(Unit) { onLoad(); onLoadGestion() }
    var tab by remember { mutableIntStateOf(0) }
    val filtradas = if (uiState.busqueda.isBlank()) uiState.incidencias else {
        val q = uiState.busqueda.trim().lowercase()
        uiState.incidencias.filter { it.folio.lowercase().contains(q) || it.titulo.lowercase().contains(q) || it.estadoNombre.lowercase().contains(q) || it.categoriaNombre.lowercase().contains(q) }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        PageHeader(eyebrow = "Incidencias", title = "Incidencias reportadas", description = "Consulta y da seguimiento a los reportes.", icon = Icons.Filled.Assignment)
        if (uiState.mensaje != null) AppAlert(uiState.mensaje, AlertType.SUCCESS)
        if (uiState.error != null && (uiState.incidencias.isNotEmpty() || uiState.disponibles.isNotEmpty() || uiState.asignadas.isNotEmpty())) AppAlert(uiState.error, AlertType.ERROR)
        ScrollableTabRow(selectedTabIndex = tab, edgePadding = 0.dp) {
            IncTab.entries.forEachIndexed { i, t -> Tab(selected = tab == i, onClick = { tab = i }, text = { Text(t.label) }) }
        }
        PanelCard {
            OutlinedTextField(
                value = uiState.busqueda,
                onValueChange = onBusquedaChange,
                label = { Text("Buscar por folio, título, estado o categoría") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null, tint = Muted) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(7.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Navy, unfocusedBorderColor = Line)
            )
        }
        when (IncTab.entries[tab]) {
            IncTab.TODAS -> {
                when {
                    uiState.cargandoLista && uiState.incidencias.isEmpty() -> LoadingState()
                    uiState.error != null && uiState.incidencias.isEmpty() -> ErrorState(uiState.error, onLoad)
                    filtradas.isEmpty() -> PanelCard { EmptyState("Sin incidencias", "No hay incidencias para mostrar.") }
                    else -> {
                        Text("${filtradas.size} resultado(s)", color = Muted, fontSize = 12.sp)
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(filtradas, key = { it.publicId }) { inc ->
                                PanelCard(modifier = Modifier.clickable { onIncidenciaClick(inc.publicId) }) {
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(Icons.Filled.Assignment, contentDescription = null, tint = Navy, modifier = Modifier.size(18.dp))
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(inc.folio, color = Navy, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                        }
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            StatusBadge(inc.estadoNombre, if (inc.esFinal) "success" else "neutral")
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Icon(Icons.Filled.ChevronRight, contentDescription = null, tint = Muted, modifier = Modifier.size(18.dp))
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(inc.titulo, fontWeight = FontWeight.SemiBold)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text("Categoría: ${inc.categoriaNombre} • Prioridad: ${inc.prioridadNombre}", color = Muted, fontSize = 12.sp)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Filled.Place, contentDescription = null, tint = Muted, modifier = Modifier.size(14.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("${inc.edificioNombre} / ${inc.ubicacionNombre}", color = Muted, fontSize = 12.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            }
            IncTab.DISPONIBLES -> GestionList(uiState.cargandoGestion, uiState.disponibles, "Sin incidencias disponibles", onIncidenciaClick)
            IncTab.ASIGNADAS -> GestionList(uiState.cargandoGestion, uiState.asignadas, "No tienes incidencias asignadas", onIncidenciaClick)
        }
    }
}

@Composable
private fun GestionList(loading: Boolean, items: List<IncidenciaGestion>, emptyMsg: String, onClick: (String) -> Unit) {
    when {
        loading && items.isEmpty() -> LoadingState()
        items.isEmpty() -> PanelCard { EmptyState(emptyMsg, "Cuando haya registros aparecerán aquí.") }
        else -> LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(items, key = { it.publicId }) { inc ->
                PanelCard(modifier = Modifier.clickable { onClick(inc.publicId) }) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Assignment, contentDescription = null, tint = Navy, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(inc.folio, color = Navy, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            StatusBadge(inc.estadoNombre, if (inc.esFinal) "success" else "warning")
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(Icons.Filled.ChevronRight, contentDescription = null, tint = Muted, modifier = Modifier.size(18.dp))
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(inc.titulo, fontWeight = FontWeight.SemiBold)
                    Text("Categoría: ${inc.categoriaNombre} • Prioridad: ${inc.prioridadNombre}", color = Muted, fontSize = 12.sp)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Place, contentDescription = null, tint = Muted, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("${inc.edificioNombre} / ${inc.ubicacionNombre}", color = Muted, fontSize = 12.sp)
                    }
                    inc.asignacion?.let { a ->
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Person, contentDescription = null, tint = Muted, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Responsable: ${a.responsableNombre ?: "Sin asignar"}", color = Muted, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}
