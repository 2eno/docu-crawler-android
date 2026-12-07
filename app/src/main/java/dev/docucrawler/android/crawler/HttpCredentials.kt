package dev.docucrawler.android.crawler

import okhttp3.Credentials
import java.nio.charset.StandardCharsets

/**
 * Zugangsdaten für HTTP-Authentifizierung (Basic Auth, z. B. `.htaccess`-geschützte Bereiche).
 * Werden nur an [host] gesendet – nie an fremde Domains.
 */
data class HttpCredentials(
    val host: String,
    val realm: String?,
    val username: String,
    val password: String,
    /** Herkunft (Schema/Port) der Anmeldung; `null` = unbekannt, dann wird nur der Host geprüft. */
    val scheme: String? = null,
    val port: Int? = null,
) {
    /** Wert für den `Authorization`-Header (UTF-8, wie aktuelle Browser). */
    fun basicHeader(): String = Credentials.basic(username, password, StandardCharsets.UTF_8)

    /**
     * Gleicher Host (`www.` wird ignoriert) und – sofern bekannt – gleiches Schema und gleicher Port.
     * [requestPort] ist der effektive Port (Standardport des Schemas eingesetzt).
     */
    fun appliesTo(requestScheme: String, requestHost: String, requestPort: Int): Boolean {
        if (requestHost.lowercase().removePrefix("www.") != host.lowercase().removePrefix("www.")) return false
        if (scheme != null && !scheme.equals(requestScheme, ignoreCase = true)) return false
        if (port != null && port != requestPort) return false
        return true
    }

    override fun toString() = "HttpCredentials(host=$host, realm=$realm, username=$username, password=***)"
}
