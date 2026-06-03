package com.example.ptit_cntt2_it211_ss18_ex5.repository;

import com.example.ptit_cntt2_it211_ss18_ex5.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
