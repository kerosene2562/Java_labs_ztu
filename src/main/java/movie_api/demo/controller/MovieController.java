package movie_api.demo.controller;

import java.util.List;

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
    public List<Movie> all()
    {
        return movieService.getAll();
    }
    @GetMapping("/movie/{id}")
    public Movie get(@PathVariable Long id)
    {
        return movieService.getMovieById(id);
    }
    @GetMapping("/filteredByYear")
    public List<Movie> findByYear(@Validated @RequestParam Integer year)
    {
        return movieService.getMoviesByYear(year);
    }
    @GetMapping("/movie/moviesByGenreId")
    public List<Movie> findByGenreId(@RequestParam Long genreId)
    {
        return movieService.getMoviesByGenreId(genreId);
    }
    @GetMapping("/movie/actorsInMovie")
    public List<ActorShortDto> findActorsByMovieId(@RequestParam Long movieId)
    {
        return movieService.getAllActorsInMovie(movieId);
    }
    @GetMapping("/movie/actorMovies")
    public List<MovieShortDto> getActorMovies(@RequestParam Long actorId)
    {
        return movieService.getActorMovies(actorId);
    }
    @GetMapping("/movie/findByName")
    public List<Movie> getMoviesByName(@RequestParam String name)
    {
        return movieService.getMoviesByName(name);
    }
    

    @PostMapping("/movie")
    @ResponseStatus(HttpStatus.CREATED)
    public Movie addMovie(@RequestBody CreateMovieDto movie) {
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
    public Boolean deleteMovie(@PathVariable Long id, @RequestParam(defaultValue = "false") Boolean force)
    {
        return movieService.delete(id, force);
    }
}