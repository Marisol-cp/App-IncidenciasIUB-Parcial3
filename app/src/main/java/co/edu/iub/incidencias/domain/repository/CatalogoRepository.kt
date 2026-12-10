package co.edu.iub.incidencias.domain.repository

import co.edu.iub.incidencias.domain.model.*

interface CatalogoRepository {
    suspend fun edificios(): List<Edificio>
    suspend fun crearEdificio(codigo: String, nombre: String): Edificio
    suspend fun actualizarEdificio(id: String, codigo: String?, nombre: String?, estado: Boolean?): Edificio
    suspend fun eliminarEdificio(id: String): Edificio

    suspend fun ubicaciones(): List<Ubicacion>
    suspend fun crearUbicacion(edificioPublicId: String, codigo: String, nombre: String, piso: String, tipo: String): Ubicacion
    suspend fun actualizarUbicacion(id: String, edificioPublicId: String?, codigo: String?, nombre: String?, piso: String?, tipo: String?, estado: Boolean?): Ubicacion
    suspend fun eliminarUbicacion(id: String): Ubicacion

    suspend fun categorias(): List<Categoria>
    suspend fun crearCategoria(codigo: String, nombre: String, descripcion: String?): Categoria
    suspend fun actualizarCategoria(id: String, codigo: String?, nombre: String?, descripcion: String?, estado: Boolean?): Categoria
    suspend fun eliminarCategoria(id: String): Categoria

    suspend fun prioridades(): List<Prioridad>
    suspend fun crearPrioridad(codigo: String, nombre: String, nivel: Int): Prioridad
    suspend fun actualizarPrioridad(id: String, codigo: String?, nombre: String?, nivel: Int?, estado: Boolean?): Prioridad
    suspend fun eliminarPrioridad(id: String): Prioridad

    suspend fun estados(): List<EstadoIncidencia>
    suspend fun crearEstado(codigo: String, nombre: String, orden: Int, esFinal: Boolean): EstadoIncidencia
    suspend fun actualizarEstado(id: String, codigo: String?, nombre: String?, orden: Int?, esFinal: Boolean?, estado: Boolean?): EstadoIncidencia
    suspend fun eliminarEstado(id: String): EstadoIncidencia

    suspend fun qrs(): List<QrUbicacion>
    suspend fun crearQr(ubicacionPublicId: String, etiqueta: String, venceEn: String?): QrUbicacion
    suspend fun actualizarQr(id: String, ubicacionPublicId: String?, etiqueta: String?, venceEn: String?, estado: Boolean?): QrUbicacion
    suspend fun eliminarQr(id: String): QrUbicacion

    suspend fun roles(): List<Rol>
    suspend fun crearRol(codigo: String, nombre: String): Rol
    suspend fun actualizarRol(id: String, codigo: String?, nombre: String?, estado: Boolean?): Rol
    suspend fun eliminarRol(id: String): Rol
}
