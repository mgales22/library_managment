package hr.library;

import hr.library.repository.*;
import hr.library.service.*;
import hr.library.util.JPAUtil;
import hr.library.view.frames.LoginFrame;
import hr.library.view.frames.RegistrationFrame;
import jakarta.persistence.EntityManager;

import javax.swing.*;
/**
 * Main class of the application.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            EntityManager em = JPAUtil.getEntityManager();
            initializeServices(em);
        });
    }

    /**
     * Initializes the services and the main frame of the application.
     *
     * @param em the {@link EntityManager} to use
     */
    private static void initializeServices(EntityManager em) {
        System.out.println("EntityManager state: " + em.isOpen()); //debug


        // Repositories
        AdminRepository adminRepo = new AdminRepositoryImpl(em);
        MemberRepository memberRepo = new MemberRepositoryImpl(em);
        BookRepository bookRepo = new BookRepositoryImpl(em);
        LoanRepository loanRepo = new LoanRepositoryImpl(em);

        // Services
        AdminService adminService = new AdminService(adminRepo, memberRepo);
        MemberService memberService = new MemberService(memberRepo);
        BookService bookService = new BookService(bookRepo);
        LoanService loanService = new LoanService(loanRepo, bookRepo, memberRepo, em);
        AuthenticationService authService = new AuthenticationService(adminService, memberService);

        LoginFrame loginFrame = new LoginFrame(authService, bookService, loanService);
        loginFrame.setVisible(true);
    }

}
