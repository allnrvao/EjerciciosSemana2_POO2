class Libro(
    val titulo: String,
    val autor: String,
    val añoPublicacion: Int
) {

    fun mostrarInformacion() {
        println("Título: $titulo | Autor: $autor | Año: $añoPublicacion")
    }
}

fun main() {
    // Registramos los 4 libros de tecnología/programación
    val libro1 = Libro("La casa de los monndragon", "Maria Elena espinoza de tecero", 2008)
    val libro2 = Libro("Mil lenguas de viaje submarino", "Elthon Jhon", 2017)
    val libro3 = Libro("Fisica 1 para universitarios", "Andrew Hunt", 1999)
    val libro4 = Libro("Introduccion a algoritmos", "Thomas H. Cormen", 2009)

    // Los metemos en una lista para mostrarlos todos elegantemente
    val biblioteca = listOf(libro1, libro2, libro3, libro4)

    println("--- Registro de Biblioteca Universitaria ---")
    biblioteca.forEach { it.mostrarInformacion() }
}