package com.mealplanner.app.domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
public class User extends BaseEntity<Long> {
    @Column(unique=true, nullable = false)
    private String username;
    @Column(unique = true, nullable = false)
    private String email;
    @Column(nullable = false)
    private String password;
    private boolean verified=false;
    @OneToOne(cascade=CascadeType.ALL)
    @JoinColumn(name="id_objective",referencedColumnName = "id")
    private NutritionalObjective nutritionalObjective;
    @OneToMany(mappedBy="author",cascade=CascadeType.ALL)
    private List<Recipe> recipes;
    @ManyToMany
    @JoinTable(
            name = "saved_recipes",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "recipe_id")
    )
    private List<Recipe> savedRecipes = new ArrayList<>();
    @ManyToMany
    @JoinTable(
            name = "user_follows",
            joinColumns = @JoinColumn(name = "follower_id"),
            inverseJoinColumns = @JoinColumn(name = "followed_id")
    )
    private java.util.Set<User> following = new java.util.HashSet<>();
    @ManyToMany(mappedBy = "following")
    private java.util.Set<User> followers = new java.util.HashSet<>();

    public User() {}
    public User(String username, String email, String password, NutritionalObjective nutritionalObjective) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.nutritionalObjective = nutritionalObjective;
    }
    public User(Long id, String username, String email, String password, NutritionalObjective nutritionalObjective) {
        super.setId(id);
        this.username = username;
        this.email = email;
        this.password = password;
        this.nutritionalObjective = nutritionalObjective;
    }
    public Long getId() { return super.getId(); }
    public void setId(Long id) { super.setId(id); }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public boolean isVerified() { return verified; }
    public void setVerified(boolean verified) { this.verified = verified; }
    public NutritionalObjective getNutritionalObjective() { return nutritionalObjective; }
    public void setNutritionalObjective(NutritionalObjective nutritionalObjective) { this.nutritionalObjective = nutritionalObjective; }
    public List<Recipe> getSavedRecipes() { return savedRecipes; }
    public void setSavedRecipes(List<Recipe> savedRecipes) { this.savedRecipes = savedRecipes; }
    public java.util.Set<User> getFollowing() { return following; }
    public void setFollowing(java.util.Set<User> following) { this.following = following; }
    public java.util.Set<User> getFollowers() { return followers; }
    public void setFollowers(java.util.Set<User> followers) { this.followers = followers; }
    public List<Recipe> getRecipes() { return recipes; }
    public void setRecipes(List<Recipe> recipes) { this.recipes = recipes; }
}