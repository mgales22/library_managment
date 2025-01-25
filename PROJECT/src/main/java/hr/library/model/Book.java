package hr.library.model;

import hr.library.model.enums.BookStatus;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;
/**
 * Entity representing a book in the library.
 */
@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String isbn;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(name = "publication_year")
    private Integer publicationYear;

    @Column
    private String publisher;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookStatus status;

    @Column
    private String description;

    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL)
    private Set<Loan> loans = new HashSet<>();

    @Column(name = "total_copies", nullable = false)
    private Integer totalCopies;

    @Column(name = "available_copies", nullable = false)
    private Integer availableCopies;

    protected Book() {}

    /**
     * Creates a new book with the given parameters.
     *
     * @param isbn the ISBN of the book
     * @param title the title of the book
     * @param author the author of the book
     * @param publicationYear the publication year of the book
     * @param publisher the publisher of the book
     * @param totalCopies the total number of copies of the book
     */
    public Book(String isbn, String title, String author, Integer publicationYear,
                String publisher, Integer totalCopies) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.publisher = publisher;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
        this.status = BookStatus.AVAILABLE;
    }

    public Long getId() {
        return id;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public Integer getPublicationYear() {
        return publicationYear;
    }

    public String getPublisher() {
        return publisher;
    }

    public BookStatus getStatus() {
        return status;
    }

    public String getDescription() {
        return description;
    }

    public Integer getTotalCopies() {
        return totalCopies;
    }

    public Integer getAvailableCopies() {
        return availableCopies;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStatus(BookStatus status) {
        this.status = status;
    }

    public boolean isAvailable() {
        return availableCopies > 0;
    }

    /**
     * Borrows a copy of the book.
     *
     * @return {@code true} if the book was successfully borrowed, {@code false} otherwise
     */
    public boolean borrowCopy() {
        if (isAvailable()) {
            availableCopies--;
            if (availableCopies == 0) {
                status = BookStatus.LOANED;
            }
            return true;
        }
        return false;
    }

    /**
     * Returns a copy of the book.
     */
    public void returnCopy() {
        if (availableCopies < totalCopies) {
            availableCopies++;
            if (availableCopies > 0) {
                status = BookStatus.AVAILABLE;
            }
        }
    }
}