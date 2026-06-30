package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class Controller_demo_1 {

    @GetMapping("/signup")
    public String signup() {
        return "Signup";
    }

    @GetMapping(value = {"/login", "/"})
    public String login() {
        return "Login";
    }

    @PostMapping("/saveUser")
    public String saveUser(String firstName,
                           String lastName,
                           String email,
                           String password,
                           Model model) {

        boolean isError = false;

        String alphaRegEx = "^[A-Za-z]+$";
        String emailRegEx = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        // 1. Required Validation

        if (firstName == null || firstName.trim().isEmpty()) {
            model.addAttribute("firstNameError", "First name is required");
            isError = true;
        }

        if (lastName == null || lastName.trim().isEmpty()) {
            model.addAttribute("lastNameError", "Last name is required");
            isError = true;
        }

        if (email == null || email.trim().isEmpty()) {
            model.addAttribute("emailError", "Email is required");
            isError = true;
        }

        if (password == null || password.trim().isEmpty()) {
            model.addAttribute("passwordError", "Password is required");
            isError = true;
        }

        // 2. Format / Regex Validation

        if (firstName != null && !firstName.trim().isEmpty()
                && !firstName.matches(alphaRegEx)) {

            model.addAttribute("firstNameError",
                    "First name should contain only alphabets");
            isError = true;
        }

        if (lastName != null && !lastName.trim().isEmpty()
                && !lastName.matches(alphaRegEx)) {

            model.addAttribute("lastNameError",
                    "Last name should contain only alphabets");
            isError = true;
        }

        if (email != null && !email.trim().isEmpty()
                && !email.matches(emailRegEx)) {

            model.addAttribute("emailError",
                    "Please enter a valid email");
            isError = true;
        }

        // 3. Password Strength Validation

        if (password != null && !password.trim().isEmpty()) {

            if (password.length() < 8) {
                model.addAttribute("passwordError",
                        "Password must be at least 8 characters long");
                isError = true;
            }

            if (!password.matches(".*[A-Z].*")
                    || !password.matches(".*[a-z].*")
                    || !password.matches(".*[0-9].*")
                    || !password.matches(".*[!@#$%^&*()].*")) {

                model.addAttribute("passwordError",
                        "Password must contain uppercase, lowercase, number and special character");
                isError = true;
            }
        }

        if (isError) {
            return "Signup";
        }

        System.out.println(firstName);
        System.out.println(lastName);
        System.out.println(email);
        System.out.println(password);
        System.out.println("User saved successfully");

        return "Login";
    }
}