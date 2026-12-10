package co.edu.iub.incidencias.domain.model

data class Role(
    val publicId: String,
    val codigo: String,
    val nombre: String
)

data class User(
    val publicId: String,
    val correo: String,
    val nombre: String,
    val apellido: String,
    val roles: List<Role>,
    val estado: Boolean
) {
    val nombreCompleto: String get() = "$nombre $apellido".trim()
    val rolPrincipal: String get() = roles.firstOrNull()?.nombre ?: "Sin rol"
    val codigosRol: Set<String> get() = roles.map { it.codigo.uppercase() }.toSet()
    fun hasRole(vararg codigos: String): Boolean = codigos.any { it.uppercase() in codigosRol }
}
