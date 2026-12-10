package co.edu.iub.incidencias.data.repository

import co.edu.iub.incidencias.data.mapper.request.toRequest
import co.edu.iub.incidencias.data.mapper.response.toDomain
import co.edu.iub.incidencias.data.remote.IncidenciaApi
import co.edu.iub.incidencias.data.remote.request.AsignacionCreateRequest
import co.edu.iub.incidencias.data.remote.request.CambioEstadoRequest
import co.edu.iub.incidencias.domain.model.*
import co.edu.iub.incidencias.domain.repository.IncidenciaRepository
import javax.inject.Inject

class IncidenciaRepositoryImpl @Inject constructor(
    private val api: IncidenciaApi
) : IncidenciaRepository {
    override suspend fun opciones(): IncidenciaOpciones = api.opciones().toDomain()
    override suspend fun crear(input: IncidenciaInput): Incidencia = api.crear(input.toRequest()).toDomain()
    override suspend fun listar(page: Int, pageSize: Int): List<Incidencia> = api.listar(page, pageSize).items.map { it.toDomain() }
    override suspend fun obtener(publicId: String): Incidencia = api.obtener(publicId).toDomain()

    override suspend fun areas(): List<AreaResponsable> = api.areas().map { it.toDomain() }
    override suspend fun disponibles(page: Int, pageSize: Int): List<IncidenciaGestion> = api.disponibles(page, pageSize).items.map { it.toDomain() }
    override suspend fun asignadas(page: Int, pageSize: Int): List<IncidenciaGestion> = api.asignadas(page, pageSize).items.map { it.toDomain() }
    override suspend fun asignaciones(page: Int, pageSize: Int): List<Asignacion> = api.asignaciones(page, pageSize).items.map { it.toDomain() }
    override suspend fun asignar(publicId: String, responsablePublicId: String, areaPublicId: String?, observacion: String?): Asignacion =
        api.asignar(publicId, AsignacionCreateRequest(responsablePublicId, areaPublicId, observacion?.ifBlank { null })).toDomain()
    override suspend fun tomar(publicId: String): Asignacion = api.tomar(publicId).toDomain()
    override suspend fun cambiarEstado(publicId: String, estadoIncidenciaPublicId: String, observacion: String?): EstadoActual =
        api.cambiarEstado(publicId, CambioEstadoRequest(estadoIncidenciaPublicId, observacion?.ifBlank { null })).toDomain()
    override suspend fun estadoActual(publicId: String): EstadoActual = api.estadoActual(publicId).toDomain()
    override suspend fun asignacionesDeIncidencia(publicId: String, page: Int, pageSize: Int): List<Asignacion> =
        api.asignacionesDeIncidencia(publicId, page, pageSize).items.map { it.toDomain() }
    override suspend fun historial(publicId: String, page: Int, pageSize: Int): List<HistorialEstado> =
        api.historial(publicId, page, pageSize).items.map { it.toDomain() }
}
