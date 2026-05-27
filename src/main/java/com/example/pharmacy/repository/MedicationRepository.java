package com.example.pharmacy.repository;

import com.example.pharmacy.entity.Medication;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicationRepository
        extends JpaRepository<Medication, Long> {

    Page<Medication>
    findByIsDeletedFalseAndNameContainingIgnoreCaseOrManufacturerContainingIgnoreCase(
            String name,
            String manufacturer,
            Pageable pageable
    );
}