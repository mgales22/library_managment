package hr.library.repository;

import hr.library.model.Book;
import hr.library.model.enums.BookStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

public class BookRepositoryImpl implements BookRepository {

    private final EntityManager em;

    public BookRepositoryImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public Book save(Book book) {
        try {
            em.getTransaction().begin();
            if (book.getId() == null) {
                em.persist(book);
            } else {
                book = em.merge(book);
            }
            em.getTransaction().commit();
            return book;
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

    @Override
    public Optional<Book> findById(Long id) {
        return Optional.ofNullable(em.find(Book.class, id));
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        TypedQuery<Book> query = em.createQuery(
                "SELECT b FROM Book b WHERE b.isbn = :isbn", Book.class);
        query.setParameter("isbn", isbn);
        return query.getResultStream().findFirst();
    }

    @Override
    public List<Book> findByAuthor(String author) {
        TypedQuery<Book> query = em.createQuery(
                "SELECT b FROM Book b WHERE b.author LIKE :author", Book.class);
        query.setParameter("author", "%" + author + "%");
        return query.getResultList();
    }

    @Override
    public List<Book> findByStatus(BookStatus status) {
        TypedQuery<Book> query = em.createQuery(
                "SELECT b FROM Book b WHERE b.status = :status", Book.class);
        query.setParameter("status", status);
        return query.getResultList();
    }

    @Override
    public List<Book> findAll() {
        return em.createQuery("SELECT b FROM Book b", Book.class)
                .getResultList();
    }

    @Override
    public void delete(Book book) {
        try {
            em.getTransaction().begin();
            em.remove(em.merge(book));
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }
}