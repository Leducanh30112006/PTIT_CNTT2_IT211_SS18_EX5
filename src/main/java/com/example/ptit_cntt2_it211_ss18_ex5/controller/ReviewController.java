package com.example.ptit_cntt2_it211_ss18_ex5.controller;

import com.example.ptit_cntt2_it211_ss18_ex5.model.dto.ReviewRequest;
import com.example.ptit_cntt2_it211_ss18_ex5.model.entity.Review;
import com.example.ptit_cntt2_it211_ss18_ex5.Service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    // 1. Khách hàng viết đánh giá (Chỉ quyền USER/CUSTOMER sau khi xác thực)
    @PostMapping("/reviews")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Review> createReview(@Valid @RequestBody ReviewRequest reviewRequest, Authentication authentication) {
        String email = authentication.getName();
        Review createdReview = reviewService.createReview(reviewRequest, email);
        return new ResponseEntity<>(createdReview, HttpStatus.CREATED);
    }

    // 2. Xem danh sách đánh giá của sản phẩm (Mọi đối tượng đều xem được - Công khai công cộng)
    @GetMapping("/products/{id}/reviews")
    public ResponseEntity<List<Review>> getProductReviews(@PathVariable Long id) {
        return ResponseEntity.ok(reviewService.getReviewsByProductId(id));
    }
}
