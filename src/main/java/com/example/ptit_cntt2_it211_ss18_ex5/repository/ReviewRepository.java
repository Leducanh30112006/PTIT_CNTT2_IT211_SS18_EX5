package com.example.ptit_cntt2_it211_ss18_ex5.repository;

import com.example.ptit_cntt2_it211_ss18_ex5.model.entity.Review;
import com.example.ptit_cntt2_it211_ss18_ex5.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    // Lấy danh sách đánh giá của một sản phẩm cụ thể
    List<Review> findByProductOrderByCreatedDateDesc(Product product);
}