open class Persona(val nombre: String, val edad: Int) {
    fun presentarse() {
        println("Hola, mi nombre es $nombre y tengo $edad años.")
    }
}

class Docente(nombre: String, edad: Int, val materia: String) : Persona(nombre, edad) {
    fun darClase() {
        println("El profesor $nombre está impartiendo la clase de $materia.")
    }
}

class Estudiante(nombre: String, edad: Int, val carnet: String) : Persona(nombre, edad) {
    fun estudiar() {
        println("El estudiante $nombre con carnet $carnet esta estudiando.")
    }
}

fun main() {
    // instancia del docente y un estudiante
    val ProfesorFCAE = Docente("Marvel", 40, "Sistemas y Finanzas")
    val estudianteProm = Estudiante("Allan", 19, "24010953")

    ProfesorFCAE.presentarse()
    estudianteProm.presentarse()

    ProfesorFCAE.darClase()
    estudianteProm.estudiar()
}