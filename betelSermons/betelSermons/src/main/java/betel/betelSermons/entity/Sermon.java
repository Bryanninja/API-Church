package betel.betelSermons.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "sermons")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Sermon {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private LocalDate date;
    @Lob
    @Column(columnDefinition = "TEXT")
    private String summary;
    private String imageUrl;
    private String videoUrl;
}
