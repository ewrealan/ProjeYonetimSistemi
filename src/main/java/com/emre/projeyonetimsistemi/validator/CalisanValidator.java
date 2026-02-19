package com.emre.projeyonetimsistemi.validator;

import com.emre.projeyonetimsistemi.dto.request.CalisanSaveRequest;
import com.emre.projeyonetimsistemi.repository.CalisanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CalisanValidator {

    private final CalisanRepository calisanRepository;

    public void validateCalisanRequest(CalisanSaveRequest request) {
        // Veritabanında bu email var mı kontrolü
        if (calisanRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("HATA: Bu email adresi (" + request.getEmail() + ") zaten sisteme kayıtlı!");
        }
    }
}