package movie_api.demo.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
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
import movie_api.demo.dto.CreateGenreDto;
import movie_api.demo.dto.PatchGenre;
import movie_api.demo.exception.ResourceNotFoundException;
import movie_api.demo.model.Genre;
import movie_api.demo.model.Movie;
import movie_api.demo.service.GenreService;

@RestController
@RequestMapping("/api")
public class GenreController {
    private GenreService genreService;

    public GenreController(GenreService genreService)
    {
        this.genreService = genreService;
    }

    @GetMapping("/genre")
    public Page<Genre> all(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size)
    {
        return genreService.getAll(page, size);
    }
    @GetMapping("/genre/{id}")
    public Genre get(@PathVariable Long id)
    {
        return genreService.getGenreById(id).orElseThrow(() -> new ResourceNotFoundException("Жанр не знайдено"));
    }
    @GetMapping("/genre/{id}/movies")
    public Page<Movie> getMovies(@PathVariable Long id, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size)
    {
        return genreService.getMoviesOfGenre(id, page, size);
    }

    @PostMapping("/genre")
    @ResponseStatus(HttpStatus.CREATED)
    public Genre add(@Valid @RequestBody CreateGenreDto genre)
    {
        return genreService.addGenre(genre);
    }

    @PatchMapping("/genre/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Genre patch(@PathVariable Long id, @RequestBody PatchGenre patchGenre)
    {
        return genreService.patchGenre(id, patchGenre);
    }

    @DeleteMapping("/genre/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, @RequestParam(defaultValue = "false") Boolean force)
    {
        genreService.deleteGenre(id, force);
    }
}
