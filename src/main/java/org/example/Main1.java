package org.example;

public class Main1 {

public class Main {
    public static void main(String[] args) {
        MaterialBiblioteca[] m = {
                new Libro("Cien años", "García Márquez", 1967),
                new Revista("NatGeo", "Varios", 2023),
                new Tesis("IA", "Juan", 2022)
        };

        for (MaterialBiblioteca x : m) {
            x.mostrarInfo();
        }
    }
}

    private record Tesis(String ia, String juan, int i) extends MaterialBiblioteca {
    }

    private record Revista(String natGeo, String varios, int i) extends MaterialBiblioteca {
    }