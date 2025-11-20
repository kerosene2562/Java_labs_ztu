package movie_api.demo.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import movie_api.demo.dto.CreateMovieDto;
import movie_api.demo.model.Movie;
import movie_api.demo.service.MovieService;

@RestController
@RequestMapping("/movies")
public class MovieController 
{
    private MovieService movieService;

    public MovieController(MovieService movieService)
    {
        this.movieService = movieService;
    }

    @GetMapping("/all")
    public List<Movie> all()
    {
        return movieService.getAll();
    }
    @GetMapping("/{id}")
    public Movie get(@PathVariable Long id)
    {
        return movieService.getMovieById(id);
    }
    @GetMapping("/filteredByYear")
    public List<Movie> findByYear(@Validated @RequestParam Integer year)
    {
        return movieService.getMoviesByYear(year);
    }
    @GetMapping("/moviesByGenreId")
    public List<Movie> findByGenreId(@RequestParam Long genreId)
    {
        return movieService.getMoviesByGenreId(genreId);
    }

    @PostMapping("/add")
    public Movie addMovie(@RequestBody CreateMovieDto movie) {
        return movieService.add(movie);
    }
}
