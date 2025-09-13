package com.example

class AnalizadorCalificaciones {

    var calificaciones = mutableListOf<Float>()



    fun Captura(){

        for(i in 1..7)
        {
            println("Ingresa la calificacion $i")
            val x= readln().toFloat()
            calificaciones.add(x)
        }
    }
/*    fun CalcularPromedio(): Float {
        // Devuelve el promedio de las calificaciones

        return
    }

    fun ContarAprobadas(): Float
    {
    //Devuelve el numero de materias con calificacion igual o mayor a 7
        return
    }
    fun contarReprobadas(): Float
    {
    //Devuelve el numero de materias con calificacion igual o mayor a 7
        return
    }
    fun obtenerCalificacionMaxima():Float
    {
        return
    }
    fun obtenerCalificacionMinima():Float
    {
        return
    }*/

}