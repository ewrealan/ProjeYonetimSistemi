package com.emre.projeyonetimsistemi.dto.request;

import com.emre.projeyonetimsistemi.model.ProjeDurum;
import com.fasterxml.jackson.annotation.JsonFormat; // BU IMPORTU EKLEMEYİ UNUTMA
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjeSaveRequest {

    @NotNull(message = "Proje baslıgı bos olamaz")
    private String baslik;

    private String aciklama;

    // AŞAĞIDAKİ İKİ SATIRA JsonFormat EKLEDİK
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate baslangicTarihi;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate bitisTarihi;

    private ProjeDurum durum;
    private Long yoneticiId;
}