data class Contacto(val nombre: string, val telefono:string)

class agenda2 {
    private val contactos = mutableListOf<Contacto>()

    fun agreagarContacto(nombre:string,telefono:string){
        contactos.add(Contacto(nombre,telefono))
        println("contacto agregado")
    }
    fun mostrarContactos() {
        if (contactos.isEmpty()) {
            println("sin contactos")
        }
        else{
            for(i in contactos.indices){
                println("${i+1}. nombre: ${contactos[i].nombre} - telefono:${contactos[i].telefono}")
            }
        }
    }
    fun buscarContacto(nombre:String):contacto?{
        for (contacto in contactos){
            if (contacto.nombre.equals(nombre,ingnoreCase=true)){
                return contacto
            }
        }
        return null
    }

}