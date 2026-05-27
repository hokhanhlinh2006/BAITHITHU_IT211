package com.example.pharmacy.dto;

import com.example.pharmacy.entity.MedicationStatus;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class MedicationPatchDTO {

    private String name;

    private String manufacturer;

    @Positive(message = "Price phải lớn hơn 0")
    private Double price;

    private MedicationStatus status;
}