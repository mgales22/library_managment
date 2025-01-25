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
import java.time.LocalDate;
import java.util.List;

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
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Member member = memberRepository.findById(memberId)
                    .orElseThrow(() -> new MemberNotFoundException("Member not found with ID: " + memberId));
            Book book = bookRepository.findById(bookId)
                    .orElseThrow(() -> new BookNotFoundException("Book not found with ID: " + bookId));
            if (!book.isAvailable()) {
                throw new LoanException("Book is not available");
            }
            Loan loan = new Loan(member, book, LocalDate.now(), dueDate);
            book.borrowCopy();
            loanRepository.save(loan);
            em.getTransaction().commit();
            return loan;
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new LoanException("Failed to create loan: " + e.getMessage());
        } finally {
            em.close();
        }
    }


    public void returnBook(Long loanId) {
        try {
            em.getTransaction().begin();

            Loan loan = loanRepository.findById(loanId)
                    .orElseThrow(() -> new LoanException("Loan not found with ID: " + loanId));

            if (loan.getStatus() != LoanStatus.ACTIVE) {
                throw new LoanException("Loan is not active");
            }

            Book book = loan.getBook();
            book.returnCopy();
            bookRepository.save(book);

            loan.setReturnDate(LocalDate.now());
            loan.setStatus(LoanStatus.RETURNED);
            loanRepository.save(loan);

            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new LoanException("Failed to return book: " + e.getMessage());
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
        try {
            return loanRepository.findOverdueLoans();
        } catch (Exception e) {
            throw new LoanException("Failed to find overdue loans: " + e.getMessage());
        }
    }

    public Member findMemberByUsername(String username) {
        return memberRepository.findByUsername(username)
                .orElseThrow(() -> new MemberNotFoundException("Member not found with username: " + username));
    }

    public Book findBookByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new BookNotFoundException("Book not found with ISBN: " + isbn));
    }
}