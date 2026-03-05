package com.example;

import java.util.Scanner;

public class EntradaDeDatos {

    public static void leerVariosTipos() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese un número entero:");
        int numeroEntero = scanner.nextInt();

        System.out.println("Ingrese un número decimal:");
        double numeroDecimal = scanner.nextDouble();

        System.out.println("Ingrese una palabra:");
        String palabra = scanner.next();

        // Limpiar salto de línea pendiente
        scanner.nextLine();

        System.out.println("Ingrese una línea completa:");
        String lineaCompleta = scanner.nextLine();

        System.out.println("Entero: " + numeroEntero);
        System.out.println("Decimal: " + numeroDecimal);
        System.out.println("Palabra: " + palabra);
        System.out.println("Línea completa: " + lineaCompleta);
    }

    public static void manejarSaltoDeLineaPendiente() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese un número:");
        int numero = scanner.nextInt();

        // Consumir el salto de línea pendiente
        scanner.nextLine();

        System.out.println("Ingrese su nombre completo:");
        String nombre = scanner.nextLine();

        System.out.println("Número: " + numero);
        System.out.println("Nombre: " + nombre);
    }
}