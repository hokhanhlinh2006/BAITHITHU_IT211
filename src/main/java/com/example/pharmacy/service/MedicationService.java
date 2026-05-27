package com.example.pharmacy.service;

import com.example.pharmacy.dto.MedicationPatchDTO;
import com.example.pharmacy.dto.MedicationRequestDTO;
import com.example.pharmacy.dto.MedicationResponseDTO;
import org.springframework.data.domain.Page;

public interface MedicationService {

    MedicationResponseDTO create(
            MedicationRequestDTO dto
    );

    Page<MedicationResponseDTO> getAll(
            String keyword,
            int page,
            int size
    );

    MedicationResponseDTO update(
            Long id,
            MedicationRequestDTO dto
    );

    MedicationResponseDTO patch(
            Long id,
            MedicationPatchDTO dto
    );

    void delete(Long id);
}