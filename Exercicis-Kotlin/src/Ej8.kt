fun Ej8() {
    val preuNit = 20
    val suplementSortidaTarda = 15
    val preuMitjaPensio = 20

    print("Introdueix el nombre de persones: ")
    val persones = readLine()!!.toInt()

    print("Introdueix el nombre de nits: ")
    val nits = readLine()!!.toInt()

    print("Quants dies de mitja pensió vols (esmorzar + dinar)? ")
    var diesPensio = readLine()!!.toInt()
    if (diesPensio > nits) {
        println("No pots agafar més dies de pensió que nits. Es fixarà a $nits dies.")
        diesPensio = nits
    }

    print("El client deixa l'habitació després de les 12h del migdia? (s/n): ")
    val surtTarda = readLine()!!.lowercase() == "s"

    var total = persones * nits * preuNit

    total += persones * diesPensio * preuMitjaPensio

    if (surtTarda) {
        total += suplementSortidaTarda
    }

    println("L'import total de l'estada és: $total €")
}
