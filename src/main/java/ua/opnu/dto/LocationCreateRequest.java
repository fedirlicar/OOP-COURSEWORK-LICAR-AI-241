package ua.opnu.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Модель вхідних даних для створення нової локації")
public record LocationCreateRequest(
        @Schema(description = "Назва пункту оренди", example = "Центральний склад", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(min = 2, max = 100) String name,

        @Schema(description = "Місто", example = "Київ", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(min = 2, max = 50) String city,

        @Schema(description = "Адреса локації", example = "вул. Хрещатик, 1", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(min = 5, max = 200) String address
) {}