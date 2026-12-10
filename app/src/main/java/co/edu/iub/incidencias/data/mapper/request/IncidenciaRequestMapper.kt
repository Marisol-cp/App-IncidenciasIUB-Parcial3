package co.edu.iub.incidencias.data.mapper.request

import co.edu.iub.incidencias.data.remote.request.IncidenciaCreateRequest
import co.edu.iub.incidencias.domain.model.IncidenciaInput

fun IncidenciaInput.toRequest(): IncidenciaCreateRequest = IncidenciaCreateRequest(
    solicitudId = solicitudId,
    qrPublicId = qrPublicId,
    categoriaPublicId = categoriaPublicId,
    prioridadPublicId = prioridadPublicId,
    titulo = titulo,
    descripcion = descripcion
)
