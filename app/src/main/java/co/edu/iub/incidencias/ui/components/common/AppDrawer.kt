package co.edu.iub.incidencias.ui.components.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.edu.iub.incidencias.R
import co.edu.iub.incidencias.domain.model.User
import co.edu.iub.incidencias.navigation.Routes
import co.edu.iub.incidencias.ui.theme.Line
import co.edu.iub.incidencias.ui.theme.Muted
import co.edu.iub.incidencias.ui.theme.Navy
import co.edu.iub.incidencias.ui.theme.Yellow

data class DrawerItem(val label: String, val route: String, val group: String = "", val icon: ImageVector)
data class DrawerGroup(val name: String, val items: List<DrawerItem>)

fun drawerGroupsFor(user: User?): List<DrawerGroup> {
    val roles = user?.codigosRol ?: emptySet()
    val admin = "ADMINISTRADOR" in roles
    val puedeReportar = "ESTUDIANTE" in roles || "DOCENTE" in roles || admin
    val items = mutableListOf<DrawerItem>()
    items += DrawerItem("Resumen", Routes.HOME, "PRINCIPAL", Icons.Filled.Dashboard)
    if (admin) items += DrawerItem("Usuarios", Routes.USUARIOS, "COMUNIDAD", Icons.Filled.People)
    if (puedeReportar) items += DrawerItem("Registrar incidencia", Routes.CREAR_INCIDENCIA, "INCIDENCIAS", Icons.Filled.Assignment)
    items += DrawerItem("Incidencias", Routes.INCIDENCIAS, "INCIDENCIAS", Icons.Filled.Assignment)
    items += DrawerItem("Escanear QR", Routes.QR_SCAN, "CAMPUS", Icons.Filled.QrCodeScanner)
    items += DrawerItem("Ubicaciones", Routes.UBICACIONES, "CAMPUS", Icons.Filled.LocationOn)
    if (admin) items += DrawerItem("Administración y catálogos", Routes.ADMIN_CATALOGOS, "CAMPUS", Icons.Filled.Settings)
    items += DrawerItem("Mi perfil", Routes.PERFIL, "MI ESPACIO", Icons.Filled.AccountCircle)

    return items.groupBy { it.group }.map { (name, groupItems) -> DrawerGroup(name, groupItems) }
}

@Composable
fun AppDrawerContent(
    user: User?,
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(300.dp)
            .background(Color.White)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(color = Color.White, shape = RoundedCornerShape(8.dp), tonalElevation = 1.dp) {
                Image(
                    painter = painterResource(id = R.drawable.logo_iub),
                    contentDescription = "IUB",
                    modifier = Modifier.size(46.dp).padding(4.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text("IUB ", color = Navy, fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
                Text("Incidencias", color = Navy, fontSize = 14.sp)
                Text("PORTAL INSTITUCIONAL", color = Muted, fontSize = 9.sp, letterSpacing = 1.sp)
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text("Un espacio para nuestra comunidad.", color = Muted, fontSize = 12.sp)
        Spacer(modifier = Modifier.height(18.dp))
        HorizontalDivider(color = Line)
        Spacer(modifier = Modifier.height(10.dp))

        drawerGroupsFor(user).forEach { group ->
            Text(group.name, color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp, modifier = Modifier.padding(vertical = 10.dp))
            group.items.forEach { item ->
                val selected = currentRoute == item.route
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (selected) Color(0xFFF4F6FA) else Color.Transparent)
                        .clickable { onNavigate(item.route) }
                        .padding(horizontal = 12.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(item.icon, contentDescription = null, tint = if (selected) Navy else Muted, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        item.label,
                        color = Navy,
                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                        fontSize = 13.sp,
                        modifier = Modifier.weight(1f)
                    )
                    if (selected) {
                        Box(modifier = Modifier.size(7.dp).background(Yellow, CircleShape))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        HorizontalDivider(color = Line)
        Spacer(modifier = Modifier.height(16.dp))
        PanelCard {
            Text("Tu cuenta, tu espacio.", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(user?.nombreCompleto ?: "Usuario", color = Muted, fontSize = 12.sp)
            Text(user?.rolPrincipal ?: "", color = Muted, fontSize = 11.sp)
        }
        Spacer(modifier = Modifier.height(12.dp))
        TextButton(onClick = onLogout) { Text("Cerrar sesión", color = Navy, fontWeight = FontWeight.SemiBold) }
        Spacer(modifier = Modifier.height(8.dp))
        Text("Institución Universitaria de Barranquilla", color = Muted, fontSize = 10.sp)
    }
}
