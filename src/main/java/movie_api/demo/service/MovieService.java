package movie_api.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import movie_api.demo.dto.ActorShortDto;
import movie_api.demo.dto.CreateMovieDto;
import movie_api.demo.dto.MovieShortDto;
import movie_api.demo.dto.PatchMovie;
import movie_api.demo.exception.ResourceIsRelated;
import movie_api.demo.exception.ResourceNotFoundException;
import movie_api.demo.model.Actor;
import movie_api.demo.model.Genre;
import movie_api.demo.model.Movie;
import movie_api.demo.repository.ActorRepository;
import movie_api.demo.repository.GenreRepository;
import movie_api.demo.repository.MovieRepository;

@Service
public class MovieService 
{
    private MovieRepository movieRepository;
    private ActorRepository actorRepository;
    private GenreRepository genreRepository;

    public MovieService(MovieRepository movieRepository, ActorRepository actorRepository, GenreRepository genreRepository)
    {
        this.movieRepository = movieRepository;
        this.genreRepository = genreRepository;
        this.actorRepository = actorRepository;
    }

    public List<Movie> getAll()
    {
        return this.movieRepository.findAll();
    }

    public Movie getMovieById(Long id)
    {
        if(id == null)
            throw new ResourceNotFoundException("айді не вказано");
        return this.movieRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("фільм не знайдено"));
    }

    public List<Movie> getMoviesByYear(Integer year)
    {
        if(year < 1888)
            throw new ResourceNotFoundException("вказаний рік виходить за межі першого створеного фільму"); // TODO: створити помилку для року
        return movieRepository.findAll()
                .stream()
                .filter(movie -> movie.getReleaseYear() == year)
                .toList();
    }

    public List<Movie> getMoviesByGenreId(Long genreId)
    {
        return movieRepository.findByGenresId(genreId);
    }

    public List<ActorShortDto> getAllActorsInMovie(Long movieId)
    {
        if (movieId == null)
            throw new IllegalArgumentException("Movie id cannot be null");
        return movieRepository.findById(movieId)
                .map(movie -> movie.getActors().stream()
                    .map(actor -> new ActorShortDto(
                            actor.getId(),
                            actor.getName(),
                            actor.getBirthDate()))
                            .toList()
                    )
                    .orElseThrow();
    }

    public List<MovieShortDto> getActorMovies(Long actorId)
    {
        if (actorId == null)
            throw new IllegalArgumentException("Actor id cannot be null");
        return movieRepository.findByActorsId(actorId)
                .stream()
                .map(movie -> new MovieShortDto(
                    movie.getId(),
                    movie.getName(),
                    movie.getReleaseYear(),
                    movie.getDuration()
                ))
                .toList();
    }

    public List<Movie> getMoviesByName(String name)
    {
        return movieRepository.findByNameContains(name);
    }

    public Movie add(CreateMovieDto movieDto)
    {
        Movie movie = new Movie();
        movie.setName(movieDto.getName());
        movie.setReleaseYear(movieDto.getReleaseYear());
        movie.setDuration(movieDto.getDuration());
        if(movieDto.getActorsIds() != null)
            movie.addActors(actorRepository.findAllById(movieDto.getActorsIds()));
        movie.addGenres(genreRepository.findAllById(movieDto.getGenresIds()));
        return movieRepository.save(movie);
    }

    public Movie patch(Long id, PatchMovie patchMovie)
    {
        if(id == null)
            throw new IllegalArgumentException("Id can`t be null");
        Movie movie = movieRepository.findById(id).get();
        if(patchMovie.getName() != null)
            movie.setName(patchMovie.getName());
        if(patchMovie.getReleaseYear() != null)
            movie.setReleaseYear(patchMovie.getReleaseYear());
        if(patchMovie.getDuration() != null)
            movie.setDuration(patchMovie.getDuration());
        if(patchMovie.getAddActors() != null)
        {
            List<Actor> addActors = actorRepository.findAllById(patchMovie.getAddActors());
            movie.addActors(addActors);
        }
        if(patchMovie.getRemoveActors() != null)
        {
            List<Actor> removeActors = actorRepository.findAllById(patchMovie.getRemoveActors());
            movie.removeActors(removeActors);
        }
        if(patchMovie.getAddGenres() != null)
        {
            List<Genre> addGenres = genreRepository.findAllById(patchMovie.getAddGenres());
            movie.addGenres(addGenres);
        }
        if(patchMovie.getRemoveGenres() != null)
        {
            List<Genre> removeGenres = genreRepository.findAllById(patchMovie.getRemoveGenres());
            movie.removeGenres(removeGenres);
        }
        return movie;
    }

    public void delete(Long id, Boolean force)
    {
        if(id == null)
            throw new IllegalArgumentException("Movie id cannot be null");

        Movie movie = movieRepository.findById(id).get();
        if(movie == null)
            throw new ResourceNotFoundException("Фільм не знайдено");
        if(force)
        {
            List<Genre> genres = genreRepository.findByMoviesId(id);
            for (Genre genre : genres) {
                genre.removeMovie(movie);
                movie.removeGenre(genre);
            }

            List<Actor> actors = actorRepository.findByMoviesId(id);
            for (Actor actor : actors) {
                actor.removeMovie(movie);
                movie.removeActor(actor);
            }
        }
        if(!movie.getActors().isEmpty() || !movie.getGenres().isEmpty())
            throw new ResourceIsRelated("this resource is related with enother resourse. to delete use -force");
        movieRepository.delete(movie);
    }
}