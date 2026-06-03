package com.mealplanner.app.domain;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "daily_logs")
public class DailyLog extends BaseEntity<Long>
{
    @Column(nullable = false)
    private LocalDate date;
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    @ManyToMany
    @JoinTable(
            name = "daily_log_recipes",
            joinColumns = @JoinColumn(name = "log_id"),
            inverseJoinColumns = @JoinColumn(name = "recipe_id")
    )
    private List<Recipe> consumedRecipes = new ArrayList<>();

    public DailyLog() {}
    public DailyLog(LocalDate date, User user)
    {
        this.date = date;
        this.user = user;
    }

    public int getTotalCalories() {
        return consumedRecipes.stream().mapToInt(Recipe::getCalories).sum();
    }
    public int getTotalProtein() {
        return consumedRecipes.stream().mapToInt(Recipe::getProtein).sum();
    }
    public int getTotalCarbs() {
        return consumedRecipes.stream().mapToInt(Recipe::getCarbs).sum();
    }
    public int getTotalFats() {
        return consumedRecipes.stream().mapToInt(Recipe::getFats).sum();
    }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public List<Recipe> getConsumedRecipes() { return consumedRecipes; }
    public void setConsumedRecipes(List<Recipe> consumedRecipes) { this.consumedRecipes = consumedRecipes; }
}
