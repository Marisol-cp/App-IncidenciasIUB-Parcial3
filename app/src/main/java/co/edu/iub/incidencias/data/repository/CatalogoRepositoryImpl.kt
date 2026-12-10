package co.edu.iub.incidencias.data.repository

import co.edu.iub.incidencias.data.mapper.response.toDomain
import co.edu.iub.incidencias.data.remote.CatalogoApi
import co.edu.iub.incidencias.data.remote.request.*
import co.edu.iub.incidencias.domain.model.*
import co.edu.iub.incidencias.domain.repository.CatalogoRepository
import javax.inject.Inject

class CatalogoRepositoryImpl @Inject constructor(
    private val api: CatalogoApi
) : CatalogoRepository {
    override suspend fun edificios(): List<Edificio> = api.edificios().items.map { it.toDomain() }
    override suspend fun crearEdificio(codigo: String, nombre: String): Edificio = api.crearEdificio(EdificioRequest(codigo, nombre)).toDomain()
    override suspend fun actualizarEdificio(id: String, codigo: String?, nombre: String?, estado: Boolean?): Edificio = api.actualizarEdificio(id, EdificioUpdateRequest(codigo, nombre, estado)).toDomain()
    override suspend fun eliminarEdificio(id: String): Edificio = api.eliminarEdificio(id).toDomain()

    override suspend fun ubicaciones(): List<Ubicacion> = api.ubicaciones().items.map { it.toDomain() }
    override suspend fun crearUbicacion(edificioPublicId: String, codigo: String, nombre: String, piso: String, tipo: String): Ubicacion = api.crearUbicacion(UbicacionRequest(edificioPublicId, codigo, nombre, piso, tipo)).toDomain()
    override suspend fun actualizarUbicacion(id: String, edificioPublicId: String?, codigo: String?, nombre: String?, piso: String?, tipo: String?, estado: Boolean?): Ubicacion = api.actualizarUbicacion(id, UbicacionUpdateRequest(edificioPublicId, codigo, nombre, piso, tipo, estado)).toDomain()
    override suspend fun eliminarUbicacion(id: String): Ubicacion = api.eliminarUbicacion(id).toDomain()

    override suspend fun categorias(): List<Categoria> = api.categorias().items.map { it.toDomain() }
    override suspend fun crearCategoria(codigo: String, nombre: String, descripcion: String?): Categoria = api.crearCategoria(CategoriaRequest(codigo, nombre, descripcion)).toDomain()
    override suspend fun actualizarCategoria(id: String, codigo: String?, nombre: String?, descripcion: String?, estado: Boolean?): Categoria = api.actualizarCategoria(id, CategoriaUpdateRequest(codigo, nombre, descripcion, estado)).toDomain()
    override suspend fun eliminarCategoria(id: String): Categoria = api.eliminarCategoria(id).toDomain()

    override suspend fun prioridades(): List<Prioridad> = api.prioridades().items.map { it.toDomain() }
    override suspend fun crearPrioridad(codigo: String, nombre: String, nivel: Int): Prioridad = api.crearPrioridad(PrioridadRequest(codigo, nombre, nivel)).toDomain()
    override suspend fun actualizarPrioridad(id: String, codigo: String?, nombre: String?, nivel: Int?, estado: Boolean?): Prioridad = api.actualizarPrioridad(id, PrioridadUpdateRequest(codigo, nombre, nivel, estado)).toDomain()
    override suspend fun eliminarPrioridad(id: String): Prioridad = api.eliminarPrioridad(id).toDomain()

    override suspend fun estados(): List<EstadoIncidencia> = api.estados().items.map { it.toDomain() }
    override suspend fun crearEstado(codigo: String, nombre: String, orden: Int, esFinal: Boolean): EstadoIncidencia = api.crearEstado(EstadoRequest(codigo, nombre, orden, esFinal)).toDomain()
    override suspend fun actualizarEstado(id: String, codigo: String?, nombre: String?, orden: Int?, esFinal: Boolean?, estado: Boolean?): EstadoIncidencia = api.actualizarEstado(id, EstadoUpdateRequest(codigo, nombre, orden, esFinal, estado)).toDomain()
    override suspend fun eliminarEstado(id: String): EstadoIncidencia = api.eliminarEstado(id).toDomain()

    override suspend fun qrs(): List<QrUbicacion> = api.qrs().items.map { it.toDomain() }
    override suspend fun crearQr(ubicacionPublicId: String, etiqueta: String, venceEn: String?): QrUbicacion = api.crearQr(QrUbicacionRequest(ubicacionPublicId, etiqueta, venceEn)).toDomain()
    override suspend fun actualizarQr(id: String, ubicacionPublicId: String?, etiqueta: String?, venceEn: String?, estado: Boolean?): QrUbicacion = api.actualizarQr(id, QrUbicacionUpdateRequest(ubicacionPublicId, etiqueta, venceEn, estado)).toDomain()
    override suspend fun eliminarQr(id: String): QrUbicacion = api.eliminarQr(id).toDomain()

    override suspend fun roles(): List<Rol> = api.roles().items.map { it.toDomain() }
    override suspend fun crearRol(codigo: String, nombre: String): Rol = api.crearRol(RolRequest(codigo, nombre)).toDomain()
    override suspend fun actualizarRol(id: String, codigo: String?, nombre: String?, estado: Boolean?): Rol = api.actualizarRol(id, RolUpdateRequest(codigo, nombre, estado)).toDomain()
    override suspend fun eliminarRol(id: String): Rol = api.eliminarRol(id).toDomain()
}
