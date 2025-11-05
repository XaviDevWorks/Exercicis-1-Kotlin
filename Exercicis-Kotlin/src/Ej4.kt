fun Ej4 () {
    println("Introdueix el nombre de noies: ")
    val noies = readLine()!!.toDouble()

    println("Introdueix el nombre de nois: ")
    val nois = readLine()!!.toDouble()

    val total = noies + nois

    if (total > 0) {
        val percentNoies = (noies / total) * 100
        val percentNois = (nois / total) * 100

        println("Percentatge de noies: " + percentNoies + "%")
        println("Percentatge de nois: " + percentNois + "%")
    } else {
        println("No hi ha alumnes a l'aula.")
    }
}