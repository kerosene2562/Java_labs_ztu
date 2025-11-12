package movie_api.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Genre {
    @Id
    private int id;
    private String name;
}
