package hr.library;

import hr.library.model.Book;
import hr.library.model.enums.BookStatus;
import hr.library.repository.BookRepository;
import hr.library.exception.BookNotFoundException;
import hr.library.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.util.Optional;

public class BookServiceTest {
    private BookRepository bookRepository;
    private BookService bookService;
    private Book testBook;

    @BeforeEach
    void setUp() {
        bookRepository = mock(BookRepository.class);
        bookService = new BookService(bookRepository);
        testBook = new Book("123456", "Test Book", "Test Author", 2024, "Test Publisher", 1);
    }

    @Test
    void findBookById_ExistingBook_ReturnsBook() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook));
        Book found = bookService.findBookById(1L);
        assertEquals(testBook, found);
    }

    @Test
    void findBookById_NonExistingBook_ThrowsException() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(BookNotFoundException.class, () -> bookService.findBookById(1L));
    }
}
