package movie_api.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import movie_api.demo.dto.PatchGenre;
import movie_api.demo.exception.ResourceIsRelated;
import movie_api.demo.exception.ResourceNotFoundException;
import movie_api.demo.model.Genre;
import movie_api.demo.model.Movie;
import movie_api.demo.repository.GenreRepository;
import movie_api.demo.repository.MovieRepository;

@Service
public class GenreService {
    public GenreRepository genreRepository;
    public MovieRepository movieRepository;

    public GenreService(GenreRepository genreRepository, MovieRepository movieRepository)
    {
        this.genreRepository = genreRepository;
        this.movieRepository = movieRepository;
    }

    public List<Genre> getAll()
    {
        List<Genre> genres = genreRepository.findAll();
        if(genres.isEmpty())
            throw new ResourceNotFoundException("Жанрів не знайдено");
        return genreRepository.findAll();
    }

    public Optional<Genre> getGenreById(Long id)
    {
        if(id == null)
            return Optional.empty();
        return genreRepository.findById(id);
    }

    public List<Movie> getMoviesOfGenre(Long id)
    {
        if(id == null)
            throw new ResourceNotFoundException("Не вказано айді");
        Optional<Genre> genre = genreRepository.findById(id);
        if(genre.isEmpty())
            throw new ResourceNotFoundException("Жанр не знайдено");
        if(genre.get().getMovies().isEmpty())
            throw new ResourceNotFoundException("У цього жанру немає фільмів");
        return genre.get().getMovies();
    }

    public Genre addGenre(Genre genre)
    {
        if(genre == null)
            throw new ResourceNotFoundException("Айді не вказано");
        Genre savedGenre = genreRepository.save(genre);
        List<Long> ids = genre.getMovies()
                            .stream()
                            .map(Movie::getId)
                            .toList();
        if(ids == null)
            throw new ResourceNotFoundException("У цього жанру немає фільмів");
        List<Movie> movies = movieRepository.findAllById(ids);
        for (Movie movie : movies) {
            movie.addGenre(savedGenre);
        }
        movieRepository.saveAll(movies);
        return savedGenre;
    }

    public void deleteGenre(Long id, Boolean force)
    {
        if(id == null)
            throw new ResourceNotFoundException("Айді не вказано");
        Genre deleteGenre = genreRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Жанру не знайдено"));
        if(force)
        {
            List<Movie> movies = movieRepository.findByGenresId(id);
            for (Movie movie : movies) 
            {
                movie.removeGenre(deleteGenre);
                deleteGenre.removeMovie(movie);
            }
        }
        if(!deleteGenre.getMovies().isEmpty())
            throw new ResourceIsRelated("this resource is related with enother resourse. to delete use -force");
        genreRepository.delete(deleteGenre);
    }

    public Genre patchGenre(Long id,PatchGenre patchGenre)
    {
        if(id == null)
            throw new ResourceNotFoundException("не правильне айді");
        Genre genre = genreRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("жанр не знайдено"));
        if(patchGenre.name != null)
            genre.setName(patchGenre.name);
        if(patchGenre.addMovie != null && !patchGenre.addMovie.isEmpty())
        {
            List<Movie> addMovies = movieRepository.findAllById(patchGenre.addMovie);
            genre.addMovies(addMovies);
        }
        if(patchGenre.removeMovie != null && !patchGenre.removeMovie.isEmpty())
        {
            List<Movie> removeMovies = movieRepository.findAllById(patchGenre.removeMovie);
            genre.removeMovies(removeMovies);
        }
        return genreRepository.save(genre);
    }
}