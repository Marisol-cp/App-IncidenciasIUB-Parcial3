package co.edu.iub.incidencias.domain.usecase.catalogo
import co.edu.iub.incidencias.domain.model.Prioridad
import co.edu.iub.incidencias.domain.repository.CatalogoRepository
import javax.inject.Inject
class ListarPrioridadesUseCase @Inject constructor(private val repo: CatalogoRepository) {
    suspend operator fun invoke(): List<Prioridad> = repo.prioridades()
}