package com.Notes.notes_app.controller;

import com.Notes.notes_app.models.User;
import com.Notes.notes_app.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class AuthController {
    @Autowired
     private AuthenticationManager manager;
    @Autowired
    private UserRepo repo;
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        repo.save(user);
        return "User registered successfully";
    }
    @PostMapping ("/login")
    public String loginUser(@RequestBody Map<String,String> request){
        UsernamePasswordAuthenticationToken token=
                new UsernamePasswordAuthenticationToken(
                        request.get("username"),
                        request.get("password")
                );
        manager.authenticate(token);
        return "Login Successfull (Session created)";
    }

}
