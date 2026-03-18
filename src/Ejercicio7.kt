// 1. Interfaz de vehículo
interface Vehiculo {
    fun mover()
}

//clase Camion implementando la interfaz
class Camion : Vehiculo {
    override fun mover() {
        println("El camión esta llenvando cargga pesada por carretera norte.")
    }
}

//clase Motocicleta implementando la interfaz
class Motocicleta : Vehiculo {
    override fun mover() {
        println("La motocicleta se esta moviendo de Masaya a Managua.")
    }
}

// Ejemplo de uso (Main)
fun main() {
    val CamionA = Camion()
    val MotoB = Motocicleta()

    CamionA.mover()
    MotoB.mover()
}