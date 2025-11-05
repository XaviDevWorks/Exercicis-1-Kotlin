fun Ej15() {
    print("Introdueix el primer número: ")
    val num1 = readLine()!!.toInt()

    print("Introdueix el segon número: ")
    val num2 = readLine()!!.toInt()

    print("Introdueix el tercer número: ")
    val num3 = readLine()!!.toInt()

    if (num1 >= num2 && num1 >= num3) {
        if (num2 >= num3) {
            println("Ordenats: $num1, $num2, $num3")
        } else {
            println("Ordenats: $num1, $num3, $num2")
        }
    } else if (num2 >= num1 && num2 >= num3) {
        if (num1 >= num3) {
            println("Ordenats: $num2, $num1, $num3")
        } else {
            println("Ordenats: $num2, $num3, $num1")
        }
    } else {
        if (num1 >= num2) {
            println("Ordenats: $num3, $num1, $num2")
        } else {
            println("Ordenats: $num3, $num2, $num1")
        }
    }
}
