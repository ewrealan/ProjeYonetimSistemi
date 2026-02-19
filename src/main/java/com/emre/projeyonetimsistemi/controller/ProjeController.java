package com.emre.projeyonetimsistemi.controller;

import com.emre.projeyonetimsistemi.dto.request.ProjeSaveRequest;
import com.emre.projeyonetimsistemi.dto.response.ProjeResponse;
import com.emre.projeyonetimsistemi.service.ProjeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/projeler")  // ✅ DÜZELTME: Consistent versioning
@RequiredArgsConstructor
@Tag(name = "Projeler", description = "Proje yönetim işlemleri")
public class ProjeController {

    private final ProjeService projeService;

    @PostMapping
    @Operation(summary = "Yeni proje oluştur", description = "Sisteme yeni proje ekler")
    public ResponseEntity<ProjeResponse> saveProje(@Valid @RequestBody ProjeSaveRequest request) {
        return new ResponseEntity<>(projeService.saveProje(request), HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Tüm projeleri listele", description = "Sistemdeki tüm projeleri döner")
    public ResponseEntity<List<ProjeResponse>> getAllProjeler() {
        return ResponseEntity.ok(projeService.getAllProjeler());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Proje detayı", description = "ID'ye göre proje bilgilerini getirir")
    public ResponseEntity<ProjeResponse> getProjeById(@PathVariable Long id) {
        return ResponseEntity.ok(projeService.getProjeById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Proje güncelle", description = "Mevcut proje bilgilerini günceller")
    public ResponseEntity<ProjeResponse> updateProje(
            @PathVariable Long id,
            @Valid @RequestBody ProjeSaveRequest request
    ) {
        return ResponseEntity.ok(projeService.updateProje(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Proje sil", description = "Projeyi sistemden siler")
    public ResponseEntity<String> deleteProje(@PathVariable Long id) {
        projeService.deleteProje(id);
        return ResponseEntity.ok("Proje başarıyla silindi.");
    }

    @PostMapping("/{projeId}/calisan/{calisanId}")
    @Operation(summary = "Projeye çalışan ekle", description = "Belirtilen çalışanı projeye atar")
    public ResponseEntity<ProjeResponse> addCalisanToProje(
            @PathVariable Long projeId,
            @PathVariable Long calisanId
    ) {
        return ResponseEntity.ok(projeService.addCalisanToProje(projeId, calisanId));
    }

    @DeleteMapping("/{projeId}/calisan/{calisanId}")
    @Operation(summary = "Projeden çalışan çıkar", description = "Belirtilen çalışanı projeden çıkarır")
    public ResponseEntity<String> deleteCalisanFromProje(
            @PathVariable Long projeId,
            @PathVariable Long calisanId
    ) {
        projeService.deleteCalisanFromProje(projeId, calisanId);
        return ResponseEntity.ok("Çalışan projeden başarıyla çıkarıldı.");
    }
}
