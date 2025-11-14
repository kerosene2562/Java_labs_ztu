package movie_api.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import movie_api.demo.dto.PatchActor;
import movie_api.demo.model.Actor;
import movie_api.demo.model.Movie;
import movie_api.demo.repository.ActorRepository;
import movie_api.demo.service.ActorService;

@RestController
@RequestMapping("/actors")
public class ActorController {
    private ActorService actorService;

    @GetMapping("/actors/{id}")
    public Actor getActor(@PathVariable Long id)
    {
        return actorService.getActorById(id);
    }

    @GetMapping("/actors")
    public List<Actor> getAllActors()
    {
        return actorService.getAll();
    }

    @GetMapping("/actors")
    public List<Actor> getActorsByName(@RequestParam String name)
    {
        return actorService.findByName(name);
    }

    @GetMapping("/actors/{id}/movies")
    public List<Movie> getActorMovies(@PathVariable Long id)
    {   
        return actorService.getMoviesOfActor(id);
    }

    @PostMapping("/actors")
    public Actor addActor(@RequestBody Actor actor)
    {
        return actorService.add(actor);
    }

    @PatchMapping("/actors/{id}")
    public Actor patchActor(@RequestBody PatchActor patch, @PathVariable Long id)
    {
        return actorService.patchActor(id, patch);
    }

    @DeleteMapping("/actors/{id}")
    public void deleteActor(@PathVariable Long id)
    {
        actorService.deleteById(id);
    }
}
