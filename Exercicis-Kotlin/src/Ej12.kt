fun Ej12() {
    val quotaFixa = 6.0

    print("Introdueix el consum d'aigua en litres: ")
    val litres = readLine()!!.toDouble()

    var quotaVariable = 0.0

    if (litres < 50) {
        quotaVariable = 0.0
    } else if (litres <= 200) {
        quotaVariable = litres * 0.15
    } else {
        quotaVariable = litres * 0.30
    }

    val totalFactura = quotaFixa + quotaVariable

    println("Consum: $litres litres")
    println("Quota fixa: $quotaFixa")
    println("Quota variable: $quotaVariable")
    println("Total factura: $totalFactura")
}
