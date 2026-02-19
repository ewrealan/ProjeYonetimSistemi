package com.emre.projeyonetimsistemi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "calisanlar")
public class Calisan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String ad;

    @Column(nullable = false)
    private String soyad;

    @Column(unique = true, nullable = false)
    private String email;

    private String telefon;

    private String departman;

    private String pozisyon;

    // Eğer bir çalışan bir projeye atanmışsa (İsteğe bağlı ilişki)
    @ManyToOne
    @JoinColumn(name = "proje_id")
    private Proje proje;
}