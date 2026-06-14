package src.main.java.ua.opnu.labwork2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.opnu.labwork2.entity.Reader;

@Repository
public interface ReaderRepository extends JpaRepository<Reader, Long> {
    // Цей метод потрібен для Бізнес-правила №1
    boolean existsByEmail(String email);
}