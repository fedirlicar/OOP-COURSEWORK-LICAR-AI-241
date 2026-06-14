package ua.opnu.dto;

import jakarta.validation.constraints.*;

public record EquipmentCreateRequest(
        @NotBlank @Size(min = 2, max = 150) String name,
        @NotBlank @Size(min = 10, max = 2000) String description,
        @NotBlank String condition,
        @NotNull Boolean available,
        @NotNull Long locationId
) {}
