package hr.library.repository;

import hr.library.model.Book;
import hr.library.model.enums.BookStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;
/**
 * JPA implementation of the {@link BookRepository} interface.
 */
public class BookRepositoryImpl implements BookRepository {

    private final EntityManager em;

    /**
     * Instantiates a new {@link BookRepositoryImpl} object.
     *
     * @param em the {@link EntityManager} to use
     */
    public BookRepositoryImpl(EntityManager em) {
        this.em = em;
    }

    /**
     * Persists the given {@link Book} entity.
     *
     * @param book the entity to save
     * @return the saved entity
     */
    @Override
    public Book save(Book book) {
        if (book.getId() == null) {
            em.persist(book);
        } else {
            book = em.merge(book);
        }
        return book;
    }


    /**
     * Finds an {@link Book} entity with the given ID.
     *
     * @param id the ID of the entity to find
     * @return an {@link Optional} containing the entity, or an empty {@link Optional} if not found
     */
    @Override
    public Optional<Book> findById(Long id) {
        return Optional.ofNullable(em.find(Book.class, id));
    }

    /**
     * Finds an {@link Book} entity with the given ISBN.
     *
     * @param isbn the ISBN of the entity to find
     * @return an {@link Optional} containing the entity, or an empty {@link Optional} if not found
     */
    @Override
    public Optional<Book> findByIsbn(String isbn) {
        TypedQuery<Book> query = em.createQuery(
                "SELECT b FROM Book b WHERE b.isbn = :isbn", Book.class);
        query.setParameter("isbn", isbn);
        return query.getResultStream().findFirst();
    }

    /**
     * Finds all {@link Book} entities with the given author.
     *
     * @param author the author of the entities to find
     * @return a list of entities
     */
    @Override
    public List<Book> findByAuthor(String author) {
        TypedQuery<Book> query = em.createQuery(
                "SELECT b FROM Book b WHERE b.author LIKE :author", Book.class);
        query.setParameter("author", "%" + author + "%");
        return query.getResultList();
    }

    /**
     * Returns a list of all {@link Book} entities with the given status.
     *
     * @param status the status of the entities to find
     * @return a list of entities
     */
    @Override
    public List<Book> findByStatus(BookStatus status) {
        TypedQuery<Book> query = em.createQuery(
                "SELECT b FROM Book b WHERE b.status = :status", Book.class);
        query.setParameter("status", status);
        return query.getResultList();
    }

    /**
     * Returns a list of all {@link Book} entities.
     *
     * @return a list of all entities
     */
    @Override
    public List<Book> findAll() {
        return em.createQuery("SELECT b FROM Book b", Book.class)
                .getResultList();
    }

    /**
     * Deletes the given {@link Book} entity.
     *
     * @param book the entity to delete
     */
    @Override
    public void delete(Book book) {
        em.remove(em.contains(book) ? book : em.merge(book));
    }

}