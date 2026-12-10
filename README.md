# Incidencias IUB (App Android)

Aplicación Android (Kotlin + Jetpack Compose) para el registro y gestión de incidencias de la IUB.

## Requisitos
- Android Studio (recomendado: versión reciente con soporte AGP 8.x)
- JDK 17
- Android SDK (minSdk 24, target/compileSdk 35)
- Emulador Android o dispositivo físico

## Ejecutar la app
1. Clona o descarga este repositorio.
2. Abre Android Studio > **File > Open** y selecciona la carpeta del proyecto (`IncidenciasIUBApp`).
3. Espera la sincronización de Gradle (**Sync Project with Gradle Files**).
4. Ejecuta la app con **Run > Run 'app'** en un emulador o dispositivo físico.

> Si Android Studio solicita la ruta del SDK, configúrala en `local.properties` (este archivo no se versiona).

## Conexión al backend
La app consume la API REST desplegada en Render:

- Base URL: `https://proyecto-iub-incidencias.onrender.com/api/v1/`

La URL base está configurada en:
- `app/src/main/java/co/edu/iub/incidencias/di/NetworkModule.kt`

No se requiere configuración adicional para conectarse al backend.

## Inicio de sesión
La app requiere inicio de sesión.

**Cuenta de prueba:**
- Correo: `PENDIENTE`
- Contraseña: `PENDIENTE`

> Reemplaza estos datos por la cuenta de prueba entregada para evaluación.

## Módulos incluidos
- Inicio de sesión
- Dashboard
- Perfil
- Usuarios (administración)
- Escaneo de QR / validación manual de QR
- Registro de incidencias
- Consulta de incidencias (todas/disponibles/asignadas)
- Detalle de incidencia (estado, asignación, historial)
- Ubicaciones y edificios
- Administración de catálogos (categorías, prioridades, estados, QRs, roles)

## Notas
- El escaneo QR usa cámara (CameraX + ML Kit). En emulador, configura una webcam o usa la opción de **código manual (UUID)**.
- Algunas acciones dependen de permisos/rol (ADMINISTRADOR / RESPONSABLE).
