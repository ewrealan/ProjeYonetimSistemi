package com.emre.projeyonetimsistemi.service;

import com.emre.projeyonetimsistemi.dto.request.LoginRequest;
import com.emre.projeyonetimsistemi.dto.request.RegisterRequest;
import com.emre.projeyonetimsistemi.dto.response.AuthResponse;
import com.emre.projeyonetimsistemi.model.Kullanici;
import com.emre.projeyonetimsistemi.repository.KullaniciRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final KullaniciRepository repository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;

    public AuthResponse register(RegisterRequest request) {
        Kullanici user = new Kullanici();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER");
        repository.save(user);
        return new AuthResponse(jwtService.generateToken(user), user.getUsername());
    }

    public AuthResponse login(LoginRequest request) {
        // Bu satır şifreyi BCrypt ile veritabanındaki hash ile karşılaştırır
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        Kullanici user = repository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));

        String token = jwtService.generateToken(user);
        return new AuthResponse(token, user.getUsername());
    }
}