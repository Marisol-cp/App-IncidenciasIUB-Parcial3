package co.edu.iub.incidencias.navigation

object Routes {
    const val LOGIN = "login"
    const val HOME = "home"
    const val PERFIL = "perfil"
    const val QR_SCAN = "qr_scan"
    const val UBICACIONES = "ubicaciones"
    const val CREAR_INCIDENCIA = "crear_incidencia"
    const val INCIDENCIAS = "incidencias"
    const val INCIDENCIA_DETALLE = "incidencia_detalle/{publicId}"
    const val ADMIN_CATALOGOS = "admin_catalogos"
    const val USUARIOS = "usuarios"

    fun incidenciaDetalle(publicId: String) = "incidencia_detalle/$publicId"
}
