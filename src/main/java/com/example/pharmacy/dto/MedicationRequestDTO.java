package com.example.pharmacy.dto;

import com.example.pharmacy.entity.MedicationStatus;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class MedicationRequestDTO {

    @NotBlank(message = "Name không được để trống")
    private String name;

    @NotBlank(message = "Manufacturer không được để trống")
    private String manufacturer;

    @NotNull(message = "Price không được null")
    @Positive(message = "Price phải > 0")
    private Double price;

    @NotNull(message = "Status không được null")
    private MedicationStatus status;
}