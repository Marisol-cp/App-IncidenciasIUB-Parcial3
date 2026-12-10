package co.edu.iub.incidencias.data.mapper.response

import co.edu.iub.incidencias.data.remote.response.*
import co.edu.iub.incidencias.domain.model.*

fun IncidenciaResponse.toDomain(): Incidencia = Incidencia(
    publicId = publicId,
    folio = folio,
    titulo = titulo,
    descripcion = descripcion,
    reportadoPorNombre = reportadoPorNombre,
    reportadoPorCorreo = reportadoPorCorreo,
    ubicacionNombre = ubicacionNombre,
    ubicacionCodigo = ubicacionCodigo,
    edificioNombre = edificioNombre,
    categoriaNombre = categoriaNombre,
    prioridadNombre = prioridadNombre,
    prioridadNivel = prioridadNivel,
    estadoCodigo = estadoIncidenciaCodigo,
    estadoNombre = estadoIncidenciaNombre,
    esFinal = esFinal,
    estado = estado,
    piso = piso,
    tipo = tipo,
    creado = creado,
    actualizado = actualizado,
    resueltaEn = resueltaEn
)

fun IncidenciaSummaryResponse.toDomain(): Incidencia = Incidencia(
    publicId = publicId,
    folio = folio,
    titulo = titulo,
    descripcion = "",
    reportadoPorNombre = reportadoPorNombre,
    reportadoPorCorreo = reportadoPorCorreo,
    ubicacionNombre = ubicacionNombre,
    ubicacionCodigo = ubicacionCodigo,
    edificioNombre = edificioNombre,
    categoriaNombre = categoriaNombre,
    prioridadNombre = prioridadNombre,
    prioridadNivel = prioridadNivel,
    estadoCodigo = estadoIncidenciaCodigo,
    estadoNombre = estadoIncidenciaNombre,
    esFinal = esFinal,
    estado = estado,
    piso = "",
    tipo = "",
    creado = creado,
    actualizado = "",
    resueltaEn = null
)

fun CategoriaOpcionResponse.toDomain() = CategoriaOpcion(publicId, codigo, nombre, descripcion)
fun PrioridadOpcionResponse.toDomain() = PrioridadOpcion(publicId, codigo, nombre, nivel)
fun EstadoInicialOpcionResponse.toDomain() = EstadoOpcion(publicId, codigo, nombre)
fun IncidenciaOpcionesResponse.toDomain() = IncidenciaOpciones(
    categorias = categorias.map { it.toDomain() },
    prioridades = prioridades.map { it.toDomain() },
    estadoInicial = estadoInicial.toDomain()
)
