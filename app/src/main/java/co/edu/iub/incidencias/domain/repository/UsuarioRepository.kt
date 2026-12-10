package co.edu.iub.incidencias.domain.repository

import co.edu.iub.incidencias.domain.model.User

interface UsuarioRepository {
    suspend fun listar(page: Int = 1, pageSize: Int = 20): List<User>
    suspend fun obtener(publicId: String): User
    suspend fun crear(correo: String, nombre: String, apellido: String, password: String, rolCodigo: String): User
    suspend fun actualizar(publicId: String, correo: String?, nombre: String?, apellido: String?, password: String?, rolCodigo: String?): User
    suspend fun desactivar(publicId: String): User
}
