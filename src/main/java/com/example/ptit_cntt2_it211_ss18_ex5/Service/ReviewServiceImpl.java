package com.example.ptit_cntt2_it211_ss18_ex5.Service;

import com.example.ptit_cntt2_it211_ss18_ex5.model.dto.ReviewRequest;
import com.example.ptit_cntt2_it211_ss18_ex5.model.entity.Product;
import com.example.ptit_cntt2_it211_ss18_ex5.model.entity.Review;
import com.example.ptit_cntt2_it211_ss18_ex5.model.entity.User;
import com.example.ptit_cntt2_it211_ss18_ex5.repository.OrderRepository;
import com.example.ptit_cntt2_it211_ss18_ex5.repository.ProductRepository;
import com.example.ptit_cntt2_it211_ss18_ex5.repository.ReviewRepository;
import com.example.ptit_cntt2_it211_ss18_ex5.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository, UserRepository userRepository,
                             ProductRepository productRepository, OrderRepository orderRepository) {
        this.reviewRepository = reviewRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public Review createReview(ReviewRequest request, String email) {
        // 1. Kiểm tra điều kiện tiên quyết: Khách hàng phải thực sự mua sản phẩm này trong một đơn hàng đã HOÀN THÀNH
        boolean hasPurchased = orderRepository.hasUserPurchasedProduct(email, request.getProductId());
        if (!hasPurchased) {
            throw new RuntimeException("Lỗi: Bạn chỉ có thể đánh giá sản phẩm trà sữa này sau khi đã mua hàng thành công!");
        }

        User user = userRepository.findByEmail(email).orElseThrow();
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm!"));

        Review review = Review.builder()
                .user(user)
                .product(product)
                .rating(request.getRating())
                .comment(request.getComment())
                .createdDate(LocalDateTime.now())
                .build();

        return reviewRepository.save(review);
    }

    @Override
    public List<Review> getReviewsByProductId(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm trà sữa!"));
        return reviewRepository.findByProductOrderByCreatedDateDesc(product);
    }
}
