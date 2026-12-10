package co.edu.iub.incidencias.ui.components.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.edu.iub.incidencias.ui.theme.Danger
import co.edu.iub.incidencias.ui.theme.DangerBg
import co.edu.iub.incidencias.ui.theme.Muted
import co.edu.iub.incidencias.ui.theme.NeutralBg
import co.edu.iub.incidencias.ui.theme.Success
import co.edu.iub.incidencias.ui.theme.SuccessBg

@Composable
fun StatusBadge(text: String, tone: String = "neutral") {
    val (fg, bg) = when (tone.lowercase()) {
        "success", "activo", "resuelta", "cerrada" -> Success to SuccessBg
        "danger", "inactivo", "alta", "critica" -> Danger to DangerBg
        else -> Muted to NeutralBg
    }
    Box(
        modifier = Modifier
            .background(bg, RoundedCornerShape(5.dp))
            .padding(horizontal = 9.dp, vertical = 6.dp)
    ) {
        Text(text, color = fg, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
    }
}
