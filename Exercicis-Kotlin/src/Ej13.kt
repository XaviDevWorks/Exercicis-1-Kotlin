fun Ej13() {
    val preu = 0.50
    var opcio: Int

    do {
        println("Màquina de cafè - Escull una opció:")
        println("1. Cafè")
        println("2. Tallat")
        println("3. Cafè amb llet")
        println("4. Sortir")
        print("Opció: ")
        opcio = readLine()!!.toInt()
    } while (opcio < 1 || opcio > 4)

    if (opcio == 4) {
        println("Gràcies per utilitzar la màquina. Adéu!")
        return
    }

    when (opcio) {
        1 -> println("Has escollit Cafè.")
        2 -> println("Has escollit Tallat.")
        3 -> println("Has escollit Cafè amb llet.")
    }

    print("Introdueix una moneda (en €): ")
    val diners = readLine()!!.toDouble()

    if (diners >= preu) {
        val canvi = diners - preu
        println("Preparant el teu cafè...")
        println("El teu canvi és: $canvi")
    } else {
        println("Import insuficient. No es pot preparar el cafè.")
    }
}
