package co.edu.iub.incidencias.domain.usecase.catalogo
import co.edu.iub.incidencias.domain.model.EstadoIncidencia
import co.edu.iub.incidencias.domain.repository.CatalogoRepository
import javax.inject.Inject
class ListarEstadosUseCase @Inject constructor(private val repo: CatalogoRepository) {
    suspend operator fun invoke(): List<EstadoIncidencia> = repo.estados()
}