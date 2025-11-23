package movie_api.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.Page;

import movie_api.demo.model.Genre;
import movie_api.demo.service.GenreService;

@Controller
public class GenreViewController {

    private final GenreService genreService;

    public GenreViewController(GenreService genreService) {
        this.genreService = genreService;
    }

    @GetMapping("/genres")
    public String genresPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {

        Page<Genre> genres = genreService.getAll(page, size);
        model.addAttribute("genres", genres.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", genres.getTotalPages());
        return "genres";
    }
}
