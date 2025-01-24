package hr.library.view.frames;

import hr.library.model.Admin;
import hr.library.service.AdminService;
import hr.library.service.BookService;
import hr.library.service.LoanService;

import javax.swing.*;
import java.awt.*;

public class AdminDashboardFrame extends JFrame {
    private final AdminService adminService;
    private final BookService bookService;
    private final LoanService loanService;
    private final Admin admin;

    public AdminDashboardFrame(Admin admin, AdminService adminService,
                               BookService bookService, LoanService loanService) {
        this.admin = admin;
        this.adminService = adminService;
        this.bookService = bookService;
        this.loanService = loanService;

        setTitle("Library System - Admin Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        initializeComponents();
    }

    private void initializeComponents() {
        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        JLabel welcomeLabel = new JLabel("Welcome, " + admin.getUsername());
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        JLabel roleLabel = new JLabel("Administrator Dashboard");
        roleLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        headerPanel.add(welcomeLabel, BorderLayout.NORTH);
        headerPanel.add(roleLabel, BorderLayout.CENTER);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Main Menu Panel
        JPanel menuPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton manageBooksBtn = createMenuButton("Manage Books", "Manage library book inventory");
        JButton manageMembersBtn = createMenuButton("Manage Members", "Handle member accounts");
        JButton viewLoansBtn = createMenuButton("View Loans", "Monitor all book loans");
        JButton reportsBtn = createMenuButton("Reports", "Generate system reports");
        JButton systemSettingsBtn = createMenuButton("System Settings", "Configure system parameters");
        JButton logoutBtn = createMenuButton("Logout", "Exit to login screen");

        menuPanel.add(manageBooksBtn);
        menuPanel.add(manageMembersBtn);
        menuPanel.add(viewLoansBtn);
        menuPanel.add(reportsBtn);
        menuPanel.add(systemSettingsBtn);
        menuPanel.add(logoutBtn);

        // Action Listeners
        manageBooksBtn.addActionListener(e -> handleManageBooks());
        manageMembersBtn.addActionListener(e -> handleManageMembers());
        viewLoansBtn.addActionListener(e -> handleViewLoans());
        reportsBtn.addActionListener(e -> handleReports());
        systemSettingsBtn.addActionListener(e -> handleSystemSettings());
        logoutBtn.addActionListener(e -> handleLogout());

        // Status Panel
        JPanel statusPanel = new JPanel(new BorderLayout());
        JLabel statusLabel = new JLabel("Last system check: " + admin.getLastSystemCheck());
        statusPanel.add(statusLabel, BorderLayout.EAST);
        statusPanel.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));

        // Add all panels to frame
        add(headerPanel, BorderLayout.NORTH);
        add(menuPanel, BorderLayout.CENTER);
        add(statusPanel, BorderLayout.SOUTH);
    }

    private JButton createMenuButton(String text, String tooltip) {
        JButton button = new JButton(text);
        button.setToolTipText(tooltip);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        return button;
    }

    private void handleManageBooks() {
        // TODO: Implement book management panel
        JOptionPane.showMessageDialog(this, "Book Management module will be implemented soon");
    }

    private void handleManageMembers() {
        // TODO: Implement member management panel
        JOptionPane.showMessageDialog(this, "Member Management module will be implemented soon");
    }

    private void handleViewLoans() {
        // TODO: Implement loan viewing panel
        JOptionPane.showMessageDialog(this, "Loan View module will be implemented soon");
    }

    private void handleReports() {
        // TODO: Implement reports panel
        JOptionPane.showMessageDialog(this, "Reports module will be implemented soon");
    }

    private void handleSystemSettings() {
        // TODO: Implement settings panel
        JOptionPane.showMessageDialog(this, "Settings module will be implemented soon");
    }

    private void handleLogout() {
        new LoginFrame(adminService, null, bookService, loanService).setVisible(true);
        dispose();
    }
}