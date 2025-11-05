fun Ej14() {
    val distanciaTotal = 171.0
    val posicioKilian = 82.5
    val posicioPau = 78.2

    val restantKilian = distanciaTotal - posicioKilian
    val restantPau = distanciaTotal - posicioPau

    print("Introdueix la velocitat de Kilian Jornet (km/h): ")
    val velKilian = readLine()!!.toDouble()

    print("Introdueix la velocitat de Pau Capell (km/h): ")
    val velPau = readLine()!!.toDouble()

    var tempsKilian: Double
    var tempsPau: Double

    if (velKilian > 0) {
        tempsKilian = restantKilian / velKilian
    } else {
        tempsKilian = 0.0
    }

    if (velPau > 0) {
        tempsPau = restantPau / velPau
    } else {
        tempsPau = 0.0
    }

    println("\nResultats de la simulació:")
    println("Kilian arriba en $tempsKilian hores")
    println("Pau arriba en $tempsPau hores")

    if (tempsKilian < tempsPau) {
        println("Kilian Jornet guanya la UTMB!")
    } else if (tempsPau < tempsKilian) {
        println("Pau Capell guanya la UTMB!")
    } else {
        println("Empat! Arriben al mateix temps!")
    }
}
