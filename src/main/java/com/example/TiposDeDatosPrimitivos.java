package com.example;

public class TiposDeDatosPrimitivos {

    public static void demostrarEnteros() {
        byte b = 100;
        short s = 20000;
        int i = 100000;
        long l = 1000000000L;

        System.out.println(b);
        System.out.println(s);
        System.out.println(i);
        System.out.println(l);
    }

    public static void demostrarFlotantes() {
        float f = 5.5f;
        double d = 10.75;
        System.out.println(f);
        System.out.println(d);
    }

    public static void demostrarCaracteres() {
        char letra = 'A';
        System.out.println(letra);
    }

    public static void demostrarBooleanos() {
        boolean verdadero = true;
        System.out.println(verdadero);
    }
}