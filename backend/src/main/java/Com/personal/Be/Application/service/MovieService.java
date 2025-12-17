package Com.personal.Be.Application.service;

import Com.personal.Be.Domain.model.movie.Movie;
import Com.personal.Be.Domain.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;

    public Movie createMovie(String title , Integer durationMinutes, LocalDate releaseDate) {
        Movie newMovie = Movie.Create(title, durationMinutes, releaseDate);
        return movieRepository.save(newMovie);
    }
    @Transactional
    public Movie updateMovieInfo(Long id, String newTitle, String newDescription) {

        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy phim"));

        movie.updateInfo(newTitle, newDescription);

        return movieRepository.save(movie);
    }

    public Movie getMovieById(Long id) {
        return null;
    }

    @Transactional
    public void releaseMovie(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Phim không tồn tại"));

        movie.release();

        movieRepository.save(movie);
    }

    @Transactional
    public void stopShowingMovie(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Phim không tồn tại"));

        movie.stopShowing();

        movieRepository.save(movie);
    }
}
