open class Empleado(
   protected var nombre: String = "",
    protected var salario: Double = 0.0)
{
}

class Programador(private var lenguaje : String, nombre: String, salario: Double) : Empleado(nombre, salario) {

    fun mostrardatos(): String{
        return "El programador es $nombre, usa el lenguaje de $lenguaje y tiene un salario de $salario Dolares"

    }
}

fun main() {
    val programador = Programador("Kotlin", "Martin Lacayo", 565.15)
    println(programador.mostrardatos())
}

