package hr.library.view.frames;

import hr.library.model.Member;
import hr.library.service.MemberService;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private final MemberService memberService; // Servis za autentikaciju

    public LoginFrame(MemberService memberService) {
        this.memberService = memberService;

        // Postavljanje osnovnih parametara prozora
        setTitle("Library Management System - Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Gornji panel (naslov)
        JPanel topPanel = new JPanel();
        JLabel titleLabel = new JLabel("Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        topPanel.add(titleLabel);

        // Središnji panel (form za unos)
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField();
        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();
        formPanel.add(usernameLabel);
        formPanel.add(usernameField);
        formPanel.add(passwordLabel);
        formPanel.add(passwordField);

        // Donji panel (gumbi)
        JPanel buttonPanel = new JPanel();
        JButton loginButton = new JButton("Login");
        JButton exitButton = new JButton("Exit");
        buttonPanel.add(loginButton);
        buttonPanel.add(exitButton);

        // Dodavanje panela u glavni prozor
        add(topPanel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Akcije za gumbe
        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            handleLogin(username, password);
        });

        exitButton.addActionListener(e -> System.exit(0));
        setVisible(true);
    }

    private void handleLogin(String username, String password) {
        try {
            // Poziv MemberService za autentikaciju
            Member member = memberService.findMemberByUsername(username);
            if (member.getPassword().equals(password)) {
                JOptionPane.showMessageDialog(this, "Login successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                // Prebacivanje na odgovarajući dashboard
                if (member.getUserType().name().equals("ADMINISTRATOR")) {
                    // Otvori AdminDashboardFrame
                    new AdminDashboardFrame().setVisible(true);
                } else {
                    // Otvori MemberDashboardFrame
                    new MemberDashboardFrame().setVisible(true);
                }
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}