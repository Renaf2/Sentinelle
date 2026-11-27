import us.spotco.malwarescanner.*

fun main() {
    var failures = 0
    fun check(url: String, blocked: Boolean) {
        val report = ScamAnalyzer.analyzeLink(url, isRecentSuspect = { it == "01labanquepostale.fr" })
        val ok = (report.level != ScamAnalyzer.Level.AUCUN_SIGNAL) == blocked
        println((if (ok) "OK    " else "ECHEC ") + (if (blocked) "bloqué " else "passe  ") + url + if (ok) "" else " ${report.reasons}")
        if (!ok) failures++
    }
    listOf(
        "https://www.google.com/search?q=compte+bloque+urgent+carte+bancaire+code",
        "https://www.service-public.fr/particuliers/amende-impayee-majoration",
        "https://www.google.com/url?q=http://paypa1.com", "http://192.168.1.1/", "http://neverssl.com",
        "https://www.amazon.com/", "https://www.amazon.de/", "https://www.google.de/", "https://www.google.co.uk/",
        "https://paypal.me/quelquun", "https://support.apple.com/fr-fr", "https://www.youtube.com/watch?v=abc",
        "https://github.com/microsoft/vscode", "https://www.leboncoin.fr/", "https://www.credit-agricole.fr/",
        "https://www.labanquepostale.fr/", "https://www.impots.gouv.fr/", "https://www.laposte.net/",
        "https://fr.wikipedia.org/wiki/Amende", "https://www.paypal.com/fr/home"
    ).forEach { check(it, false) }
    listOf(
        "http://01labanquepostale.fr/login", "https://paypa1.com/", "http://45.12.3.4/colis",
        "http://suivi-colis.net/app.apk", "https://ameli-remboursement.info/", "https://antai.gouv-amende.com/",
        "https://www.paypal.com@pirate.example/"
    ).forEach { check(it, true) }
    println("échecs : $failures")
}
