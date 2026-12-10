package co.edu.iub.incidencias.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.edu.iub.incidencias.ui.components.common.ErrorState
import co.edu.iub.incidencias.ui.components.common.LoadingState
import co.edu.iub.incidencias.ui.components.common.PageHeader
import co.edu.iub.incidencias.ui.components.common.PanelCard
import co.edu.iub.incidencias.ui.components.common.StatusBadge
import co.edu.iub.incidencias.ui.state.PerfilUiState
import co.edu.iub.incidencias.ui.theme.Muted
import co.edu.iub.incidencias.ui.theme.Navy
import co.edu.iub.incidencias.ui.theme.Yellow

@Composable
fun PerfilScreen(
    uiState: PerfilUiState,
    onBack: () -> Unit,
    onRetry: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        PageHeader(eyebrow = "Mi espacio", title = "Mi perfil", description = "Consulta la información de tu cuenta institucional.", icon = Icons.Filled.AccountCircle)
        when {
            uiState.cargando -> LoadingState("Cargando perfil...")
            uiState.error != null -> ErrorState(uiState.error, onRetry)
            uiState.usuario != null -> {
                val u = uiState.usuario
                PanelCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(56.dp).background(Yellow.copy(alpha = 0.25f), CircleShape), contentAlignment = Alignment.Center) {
                            Icon(Icons.Filled.Person, contentDescription = null, tint = Navy, modifier = Modifier.size(28.dp))
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column {
                            Text(u.nombreCompleto, fontWeight = FontWeight.SemiBold, fontSize = 18.sp, color = Navy)
                            Text(u.rolPrincipal, color = Muted, fontSize = 13.sp)
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    StatusBadge(text = if (u.estado) "Activo" else "Inactivo", tone = if (u.estado) "success" else "neutral")
                }
                PanelCard {
                    Text("Información personal", fontWeight = FontWeight.SemiBold, color = Navy)
                    Spacer(modifier = Modifier.height(12.dp))
                    InfoRow(icon = Icons.Filled.Person, label = "Nombre", value = u.nombreCompleto)
                    InfoRow(icon = Icons.Filled.Email, label = "Correo", value = u.correo)
                    InfoRow(icon = Icons.Filled.Shield, label = "Rol", value = u.rolPrincipal)
                    InfoRow(icon = Icons.Filled.Badge, label = "ID", value = u.publicId)
                }
            }
        }
    }
}

@Composable
private fun InfoRow(icon: ImageVector, label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalAlignment = Alignment.Top) {
        Icon(icon, contentDescription = null, tint = Navy, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(label, color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Medium)
            Text(value, color = Navy, fontSize = 14.sp)
        }
    }
}
