package hr.library.view.frames;

import hr.library.model.Member;
import hr.library.service.BookService;
import hr.library.service.LoanService;
import hr.library.service.MemberService;

import javax.swing.*;
import java.awt.*;

public class MemberDashboardFrame extends JFrame {
    private final Member member;
    private final MemberService memberService;
    private final BookService bookService;
    private final LoanService loanService;

    public MemberDashboardFrame(Member member, MemberService memberService,
                                BookService bookService, LoanService loanService) {
        this.member = member;
        this.memberService = memberService;
        this.bookService = bookService;
        this.loanService = loanService;

        setTitle("Library System - Member Dashboard");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        initializeComponents();
    }

    private void initializeComponents() {
        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        JLabel welcomeLabel = new JLabel("Welcome, " + member.getUsername());
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        JLabel memberInfoLabel = new JLabel("Member ID: " + member.getMemberNumber());
        memberInfoLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        headerPanel.add(welcomeLabel, BorderLayout.NORTH);
        headerPanel.add(memberInfoLabel, BorderLayout.CENTER);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Main Menu Panel
        JPanel menuPanel = new JPanel(new GridLayout(2, 2, 15, 15));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton searchBooksBtn = createMenuButton("Search Books", "Browse available books");
        JButton myLoansBtn = createMenuButton("My Loans", "View your current loans");
        JButton profileBtn = createMenuButton("My Profile", "View and edit your profile");
        JButton logoutBtn = createMenuButton("Logout", "Exit to login screen");

        menuPanel.add(searchBooksBtn);
        menuPanel.add(myLoansBtn);
        menuPanel.add(profileBtn);
        menuPanel.add(logoutBtn);

        // Action Listeners
        searchBooksBtn.addActionListener(e -> handleSearchBooks());
        myLoansBtn.addActionListener(e -> handleMyLoans());
        profileBtn.addActionListener(e -> handleProfile());
        logoutBtn.addActionListener(e -> handleLogout());

        // Status Panel
        JPanel statusPanel = new JPanel(new BorderLayout());
        JLabel statusLabel = new JLabel("Account Status: " + member.getStatus());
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

    private void handleSearchBooks() {
        // TODO: Implement book search panel
        JOptionPane.showMessageDialog(this, "Book Search module will be implemented soon");
    }

    private void handleMyLoans() {
        // TODO: Implement loans panel
        JOptionPane.showMessageDialog(this, "My Loans module will be implemented soon");
    }

    private void handleProfile() {
        // TODO: Implement profile panel
        JOptionPane.showMessageDialog(this, "Profile module will be implemented soon");
    }

    private void handleLogout() {
        new LoginFrame(null, memberService, bookService, loanService).setVisible(true);
        dispose();
    }
}