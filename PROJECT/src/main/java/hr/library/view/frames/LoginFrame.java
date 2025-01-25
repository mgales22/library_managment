package hr.library.view.frames;

import hr.library.model.Admin;
import hr.library.model.Member;
import hr.library.model.User;
import hr.library.service.*;

import javax.swing.*;
import java.awt.*;

/**
 * Frame for the login screen.
 */
public class LoginFrame extends JFrame {
    private final AuthenticationService authService;
    private final BookService bookService;
    private final LoanService loanService;

    /**
     * Instantiates a new {@link LoginFrame} object.
     *
     * @param authService the authentication service
     * @param bookService the book service
     * @param loanService the loan service
     */
    public LoginFrame(AuthenticationService authService, BookService bookService, LoanService loanService) {
        this.authService = authService;
        this.bookService = bookService;
        this.loanService = loanService;

        setTitle("Library Management System - Login");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        initializeComponents();
    }
    /**
     * Initializes the components of the frame.
     */
    private void initializeComponents() {
        // Top panel with title and register button
        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Library System Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        topPanel.add(titleLabel, BorderLayout.CENTER);

        JButton registerButton = new JButton("Register");
        topPanel.add(registerButton, BorderLayout.EAST);

        // Form panel
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JTextField usernameField = new JTextField(20);
        JPasswordField passwordField = new JPasswordField(20);

        formPanel.add(new JLabel("Username:"));
        formPanel.add(usernameField);
        formPanel.add(new JLabel("Password:"));
        formPanel.add(passwordField);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));

        JButton loginButton = new JButton("Login");
        JButton exitButton = new JButton("Exit");

        buttonPanel.add(loginButton);
        buttonPanel.add(exitButton);

        // Event listeners
        loginButton.addActionListener(e -> handleLogin(usernameField.getText(), new String(passwordField.getPassword())));
        registerButton.addActionListener(e -> handleRegister());
        exitButton.addActionListener(e -> System.exit(0));

        // Add all panels to frame
        add(topPanel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * Handles the login action.
     *
     * @param username the username
     * @param password the password
     */
    private void handleLogin(String username, String password) {
        try {
            if (authService.authenticateUser(username, password)) {
                User user = authService.getUser(username);
                if (user instanceof Admin) {
                    new AdminDashboardFrame((Admin)user, authService, bookService, loanService).setVisible(true);
                } else {
                    new MemberDashboardFrame((Member)user, authService, bookService, loanService).setVisible(true);
                }
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Invalid username or password",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Login error: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    /**
     * Handles the register action.
     */
    private void handleRegister() {
        new RegistrationFrame(authService).setVisible(true);
    }
}