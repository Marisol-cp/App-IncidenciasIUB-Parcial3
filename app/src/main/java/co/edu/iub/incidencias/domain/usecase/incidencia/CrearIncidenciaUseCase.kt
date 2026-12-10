package co.edu.iub.incidencias.domain.usecase.incidencia
import co.edu.iub.incidencias.domain.model.Incidencia
import co.edu.iub.incidencias.domain.model.IncidenciaInput
import co.edu.iub.incidencias.domain.repository.IncidenciaRepository
import javax.inject.Inject
class CrearIncidenciaUseCase @Inject constructor(private val repo: IncidenciaRepository) {
    suspend operator fun invoke(input: IncidenciaInput): Incidencia = repo.crear(input)
}