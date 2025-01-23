package hr.library;

import hr.library.model.Book;
import hr.library.model.Loan;
import hr.library.model.Member;
import hr.library.repository.BookRepository;
import hr.library.repository.LoanRepository;
import hr.library.repository.MemberRepository;
import hr.library.service.LoanService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

public class LoanServiceTest {
    private LoanRepository loanRepository;
    private BookRepository bookRepository;
    private MemberRepository memberRepository;
    private EntityManager entityManager;
    private LoanService loanService;
    private Book testBook;
    private Member testMember;
    private Loan testLoan;

    @BeforeEach
    void setUp() {
        loanRepository = mock(LoanRepository.class);
        bookRepository = mock(BookRepository.class);
        memberRepository = mock(MemberRepository.class);
        entityManager = mock(EntityManager.class);

        loanService = new LoanService(loanRepository, bookRepository, memberRepository, entityManager);

        testBook = new Book("123456", "Test Book", "Test Author", 2024, "Test Publisher", 1);
        testMember = new Member("testuser", "password", "test@test.com", "Test", "User", "M001");
        testLoan = new Loan(testMember, testBook, LocalDate.now(), LocalDate.now().plusDays(14));
    }

    @Test
    void createLoan_ValidLoan_Success() {
        when(memberRepository.findById(1L)).thenReturn(Optional.of(testMember));
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook));
        when(loanRepository.save(any(Loan.class))).thenReturn(testLoan);
        when(entityManager.getTransaction()).thenReturn(mock(EntityTransaction.class));

        Loan created = loanService.createLoan(1L, 1L, LocalDate.now().plusDays(14));
        assertNotNull(created);
    }

    @Test
    void returnBook_ActiveLoan_Success() {
        when(loanRepository.findById(1L)).thenReturn(Optional.of(testLoan));
        when(entityManager.getTransaction()).thenReturn(mock(EntityTransaction.class));

        assertDoesNotThrow(() -> loanService.returnBook(1L));
    }
}

