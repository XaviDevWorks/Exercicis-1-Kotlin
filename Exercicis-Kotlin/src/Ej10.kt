fun Ej10() {
    val preuBitcoin = 8400.0
    val variacio = 0.02

    print("Introdueix la quantitat d'euros que vols invertir: ")
    val inversio = readLine()!!.toDouble()

    print("El mercat està a l'alça? (s/n): ")
    val alcista = readLine()!!.lowercase() == "s"

    val bitcoins = inversio / preuBitcoin

    val resultat = if (alcista) {
        inversio + (inversio * variacio)
    } else {
        inversio - (inversio * variacio)
    }

    println("Has comprat $bitcoins BTC")
    if (alcista) {
        println("El mercat està a l’alça: guanyes un 2%")
    } else {
        println("El mercat està a la baixa: perds un 2%")
    }
    println("El valor total de la inversió al final del dia és: $resultat €")
}
