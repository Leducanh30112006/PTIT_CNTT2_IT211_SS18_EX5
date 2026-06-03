package com.example.ptit_cntt2_it211_ss18_ex5.repository;

import com.example.ptit_cntt2_it211_ss18_ex5.model.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OrderRepository extends JpaRepository<Order, Long> {
    @Query(
            "SELECT COUNT(o) > 0 FROM Order o JOIN o.orderItems oi " +
                    "WHERE o.user.email = :email AND oi.product.id = :productId AND o.status = 'COMPLETED'"
    )
    boolean hasUserPurchasedProduct(@Param("email") String email,
                                    @Param("productId") Long productId);
}
