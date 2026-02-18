package actividad1_basicos

/**
 * Nombre: Juan Estevan Zapata Correa
 * Fecha: 17 de Febrero, 2026
 * Descripción: Cálculo de IMC y presentación de usuario.
 */

fun calcularIMC(pesoKg: Double, alturaM: Double): Double {
    return pesoKg / (alturaM * alturaM)
}

fun presentacion(nombre: String, edad: Int, ciudad: String): String {
    return "Hola, soy $nombre ($edad) de $ciudad."
}

fun main() {
    val nombre = "Juan"
    val edad = 22
    val ciudad = "Manizales"
    val alturaM = 1.64
    val pesoKg = 69.0

    val textoPresentacion = presentacion(nombre, edad, ciudad)
    val imc = calcularIMC(pesoKg, alturaM)

    println(textoPresentacion)
    println("IMC: ${"%.2f".format(imc)}")
}

/* Salida esperada:
Hola, soy Juan (22) de Manizales.
IMC: 25.65
*/