//package hr.library;
//
//import static org.mockito.Mockito.*;
//import static org.junit.jupiter.api.Assertions.*;
//
//import hr.library.exception.LoanException;
//import hr.library.model.*;
//import hr.library.model.enums.*;
//import hr.library.repository.*;
//import hr.library.service.LoanService;
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.EntityTransaction;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import java.time.LocalDate;
//import java.util.Optional;
//
//@ExtendWith(MockitoExtension.class)
//class LoanServiceTest {
//
//    @Mock
//    private EntityManager entityManager;
//
//    @Mock
//    private LoanRepository loanRepository;
//
//    @Mock
//    private BookRepository bookRepository;
//
//    @Mock
//    private MemberRepository memberRepository;
//
//    @Mock
//    private EntityTransaction transaction;
//
//    private LoanService loanService;
//
//    @BeforeEach
//    void setUp() {
//        loanService = new LoanService(loanRepository, bookRepository, memberRepository, entityManager);
//    }
//
//    @Test
//    void createLoan_ValidLoan_Success() {
//        // Arrange
//        Book book = mock(Book.class);
//        Member member = mock(Member.class);
//
//        when(book.isAvailable()).thenReturn(true);
//        when(memberRepository.findById(1L)).thenReturn(Optional.of(member));
//        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
//        when(loanRepository.save(any(Loan.class))).thenAnswer(i -> i.getArgument(0));
//
//        // Act
//        Loan loan = loanService.createLoan(1L, 1L, LocalDate.now().plusDays(14));
//
//        // Assert
//        assertNotNull(loan);
//        assertEquals(member, loan.getMember());
//        assertEquals(book, loan.getBook());
//        verify(book).borrowCopy();
//        verify(loanRepository).save(any(Loan.class));
//    }
//
//    @Test
//    void returnBook_ValidLoan_Success() {
//        // Arrange
//        Book book = mock(Book.class);
//        Member member = mock(Member.class);
//        Loan loan = new Loan(member, book, LocalDate.now(), LocalDate.now().plusDays(14));
//        loan.setStatus(LoanStatus.ACTIVE);
//
//        when(entityManager.getTransaction()).thenReturn(transaction);
//        when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));
//        when(loanRepository.save(any(Loan.class))).thenReturn(loan);
//
//        // Act
//        loanService.returnBook(1L);
//
//        // Assert
//        assertEquals(LoanStatus.RETURNED, loan.getStatus());
//        assertNotNull(loan.getReturnDate());
//        verify(book).returnCopy();
//        verify(transaction).begin();
//        verify(transaction).commit();
//    }
//
//    @Test
//    void returnBook_NonExistentLoan_ThrowsException() {
//        // Arrange
//        when(entityManager.getTransaction()).thenReturn(transaction);
//        when(loanRepository.findById(1L)).thenReturn(Optional.empty());
//
//        // Act & Assert
//        assertThrows(LoanException.class, () -> loanService.returnBook(1L));
//        verify(transaction).begin();
//        verify(transaction).rollback();
//    }
//}