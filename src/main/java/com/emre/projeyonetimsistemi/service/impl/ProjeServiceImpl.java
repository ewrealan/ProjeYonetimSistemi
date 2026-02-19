package com.emre.projeyonetimsistemi.service.impl;

import com.emre.projeyonetimsistemi.dto.request.ProjeSaveRequest;
import com.emre.projeyonetimsistemi.dto.response.ProjeResponse;
import com.emre.projeyonetimsistemi.exception.ProjeNotFoundException;
import com.emre.projeyonetimsistemi.mapper.ProjeMapper;
import com.emre.projeyonetimsistemi.model.Calisan;
import com.emre.projeyonetimsistemi.model.Proje;
import com.emre.projeyonetimsistemi.repository.CalisanRepository;
import com.emre.projeyonetimsistemi.repository.ProjeRepository;
import com.emre.projeyonetimsistemi.service.ProjeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProjeServiceImpl implements ProjeService {

    private final ProjeRepository projeRepository;
    private final CalisanRepository calisanRepository;
    private final ProjeMapper projeMapper;  // ✅ DÜZELTME: Mapper kullanılıyor

    @Override
    @Transactional
    public ProjeResponse saveProje(ProjeSaveRequest request) {
        log.info("Yeni proje oluşturuluyor: {}", request.getBaslik());
        
        Proje proje = projeMapper.requestToEntity(request);  // ✅ Mapper kullanımı
        Proje savedProje = projeRepository.save(proje);
        
        log.info("Proje başarıyla kaydedildi. ID: {}", savedProje.getId());
        return projeMapper.entityToResponse(savedProje);  // ✅ Mapper kullanımı
    }

    @Override
    public List<ProjeResponse> getAllProjeler() {
        log.info("Tüm projeler getiriliyor");
        
        return projeRepository.findAll().stream()
                .map(projeMapper::entityToResponse)  // ✅ Mapper kullanımı
                .collect(Collectors.toList());
    }

    @Override
    public ProjeResponse getProjeById(Long id) {
        log.info("Proje getiriliyor. ID: {}", id);
        
        Proje proje = projeRepository.findById(id)
                .orElseThrow(() -> new ProjeNotFoundException("Proje bulunamadı. ID: " + id));
        
        return projeMapper.entityToResponse(proje);  // ✅ Mapper kullanımı
    }

    @Override
    @Transactional
    public ProjeResponse updateProje(Long id, ProjeSaveRequest request) {
        log.info("Proje güncelleniyor. ID: {}", id);
        
        Proje proje = projeRepository.findById(id)
                .orElseThrow(() -> new ProjeNotFoundException("Güncellenecek proje bulunamadı. ID: " + id));

        // Güncelleme işlemleri
        proje.setBaslik(request.getBaslik());
        proje.setAciklama(request.getAciklama());
        proje.setBaslangicTarihi(request.getBaslangicTarihi());
        proje.setBitisTarihi(request.getBitisTarihi());
        proje.setDurum(request.getDurum());
        proje.setYoneticiId(request.getYoneticiId());

        Proje updatedProje = projeRepository.save(proje);
        
        log.info("Proje başarıyla güncellendi. ID: {}", updatedProje.getId());
        return projeMapper.entityToResponse(updatedProje);  // ✅ Mapper kullanımı
    }

    @Override
    @Transactional
    public void deleteProje(Long id) {
        log.info("Proje siliniyor. ID: {}", id);
        
        if (!projeRepository.existsById(id)) {
            throw new ProjeNotFoundException("Silinecek proje bulunamadı. ID: " + id);
        }
        
        projeRepository.deleteById(id);
        log.info("Proje başarıyla silindi. ID: {}", id);
    }

    @Override
    @Transactional
    public ProjeResponse addCalisanToProje(Long projeId, Long calisanId) {
        log.info("Projeye çalışan ekleniyor. Proje ID: {}, Çalışan ID: {}", projeId, calisanId);
        
        Proje proje = projeRepository.findById(projeId)
                .orElseThrow(() -> new ProjeNotFoundException("Proje bulunamadı. ID: " + projeId));
        
        Calisan calisan = calisanRepository.findById(calisanId)
                .orElseThrow(() -> new RuntimeException("Çalışan bulunamadı. ID: " + calisanId));

        proje.getCalisanlar().add(calisan);
        Proje savedProje = projeRepository.save(proje);
        
        log.info("Çalışan projeye başarıyla eklendi.");
        return projeMapper.entityToResponse(savedProje);  // ✅ Mapper kullanımı
    }

    @Override
    @Transactional
    public void deleteCalisanFromProje(Long projeId, Long calisanId) {
        log.info("Projeden çalışan çıkarılıyor. Proje ID: {}, Çalışan ID: {}", projeId, calisanId);
        
        Proje proje = projeRepository.findById(projeId)
                .orElseThrow(() -> new ProjeNotFoundException("Proje bulunamadı. ID: " + projeId));
        
        Calisan calisan = calisanRepository.findById(calisanId)
                .orElseThrow(() -> new RuntimeException("Çalışan bulunamadı. ID: " + calisanId));

        proje.getCalisanlar().remove(calisan);
        projeRepository.save(proje);
        
        log.info("Çalışan projeden başarıyla çıkarıldı.");
    }
}
