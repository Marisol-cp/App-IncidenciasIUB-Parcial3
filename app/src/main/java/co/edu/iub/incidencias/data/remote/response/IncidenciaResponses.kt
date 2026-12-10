package co.edu.iub.incidencias.data.remote.response

import com.google.gson.annotations.SerializedName

data class IncidenciaResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("folio") val folio: String = "",
    @SerializedName("titulo") val titulo: String = "",
    @SerializedName("descripcion") val descripcion: String = "",
    @SerializedName("reportado_por_public_id") val reportadoPorPublicId: String = "",
    @SerializedName("reportado_por_nombre") val reportadoPorNombre: String = "",
    @SerializedName("reportado_por_correo") val reportadoPorCorreo: String = "",
    @SerializedName("ubicacion_public_id") val ubicacionPublicId: String = "",
    @SerializedName("ubicacion_codigo") val ubicacionCodigo: String = "",
    @SerializedName("ubicacion_nombre") val ubicacionNombre: String = "",
    @SerializedName("edificio_public_id") val edificioPublicId: String = "",
    @SerializedName("edificio_nombre") val edificioNombre: String = "",
    @SerializedName("categoria_public_id") val categoriaPublicId: String = "",
    @SerializedName("categoria_nombre") val categoriaNombre: String = "",
    @SerializedName("prioridad_public_id") val prioridadPublicId: String = "",
    @SerializedName("prioridad_nombre") val prioridadNombre: String = "",
    @SerializedName("prioridad_nivel") val prioridadNivel: Int = 0,
    @SerializedName("estado_incidencia_public_id") val estadoIncidenciaPublicId: String = "",
    @SerializedName("estado_incidencia_codigo") val estadoIncidenciaCodigo: String = "",
    @SerializedName("estado_incidencia_nombre") val estadoIncidenciaNombre: String = "",
    @SerializedName("es_final") val esFinal: Boolean = false,
    @SerializedName("estado") val estado: Boolean = true,
    @SerializedName("qr_public_id") val qrPublicId: String? = null,
    @SerializedName("piso") val piso: String = "",
    @SerializedName("tipo") val tipo: String = "",
    @SerializedName("creado") val creado: String = "",
    @SerializedName("actualizado") val actualizado: String = "",
    @SerializedName("resuelta_en") val resueltaEn: String? = null
)

data class IncidenciaSummaryResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("folio") val folio: String = "",
    @SerializedName("titulo") val titulo: String = "",
    @SerializedName("reportado_por_nombre") val reportadoPorNombre: String = "",
    @SerializedName("reportado_por_correo") val reportadoPorCorreo: String = "",
    @SerializedName("ubicacion_codigo") val ubicacionCodigo: String = "",
    @SerializedName("ubicacion_nombre") val ubicacionNombre: String = "",
    @SerializedName("edificio_nombre") val edificioNombre: String = "",
    @SerializedName("categoria_nombre") val categoriaNombre: String = "",
    @SerializedName("prioridad_nombre") val prioridadNombre: String = "",
    @SerializedName("prioridad_nivel") val prioridadNivel: Int = 0,
    @SerializedName("estado_incidencia_codigo") val estadoIncidenciaCodigo: String = "",
    @SerializedName("estado_incidencia_nombre") val estadoIncidenciaNombre: String = "",
    @SerializedName("es_final") val esFinal: Boolean = false,
    @SerializedName("estado") val estado: Boolean = true,
    @SerializedName("creado") val creado: String = ""
)

data class IncidenciaListResponse(
    @SerializedName("items") val items: List<IncidenciaSummaryResponse> = emptyList(),
    @SerializedName("total") val total: Int = 0,
    @SerializedName("page") val page: Int = 1,
    @SerializedName("page_size") val pageSize: Int = 20
)

data class CategoriaOpcionResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("codigo") val codigo: String = "",
    @SerializedName("nombre") val nombre: String = "",
    @SerializedName("descripcion") val descripcion: String? = null
)

data class PrioridadOpcionResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("codigo") val codigo: String = "",
    @SerializedName("nombre") val nombre: String = "",
    @SerializedName("nivel") val nivel: Int = 0
)

data class EstadoInicialOpcionResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("codigo") val codigo: String = "",
    @SerializedName("nombre") val nombre: String = ""
)

data class IncidenciaOpcionesResponse(
    @SerializedName("categorias") val categorias: List<CategoriaOpcionResponse> = emptyList(),
    @SerializedName("prioridades") val prioridades: List<PrioridadOpcionResponse> = emptyList(),
    @SerializedName("estado_inicial") val estadoInicial: EstadoInicialOpcionResponse = EstadoInicialOpcionResponse()
)
