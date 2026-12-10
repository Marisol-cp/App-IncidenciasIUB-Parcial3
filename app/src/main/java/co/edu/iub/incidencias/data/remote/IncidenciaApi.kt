package co.edu.iub.incidencias.data.remote

import co.edu.iub.incidencias.data.remote.request.AsignacionCreateRequest
import co.edu.iub.incidencias.data.remote.request.CambioEstadoRequest
import co.edu.iub.incidencias.data.remote.request.IncidenciaCreateRequest
import co.edu.iub.incidencias.data.remote.response.AreaResponsableResponse
import co.edu.iub.incidencias.data.remote.response.AsignacionListResponse
import co.edu.iub.incidencias.data.remote.response.AsignacionResponse
import co.edu.iub.incidencias.data.remote.response.EstadoActualResponse
import co.edu.iub.incidencias.data.remote.response.HistorialListResponse
import co.edu.iub.incidencias.data.remote.response.IncidenciaGestionListResponse
import co.edu.iub.incidencias.data.remote.response.IncidenciaListResponse
import co.edu.iub.incidencias.data.remote.response.IncidenciaOpcionesResponse
import co.edu.iub.incidencias.data.remote.response.IncidenciaResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface IncidenciaApi {
    @GET("incidencias/opciones")
    suspend fun opciones(): IncidenciaOpcionesResponse

    @POST("incidencias")
    suspend fun crear(@Body request: IncidenciaCreateRequest): IncidenciaResponse

    @GET("incidencias")
    suspend fun listar(
        @Query("page") page: Int = 1,
        @Query("page_size") pageSize: Int = 20
    ): IncidenciaListResponse

    @GET("incidencias/{public_id}")
    suspend fun obtener(@Path("public_id") publicId: String): IncidenciaResponse

    @GET("incidencias/areas")
    suspend fun areas(): List<AreaResponsableResponse>

    @GET("incidencias/disponibles")
    suspend fun disponibles(@Query("page") page: Int = 1, @Query("page_size") pageSize: Int = 20): IncidenciaGestionListResponse

    @GET("incidencias/asignadas")
    suspend fun asignadas(@Query("page") page: Int = 1, @Query("page_size") pageSize: Int = 20): IncidenciaGestionListResponse

    @GET("incidencias/asignaciones")
    suspend fun asignaciones(@Query("page") page: Int = 1, @Query("page_size") pageSize: Int = 20): AsignacionListResponse

    @POST("incidencias/{public_id}/asignaciones")
    suspend fun asignar(@Path("public_id") publicId: String, @Body body: AsignacionCreateRequest): AsignacionResponse

    @POST("incidencias/{public_id}/tomar")
    suspend fun tomar(@Path("public_id") publicId: String): AsignacionResponse

    @PATCH("incidencias/{public_id}/estado")
    suspend fun cambiarEstado(@Path("public_id") publicId: String, @Body body: CambioEstadoRequest): EstadoActualResponse

    @GET("incidencias/{public_id}/estado")
    suspend fun estadoActual(@Path("public_id") publicId: String): EstadoActualResponse

    @GET("incidencias/{public_id}/asignaciones")
    suspend fun asignacionesDeIncidencia(@Path("public_id") publicId: String, @Query("page") page: Int = 1, @Query("page_size") pageSize: Int = 20): AsignacionListResponse

    @GET("incidencias/{public_id}/historial")
    suspend fun historial(@Path("public_id") publicId: String, @Query("page") page: Int = 1, @Query("page_size") pageSize: Int = 20): HistorialListResponse
}
