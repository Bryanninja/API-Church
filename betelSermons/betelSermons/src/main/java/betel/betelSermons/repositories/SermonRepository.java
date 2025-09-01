package betel.betelSermons.repositories;

import betel.betelSermons.entity.Sermon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface SermonRepository extends JpaRepository< Sermon, Long> {
    List<Sermon> findByDateBetween(LocalDate start, LocalDate end);
}
