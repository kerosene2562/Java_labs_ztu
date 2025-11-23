package movie_api.demo.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import movie_api.demo.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    Page<Movie> findByGenresId(Long genreId, Pageable pageable);
    List<Movie> findByGenresId(Long genreId);
    List<Movie> findByActorsId(Long actorId);
    Page<Movie> findByActorsId(Long actorId, Pageable pageable);
    List<Movie> findByNameContainsIgnoreCase(String name);
    Page<Movie> findByNameContainsIgnoreCase(String name, Pageable pageable);
    Page<Movie> findByReleaseYear(Integer year, Pageable pageable);
    
}
