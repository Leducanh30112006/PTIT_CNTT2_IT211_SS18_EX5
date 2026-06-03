package com.example.ptit_cntt2_it211_ss18_ex5.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JwtResponse {
    private String accessToken;
    private String refreshToken;
    private final String type = "Bearer";
}
