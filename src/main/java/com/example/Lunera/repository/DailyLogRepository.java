package com.example.Lunera.repository;
import com.example.Lunera.entity.DailyLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.Optional;

//dailylog is the entity, long is the type of the primary key
public interface DailyLogRepository extends JpaRepository<DailyLog, Long> {
    Optional<DailyLog> findByAccountIdAndDate(String accountId, LocalDate date);
}
