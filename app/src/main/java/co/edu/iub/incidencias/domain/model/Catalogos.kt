package co.edu.iub.incidencias.domain.model

data class Edificio(
    val publicId: String,
    val codigo: String,
    val nombre: String,
    val estado: Boolean
)

data class Ubicacion(
    val publicId: String,
    val codigo: String,
    val nombre: String,
    val piso: String,
    val tipo: String,
    val edificioPublicId: String,
    val edificioNombre: String,
    val estado: Boolean
)

data class Categoria(
    val publicId: String,
    val codigo: String,
    val nombre: String,
    val descripcion: String?,
    val estado: Boolean
)

data class Prioridad(
    val publicId: String,
    val codigo: String,
    val nombre: String,
    val nivel: Int,
    val estado: Boolean
)

data class EstadoIncidencia(
    val publicId: String,
    val codigo: String,
    val nombre: String,
    val orden: Int,
    val esFinal: Boolean,
    val estado: Boolean
)


data class Rol(
    val publicId: String,
    val codigo: String,
    val nombre: String,
    val estado: Boolean
)
