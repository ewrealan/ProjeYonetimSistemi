package com.emre.projeyonetimsistemi.config;

import com.emre.projeyonetimsistemi.model.Kullanici;
import com.emre.projeyonetimsistemi.repository.KullaniciRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final KullaniciRepository kullaniciRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String @NonNull ... args) {
        log.info("Veritabanı başlatılıyor...");
        
        // Admin kullanıcı
        createUserIfNotExists("emre", "123", "ADMIN");
        
        // Test kullanıcıları (İsterseniz bunları silebilirsiniz)
        createUserIfNotExists("manager", "123", "MANAGER");
        createUserIfNotExists("user", "123", "USER");
        
        log.info("Veritabanı başlatma tamamlandı.");
    }
    
    private void createUserIfNotExists(String username, String password, String role) {
        kullaniciRepository.findByUsername(username).ifPresentOrElse(
                user -> {
                    // Kullanıcı varsa şifreyi güncelle
                    user.setPassword(passwordEncoder.encode(password));
                    user.setRole(role);
                    kullaniciRepository.save(user);
                    log.info("Kullanıcı güncellendi: {} (Role: {})", username, role);
                },
                () -> {
                    // Kullanıcı yoksa oluştur
                    Kullanici newUser = new Kullanici();
                    newUser.setUsername(username);
                    newUser.setPassword(passwordEncoder.encode(password));
                    newUser.setRole(role);
                    kullaniciRepository.save(newUser);
                    log.info("Yeni kullanıcı oluşturuldu: {} (Role: {})", username, role);
                }
        );
    }
}
