package movie_api.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import movie_api.demo.dto.CreateGenreDto;
import movie_api.demo.dto.PatchGenre;
import movie_api.demo.exception.InvalidPaginationInput;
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

    public Page<Genre> getAll(int page, int size)
    {
        if(page < 0 || size > 100 || size < 1)
            throw new InvalidPaginationInput("параметри пагінації виходять за дозволені межі (додатня сторінка та не більше 100 ентіті)");
        Pageable pageable = PageRequest.of(page, size);
        Page<Genre> genres = genreRepository.findAll(pageable);
        if(genres.isEmpty())
            throw new ResourceNotFoundException("Жанрів не знайдено");
        return genres;
    }

    public Optional<Genre> getGenreById(Long id)
    {
        if(id == null)
            return Optional.empty();
        return genreRepository.findById(id);
    }

    public Page<Movie> getMoviesOfGenre(Long id, int page, int size)
    {
        if(id == null)
            throw new ResourceNotFoundException("Не вказано айді");
        if(page < 0 || size > 100 || size < 1)
            throw new InvalidPaginationInput("параметри пагінації виходять за дозволені межі (додатня сторінка та не більше 100 ентіті)");
        Pageable pageable = PageRequest.of(page, size);
        return movieRepository.findByGenresId(id, pageable);
    }

    public Genre addGenre(CreateGenreDto genreDto)
    {
        if(genreDto == null)
            throw new ResourceNotFoundException("При створення жанру виникла помилка");
        Genre genre = new Genre();
        if(genreDto.getName() == null)
            throw new ResourceNotFoundException("імʼя не вказано");
        genre.setName(genreDto.getName());
        if(genreDto.getMoviesIds() != null)
        {
            for (Long id : genreDto.getMoviesIds()) {
                if(id == null)
                    continue;
                Movie movie = movieRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Фільму за заданим айді (" + id + ") не знайдено"));
                genre.addMovie(movie);
            }
        }
        return genreRepository.save(genre);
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