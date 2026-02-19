package com.emre.projeyonetimsistemi.service.impl;

import com.emre.projeyonetimsistemi.dto.request.CalisanSaveRequest;
import com.emre.projeyonetimsistemi.dto.response.CalisanResponse;
import com.emre.projeyonetimsistemi.mapper.CalisanMapper;
import com.emre.projeyonetimsistemi.model.Calisan;
import com.emre.projeyonetimsistemi.repository.CalisanRepository;
import com.emre.projeyonetimsistemi.service.CalisanService;
import com.emre.projeyonetimsistemi.validator.CalisanValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class CalisanServiceImpl implements CalisanService {

    private final CalisanRepository calisanRepository;
    private final CalisanMapper calisanMapper;
    private final CalisanValidator calisanValidator;  // ✅ DÜZELTME: Validator eklendi

    @Override
    @Transactional
    public CalisanResponse saveCalisan(CalisanSaveRequest request) {
        log.info("Yeni çalışan kaydediliyor: {} {}", request.getAd(), request.getSoyad());
        
        // ✅ DÜZELTME: Validator kullanımı
        calisanValidator.validateCalisanRequest(request);
        
        Calisan calisan = new Calisan();
        calisan.setAd(request.getAd());
        calisan.setSoyad(request.getSoyad());
        calisan.setDepartman(request.getDepartman());
        calisan.setEmail(request.getEmail());
        calisan.setTelefon(request.getTelefon());     // ✅ DÜZELTME: Telefon eklendi
        calisan.setPozisyon(request.getPozisyon());   // ✅ DÜZELTME: Pozisyon eklendi

        Calisan savedCalisan = calisanRepository.save(calisan);
        
        log.info("Çalışan başarıyla kaydedildi. ID: {}", savedCalisan.getId());
        return calisanMapper.toResponse(savedCalisan);
    }

    @Override
    public List<CalisanResponse> getAllCalisanlar() {
        log.info("Tüm çalışanlar getiriliyor");
        
        return calisanRepository.findAll().stream()
                .map(calisanMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CalisanResponse getCalisanById(Long id) {
        log.info("Çalışan getiriliyor. ID: {}", id);
        
        Calisan calisan = calisanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Çalışan bulunamadı. ID: " + id));
        
        return calisanMapper.toResponse(calisan);
    }

    @Override
    @Transactional
    public CalisanResponse updateCalisan(Long id, CalisanSaveRequest request) {
        log.info("Çalışan güncelleniyor. ID: {}", id);
        
        Calisan calisan = calisanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Güncellenecek çalışan bulunamadı. ID: " + id));

        calisan.setAd(request.getAd());
        calisan.setSoyad(request.getSoyad());
        calisan.setDepartman(request.getDepartman());
        calisan.setEmail(request.getEmail());
        calisan.setTelefon(request.getTelefon());     // ✅ DÜZELTME: Telefon eklendi
        calisan.setPozisyon(request.getPozisyon());   // ✅ DÜZELTME: Pozisyon eklendi

        Calisan updatedCalisan = calisanRepository.save(calisan);
        
        log.info("Çalışan başarıyla güncellendi. ID: {}", updatedCalisan.getId());
        return calisanMapper.toResponse(updatedCalisan);
    }

    @Override
    @Transactional
    public void deleteCalisan(Long id) {
        log.info("Çalışan siliniyor. ID: {}", id);
        
        if (!calisanRepository.existsById(id)) {
            throw new RuntimeException("Silinecek çalışan bulunamadı. ID: " + id);
        }
        
        calisanRepository.deleteById(id);
        log.info("Çalışan başarıyla silindi. ID: {}", id);
    }
}
