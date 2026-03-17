//Clase bus
class Bus(var numeroRuta : Int, var capacidad : Int, var conductor : String )
{
    fun iniciarRuta(): String {
        return "Ruta iniciada por $conductor en la ruta #$numeroRuta con una capacidad de $capacidad personas"
    }
}

fun main(){
    val bus1 = Bus(119, 75, "Marcos Flores")
    println(bus1.iniciarRuta())
    val bus2 = Bus(117, 75, "Pablo Neruda")
    println(bus2.iniciarRuta())

}