package movie_api.demo.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import movie_api.demo.model.Actor;

public interface ActorRepository extends JpaRepository<Actor, Long> {
    List<Actor> findByNameContainingIgnoreCase(String name);
    Page<Actor> findByNameContainingIgnoreCase(String name, Pageable pageable);
    Page<Actor> findByMoviesId(Long id, Pageable pageable);
    List<Actor> findByMoviesId(Long id);
}
