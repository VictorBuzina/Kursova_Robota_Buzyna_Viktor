package src.main.java.ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import java.util.Map;

@Schema(description = "Уніфікована структура відповіді сервера у разі виникнення помилки")
public record ApiErrorResponse(
        @Schema(description = "Час виникнення помилки", example = "2026-06-11T14:30:00")
        LocalDateTime timestamp,

        @Schema(description = "HTTP статус-код помилки", example = "400")
        int status,

        @Schema(description = "Текстове найменування помилки", example = "Bad Request")
        String error,

        @Schema(description = "Детальний опис причини збою", example = "Validation failed")
        String message,

        @Schema(description = "Ендпоінт, на якому стався збій", example = "/api/v1/books")
        String path,

        @Schema(description = "Мапа помилок валідації окремих полів", example = "{\"isbn\": \"ISBN is required\"}")
        Map<String, String> errors
) {}