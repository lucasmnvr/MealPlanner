package com.mealplanner.app.controller;

import com.mealplanner.app.domain.User;
import com.mealplanner.app.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController
{
    private final UserService userService;
    public AuthController(UserService userService)
    {
        this.userService = userService;
    }
    @GetMapping("/register")
    public String showRegistrationForm(Model model)
    {
        model.addAttribute("user", new User());
        return "register";
    }
    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") User user)
    {
        try
        {
            userService.registerUser(user);
            return "redirect:/login?success";
        }
        catch (RuntimeException e)
        {
            return "redirect:/register?error";
        }
    }
    @GetMapping("/login")
    public String showLoginForm()
    {
        return "login";
    }
}
