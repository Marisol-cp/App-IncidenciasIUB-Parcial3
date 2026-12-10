package co.edu.iub.incidencias.ui.screens.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.edu.iub.incidencias.R
import co.edu.iub.incidencias.ui.components.common.AppAlert
import co.edu.iub.incidencias.ui.state.AuthUiState
import co.edu.iub.incidencias.ui.theme.Background
import co.edu.iub.incidencias.ui.theme.Line
import co.edu.iub.incidencias.ui.theme.Muted
import co.edu.iub.incidencias.ui.theme.Navy
import co.edu.iub.incidencias.ui.theme.Yellow

@Composable
fun LoginScreen(
    uiState: AuthUiState,
    onCorreoChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLogin: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .verticalScroll(rememberScrollState())
            .imePadding()
    ) {
        // Brand panel (como el lado izquierdo del login web)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Navy)
                .padding(horizontal = 24.dp, vertical = 32.dp)
        ) {
            Column {
                Surface(color = Color.White, shape = RoundedCornerShape(8.dp)) {
                    Image(
                        painter = painterResource(id = R.drawable.logo_iub),
                        contentDescription = "Logo IUB",
                        modifier = Modifier.padding(6.dp).size(84.dp)
                    )
                }
                Spacer(modifier = Modifier.height(20.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(9.dp).background(Yellow, CircleShape))
                    Spacer(modifier = Modifier.width(9.dp))
                    Text("ACCESO INSTITUCIONAL", color = Yellow, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.7.sp)
                }
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "Bienvenido al portal",
                    color = Color.White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 36.sp
                )
                Text(
                    text = "de incidencias.",
                    color = Yellow,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 36.sp
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Ingresa con tu cuenta institucional para reportar y dar seguimiento a incidencias en el campus.",
                    color = Color(0xFFCCD1DD),
                    fontSize = 13.sp,
                    lineHeight = 20.sp
                )
            }
        }

        // Form panel
        Column(modifier = Modifier.padding(24.dp)) {
            Text("INICIAR SESIÓN", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.7.sp)
            Spacer(modifier = Modifier.height(10.dp))
            Text("Ingresa a tu cuenta", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(6.dp))
            Text("Usa el correo y la contraseña registrados.", color = Muted, fontSize = 13.sp)

            Spacer(modifier = Modifier.height(20.dp))
            Text("Correo institucional", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Navy)
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = uiState.correo,
                onValueChange = onCorreoChange,
                placeholder = { Text("correo@unibarranquilla.edu.co", color = Muted) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(7.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Navy,
                    unfocusedBorderColor = Line
                )
            )

            Spacer(modifier = Modifier.height(16.dp))
            Text("Contraseña", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Navy)
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = uiState.password,
                onValueChange = onPasswordChange,
                placeholder = { Text("Ingresa tu contraseña", color = Muted) },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(7.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Navy,
                    unfocusedBorderColor = Line
                )
            )

            if (uiState.error != null) {
                Spacer(modifier = Modifier.height(14.dp))
                AppAlert(message = uiState.error, type = co.edu.iub.incidencias.ui.components.common.AlertType.ERROR)
            }

            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = onLogin,
                enabled = !uiState.loading,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(7.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Navy, contentColor = Color.White)
            ) {
                if (uiState.loading) {
                    CircularProgressIndicator(strokeWidth = 2.dp, color = Color.White, modifier = Modifier.size(20.dp))
                } else {
                    Text("Iniciar sesión", fontWeight = FontWeight.SemiBold)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Text(
                "Acceso restringido a cuentas registradas por la institución.",
                color = Muted,
                fontSize = 11.sp,
                lineHeight = 16.sp
            )
        }
    }
}
