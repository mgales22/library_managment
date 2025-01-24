package hr.library.view.frames;

import hr.library.model.Member;
import hr.library.service.AuthenticationService;
import hr.library.service.BookService;
import hr.library.service.LoanService;
import hr.library.service.MemberService;

import javax.swing.*;
import java.awt.*;

public class MemberDashboardFrame extends JFrame {
    private final Member member;
    private final AuthenticationService authService;
    private final BookService bookService;
    private final LoanService loanService;

    public MemberDashboardFrame(Member member, AuthenticationService authService,
                                BookService bookService, LoanService loanService) {
        this.member = member;
        this.authService = authService;
        this.bookService = bookService;
        this.loanService = loanService;

        setTitle("Library Management System - Member Dashboard");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        initializeComponents();
    }

    private void initializeComponents() {
        // Top Panel
        JPanel topPanel = new JPanel();
        JLabel titleLabel = new JLabel("Member Dashboard - " + member.getUsername());
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        topPanel.add(titleLabel);

        // Center Panel
        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton viewBooksButton = createStyledButton("View Available Books", "Browse library catalog");
        JButton viewLoansButton = createStyledButton("My Loans", "View your current loans");
        JButton logoutButton = createStyledButton("Logout", "Exit to login screen");

        centerPanel.add(viewBooksButton);
        centerPanel.add(viewLoansButton);
        centerPanel.add(logoutButton);

        // Add components to frame
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        // Button Actions
        viewBooksButton.addActionListener(e -> handleViewBooks());
        viewLoansButton.addActionListener(e -> handleViewLoans());
        logoutButton.addActionListener(e -> handleLogout());
    }

    private JButton createStyledButton(String text, String tooltip) {
        JButton button = new JButton(text);
        button.setToolTipText(tooltip);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        return button;
    }

    private void handleViewBooks() {
        // Implement book browsing functionality
        JOptionPane.showMessageDialog(this, "Book Catalog Module",
                "Coming Soon", JOptionPane.INFORMATION_MESSAGE);
    }

    private void handleViewLoans() {
        // Implement loan viewing functionality
        JOptionPane.showMessageDialog(this, "My Loans Module",
                "Coming Soon", JOptionPane.INFORMATION_MESSAGE);
    }

    private void handleLogout() {
        new LoginFrame(authService, bookService, loanService).setVisible(true);
        this.dispose();
    }
}