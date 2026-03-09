package com.hectorferreira.literalura.principal;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {

    // Scanner para capturar la entrada del usuario
    private Scanner teclado = new Scanner(System.in);

    public void mostrarMenu() {
        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                    
                    ======================================
                    BIENVENIDO A LITERALURA 
                    ======================================
                    Elija la opción a través de su número:
                    
                    1 - Buscar libro por titulo
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - Buscar autores vivos en determinado año
                    5 - Listar libros por idioma
                    0 - Salir
                    ======================================
                    """;
            System.out.println(menu);

            try {
                opcion = teclado.nextInt();
                teclado.nextLine(); // Consumir el salto de línea para evitar saltos en la lectura

                switch (opcion) {
                    case 1:
                        buscarLibro();
                        break;
                    case 2:
                        listarLibros();
                        break;
                    case 3:
                        listarAutores();
                        break;
                    case 4:
                        buscarAutoresVivos();
                        break;
                    case 5:
                        listarLibrosPorIdioma();
                        break;
                    case 0:
                        System.out.println("Cerrando la aplicación Literaluta... ¡Hasta pronto!");
                        break;
                    default:
                        System.out.println("Opción inválida. Por favor, intente con un número del menú.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Entrada no válida. Por favor, ingrese un número entero.");
                teclado.nextLine(); // Limpiar el buffer del scanner para evitar un bucle infinito
            }
        }
    }

    // Métodos vacíos (por ahora) donde implementaremos la lógica en los próximos pasos
    private void buscarLibro() {
        System.out.println("Escriba el nombre del libro que desea buscar:");
        var tituloLibro = teclado.nextLine();
        // Aquí conectaremos la ConsumoAPI y ConvierteDatos más adelante
        System.out.println("Buscando información del libro: " + tituloLibro + "...\n");
    }

    private void listarLibros() {
        System.out.println("Listando todos los libros registrados en la base de datos...\n");
        // Lógica de base de datos pendiente
    }

    private void listarAutores() {
        System.out.println("Listando todos los autores registrados...\n");
        // Lógica de base de datos pendiente
    }

    private void buscarAutoresVivos() {
        System.out.println("Ingrese el año para buscar autores que estaban vivos:");
        try {
            var anio = teclado.nextInt();
            teclado.nextLine();
            System.out.println("Buscando autores vivos en el año: " + anio + "...\n");
            // Lógica de base de datos pendiente
        } catch (InputMismatchException e) {
            System.out.println("Error: Ingrese un año válido en formato numérico.");
            teclado.nextLine();
        }
    }

    private void listarLibrosPorIdioma() {
        System.out.println("Ingrese las siglas del idioma para buscar los libros (ej. es, en, fr, pt):");
        var idioma = teclado.nextLine();
        System.out.println("Buscando libros en el idioma: " + idioma + "...\n");
        // Lógica de base de datos pendiente
    }

}
