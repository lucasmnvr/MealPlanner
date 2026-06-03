package com.mealplanner.app.controller;

import com.mealplanner.app.domain.DailyLog;
import com.mealplanner.app.domain.Recipe;
import com.mealplanner.app.domain.User;
import com.mealplanner.app.repository.DailyLogRepository;
import com.mealplanner.app.repository.RecipeRepository;
import com.mealplanner.app.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/calendar")
public class CalendarController
{
    private final DailyLogRepository dailyLogRepository;
    private final UserRepository userRepository;
    private final RecipeRepository recipeRepository;
    public CalendarController(DailyLogRepository dailyLogRepository, UserRepository userRepository, RecipeRepository recipeRepository)
    {
        this.dailyLogRepository = dailyLogRepository;
        this.userRepository = userRepository;
        this.recipeRepository = recipeRepository;
    }
    @GetMapping
    public String showCalendar()
    {
        return "calendar";
    }
    @GetMapping("/{date}")
    public String showDayDetails(@PathVariable String date, Principal principal, Model model)
    {
        User user = userRepository.findByUsername(principal.getName()).orElseThrow();
        LocalDate localDate = LocalDate.parse(date);
        DailyLog dailyLog = dailyLogRepository.findByUserAndDate(user, localDate).orElse(new DailyLog(localDate, user));
        model.addAttribute("dailyLog", dailyLog);
        model.addAttribute("selectedDate", localDate);
        List<Recipe> availableRecipes = user.getSavedRecipes();
        if(availableRecipes.isEmpty())
        {
            availableRecipes = recipeRepository.findByAuthor(user);
        }
        model.addAttribute("availableRecipes", availableRecipes);
        return "day-details";
    }
    @PostMapping("/{date}/addRecipe")
    public String addRecipeToDay(@PathVariable String date, @RequestParam Long recipeId, Principal principal)
    {
        User user = userRepository.findByUsername(principal.getName()).orElseThrow();
        LocalDate localDate = LocalDate.parse(date);
        Recipe recipe = recipeRepository.findById(recipeId).orElseThrow();
        DailyLog dailyLog = dailyLogRepository.findByUserAndDate(user, localDate).orElse(new DailyLog(localDate, user));
        dailyLog.getConsumedRecipes().add(recipe);
        dailyLogRepository.save(dailyLog);
        return "redirect:/calendar/" + date;
    }
}