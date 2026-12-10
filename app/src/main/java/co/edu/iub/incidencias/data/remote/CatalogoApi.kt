package co.edu.iub.incidencias.data.remote

import co.edu.iub.incidencias.data.remote.request.*
import co.edu.iub.incidencias.data.remote.response.*
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface CatalogoApi {
    @GET("edificios")
    suspend fun edificios(@Query("page") page: Int = 1, @Query("page_size") pageSize: Int = 50): EdificioListResponse
    @POST("edificios")
    suspend fun crearEdificio(@Body body: EdificioRequest): EdificioResponse
    @PATCH("edificios/{public_id}")
    suspend fun actualizarEdificio(@Path("public_id") id: String, @Body body: EdificioUpdateRequest): EdificioResponse
    @DELETE("edificios/{public_id}")
    suspend fun eliminarEdificio(@Path("public_id") id: String): EdificioResponse

    @GET("ubicaciones")
    suspend fun ubicaciones(@Query("page") page: Int = 1, @Query("page_size") pageSize: Int = 50): UbicacionListResponse
    @POST("ubicaciones")
    suspend fun crearUbicacion(@Body body: UbicacionRequest): UbicacionResponse
    @PATCH("ubicaciones/{public_id}")
    suspend fun actualizarUbicacion(@Path("public_id") id: String, @Body body: UbicacionUpdateRequest): UbicacionResponse
    @DELETE("ubicaciones/{public_id}")
    suspend fun eliminarUbicacion(@Path("public_id") id: String): UbicacionResponse

    @GET("categorias-incidencia")
    suspend fun categorias(@Query("page") page: Int = 1, @Query("page_size") pageSize: Int = 50): CategoriaIncidenciaListResponse
    @POST("categorias-incidencia")
    suspend fun crearCategoria(@Body body: CategoriaRequest): CategoriaIncidenciaResponse
    @PATCH("categorias-incidencia/{public_id}")
    suspend fun actualizarCategoria(@Path("public_id") id: String, @Body body: CategoriaUpdateRequest): CategoriaIncidenciaResponse
    @DELETE("categorias-incidencia/{public_id}")
    suspend fun eliminarCategoria(@Path("public_id") id: String): CategoriaIncidenciaResponse

    @GET("prioridades")
    suspend fun prioridades(@Query("page") page: Int = 1, @Query("page_size") pageSize: Int = 50): PrioridadListResponse
    @POST("prioridades")
    suspend fun crearPrioridad(@Body body: PrioridadRequest): PrioridadResponse
    @PATCH("prioridades/{public_id}")
    suspend fun actualizarPrioridad(@Path("public_id") id: String, @Body body: PrioridadUpdateRequest): PrioridadResponse
    @DELETE("prioridades/{public_id}")
    suspend fun eliminarPrioridad(@Path("public_id") id: String): PrioridadResponse

    @GET("estados-incidencia")
    suspend fun estados(@Query("page") page: Int = 1, @Query("page_size") pageSize: Int = 50): EstadoIncidenciaListResponse
    @POST("estados-incidencia")
    suspend fun crearEstado(@Body body: EstadoRequest): EstadoIncidenciaResponse
    @PATCH("estados-incidencia/{public_id}")
    suspend fun actualizarEstado(@Path("public_id") id: String, @Body body: EstadoUpdateRequest): EstadoIncidenciaResponse
    @DELETE("estados-incidencia/{public_id}")
    suspend fun eliminarEstado(@Path("public_id") id: String): EstadoIncidenciaResponse

    @GET("qr-ubicacion")
    suspend fun qrs(@Query("page") page: Int = 1, @Query("page_size") pageSize: Int = 50): QrUbicacionListResponse
    @POST("qr-ubicacion")
    suspend fun crearQr(@Body body: QrUbicacionRequest): QrUbicacionResponse
    @PATCH("qr-ubicacion/{public_id}")
    suspend fun actualizarQr(@Path("public_id") id: String, @Body body: QrUbicacionUpdateRequest): QrUbicacionResponse
    @DELETE("qr-ubicacion/{public_id}")
    suspend fun eliminarQr(@Path("public_id") id: String): QrUbicacionResponse

    @GET("roles")
    suspend fun roles(@Query("page") page: Int = 1, @Query("page_size") pageSize: Int = 50): RolListResponse
    @POST("roles")
    suspend fun crearRol(@Body body: RolRequest): RolResponse
    @PATCH("roles/{public_id}")
    suspend fun actualizarRol(@Path("public_id") id: String, @Body body: RolUpdateRequest): RolResponse
    @DELETE("roles/{public_id}")
    suspend fun eliminarRol(@Path("public_id") id: String): RolResponse
}
