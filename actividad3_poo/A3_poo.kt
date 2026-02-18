package actividad3_poo

class Producto(val nombre: String, var precio: Int, var stock: Int) {

    fun vender(cantidad: Int): Boolean {
        if (cantidad <= 0) return false
        return if (stock >= cantidad) {
            stock -= cantidad
            true
        } else false
    }

    fun reponer(cantidad: Int) {
        if (cantidad > 0) stock += cantidad
    }

    override fun toString() = "Producto: $nombre | Precio: $$precio | Stock: $stock"
}

fun main() {
    val p1 = Producto("Laptop", 2500, 10)
    val p2 = Producto("Mouse", 25, 5)

    p1.vender(3)
    p2.reponer(10)
    p2.vender(20) // No debería permitirlo

    println(p1)
    println(p2)
}

/*
Salida esperada:
Producto: Laptop | Precio: $2500 | Stock: 7
Producto: Mouse | Precio: $25 | Stock: 15
*/