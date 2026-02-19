package com.emre.projeyonetimsistemi.mapper;

import com.emre.projeyonetimsistemi.dto.response.CalisanResponse;
import com.emre.projeyonetimsistemi.model.Calisan;
import org.springframework.stereotype.Component;

@Component
public class CalisanMapper {

    public CalisanResponse toResponse(Calisan calisan) {
        if (calisan == null) {
            return null;
        }
        
        return new CalisanResponse(
                calisan.getId(),
                calisan.getAd(),
                calisan.getSoyad(),
                calisan.getEmail(),      // ✅ DÜZELTME: Eklendi
                calisan.getTelefon(),    // ✅ DÜZELTME: Eklendi
                calisan.getDepartman(),
                calisan.getPozisyon()    // ✅ DÜZELTME: Eklendi
        );
    }
}
