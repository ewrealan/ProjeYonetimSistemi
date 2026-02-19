package com.emre.projeyonetimsistemi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "projeler")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Proje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "baslik")
    private String baslik;

    @Column(name = "aciklama")
    private String aciklama;

    @Column(name = "baslangic_tarihi")
    private LocalDate baslangicTarihi;

    @Column(name = "bitis_tarihi")
    private LocalDate bitisTarihi;

    @Enumerated(EnumType.STRING)
    @Column(name = "durum")
    private ProjeDurum durum;

    @Column(name = "yonetici_id")
    private Long yoneticiId;

    // --- YENİ EKLENEN KISIM: ÇALIŞANLAR ---
    @ManyToMany
    @JoinTable(
            name = "proje_calisanlari", // Ara tablo ismi
            joinColumns = @JoinColumn(name = "proje_id"),
            inverseJoinColumns = @JoinColumn(name = "calisan_id")
    )
    private Set<Calisan> calisanlar = new HashSet<>();
}