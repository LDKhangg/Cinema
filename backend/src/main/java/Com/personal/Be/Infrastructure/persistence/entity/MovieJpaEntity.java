package Com.personal.Be.Infrastructure.persistence.entity;

import Com.personal.Be.Domain.model.movie.Movie;
import Com.personal.Be.Infrastructure.persistence.BaseJpaEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name="movies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovieJpaEntity extends BaseJpaEntity<Long> {

    @Column(nullable=false)
    private String title;

    @Column(columnDefinition="TEXT")
    private String description;

    private Integer durationMinutes;
    private LocalDate releaseDate;

    @Enumerated(EnumType.STRING)
    private String status;


}
