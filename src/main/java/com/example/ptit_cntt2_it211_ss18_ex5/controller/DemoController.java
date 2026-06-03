package com.example.ptit_cntt2_it211_ss18_ex5.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/milktea")
public class DemoController {

    @GetMapping("/menu")
    public ResponseEntity<String> getMenu() {
        return ResponseEntity.ok("Xem menu trà sữa: 1. Trà sữa trân châu hoàng kim, 2. Trà sữa Matcha");
    }
}
