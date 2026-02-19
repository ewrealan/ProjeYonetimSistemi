package com.emre.projeyonetimsistemi.dto.response;

import com.emre.projeyonetimsistemi.model.ProjeDurum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List; // ÖNEMLİ: Set yerine List kullanıyoruz

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjeResponse {

    private Long id;
    private String baslik;
    private String aciklama;
    private LocalDate baslangicTarihi;
    private LocalDate bitisTarihi;
    private ProjeDurum durum;
    private Long yoneticiId;

    // DÜZELTME: Artık ham 'Calisan' entity'si yerine 'CalisanResponse' DTO'su taşıyacak.
    // Bu sayede sonsuz döngü ve tip hatalarından kurtuluyoruz.
    private List<CalisanResponse> calisanlar;
}