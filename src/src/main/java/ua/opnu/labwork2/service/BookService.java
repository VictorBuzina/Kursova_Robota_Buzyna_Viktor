package src.main.java.ua.opnu.labwork2.service;

import org.springframework.stereotype.Service;
import ua.opnu.labwork2.dto.BookCreateRequest;
import ua.opnu.labwork2.dto.BookResponse;
import ua.opnu.labwork2.entity.Book;
import ua.opnu.labwork2.exception.DuplicateResourceException;
import ua.opnu.labwork2.exception.ResourceNotFoundException;
import ua.opnu.labwork2.repository.BookRepository;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {
    private final BookRepository bookRepository;
    public BookService(BookRepository bookRepository) { this.bookRepository = bookRepository; }

    public BookResponse createBook(BookCreateRequest request) {
        if (bookRepository.existsByIsbn(request.isbn())) {
            throw new DuplicateResourceException("Book with ISBN " + request.isbn() + " already exists.");
        }
        Book book = new Book();
        book.setTitle(request.title());
        book.setIsbn(request.isbn());
        book.setPublicationYear(request.publicationYear());
        book.setGenre(request.genre());
        book.setDescription(request.description());
        Book saved = bookRepository.save(book);
        return mapToResponse(saved);
    }

    public BookResponse getBookById(Long id) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found ID: " + id));
        return mapToResponse(book);
    }

    public List<BookResponse> getAllBooks() {
        return bookRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) throw new ResourceNotFoundException("Book not found ID: " + id);
        bookRepository.deleteById(id);
    }

    private BookResponse mapToResponse(Book book) {
        return new BookResponse(book.getId(), book.getTitle(), book.getIsbn(), book.getPublicationYear(), book.getGenre(), book.getDescription());
    }
}