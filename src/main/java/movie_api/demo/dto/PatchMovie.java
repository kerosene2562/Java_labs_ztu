package movie_api.demo.dto;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class PatchMovie {
    private String name;
    private Integer releaseYear;
    private LocalTime duration;
    private List<Long> addActors = new ArrayList<Long>();
    private List<Long> removeActors = new ArrayList<Long>();
    private List<Long> addGenres = new ArrayList<Long>();
    private List<Long> removeGenres = new ArrayList<Long>();

    public PatchMovie() {}

    public PatchMovie(String name, Integer releaseYear, LocalTime duration, List<Long> addActors, List<Long> removeActors, List<Long> addGenres, List<Long> removeGenres) {
        this.name = name;
        this.releaseYear = releaseYear;
        this.duration = duration;
        this.addActors = addActors;
        this.removeActors = removeActors;
        this.addGenres = addGenres;
        this.removeGenres = removeGenres;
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

    public List<Long> getAddActors()
    {
        return this.addActors;
    }
    public void setAddActors(List<Long> actors)
    {
        this.addActors = actors;
    }
    public List<Long> getRemoveActors()
    {
        return this.removeActors;
    }
    public void setRemoveActors(List<Long> actors)
    {
        this.removeActors = actors;
    }

    public List<Long> getAddGenres()
    {
        return this.addGenres;
    }
    public void setAddGenres(List<Long> genres)
    {
        this.addGenres = genres;
    }
    public List<Long> getRemoveGenres()
    {
        return this.removeGenres;
    }
    public void setRemoveGenre(List<Long> genres)
    {
        this.removeGenres = genres;
    }
}
