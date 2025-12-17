package Com.personal.Be.Domain.model.showTime;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@FieldDefaults(level = AccessLevel.PRIVATE)
public class ShowTime {
    Long id;
    Long movieId;
    Long cinemaHallId;
    LocalDateTime startTime;
    LocalDateTime endTime;
}
