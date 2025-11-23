# Movie API

## Project Description

This project is a REST API for managing movies, actors, and genres.
The API allows CRUD operations for actors, genres, and movies, as well as associating movies with actors and genres.

## Project Structure

* **Entities (Models):**

  * `Actor` – fields: `id`, `name`, `birthDate`, list of `movies`.
  * `Genre` – fields: `id`, `name`, list of `movies`.
  * `Movie` – fields: `id`, `name`, `releaseYear`, `duration`, lists of `actors` and `genres`.
* **Repositories** – JPA repositories for data storage.
* **Services** – business logic for managing actors, genres, and movies.
* **DTOs** – data transfer objects for creating and updating resources.

## Requirements

1. Implement **CRUD** operations for actors, genres, and movies.
2. Support **pagination** for lists (page >= 0, size <= 100).
3. Validate input data:

   * Actor birth date cannot be in the future.
   * Movie release year >= 1888.
4. Ensure correct **Many-to-Many associations**:

   * Add/remove movies for a genre.
   * Add/remove actors for a movie.
   * Handle dependencies when deleting resources (`force`).
5. Avoid **duplicates** and **NullPointerExceptions**:

   * Initialize lists (`movies`, `actors`, `genres`) in entities.
   * `addMovie`, `addActor`, `addGenre` methods should check for existing items before adding.


## Technologies

* Java 17
* Spring Boot
* Spring Data JPA
* H2 / PostgreSQL
* Maven

## Setup Instructions

1. Clone the repository:

```bash
git clone https://gitea.kood.tech/oleksandrromanets/movie-api.git
```

2. Navigate to the project directory:

```bash
cd movie_api
```

3. Build the project using Maven:

```bash
mvn clean install
```

4. Run the Spring Boot application:

```bash
mvn spring-boot:run
```

5. The API will be accessible at `http://localhost:8080`

## API Endpoints

### Actor

* `GET /actors/{id}` - Get actor by ID
* `GET /actors?page=0&size=10` - Get all actors with pagination
* `GET /actors/search?name=John&page=0&size=10` - Search actors by name
* `POST /actors` - Add a new actor
* `PATCH /actors/{id}` - Update an actor
* `DELETE /actors/{id}?force=true` - Delete an actor, optionally forcing removal

### Genre

* `GET /genres/{id}` - Get genre by ID
* `GET /genres?page=0&size=10` - Get all genres with pagination
* `POST /genres` - Add a new genre
* `PATCH /genres/{id}` - Update a genre
* `DELETE /genres/{id}?force=true` - Delete a genre, optionally forcing removal

### Movie

* `GET /movies/{id}` - Get movie by ID
* `GET /movies?page=0&size=10` - Get all movies with pagination
* `GET /movies/search?name=Inception&page=0&size=10` - Search movies by name
* `GET /movies/year/{year}?page=0&size=10` - Get movies by year
* `GET /movies/genre/{genreId}?page=0&size=10` - Get movies by genre
* `POST /movies` - Add a new movie
* `PATCH /movies/{id}` - Update a movie
* `DELETE /movies/{id}?force=true` - Delete a movie, optionally forcing removal

## Usage

* Use a REST client like Postman or curl to interact with the API.
* Ensure JSON request bodies are correctly structured when creating or updating resources.
* Pagination parameters (`page` and `size`) are required for endpoints that return lists.
* To remove entities with relationships, use the `force=true` query parameter.

## Notes

* Birth dates for actors cannot be in the future.
* Movie release years cannot be before 1888.
* Lists of related entities are initialized automatically to prevent null pointer exceptions.
* Proper error handling is implemented for missing resources and invalid inputs.
