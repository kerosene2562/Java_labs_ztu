package movie_api.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.Page;

import movie_api.demo.model.Actor;
import movie_api.demo.service.ActorService;

@Controller
public class ActorViewController {

    private final ActorService actorService;

    public ActorViewController(ActorService actorService) {
        this.actorService = actorService;
    }

    @GetMapping("/actors")
    public String actorsPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {

        Page<Actor> actors = actorService.getAll(page, size);
        model.addAttribute("actors", actors.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", actors.getTotalPages());
        return "actors";
    }
}
