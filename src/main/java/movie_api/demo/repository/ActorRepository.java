package movie_api.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import movie_api.demo.model.Actor;

public interface ActorRepository extends JpaRepository<Actor, Long> {
    List<Actor> findByNameContaining(String name);
    List<Actor> findByMoviesId(Long id);
}
