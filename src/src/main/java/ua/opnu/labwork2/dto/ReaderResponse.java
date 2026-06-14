package src.main.java.ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;

@Schema(description = "Дані про читача у відповіді сервера")
public record ReaderResponse(
        @Schema(example = "1") Long id,
        @Schema(example = "Віктор") String firstName,
        @Schema(example = "Бузина") String lastName,
        @Schema(example = "victor@opnu.ua") String email,
        @Schema(example = "+380931234567") String phone,
        @Schema(example = "2026-06-11") LocalDate registrationDate
) {}