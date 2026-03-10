package com.biblioteca;
public class Libro {

    private String titulo;
    private String autor;
    private int ejemplares;
    private int ejemplaresPrestados;

    public Libro() {
    }

    public Libro(String titulo, String autor, int ejemplares, int ejemplaresPrestados) {
        this.titulo = titulo;
        this.autor = autor;
        this.ejemplares = ejemplares;
        this.ejemplaresPrestados = ejemplaresPrestados;
    }

    public boolean prestar() {
        if (ejemplaresPrestados < ejemplares) {
            ejemplaresPrestados++;
            return true;
        } else {
            return false;
        }
    }

    public boolean devolver() {
        if (ejemplaresPrestados > 0) {
            ejemplaresPrestados--;
            return true;
        } else {
            return false;
        }
    }

    public String toString() {
        return "Titulo: " + titulo +
               " Autor: " + autor +
               " Ejemplares: " + ejemplares +
               " Prestados: " + ejemplaresPrestados;
    }
public void setTitulo(String titulo) {
    this.titulo = titulo;
}

public void setAutor(String autor) {
    this.autor = autor;
}

public void setEjemplares(int ejemplares) {
    this.ejemplares = ejemplares;
}

public void setEjemplaresPrestados(int ejemplaresPrestados) {
    this.ejemplaresPrestados = ejemplaresPrestados;
}
    
}