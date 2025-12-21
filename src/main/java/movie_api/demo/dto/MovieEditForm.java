package movie_api.demo.dto;

/**
 * Form-backing bean for Thymeleaf edit page.
 * Keeping it separate from the JPA entity helps avoid binding pitfalls.
 */
public class MovieEditForm {
    private Long id;
    private String name;
    private Integer releaseYear;

    /**
     * Duration in HH:mm or HH:mm:ss (parsed in the service).
     */
    private String duration;

    public MovieEditForm() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }
}
