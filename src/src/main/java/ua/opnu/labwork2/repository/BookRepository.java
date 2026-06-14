package src.main.java.ua.opnu.labwork2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.opnu.labwork2.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // Цей метод потрібен для Бізнес-правила №2
    boolean existsByIsbn(String isbn);
}