package com.emre.projeyonetimsistemi.repository;

import com.emre.projeyonetimsistemi.model.Kullanici;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface KullaniciRepository extends JpaRepository<Kullanici, Long> {
    // Giriş yaparken kullanıcı adını buradan bulacağız
    Optional<Kullanici> findByUsername(String username);
}