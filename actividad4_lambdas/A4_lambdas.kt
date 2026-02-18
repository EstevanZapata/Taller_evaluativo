package actividad4_lambdas

import actividad3_poo.Producto

fun filtrarProductos(productos: List<Producto>, criterio: (Producto) -> Boolean): List<Producto> {
    return productos.filter(criterio)
}

fun main() {
    val inventario = listOf(
        Producto("Teclado", 50, 10),
        Producto("Monitor", 200, 0),
        Producto("Cable HDMI", 15, 5),
        Producto("GPU", 800, 0)
    )

    val caros = filtrarProductos(inventario) { it.precio > 100 }
    val sinStock = filtrarProductos(inventario) { it.stock == 0 }

    println("Productos caros: ${caros.map { it.nombre }}")
    println("Agotados: ${sinStock.map { it.nombre }}")
}

/*
Salida esperada:
Productos caros: [Monitor, GPU]
Agotados: [Monitor, GPU]
*/