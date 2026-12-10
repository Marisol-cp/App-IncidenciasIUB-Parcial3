package co.edu.iub.incidencias.data.remote.request

import com.google.gson.annotations.SerializedName

data class IncidenciaCreateRequest(
    @SerializedName("solicitud_id") val solicitudId: String,
    @SerializedName("qr_public_id") val qrPublicId: String,
    @SerializedName("categoria_public_id") val categoriaPublicId: String,
    @SerializedName("prioridad_public_id") val prioridadPublicId: String,
    @SerializedName("titulo") val titulo: String,
    @SerializedName("descripcion") val descripcion: String
)
