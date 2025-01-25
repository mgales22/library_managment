package hr.library.model;

import hr.library.model.enums.LoanStatus;
import jakarta.persistence.*;
import java.time.LocalDate;
/**
 * Entity representing a loan of a book to a member.
 */
@Entity
@Table(name = "loans")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @Column(name = "loan_date", nullable = false)
    private LocalDate loanDate;

    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @Column(name = "return_date")
    private LocalDate returnDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanStatus status;

    protected Loan() {}

    /**
     * Creates a new loan with the given parameters.
     *
     * @param member the member who is borrowing the book
     * @param book the book being borrowed
     * @param loanDate the date the book was borrowed
     * @param dueDate the date the book is due to be returned
     */
    public Loan(Member member, Book book, LocalDate loanDate, LocalDate dueDate) {
        this.member = member;
        this.book = book;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.status = LoanStatus.ACTIVE;
    }

    public Long getId() {
        return id;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    /**
     * Sets the date the book was returned and updates the status of the loan.
     *
     * @param returnDate the date the book was returned
     */
    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
        if (returnDate != null) {
            this.status = LoanStatus.RETURNED;
        }
    }

    /**
     * Calculates the number of days the loan is overdue.
     *
     * @return the number of days the loan is overdue
     */
    public LoanStatus getStatus() {
        return status;
    }

    /**
     * Sets the status of the loan.
     *
     * @param status the status of the loan
     */
    public void setStatus(LoanStatus status) {
        this.status = status;
    }
}
