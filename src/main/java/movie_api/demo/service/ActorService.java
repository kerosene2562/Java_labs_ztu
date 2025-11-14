package movie_api.demo.service;

import java.util.List;

import movie_api.demo.dto.PatchActor;
import movie_api.demo.model.Actor;
import movie_api.demo.model.Movie;
import movie_api.demo.repository.ActorRepository;

public class ActorService {
    private ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository)
    {
        this.actorRepository = actorRepository;
    }

    public Actor getActorById(Long id)
    {
        return actorRepository.findById(id).orElseThrow();
    }

    public List<Actor> getAll()
    {
        return actorRepository.findAll();
    }

    public List<Actor> findByName(String name)
    {
        return actorRepository.findByNameContaining(name);
    }

    public List<Movie> getMoviesOfActor(Long id)
    {
        Actor actor = actorRepository.findById(id).orElseThrow();
        return actor.getMovies();
    }

    public Actor add(Actor actor)
    {
        return actorRepository.save(actor);
    }

    public Actor patchActor(Long id, PatchActor patch)
    {
        try
        {
            Actor actor = actorRepository.findById(id).orElseThrow();
            if(patch.name != null)
            {
                actor.setName(patch.name);;
            }
            if(patch.birthDate != null)
            {
                actor.setBirthDate(patch.birthDate);
            }
            return actorRepository.save(actor);
        }
        catch(Exception e)
        {
            System.err.println(e);
            return null;
        }
    }

    public void deleteById(Long id)
    {
        actorRepository.deleteById(id);
    }
}
