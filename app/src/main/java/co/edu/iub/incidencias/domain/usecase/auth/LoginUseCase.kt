package co.edu.iub.incidencias.domain.usecase.auth
import co.edu.iub.incidencias.domain.model.AuthSession
import co.edu.iub.incidencias.domain.repository.AuthRepository
import javax.inject.Inject
class LoginUseCase @Inject constructor(private val repo: AuthRepository) {
    suspend operator fun invoke(correo: String, password: String): AuthSession = repo.login(correo, password)
}