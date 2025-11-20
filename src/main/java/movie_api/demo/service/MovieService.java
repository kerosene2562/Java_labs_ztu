package movie_api.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import movie_api.demo.dto.CreateMovieDto;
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
            return null;
        return this.movieRepository.findById(id).get();
    }

    public List<Movie> getMoviesByYear(Integer year)
    {
        if(year < 1888)
            return null;
        return movieRepository.findAll()
                .stream()
                .filter(movie -> movie.getReleaseYear() == year)
                .toList();
    }

    public List<Movie> getMoviesByGenreId(Long genreId)
    {
        return movieRepository.findByGenresId(genreId);
    }

    public Movie add(CreateMovieDto movieDto)
    {
        Movie movie = new Movie();
        
        movie.setName(movieDto.getName());
        movie.setReleaseYear(movieDto.getReleaseYear());
        movie.setDuration(movieDto.getDuration());
        if(movieDto.getActorsIds() != null)
            movie.setActors(actorRepository.findAllById(movieDto.getActorsIds()));
        movie.setGenres(genreRepository.findAllById(movieDto.getGenresIds()));
        
        return movieRepository.save(movie);
    }
}
