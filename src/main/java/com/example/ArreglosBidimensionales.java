package com.example;

public class ArreglosBidimensionales {

    static int[][] matriz = {
        {1,2},
        {3,4}
    };

    public static void declararCrearMatrices() {
        int[][] nueva = new int[2][2];
        nueva[0][0] = 5;
        System.out.println(nueva[0][0]);
    }

    public static void recorrerMatriz() {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println(matriz[i][j]);
            }
        }
    }

    public static void ejemploUsosTipicos() {
        int suma = 0;
        for (int[] fila : matriz) {
            for (int valor : fila) {
                suma += valor;
            }
        }
        System.out.println("Suma: " + suma);
    }
}