package co.edu.iub.incidencias.data.remote.request

import com.google.gson.annotations.SerializedName

data class UserCreateRequest(
    @SerializedName("correo") val correo: String,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("apellido") val apellido: String,
    @SerializedName("password") val password: String,
    @SerializedName("rol_codigo") val rolCodigo: String
)

data class UserUpdateRequest(
    @SerializedName("correo") val correo: String? = null,
    @SerializedName("nombre") val nombre: String? = null,
    @SerializedName("apellido") val apellido: String? = null,
    @SerializedName("password") val password: String? = null,
    @SerializedName("rol_codigo") val rolCodigo: String? = null
)

data class EdificioRequest(
    @SerializedName("codigo") val codigo: String,
    @SerializedName("nombre") val nombre: String
)
data class EdificioUpdateRequest(
    @SerializedName("codigo") val codigo: String? = null,
    @SerializedName("nombre") val nombre: String? = null,
    @SerializedName("estado") val estado: Boolean? = null
)

data class UbicacionRequest(
    @SerializedName("edificio_public_id") val edificioPublicId: String,
    @SerializedName("codigo") val codigo: String,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("piso") val piso: String,
    @SerializedName("tipo") val tipo: String
)
data class UbicacionUpdateRequest(
    @SerializedName("edificio_public_id") val edificioPublicId: String? = null,
    @SerializedName("codigo") val codigo: String? = null,
    @SerializedName("nombre") val nombre: String? = null,
    @SerializedName("piso") val piso: String? = null,
    @SerializedName("tipo") val tipo: String? = null,
    @SerializedName("estado") val estado: Boolean? = null
)

data class CategoriaRequest(
    @SerializedName("codigo") val codigo: String,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("descripcion") val descripcion: String? = null
)
data class CategoriaUpdateRequest(
    @SerializedName("codigo") val codigo: String? = null,
    @SerializedName("nombre") val nombre: String? = null,
    @SerializedName("descripcion") val descripcion: String? = null,
    @SerializedName("estado") val estado: Boolean? = null
)

data class PrioridadRequest(
    @SerializedName("codigo") val codigo: String,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("nivel") val nivel: Int
)
data class PrioridadUpdateRequest(
    @SerializedName("codigo") val codigo: String? = null,
    @SerializedName("nombre") val nombre: String? = null,
    @SerializedName("nivel") val nivel: Int? = null,
    @SerializedName("estado") val estado: Boolean? = null
)

data class EstadoRequest(
    @SerializedName("codigo") val codigo: String,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("orden") val orden: Int,
    @SerializedName("es_final") val esFinal: Boolean = false
)
data class EstadoUpdateRequest(
    @SerializedName("codigo") val codigo: String? = null,
    @SerializedName("nombre") val nombre: String? = null,
    @SerializedName("orden") val orden: Int? = null,
    @SerializedName("es_final") val esFinal: Boolean? = null,
    @SerializedName("estado") val estado: Boolean? = null
)

data class QrUbicacionRequest(
    @SerializedName("ubicacion_public_id") val ubicacionPublicId: String,
    @SerializedName("etiqueta") val etiqueta: String,
    @SerializedName("vence_en") val venceEn: String? = null
)
data class QrUbicacionUpdateRequest(
    @SerializedName("ubicacion_public_id") val ubicacionPublicId: String? = null,
    @SerializedName("etiqueta") val etiqueta: String? = null,
    @SerializedName("vence_en") val venceEn: String? = null,
    @SerializedName("estado") val estado: Boolean? = null
)


data class RolRequest(
    @SerializedName("codigo") val codigo: String,
    @SerializedName("nombre") val nombre: String
)
data class RolUpdateRequest(
    @SerializedName("codigo") val codigo: String? = null,
    @SerializedName("nombre") val nombre: String? = null,
    @SerializedName("estado") val estado: Boolean? = null
)
