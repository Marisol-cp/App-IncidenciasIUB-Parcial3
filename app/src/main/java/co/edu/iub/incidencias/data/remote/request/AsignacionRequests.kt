package co.edu.iub.incidencias.data.remote.request

import com.google.gson.annotations.SerializedName

data class AsignacionCreateRequest(
    @SerializedName("responsable_public_id") val responsablePublicId: String,
    @SerializedName("area_public_id") val areaPublicId: String? = null,
    @SerializedName("observacion") val observacion: String? = null
)

data class CambioEstadoRequest(
    @SerializedName("estado_incidencia_public_id") val estadoIncidenciaPublicId: String,
    @SerializedName("observacion") val observacion: String? = null
)
