package hr.library.service;

import hr.library.model.Book;
import hr.library.model.Loan;
import hr.library.model.Member;
import hr.library.model.enums.BookStatus;
import hr.library.model.enums.LoanStatus;
import hr.library.model.enums.MemberStatus;

import java.time.LocalDate;
import java.util.List;

public class LibraryFacade {
    private final BookService bookService;
    private final MemberService memberService;
    private final LoanService loanService;

    public LibraryFacade(BookService bookService, MemberService memberService, LoanService loanService) {
        this.bookService = bookService;
        this.memberService = memberService;
        this.loanService = loanService;
    }

    public Book addBook(Book book) {
        return bookService.addBook(book);
    }

    public Book findBookById(Long id) {
        return bookService.findBookById(id);
    }

    public Book findBookByIsbn(String isbn) {
        return bookService.findBookByIsbn(isbn);
    }

    public List<Book> findBooksByAuthor(String author) {
        return bookService.findByAuthor(author);
    }

    public List<Book> findBooksByStatus(BookStatus status) {
        return bookService.findByStatus(status);
    }

    public List<Book> findAllBooks() {
        return bookService.findAll();
    }

    public void deleteBook(Book book) {
        bookService.deleteBook(book);
    }

    public Member registerMember(Member member) {
        return memberService.registerMember(member);
    }

    public Member findMemberById(Long id) {
        return memberService.findMemberById(id);
    }

    public Member findMemberByNumber(String memberNumber) {
        return memberService.findMemberByNumber(memberNumber);
    }

    public Member findMemberByUsername(String username) {
        return memberService.findMemberByUsername(username);
    }

    public void suspendMember(Long memberId) {
        memberService.suspendMember(memberId);
    }

    public void activateMember(Long memberId) {
        memberService.activateMember(memberId);
    }

    public List<Member> findMembersWithOverdueLoans() {
        return memberService.findMembersWithOverdueLoans();
    }

    public List<Member> findMembersByStatus(MemberStatus status) {
        return memberService.findByStatus(status);
    }

    public List<Member> findAllMembers() {
        return memberService.findAll();
    }

    public Loan createLoan(Long memberId, Long bookId, LocalDate dueDate) {
        return loanService.createLoan(memberId, bookId, dueDate);
    }

    public void returnBook(Long loanId) {
        loanService.returnBook(loanId);
    }

    public Loan findLoanById(Long id) {
        return loanService.findLoanById(id);
    }

    public List<Loan> findLoansByMember(Member member) {
        return loanService.findByMember(member);
    }

    public List<Loan> findLoansByStatus(LoanStatus status) {
        return loanService.findByStatus(status);
    }

    public List<Loan> findOverdueLoans() {
        return loanService.findOverdueLoans();
    }
}
