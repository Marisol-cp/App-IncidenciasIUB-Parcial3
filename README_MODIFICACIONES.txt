MODIFICACIONES DE COMPATIBILIDAD

- Android Gradle Plugin (AGP): 8.8.0
- Gradle Wrapper: 8.10.2 (version requerida por AGP 8.8)
- compileSdk y targetSdk: 35 (AGP 8.8 admite hasta API 35)
- Java source/target: 17
- Se ajustaron versiones de algunas dependencias AndroidX, Compose, Hilt y KSP para mantener compatibilidad con esta configuración.
- Se eliminó local.properties porque contiene una ruta del SDK específica del equipo donde se creó el proyecto. Android Studio la regenerará al abrir el proyecto.

NOTA: La compilación no pudo verificarse en este entorno porque no hay conexión de red para descargar Gradle y las dependencias. Abre el proyecto en Android Studio, espera la sincronización y verifica que tengas instalado Android SDK Platform 35 y JDK 17.
