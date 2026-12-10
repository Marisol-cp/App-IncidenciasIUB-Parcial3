package co.edu.iub.incidencias.ui.components.common

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.edu.iub.incidencias.ui.theme.Danger
import co.edu.iub.incidencias.ui.theme.DangerBg
import co.edu.iub.incidencias.ui.theme.Line
import co.edu.iub.incidencias.ui.theme.Success
import co.edu.iub.incidencias.ui.theme.SuccessBg

enum class AlertType { ERROR, SUCCESS, INFO }

@Composable
fun AppAlert(message: String, type: AlertType = AlertType.ERROR, modifier: Modifier = Modifier) {
    val (fg, bg, border) = when (type) {
        AlertType.ERROR -> Triple(Danger, DangerBg, Danger.copy(alpha = 0.2f))
        AlertType.SUCCESS -> Triple(Success, SuccessBg, Success.copy(alpha = 0.2f))
        AlertType.INFO -> Triple(co.edu.iub.incidencias.ui.theme.Navy, co.edu.iub.incidencias.ui.theme.NeutralBg, Line)
    }
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(bg, RoundedCornerShape(8.dp))
            .border(1.dp, border, RoundedCornerShape(8.dp))
            .padding(14.dp)
    ) {
        Text(message, color = fg, fontSize = 13.sp, lineHeight = 18.sp)
    }
}
