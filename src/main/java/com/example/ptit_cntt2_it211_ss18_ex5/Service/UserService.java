package com.example.ptit_cntt2_it211_ss18_ex5.Service;


import com.example.ptit_cntt2_it211_ss18_ex5.model.dto.JwtResponse;
import com.example.ptit_cntt2_it211_ss18_ex5.model.dto.LoginRequest;
import com.example.ptit_cntt2_it211_ss18_ex5.model.dto.RegisterRequest;

public interface UserService {
    String register(RegisterRequest registerRequest);
    JwtResponse login(LoginRequest loginRequest);
}