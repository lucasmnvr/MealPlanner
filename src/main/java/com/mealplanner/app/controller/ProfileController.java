package com.mealplanner.app.controller;

import com.mealplanner.app.domain.User;
import com.mealplanner.app.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.security.Principal;
import java.util.List;

@Controller
public class ProfileController
{
    private final UserRepository userRepository;
    public ProfileController(UserRepository userRepository)
    {
        this.userRepository = userRepository;
    }
    @GetMapping("/users")
    public String discoverUsers(Principal principal, Model model)
    {
        List<User> allUsers = userRepository.findAll();
        allUsers.removeIf(u -> u.getUsername().equals(principal.getName()));
        model.addAttribute("users", allUsers);
        return "discover-users";
    }
    @GetMapping("/profile/{username}")
    public String showProfile(@PathVariable String username, Principal principal, Model model)
    {
        User currentUser = userRepository.findByUsername(principal.getName()).orElseThrow();
        User profileUser = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
        boolean isFollowing = currentUser.getFollowing().contains(profileUser);
        model.addAttribute("profileUser", profileUser);
        model.addAttribute("isFollowing", isFollowing);
        model.addAttribute("isMyProfile", currentUser.getUsername().equals(profileUser.getUsername()));
        return "profile";
    }
    @PostMapping("/profile/{username}/follow")
    public String toggleFollow(@PathVariable String username, Principal principal)
    {
        User currentUser = userRepository.findByUsername(principal.getName()).orElseThrow();
        User userToFollow = userRepository.findByUsername(username).orElseThrow();
        if (currentUser.getFollowing().contains(userToFollow))
        {
            currentUser.getFollowing().remove(userToFollow);
        }
        else
        {
            currentUser.getFollowing().add(userToFollow);
        }
        userRepository.save(currentUser);
        return "redirect:/profile/" + username;
    }
    @GetMapping("/profile")
    public String showMyProfile(Principal principal)
    {
        return "redirect:/profile/" + principal.getName();
    }
}