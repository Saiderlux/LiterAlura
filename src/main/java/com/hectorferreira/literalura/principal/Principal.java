package com.hectorferreira.literalura.principal;

import com.hectorferreira.literalura.model.DatosLibro;
import com.hectorferreira.literalura.model.DatosResultados;
import com.hectorferreira.literalura.service.ConsumoAPI;
import com.hectorferreira.literalura.service.ConvierteDatos;

import com.hectorferreira.literalura.repository.AutorRepository;
import com.hectorferreira.literalura.model.Autor;
import java.util.List;

import java.util.InputMismatchException;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
    private Scanner teclado = new Scanner(System.in);
    private ConsumoAPI consumoAPI = new ConsumoAPI();
    private ConvierteDatos conversor = new ConvierteDatos();
    private final String URL_BASE = "https://gutendex.com/books/?search=";

    private AutorRepository autorRepository; // Inyección de dependencia

    // Constructor para que Spring nos pase el repositorio
    public Principal(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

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

    private void buscarLibro() {
        System.out.println("Escriba el nombre del libro que desea buscar:");
        var tituloLibro = teclado.nextLine();

        // 1. Consumimos la API
        var json = consumoAPI.obtenerDatos(URL_BASE + tituloLibro.replace(" ", "%20"));

        // 2. Convertimos el JSON al Record DatosResultados
        var datosBusqueda = conversor.obtenerDatos(json, DatosResultados.class);

        // 3. Obtenemos el primer resultado (como solicita el requerimiento)
        Optional<DatosLibro> libroBuscado = datosBusqueda.resultados().stream()
                .findFirst();

        if (libroBuscado.isPresent()) {
            System.out.println("\nLibro Encontrado:");
            System.out.println("Título: " + libroBuscado.get().titulo());

            // Verificamos si tiene autores antes de mostrar
            if (!libroBuscado.get().autores().isEmpty()) {
                System.out.println("Autor: " + libroBuscado.get().autores().get(0).nombre());
            }

            // Verificamos si tiene idiomas
            if (!libroBuscado.get().idiomas().isEmpty()) {
                System.out.println("Idioma: " + libroBuscado.get().idiomas().get(0)); // Solo el primer idioma
            }
            System.out.println("Descargas: " + libroBuscado.get().numeroDescargas());
            System.out.println("--------------------------------------\n");

            // TODO: Aquí agregaremos la lógica para guardar en la Base de Datos en el siguiente paso

        } else {
            System.out.println("No se encontró ningún libro con ese título.\n");
        }
    }

    private void listarLibros() {
        System.out.println("Listando todos los libros registrados en la base de datos...\n");
        // Lógica de base de datos pendiente
    }


    private void listarAutores() {
        System.out.println("Listando todos los autores registrados...\n");
        List<Autor> autores = autorRepository.findAll();

        if (autores.isEmpty()) {
            System.out.println("Aún no hay autores registrados en la base de datos.");
        } else {
            autores.forEach(System.out::println);
        }
    }

    private void buscarAutoresVivos() {
        System.out.println("Ingrese el año para buscar autores que estaban vivos:");
        try {
            var anio = teclado.nextInt();
            teclado.nextLine();

            List<Autor> autoresVivos = autorRepository.buscarAutoresVivosEnAnio(anio);

            if (autoresVivos.isEmpty()) {
                System.out.println("No se encontraron autores vivos registrados en el año " + anio);
            } else {
                System.out.println("Autores vivos en el año " + anio + ":");
                autoresVivos.forEach(System.out::println);
            }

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



