fun Ej3() {
    var estado: Int

    do {
        println("La figura esta en bon estat? (1. Si / 2. No)")
        estado = readLine()!!.toInt()

        if (estado != 1 && estado != 2) {
            println("El número és incorrecte. Torna-ho a provar.")
        }
    } while (estado != 1 && estado != 2)

    println("Quin es el preu del article? ")
    val preu = readLine()!!.toDouble()

    var preuFinal = 0.0
    if(estado == 1){
        preuFinal = (preu * 0.25) + preu
    }else if( estado == 2){
        preuFinal = (preu * 0.10) + preu
    }else {
        println("Error")
    }

    println("El preu final es: " + preuFinal)
}