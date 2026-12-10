package co.edu.iub.incidencias.data.mapper.response

import co.edu.iub.incidencias.data.remote.response.*
import co.edu.iub.incidencias.domain.model.*

fun EdificioResponse.toDomain() = Edificio(publicId, codigo, nombre, estado)
fun UbicacionResponse.toDomain() = Ubicacion(publicId, codigo, nombre, piso, tipo, edificioPublicId, edificioNombre, estado)
fun CategoriaIncidenciaResponse.toDomain() = Categoria(publicId, codigo, nombre, descripcion, estado)
fun PrioridadResponse.toDomain() = Prioridad(publicId, codigo, nombre, nivel, estado)
fun EstadoIncidenciaResponse.toDomain() = EstadoIncidencia(publicId, codigo, nombre, orden, esFinal, estado)
fun QrScanContextResponse.toDomain() = QrContext(
    qrPublicId, ubicacionPublicId, edificioPublicId, ubicacionCodigo, ubicacionNombre, edificioNombre, piso, tipo
)
fun QrUbicacionResponse.toDomain() = QrUbicacion(
    publicId = publicId,
    ubicacionPublicId = ubicacionPublicId,
    ubicacionNombre = ubicacionNombre,
    etiqueta = etiqueta,
    venceEn = venceEn,
    vigente = vigente,
    estado = estado
)

fun RolResponse.toDomain() = Rol(publicId, codigo, nombre, estado)
