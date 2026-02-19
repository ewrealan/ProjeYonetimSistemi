package com.emre.projeyonetimsistemi.service;

import com.emre.projeyonetimsistemi.dto.request.ProjeSaveRequest;
import com.emre.projeyonetimsistemi.dto.response.ProjeResponse;
import java.util.List;

public interface ProjeService { // DİKKAT: "public interface" oldu!

    ProjeResponse saveProje(ProjeSaveRequest request);

    List<ProjeResponse> getAllProjeler();

    ProjeResponse getProjeById(Long id);

    ProjeResponse updateProje(Long id, ProjeSaveRequest request);

    void deleteProje(Long id);

    ProjeResponse addCalisanToProje(Long projeId, Long calisanId);

    void deleteCalisanFromProje(Long projeId, Long calisanId);
}