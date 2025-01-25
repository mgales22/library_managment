package hr.library.service;

import hr.library.exception.BookNotFoundException;
import hr.library.exception.LibraryException;
import hr.library.exception.LoanException;
import hr.library.exception.MemberNotFoundException;
import hr.library.model.Book;
import hr.library.model.Loan;
import hr.library.model.Member;
import hr.library.model.enums.LoanStatus;
import hr.library.repository.BookRepository;
import hr.library.repository.LoanRepository;
import hr.library.repository.MemberRepository;
import hr.library.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

//Implementacija pravila posudbe knjiga
//LoanService koordinira između Book i Member repozitorija pri stvaranju posudbe
public class LoanService {
    private final LoanRepository loanRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final EntityManager em;

    public LoanService(LoanRepository loanRepository,
                       BookRepository bookRepository,
                       MemberRepository memberRepository,
                       EntityManager em) {
        this.loanRepository = loanRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.em = em;
    }

    public Loan createLoan(Long memberId, Long bookId, LocalDate dueDate) {
        try {
            Member member = memberRepository.findById(memberId)
                    .orElseThrow(() -> new MemberNotFoundException("Member not found"));

            Book book = bookRepository.findById(bookId)
                    .orElseThrow(() -> new BookNotFoundException("Book not found"));

            if (!book.isAvailable()) {
                throw new LoanException("Book is not available");
            }

            Loan loan = new Loan(member, book, LocalDate.now(), dueDate);
            book.borrowCopy();
            bookRepository.save(book);
            return loanRepository.save(loan);
        } catch (Exception e) {
            throw new LoanException("Failed to create loan: " + e.getMessage());
        }
    }


    public void returnBook(Long loanId) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            Loan loan = loanRepository.findById(loanId)
                    .orElseThrow(() -> new LoanException("Loan not found"));

            if (loan.getStatus() != LoanStatus.ACTIVE) {
                throw new LoanException("Loan is not active");
            }

            Book book = loan.getBook();
            book.returnCopy();

            loan.setReturnDate(LocalDate.now());
            loan.setStatus(LoanStatus.RETURNED);

            em.merge(book);
            em.merge(loan);

            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw new LoanException("Failed to return book: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    public Loan findLoanById(Long id) {
        return loanRepository.findById(id)
                .orElseThrow(() -> new LoanException("Loan not found with ID: " + id));
    }

    public List<Loan> findByMember(Member member) {
        try {
            return loanRepository.findByMember(member);
        } catch (Exception e) {
            throw new LoanException("Failed to find loans for member: " + e.getMessage());
        }
    }

    public List<Loan> findByStatus(LoanStatus status) {
        try {
            return loanRepository.findByStatus(status);
        } catch (Exception e) {
            throw new LoanException("Failed to find loans by status: " + e.getMessage());
        }
    }

    public List<Loan> findOverdueLoans() {
        List<Loan> overdueLoans = loanRepository.findOverdueLoans();
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            for (Loan loan : overdueLoans) {
                if (loan.getStatus() == LoanStatus.ACTIVE) {
                    loan.setStatus(LoanStatus.OVERDUE);
                    em.merge(loan);
                }
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw new LoanException("Failed to update overdue loans: " + e.getMessage());
        } finally {
            em.close();
        }
        return overdueLoans;
    }

}