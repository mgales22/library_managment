package hr.library.repository;

import hr.library.model.Loan;
import hr.library.model.Member;
import hr.library.model.enums.LoanStatus;
import java.util.List;
import java.util.Optional;
/**
 * Repository for managing {@link Loan} entities.
 */
public interface LoanRepository {
    Loan save(Loan loan);
    Optional<Loan> findById(Long id);
    List<Loan> findByMember(Member member);
    List<Loan> findByStatus(LoanStatus status);
    List<Loan> findOverdueLoans();
    List<Loan> findAll();
    void delete(Loan loan);
}