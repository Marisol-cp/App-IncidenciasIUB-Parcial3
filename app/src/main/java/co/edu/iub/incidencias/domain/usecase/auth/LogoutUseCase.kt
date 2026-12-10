package co.edu.iub.incidencias.domain.usecase.auth
import co.edu.iub.incidencias.domain.repository.AuthRepository
import javax.inject.Inject
class LogoutUseCase @Inject constructor(private val repo: AuthRepository) {
    suspend operator fun invoke() = repo.logout()
}