package hr.library;

import hr.library.repository.*;
import hr.library.service.*;
import hr.library.util.JPAUtil;
import hr.library.view.frames.LoginFrame;
import hr.library.view.frames.RegistrationFrame;
import jakarta.persistence.EntityManager;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            EntityManager em = JPAUtil.getEntityManager();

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

            // TEST: Prikaži registracijski ekran
            RegistrationFrame registrationFrame = new RegistrationFrame(authService);
            registrationFrame.setVisible(true);

            // TEST: Nakon zatvaranja registracijskog ekrana prikaži login ekran
            registrationFrame.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(java.awt.event.WindowEvent e) {
                    // Prikaži ekran za prijavu nakon registracije
                    LoginFrame loginFrame = new LoginFrame(authService, bookService, loanService);
                    loginFrame.setVisible(true);
                }
            });
        });

        // Zatvaranje EntityManagerFactory pri gašenju aplikacije
        Runtime.getRuntime().addShutdownHook(new Thread(JPAUtil::closeEntityManagerFactory));
    }
}
