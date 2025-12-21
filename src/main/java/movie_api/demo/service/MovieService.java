package movie_api.demo.service;

import java.util.List;
import java.time.LocalTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import movie_api.demo.dto.ActorShortDto;
import movie_api.demo.dto.CreateMovieDto;
import movie_api.demo.dto.MovieShortDto;
import movie_api.demo.dto.MovieEditForm;
import movie_api.demo.dto.PatchMovie;
import movie_api.demo.exception.InvalidMovieYear;
import movie_api.demo.exception.InvalidPaginationInput;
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

    public Page<Movie> getAll(int page, int size)
    {
        if(page < 0 || size > 100 || size < 1)
            throw new InvalidPaginationInput("параметри пагінації виходять за дозволені межі (додатня сторінка та не більше 100 ентіті)");
        Pageable pageable = PageRequest.of(page, size);
        return this.movieRepository.findAll(pageable);
    }

    public Movie getMovieById(Long id)
    {
        if(id == null)
            throw new ResourceNotFoundException("айді не вказано");
        return this.movieRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("фільм не знайдено"));
    }

    public Movie updateFromForm(MovieEditForm form) {
        if (form == null || form.getId() == null) {
            throw new IllegalArgumentException("Movie id cannot be null");
        }

        Movie movie = movieRepository.findById(form.getId())
                .orElseThrow(() -> new ResourceNotFoundException("фільм не знайдено"));

        if (form.getName() != null) {
            movie.setName(form.getName());
        }
        if (form.getReleaseYear() != null) {
            movie.setReleaseYear(form.getReleaseYear());
        }
        if (form.getDuration() != null && !form.getDuration().isBlank()) {
            String d = form.getDuration().trim();
            LocalTime parsed = d.length() == 5 ? LocalTime.parse(d + ":00") : LocalTime.parse(d);
            movie.setDuration(parsed);
        }
        return movieRepository.save(movie);
    }

    public void deleteById(Long id) {
        delete(id, false);
    }

    public Page<Movie> getMoviesByYear(Integer year, int page, int size)
    {
        if(year < 1888)
            throw new InvalidMovieYear("вказаний рік виходить за межі першого створеного фільму");
        if(page < 0 || size > 100 || size < 1)
            throw new InvalidPaginationInput("параметри пагінації виходять за дозволені межі (додатня сторінка та не більше 100 ентіті)");
        Pageable pageable = PageRequest.of(page, size);
        return movieRepository.findByReleaseYear(year, pageable);
    }

    public Page<Movie> getMoviesByGenreId(Long genreId, int page, int size)
    {
        if(page < 0 || size > 100 || size < 1)
            throw new InvalidPaginationInput("параметри пагінації виходять за дозволені межі (додатня сторінка та не більше 100 ентіті)");
        Pageable pageable = PageRequest.of(page, size);
        return movieRepository.findByGenresId(genreId, pageable);
    }

    public Page<ActorShortDto> getAllActorsInMovie(Long movieId, int page, int size)
    {
        if (movieId == null)
            throw new IllegalArgumentException("Movie id cannot be null");
        if(page < 0 || size > 100 || size < 1)
            throw new InvalidPaginationInput("параметри пагінації виходять за дозволені межі (додатня сторінка та не більше 100 ентіті)");
        Pageable pageable = PageRequest.of(page, size);
        Page<Actor> actors = actorRepository.findByMoviesId(movieId, pageable);
        return actors.map(actor -> new ActorShortDto(
                            actor.getId(),
                            actor.getName(),
                            actor.getBirthDate()
        ));
    }

    public Page<MovieShortDto> getActorMovies(Long actorId, int page, int size)
    {
        if (actorId == null)
            throw new IllegalArgumentException("Actor id cannot be null");
        if(page < 0 || size > 100 || size < 1)
            throw new InvalidPaginationInput("параметри пагінації виходять за дозволені межі (додатня сторінка та не більше 100 ентіті)");
        Pageable pageable = PageRequest.of(page, size);

        return movieRepository.findByActorsId(actorId, pageable)
                .map(movie -> new MovieShortDto(
                    movie.getId(),
                    movie.getName(),
                    movie.getReleaseYear(),
                    movie.getDuration()
                ));
    }

    public Page<Movie> getMoviesByName(String name, int page, int size)
    {
        if(page < 0 || size > 100 || size < 1)
            throw new InvalidPaginationInput("параметри пагінації виходять за дозволені межі (додатня сторінка та не більше 100 ентіті)");
        Pageable pageable = PageRequest.of(page, size);
        return movieRepository.findByNameContainsIgnoreCase(name, pageable);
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
        return movieRepository.save(movie);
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