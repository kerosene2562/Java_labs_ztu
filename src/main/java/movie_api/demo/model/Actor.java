package movie_api.demo.model;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.Past;

@Entity
public class Actor {
    private @Id @GeneratedValue Long id;
    private String name;
    @Past(message = "birth date cant be in future")
    private LocalDate birthDate;
    private @ManyToMany(mappedBy = "actors") @JsonIgnoreProperties("actors") List<Movie> movies;

    public Actor() {}

    public Actor(Long id, String name, LocalDate birthDate, List<Movie> movies)
    {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.movies = movies;
    }

    public void setId(Long id)
    {
        this.id = id;
    }
    public Long getId()
    {
        return this.id;
    }

    public void setName(String name)
    {
        this.name = name;
    }
    public String getName()
    {
        return this.name;
    }

    public void setBirthDate(LocalDate birthDate)
    {
        this.birthDate = birthDate;
    }
    public LocalDate getBirthDate()
    {
        return this.birthDate;
    }

    public List<Movie> getMovies() 
    { 
        return this.movies; 
    }
    public void addMovie(Movie movie)
    {
        if(movie == null)
            return;
        if(!this.movies.contains(movie))
        {
            this.movies.add(movie);
            movie.addActor(this);
        }
    }
    public void setMovies(List<Movie> movies) 
    { 
        this.movies = movies; 
    }
    public void removeMovie(Movie movie)
    {
        this.movies.remove(movie);
    }

    @Override
    public String toString() {
        return "Actor: " + name + " birth date: " + birthDate;
    }
}
