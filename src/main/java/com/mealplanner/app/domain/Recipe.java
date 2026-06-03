package com.mealplanner.app.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="recipes")
public class Recipe extends BaseEntity<Long>{
    @Column(nullable=false)
    private String title;
    @Column(columnDefinition = "TEXT")
    private String description;
    private Integer calories;
    private Integer protein;
    private Integer carbs;
    private Integer fats;
    private boolean isPublic=false;
    @ManyToOne
    @JoinColumn(name="id_user",nullable = false)
    private User author;
    private String imageUrl;
    @Column(updatable = false)
    @org.hibernate.annotations.CreationTimestamp
    private LocalDateTime createdAt;

    public Recipe() {}
    public Recipe(String title, String description, Integer calories, Integer protein, Integer carbs, Integer fats, boolean isPublic, User author, Long id) {
        super.setId(id);
        this.title = title;
        this.description = description;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fats = fats;
        this.isPublic = isPublic;
        this.author = author;
    }
    public Recipe(String title, String description, Integer calories, Integer protein, Integer carbs, Integer fats, boolean isPublic, User author) {
        this.title = title;
        this.description = description;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fats = fats;
        this.isPublic = isPublic;
        this.author = author;
    }
    public Long getId() { return super.getId(); }
    public void setId(Long id) { super.setId(id); }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getCalories() { return calories; }
    public void setCalories(Integer calories) { this.calories = calories; }
    public Integer getProtein() { return protein; }
    public void setProtein(Integer protein) { this.protein = protein; }
    public Integer getCarbs() { return carbs; }
    public void setCarbs(Integer carbs) { this.carbs = carbs; }
    public Integer getFats() { return fats; }
    public void setFats(Integer fats) { this.fats = fats; }
    public boolean isPublic() { return isPublic; }
    public void setPublic(boolean isPublic) { this.isPublic = isPublic; }
    public User getAuthor() { return author; }
    public void setAuthor(User author) { this.author = author; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
