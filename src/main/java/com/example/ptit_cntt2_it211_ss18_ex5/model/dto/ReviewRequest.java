package com.example.ptit_cntt2_it211_ss18_ex5.model.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ReviewRequest {
    @NotNull
    private Long productId;
    
    @NotNull
    @Min(1) @Max(5)
    private Integer rating;
    
    private String comment;
}
