package com.emre.projeyonetimsistemi.service;

import com.emre.projeyonetimsistemi.dto.request.CalisanSaveRequest;
import com.emre.projeyonetimsistemi.dto.response.CalisanResponse;
import java.util.List;


public interface CalisanService {

    CalisanResponse saveCalisan(CalisanSaveRequest request);
    List<CalisanResponse> getAllCalisanlar();
    CalisanResponse getCalisanById(Long id);
    void deleteCalisan(Long id);
    CalisanResponse updateCalisan(Long id, CalisanSaveRequest request);
}
