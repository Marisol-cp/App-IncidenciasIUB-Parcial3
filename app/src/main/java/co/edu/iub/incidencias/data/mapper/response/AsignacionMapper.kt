package co.edu.iub.incidencias.data.mapper.response

import co.edu.iub.incidencias.data.remote.response.*
import co.edu.iub.incidencias.domain.model.*

fun AreaResponsableResponse.toDomain() = AreaResponsable(publicId, codigo, nombre)

fun AsignacionResumenResponse.toDomain() = AsignacionResumen(
    publicId = publicId,
    areaPublicId = areaPublicId,
    areaCodigo = areaCodigo,
    areaNombre = areaNombre,
    responsablePublicId = responsablePublicId,
    responsableNombre = responsableNombre,
    responsableCorreo = responsableCorreo,
    asignadoEn = asignadoEn,
    finalizadoEn = finalizadoEn,
    observaciones = observaciones
)

fun AsignacionResponse.toDomain() = Asignacion(
    publicId = publicId,
    areaPublicId = areaPublicId,
    areaCodigo = areaCodigo,
    areaNombre = areaNombre,
    responsablePublicId = responsablePublicId,
    responsableNombre = responsableNombre,
    responsableCorreo = responsableCorreo,
    asignadoEn = asignadoEn,
    finalizadoEn = finalizadoEn,
    observaciones = observaciones,
    incidenciaPublicId = incidenciaPublicId,
    folio = folio,
    asignadoPorPublicId = asignadoPorPublicId,
    asignadoPorNombre = asignadoPorNombre,
    estado = estado
)

fun IncidenciaGestionSummaryResponse.toDomain() = IncidenciaGestion(
    publicId = publicId,
    folio = folio,
    titulo = titulo,
    reportadoPorNombre = reportadoPorNombre,
    ubicacionNombre = ubicacionNombre,
    edificioNombre = edificioNombre,
    categoriaNombre = categoriaNombre,
    prioridadNombre = prioridadNombre,
    prioridadNivel = prioridadNivel,
    estadoCodigo = estadoIncidenciaCodigo,
    estadoNombre = estadoIncidenciaNombre,
    esFinal = esFinal,
    creado = creado,
    actualizado = actualizado,
    asignacion = asignacion?.toDomain()
)

fun EstadoActualResponse.toDomain() = EstadoActual(
    publicId = publicId,
    folio = folio,
    estadoPublicId = estadoIncidenciaPublicId,
    codigo = codigo,
    nombre = nombre,
    esFinal = esFinal,
    actualizado = actualizado,
    resueltaEn = resueltaEn,
    asignacion = asignacion?.toDomain()
)

fun HistorialItemResponse.toDomain() = HistorialEstado(
    publicId = publicId,
    cambiadoPorNombre = cambiadoPorNombre,
    estadoAnteriorNombre = estadoAnteriorNombre,
    estadoNuevoNombre = estadoNuevoNombre,
    observacion = observacion,
    creado = creado
)
