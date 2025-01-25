package hr.library.service;

import hr.library.exception.BookNotFoundException;
import hr.library.exception.LibraryException;
import hr.library.model.Book;
import hr.library.model.enums.BookStatus;
import hr.library.repository.BookRepository;
import hr.library.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;

import java.util.List;
import java.util.Optional;

//Odvajanje poslovne logike od repozitorija
//Upravljanje transakcijama između više repozitorija

public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book addBook(Book book) {
        try {
            EntityManager em = JPAUtil.getEntityManager();
            em.getTransaction().begin();
            Book savedBook;
            if (book.getId() == null) {
                em.persist(book);
                savedBook = book;
            } else {
                savedBook = em.merge(book);
            }
            em.getTransaction().commit();
            return savedBook;
        } catch (Exception e) {
            throw new LibraryException("Failed to add book: " + e.getMessage());
        }
    }

    public Book findBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with ID: " + id));
    }

    public Book findBookByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new BookNotFoundException("Book not found with ISBN: " + isbn));
    }

    public List<Book> findByAuthor(String author) {
        try {
            return bookRepository.findByAuthor(author);
        } catch (Exception e) {
            throw new LibraryException("Failed to find books by author: " + e.getMessage());
        }
    }

    public List<Book> findByStatus(BookStatus status) {
        try {
            return bookRepository.findByStatus(status);
        } catch (Exception e) {
            throw new LibraryException("Failed to find books by status: " + e.getMessage());
        }
    }

    public List<Book> findAll() {
        try {
            return bookRepository.findAll();
        } catch (Exception e) {
            throw new LibraryException("Failed to retrieve all books: " + e.getMessage());
        }
    }

    public void deleteBook(Book book) {
        try {
            EntityManager em = JPAUtil.getEntityManager();
            em.getTransaction().begin();

            // Obriši sve povezane posudbe prije brisanja knjige
            Query deleteLoansQuery = em.createQuery("DELETE FROM Loan l WHERE l.book.id = :bookId");
            deleteLoansQuery.setParameter("bookId", book.getId());
            deleteLoansQuery.executeUpdate();

            // Zatim obriši knjigu
            em.remove(em.contains(book) ? book : em.merge(book));
            em.getTransaction().commit();
        } catch (Exception e) {
            throw new LibraryException("Failed to delete book: " + e.getMessage());
        }
    }

    public boolean isBookAvailable(Long bookId) {
        try {
            return findBookById(bookId).isAvailable();
        } catch (BookNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new LibraryException("Failed to check book availability: " + e.getMessage());
        }
    }
}