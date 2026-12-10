package co.edu.iub.incidencias.data.remote

import co.edu.iub.incidencias.data.remote.response.QrScanContextResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface QrApi {
    @GET("qr/{public_id}/contexto")
    suspend fun contexto(@Path("public_id") publicId: String): QrScanContextResponse
}
