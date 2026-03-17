//Se crea la data class
data class Producto(val nombre: String, var precio: Int, var cantidad: Int)

fun main(){
    //se crean los objetos usando la data class
    var arroz = Producto("Arroz",25, 40 );
    var frijoles = Producto("Frijoles",30,90 );
    var azucar = Producto("Azucar",15,50 );
    var aceite = Producto("Aceite",45,67 );
    var jabon = Producto("Jabon",56,75 );

    //Se imprimen los datos de los productos
    println("Productos en el inventario")
    println(arroz)
    println(azucar)
    println(jabon)
    println(aceite)
    println(frijoles)
}