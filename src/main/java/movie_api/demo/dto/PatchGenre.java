package movie_api.demo.dto;

import java.util.ArrayList;
import java.util.List;

public class PatchGenre {
    public String name;
    public List<Long> addMovie = new ArrayList<>();
    public List<Long> removeMovie = new ArrayList<>();
}
