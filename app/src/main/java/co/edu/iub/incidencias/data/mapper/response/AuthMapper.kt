package co.edu.iub.incidencias.data.mapper.response

import co.edu.iub.incidencias.data.remote.response.RoleSummaryResponse
import co.edu.iub.incidencias.data.remote.response.TokenResponse
import co.edu.iub.incidencias.data.remote.response.UserResponse
import co.edu.iub.incidencias.domain.model.AuthSession
import co.edu.iub.incidencias.domain.model.Role
import co.edu.iub.incidencias.domain.model.User

fun TokenResponse.toDomain(): AuthSession = AuthSession(
    accessToken = accessToken,
    tokenType = tokenType,
    expiresIn = expiresIn
)

fun RoleSummaryResponse.toDomain(): Role = Role(
    publicId = publicId,
    codigo = codigo,
    nombre = nombre
)

fun UserResponse.toDomain(): User = User(
    publicId = publicId,
    correo = correo,
    nombre = nombre,
    apellido = apellido,
    roles = roles.map { it.toDomain() }.ifEmpty { listOfNotNull(rol?.toDomain()) },
    estado = estado
)
