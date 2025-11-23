package movie_api.demo.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Genre {
    private @Id @GeneratedValue Long id;
    private String name;
    @ManyToMany(mappedBy = "genres")
    @JsonIgnoreProperties("genres")
    private List<Movie> movies = new ArrayList<>();

    public Genre() { }

    public Genre(Long id, String name, List<Movie> movies)
    {
        this.id = id;
        this.name = name;
        this.movies = movies;
    }

    public Long getId()
    {
        return this.id;
    }

    public String getName()
    {
        return this.name;
    }
    public void setName(String name)
    {
        this.name = name;
    }

    public List<Movie> getMovies()
    {
        return this.movies;
    }
    public void setMovies(List<Movie> movies)
    {
        this.movies = movies;
    }
    public void addMovie(Movie movie)
    {
        if(movie == null)
            return;
        if(!this.movies.contains(movie))
        {
            this.movies.add(movie);
            if(!movie.getGenres().contains(this))
                movie.addGenre(this);
        }
    }
    public void addMovies(List<Movie> movies)
    {
        for (Movie movie : movies) {
            if(movie == null)
                continue;
            if(!this.movies.contains(movie))
            {
                this.movies.add(movie);
                if(!movie.getGenres().contains(this))
                    movie.addGenre(this);
            }
        }
    }
    public void removeMovie(Movie movie)
    {
        this.movies.remove(movie);
        movie.removeGenre(this);
    }
    public void removeMovies(List<Movie> movies)
    {
        for (Movie movie : movies) {
            this.movies.remove(movie);
            movie.removeGenre(this);
        }
    }
}
