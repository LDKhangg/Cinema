package Com.personal.Be.Domain.model.movie;

import Com.personal.Be.Domain.model.movie.enums.MovieStatus;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
public class Movie {
     Long id;

     String title;
     String description;
     String director;
     String genre;

     LocalDate releaseDate;
     Integer durationMinutes;

     Boolean isActive;
     MovieStatus status;

     private Movie(String title , Integer durationMinutes,LocalDate releaseDate){
         this.title = title;
         this.durationMinutes = durationMinutes;
         this.releaseDate = releaseDate;
         this.status=MovieStatus.DRAFT;
     }
     public static Movie restore(Long id , String title , Integer durationMinutes,LocalDate releaseDate,MovieStatus status){
         Movie movie = new Movie(title,durationMinutes,releaseDate);
         movie.id = id;
         movie.status=status;
         return movie;
    }
    public static Movie Create(String title , Integer durationMinutes,LocalDate releaseDate){
         if(title==null||title.trim().isEmpty()) throw new IllegalArgumentException("Tên Phim Không được trống");
         if(durationMinutes<0) throw new IllegalArgumentException("Thời lượng phải >0");
         return new Movie(title,durationMinutes,releaseDate);

    }
    public void updateInfo(String newTitle,String newDesc){
         if(this.status==MovieStatus.SHOWING) throw new IllegalArgumentException("Không thể đổi tên phim đang chiếu");
         if(newTitle!=null&&!newTitle.trim().isBlank()) this.title=newTitle;
         this.description=newDesc;
    }
    public void release(){
        if (this.releaseDate.isAfter(LocalDate.now())) {
            this.status = MovieStatus.COMING_SOON;
            this.isActive = false;
        } else {
            this.status = MovieStatus.SHOWING;
            this.isActive = true;
        }
    }
    public void stopShowing(){
        this.status=MovieStatus.ENDED;
        this.isActive = false;
    }
}
