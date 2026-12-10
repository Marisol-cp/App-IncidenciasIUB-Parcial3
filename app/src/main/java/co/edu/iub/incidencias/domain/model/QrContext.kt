package co.edu.iub.incidencias.domain.model

data class QrContext(
    val qrPublicId: String,
    val ubicacionPublicId: String,
    val edificioPublicId: String,
    val ubicacionCodigo: String,
    val ubicacionNombre: String,
    val edificioNombre: String,
    val piso: String,
    val tipo: String
)
