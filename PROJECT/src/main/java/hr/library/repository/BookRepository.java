package hr.library.repository;

import hr.library.model.Book;
import hr.library.model.enums.BookStatus;
import java.util.List;
import java.util.Optional;
// Repozitorij pattern -  odvaja logiku pristupa podacima od poslovne logike aplikacije
// apstrakcija podatkovnog sloja
/**
 * Repository for managing {@link Book} entities.
 */
public interface BookRepository {
    Book save(Book book);
    Optional<Book> findById(Long id);
    Optional<Book> findByIsbn(String isbn);
    List<Book> findByAuthor(String author);
    List<Book> findByStatus(BookStatus status);
    List<Book> findAll();
    void delete(Book book);
}
