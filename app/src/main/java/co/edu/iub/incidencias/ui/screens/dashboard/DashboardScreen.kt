package co.edu.iub.incidencias.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.edu.iub.incidencias.domain.model.User
import co.edu.iub.incidencias.navigation.Routes
import co.edu.iub.incidencias.ui.components.common.PageHeader
import co.edu.iub.incidencias.ui.components.common.PanelCard
import co.edu.iub.incidencias.ui.theme.Line
import co.edu.iub.incidencias.ui.theme.Muted
import co.edu.iub.incidencias.ui.theme.Navy
import co.edu.iub.incidencias.ui.theme.Yellow

@Composable
fun DashboardScreen(
    user: User?,
    onNavigate: (String) -> Unit
) {
    val roles = user?.codigosRol ?: emptySet()
    val admin = "ADMINISTRADOR" in roles
    val puedeReportar = "ESTUDIANTE" in roles || "DOCENTE" in roles || admin

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            PageHeader(
                eyebrow = "Resumen",
                title = "Hola, ${user?.nombre ?: "usuario"}",
                description = "Gestiona y da seguimiento a las incidencias de la comunidad IUB."
            )
        }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                StatCard("Rol", user?.rolPrincipal ?: "-", modifier = Modifier.weight(1f))
                StatCard("Cuenta", if (user?.estado == true) "Activa" else "Inactiva", modifier = Modifier.weight(1f))
            }
        }

        item {
            PanelCard {
                Text("Acciones rápidas", fontWeight = FontWeight.SemiBold, fontSize = 16.sp, color = Navy)
                Spacer(modifier = Modifier.height(4.dp))
                Text("Accede a las funciones disponibles para tu rol.", color = Muted, fontSize = 12.sp)
            }
        }

        if (puedeReportar) {
            item { ActionCard("Registrar incidencia", "Reporta un problema desde un código QR.", "01", Icons.Filled.Assignment) { onNavigate(Routes.CREAR_INCIDENCIA) } }
        }
        item { ActionCard("Incidencias", "Consulta y da seguimiento a los reportes.", "02", Icons.Filled.Assignment) { onNavigate(Routes.INCIDENCIAS) } }
        item { ActionCard("Escanear QR / Ubicación", "Identifica el espacio donde ocurre la incidencia.", "03", Icons.Filled.QrCodeScanner) { onNavigate(Routes.QR_SCAN) } }
        item { ActionCard("Ubicaciones", "Consulta edificios y espacios del campus.", "04", Icons.Filled.LocationOn) { onNavigate(Routes.UBICACIONES) } }
        item { ActionCard("Mi perfil", "Consulta tu información y rol.", "05", Icons.Filled.AccountCircle) { onNavigate(Routes.PERFIL) } }
        if (admin) {
            item { ActionCard("Usuarios", "Consulta usuarios registrados.", "06", Icons.Filled.People) { onNavigate(Routes.USUARIOS) } }
            item { ActionCard("Administración y catálogos", "Edificios, ubicaciones, categorías, prioridades y estados.", "07", Icons.Filled.Settings) { onNavigate(Routes.ADMIN_CATALOGOS) } }
        }
    }
}

@Composable
private fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    PanelCard(modifier = modifier) {
        Text(label.uppercase(), color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text(value, color = Navy, fontWeight = FontWeight.Bold, fontSize = 18.sp)
    }
}

@Composable
private fun ActionCard(title: String, description: String, number: String, icon: ImageVector, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, Line)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(44.dp).background(Color(0xFFF0F2F6), RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = null, tint = Navy, modifier = Modifier.size(22.dp))
                }
                Text(number, color = Color(0xFFC4C9D3), fontSize = 12.sp, letterSpacing = 1.sp)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(title, fontWeight = FontWeight.SemiBold, fontSize = 17.sp, color = Navy)
            Spacer(modifier = Modifier.height(6.dp))
            Text(description, color = Muted, fontSize = 13.sp, lineHeight = 19.sp)
            Spacer(modifier = Modifier.height(14.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Abrir", color = Navy, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Text("→", color = Navy, fontSize = 12.sp)
            }
        }
    }
}
