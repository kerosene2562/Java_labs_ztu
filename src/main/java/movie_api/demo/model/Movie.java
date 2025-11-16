package movie_api.demo.model;

import java.time.Duration;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

@Entity
public class Movie {
    private @Id @GeneratedValue Long id;
    private String name;
    private int releaseYear;
    private Duration duration;
    @ManyToMany
    @JoinTable(name = "movie_actor",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "actor_id"))
    @JsonIgnoreProperties("movies")
    private List<Actor> actors;

    @ManyToMany
    @JoinTable(name = "movie_genre",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "genre_id"))
    @JsonIgnoreProperties("movies")
    private List<Genre> genres;

    public Movie() {}

    public Movie(Long id, String name, int releaseYear, Duration duration, List<Actor> actors, List<Genre> genres) {
        this.id = id;
        this.name = name;
        this.releaseYear = releaseYear;
        this.duration = duration;
        this.actors = actors;
        this.genres = genres;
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

    public int getReleaseYear()
    {
        return this.releaseYear;
    }
    public void setReleaseYear(int year)
    {
        if(year > 1888)
            this.releaseYear = year;
    }

    public Duration getDuration()
    {
        return this.duration;
    }
    public void setDuration(Duration duration)
    {
        if(duration != null && !duration.isNegative() && !duration.isZero())
            this.duration = duration;
    }

    public List<Actor> getActors()
    {
        return this.actors;
    }
    public void addActors(List<Actor> actors)
    {
        for (Actor actor : actors) {
            this.actors.add(actor);
            actor.addMovie(this);
        }
    }

    public List<Genre> getGenres()
    {
        return this.genres;
    }
    public void addGenre(Genre genre)
    {
        this.genres.add(genre);
    }
    public void removeGenre(Genre genre)
    {
        this.genres.remove(genre);
    }
}