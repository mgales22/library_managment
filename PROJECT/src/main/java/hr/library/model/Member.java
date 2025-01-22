package hr.library.model;

import hr.library.model.enums.MemberStatus;
import hr.library.model.enums.UserType;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "members")
public class Member extends User {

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
        loans.add(loan);
        loan.setMember(this);
    }

    public void removeLoan(Loan loan) {
        loans.remove(loan);
        loan.setMember(null);
    }
}
