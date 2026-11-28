import us.spotco.malwarescanner.AndroidHashList

fun main() {
    var failures = 0
    fun check(name: String, ok: Boolean) { println((if (ok) "OK    " else "ECHEC ") + name); if (!ok) failures++ }
    val a = "a".repeat(64); val b = "b".repeat(64); val c = "c".repeat(64)
    check("accumulation sans doublon", AndroidHashList.merge(listOf(a, b), listOf(b, c)).toList() == listOf(a, b, c))
    check("majuscules et espaces", AndroidHashList.merge(emptyList(), listOf(" " + a.uppercase() + " ")).single() == a)
    check("valeurs invalides ignorées", AndroidHashList.merge(listOf("", "abc"), listOf("z".repeat(64))).isEmpty())
    check("fichier vide ignoré", AndroidHashList.merge(emptyList(),
        listOf("e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855")).isEmpty())
    check("les plus anciennes partent", AndroidHashList.merge(listOf(a, b), listOf(c), 2).toList() == listOf(b, c))
    check("rapport de réception", AndroidHashList.report(listOf(a), listOf(a, b, "", b), setOf(a, b)) ==
        "4 entrées reçues, 2 empreintes valides, 1 nouvelles, 2 au total")
    println("échecs : $failures")
}
