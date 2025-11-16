package movie_api.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import movie_api.demo.dto.PatchGenre;
import movie_api.demo.model.Genre;
import movie_api.demo.model.Movie;
import movie_api.demo.service.GenreService;

@RestController
@RequestMapping("/genre")
public class GenreController {
    private GenreService genreService;

    public GenreController(GenreService genreService)
    {
        this.genreService = genreService;
    }

    @GetMapping("/all")
    public List<Genre> all()
    {
        return genreService.getAll();
    }
    @GetMapping("/{id}")
    public Genre get(@PathVariable Long id)
    {
        return genreService.getGenreById(id);
    }
    @GetMapping("/{id}/movies")
    public List<Movie> getMovies(@PathVariable Long id)
    {
        return genreService.getMoviesOfGenre(id);
    }

    @PostMapping("/add")
    public Genre add(@RequestBody Genre genre)
    {
        return genreService.addGenre(genre);
    }

    @PatchMapping("/{id}")
    public Genre patch(@PathVariable Long id, @RequestBody PatchGenre patchGenre)
    {
        return genreService.patchGenre(id, patchGenre);
    }

    @DeleteMapping("/{id}/delete")
    public boolean delete(@PathVariable Long id)
    {
        return genreService.deleteGenre(id);
    }
}
