package co.edu.iub.incidencias.data.repository

import co.edu.iub.incidencias.data.mapper.response.toDomain
import co.edu.iub.incidencias.data.remote.UsuarioApi
import co.edu.iub.incidencias.data.remote.request.UserCreateRequest
import co.edu.iub.incidencias.data.remote.request.UserUpdateRequest
import co.edu.iub.incidencias.domain.model.User
import co.edu.iub.incidencias.domain.repository.UsuarioRepository
import javax.inject.Inject

class UsuarioRepositoryImpl @Inject constructor(
    private val api: UsuarioApi
) : UsuarioRepository {
    override suspend fun listar(page: Int, pageSize: Int): List<User> =
        api.listar(page, pageSize).items.map { it.toDomain() }

    override suspend fun obtener(publicId: String): User = api.obtener(publicId).toDomain()

    override suspend fun crear(correo: String, nombre: String, apellido: String, password: String, rolCodigo: String): User =
        api.crear(UserCreateRequest(correo, nombre, apellido, password, rolCodigo)).toDomain()

    override suspend fun actualizar(publicId: String, correo: String?, nombre: String?, apellido: String?, password: String?, rolCodigo: String?): User =
        api.actualizar(publicId, UserUpdateRequest(correo = correo, nombre = nombre, apellido = apellido, password = password, rolCodigo = rolCodigo)).toDomain()

    override suspend fun desactivar(publicId: String): User = api.desactivar(publicId).toDomain()
}
