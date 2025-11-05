fun Ej11() {
    print("Introdueix la nota dels exercicis: ")
    val exercicis = readLine()!!.toDouble()

    print("Introdueix la nota dels POUs: ")
    val pous = readLine()!!.toDouble()

    print("Introdueix la nota de l'examen final: ")
    val examen = readLine()!!.toDouble()

    print("Introdueix la nota de la pràctica final: ")
    val practica = readLine()!!.toDouble()

    val notaFinal = (exercicis * 0.20) + (pous * 0.20) + (examen * 0.40) + (practica * 0.20)

    if (notaFinal >= 5.0) {
        println("L'alumne está aprovat amb una nota de $notaFinal")
    } else {
        println("L'alumne está suspès amb una nota de $notaFinal")
    }
}
