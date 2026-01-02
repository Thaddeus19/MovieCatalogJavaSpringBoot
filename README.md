# Catalogo de Peliculas (Spring Boot)

Proyecto web para gestionar un catalogo de peliculas con Spring Boot, Thymeleaf y JPA. Incluye CRUD basico de peliculas, asociacion de actores y generos, carga de imagenes y datos iniciales en H2.

## Tecnologias
- Java 21
- Spring Boot 4.0.1 (Web MVC, Thymeleaf, JPA, Validation)
- H2 Database (consola web habilitada)
- Bootstrap 5, jQuery

## Estructura principal
- `src/main/java/com/peliculas/catalogo/controllers` controladores MVC y REST.
- `src/main/java/com/peliculas/catalogo/entities` entidades JPA.
- `src/main/java/com/peliculas/catalogo/dao` repositorios JPA.
- `src/main/java/com/peliculas/catalogo/services` logica de negocio y manejo de archivos.
- `src/main/java/com/peliculas/catalogo/mapper` mapeo entre DTO y entidad.
- `src/main/java/com/peliculas/catalogo/dto` formulario para alta/edicion.
- `src/main/resources/templates` vistas Thymeleaf.
- `src/main/resources/static` CSS/JS.
- `src/main/resources/import.sql` datos de ejemplo que se cargan al iniciar.
- `files/` almacenamiento local de imagenes.

## Funcionalidades
- Listado paginado en home (`/home`).
- Crear/editar peliculas con genero y actores.
- Subida y visualizacion de imagenes de pelicula.
- Listado tipo tabla para editar/eliminar (`/list`).
- Endpoint para consultar generos (REST simple).

## Flujo de datos
- `MovieController` maneja vistas y formularios.
- `MovieForm` es el DTO que recibe datos del formulario.
- `MovieMapper` convierte entre DTO y entidad (solo en creacion).
- `MovieService` usa `IMovieRepository` y `IActorRepository` para persistencia y consultas.
- `UploadFileService` guarda y sirve archivos desde `files/`.

## Base de datos
Por defecto usa H2 en memoria. La consola esta habilitada:
- URL: `http://localhost:8080/h2-console`
- Path configurado: `/h2-console`

Los datos iniciales se cargan desde `src/main/resources/import.sql` (generos, actores, peliculas y la tabla intermedia `MOVIES_ACTORS`).

## Ejecucion local
Requisitos:
- Java 21
- Maven (o usar `./mvnw`)

Comandos:
```bash
./mvnw spring-boot:run
```

Abrir:
- Home: `http://localhost:8080/home`
- Crear pelicula: `http://localhost:8080/movies`
- Listado: `http://localhost:8080/list`

## Upload de imagenes
- Las imagenes se guardan en la carpeta `files/` en la raiz del proyecto.
- Se accede via `GET /file?fileName=...`.
- Si no se sube imagen, se usa `files/movie.jpg` como fallback.

## Endpoints principales
MVC:
- `GET /home` listado paginado.
- `GET /movies` formulario alta.
- `GET /movies/{id}` formulario edicion.
- `POST /movies` guardar pelicula.
- `GET /movies/delete/{id}` borrar pelicula.
- `GET /list` listado administrativo.

REST:
- `POST /genders?genderName=...` crea genero.
- `GET /genders/{id}` retorna nombre de genero.
- `GET /file?fileName=...` descarga/visualiza archivo.

## Notas para desarrollo
- `spring.jpa.open-in-view` esta deshabilitado para evitar cargas lazy en vistas.
- `MovieController` evita usar el mapper en edicion para respetar invariantes JPA.
- `UploadFileService` sobreescribe archivos con el mismo nombre.
- Validaciones de formulario en `Movie` (`@NotEmpty`, `@NotNull`).

