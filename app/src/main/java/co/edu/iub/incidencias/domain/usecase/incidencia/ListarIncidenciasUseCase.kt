package co.edu.iub.incidencias.domain.usecase.incidencia
import co.edu.iub.incidencias.domain.model.Incidencia
import co.edu.iub.incidencias.domain.repository.IncidenciaRepository
import javax.inject.Inject
class ListarIncidenciasUseCase @Inject constructor(private val repo: IncidenciaRepository) {
    suspend operator fun invoke(): List<Incidencia> = repo.listar()
}