# 📚 Literalura - Catálogo Interactivo de Libros

Literalura es una aplicación de consola desarrollada en Java y Spring Boot que permite a los usuarios buscar, explorar y gestionar un catálogo de libros y autores. La aplicación consume la API pública de [Gutendex](https://gutendex.com/) para obtener datos literarios en tiempo real y los persiste en una base de datos relacional PostgreSQL.

Este proyecto fue desarrollado como parte del programa de especialización en backend de **Alura y Oracle Next Education (ONE)**, aplicando principios sólidos de análisis y diseño de sistemas, programación orientada a objetos e inyección de dependencias.

---

## 🚀 Funcionalidades Principales

La aplicación cuenta con un menú interactivo en la terminal que permite realizar las siguientes operaciones:

1. **Buscar libro por título:** Consulta la API de Gutendex, formatea el JSON y guarda automáticamente el libro y su autor en la base de datos local (evitando duplicados).
2. **Listar libros registrados:** Muestra todos los libros que han sido guardados en el catálogo local.
3. **Listar autores registrados:** Despliega una lista de todos los autores almacenados, incluyendo sus años de nacimiento y fallecimiento.
4. **Buscar autores vivos en determinado año:** Utiliza consultas JPQL para filtrar qué autores estaban vivos en un año específico.
5. **Listar libros por idioma:** Permite filtrar los libros guardados en la base de datos según su idioma (ej. `es`, `en`, `fr`).
6. **Buscar autor por nombre:** Búsqueda flexible (ignorando mayúsculas/minúsculas) de autores en la base de datos local.
7. **Top 10 libros más descargados:** Utiliza *Derived Queries* para extraer y ordenar los 10 libros más populares del catálogo.

---

## 🛠️ Tecnologías y Arquitectura

El proyecto está construido bajo una arquitectura de capas (Model, Repository, Service, Principal) utilizando las siguientes tecnologías:

* **Java 17+**
* **Spring Boot (4.0.3)**: Framework principal.
* **Spring Data JPA & Hibernate**: Para el mapeo objeto-relacional (ORM) y la persistencia de datos.
* **PostgreSQL**: Motor de base de datos relacional.
* **Jackson (com.fasterxml.jackson)**: Para la deserialización de los datos JSON consumidos de la API.
* **Maven**: Gestor de dependencias y construcción del proyecto.

---

## 📋 Requisitos Previos

Para ejecutar este proyecto en tu entorno local, asegúrate de tener instalado:

* Java Development Kit (JDK) 17 o superior.
* Maven.
* PostgreSQL (con el servicio en ejecución).
* Una terminal o emulador de terminal.

---

## ⚙️ Instalación y Configuración

**1. Clonar el repositorio**
```bash
git clone [https://github.com/tu-usuario/literalura.git](https://github.com/tu-usuario/literalura.git)
cd literalura
```
**2. Configurar la Base de Datos**
   Abre tu gestor de PostgreSQL (o usa la consola psql) y crea una base de datos vacía llamada literalura:

```SQL
CREATE DATABASE literalura;
```
**3. Configurar Variables de Entorno**
   Por seguridad, las credenciales de la base de datos no están expuestas en el código. Debes exportar las siguientes variables de entorno en tu terminal antes de ejecutar la aplicación, o configurarlas en tu IDE:

```Bash
export DB_USER=tu_usuario_de_postgres
export DB_PASSWORD=tu_contraseña_de_postgres
```
**4. Compilar y Ejecutar**
   Puedes compilar y ejecutar el proyecto directamente usando Maven:

```Bash
mvn clean install
mvn spring-boot:run
````
Al iniciar por primera vez, Hibernate (ddl-auto=update) creará automáticamente las tablas autores y libros con sus respectivas relaciones.
## 💻 Uso
Una vez iniciada la aplicación, interactúa directamente desde tu terminal ingresando el número correspondiente a la opción deseada. El sistema cuenta con manejo de excepciones (InputMismatchException) para evitar cierres abruptos si se ingresan caracteres inválidos.

## 👨‍💻 Autor
Hector Said Ferreira Rodríguez
Estudiante de Ingeniería en Sistemas | Desarrollador Backend Java