package movie_api.demo.dto;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateMovieDto {
    @NotBlank(message = "Назва фільму не вказана")
    private String name;
    @NotNull(message = "Рік виходу null")
    private int releaseYear;
    @NotNull(message = "Тривалість фільму null")
    private LocalTime duration;
    private List<Long> actorsIds = new ArrayList<>();
    @NotNull(message = "Фільм не може не мати жарнів")
    private List<Long> genresIds = new ArrayList<>();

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
