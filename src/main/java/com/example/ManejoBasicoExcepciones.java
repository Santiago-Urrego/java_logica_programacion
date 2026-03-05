package com.example;

public class ManejoBasicoExcepciones {

    public static void ejemploTryCatchDivision() {
        try {
            int resultado = 10 / 0;
            System.out.println(resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: división por cero");
        }
    }

    public static void ejemploBloqueFinally() {
        try {
            System.out.println("Intentando...");
        } finally {
            System.out.println("Bloque finally ejecutado");
        }
    }

    public static void evitarCierrePrograma() {
        try {
            String texto = null;
            System.out.println(texto.length());
        } catch (Exception e) {
            System.out.println("Excepción controlada");
        }
    }
}