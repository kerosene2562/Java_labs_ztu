package movie_api.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import movie_api.demo.dto.PatchGenre;
import movie_api.demo.exception.ResourceIsRelated;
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
        return genreRepository.findAll();
    }

    public Genre getGenreById(Long id)
    {
        if(id == null)
            return null;
        return genreRepository.findById(id).get();
    }

    public List<Movie> getMoviesOfGenre(Long id)
    {
        if(id == null)
            return null;
        return genreRepository.findById(id).get().getMovies();
    }

    public Genre addGenre(Genre genre)
    {
        if(genre == null)
            return null;

        Genre savedGenre = genreRepository.save(genre);

        List<Long> ids = genre.getMovies().stream().map(Movie::getId).toList();

        if(ids == null)
            return null;
        List<Movie> movies = movieRepository.findAllById(ids);

        for (Movie movie : movies) {
            movie.addGenre(savedGenre);
        }
        movieRepository.saveAll(movies);
        
        return savedGenre;
    }

    public boolean deleteGenre(Long id, Boolean force)
    {
        if(id == null)
            return false;
        try
        {
            Genre deleteGenre = genreRepository.findById(id).get();
            if(deleteGenre == null)
                return false;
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
            return true;
        }
        catch(Exception e)
        {
            System.err.println(e);
            return false;
        }
        
    }

    public Genre patchGenre(Long id,PatchGenre patchGenre)
    {
        String newName = patchGenre.name;
        List<Movie> addMovies = null;
        if(patchGenre.addMovie != null && !patchGenre.addMovie.isEmpty())
            addMovies = movieRepository.findAllById(patchGenre.addMovie);
        List<Movie> removeMovies = null;
        if(patchGenre.removeMovie != null && !patchGenre.removeMovie.isEmpty())
            removeMovies = movieRepository.findAllById(patchGenre.removeMovie);
        if(id == null)
            return null;
        Genre genre = genreRepository.findById(id).get();
        if(genre == null)
            return null;
        
        if(newName != null)
            genre.setName(newName);
        
        if(addMovies != null)
        {
            genre.addMovies(addMovies);
            movieRepository.saveAll(addMovies);
        }
        
        if(removeMovies != null)
        {
            genre.removeMovies(removeMovies);
            movieRepository.saveAll(removeMovies);
        }
            
        return genreRepository.save(genre);
    }
}