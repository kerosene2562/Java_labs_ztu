package movie_api.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import movie_api.demo.dto.PatchActor;
import movie_api.demo.exception.ActorBirthDateIsIncorrect;
import movie_api.demo.exception.ResourceIsRelated;
import movie_api.demo.model.Actor;
import movie_api.demo.model.Movie;
import movie_api.demo.repository.ActorRepository;
import movie_api.demo.repository.MovieRepository;

@Service
public class ActorService {
    private ActorRepository actorRepository;
    private MovieRepository movieRepository;

    public ActorService(ActorRepository actorRepository, MovieRepository movieRepository)
    {
        this.actorRepository = actorRepository;
        this.movieRepository = movieRepository;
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

    public Boolean deleteById(Long id, Boolean force)
    {
        if(id == null)
            return false;
        try
        {
            Actor actor = actorRepository.findById(id).get();
            if(actor == null)
                return false;
            if(force)
            {
                List<Movie> movies = movieRepository.findByActorsId(id);
                for (Movie movie : movies) {
                    movie.removeActor(actor);
                    actor.removeMovie(movie);
                }
            }
            if(!actor.getMovies().isEmpty())
                throw new ResourceIsRelated("this resource is related with enother resourse. to delete use -force");
            actorRepository.delete(actor);
            return true;
        }
        catch(Exception e)
        {
            System.err.println(e);
            return false;
        }
    }
}
