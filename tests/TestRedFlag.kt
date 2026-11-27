import us.spotco.malwarescanner.*

fun main() {
    var failures = 0
    fun check(name: String, ok: Boolean) { println((if (ok) "OK    " else "ECHEC ") + name); if (!ok) failures++ }
    val list = RedFlagList.parse(sequenceOf("# commentaire", "", "ameli-remboursement.fr", " Suivi-Colis.RE ", "<html>", "fr"))
    check("seuls les domaines sont lus", list.size == 2)
    check("domaine listé", list.contains("ameli-remboursement.fr"))
    check("sous-domaine", list.contains("www.suivi-colis.re"))
    check("nom proche non listé", !list.contains("monameli-remboursement.fr"))
    check("domaine officiel", !list.contains("ameli.fr"))
    val text = "Bonjour https://exemple-inconnu.fr/a"
    val flagged = ScamAnalyzer.analyze(text, isRecentSuspect = { it == "exemple-inconnu.fr" })
    check("signalement au moins suspect", flagged.level != ScamAnalyzer.Level.AUCUN_SIGNAL)
    check("sans liste, aucun signal", ScamAnalyzer.analyze(text).level == ScamAnalyzer.Level.AUCUN_SIGNAL)
    println("échecs : $failures")
}
