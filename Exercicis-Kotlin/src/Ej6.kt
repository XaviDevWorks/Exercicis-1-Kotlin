import kotlin.random.Random

fun Ej6() {
    var pluja: Double
    do {
        pluja = Random.nextDouble(150.0)
        if (pluja > 90.0) {
            println("S'han obert les comportes" + pluja)
        } else {
            println("Les comportes encara no s'obriran" + pluja)
        }
    } while (pluja < 90.0)
}
