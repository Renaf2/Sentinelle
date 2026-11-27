import us.spotco.malwarescanner.StalkerwareList
import java.io.File

fun main(args: Array<String>) {
    val list = File(args.getOrElse(0) { "app/src/main/assets/stalkerware.tsv" }).useLines { StalkerwareList.parse(it) }
    var failures = 0
    fun check(name: String, ok: Boolean) { println((if (ok) "OK    " else "ECHEC ") + name); if (!ok) failures++ }
    check("liste chargée", !list.isEmpty)
    check("nom connu", list.match("com.mxspy", emptyList())?.let { it.name == "TheTruthSpy" && !it.sameCertificate } == true)
    check("certificat connu", list.match("x.y", listOf("31A6ECECD97CF39BC4126B8745CD94A7C30BF81C"))?.sameCertificate == true)
    for (p in listOf("com.whatsapp", "com.android.chrome", "com.google.android.gms", "com.facebook.katana",
        "org.thoughtcrime.securesms", "com.android.systemui", "fr.sentinelle.antivirus")) {
        check("légitime $p", list.match(p, emptyList()) == null)
    }
    println("échecs : $failures")
}
