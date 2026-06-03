package com.mealplanner.app.repository;

import com.mealplanner.app.domain.NutritionalObjective;
import com.mealplanner.app.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NutritionalObjectiveRepository extends JpaRepository<NutritionalObjective, Long>
{
    Optional<NutritionalObjective> findByUser(User user);
}