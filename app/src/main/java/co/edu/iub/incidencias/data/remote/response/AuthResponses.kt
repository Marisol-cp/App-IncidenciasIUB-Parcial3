package co.edu.iub.incidencias.data.remote.response

import com.google.gson.annotations.SerializedName

data class TokenResponse(
    @SerializedName("access_token") val accessToken: String,
    @SerializedName("token_type") val tokenType: String,
    @SerializedName("expires_in") val expiresIn: Int
)

data class RoleSummaryResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("codigo") val codigo: String = "",
    @SerializedName("nombre") val nombre: String = ""
)

data class UserResponse(
    @SerializedName("public_id") val publicId: String = "",
    @SerializedName("correo") val correo: String = "",
    @SerializedName("nombre") val nombre: String = "",
    @SerializedName("apellido") val apellido: String = "",
    @SerializedName("rol") val rol: RoleSummaryResponse? = null,
    @SerializedName("roles") val roles: List<RoleSummaryResponse> = emptyList(),
    @SerializedName("estado") val estado: Boolean = true,
    @SerializedName("creado") val creado: String = "",
    @SerializedName("actualizado") val actualizado: String = ""
)

data class UserListResponse(
    @SerializedName("items") val items: List<UserResponse> = emptyList(),
    @SerializedName("total") val total: Int = 0,
    @SerializedName("page") val page: Int = 1,
    @SerializedName("page_size") val pageSize: Int = 20
)
