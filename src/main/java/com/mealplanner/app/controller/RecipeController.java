package com.mealplanner.app.controller;

import com.mealplanner.app.domain.Recipe;
import com.mealplanner.app.domain.User;
import com.mealplanner.app.repository.RecipeRepository;
import com.mealplanner.app.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.security.Principal;
import java.util.List;

@Controller
public class RecipeController
{
    private final RecipeRepository recipeRepository;
    private final UserRepository userRepository;
    public RecipeController(RecipeRepository recipeRepository, UserRepository userRepository)
    {
        this.recipeRepository = recipeRepository;
        this.userRepository = userRepository;
    }
    @GetMapping("/recipes")
    public String showMyRecipes(Principal principal, Model model)
    {
        User user=userRepository.findByUsername(principal.getName()).orElseThrow();
        List<Recipe> myRecipes=recipeRepository.findByAuthor(user);
        model.addAttribute("recipes",myRecipes);
        return "recipes";
    }
    @GetMapping("/recipes/new")
    public String showCreateRecipeForm(Model model)
    {
        model.addAttribute("recipe",new Recipe());
        return "create-recipe";
    }
    @PostMapping("/recipes/new")
    public String saveRecipe(@ModelAttribute("recipe") Recipe recipe, Principal principal)
    {
        User author=userRepository.findByUsername(principal.getName()).orElseThrow();
        recipe.setAuthor(author);
        recipeRepository.save(recipe);
        return "redirect:/recipes";
    }
}
