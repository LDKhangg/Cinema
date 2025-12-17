package Com.personal.Be.Presentation.controller;

import Com.personal.Be.Application.mapper.MovieDtoMapper;
import Com.personal.Be.Application.service.MovieService;
import Com.personal.Be.Domain.model.movie.Movie;
import Com.personal.Be.Presentation.dto.request.MovieRequest;
import Com.personal.Be.Presentation.dto.response.MovieResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/movies")
@RequiredArgsConstructor
public class MovieController {
    private final MovieService movieService;
    private final MovieDtoMapper dtoMapper;
    @PostMapping
    public ResponseEntity<MovieResponse> createMovie(@RequestBody MovieRequest request) {
        // 1. Convert Request -> Domain
        Movie movieDomain = dtoMapper.toDomain(request);

        Movie savedMovie = movieService.createMovie(movieDomain.getTitle(), movieDomain.getDurationMinutes(), movieDomain.getReleaseDate());

        // 3. Convert Domain -> Response
        return ResponseEntity.ok(dtoMapper.toResponse(savedMovie));
    }


}
