package com.example.ptit_cntt2_it211_ss18_ex5.Service;

import com.example.ptit_cntt2_it211_ss18_ex5.model.dto.JwtResponse;
import com.example.ptit_cntt2_it211_ss18_ex5.model.dto.LoginRequest;
import com.example.ptit_cntt2_it211_ss18_ex5.model.dto.RegisterRequest;
import com.example.ptit_cntt2_it211_ss18_ex5.model.entity.User;
import com.example.ptit_cntt2_it211_ss18_ex5.repository.UserRepository;
import com.example.ptit_cntt2_it211_ss18_ex5.security.JwtTokenProvider;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder,
                           AuthenticationManager authenticationManager, JwtTokenProvider tokenProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.tokenProvider = tokenProvider;
    }

    @Override
    public String register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Lỗi: Email này đã được đăng ký sử dụng!");
        }

        String assignedRole = (request.getRole() == null || request.getRole().isEmpty())
                ? "ROLE_USER" : request.getRole();

        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .role(assignedRole)
                .build();

        userRepository.save(user);
        return "Đăng ký thành công tài khoản người dùng!";
    }

    @Override
    public JwtResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        String accessToken = tokenProvider.generateAccessToken(user.getEmail(), user.getRole());
        String refreshToken = tokenProvider.generateRefreshToken(user.getEmail());

        return new JwtResponse(accessToken, refreshToken);
    }
}
