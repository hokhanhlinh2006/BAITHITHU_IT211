package com.example.pharmacy.mapper;

import com.example.pharmacy.dto.MedicationRequestDTO;
import com.example.pharmacy.dto.MedicationResponseDTO;
import com.example.pharmacy.entity.Medication;

public class MedicationMapper {

    public static Medication toEntity(
            MedicationRequestDTO dto
    ) {

        return Medication.builder()
                .name(dto.getName())
                .manufacturer(dto.getManufacturer())
                .price(dto.getPrice())
                .status(dto.getStatus())
                .build();
    }

    public static MedicationResponseDTO toDTO(
            Medication medication
    ) {

        return MedicationResponseDTO.builder()
                .id(medication.getId())
                .name(medication.getName())
                .manufacturer(medication.getManufacturer())
                .price(medication.getPrice())
                .status(medication.getStatus())
                .build();
    }
}