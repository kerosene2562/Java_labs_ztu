package movie_api.demo.model;

import java.sql.Time;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Movie {
    @Id
    private int id;
    private String name;
    private int releaseYear;
    private Time duration;
}