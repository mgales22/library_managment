package hr.library.repository;

import hr.library.model.Loan;
import hr.library.model.Member;
import hr.library.model.enums.LoanStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class LoanRepositoryImpl implements LoanRepository {

    private final EntityManager em;

    public LoanRepositoryImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public Loan save(Loan loan) {
        try {
            em.getTransaction().begin();
            if (loan.getId() == null) {
                em.persist(loan);
            } else {
                loan = em.merge(loan);
            }
            em.getTransaction().commit();
            return loan;
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

    @Override
    public Optional<Loan> findById(Long id) {
        return Optional.ofNullable(em.find(Loan.class, id));
    }

    @Override
    public List<Loan> findByMember(Member member) {
        TypedQuery<Loan> query = em.createQuery(
                "SELECT l FROM Loan l WHERE l.member = :member", Loan.class);
        query.setParameter("member", member);
        return query.getResultList();
    }

    @Override
    public List<Loan> findByStatus(LoanStatus status) {
        TypedQuery<Loan> query = em.createQuery(
                "SELECT l FROM Loan l WHERE l.status = :status", Loan.class);
        query.setParameter("status", status);
        return query.getResultList();
    }

    @Override
    public List<Loan> findOverdueLoans() {
        TypedQuery<Loan> query = em.createQuery(
                "SELECT l FROM Loan l WHERE l.status = :status AND l.dueDate < :today",
                Loan.class);
        query.setParameter("status", LoanStatus.ACTIVE);
        query.setParameter("today", LocalDate.now());
        return query.getResultList();
    }

    @Override
    public List<Loan> findAll() {
        return em.createQuery("SELECT l FROM Loan l", Loan.class)
                .getResultList();
    }

    @Override
    public void delete(Loan loan) {
        try {
            em.getTransaction().begin();
            em.remove(em.merge(loan));
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }
}