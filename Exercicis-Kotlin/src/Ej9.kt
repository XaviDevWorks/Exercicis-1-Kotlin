fun Ej9() {
    println("Introdueix el sou base de l'empleat: ")
    val souBase = readLine()!!.toDouble()

    println("Introdueix l'import de la primera venda: ")
    val venda1 = readLine()!!.toDouble()

    println("Introdueix l'import de la segona venda: ")
    val venda2 = readLine()!!.toDouble()

    println("Introdueix l'import de la tercera venda: ")
    val venda3 = readLine()!!.toDouble()

    val totalVendes = venda1 + venda2 + venda3
    val comissio = totalVendes * 0.10
    val souFinal = souBase + comissio

    println("El venedor cobrarà en comissions: $comissio")
    println("El sou total del venedor a final de mes és: $souFinal")
}
