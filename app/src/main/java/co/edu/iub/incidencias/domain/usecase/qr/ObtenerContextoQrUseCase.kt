package co.edu.iub.incidencias.domain.usecase.qr
import co.edu.iub.incidencias.domain.model.QrContext
import co.edu.iub.incidencias.domain.repository.QrRepository
import javax.inject.Inject
class ObtenerContextoQrUseCase @Inject constructor(private val repo: QrRepository) {
    suspend operator fun invoke(publicId: String): QrContext = repo.contexto(publicId)
}