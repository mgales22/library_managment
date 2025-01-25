package hr.library.view.frames;

import hr.library.model.Member;
import hr.library.service.AuthenticationService;
import hr.library.service.BookService;
import hr.library.service.LoanService;
import hr.library.view.panels.BrowseBooksPanel;
import hr.library.view.panels.ViewLoansPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 * Frame for the member dashboard.
 */
public class MemberDashboardFrame extends JFrame implements ActionListener {
    private final Member member;
    private final AuthenticationService authService;
    private final BookService bookService;
    private final LoanService loanService;
    private CardLayout cardLayout;
    private JPanel mainPanel;

    private static final String BROWSE_BOOKS = "BROWSE_BOOKS";
    private static final String VIEW_LOANS = "VIEW_LOANS";
    private static final String LOGOUT = "LOGOUT";
    private static final String DASHBOARD = "DASHBOARD";
    /**
     * Instantiates a new {@link MemberDashboardFrame} object.
     *
     * @param member the member
     * @param authService the authentication service
     * @param bookService the book service
     * @param loanService the loan service
     */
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
    /**
     * Initializes the components of the frame.
     */
    private void initializeComponents() {
        // Top Panel with Title
        JPanel topPanel = new JPanel();
        JLabel titleLabel = new JLabel("Member Dashboard - " + member.getUsername());
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        topPanel.add(titleLabel);

        // Center Panel with Main Buttons
        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton browseBooksButton = createStyledButton("Browse Books", "View available books");
        browseBooksButton.setActionCommand(BROWSE_BOOKS);
        browseBooksButton.addActionListener(this);

        JButton viewLoansButton = createStyledButton("View My Loans", "View your current loans");
        viewLoansButton.setActionCommand(VIEW_LOANS);
        viewLoansButton.addActionListener(this);

        JButton logoutButton = createStyledButton("Logout", "Exit to login screen");
        logoutButton.setActionCommand(LOGOUT);
        logoutButton.addActionListener(this);

        centerPanel.add(browseBooksButton);
        centerPanel.add(viewLoansButton);
        centerPanel.add(logoutButton);

        // Card Layout Setup
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.add(centerPanel, DASHBOARD);

        add(topPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
    }
    /**
     * Creates a styled button.
     *
     * @param text the text of the button
     * @param tooltip the tooltip of the button
     * @return the created button
     */
    private JButton createStyledButton(String text, String tooltip) {
        JButton button = new JButton(text);
        button.setToolTipText(tooltip);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        System.out.println("Action performed: " + command); // Debug log

        switch (command) {
            case BROWSE_BOOKS -> handleBrowseBooks();
            case VIEW_LOANS -> handleViewLoans();
            case LOGOUT -> handleLogout();
        }
    }
    /**
     * Handles the browse books action.
     */
    private void handleBrowseBooks() {
        BrowseBooksPanel browsePanel = new BrowseBooksPanel(
                bookService,
                loanService,
                member,
                mainPanel,
                cardLayout
        );
        mainPanel.add(browsePanel, BROWSE_BOOKS);
        cardLayout.show(mainPanel, BROWSE_BOOKS);
        mainPanel.revalidate();
        mainPanel.repaint();
    }
    /**
     * Handles the view loans action.
     */
    private void handleViewLoans() {
        ViewLoansPanel loansPanel = new ViewLoansPanel(
                loanService,
                member,
                mainPanel,
                cardLayout
        );
        mainPanel.add(loansPanel, VIEW_LOANS);
        cardLayout.show(mainPanel, VIEW_LOANS);
        mainPanel.revalidate();
        mainPanel.repaint();
    }
    /**
     * Handles the logout action.
     */
    private void handleLogout() {
        new LoginFrame(authService, bookService, loanService).setVisible(true);
        this.dispose();
    }

    public void showDashboard() {
        cardLayout.show(mainPanel, DASHBOARD);
    }
}