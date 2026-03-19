package org.example;

public class MaterialBiblioteca {
    public void mostrarInfo() {
    }
}

public class MaterialBiblioteca {
    protected String titulo, autor;
    protected int anio;

    public MaterialBiblioteca(String t, String a, int anio) {
        this.titulo = t;
        this.autor = a;
        this.anio = anio;
    }

    public void mostrarInfo() {
        System.out.println(titulo + " - " + autor + " (" + anio + ")");
    }
}