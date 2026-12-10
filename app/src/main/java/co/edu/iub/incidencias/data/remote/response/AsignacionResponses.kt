package co.edu.iub.incidencias.data.remote.response

import com.google.gson.annotations.SerializedName

data class AreaResponsableResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("codigo") val codigo: String = "",
    @SerializedName("nombre") val nombre: String = ""
)

data class AsignacionResumenResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("area_public_id") val areaPublicId: String = "",
    @SerializedName("area_codigo") val areaCodigo: String = "",
    @SerializedName("area_nombre") val areaNombre: String = "",
    @SerializedName("responsable_public_id") val responsablePublicId: String? = null,
    @SerializedName("responsable_nombre") val responsableNombre: String? = null,
    @SerializedName("responsable_correo") val responsableCorreo: String? = null,
    @SerializedName("asignado_en") val asignadoEn: String = "",
    @SerializedName("finalizado_en") val finalizadoEn: String? = null,
    @SerializedName("observaciones") val observaciones: String? = null
)

data class AsignacionResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("area_public_id") val areaPublicId: String = "",
    @SerializedName("area_codigo") val areaCodigo: String = "",
    @SerializedName("area_nombre") val areaNombre: String = "",
    @SerializedName("responsable_public_id") val responsablePublicId: String? = null,
    @SerializedName("responsable_nombre") val responsableNombre: String? = null,
    @SerializedName("responsable_correo") val responsableCorreo: String? = null,
    @SerializedName("asignado_en") val asignadoEn: String = "",
    @SerializedName("finalizado_en") val finalizadoEn: String? = null,
    @SerializedName("observaciones") val observaciones: String? = null,
    @SerializedName("incidencia_public_id") val incidenciaPublicId: String = "",
    @SerializedName("folio") val folio: String = "",
    @SerializedName("asignado_por_public_id") val asignadoPorPublicId: String = "",
    @SerializedName("asignado_por_nombre") val asignadoPorNombre: String = "",
    @SerializedName("estado") val estado: Boolean = true,
    @SerializedName("creado") val creado: String = "",
    @SerializedName("actualizado") val actualizado: String = ""
)

data class AsignacionListResponse(
    @SerializedName("items") val items: List<AsignacionResponse> = emptyList(),
    @SerializedName("total") val total: Int = 0,
    @SerializedName("page") val page: Int = 1,
    @SerializedName("page_size") val pageSize: Int = 20
)

data class IncidenciaGestionSummaryResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("folio") val folio: String = "",
    @SerializedName("titulo") val titulo: String = "",
    @SerializedName("reportado_por_public_id") val reportadoPorPublicId: String = "",
    @SerializedName("reportado_por_nombre") val reportadoPorNombre: String = "",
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
    @SerializedName("creado") val creado: String = "",
    @SerializedName("actualizado") val actualizado: String = "",
    @SerializedName("resuelta_en") val resueltaEn: String? = null,
    @SerializedName("asignacion") val asignacion: AsignacionResumenResponse? = null
)

data class IncidenciaGestionListResponse(
    @SerializedName("items") val items: List<IncidenciaGestionSummaryResponse> = emptyList(),
    @SerializedName("total") val total: Int = 0,
    @SerializedName("page") val page: Int = 1,
    @SerializedName("page_size") val pageSize: Int = 20
)

data class EstadoActualResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("folio") val folio: String = "",
    @SerializedName("actualizado") val actualizado: String = "",
    @SerializedName("resuelta_en") val resueltaEn: String? = null,
    @SerializedName("estado_incidencia_public_id") val estadoIncidenciaPublicId: String = "",
    @SerializedName("codigo") val codigo: String = "",
    @SerializedName("nombre") val nombre: String = "",
    @SerializedName("es_final") val esFinal: Boolean = false,
    @SerializedName("asignacion") val asignacion: AsignacionResumenResponse? = null
)

data class HistorialItemResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("incidencia_public_id") val incidenciaPublicId: String = "",
    @SerializedName("folio") val folio: String = "",
    @SerializedName("cambiado_por_public_id") val cambiadoPorPublicId: String = "",
    @SerializedName("cambiado_por_nombre") val cambiadoPorNombre: String = "",
    @SerializedName("estado_anterior_public_id") val estadoAnteriorPublicId: String? = null,
    @SerializedName("estado_anterior_codigo") val estadoAnteriorCodigo: String? = null,
    @SerializedName("estado_anterior_nombre") val estadoAnteriorNombre: String? = null,
    @SerializedName("estado_nuevo_public_id") val estadoNuevoPublicId: String = "",
    @SerializedName("estado_nuevo_codigo") val estadoNuevoCodigo: String = "",
    @SerializedName("estado_nuevo_nombre") val estadoNuevoNombre: String = "",
    @SerializedName("observacion") val observacion: String? = null,
    @SerializedName("creado") val creado: String = ""
)

data class HistorialListResponse(
    @SerializedName("items") val items: List<HistorialItemResponse> = emptyList(),
    @SerializedName("total") val total: Int = 0,
    @SerializedName("page") val page: Int = 1,
    @SerializedName("page_size") val pageSize: Int = 20
)
