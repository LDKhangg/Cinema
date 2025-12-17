package Com.personal.Be.Presentation.dto.response;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;


@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MovieResponse {
     Long id;
     String title;
     String description;
     Integer durationMinutes;
     LocalDate releaseDate;
}
