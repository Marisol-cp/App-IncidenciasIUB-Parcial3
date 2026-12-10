package co.edu.iub.incidencias.data.remote

import co.edu.iub.incidencias.data.remote.response.TokenResponse
import co.edu.iub.incidencias.data.remote.response.UserResponse
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST

interface AuthApi {
    @FormUrlEncoded
    @POST("auth/login")
    suspend fun login(
        @Field("username") username: String,
        @Field("password") password: String
    ): TokenResponse

    @GET("auth/me")
    suspend fun me(): UserResponse
}
