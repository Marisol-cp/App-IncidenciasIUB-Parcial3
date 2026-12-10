package co.edu.iub.incidencias.core.util

import org.json.JSONObject
import retrofit2.HttpException

fun Throwable.userMessage(default: String): String {
    if (this is HttpException) {
        val body = try { response()?.errorBody()?.string() } catch (_: Exception) { null }
        if (!body.isNullOrBlank()) {
            try {
                val json = JSONObject(body)
                val detail = json.opt("detail")
                when (detail) {
                    is String -> if (detail.isNotBlank()) return detail
                    is org.json.JSONArray -> {
                        val msgs = (0 until detail.length()).mapNotNull { i ->
                            val item = detail.opt(i)
                            when (item) {
                                is JSONObject -> item.optString("msg").takeIf { it.isNotBlank() }
                                is String -> item
                                else -> null
                            }
                        }
                        if (msgs.isNotEmpty()) return msgs.joinToString(". ")
                    }
                }
                val message = json.optString("message")
                if (message.isNotBlank()) return message
            } catch (_: Exception) {
                // ignore parse errors
            }
        }
        return when (code()) {
            401 -> "Sesión inválida o credenciales incorrectas."
            403 -> "No tienes permisos para esta acción."
            404 -> "No se encontró la información solicitada."
            409 -> "Ya existe un registro con esos datos."
            422 -> "Datos inválidos. Revisa el formulario."
            else -> default
        }
    }
    return message?.takeIf { it.isNotBlank() } ?: default
}
