package com.example;

public class MetodosEstaticosSimples {

    public static void ejemploDeclaracionLlamada() {
        saludar();
    }

    private static void saludar() {
        System.out.println("Hola");
    }

    public static void ejemploPasoParametros() {
        sumar(5, 3);
    }

    private static void sumar(int a, int b) {
        System.out.println(a + b);
    }

    public static void ejemploRetornoValores() {
        int resultado = multiplicar(4, 2);
        System.out.println(resultado);
    }

    private static int multiplicar(int a, int b) {
        return a * b;
    }

    public static void ejemploSobrecarga() {
        System.out.println(sumarSobrecarga(2, 3));
        System.out.println(sumarSobrecarga(2.5, 3.5));
    }

    private static int sumarSobrecarga(int a, int b) {
        return a + b;
    }

    private static double sumarSobrecarga(double a, double b) {
        return a + b;
    }
}