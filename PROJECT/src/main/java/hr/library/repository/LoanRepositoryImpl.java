package hr.library.repository;

import hr.library.model.Loan;
import hr.library.model.Member;
import hr.library.model.enums.LoanStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * JPA implementation of the {@link LoanRepository} interface.
 */
public class LoanRepositoryImpl implements LoanRepository {

    private final EntityManager em;

    /**
     * Instantiates a new {@link LoanRepositoryImpl} object.
     *
     * @param em the {@link EntityManager} to use
     */
    public LoanRepositoryImpl(EntityManager em) {
        this.em = em;
    }

    /**
     * Persists the given {@link Loan} entity.
     *
     * @param loan the entity to save
     * @return the saved entity
     */
    @Override
    public Loan save(Loan loan) {
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            if (loan.getId() == null) {
                em.persist(loan);
            } else {
                loan = em.merge(loan);
            }
            transaction.commit();
            return loan;
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Failed to save loan: " + e.getMessage());
        }
    }

    /**
     * Finds a {@link Loan} entity with the given ID.
     *
     * @param id the ID of the entity to find
     * @return an {@link Optional} containing the entity, or an empty {@link Optional} if not found
     */
    @Override
    public Optional<Loan> findById(Long id) {
        return Optional.ofNullable(em.find(Loan.class, id));
    }

    /**
     * Finds all {@link Loan} entities for the given {@link Member}.
     *
     * @param member the member to find loans for
     * @return a list of loans for the member
     */
    @Override
    public List<Loan> findByMember(Member member) {
        TypedQuery<Loan> query = em.createQuery(
                "SELECT l FROM Loan l WHERE l.member = :member", Loan.class);
        query.setParameter("member", member);
        return query.getResultList();
    }

    /**
     * Finds all {@link Loan} entities with the given status.
     *
     * @param status the status of the loans to find
     * @return a list of loans with the given status
     */
    @Override
    public List<Loan> findByStatus(LoanStatus status) {
        TypedQuery<Loan> query = em.createQuery(
                "SELECT l FROM Loan l WHERE l.status = :status", Loan.class);
        query.setParameter("status", status);
        return query.getResultList();
    }

    /**
     * Finds all {@link Loan} entities that are overdue.
     *
     * @return a list of overdue loans
     */
    @Override
    public List<Loan> findOverdueLoans() {
        TypedQuery<Loan> query = em.createQuery(
                "SELECT l FROM Loan l WHERE l.status = :status AND l.dueDate < :today",
                Loan.class);
        query.setParameter("status", LoanStatus.ACTIVE);
        query.setParameter("today", LocalDate.now());
        return query.getResultList();
    }

    /**
     * Returns a list of all {@link Loan} entities.
     *
     * @return a list of all entities
     */
    @Override
    public List<Loan> findAll() {
        return em.createQuery("SELECT l FROM Loan l", Loan.class)
                .getResultList();
    }

    /**
     * Deletes the given {@link Loan} entity.
     *
     * @param loan the entity to delete
     */
    @Override
    public void delete(Loan loan) {
        em.remove(em.contains(loan) ? loan : em.merge(loan));
    }

}