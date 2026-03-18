open class Persona(open val nombre: String)

class Estudiante (
    override val nombre: String,
    val carnet: String,
    val carrera: String,
    val year: Int
) : Persona(nombre) {

    fun mostrarDatos(){
        println("Estudiante: $nombre, CIF: $carnet, Carrera: $carrera, Año Cursante: $year")
    }
}

fun main () {
    val estudiante1 = Estudiante("Maria", "1234567", "Finanzas", 2)
    val estudiante2 = Estudiante("Allan","1783992","Marketing", 4)
    val estudiante3 = Estudiante("Josue", "1234567", "Fisica", 3)

    estudiante1.mostrarDatos()
    estudiante2.mostrarDatos()
    estudiante3.mostrarDatos()
}