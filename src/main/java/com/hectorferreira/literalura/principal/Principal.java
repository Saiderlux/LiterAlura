package com.hectorferreira.literalura.principal;

import com.hectorferreira.literalura.model.DatosLibro;
import com.hectorferreira.literalura.model.DatosResultados;
import com.hectorferreira.literalura.model.Libro;
import com.hectorferreira.literalura.repository.LibroRepository;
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

    private AutorRepository autorRepository;
    private LibroRepository libroRepository; // Nuevo atributo

    // Actualizamos el constructor
    public Principal(AutorRepository autorRepository, LibroRepository libroRepository) {
        this.autorRepository = autorRepository;
        this.libroRepository = libroRepository;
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
                    6 - Buscar autor por nombre
                    7 - Top 10 libros más descargados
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
                    case 6: // Nueva opción
                        buscarAutorPorNombre();
                        break;
                    case 7:
                        top10LibrosMasDescargados();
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

        var json = consumoAPI.obtenerDatos(URL_BASE + tituloLibro.replace(" ", "%20"));
        var datosBusqueda = conversor.obtenerDatos(json, DatosResultados.class);

        Optional<DatosLibro> libroBuscado = datosBusqueda.resultados().stream()
                .findFirst();

        if (libroBuscado.isPresent()) {
            DatosLibro datos = libroBuscado.get();

            // 1. Verificamos si el LIBRO ya existe en la base de datos
            Optional<Libro> libroExistente = libroRepository.findByTituloIgnoreCase(datos.titulo());

            if (libroExistente.isPresent()) {
                System.out.println("\n⚠️ El libro '" + datos.titulo() + "' ya está registrado en la base de datos.");
                return; // Detiene la ejecución del método para no duplicar
            }

            System.out.println("\n📚 Libro Encontrado:");
            System.out.println("Título: " + datos.titulo());

            Autor autor = null;
            if (!datos.autores().isEmpty()) {
                var datosAutor = datos.autores().get(0);
                System.out.println("Autor: " + datosAutor.nombre());

                // 2. Verificamos si el AUTOR ya existe en la base de datos
                Optional<Autor> autorExistente = autorRepository.findByNombreIgnoreCase(datosAutor.nombre());

                if (autorExistente.isPresent()) {
                    autor = autorExistente.get(); // Reutilizamos el autor existente
                } else {
                    autor = new Autor(datosAutor);
                    autor = autorRepository.save(autor); // Guardamos el nuevo autor
                }
            }

            if (!datos.idiomas().isEmpty()) {
                System.out.println("Idioma: " + datos.idiomas().get(0));
            }
            System.out.println("Descargas: " + datos.numeroDescargas());
            System.out.println("--------------------------------------\n");

            // Guardamos el libro relacionándolo con el autor (nuevo o existente)
            Libro libro = new Libro(datos, autor);
            libroRepository.save(libro);
            System.out.println("✅ Libro guardado en la base de datos exitosamente.");

        } else {
            System.out.println("No se encontró ningún libro con ese título.\n");
        }
    }

    private void listarLibros() {
        System.out.println("Listando todos los libros registrados en la base de datos...\n");
        List<Libro> libros = libroRepository.findAll();

        if (libros.isEmpty()) {
            System.out.println("Aún no hay libros registrados en la base de datos.");
        } else {
            libros.forEach(System.out::println);
        }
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
        System.out.println("""
                Ingrese el idioma para buscar los libros:
                es - Español
                en - Inglés
                fr - Francés
                pt - Portugués
                """);
        var idioma = teclado.nextLine();

        List<Libro> librosPorIdioma = libroRepository.findByIdioma(idioma);

        if (librosPorIdioma.isEmpty()) {
            System.out.println("No se encontraron libros registrados en ese idioma.\n");
        } else {
            System.out.println("\n Libros encontrados en el idioma '" + idioma + "':");
            librosPorIdioma.forEach(System.out::println);

            System.out.println("\nTotal de libros encontrados en este idioma: " + librosPorIdioma.size() + "\n");
        }
    }

    private void top10LibrosMasDescargados() {
        System.out.println("\nTop 10 libros más descargados registrados en la base de datos:");

        List<Libro> top10 = libroRepository.findTop10ByOrderByNumeroDescargasDesc();

        if (top10.isEmpty()) {
            System.out.println("Aún no hay libros registrados en la base de datos.");
        } else {
            top10.forEach(System.out::println);
        }
        System.out.println("--------------------------------------\n");
    }

    private void buscarAutorPorNombre() {
        System.out.println("Ingrese el nombre del autor que desea buscar:");
        var nombreAutor = teclado.nextLine();

        Optional<Autor> autorBuscado = autorRepository.findFirstByNombreContainingIgnoreCase(nombreAutor);

        if (autorBuscado.isPresent()) {
            System.out.println("\n✅ Autor Encontrado:");
            System.out.println("Nombre: " + autorBuscado.get().getNombre());
            System.out.println("Año de Nacimiento: " + autorBuscado.get().getFechaDeNacimiento());
            System.out.println("Año de Fallecimiento: " + (autorBuscado.get().getFechaDeFallecimiento() != null ? autorBuscado.get().getFechaDeFallecimiento() : "Aún vivo o desconocido"));
            System.out.println("--------------------------------------\n");
        } else {
            System.out.println("No se encontró ningún autor con el nombre '" + nombreAutor + "' en la base de datos.\n");
        }
    }

}



