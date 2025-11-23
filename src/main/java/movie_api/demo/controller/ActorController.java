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
    public Page<Actor> getAllActors(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size)
    {
        return actorService.getAll(page, size);
    }

    @GetMapping("/actor/search")
    public Page<Actor> getActorsByName(@RequestParam String name, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size)
    {
        return actorService.findByName(name, page, size);
    }

    @GetMapping("/actor/{id}/movies")
    public Page<Movie> getActorMovies(@PathVariable Long id, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size)
    {   
        return actorService.getMoviesOfActor(id, page, size);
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
