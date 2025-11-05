fun Ej1() {
    do {
        println("Donem un número entre 0 y 10: ")
        var num: Int = readLine()!!.toInt()
    } while (num < 0 || num > 10)

}