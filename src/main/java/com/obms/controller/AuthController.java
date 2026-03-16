package com.obms.controller;

import com.obms.model.AppUser;
import com.obms.model.Role;
import com.obms.repository.AppUserRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("form", new RegisterForm());
        return "register";
    }

    @PostMapping("/register")
    public String registerSubmit(@Valid @ModelAttribute("form") RegisterForm form,
                                 BindingResult result,
                                 RedirectAttributes redirectAttributes) {
        if (form.username == null || form.username.isBlank()) {
            result.rejectValue("username", "username.blank", "Username is required");
        }
        if (form.email == null || form.email.isBlank()) {
            result.rejectValue("email", "email.blank", "Email is required");
        }
        if (form.password == null || form.password.length() < 6) {
            result.rejectValue("password", "password.short", "Password should be at least 6 characters");
        }

        if (form.getUsername() != null && appUserRepository.existsByUsername(form.getUsername())) {
            result.rejectValue("username", "username.exists", "Username already exists");
        }
        if (form.getEmail() != null && appUserRepository.existsByEmail(form.getEmail())) {
            result.rejectValue("email", "email.exists", "Email already exists");
        }

        if (result.hasErrors()) {
            return "register";
        }

        AppUser user = new AppUser();
        user.setUsername(form.getUsername().trim());
        user.setEmail(form.getEmail().trim());
        user.setPassword(passwordEncoder.encode(form.getPassword()));
        user.setRole(Role.CUSTOMER);
        appUserRepository.save(user);

        redirectAttributes.addFlashAttribute("success", "Registration successful. Please sign in.");
        return "redirect:/login";
    }

    public static class RegisterForm {
        @NotBlank
        @Size(min = 3, max = 50)
        private String username;

        @NotBlank
        @Email
        private String email;

        @NotBlank
        @Size(min = 6, max = 100)
        private String password;

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }
}
