package hr.library.service;

import hr.library.model.Admin;
import hr.library.model.Book;
import hr.library.model.Loan;
import hr.library.model.Member;
import hr.library.model.enums.BookStatus;
import hr.library.model.enums.LoanStatus;

import java.time.LocalDate;
import java.util.List;
/**
 * Facade for library operations.
 */
public class LibraryFacade {
    private final BookService bookService;
    private final MemberService memberService;
    private final AdminService adminService;
    private final LoanService loanService;

    /**
     * Instantiates a new {@link LibraryFacade} object.
     *
     * @param bookService the {@link BookService} to use
     * @param memberService the {@link MemberService} to use
     * @param adminService the {@link AdminService} to use
     * @param loanService the {@link LoanService} to use
     */
    public LibraryFacade(BookService bookService, MemberService memberService,
                         AdminService adminService, LoanService loanService) {
        this.bookService = bookService;
        this.memberService = memberService;
        this.adminService = adminService;
        this.loanService = loanService;
    }

    // Member operations
    /**
     * Authenticates a member by username.
     *
     * @param username the username of the member
     * @return the authenticated member
     */
    public Member authenticateMember(String username) {
        return memberService.findMemberByUsername(username);
    }

    /**
     * Retrieves a member profile by ID.
     *
     * @param memberId the ID of the member
     * @return the member profile
     */
    public Member getMemberProfile(Long memberId) {
        return memberService.findMemberById(memberId);
    }

    /**
     * Searches for available books.
     *
     * @return the list of available books
     */
    public List<Book> searchAvailableBooks() {
        return bookService.findByStatus(BookStatus.AVAILABLE);
    }

    /**
     * Borrows a book for a member.
     *
     * @param memberId the ID of the member
     * @param bookId the ID of the book
     * @param dueDate the due date for returning the book
     * @return the created loan
     */
    public Loan borrowBook(Long memberId, Long bookId, LocalDate dueDate) {
        return loanService.createLoan(memberId, bookId, dueDate);
    }

    /**
     * Returns a borrowed book.
     *
     * @param loanId the ID of the loan
     */
    public void returnBook(Long loanId) {
        loanService.returnBook(loanId);
    }

    /**
     * Retrieves loans for a member.
     *
     * @param member the member
     * @return the list of loans for the member
     */
    public List<Loan> getMemberLoans(Member member) {
        return loanService.findByMember(member);
    }

    // Admin operations
    /**
     * Authenticates an admin by username.
     *
     * @param username the username of the admin
     * @return the authenticated admin
     */
    public Admin authenticateAdmin(String username) {
        return adminService.findAdminByUsername(username);
    }

    /**
     * Registers a new member.
     *
     * @param member the member to register
     * @return the registered member
     */
    public Member registerNewMember(Member member) {
        return memberService.registerMember(member);
    }


    /**
     * Activates a member by ID.
     *
     * @param memberId the ID of the member
     */
    public void activateMember(Long memberId) {
        adminService.activateMember(memberId);
    }

    /**
     * Deletes a member by ID.
     *
     * @param memberId the ID of the member
     */
    public void deleteMember(Long memberId) {
        adminService.deleteMember(memberId);
    }

    /**
     * Retrieves all members.
     *
     * @return the list of all members
     */
    public List<Member> getAllMembers() {
        return adminService.findAllMembers();
    }

    /**
     * Retrieves members with overdue loans.
     *
     * @return the list of members with overdue loans
     */
    public List<Member> getMembersWithOverdueLoans() {
        return adminService.findMembersWithOverdueLoans();
    }

    /**
     * Adds a new book.
     *
     * @param book the book to add
     * @return the added book
     */
    public Book addBook(Book book) {
        return bookService.addBook(book);
    }


    /**
     * Deletes a book.
     *
     * @param book the book to delete
     */
    public void deleteBook(Book book) {
        bookService.deleteBook(book);
    }

    /**
     * Retrieves all books.
     *
     * @return the list of all books
     */
    public List<Book> getAllBooks() {
        return bookService.findAll();
    }

    /**
     * Retrieves all active loans.
     *
     * @return the list of all active loans
     */
    public List<Loan> getAllLoans() {
        return loanService.findByStatus(LoanStatus.ACTIVE);
    }

    /**
     * Retrieves all overdue loans.
     *
     * @return the list of all overdue loans
     */
    public List<Loan> getOverdueLoans() {
        return loanService.findOverdueLoans();
    }
}