package hr.library.service;

import hr.library.model.Admin;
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
    private final AdminService adminService;
    private final LoanService loanService;

    public LibraryFacade(BookService bookService, MemberService memberService,
                         AdminService adminService, LoanService loanService) {
        this.bookService = bookService;
        this.memberService = memberService;
        this.adminService = adminService;
        this.loanService = loanService;
    }

    // Member operations
    public Member authenticateMember(String username) {
        return memberService.findMemberByUsername(username);
    }

    public Member getMemberProfile(Long memberId) {
        return memberService.findMemberById(memberId);
    }

    public List<Book> searchAvailableBooks() {
        return bookService.findByStatus(BookStatus.AVAILABLE);
    }

    public Loan borrowBook(Long memberId, Long bookId, LocalDate dueDate) {
        return loanService.createLoan(memberId, bookId, dueDate);
    }

    public void returnBook(Long loanId) {
        loanService.returnBook(loanId);
    }

    public List<Loan> getMemberLoans(Member member) {
        return loanService.findByMember(member);
    }

    // Admin operations
    public Admin authenticateAdmin(String username) {
        return adminService.findAdminByUsername(username);
    }

    public Member registerNewMember(Member member) {
        return memberService.registerMember(member);
    }

    public void suspendMember(Long memberId) {
        adminService.suspendMember(memberId);
    }

    public void activateMember(Long memberId) {
        adminService.activateMember(memberId);
    }

    public void deleteMember(Long memberId) {
        adminService.deleteMember(memberId);
    }

    public List<Member> getAllMembers() {
        return adminService.findAllMembers();
    }

    public List<Member> getMembersByStatus(MemberStatus status) {
        return adminService.findMembersByStatus(status);
    }

    public List<Member> getMembersWithOverdueLoans() {
        return adminService.findMembersWithOverdueLoans();
    }

    public Book addBook(Book book) {
        return bookService.addBook(book);
    }

    public void deleteBook(Book book) {
        bookService.deleteBook(book);
    }

    public List<Book> getAllBooks() {
        return bookService.findAll();
    }

    public List<Loan> getAllLoans() {
        return loanService.findByStatus(LoanStatus.ACTIVE);
    }

    public List<Loan> getOverdueLoans() {
        return loanService.findOverdueLoans();
    }
}