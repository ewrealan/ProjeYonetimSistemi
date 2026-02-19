package com.emre.projeyonetimsistemi.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CalisanSaveRequest {
    
    @NotBlank(message = "Ad alanı boş olamaz")
    private String ad;
    
    @NotBlank(message = "Soyad alanı boş olamaz")
    private String soyad;
    
    @NotBlank(message = "Email alanı boş olamaz")
    @Email(message = "Geçerli bir email adresi giriniz")
    private String email;
    
    private String telefon;      // ✅ DÜZELTME: Eklendi
    private String departman;
    private String pozisyon;     // ✅ DÜZELTME: Eklendi
}
