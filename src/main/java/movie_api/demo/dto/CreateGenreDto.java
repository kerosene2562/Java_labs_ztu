package movie_api.demo.dto;

import java.util.ArrayList;
import java.util.List;

import jakarta.validation.constraints.NotBlank;

public class CreateGenreDto {
    @NotBlank(message = "Назва жанру не вказаан")
    private String name;
    private List<Long> moviesIds = new ArrayList<>();

    public String getName()
    {
        return this.name;
    }
    public void setName(String name)
    {
        this.name = name;
    }

    public List<Long> getMoviesIds()
    {
        return this.moviesIds;
    }
    public void setMoviesIds(List<Long> movies)
    {
        this.moviesIds = movies;
    }
}
