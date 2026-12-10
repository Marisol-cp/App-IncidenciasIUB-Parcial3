package co.edu.iub.incidencias.domain.usecase.catalogo
import co.edu.iub.incidencias.domain.model.Edificio
import co.edu.iub.incidencias.domain.repository.CatalogoRepository
import javax.inject.Inject
class ListarEdificiosUseCase @Inject constructor(private val repo: CatalogoRepository) {
    suspend operator fun invoke(): List<Edificio> = repo.edificios()
}