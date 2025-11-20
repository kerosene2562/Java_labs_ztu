package movie_api.demo.dto;

import java.time.LocalTime;
import java.util.List;

import io.micrometer.common.lang.NonNull;

public class CreateMovieDto {
    @NonNull
    private String name;
    @NonNull
    private int releaseYear;
    @NonNull
    private LocalTime duration;
    private List<Long> actorsIds;
    @NonNull
    private List<Long> genresIds;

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
        this.releaseYear = year;
    }

    public LocalTime getDuration()
    {
        return this.duration;
    }
    public void setDuration(LocalTime duration)
    {
        this.duration = duration;
    }

    public List<Long> getActorsIds()
    {
        return this.actorsIds;
    }
    public void setActorsIds(List<Long> actorsIds)
    {
        this.actorsIds = actorsIds;
    }

    public List<Long> getGenresIds()
    {
        return this.genresIds;
    }
    public void setGenresIds(List<Long> genresIds)
    {
        this.genresIds = genresIds;
    }
}
