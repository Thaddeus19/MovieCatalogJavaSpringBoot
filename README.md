# Movie Catalog (Spring Boot)

Web project to manage a movie catalog with Spring Boot, Thymeleaf, and JPA. It includes basic movie CRUD, actor and genre associations, image uploads, and initial data in H2.

## Technologies
- Java 21
- Spring Boot 4.0.1 (Web MVC, Thymeleaf, JPA, Validation)
- H2 Database (web console enabled)
- Bootstrap 5, jQuery

## Main structure
- `src/main/java/com/peliculas/catalogo/controllers` MVC and REST controllers.
- `src/main/java/com/peliculas/catalogo/entities` JPA entities.
- `src/main/java/com/peliculas/catalogo/dao` JPA repositories.
- `src/main/java/com/peliculas/catalogo/services` business logic and file handling.
- `src/main/java/com/peliculas/catalogo/mapper` DTO/entity mapping.
- `src/main/java/com/peliculas/catalogo/dto` form DTO for create/edit.
- `src/main/resources/templates` Thymeleaf views.
- `src/main/resources/static` CSS/JS.
- `src/main/resources/import.sql` seed data loaded on startup.
- `files/` local image storage.

## Features
- Paginated list on home (`/home`).
- Create/edit movies with genre and actors.
- Movie image upload and display.
- Table list for edit/delete (`/list`).
- Simple REST endpoint for genres.

## Data flow
- `MovieController` handles views and forms.
- `MovieForm` is the DTO that receives form data.
- `MovieMapper` converts between DTO and entity (create only).
- `MovieService` uses `IMovieRepository` and `IActorRepository` for persistence and queries.
- `UploadFileService` stores and serves files from `files/`.

## Database
By default uses in-memory H2. The console is enabled:
- URL: `http://localhost:8080/h2-console`
- Configured path: `/h2-console`

Initial data is loaded from `src/main/resources/import.sql` (genres, actors, movies, and the join table `MOVIES_ACTORS`).

## Local run
Requirements:
- Java 21
- Maven (or use `./mvnw`)

Commands:
```bash
./mvnw spring-boot:run
```

Open:
- Home: `http://localhost:8080/home`
- Create movie: `http://localhost:8080/movies`
- List: `http://localhost:8080/list`

## Image uploads
- Images are stored in the `files/` folder at project root.
- Access via `GET /file?fileName=...`.
- If no image is uploaded, `files/movie.jpg` is used as fallback.

## Main endpoints
MVC:
- `GET /home` paginated list.
- `GET /movies` create form.
- `GET /movies/{id}` edit form.
- `POST /movies` save movie.
- `GET /movies/delete/{id}` delete movie.
- `GET /list` admin list.

REST:
- `POST /genders?genderName=...` create genre.
- `GET /genders/{id}` return genre name.
- `GET /file?fileName=...` download/view file.

## Development notes
- `spring.jpa.open-in-view` is disabled to avoid lazy loads in views.
- `MovieController` avoids using the mapper on edit to respect JPA invariants.
- `UploadFileService` overwrites files with the same name.
- Form validations live in `Movie` (`@NotEmpty`, `@NotNull`).
