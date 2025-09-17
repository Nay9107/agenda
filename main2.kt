fun main(){
    val agenda = agenda2()

    while (true){
        println("*****AGENDA*****")
        println("///////ELIGE UNA OPCION/////////")
        println("1 ÑADIR CONTACTO")
        println("2 MOSTRAR CONTACTOS")
        println("3 BUSCAR CONTACTOS")
        println("SALIR")

        val opcion=readLine()

        when(opcion){
            "1" ->{
                println("nombre: ")
                val nombre= readLine() ?:""
                println("telefono: ")
                val telefono = readLine() ?:""
                agenda.agregarContacto(nombre,telefono)
            }
            "2" ->{
                agenda.mostrarContactos()
            }
            "3"->{
                println("busqueda de nombre: ")
                val nombreBuscar = readLine()?:""
                val contacto=agenda.buscarContacto(nombreBuscar)
                if (contacto!=null){
                    println("se encontro el contacto")
                    println("nombre: ${contacto.nombre}")
                    println("telefono: ${contacto.telefono}")
                }
                else{
                    println("no existe el contacto")
                }
            }
            "4" ->{
                println("saliendo......")
                break
            }
            else ->{
                println("opcion no valida")
            }
        }
    }
}


