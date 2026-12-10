package co.edu.iub.incidencias.domain.usecase.incidencia
import co.edu.iub.incidencias.domain.model.IncidenciaOpciones
import co.edu.iub.incidencias.domain.repository.IncidenciaRepository
import javax.inject.Inject
class ObtenerOpcionesIncidenciaUseCase @Inject constructor(private val repo: IncidenciaRepository) {
    suspend operator fun invoke(): IncidenciaOpciones = repo.opciones()
}