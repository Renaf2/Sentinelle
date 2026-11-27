import us.spotco.malwarescanner.*
fun main() {
    var fail = 0
    fun check(n: String, c: Boolean) { println((if (c) "OK   " else "ECHEC ") + n); if (!c) fail++ }
    fun lv(t: String) = ScamAnalyzer.analyze(t).level
    for (u in listOf("https://paypa1.com/login", "http://amaz0n-compte.net", "https://netfiix.com", "https://microsofl.com"))
        check("imitation $u", lv(u) != ScamAnalyzer.Level.AUCUN_SIGNAL)
    for (u in listOf("https://www.paypal.com", "https://google.fr/maps", "https://www.apple.com/fr", "https://example.org/pineapple", "https://apply.com", "https://goggles.com", "https://www.lemonde.fr"))
        check("légitime $u : ${ScamAnalyzer.analyze(u).reasons}", lv(u) == ScamAnalyzer.Level.AUCUN_SIGNAL)
    check("apk", lv("Installez vite http://suivi-colis.net/app.apk") == ScamAnalyzer.Level.DANGEREUX)
    val bad = DevicePosture.evaluate(DevicePosture.State(false, 400, true, true, 1, true, listOf("x")))
    check("bilan mauvais", bad.size == 7 && bad.none { it.ok })
    val good = DevicePosture.evaluate(DevicePosture.State(true, 20, false, false, 0, false, emptyList()))
    check("bilan bon", good.all { it.ok })
    check("bilan ancien Android", DevicePosture.evaluate(DevicePosture.State(null, null, false, false, 0, false, emptyList())).size == 5)
    println("échecs : $fail")
}
