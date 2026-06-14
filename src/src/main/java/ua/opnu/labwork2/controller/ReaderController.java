package src.main.java.ua.opnu.labwork2.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.dto.ReaderCreateRequest;
import ua.opnu.labwork2.dto.ReaderResponse;
import ua.opnu.labwork2.dto.ApiErrorResponse;
import ua.opnu.labwork2.service.ReaderService;
import java.util.List;

@RestController
@RequestMapping("/api/v1/readers")
@Tag(name = "Облік Читачів", description = "Реєстрація відвідувачів та перегляд карт читачів")
public class ReaderController {

    private final ReaderService readerService;
    public ReaderController(ReaderService readerService) { this.readerService = readerService; }

    @PostMapping
    @Operation(summary = "Зареєструвати читача", description = "Створює картку читача. Перевіряє унікальність email.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Успішно зареєстровано", content = @Content(schema = @Schema(implementation = ReaderResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації полів", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Email вже зайнятий", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<ReaderResponse> createReader(@Valid @RequestBody ReaderCreateRequest request) {
        return new ResponseEntity<>(readerService.createReader(request), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Знайти читача за ID")
    public ResponseEntity<ReaderResponse> getReaderById(@PathVariable Long id) {
        return ResponseEntity.ok(readerService.getReaderById(id));
    }

    @GetMapping
    @Operation(summary = "Отримати всіх читачів")
    public ResponseEntity<List<ReaderResponse>> getAllReaders() {
        return ResponseEntity.ok(readerService.getAllReaders());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити картку читача")
    public ResponseEntity<Void> deleteReader(@PathVariable Long id) {
        readerService.deleteReader(id);
        return ResponseEntity.noContent().build();
    }
}