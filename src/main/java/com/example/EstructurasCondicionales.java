package com.example;

public class EstructurasCondicionales {

    public static void ejemploIf() {
        int numero = 10;
        if (numero > 5) {
            System.out.println("Mayor que 5");
        }
    }

    public static void ejemploIfElse() {
        int edad = 16;
        if (edad >= 18) {
            System.out.println("Mayor de edad");
        } else {
            System.out.println("Menor de edad");
        }
    }

    public static void ejemploIfElseIfElse() {
        int nota = 4;

        if (nota >= 9) {
            System.out.println("Excelente");
        } else if (nota >= 6) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }
    }

    public static void ejemploSwitch() {
        int dia = 2;

        switch (dia) {
            case 1 -> System.out.println("Lunes");
            case 2 -> System.out.println("Martes");
            default -> System.out.println("Otro día");
        }
    }
}