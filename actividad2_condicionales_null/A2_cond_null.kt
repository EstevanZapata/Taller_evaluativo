package actividad2_condicionales_null

/**
 * Descripción: Cálculo de envío con manejo de nullabilidad y cupones.
 */

fun calcularEnvio(distKm: Int, cupon: String?): Int {
    val base = when {
        distKm < 5 -> 3000
        distKm in 5..20 -> 7000
        else -> 12000
    }

    // Uso de Safe Call y Elvis para manejar el cupón
    return when (cupon?.uppercase()) {
        "FREE" -> 0
        "HALF" -> base / 2
        else -> base
    }
}

fun main() {
    println("Envío 3km, sin cupón: ${calcularEnvio(3, null)}")
    println("Envío 10km, cupón HALF: ${calcularEnvio(10, "half")}")
    println("Envío 25km, cupón FREE: ${calcularEnvio(25, "FREE")}")
}

/* Salida esperada:
Envío 3km, sin cupón: 3000
Envío 10km, cupón HALF: 3500
Envío 25km, cupón FREE: 0
*/