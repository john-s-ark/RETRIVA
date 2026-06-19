package com.retriva.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.retriva.project.entity.Login;
import com.retriva.project.repository.LoginRepository;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class LoginController {

    @Autowired
    private LoginRepository repo;

    // REGISTER
    @PostMapping("/register")
    public String register(@RequestBody Login login) {

        Login existingUser =
                repo.findByUsername(login.getUsername());

        if (existingUser != null) {
            return "Username already exists";
        }

        repo.save(login);

        return "User Registered Successfully";
    }

    // LOGIN
    @PostMapping("/login")
    public String login(@RequestBody Login login) {

        Login existingUser =
                repo.findByUsername(login.getUsername());

        if (existingUser == null) {
            return "User Not Found";
        }

        if (existingUser.getPassword()
                .equals(login.getPassword())) {

            return "Login Successful";
        }

        return "Invalid Password";
    }
}