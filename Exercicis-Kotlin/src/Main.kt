fun main() {
    while (true) {
        println("MENÚ PRINCIPAL")
        println("1. Ejecutar Ejercicio 1")
        println("2. Ejecutar Ejercicio 2")
        println("3. Ejecutar Ejercicio 3")
        println("4. Ejecutar Ejercicio 4")
        println("5. Ejecutar Ejercicio 5")
        println("6. Ejecutar Ejercicio 6")
        println("7. Ejecutar Ejercicio 7")
        println("8. Ejecutar Ejercicio 8")
        println("9. Ejecutar Ejercicio 9")
        println("10. Ejecutar Ejercicio 10")
        println("11. Ejecutar Ejercicio 11")
        println("12. Ejecutar Ejercicio 12")
        println("13. Ejecutar Ejercicio 13")
        println("14. Ejecutar Ejercicio 14")
        println("15. Ejecutar Ejercicio 15")
        println("0. Salir")
        print("Elige una opción: ")

        when (readLine()!!.toIntOrNull()) {
            1 -> Ej1()
            2 -> Ej2()
            3 -> Ej3()
            4 -> Ej4()
            5 -> Ej5()
            6 -> Ej6()
            7 -> Ej7()
            8 -> Ej8()
            9 -> Ej9()
            10 -> Ej10()
            11 -> Ej11()
            12 -> Ej12()
            13 -> Ej13()
            14 -> Ej14()
            15 -> Ej15()
            0 -> {
                return
            }
            else -> println("Opción no válida, intenta de nuevo.")
        }

        println()
    }
}
