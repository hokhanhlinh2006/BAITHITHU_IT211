package com.example.pharmacy.service.impl;

import com.example.pharmacy.dto.*;
import com.example.pharmacy.entity.Medication;
import com.example.pharmacy.exception.ResourceNotFoundException;
import com.example.pharmacy.mapper.MedicationMapper;
import com.example.pharmacy.repository.MedicationRepository;
import com.example.pharmacy.service.MedicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MedicationServiceImpl
        implements MedicationService {

    private final MedicationRepository repository;

    @Override
    public MedicationResponseDTO create(
            MedicationRequestDTO dto
    ) {

        Medication medication =
                MedicationMapper.toEntity(dto);

        return MedicationMapper.toDTO(
                repository.save(medication)
        );
    }

    @Override
    public Page<MedicationResponseDTO> getAll(
            String keyword,
            int page,
            int size
    ) {

        Pageable pageable =
                PageRequest.of(page, size);

        return repository
                .findByIsDeletedFalseAndNameContainingIgnoreCaseOrManufacturerContainingIgnoreCase(
                        keyword,
                        keyword,
                        pageable
                )
                .map(MedicationMapper::toDTO);
    }

    @Override
    public MedicationResponseDTO update(
            Long id,
            MedicationRequestDTO dto
    ) {

        Medication medication =
                repository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Medication not found"
                                )
                        );

        medication.setName(dto.getName());
        medication.setManufacturer(dto.getManufacturer());
        medication.setPrice(dto.getPrice());
        medication.setStatus(dto.getStatus());

        return MedicationMapper.toDTO(
                repository.save(medication)
        );
    }

    @Override
    public MedicationResponseDTO patch(
            Long id,
            MedicationPatchDTO dto
    ) {

        Medication medication =
                repository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Medication not found"
                                )
                        );

        if (dto.getName() != null) {
            medication.setName(dto.getName());
        }

        if (dto.getManufacturer() != null) {
            medication.setManufacturer(dto.getManufacturer());
        }

        if (dto.getPrice() != null) {
            medication.setPrice(dto.getPrice());
        }

        if (dto.getStatus() != null) {
            medication.setStatus(dto.getStatus());
        }

        return MedicationMapper.toDTO(
                repository.save(medication)
        );
    }

    @Override
    public void delete(Long id) {

        Medication medication =
                repository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Medication not found"
                                )
                        );

        medication.setIsDeleted(true);

        repository.save(medication);
    }
}