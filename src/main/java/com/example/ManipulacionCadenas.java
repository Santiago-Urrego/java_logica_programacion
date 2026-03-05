package com.example;

public class ManipulacionCadenas {

    public static void demostrarConcatenacion() {
        String nombre = "Santiago";
        String saludo = "Hola " + nombre;
        System.out.println(saludo);
    }

    public static void demostrarMetodosUtiles() {
        String texto = " Java ";
        System.out.println(texto.length());
        System.out.println(texto.trim());
        System.out.println(texto.toUpperCase());
        System.out.println(texto.contains("av"));
    }

    public static void demostrarInmutabilidad() {
        String texto = "Hola";
        texto.concat(" Mundo");
        System.out.println(texto);
    }

    public static void usarStringBuilder() {
        StringBuilder sb = new StringBuilder();
        sb.append("Hola");
        sb.append(" Mundo");
        System.out.println(sb.toString());
    }
}