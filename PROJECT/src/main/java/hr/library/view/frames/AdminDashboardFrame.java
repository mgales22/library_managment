package hr.library.view.frames;

import hr.library.model.Admin;
import hr.library.service.AuthenticationService;
import hr.library.service.BookService;
import hr.library.service.LoanService;
import hr.library.service.MemberService;
import hr.library.view.panels.BookManagementPanel;
import hr.library.view.panels.ManageMembersPanel;
import hr.library.view.panels.ViewReportsPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 * Frame for the admin dashboard.
 */
public class AdminDashboardFrame extends JFrame implements ActionListener {
    private final Admin admin;
    private final AuthenticationService authService;
    private final BookService bookService;
    private final LoanService loanService;
    private CardLayout cardLayout;
    private JPanel mainPanel;

    private static final String MANAGE_BOOKS = "MANAGE_BOOKS";
    private static final String MANAGE_MEMBERS = "MANAGE_MEMBERS";
    private static final String VIEW_REPORTS = "VIEW_REPORTS";
    private static final String LOGOUT = "LOGOUT";
    private static final String DASHBOARD = "DASHBOARD";

    /**
     * Instantiates a new {@link AdminDashboardFrame} object.
     *
     * @param admin the admin
     * @param authService the authentication service
     * @param bookService the book service
     * @param loanService the loan service
     */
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

    /**
     * Initializes the components of the frame.
     */
    private void initializeComponents() {
        JPanel topPanel = new JPanel();
        JLabel titleLabel = new JLabel("Admin Dashboard - " + admin.getUsername());
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        topPanel.add(titleLabel);

        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton manageBooksButton = createStyledButton("Manage Books", "Book management");
        manageBooksButton.setActionCommand(MANAGE_BOOKS);
        manageBooksButton.addActionListener(this);

        JButton manageMembersButton = createStyledButton("Manage Members", "Member management");
        manageMembersButton.setActionCommand(MANAGE_MEMBERS);
        manageMembersButton.addActionListener(this);

        JButton viewReportsButton = createStyledButton("View Reports", "View library reports");
        viewReportsButton.setActionCommand(VIEW_REPORTS);
        viewReportsButton.addActionListener(this);

        JButton logoutButton = createStyledButton("Logout", "Exit to login screen");
        logoutButton.setActionCommand(LOGOUT);
        logoutButton.addActionListener(this);

        centerPanel.add(manageBooksButton);
        centerPanel.add(manageMembersButton);
        centerPanel.add(viewReportsButton);
        centerPanel.add(logoutButton);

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
        System.out.println("Action performed: " + command); // Debug

        switch (command) {
            case MANAGE_BOOKS -> handleManageBooks();
            case MANAGE_MEMBERS -> handleManageMembers();
            case VIEW_REPORTS -> handleViewReports();
            case LOGOUT -> handleLogout();
        }
    }
    /**
     * Handles the manage books action.
     */
    private void handleManageBooks() {
        BookManagementPanel bookPanel = new BookManagementPanel(bookService,mainPanel,cardLayout);
        mainPanel.add(bookPanel, "BOOKS");
        cardLayout.show(mainPanel, "BOOKS");
        mainPanel.revalidate();
        mainPanel.repaint();
    }
    /**
     * Handles the manage members action.
     */
    private void handleManageMembers() {
        ManageMembersPanel membersPanel = new ManageMembersPanel(authService.getMemberService(), mainPanel, cardLayout);
        mainPanel.add(membersPanel, MANAGE_MEMBERS);
        cardLayout.show(mainPanel, MANAGE_MEMBERS);
        mainPanel.revalidate();
        mainPanel.repaint();
    }
    /**
     * Handles the view reports action.
     */
    private void handleViewReports() {
        ViewReportsPanel reportsPanel = new ViewReportsPanel(
                bookService,
                loanService,
                authService.getMemberService(),
                mainPanel,
                cardLayout
        );
        mainPanel.add(reportsPanel, VIEW_REPORTS);
        cardLayout.show(mainPanel, VIEW_REPORTS);
    }
    /**
     * Handles the logout action.
     */
    private void handleLogout() {
        new LoginFrame(authService, bookService, loanService).setVisible(true);
        this.dispose();
    }
    /**
     * Shows the dashboard.
     */
    public void showDashboard() {
        cardLayout.show(mainPanel, DASHBOARD);
    }

}