fun Ej2() {
    var esVip: Int

    do {
        println("Ets client VIP? (1. sí/2. no): ")
        esVip = readLine()!!.toInt()

        if (esVip != 1 && esVip != 2) {
            println("El número és incorrecte. Torna-ho a provar.")
        }
    } while (esVip != 1 && esVip != 2)

    println("Introdueix l'import de la compra (€):")
    val importCompra = readLine()!!.toDoubleOrNull()

    if (importCompra == null) {
        println("Has d'introduir un número vàlid.")
        return
    }

    var preuFinal = 0.0
    if (esVip == 1 || importCompra > 200) {
        preuFinal = importCompra * 0.8
    } else {
        preuFinal = importCompra
    }

    println("El preu és: " + preuFinal)
}
