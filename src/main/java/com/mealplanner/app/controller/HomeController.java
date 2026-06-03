package com.mealplanner.app.controller;

import com.mealplanner.app.domain.Recipe;
import com.mealplanner.app.domain.User;
import com.mealplanner.app.repository.RecipeRepository;
import com.mealplanner.app.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;
import java.util.Set;
import java.util.List;

@Controller
public class HomeController
{
    private final UserRepository userRepository;
    private final RecipeRepository recipeRepository;
    public HomeController(UserRepository userRepository, RecipeRepository recipeRepository) {
        this.userRepository = userRepository;
        this.recipeRepository = recipeRepository;
    }
    @GetMapping("/")
    public String showFeed(Principal principal, Model model) {
        User currentUser = userRepository.findByUsername(principal.getName()).orElseThrow();
        Set<User> following = currentUser.getFollowing();

        List<Recipe> feedRecipes;
        if (following.isEmpty())
        {
            feedRecipes = recipeRepository.findByIsPublicTrue();
        }
        else
        {
            feedRecipes = recipeRepository.findByAuthorInAndIsPublicTrueOrderByCreatedAtDesc(following);
        }
        model.addAttribute("recipes", feedRecipes);
        model.addAttribute("currentUser", currentUser);
        return "index";
    }
}
