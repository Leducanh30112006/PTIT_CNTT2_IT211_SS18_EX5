package com.example.ptit_cntt2_it211_ss18_ex5.controller;


import com.example.ptit_cntt2_it211_ss18_ex5.Service.UserService;
import com.example.ptit_cntt2_it211_ss18_ex5.model.dto.JwtResponse;
import com.example.ptit_cntt2_it211_ss18_ex5.model.dto.LoginRequest;
import com.example.ptit_cntt2_it211_ss18_ex5.model.dto.RegisterRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@Valid @RequestBody RegisterRequest registerRequest) {
        String result = userService.register(registerRequest);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        JwtResponse jwtResponse = userService.login(loginRequest);
        return ResponseEntity.ok(jwtResponse);
    }
}