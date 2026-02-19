package com.emre.projeyonetimsistemi.controller;

import com.emre.projeyonetimsistemi.dto.request.CalisanSaveRequest;
import com.emre.projeyonetimsistemi.dto.response.CalisanResponse;
import com.emre.projeyonetimsistemi.service.CalisanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/calisanlar")  // ✅ DÜZELTME: Consistent versioning
@RequiredArgsConstructor
@Tag(name = "Çalışanlar", description = "Çalışan yönetim işlemleri")
public class CalisanController {

    private final CalisanService calisanService;

    @PostMapping
    @Operation(summary = "Yeni çalışan ekle", description = "Sisteme yeni çalışan kaydeder")
    public ResponseEntity<CalisanResponse> saveCalisan(@Valid @RequestBody CalisanSaveRequest request) {
        CalisanResponse response = calisanService.saveCalisan(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Tüm çalışanları listele", description = "Sistemdeki tüm çalışanları döner")
    public ResponseEntity<List<CalisanResponse>> getAllCalisanlar() {
        return ResponseEntity.ok(calisanService.getAllCalisanlar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Çalışan detayı", description = "ID'ye göre çalışan bilgilerini getirir")
    public ResponseEntity<CalisanResponse> getCalisanById(@PathVariable Long id) {
        return ResponseEntity.ok(calisanService.getCalisanById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Çalışan güncelle", description = "Mevcut çalışan bilgilerini günceller")
    public ResponseEntity<CalisanResponse> updateCalisan(
            @PathVariable Long id,
            @Valid @RequestBody CalisanSaveRequest request
    ) {
        return ResponseEntity.ok(calisanService.updateCalisan(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Çalışan sil", description = "Çalışanı sistemden siler")
    public ResponseEntity<String> deleteCalisan(@PathVariable Long id) {
        calisanService.deleteCalisan(id);
        return ResponseEntity.ok("Çalışan başarıyla silindi. ID: " + id);
    }
}
