package movie_api.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import movie_api.demo.model.Genre;
import movie_api.demo.repository.GenreRepository;

@Service
public class GenreService {
    public GenreRepository genreRepository;

    public GenreService(GenreRepository genreRepository)
    {
        this.genreRepository = genreRepository;
    }

    public List<Genre> getAll()
    {
        return genreRepository.findAll();
    }

    public Genre addGenre(Genre genre)
    {
        if(genre == null)
            return null;
        return genreRepository.save(genre);
    }
}