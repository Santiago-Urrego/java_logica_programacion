package com.example;

public class Operadores {

    public static void demostrarAritmeticos() {
        int a = 10, b = 3;
        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);
    }

    public static void demostrarIncrementoDecremento() {
        int x = 5;
        System.out.println(++x);
        System.out.println(x--);
    }

    public static void demostrarRelacionales() {
        int a = 5, b = 10;
        System.out.println(a < b);
        System.out.println(a == b);
    }

    public static void demostrarLogicos() {
        boolean a = true, b = false;
        System.out.println(a && b);
        System.out.println(a || b);
        System.out.println(!a);
    }

    public static void demostrarAsignacionCompuesta() {
        int x = 10;
        x += 5;
        System.out.println(x);
    }

    public static void demostrarOperadorTernario() {
        int edad = 17;
        String resultado = (edad >= 18) ? "Mayor" : "Menor";
        System.out.println(resultado);
    }
}