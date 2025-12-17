package Com.personal.Be.Domain.repository;

import Com.personal.Be.Domain.model.movie.Movie;

import java.util.List;
import java.util.Optional;

public interface MovieRepository {
    Movie save(Movie movie);

    Optional<Movie> findById(Long id);

    List<Movie> findAll();
}
