package src.main.java.ua.opnu.labwork2.entity;
import jakarta.persistence.*;
import java.util.List;
@Entity @Table(name="categories") public class Category {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private String name; private String description;
    @ManyToMany @JoinTable(name="book_category", joinColumns=@JoinColumn(name="category_id"), inverseJoinColumns=@JoinColumn(name="book_id")) private List<Book> books;
}