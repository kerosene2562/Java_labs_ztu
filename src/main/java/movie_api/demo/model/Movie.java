package movie_api.demo.model;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.Min;

@Entity
public class Movie {
    private @Id @GeneratedValue Long id;
    private String name;
    @Min(value = 1888, message = "release year cant be before 1888")
    private Integer releaseYear;
    private LocalTime duration;
    @ManyToMany
    @JoinTable(name = "movie_actor",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "actor_id"))
    @JsonIgnoreProperties("movies")
    private List<Actor> actors = new ArrayList<Actor>();

    @ManyToMany
    @JoinTable(name = "movie_genre",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "genre_id"))
    @JsonIgnoreProperties("movies")
    private List<Genre> genres = new ArrayList<Genre>();

    public Movie() {}

    public Movie(Long id, String name, Integer releaseYear, LocalTime duration, List<Actor> actors, List<Genre> genres) {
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

    public Integer getReleaseYear()
    {
        return this.releaseYear;
    }
    public void setReleaseYear(Integer year)
    {
        if(year > 1888)
            this.releaseYear = year;
    }

    public LocalTime getDuration()
    {
        return this.duration;
    }
    public void setDuration(LocalTime duration)
    {
        if(duration != null)
            this.duration = duration;
    }

    public List<Actor> getActors()
    {
        return this.actors;
    }
    public void addActor(Actor actor)
    {
        if(actor == null)
            return;
        if(!this.actors.contains(actor))
        {
            this.actors.add(actor);
            actor.addMovie(this);
        }
    }
    public void addActors(List<Actor> actors)
    {
        for (Actor actor : actors) {
            if(actor == null)
                continue;
            if(!this.actors.contains(actor))
            {
                this.actors.add(actor);
            actor.addMovie(this);
            }
        }
    }
    public void removeActor(Actor actor)
    {
        this.actors.remove(actor);
    }
    public void removeActors(List<Actor> actors)
    {
        for (Actor actor : actors) {
            this.actors.remove(actor);
            actor.removeMovie(this);
        }
    }

    public List<Genre> getGenres()
    {
        return this.genres;
    }
    public void addGenre(Genre genre)
    {
        if(genre == null)
            return;
        if(!this.genres.contains(genre))
        {
            this.genres.add(genre);
            genre.addMovie(this);
        }
    }
    public void addGenres(List<Genre> genres)
    {
        for (Genre genre : genres) {
            if(genre == null)
                continue;
            if(!this.genres.contains(genre))
            {
                this.genres.add(genre);
                genre.addMovie(this);
            }
        }
    }
    public void removeGenre(Genre genre)
    {
        this.genres.remove(genre);
    }
    public void removeGenres(List<Genre> genres)
    {
        for (Genre genre : genres) {
            this.genres.remove(genre);
            genre.removeMovie(this);
        }
    }
}