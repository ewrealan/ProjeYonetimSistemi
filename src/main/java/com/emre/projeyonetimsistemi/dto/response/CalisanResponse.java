package com.emre.projeyonetimsistemi.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CalisanResponse {
    private Long id;
    private String ad;
    private String soyad;
    private String email;        // ✅ DÜZELTME: Eklendi
    private String telefon;      // ✅ DÜZELTME: Eklendi
    private String departman;
    private String pozisyon;     // ✅ DÜZELTME: Eklendi
}
