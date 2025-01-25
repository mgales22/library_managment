package hr.library.model;

import hr.library.model.enums.UserType;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
/**
 * Represents an administrator in the library system.
 */
@Entity
@Table(name = "admins")
public class Admin extends User {

    private String adminCode;
    private LocalDateTime lastSystemCheck;

    protected Admin() {
        super();
    }

    public Admin(String username, String password, String email,
                 String firstName, String lastName, String adminCode) {
        super(username, password, email, firstName, lastName, UserType.ADMINISTRATOR);
        this.adminCode = adminCode;
    }

    public void setAdminCode(String adminCode) {
        this.adminCode = adminCode;
    }

    public String getAdminCode() {
        return adminCode;
    }

    public LocalDateTime getLastSystemCheck() {
        return lastSystemCheck;
    }

    public void setLastSystemCheck(LocalDateTime lastSystemCheck) {
        this.lastSystemCheck = lastSystemCheck;
    }
}