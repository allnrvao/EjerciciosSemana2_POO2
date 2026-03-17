class CuentaBancaria(private var numeroCuenta: Int,private var saldo : Double) {//atributos privados para que solo la clase pueda acceder

    //validaciones y proceso de retiro
    fun depositar(montoDeposito : Double) {
        if(montoDeposito > 0){
            saldo+=montoDeposito
            println("Deposito exitoso, su saldo es de $saldo\n")
        }else{println("El monto a depositar debe de ser mayor a 0\n")}
    }

    //validaciones y proceso de retiro
    fun retirar(montoRetiro: Double) {
        if (montoRetiro > 0 && montoRetiro <= saldo) {
            saldo -= montoRetiro
            println("Retiro exitoso, su saldo es de $saldo\n")
        }else{println("El monto a retirar debe de ser mayor a 0 y menor al saldo de su cuenta\n")}

    }
    //Consultar el saldo de la cuenta
    fun consultarSaldo(): String{
        return("El saldo para la cuenta '$numeroCuenta' es de: $saldo \n")
    }

}

fun main() {
    //se crea la cuenta
    val miCuentaBancaria = CuentaBancaria(1234, 550.15)
    var continuar = true

    while (continuar) {
        println("--- Bienvenido al Banco ---")
        println("¿Qué desea hacer?")
        println("1. Depositar")
        println("2. Retirar")
        println("3. Consultar Saldo")
        println("4. Salir")
        print("Seleccione una opción: ")

        //si no es un numero lo toma como null y si no se le da un dato lo toma como null
        val opcion = readlnOrNull()?.toIntOrNull()

        when (opcion) {
            1 ->
            {miCuentaBancaria.depositar(189.0)} //El saldo incrementa 189.0 dolares cada vez que es utilizado
            2 ->
            {miCuentaBancaria.retirar(114.0)} //El saldo disminuye 114.0 dolares cada vez que es utilizado

            3 -> {println(miCuentaBancaria.consultarSaldo())} //se muestra el saldo actualizado
            //terminar el proceso
            4 -> {
                println("Gracias por usar este banco")
                continuar = false
            }
            else -> println("Intente de nuevo, la seleccion es inexistente\n")
        }
    }
}