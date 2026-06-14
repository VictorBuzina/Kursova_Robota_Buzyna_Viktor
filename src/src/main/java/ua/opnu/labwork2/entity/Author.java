package src.main.java.ua.opnu.labwork2.entity;
import jakarta.persistence.*;
import java.util.List;
@Entity @Table(name="authors") public class Author {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private String firstName; private String lastName;
    @OneToMany(mappedBy="author") private List<Book> books;
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
}