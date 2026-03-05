package com.example;

public class VariablesYConstantes {

    public static void demostrarDeclaracionAsignacion() {
        int edad = 20;
        double estatura = 1.75;
        String nombre = "Santiago";
        boolean activo = true;

        System.out.println(edad);
        System.out.println(estatura);
        System.out.println(nombre);
        System.out.println(activo);
    }

    public static void demostrarConvencionesNombres() {
        int numeroDeEstudiantes = 30;
        System.out.println(numeroDeEstudiantes);
    }

    public static void demostrarConstantes() {
        final double PI = 3.1416;
        System.out.println(PI);
    }
}