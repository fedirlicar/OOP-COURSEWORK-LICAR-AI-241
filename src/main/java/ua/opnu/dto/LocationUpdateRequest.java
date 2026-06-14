package ua.opnu.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Модель вхідних даних для оновлення локації")
public record LocationUpdateRequest(
        @Schema(description = "Назва пункту оренди", example = "Південний склад", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(min = 2, max = 100) String name,

        @Schema(description = "Місто", example = "Одеса", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(min = 2, max = 50) String city,

        @Schema(description = "Адреса локації", example = "вул. Перемоги, 10", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(min = 5, max = 200) String address
) {}