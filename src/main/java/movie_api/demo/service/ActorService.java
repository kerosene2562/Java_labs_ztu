package movie_api.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import movie_api.demo.dto.PatchActor;
import movie_api.demo.exception.ActorBirthDateIsIncorrect;
import movie_api.demo.model.Actor;
import movie_api.demo.model.Movie;
import movie_api.demo.repository.ActorRepository;

@Service
public class ActorService {
    private ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository)
    {
        this.actorRepository = actorRepository;
    }

    public Actor getActorById(Long id)
    {
        if(id == null)
            return null;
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
        if(id == null)
            return null;
        Actor actor = actorRepository.findById(id).orElseThrow();
        return actor.getMovies();
    }

    public Actor add(Actor actor)
    {
        if(actor == null)
            return null;
        if(actor.getBirthDate().isAfter(LocalDate.now()))
            throw new ActorBirthDateIsIncorrect("Birth date cannot be in the future!");
        return actorRepository.save(actor);
    }

    public Actor patchActor(Long id, PatchActor patch)
    {
        try
        {
            if(id == null)
                return null;
            Actor actor = actorRepository.findById(id).orElseThrow();
            if(actor == null)
                return null;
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
        if(id == null)
            return;
        actorRepository.deleteById(id);
    }
}
