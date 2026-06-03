package com.mealplanner.app.repository;

import com.mealplanner.app.domain.Recipe;
import com.mealplanner.app.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long>
{
    List<Recipe> findByAuthor(User author);
    List<Recipe> findByIsPublicTrue();
    List<Recipe> findByAuthorInAndIsPublicTrueOrderByCreatedAtDesc(Collection<User> authors);
}