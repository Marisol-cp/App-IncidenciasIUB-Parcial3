package co.edu.iub.incidencias.domain.model

data class QrUbicacion(
    val publicId: String,
    val ubicacionPublicId: String,
    val ubicacionNombre: String,
    val etiqueta: String,
    val venceEn: String?,
    val vigente: Boolean,
    val estado: Boolean
)
