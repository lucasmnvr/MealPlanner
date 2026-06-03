package com.mealplanner.app.controller;

import com.mealplanner.app.domain.NutritionalObjective;
import com.mealplanner.app.domain.User;
import com.mealplanner.app.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.security.Principal;

@Controller
public class ObjectiveController
{
    private final UserRepository userRepository;
    public ObjectiveController(UserRepository userRepository)
    {
        this.userRepository = userRepository;
    }
    @GetMapping("/objective")
    public String showObjective(Principal principal, Model model)
    {
        User user=userRepository.findByUsername(principal.getName()).orElseThrow();
        NutritionalObjective nutritionalObjective=user.getNutritionalObjective();
        if (nutritionalObjective==null)
        {
            nutritionalObjective=new NutritionalObjective();
        }
        model.addAttribute("objective",nutritionalObjective);
        return "objective";
    }
    @PostMapping("/objective")
    public String saveObjective(@ModelAttribute("objective") NutritionalObjective newObjective, Principal principal)
    {
        User user=userRepository.findByUsername(principal.getName()).orElseThrow();
        NutritionalObjective currentObjective=user.getNutritionalObjective();
        if (currentObjective!=null)
        {
            currentObjective.setCalories(newObjective.getCalories());
            currentObjective.setProtein(newObjective.getProtein());
            currentObjective.setCarbs(newObjective.getCarbs());
            currentObjective.setFats(newObjective.getFats());
        }
        else
        {
            newObjective.setUser(user);
            user.setNutritionalObjective(newObjective);
        }
        userRepository.save(user);
        return "redirect:/objective?success";
    }
}
