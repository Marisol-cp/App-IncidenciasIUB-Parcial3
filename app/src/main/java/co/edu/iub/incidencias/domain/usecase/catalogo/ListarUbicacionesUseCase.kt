package co.edu.iub.incidencias.domain.usecase.catalogo
import co.edu.iub.incidencias.domain.model.Ubicacion
import co.edu.iub.incidencias.domain.repository.CatalogoRepository
import javax.inject.Inject
class ListarUbicacionesUseCase @Inject constructor(private val repo: CatalogoRepository) {
    suspend operator fun invoke(): List<Ubicacion> = repo.ubicaciones()
}