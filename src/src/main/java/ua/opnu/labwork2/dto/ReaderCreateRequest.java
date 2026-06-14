package src.main.java.ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Schema(description = "Запит на реєстрацію читача")
public record ReaderCreateRequest(
        @Schema(example = "Віктор", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(min = 2, max = 50)
        String firstName,

        @Schema(example = "Бузина", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(min = 2, max = 50)
        String lastName,

        @Schema(example = "victor@opnu.ua", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Email @Size(max = 100)
        String email,

        @Schema(example = "+380931234567", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(min = 10, max = 20)
        String phone,

        @Schema(example = "2026-06-11", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull @PastOrPresent
        LocalDate registrationDate
) {}