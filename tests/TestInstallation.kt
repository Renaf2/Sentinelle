import us.spotco.malwarescanner.InstallRules
import us.spotco.malwarescanner.InstallRules.Declared

fun main() {
    var failures = 0
    fun check(name: String, ok: Boolean) { println((if (ok) "OK    " else "ECHEC ") + name); if (!ok) failures++ }
    check("boutique reconnue : silence", InstallRules.reasons(Declared(false, true, true, true, true, true)).isEmpty())
    check("hors boutique sans pouvoir : silence", InstallRules.reasons(Declared(true)).isEmpty())
    check("superposition seule : silence", InstallRules.reasons(Declared(true, overlay = true)).isEmpty())
    check("accessibilité", InstallRules.reasons(Declared(true, accessibilityService = true)).size == 2)
    check("SMS et superposition", InstallRules.reasons(Declared(true, sms = true, overlay = true)).size == 3)
    check("notifications", InstallRules.reasons(Declared(true, notificationListener = true)).size == 2)
    check("administration", InstallRules.reasons(Declared(true, deviceAdmin = true)).size == 2)
    println("échecs : $failures")
}
