data class Pedido(
    val cliente: String,
    val platillo: String,
    val precio: Double
)

fun main() {
    // 2. Creación de 3 pedidos (Instancias)
    val pedido1 = Pedido("Allan Acuña", "Gallo Pinto con Carne Asada", 150.0)
    val pedido2 = Pedido("Debora Solis", "Tajadas con Queso", 80.0)
    val pedido3 = Pedido("Juan Pérez", "Cerdo asado y una enchilada", 120.0)

    // 3. Mostrar los pedidos en consola
    println("Pedidos de la fritanda:\n")
    println(pedido1)
    println(pedido2)
    println(pedido3)
}