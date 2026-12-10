package co.edu.iub.incidencias.data.remote

import co.edu.iub.incidencias.data.remote.request.UserCreateRequest
import co.edu.iub.incidencias.data.remote.request.UserUpdateRequest
import co.edu.iub.incidencias.data.remote.response.UserListResponse
import co.edu.iub.incidencias.data.remote.response.UserResponse
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface UsuarioApi {
    @GET("users")
    suspend fun listar(@Query("page") page: Int = 1, @Query("page_size") pageSize: Int = 20): UserListResponse

    @GET("users/{public_id}")
    suspend fun obtener(@Path("public_id") publicId: String): UserResponse

    @POST("users")
    suspend fun crear(@Body body: UserCreateRequest): UserResponse

    @PATCH("users/{public_id}")
    suspend fun actualizar(@Path("public_id") publicId: String, @Body body: UserUpdateRequest): UserResponse

    @DELETE("users/{public_id}")
    suspend fun desactivar(@Path("public_id") publicId: String): UserResponse
}
