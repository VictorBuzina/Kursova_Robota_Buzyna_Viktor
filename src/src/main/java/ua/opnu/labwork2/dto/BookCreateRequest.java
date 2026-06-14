package src.main.java.ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Запит на створення нової книги")
public record BookCreateRequest(
        @Schema(description = "Назва книги", example = "Майстер і Маргарита", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Title is required")
        @Size(min = 2, max = 150)
        String title,

        @Schema(description = "Номер ISBN", example = "978-3-16-148410-0", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "ISBN is required")
        @Size(min = 10, max = 17)
        String isbn,

        @Schema(description = "Рік публікації", example = "1967", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Publication year is required")
        @Max(2026)
        Integer publicationYear,

        @Schema(description = "Жанр літератури", example = "Роман", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Genre is required")
        @Size(min = 2, max = 80)
        String genre,

        @Schema(description = "Короткий опис сюжету", example = "Фантастичний філософський роман...", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Description is required")
        @Size(min = 10, max = 2000)
        String description
) {}