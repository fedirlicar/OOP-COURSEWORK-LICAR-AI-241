package ua.opnu.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Модель вхідних даних для створення нового клієнта")
public record CustomerCreateRequest(
        @Schema(description = "Ім'я клієнта", example = "Іван", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(min = 2, max = 50) String firstName,

        @Schema(description = "Прізвище клієнта", example = "Франко", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(min = 2, max = 50) String lastName,

        @Schema(description = "Електронна пошта (має бути унікальною)", example = "ivan.franko@email.com", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Email @Size(max = 100) String email,

        @Schema(description = "Контактний номер телефону", example = "+380501234567", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(min = 10, max = 20) @Pattern(regexp = "^[0-9\\s\\+]+$") String phone
) {}