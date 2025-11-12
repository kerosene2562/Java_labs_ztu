package movie_api.demo.controller;

import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import movie_api.demo.model.Actor;
import movie_api.demo.repository.ActorRepository;


@RestController
@RequestMapping("/actors")
public class ActorController {
    private ActorRepository actorRepository;

    public ActorController(ActorRepository actorRepository)
    {
        this.actorRepository = actorRepository;
    }

    @GetMapping("/getActor")
    public Actor getActor(@RequestParam Long id)
    {
        Optional<Actor> actor = actorRepository.findById(id);
        return actor.orElse(null);
    }

    @PostMapping("/addActor")
    public Actor addActor(@RequestBody Actor actor)
    {
        return actorRepository.save(actor);
    }

}
