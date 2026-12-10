package co.edu.iub.incidencias.domain.repository

import co.edu.iub.incidencias.domain.model.QrContext

interface QrRepository {
    suspend fun contexto(publicId: String): QrContext
}
