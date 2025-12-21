package movie_api.demo.controller;

import jakarta.websocket.server.PathParam;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import movie_api.demo.dto.MovieEditForm;
import movie_api.demo.exception.ResourceNotFoundException;
import movie_api.demo.model.Movie;
import movie_api.demo.service.MovieService;

@Controller
public class MovieManageController {

    private final MovieService movieService;

    public MovieManageController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/movies/edit")
    public String editMoviePage(@PathParam("id") Long id, Model model) {
        Movie movie = movieService.getMovieById(id);
        MovieEditForm form = new MovieEditForm();
        form.setId(movie.getId());
        form.setName(movie.getName());
        form.setReleaseYear(movie.getReleaseYear());
        form.setDuration(movie.getDuration() == null ? "" : movie.getDuration().toString());
        model.addAttribute("movie", form);
        return "movie-edit";
    }

    @PostMapping("/movies/edit")
    public String updateMovie(@ModelAttribute("movie") MovieEditForm movieForm) {
        movieService.updateFromForm(movieForm);
        return "redirect:/movies";
    }


    @DeleteMapping("/movies/delete")
    public String deleteMovie(@PathParam("id") Long id) {
        movieService.deleteById(id);
        return "forward:/movies";
    }

    @ExceptionHandler({ ResourceNotFoundException.class, IllegalArgumentException.class })
    public String handleWebErrors(Exception ex, Model model) {
        model.addAttribute("errorMessage", ex.getMessage());
        return "error";
    }
}
