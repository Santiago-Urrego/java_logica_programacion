package com.example;

public class ArreglosUnidimensionales {

    static int[] numeros = {1,2,3,4,5};

    public static void declararCrearInicializar() {
        int[] arreglo = new int[3];
        arreglo[0] = 10;
        System.out.println(arreglo[0]);
    }

    public static void mostrarLongitud() {
        System.out.println(numeros.length);
    }

    public static void recorrerConForClasico() {
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }
    }

    public static void recorrerConForEach() {
        for (int n : numeros) {
            System.out.println(n);
        }
    }

    public static void arrayComoParametroYRetorno() {
        int[] nuevo = duplicar(numeros);
        for (int n : nuevo) {
            System.out.println(n);
        }
    }

    private static int[] duplicar(int[] arr) {
        int[] resultado = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            resultado[i] = arr[i] * 2;
        }
        return resultado;
    }
}