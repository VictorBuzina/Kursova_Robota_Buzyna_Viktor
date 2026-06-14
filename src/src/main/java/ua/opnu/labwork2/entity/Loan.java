package src.main.java.ua.opnu.labwork2.entity;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity @Table(name="loans") public class Loan {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private LocalDate loanDate; private LocalDate returnDate;
    @ManyToOne @JoinColumn(name="reader_id") private Reader reader;
    @ManyToOne @JoinColumn(name="book_id") private Book book;
}