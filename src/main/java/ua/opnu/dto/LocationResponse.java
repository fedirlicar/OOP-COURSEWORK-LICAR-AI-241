package ua.opnu.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Модель даних локації, що повертається сервером")
public record LocationResponse(
        @Schema(description = "Унікальний ідентифікатор локації", example = "1")
        Long id,

        @Schema(description = "Назва пункту оренди", example = "Центральний склад")
        String name,

        @Schema(description = "Місто", example = "Київ")
        String city,

        @Schema(description = "Адреса локації", example = "вул. Хрещатик, 1")
        String address
) {}