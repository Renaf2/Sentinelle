import us.spotco.malwarescanner.HashCache
import us.spotco.malwarescanner.ScamAnalyzer
import us.spotco.malwarescanner.SmsRules
import java.io.File

fun main() {
    var failures = 0
    fun check(name: String, ok: Boolean) { println((if (ok) "OK    " else "ECHEC ") + name); if (!ok) failures++ }
    val now = 1_800_000_000L
    val stamp = HashCache.Stamp(10, 100, 100, 7)
    val hashes = HashCache.Hashes("a".repeat(32), "b".repeat(40), "c".repeat(64))
    val cache = HashCache()
    cache.put("/x/a", stamp, hashes, now)
    check("inchangé : réutilisé", cache.get("/x/a", stamp, now + 60) == hashes)
    check("taille changée", cache.get("/x/a", stamp.copy(size = 11), now) == null)
    check("ctime changé", cache.get("/x/a", stamp.copy(ctime = 101), now) == null)
    check("inode changé", cache.get("/x/a", stamp.copy(inode = 8), now) == null)
    check("expiré après 30 jours", cache.get("/x/a", stamp, now + HashCache.MAX_AGE + 1) == null)
    check("horloge reculée", cache.get("/x/a", stamp, now - 60) == null)
    cache.put("/x/recent", stamp.copy(ctime = now - 1), hashes, now)
    cache.put("/x/vide", stamp.copy(size = 0), hashes, now)
    cache.put("/x/ta\tb", stamp, hashes, now)
    check("non mémorisés", listOf("/x/vide", "/x/ta\tb").all { cache.get(it, stamp, now) == null } &&
        cache.get("/x/recent", stamp.copy(ctime = now - 1), now) == null)
    val file = File.createTempFile("cache", ".tsv")
    cache.save(file, now)
    check("relu après enregistrement", HashCache().apply { load(file) }.get("/x/a", stamp, now + 120) == hashes)
    file.appendText("ligne abîmée\n/y\tz\t1\t1\t1\t1\t1\t1\t1\t1\n")
    check("lignes abîmées ignorées", HashCache().apply { load(file) }.get("/x/a", stamp, now + 120) == hashes)
    file.delete()

    fun alert(text: String) = SmsRules.shouldAlert(ScamAnalyzer.analyze(text))
    check("faux colis", alert("Colissimo : votre colis est en attente, réglez les frais de livraison : http://colis-suivi.info"))
    check("faux Ameli", alert("Ameli : mettez à jour votre carte vitale avant expiration http://ameli-vitale.com"))
    check("faux proche", alert("Coucou maman, mon téléphone est cassé, voici mon nouveau numéro. J'ai un paiement urgent à payer"))
    check("code légitime : silence", !alert("Votre code est 123456. Ne le communiquez jamais à personne."))
    check("livraison légitime : silence", !alert("Votre colis sera livré demain. Suivi : https://www.laposte.fr/suivi"))
    check("facture légitime : silence", !alert("Votre facture est disponible. Payez sur https://www.edf.fr"))
    check("message ordinaire : silence", !alert("On mange à 19h ce soir ?"))
    println("échecs : $failures")
}
