package movie_api.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import movie_api.demo.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    List<Movie> findByGenresId(Long genreId);
    List<Movie> findByActorsId(Long actorId);
    List<Movie> findByNameContains(String name);
}
