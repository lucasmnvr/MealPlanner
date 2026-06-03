package com.mealplanner.app.repository;

import com.mealplanner.app.domain.DailyLog;
import com.mealplanner.app.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface DailyLogRepository extends JpaRepository<DailyLog, Long>
{
    Optional<DailyLog> findByUserAndDate(User user, LocalDate date);
}
