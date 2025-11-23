package movie_api.demo.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import movie_api.demo.dto.ActorShortDto;
import movie_api.demo.dto.CreateMovieDto;
import movie_api.demo.dto.MovieShortDto;
import movie_api.demo.dto.PatchMovie;
import movie_api.demo.model.Movie;
import movie_api.demo.service.MovieService;

@RestController
@RequestMapping("/api")
public class MovieController 
{
    private MovieService movieService;

    public MovieController(MovieService movieService)
    {
        this.movieService = movieService;
    }

    @GetMapping("/movie")
    public Page<Movie> all(@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "10") int size)
    {
        return movieService.getAll(page, size);
    }
    @GetMapping("/movie/{id}")
    public Movie get(@PathVariable Long id)
    {
        return movieService.getMovieById(id);
    }
    @GetMapping("/movie/filteredByYear")
    public Page<Movie> findByYear(@Validated @RequestParam Integer year, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size)
    {
        return movieService.getMoviesByYear(year, page, size);
    }
    @GetMapping("/movie/moviesByGenreId")
    public Page<Movie> findByGenreId(@RequestParam Long genreId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size)
    {
        return movieService.getMoviesByGenreId(genreId, page, size);
    }
    @GetMapping("/movie/actorsInMovie")
    public Page<ActorShortDto> findActorsByMovieId(@RequestParam Long movieId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size)
    {
        return movieService.getAllActorsInMovie(movieId, page, size);
    }
    @GetMapping("/movie/actorMovies")
    public Page<MovieShortDto> getActorMovies(@RequestParam Long actorId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size)
    {
        return movieService.getActorMovies(actorId, page, size);
    }
    @GetMapping("/movie/findByName")
    public Page<Movie> getMoviesByName(@RequestParam String name, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size)
    {
        return movieService.getMoviesByName(name, page, size);
    }
    
    @PostMapping("/movie")
    @ResponseStatus(HttpStatus.CREATED)
    public Movie addMovie(@Valid @RequestBody CreateMovieDto movie) {
        return movieService.add(movie);
    }

    @PatchMapping("/movie/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Movie patchMovie(@PathVariable Long id, @RequestBody PatchMovie patchMovie)
    {
        return movieService.patch(id, patchMovie);
    }

    @DeleteMapping("movie/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMovie(@PathVariable Long id, @RequestParam(defaultValue = "false") Boolean force)
    {
        movieService.delete(id, force);
    }
}