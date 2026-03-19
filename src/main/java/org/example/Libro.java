package org.example;

public class Libro extends MaterialBiblioteca {
    public Libro(String cienAños, String garcíaMárquez, int i) {
        super();
    }
}

public class Libro extends MaterialBiblioteca {
    public Libro(String t, String a, int anio) {
        super(t, a, anio);
    }

    @Override
    public void mostrarInfo() {
        System.out.print("Libro: ");
        super.mostrarInfo();
    }
}