package hr.library.model;

import hr.library.model.enums.MemberStatus;
import hr.library.model.enums.UserType;
import hr.library.model.enums.LoanStatus;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Represents a member in the library system.
 */

@Entity
@Table(name = "members")
public class Member extends User {

    private static final int MAX_ACTIVE_LOANS = 3;

    @Column(name = "member_number", unique = true, nullable = false)
    private String memberNumber;

    @Column(name = "join_date", nullable = false)
    private LocalDate joinDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MemberStatus status;

    @OneToMany(mappedBy = "member", cascade = CascadeType.ALL)
    private Set<Loan> loans = new HashSet<>();

    protected Member() {
        super();
    }

    public Member(String username, String password, String email,
                  String firstName, String lastName, String memberNumber) {
        super(username, password, email, firstName, lastName, UserType.MEMBER);
        this.memberNumber = memberNumber;
        this.joinDate = LocalDate.now();
        this.status = MemberStatus.ACTIVE;
    }

    public boolean canBorrowBooks() {
        return status == MemberStatus.ACTIVE &&
                getActiveLoans().size() < MAX_ACTIVE_LOANS &&
                !hasOverdueLoans();
    }

    public Set<Loan> getActiveLoans() {
        return loans.stream()
                .filter(loan -> loan.getStatus() == LoanStatus.ACTIVE)
                .collect(Collectors.toSet());
    }

    public boolean hasOverdueLoans() {
        LocalDate today = LocalDate.now();
        return loans.stream()
                .anyMatch(loan -> loan.getStatus() == LoanStatus.ACTIVE &&
                        loan.getDueDate().isBefore(today));
    }

    public Set<Loan> getOverdueLoans() {
        LocalDate today = LocalDate.now();
        return loans.stream()
                .filter(loan -> loan.getStatus() == LoanStatus.ACTIVE &&
                        loan.getDueDate().isBefore(today))
                .collect(Collectors.toSet());
    }


    public String getMemberNumber() {
        return memberNumber;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public MemberStatus getStatus() {
        return status;
    }

    public void setStatus(MemberStatus status) {
        this.status = status;
    }

    public Set<Loan> getLoans() {
        return loans;
    }

    public void addLoan(Loan loan) {
        if (canBorrowBooks()) {
            loans.add(loan);
            loan.setMember(this);
        } else {
            throw new IllegalStateException("Member cannot borrow more books");
        }
    }

    public void removeLoan(Loan loan) {
        loans.remove(loan);
        loan.setMember(null);
    }
}