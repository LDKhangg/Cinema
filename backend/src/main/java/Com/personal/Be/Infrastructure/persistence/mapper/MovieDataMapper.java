package Com.personal.Be.Infrastructure.persistence.mapper;

import Com.personal.Be.Domain.model.movie.Movie;
import Com.personal.Be.Domain.model.movie.enums.MovieStatus;
import Com.personal.Be.Infrastructure.config.MapStructConfig;
import Com.personal.Be.Infrastructure.persistence.entity.MovieJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config= MapStructConfig.class)

public interface MovieDataMapper {

    default Movie toDomain(MovieJpaEntity entity){
        if(entity == null){
            return null;
        }
        Long id = entity.getId();

        String title = entity.getTitle();
        Integer duration = entity.getDurationMinutes();
        java.time.LocalDate releaseDate = entity.getReleaseDate();

        MovieStatus status = (entity.getStatus() != null)
                ? MovieStatus.valueOf(entity.getStatus())
                : MovieStatus.DRAFT;

        return Movie.restore(id, title, duration, releaseDate, status);
    }
    @Mapping(target = "status", expression = "java(movie.getStatus().name())")
    @Mapping(target = "isDeleted", expression = "java(!movie.getIsActive())")
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "lastModifiedDate", ignore = true)
    MovieJpaEntity toEntity(Movie movie);
}
