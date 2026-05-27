package com.example.pharmacy.controller;

import com.example.pharmacy.dto.*;
import com.example.pharmacy.service.MedicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/medications")
@RequiredArgsConstructor
public class MedicationController {

    private final MedicationService service;

    @PostMapping
    public Object create(
            @Valid @RequestBody MedicationRequestDTO dto
    ) {

        return service.create(dto);
    }

    @GetMapping
    public Page<?> getAll(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {

        return service.getAll(
                keyword,
                page,
                size
        );
    }

    @PutMapping("/{id}")
    public Object update(
            @PathVariable Long id,
            @Valid @RequestBody MedicationRequestDTO dto
    ) {

        return service.update(id, dto);
    }

    @PatchMapping("/{id}")
    public Object patch(
            @PathVariable Long id,
            @Valid @RequestBody MedicationPatchDTO dto
    ) {

        return service.patch(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id
    ) {

        service.delete(id);
    }
}