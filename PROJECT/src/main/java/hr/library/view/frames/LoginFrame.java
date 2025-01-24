package hr.library.view.frames;

import hr.library.model.Admin;
import hr.library.model.Member;
import hr.library.service.AdminService;
import hr.library.service.BookService;
import hr.library.service.LoanService;
import hr.library.service.MemberService;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private final AdminService adminService;
    private final MemberService memberService;
    private final BookService bookService;
    private final LoanService loanService;

    public LoginFrame(AdminService adminService, MemberService memberService,
                      BookService bookService, LoanService loanService) {
        this.adminService = adminService;
        this.memberService = memberService;
        this.bookService = bookService;
        this.loanService = loanService;

        setTitle("Library Management System - Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        initializeComponents();
    }

    private void initializeComponents() {
        JPanel topPanel = new JPanel();
        JLabel titleLabel = new JLabel("Library System Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        topPanel.add(titleLabel);

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField(20);
        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField(20);

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(usernameLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(usernameField, gbc);
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(passwordLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(passwordField, gbc);

        JPanel buttonPanel = new JPanel();
        JButton loginButton = new JButton("Login");
        JButton exitButton = new JButton("Exit");

        loginButton.addActionListener(e -> handleLogin(usernameField.getText(), new String(passwordField.getPassword())));
        exitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(loginButton);
        buttonPanel.add(exitButton);

        add(topPanel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void handleLogin(String username, String password) {
        try {
            // Try admin login
            try {
                Admin admin = adminService.findAdminByUsername(username);
                if (admin.getPassword().equals(password)) {
                    new AdminDashboardFrame(admin, adminService, bookService, loanService).setVisible(true);
                    dispose();
                    return;
                }
            } catch (Exception ignored) {}

            // Try member login
            try {
                Member member = memberService.findMemberByUsername(username);
                if (member.getPassword().equals(password)) {
                    new MemberDashboardFrame(member, memberService, bookService, loanService).setVisible(true);
                    dispose();
                    return;
                }
            } catch (Exception ignored) {}

            JOptionPane.showMessageDialog(this,
                    "Invalid username or password",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Login error: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}