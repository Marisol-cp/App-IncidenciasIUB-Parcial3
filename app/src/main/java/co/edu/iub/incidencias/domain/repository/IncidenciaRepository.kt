package co.edu.iub.incidencias.domain.repository

import co.edu.iub.incidencias.domain.model.*

interface IncidenciaRepository {
    suspend fun opciones(): IncidenciaOpciones
    suspend fun crear(input: IncidenciaInput): Incidencia
    suspend fun listar(page: Int = 1, pageSize: Int = 20): List<Incidencia>
    suspend fun obtener(publicId: String): Incidencia

    suspend fun areas(): List<AreaResponsable>
    suspend fun disponibles(page: Int = 1, pageSize: Int = 20): List<IncidenciaGestion>
    suspend fun asignadas(page: Int = 1, pageSize: Int = 20): List<IncidenciaGestion>
    suspend fun asignaciones(page: Int = 1, pageSize: Int = 20): List<Asignacion>
    suspend fun asignar(publicId: String, responsablePublicId: String, areaPublicId: String?, observacion: String?): Asignacion
    suspend fun tomar(publicId: String): Asignacion
    suspend fun cambiarEstado(publicId: String, estadoIncidenciaPublicId: String, observacion: String?): EstadoActual
    suspend fun estadoActual(publicId: String): EstadoActual
    suspend fun asignacionesDeIncidencia(publicId: String, page: Int = 1, pageSize: Int = 20): List<Asignacion>
    suspend fun historial(publicId: String, page: Int = 1, pageSize: Int = 20): List<HistorialEstado>
}
