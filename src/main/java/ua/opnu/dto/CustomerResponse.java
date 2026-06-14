package ua.opnu.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Модель даних клієнта, що повертається сервером")
public record CustomerResponse(
        @Schema(description = "Унікальний ідентифікатор клієнта", example = "1")
        Long id,

        @Schema(description = "Ім'я клієнта", example = "Іван")
        String firstName,

        @Schema(description = "Прізвище клієнта", example = "Франко")
        String lastName,

        @Schema(description = "Електронна пошта", example = "ivan.franko@email.com")
        String email,

        @Schema(description = "Контактний номер телефону", example = "+380501234567")
        String phone
) {}