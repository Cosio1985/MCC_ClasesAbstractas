package com.ClasesAbastractas;

public class Main {
    public static void main(String[] args) {
        Libro libro = new Libro("Los Hornos de Hittler", 350.0, 200.0);
        DVD dvd = new DVD("Shrek", 250.0, 120.0);

        libro.imprimirDatos();
        dvd.imprimirDatos();
    }
}