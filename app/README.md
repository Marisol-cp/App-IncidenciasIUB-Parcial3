# IUB Incidencias

Aplicación móvil desarrollada para la **Institución Universitaria de Barranquilla (IUB)**, orientada al registro, consulta y gestión de incidencias dentro de las instalaciones de la institución.

La aplicación permite reportar problemas, identificar ubicaciones mediante códigos QR, consultar incidencias y realizar seguimiento a su atención.

## 1. Tecnologías utilizadas

El proyecto está desarrollado utilizando las siguientes tecnologías:

- **Lenguaje:** Kotlin.
- **Entorno de desarrollo:** Android Studio.
- **Interfaz gráfica:** Jetpack Compose y Material 3.
- **Arquitectura:** MVVM (Model-View-ViewModel).
- **Consumo de servicios:** Retrofit.
- **Procesamiento JSON:** Gson.
- **Inyección de dependencias:** Hilt.
- **Almacenamiento de sesión:** DataStore Preferences.
- **Procesamiento de códigos QR:** CameraX y Google ML Kit.
- **Programación asíncrona:** Kotlin Coroutines.
- **Backend:** API REST desplegada en Render.

## 2. Requisitos del sistema

Para ejecutar el proyecto se necesita:

- Android Studio.
- JDK 17.
- Android SDK Platform 35.
- Gradle 8.10.2.
- Android Gradle Plugin (AGP) 8.8.0.
- Emulador Android o dispositivo físico.
- Conexión a Internet.

**Configuración de Android:**

- `minSdk`: 26.
- `compileSdk`: 35.
- `targetSdk`: 35.
- `versionName`: 1.0.

## 3. Código fuente

El código fuente completo se encuentra organizado dentro del módulo `app`, siguiendo una estructura por capas para facilitar el mantenimiento y la organización del proyecto.

```text
IncidenciasIUBApp/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/co/edu/iub/incidencias/
│           │   ├── core/
│           │   │   ├── network/
│           │   │   ├── session/
│           │   │   └── util/
│           │   │
│           │   ├── data/
│           │   │   ├── mapper/
│           │   │   ├── remote/
│           │   │   └── repository/
│           │   │
│           │   ├── di/
│           │   │
│           │   ├── domain/
│           │   │   ├── model/
│           │   │   ├── repository/
│           │   │   └── usecase/
│           │   │
│           │   ├── navigation/
│           │   │
│           │   └── ui/
│           │       ├── components/
│           │       ├── screens/
│           │       ├── state/
│           │       ├── theme/
│           │       └── viewModel/
│           │
│           ├── AndroidManifest.xml
│           └── res/
│
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
│
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
└── README.md
```

### Descripción de las capas

- **Core:** contiene las configuraciones de red, administración de sesiones y utilidades generales.
- **Data:** contiene las conexiones con la API, los modelos de respuesta, los mappers y las implementaciones de los repositorios.
- **Domain:** contiene los modelos, contratos de repositorios y casos de uso de la aplicación.
- **DI:** administra la inyección de dependencias mediante Hilt.
- **Navigation:** administra la navegación entre las diferentes pantallas.
- **UI:** contiene las pantallas, componentes visuales, estados y ViewModels.

## 4. Configuración y conexión con el backend

La aplicación se conecta a un backend mediante una API REST desplegada en Render.

**URL base del backend:**

```text
https://proyecto-iub-incidencias.onrender.com/api/v1/
```

### Configuración de conexión

La dirección del backend se encuentra configurada en el archivo:

```text
app/src/main/java/co/edu/iub/incidencias/di/NetworkModule.kt
```

Dentro de este archivo se encuentra la constante:

```kotlin
    "https://proyecto-iub-incidencias.onrender.com/api/v1/"
```

La aplicación utiliza Retrofit para realizar las solicitudes HTTP y Gson para procesar las respuestas JSON.

La autenticación se realiza mediante tokens. Después de iniciar sesión, el token obtenido se almacena en la sesión local y se envía automáticamente en las solicitudes protegidas mediante el encabezado:

```text
Authorization: Bearer TOKEN
```

Esta funcionalidad se encuentra implementada en `AuthInterceptor.kt`.

**Importante:** El proyecto ya contiene la dirección del backend, por lo que no es necesario modificar archivos de configuración para conectarse al servidor actual.

## 5. Instrucciones para ejecutar la aplicación

### Paso 1. Obtener el código fuente

Clonar el repositorio o descargar el archivo ZIP del proyecto y extraerlo en una carpeta local.

### Paso 2. Abrir el proyecto

1. Iniciar Android Studio.
2. Seleccionar la opción **Open**.
3. Buscar la carpeta `IncidenciasIUBApp`.
4. Abrir el proyecto.

### Paso 3. Sincronizar Gradle

Esperar a que Android Studio reconozca el proyecto y descargue las dependencias necesarias.

Si aparece la opción **Sync Project with Gradle Files**, seleccionarla para completar la sincronización.

Verificar que se encuentren instalados JDK 17 y Android SDK Platform 35.

### Paso 4. Configurar un dispositivo

Se puede utilizar:

- Un emulador Android creado desde Device Manager.
- Un dispositivo Android físico conectado mediante USB con la depuración USB habilitada.

### Paso 5. Ejecutar la aplicación

1. Seleccionar la configuración de ejecución `app`.
2. Elegir el emulador o dispositivo conectado.
3. Presionar el botón **Run ▶**.
4. Esperar a que finalice la compilación e instalación.

Una vez instalada, la aplicación aparecerá con el nombre **Incidencias IUB**.

## 6. Datos de acceso de prueba

La aplicación requiere autenticación para acceder a sus funcionalidades.

Se proporciona la siguiente cuenta de prueba:

| Campo | Datos |
|---|---|
| Correo electrónico | admin@iub.co |
| Contraseña | KICHOlyn2 |
| Rol | Administrador |

**Nota:** Esta cuenta está destinada a las pruebas y demostraciones del proyecto. Su acceso depende de que el usuario continúe habilitado en el backend.

## 7. Funcionalidades principales

La aplicación cuenta con los siguientes módulos:

1. **Inicio de sesión:** permite ingresar mediante credenciales.
2. **Dashboard:** presenta los accesos principales del sistema.
3. **Registro de incidencias:** permite crear reportes de problemas dentro de la institución.
4. **Consulta de incidencias:** permite visualizar y buscar reportes registrados.
5. **Gestión de incidencias:** permite tomar reportes, asignar responsables y actualizar estados.
6. **Escaneo QR:** permite identificar ubicaciones mediante códigos QR o validación manual.
7. **Ubicaciones:** permite consultar y administrar edificios y espacios físicos.
8. **Perfil:** permite consultar la información de la cuenta.
9. **Usuarios:** permite administrar las cuentas registradas.
10. **Administración y catálogos:** permite gestionar categorías, prioridades, estados, códigos QR y roles.

## 8. Permisos de la aplicación

La aplicación solicita los siguientes permisos:

- **Internet:** necesario para comunicarse con el backend y consumir los servicios REST.
- **Cámara:** necesario para escanear los códigos QR de las ubicaciones.

El permiso de cámara se solicita cuando se utiliza la funcionalidad de escaneo QR.

## 9. Consideraciones adicionales

- Se requiere conexión a Internet para utilizar los servicios del backend.
- Las funcionalidades administrativas dependen de los permisos asociados al rol del usuario.
- Si el escaneo QR no funciona en el emulador, se puede utilizar la opción de validación manual mediante UUID.
- El backend está desplegado en Render y la aplicación consume directamente sus servicios.
- La primera conexión al backend puede tardar si el servicio se encuentra inactivo temporalmente.

## 10. Autoría

**Proyecto:** IUB Incidencias.

**Institución:** Institución Universitaria de Barranquilla (IUB).

**Tipo de proyecto:** Aplicación móvil Android para el registro y gestión de incidencias.

**Versión:** 1.0.