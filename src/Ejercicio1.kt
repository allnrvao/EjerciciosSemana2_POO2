//Clase estudiante
class Estudiante (
    var nombre: String,
    var carnet: String,
    var carrera: String,
    var year: Int
 ){
    fun mostrarDatos(){
        println("Estudiante: $nombre, CIF: $carnet , Carrera: $carrera, Año Cursante: $year")
    }
}
//MAIN
fun main (args: Array<String>) {
    //Creacion de los estudiantes
    var estudiante1 = Estudiante("Maria", "1234567", "Finanzas", 2)
    var estudiante2 = Estudiante("Allan","1783992","Marketing", 4  )
    var estudiante3 = Estudiante("Josue", "1234567", "Fisica", 3)

//Se muestran los datos de los estudiantes
    estudiante1.mostrarDatos()
    estudiante2.mostrarDatos()
    estudiante3.mostrarDatos()
}