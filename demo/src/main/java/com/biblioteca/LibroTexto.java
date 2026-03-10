package com.biblioteca;

public class LibroTexto extends Libro {

    private String curso;

    public LibroTexto(String titulo, String autor, int ejemplares,
                      int ejemplaresPrestados, String curso) {

        super(titulo, autor, ejemplares, ejemplaresPrestados);
        this.curso = curso;
    }

    public String toString() {
        return super.toString() + " Curso: " + curso;
    }
}