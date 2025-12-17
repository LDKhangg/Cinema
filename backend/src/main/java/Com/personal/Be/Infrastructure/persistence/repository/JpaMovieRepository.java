package Com.personal.Be.Infrastructure.persistence.repository;

import Com.personal.Be.Infrastructure.persistence.entity.MovieJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaMovieRepository extends JpaRepository<MovieJpaEntity, Long> {
}
