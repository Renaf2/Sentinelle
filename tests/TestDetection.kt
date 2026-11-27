import us.spotco.malwarescanner.*
import us.spotco.malwarescanner.ScamAnalyzer.Level.*
fun main() {
    val cases = listOf(
        DANGEREUX to "Chronopost: votre colis est en attente. Reglez les frais de livraison sur http://chronopost-suivi.info/p",
        DANGEREUX to "AMELI : votre nouvelle carte Vitale est disponible, mettez à jour vos informations sur https://ameli-renouvellement.com",
        DANGEREUX to "ANTAI dernier rappel : amende impayée, majoration sous 48h. Payez sur https://amendes-gouv.info",
        DANGEREUX to "Coucou maman, c'est mon nouveau numéro, mon téléphone est cassé. Tu peux m'envoyer le code reçu par SMS ?",
        SUSPECT to "Service fraude : pour annuler l'opération de 950€, rappelez-nous.",
        AUCUN_SIGNAL to "Salut, on se voit demain à 18h ?",
        AUCUN_SIGNAL to "Votre code de vérification est 482913. Ne communiquez jamais ce code à personne.",
        AUCUN_SIGNAL to "Suivez votre commande sur https://www.laposte.fr/outils/suivre-vos-envois",
        AUCUN_SIGNAL to "Le rapport est fini.Merci à amelie.martin@example.com"
    )
    var failures = 0
    for ((expected, text) in cases) {
        val r = ScamAnalyzer.analyze(text)
        if (r.level != expected) failures++
        println("${if (r.level == expected) "OK " else "ECHEC"} ${r.level} ${r.score} | $text")
    }
    fun check(name: String, ok: Boolean) { println("${if (ok) "OK " else "ECHEC"} $name"); if (!ok) failures++ }
    check("lien au milieu d'une phrase", ScamAnalyzer.extractLinks("va voir evil.com/x svp").map { it.host } == listOf("evil.com"))
    check("base malveillante", ScamAnalyzer.analyze("http://evil.com", isKnownMalicious = { it == "evil.com" }).level == DANGEREUX)
    check("banquier trojan", AppRiskRules.assess(AppRiskRules.Traits(accessibilityEnabled = true, smsGranted = true, unknownSource = true)).first == 100)
    check("app ordinaire", AppRiskRules.assess(AppRiskRules.Traits(microphoneGranted = true)).first < AppRiskRules.REPORT_THRESHOLD)
    println("$failures échec(s)")
}
