package com.biblioteca;

public class Novela extends Libro {

    private String tipo;

    public Novela(String titulo, String autor, int ejemplares,
                  int ejemplaresPrestados, String tipo) {

        super(titulo, autor, ejemplares, ejemplaresPrestados);
        this.tipo = tipo;
    }

    public String toString() {
        return super.toString() + " Tipo: " + tipo;
    }
}