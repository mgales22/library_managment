package hr.library.view.frames;

import hr.library.model.Admin;
import hr.library.service.AdminService;
import hr.library.service.AuthenticationService;
import hr.library.service.BookService;
import hr.library.service.LoanService;

import javax.swing.*;
import java.awt.*;

public class AdminDashboardFrame extends JFrame {
    private final Admin admin;
    private final AuthenticationService authService;
    private final BookService bookService;
    private final LoanService loanService;

    public AdminDashboardFrame(Admin admin, AuthenticationService authService,
                               BookService bookService, LoanService loanService) {
        this.admin = admin;
        this.authService = authService;
        this.bookService = bookService;
        this.loanService = loanService;

        setTitle("Library Management System - Admin Dashboard");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        initializeComponents();
    }

    private void initializeComponents() {
        // Top Panel
        JPanel topPanel = new JPanel();
        JLabel titleLabel = new JLabel("Admin Dashboard - " + admin.getUsername());
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        topPanel.add(titleLabel);

        // Center Panel with Grid Layout
        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton manageBooksButton = createStyledButton("Manage Books", "Book management");
        JButton manageMembersButton = createStyledButton("Manage Members", "Member management");
        JButton viewReportsButton = createStyledButton("View Reports", "View library reports");
        JButton logoutButton = createStyledButton("Logout", "Exit to login screen");

        centerPanel.add(manageBooksButton);
        centerPanel.add(manageMembersButton);
        centerPanel.add(viewReportsButton);
        centerPanel.add(logoutButton);

        // Add components to frame
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        // Button Actions
        manageBooksButton.addActionListener(e -> handleManageBooks());
        manageMembersButton.addActionListener(e -> handleManageMembers());
        viewReportsButton.addActionListener(e -> handleViewReports());
        logoutButton.addActionListener(e -> handleLogout());
    }

    private JButton createStyledButton(String text, String tooltip) {
        JButton button = new JButton(text);
        button.setToolTipText(tooltip);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        return button;
    }

    private void handleManageBooks() {
        // Implement book management functionality
        JOptionPane.showMessageDialog(this, "Book Management Module",
                "Coming Soon", JOptionPane.INFORMATION_MESSAGE);
    }

    private void handleManageMembers() {
        // Implement member management functionality
        JOptionPane.showMessageDialog(this, "Member Management Module",
                "Coming Soon", JOptionPane.INFORMATION_MESSAGE);
    }

    private void handleViewReports() {
        // Implement reports functionality
        JOptionPane.showMessageDialog(this, "Reports Module",
                "Coming Soon", JOptionPane.INFORMATION_MESSAGE);
    }

    private void handleLogout() {
        new LoginFrame(authService, bookService, loanService).setVisible(true);
        this.dispose();
    }
}