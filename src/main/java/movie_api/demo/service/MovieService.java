package movie_api.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import movie_api.demo.model.Movie;
import movie_api.demo.repository.MovieRepository;

@Service
public class MovieService 
{
    private MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository)
    {
        this.movieRepository = movieRepository;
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

    public Movie add(Movie movie)
    {
        if(movie == null)
            return null;
        return movieRepository.save(movie);
    }
}
