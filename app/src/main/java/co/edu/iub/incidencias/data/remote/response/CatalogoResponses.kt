package co.edu.iub.incidencias.data.remote.response

import com.google.gson.annotations.SerializedName

data class EdificioResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("codigo") val codigo: String = "",
    @SerializedName("nombre") val nombre: String = "",
    @SerializedName("estado") val estado: Boolean = true
)
data class EdificioListResponse(
    @SerializedName("items") val items: List<EdificioResponse> = emptyList(),
    @SerializedName("total") val total: Int = 0,
    @SerializedName("page") val page: Int = 1,
    @SerializedName("page_size") val pageSize: Int = 20
)

data class UbicacionResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("edificio_public_id") val edificioPublicId: String = "",
    @SerializedName("codigo") val codigo: String = "",
    @SerializedName("nombre") val nombre: String = "",
    @SerializedName("piso") val piso: String = "",
    @SerializedName("tipo") val tipo: String = "",
    @SerializedName("edificio_nombre") val edificioNombre: String = "",
    @SerializedName("estado") val estado: Boolean = true
)
data class UbicacionListResponse(
    @SerializedName("items") val items: List<UbicacionResponse> = emptyList(),
    @SerializedName("total") val total: Int = 0,
    @SerializedName("page") val page: Int = 1,
    @SerializedName("page_size") val pageSize: Int = 20
)

data class CategoriaIncidenciaResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("codigo") val codigo: String = "",
    @SerializedName("nombre") val nombre: String = "",
    @SerializedName("descripcion") val descripcion: String? = null,
    @SerializedName("estado") val estado: Boolean = true
)
data class CategoriaIncidenciaListResponse(
    @SerializedName("items") val items: List<CategoriaIncidenciaResponse> = emptyList(),
    @SerializedName("total") val total: Int = 0,
    @SerializedName("page") val page: Int = 1,
    @SerializedName("page_size") val pageSize: Int = 20
)

data class PrioridadResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("codigo") val codigo: String = "",
    @SerializedName("nombre") val nombre: String = "",
    @SerializedName("nivel") val nivel: Int = 0,
    @SerializedName("estado") val estado: Boolean = true
)
data class PrioridadListResponse(
    @SerializedName("items") val items: List<PrioridadResponse> = emptyList(),
    @SerializedName("total") val total: Int = 0,
    @SerializedName("page") val page: Int = 1,
    @SerializedName("page_size") val pageSize: Int = 20
)

data class EstadoIncidenciaResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("codigo") val codigo: String = "",
    @SerializedName("nombre") val nombre: String = "",
    @SerializedName("orden") val orden: Int = 0,
    @SerializedName("es_final") val esFinal: Boolean = false,
    @SerializedName("estado") val estado: Boolean = true
)
data class EstadoIncidenciaListResponse(
    @SerializedName("items") val items: List<EstadoIncidenciaResponse> = emptyList(),
    @SerializedName("total") val total: Int = 0,
    @SerializedName("page") val page: Int = 1,
    @SerializedName("page_size") val pageSize: Int = 20
)

data class QrScanContextResponse(
    @SerializedName("qr_public_id") val qrPublicId: String = "",
    @SerializedName("ubicacion_public_id") val ubicacionPublicId: String = "",
    @SerializedName("edificio_public_id") val edificioPublicId: String = "",
    @SerializedName("ubicacion_codigo") val ubicacionCodigo: String = "",
    @SerializedName("ubicacion_nombre") val ubicacionNombre: String = "",
    @SerializedName("edificio_nombre") val edificioNombre: String = "",
    @SerializedName("piso") val piso: String = "",
    @SerializedName("tipo") val tipo: String = ""
)

data class QrUbicacionResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("ubicacion_public_id") val ubicacionPublicId: String = "",
    @SerializedName("ubicacion_nombre") val ubicacionNombre: String = "",
    @SerializedName("creado_por_public_id") val creadoPorPublicId: String = "",
    @SerializedName("etiqueta") val etiqueta: String = "",
    @SerializedName("vence_en") val venceEn: String? = null,
    @SerializedName("vigente") val vigente: Boolean = false,
    @SerializedName("estado") val estado: Boolean = true
)
data class QrUbicacionListResponse(
    @SerializedName("items") val items: List<QrUbicacionResponse> = emptyList(),
    @SerializedName("total") val total: Int = 0,
    @SerializedName("page") val page: Int = 1,
    @SerializedName("page_size") val pageSize: Int = 20
)


data class RolResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("codigo") val codigo: String = "",
    @SerializedName("nombre") val nombre: String = "",
    @SerializedName("estado") val estado: Boolean = true
)
data class RolListResponse(
    @SerializedName("items") val items: List<RolResponse> = emptyList(),
    @SerializedName("total") val total: Int = 0,
    @SerializedName("page") val page: Int = 1,
    @SerializedName("page_size") val pageSize: Int = 20
)
