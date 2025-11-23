package movie_api.demo.controller;

import java.util.List;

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
import movie_api.demo.dto.PatchActor;
import movie_api.demo.exception.ResourceNotFoundException;
import movie_api.demo.model.Actor;
import movie_api.demo.model.Movie;
import movie_api.demo.service.ActorService;

@RestController
@RequestMapping("/api")
public class ActorController {
    private ActorService actorService;

    public ActorController(ActorService actorService)
    {
        this.actorService = actorService;
    }

    @GetMapping("/actor/{id}")
    public Actor getActor(@PathVariable Long id)
    {
        return actorService.getActorById(id).orElseThrow(() -> new ResourceNotFoundException("Не знайдено актора за заданим айді"));
    }

    @GetMapping("/actor")
    public List<Actor> getAllActors()
    {
        return actorService.getAll();
    }

    @GetMapping("/actor/search")
    public List<Actor> getActorsByName(@RequestParam String name)
    {
        return actorService.findByName(name);
    }

    @GetMapping("/actor/{id}/movies")
    public List<Movie> getActorMovies(@PathVariable Long id)
    {   
        return actorService.getMoviesOfActor(id);
    }

    @PostMapping("/actor")
    @ResponseStatus(HttpStatus.CREATED)
    public Actor addActor(@Valid @RequestBody Actor actor)
    {
        return actorService.add(actor);
    }

    @PatchMapping("/actor/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Actor patchActor(@RequestBody PatchActor patch, @PathVariable Long id)
    {
        return actorService.patchActor(id, patch);
    }

    @DeleteMapping("/actor/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteActor(@PathVariable Long id, @RequestParam(defaultValue = "false") Boolean force)
    {
        actorService.deleteById(id, force);
    }
}
