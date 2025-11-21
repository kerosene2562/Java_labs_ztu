package movie_api.demo.dto;

import java.time.LocalDate;

public class ActorShortDto {
    private Long id;
    private String name;
    private LocalDate birthDate;

    public ActorShortDto() { }

    public ActorShortDto(Long id, String name, LocalDate birthDate)
    {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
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
}
