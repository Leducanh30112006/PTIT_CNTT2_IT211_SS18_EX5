package com.example.ptit_cntt2_it211_ss18_ex5.Service;

import com.example.ptit_cntt2_it211_ss18_ex5.model.dto.ReviewRequest;
import com.example.ptit_cntt2_it211_ss18_ex5.model.entity.Review;
import java.util.List;

public interface ReviewService {
    Review createReview(ReviewRequest reviewRequest, String email);
    List<Review> getReviewsByProductId(Long productId);
}
