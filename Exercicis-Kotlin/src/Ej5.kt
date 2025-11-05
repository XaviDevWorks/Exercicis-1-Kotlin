fun Ej5() {
    val grandCalifornia = 73490

    println("Es la versió full equip? (1. Si / 2. No)")
    val fullEquip = readLine()!!.toInt()

    println("Cuants km te el cotxe: ")
    val km = readLine()!!.toInt()

    var preu = 0.0
    if(fullEquip == 1){
        preu = (grandCalifornia + 20000) - (km * 0.00001)
    } else{
        preu = (grandCalifornia) - (km * 0.00001)
    }

    println("El preu es: " + preu)
}