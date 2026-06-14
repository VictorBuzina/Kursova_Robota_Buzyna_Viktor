package src.main.java.ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Дані про книгу у відповіді сервера")
public record BookResponse(
        @Schema(example = "1") Long id,
        @Schema(example = "Майстер і Маргарита") String title,
        @Schema(example = "978-3-16-148410-0") String isbn,
        @Schema(example = "1967") Integer publicationYear,
        @Schema(example = "Роман") String genre,
        @Schema(example = "Фантастичний філософський роман...") String description
) {}