package hr.library.view.panels;

import hr.library.model.Book;
import hr.library.model.Loan;
import hr.library.model.Member;
import hr.library.model.enums.BookStatus;
import hr.library.model.enums.LoanStatus;
import hr.library.service.BookService;
import hr.library.service.LoanService;
import hr.library.service.MemberService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
/**
 * Panel for viewing reports.
 */
public class ViewReportsPanel extends JPanel {
    private final BookService bookService;
    private final LoanService loanService;
    private final MemberService memberService;
    private final JPanel mainPanel;
    private final CardLayout cardLayout;
    private DefaultTableModel bookStatsModel;
    private DefaultTableModel overdueLoansModel;
    /**
     * Instantiates a new {@link ViewReportsPanel} object.
     *
     * @param bookService the {@link BookService} to use
     * @param loanService the {@link LoanService} to use
     * @param memberService the {@link MemberService} to use
     * @param mainPanel the main panel
     * @param cardLayout the card layout
     */
    public ViewReportsPanel(BookService bookService, LoanService loanService,
                            MemberService memberService, JPanel mainPanel,
                            CardLayout cardLayout) {
        this.bookService = bookService;
        this.loanService = loanService;
        this.memberService = memberService;
        this.mainPanel = mainPanel;
        this.cardLayout = cardLayout;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initializeComponents();
        loadData();
    }

    /**
     * Initializes the components of the panel.
     */
    private void initializeComponents() {
        JPanel contentPanel = new JPanel(new GridLayout(2, 1, 10, 10));

        // Book Statistics Table
        JPanel bookStatsPanel = new JPanel(new BorderLayout());
        bookStatsPanel.setBorder(BorderFactory.createTitledBorder("Book Statistics"));
        String[] bookStatsColumns = {"Status", "Count"};
        bookStatsModel = new DefaultTableModel(bookStatsColumns, 0);
        JTable bookStatsTable = new JTable(bookStatsModel);
        bookStatsPanel.add(new JScrollPane(bookStatsTable));

        // Overdue Loans Table
        JPanel overdueLoansPanel = new JPanel(new BorderLayout());
        overdueLoansPanel.setBorder(BorderFactory.createTitledBorder("Overdue Loans"));
        String[] overdueColumns = {"Member", "Book Title", "Due Date", "Days Overdue"};
        overdueLoansModel = new DefaultTableModel(overdueColumns, 0);
        JTable overdueTable = new JTable(overdueLoansModel);
        overdueLoansPanel.add(new JScrollPane(overdueTable));

        contentPanel.add(bookStatsPanel);
        contentPanel.add(overdueLoansPanel);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton refreshButton = new JButton("Refresh Data");
        JButton backButton = new JButton("Back to Dashboard");

        refreshButton.addActionListener(e -> loadData());
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "DASHBOARD"));

        buttonPanel.add(refreshButton);
        buttonPanel.add(backButton);

        add(contentPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * Loads the data for the reports.
     */
    private void loadData() {
        loadBookStatistics();
        loadOverdueLoans();
    }

    /**
     * Loads the book statistics.
     */
    private void loadBookStatistics() {
        bookStatsModel.setRowCount(0);
        List<Book> allBooks = bookService.findAll();

        Map<BookStatus, Long> statusCounts = allBooks.stream()
                .collect(Collectors.groupingBy(Book::getStatus, Collectors.counting()));

        for (BookStatus status : BookStatus.values()) {
            bookStatsModel.addRow(new Object[]{
                    status.toString(),
                    statusCounts.getOrDefault(status, 0L)
            });
        }
    }

    /**
     * Loads the overdue loans.
     */
    private void loadOverdueLoans() {
        overdueLoansModel.setRowCount(0);
        List<Loan> overdueLoans = loanService.findOverdueLoans();
        LocalDate today = LocalDate.now();

        for (Loan loan : overdueLoans) {
            long daysOverdue = java.time.temporal.ChronoUnit.DAYS.between(
                    loan.getDueDate(), today);

            overdueLoansModel.addRow(new Object[]{
                    loan.getMember().getUsername(),
                    loan.getBook().getTitle(),
                    loan.getDueDate(),
                    daysOverdue
            });
        }
    }
}