package co.edu.iub.incidencias.data.repository

import co.edu.iub.incidencias.data.mapper.response.toDomain
import co.edu.iub.incidencias.data.remote.QrApi
import co.edu.iub.incidencias.domain.model.QrContext
import co.edu.iub.incidencias.domain.repository.QrRepository
import javax.inject.Inject

class QrRepositoryImpl @Inject constructor(
    private val api: QrApi
) : QrRepository {
    override suspend fun contexto(publicId: String): QrContext = api.contexto(publicId).toDomain()
}
