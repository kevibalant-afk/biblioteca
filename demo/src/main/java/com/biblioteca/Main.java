package com.biblioteca;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            Libro libro1 = new Libro("Java Básico", "Juan Pérez", 10, 2);

            
            Libro libro2 = new Libro();

            System.out.println("Ingrese titulo:");
            libro2.setTitulo(sc.nextLine());

            System.out.println("Ingrese autor:");
            libro2.setAutor(sc.nextLine());

            System.out.println("Ingrese numero de ejemplares:");
            libro2.setEjemplares(sc.nextInt());

            libro2.setEjemplaresPrestados(0);

      
            LibroTextoUNIAC libroUNIAC =
                new LibroTextoUNIAC("POO Avanzada", "Carlos Ruiz", 5, 1,
                "Programación II", "Ingeniería");

            
            Novela novela1 =
                new Novela("El misterio", "Ana Lopez", 7, 0, "policíaca");

            // probar métodos
            libro1.prestar();
            libro1.devolver();

            System.out.println(libro1);
            System.out.println(libro2);
            System.out.println(libroUNIAC);
            System.out.println(novela1);
        }
    }
}