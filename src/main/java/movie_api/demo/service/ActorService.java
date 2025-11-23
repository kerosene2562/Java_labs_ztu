package movie_api.demo.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import movie_api.demo.dto.PatchActor;
import movie_api.demo.exception.ActorBirthDateIsIncorrect;
import movie_api.demo.exception.ResourceIsRelated;
import movie_api.demo.exception.ResourceNotFoundException;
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

    public Optional<Actor> getActorById(Long id)
    {
        if(id == null)
            return Optional.empty();
        return actorRepository.findById(id);
    }

    public List<Actor> getAll()
    {
        List<Actor> actors = actorRepository.findAll();
        if(actors.isEmpty())
            throw new ResourceNotFoundException("Акторів не знайдено!");
        return actors;
    }

    public List<Actor> findByName(String name)
    {
        List<Actor> actors = actorRepository.findByNameContaining(name);
        if(actors.isEmpty())
            throw new ResourceNotFoundException("Акторів з даним імʼям не знайдено!");
        return actors;
    }

    public List<Movie> getMoviesOfActor(Long id)
    {
        if(id == null)
            throw new ResourceNotFoundException("Айді не вказано");
        Actor actor = actorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Актора не знайдено"));
        List<Movie> movies = actor.getMovies();
        if(movies.isEmpty())
            throw new ResourceNotFoundException("Фільмів даного актора не знайдено");
        return movies;
    }

    public Actor add(Actor actor)
    {
        if(actor == null)
            throw new ResourceNotFoundException("Айді не вказано");
        if(actor.getBirthDate().isAfter(LocalDate.now()))
            throw new ActorBirthDateIsIncorrect("Birth date cannot be in the future!");
        return actorRepository.save(actor);
    }

    public Actor patchActor(Long id, PatchActor patch)
    {
        if(id == null)
            throw new ResourceNotFoundException("Айді не вказано");
        Actor actor = actorRepository.findById(id).orElseThrow();
        if(actor == null)
            throw new ResourceNotFoundException("Актора не знайдено");
        if(patch.name != null)
            actor.setName(patch.name);
        if(patch.birthDate != null)
            actor.setBirthDate(patch.birthDate);
        return actorRepository.save(actor);
    }

    public void deleteById(Long id, Boolean force)
    {
        if(id == null)
            throw new ResourceNotFoundException("Айді не вказано");
        Actor actor = actorRepository.findById(id).get();
        if(actor == null)
            throw new ResourceNotFoundException("Актора не знайдено");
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
    }
}
