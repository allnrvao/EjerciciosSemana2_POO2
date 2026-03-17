//clase taxi
class Taxi(var placa : String, var conductor : String, var modelo : String){
    fun iniciarServicio()= "\nSe ha iniciado el servicio del taxi modelo $modelo de placa numero '$placa' conducido por $conductor."

}

fun main(){
    //se inicializan varios taxis
    var taxi1 = Taxi("MY6378","Anya Gonzales", "Ford Mustang")
    var taxi2 = Taxi("M67820","Samuel Gaitan", "Toyota Cross")
    var taxi3 = Taxi("NS5483","Fernanda Espinoza", "LandCruiser Prado")

    //se inicia el servicio
    println(taxi1.iniciarServicio())
    println(taxi2.iniciarServicio())
    println(taxi3.iniciarServicio())
}
