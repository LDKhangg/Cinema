package Com.personal.Be.Infrastructure.persistence.repository.impl;

import Com.personal.Be.Domain.model.movie.Movie;
import Com.personal.Be.Domain.repository.MovieRepository;
import Com.personal.Be.Infrastructure.persistence.entity.MovieJpaEntity;
import Com.personal.Be.Infrastructure.persistence.mapper.MovieDataMapper;
import Com.personal.Be.Infrastructure.persistence.repository.JpaMovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class MovieRepositoryImpl implements MovieRepository {

    private final MovieDataMapper mapper;
    private final JpaMovieRepository jpaMovieRepository;

    @Override
    public Movie save(Movie movie) {
        MovieJpaEntity entity = mapper.toEntity(movie);
        MovieJpaEntity savedMovie = jpaMovieRepository.save(entity);
        return mapper.toDomain(savedMovie);
    }

    @Override
    public Optional<Movie> findById(Long id) {
        return jpaMovieRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Movie> findAll() {
        return List.of();
    }
}
