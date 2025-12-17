package Com.personal.Be.Application.mapper;

import Com.personal.Be.Domain.model.movie.Movie;
import Com.personal.Be.Presentation.dto.request.MovieRequest;
import Com.personal.Be.Presentation.dto.response.MovieResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel="spring")
public interface MovieDtoMapper {
    Movie toDomain(MovieRequest request);
    MovieResponse toResponse(Movie domain);
}
