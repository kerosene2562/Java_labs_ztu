package movie_api.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import movie_api.demo.model.Genre;

public interface GenreRepository extends JpaRepository<Genre, Long> {

    
} 