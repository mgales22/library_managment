package hr.library;

import hr.library.repository.*;
import hr.library.service.*;
import hr.library.util.JPAUtil;
import hr.library.view.frames.LoginFrame;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import javax.swing.*;

//TESTING THE APPLICATION UI
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                EntityManagerFactory emf = Persistence.createEntityManagerFactory("libraryPU");
                EntityManager em = emf.createEntityManager();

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

                LoginFrame loginFrame = new LoginFrame(adminService, memberService, bookService, loanService);
                loginFrame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null,
                        "Failed to initialize application: " + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        });
    }
}