package movie_api.demo.dto;

import java.time.LocalTime;

public class MovieShortDto {
    private Long id;
    private String name;
    private int releaseYear;
    private LocalTime duration;

    public MovieShortDto() {}

    public MovieShortDto(Long id, String name, int releaseYear, LocalTime duration) {
        this.id = id;
        this.name = name;
        this.releaseYear = releaseYear;
        this.duration = duration;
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

    public LocalTime getDuration()
    {
        return this.duration;
    }
    public void setDuration(LocalTime duration)
    {
        if(duration != null)
            this.duration = duration;
    }
}
