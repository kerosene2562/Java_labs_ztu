package movie_api.demo.model;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Actor {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private Date birthDate;

    public Actor() {}

    public Actor(Long id, String name, Date birthDate)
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

    public void setBirthDate(Date birthDate)
    {
        this.birthDate = birthDate;
    }
    public Date getBirthDate()
    {
        return this.birthDate;
    }

    @Override
    public String toString() {
        return "Actor: " + name + " birth date: " + birthDate;
    }
}
