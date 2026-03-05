package com.example;

public class ConversionDeTipos {

    public static void demostrarCastingImplicito() {
        int numero = 50;
        double convertido = numero;
        System.out.println(convertido);
    }

    public static void demostrarCastingExplicito() {
        double valor = 9.8;
        int entero = (int) valor;
        System.out.println(entero);
    }

    public static void demostrarProblemasDePrecision() {
        double valor = 9.99;
        int truncado = (int) valor;
        System.out.println(truncado);
    }
}