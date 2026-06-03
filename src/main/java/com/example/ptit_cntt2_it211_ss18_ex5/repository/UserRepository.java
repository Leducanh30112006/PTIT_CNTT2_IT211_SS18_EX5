package com.example.ptit_cntt2_it211_ss18_ex5.repository;


import com.example.ptit_cntt2_it211_ss18_ex5.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Boolean existsByEmail(String email);
}
