package hr.library.view.frames;

import hr.library.model.Member;
import hr.library.service.AuthenticationService;

import javax.swing.*;
import java.awt.*;
import java.util.UUID;
/**
 * Frame for the member registration.
 */
public class RegistrationFrame extends JFrame {
    private final AuthenticationService authService;

    /**
     * Instantiates a new {@link RegistrationFrame} object.
     *
     * @param authService the authentication service
     */
    public RegistrationFrame(AuthenticationService authService) {
        this.authService = authService;

        setTitle("Library Management System - Registration");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        initializeComponents();
    }

    /**
     * Initializes the components of the frame.
     */
    private void initializeComponents() {
        // Title Panel
        JPanel titlePanel = new JPanel();
        JLabel titleLabel = new JLabel("Member Registration");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titlePanel.add(titleLabel);

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JTextField emailField = new JTextField();
        JTextField firstNameField = new JTextField();
        JTextField lastNameField = new JTextField();

        formPanel.add(new JLabel("Username:"));
        formPanel.add(usernameField);
        formPanel.add(new JLabel("Password:"));
        formPanel.add(passwordField);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);
        formPanel.add(new JLabel("First Name:"));
        formPanel.add(firstNameField);
        formPanel.add(new JLabel("Last Name:"));
        formPanel.add(lastNameField);

        // Button Panel
        JPanel buttonPanel = new JPanel();
        JButton registerButton = new JButton("Register");
        JButton cancelButton = new JButton("Cancel");
        buttonPanel.add(registerButton);
        buttonPanel.add(cancelButton);

        // Add panels to frame
        add(titlePanel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Register Button Action
        registerButton.addActionListener(e -> {
            try {
                // Collect data from fields
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                String email = emailField.getText();
                String firstName = firstNameField.getText();
                String lastName = lastNameField.getText();

                // Validate input
                if (validateFields(username, password, email, firstName, lastName)) {
                    // Create new member
                    Member newMember = new Member(username, password, email, firstName, lastName, generateMemberNumber());

                    // Call registration service
                    try {
                        authService.registerMember(newMember);
                        System.out.println("Member successfully registered: " + newMember.getUsername());
                        JOptionPane.showMessageDialog(this, "Registration successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } catch (Exception ex) {
                        System.err.println("Error during registration: " + ex.getMessage());
                        JOptionPane.showMessageDialog(this, "Registration failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }

                    // Confirmation and close
                    JOptionPane.showMessageDialog(this, "Registration successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Registration failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Cancel Button Action
        cancelButton.addActionListener(e -> dispose());
    }

    /**
     * Validates the input fields.
     *
     * @param username the username
     * @param password the password
     * @param email the email
     * @param firstName the first name
     * @param lastName the last name
     * @return true if all fields are valid, false otherwise
     */
    private boolean validateFields(String username, String password, String email, String firstName, String lastName) {
        if (username.trim().isEmpty() || password.trim().isEmpty() || email.trim().isEmpty() ||
                firstName.trim().isEmpty() || lastName.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            JOptionPane.showMessageDialog(this, "Invalid email format", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if (password.length() < 6) {
            JOptionPane.showMessageDialog(this, "Password must be at least 6 characters long", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    /**
     * Generates a unique member number.
     *
     * @return the generated member number
     */
    private String generateMemberNumber() {
        return "M" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}