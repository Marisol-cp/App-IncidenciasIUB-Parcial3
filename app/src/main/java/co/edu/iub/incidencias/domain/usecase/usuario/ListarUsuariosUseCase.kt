package co.edu.iub.incidencias.domain.usecase.usuario
import co.edu.iub.incidencias.domain.model.User
import co.edu.iub.incidencias.domain.repository.UsuarioRepository
import javax.inject.Inject
class ListarUsuariosUseCase @Inject constructor(private val repo: UsuarioRepository) {
    suspend operator fun invoke(): List<User> = repo.listar()
}