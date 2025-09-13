package com.example.hola_4b

class Datos {
    fun ejemplo1()
    {
        //Variables Val Constantes
        // Variables var (variables en C#)

        /*
        * Tipos de datos
        * datos enteros Byte,Short,Int,Long
        * datos numericos decimales float, double
        * datos booleanos Boolean
        * datos caracter Char
        * cadenas de texto String
         */
        var score: Int ;// int score = 0;
        score=0;
        val name: String ="David..."
        println("Hola : ${name}")

        println("Score inicial es : ${score}");
        //Incrementamos el score
        score+=50;
        println("Score final es : ${score}");
    }
    fun entradasDatos()
    {
        println("Captura un valor")
        var num:Int=0;
        num=readln().toInt()
        println("Valor capturado es : ${num}")
    }


}