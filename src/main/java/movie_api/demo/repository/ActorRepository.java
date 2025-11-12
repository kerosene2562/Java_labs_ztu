package movie_api.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import movie_api.demo.model.Actor;

public interface ActorRepository extends JpaRepository<Actor, Long> {
    
}
