package com.emre.projeyonetimsistemi.mapper;

import com.emre.projeyonetimsistemi.dto.request.ProjeSaveRequest;
import com.emre.projeyonetimsistemi.dto.response.CalisanResponse;
import com.emre.projeyonetimsistemi.dto.response.ProjeResponse;
import com.emre.projeyonetimsistemi.model.Proje;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ProjeMapper {

    private final CalisanMapper calisanMapper;

    // Request -> Entity
    public Proje requestToEntity(ProjeSaveRequest request) {
        if (request == null) return null;
        Proje proje = new Proje();
        proje.setBaslik(request.getBaslik());
        proje.setAciklama(request.getAciklama());
        proje.setBaslangicTarihi(request.getBaslangicTarihi());
        proje.setBitisTarihi(request.getBitisTarihi());
        proje.setDurum(request.getDurum());
        proje.setYoneticiId(request.getYoneticiId());
        return proje;
    }

    // Entity -> Response
    public ProjeResponse entityToResponse(Proje proje) {
        if (proje == null) return null;

        // Çalışan listesini dönüştür (entityToResponse yerine toResponse kullanıyoruz)
        List<CalisanResponse> calisanlarListesi = (proje.getCalisanlar() != null)
                ? proje.getCalisanlar().stream()
                .map(calisanMapper::toResponse) // DÜZELTİLEN KISIM
                .collect(Collectors.toList())
                : Collections.emptyList();

        return new ProjeResponse(
                proje.getId(),
                proje.getBaslik(),
                proje.getAciklama(),
                proje.getBaslangicTarihi(),
                proje.getBitisTarihi(),
                proje.getDurum(),
                proje.getYoneticiId(),
                calisanlarListesi
        );
    }
}