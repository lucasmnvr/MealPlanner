package com.mealplanner.app.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="objectives")
public class NutritionalObjective extends BaseEntity<Long>{
    private Integer calories;
    private Integer protein;
    private Integer carbs;
    private Integer fats;
    @OneToOne(mappedBy="nutritionalObjective")
    private User user;

    public NutritionalObjective() {}
    public NutritionalObjective(Integer calories, Integer protein, Integer carbs, Integer fats, User user, Long id) {
        super.setId(id);
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fats = fats;
        this.user = user;
    }
    public NutritionalObjective(Integer calories, Integer protein, Integer carbs, Integer fats, User user) {
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fats = fats;
        this.user = user;
    }
    public Long getId() { return super.getId(); }
    public void setId(Long id) { super.setId(id); }
    public Integer getCalories() { return calories; }
    public void setCalories(Integer calories) { this.calories = calories; }
    public Integer getProtein() { return protein; }
    public void setProtein(Integer protein) { this.protein = protein; }
    public Integer getCarbs() { return carbs; }
    public void setCarbs(Integer carbs) { this.carbs = carbs; }
    public Integer getFats() { return fats; }
    public void setFats(Integer fats) { this.fats = fats; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
