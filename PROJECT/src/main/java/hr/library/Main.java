package hr.library;

import hr.library.service.MemberService;
import hr.library.util.JPAUtil;
import hr.library.view.frames.LoginFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Ovdje se pokreće LoginFrame
            LoginFrame loginFrame = new LoginFrame(new MemberService(null)); // Kreirajte odgovarajući MemberService
            loginFrame.setVisible(true);
        });

        // Opcionalno zatvorite JPA EntityManagerFactory pri izlasku
        Runtime.getRuntime().addShutdownHook(new Thread(() -> JPAUtil.closeEntityManagerFactory()));
    }
}
