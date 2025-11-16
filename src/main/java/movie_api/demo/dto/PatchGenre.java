package movie_api.demo.dto;

import java.util.List;

public class PatchGenre {
    public String name;
    public List<Long> addMovie;
    public List<Long> removeMovie;
}
