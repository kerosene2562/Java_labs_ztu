package movie_api.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import movie_api.demo.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    
}
