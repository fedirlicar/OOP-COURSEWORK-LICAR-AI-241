package ua.opnu.exception;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import java.util.Map;

@Schema(description = "Уніфікована структура відповіді при помилках API")
public record ApiErrorResponse(
        @Schema(description = "Час виникнення помилки", example = "2026-05-25T14:12:12")
        LocalDateTime timestamp,

        @Schema(description = "HTTP статус код", example = "400")
        int status,

        @Schema(description = "Короткий опис статусу", example = "Bad Request")
        String error,

        @Schema(description = "Детальне повідомлення для користувача", example = "Помилка валідації вхідних даних")
        String message,

        @Schema(description = "Шлях, на якому сталася помилка", example = "/customers")
        String path,

        @Schema(description = "Детальний список помилок по полях (якщо є)", example = "{\"firstName\": \"Ім'я є обов'язковим\"}")
        Map<String, String> errors
) {}