package movie_api.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import movie_api.demo.model.Genre;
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

    @PostMapping("/add")
    public Genre add(@RequestBody Genre genre)
    {
        return genreService.addGenre(genre);
    }
}
