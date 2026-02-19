package com.emre.projeyonetimsistemi.repository;

// --- İŞTE BU SATIR EKSİKTİ ---
import com.emre.projeyonetimsistemi.model.Calisan;
// -----------------------------

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CalisanRepository extends JpaRepository<Calisan, Long> {

    // Artık Calisan sınıfını tanıdığı için "email" alanını da bilir
    boolean existsByEmail(String email);
}