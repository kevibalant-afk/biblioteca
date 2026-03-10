package com.biblioteca;

public class LibroTextoUNIAC extends LibroTexto {

    private String facultad;

    public LibroTextoUNIAC(String titulo, String autor, int ejemplares,
                           int ejemplaresPrestados, String curso, String facultad) {

        super(titulo, autor, ejemplares, ejemplaresPrestados, curso);
        this.facultad = facultad;
    }

    public String toString() {
        return super.toString() + " Facultad: " + facultad;
    }
}