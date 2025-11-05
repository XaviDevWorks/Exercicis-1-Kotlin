fun Ej7() {
    val salarioBase = 1250
    print("Introdueix el nombre d'hores extra: ")
    val horesExtra = readLine()!!.toInt()

    print("El sanitari està exposat al COVID-19? (s/n): ")
    val exposatCovid = readLine()!!.lowercase() == "s"

    var salari = salarioBase

    if (horesExtra <= 5) {
        salari += horesExtra * 15
    } else {
        salari += 5 * 15 + (horesExtra - 5) * 12
    }

    if (exposatCovid) {
        salari += 250
        salari += horesExtra * 5
    }

    println("El salari total del sanitari és: $salari €")
}
