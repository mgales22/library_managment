package hr.library.view.panels;

import hr.library.model.Loan;
import hr.library.model.Member;
import hr.library.model.enums.LoanStatus;
import hr.library.service.LoanService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;
/**
 * Goes back to the dashboard.
 */
public class ViewLoansPanel extends JPanel {
    private final LoanService loanService;
    private final Member member;
    private final JPanel mainPanel;
    private final CardLayout cardLayout;
    private DefaultTableModel tableModel;

    /**
     * Instantiates a new {@link ViewLoansPanel} object.
     *
     * @param loanService the {@link LoanService} to use
     * @param member the member
     * @param mainPanel the main panel
     * @param cardLayout the card layout
     */
    public ViewLoansPanel(LoanService loanService, Member member,
                          JPanel mainPanel, CardLayout cardLayout) {
        this.loanService = loanService;
        this.member = member;
        this.mainPanel = mainPanel;
        this.cardLayout = cardLayout;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initializeComponents();
        loadLoans();
    }

    /**
     * Initializes the components of the panel.
     */
    private void initializeComponents() {
        // Title Panel
        JPanel titlePanel = new JPanel();
        JLabel titleLabel = new JLabel("My Loans");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titlePanel.add(titleLabel);

        // Loans Table
        String[] columns = {"Book Title", "Author", "Loan Date", "Due Date", "Status", "Days Left"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable loansTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(loansTable);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton returnButton = new JButton("Return Selected Book");
        JButton backButton = new JButton("Back to Dashboard");

        returnButton.addActionListener(e -> handleReturnBook(loansTable.getSelectedRow()));
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "DASHBOARD"));

        buttonPanel.add(returnButton);
        buttonPanel.add(backButton);

        // Add components
        add(titlePanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * Loads the loans into the table.
     */
    private void loadLoans() {
        tableModel.setRowCount(0);
        List<Loan> loans = loanService.findByMember(member);

        LocalDate today = LocalDate.now();
        for (Loan loan : loans) {
            long daysLeft = java.time.temporal.ChronoUnit.DAYS.between(today, loan.getDueDate());
            String status = loan.getStatus() == LoanStatus.ACTIVE ?
                    (daysLeft < 0 ? "OVERDUE" : "ACTIVE") : loan.getStatus().toString();

            tableModel.addRow(new Object[]{
                    loan.getBook().getTitle(),
                    loan.getBook().getAuthor(),
                    loan.getLoanDate(),
                    loan.getDueDate(),
                    status,
                    daysLeft < 0 ? "Overdue by " + Math.abs(daysLeft) : daysLeft
            });
        }
    }

    /**
     * Handles the return book action.
     *
     * @param selectedRow the selected row
     */
    private void handleReturnBook(int selectedRow) {
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a loan to return",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            // Find the loan by matching book title and status
            List<Loan> loans = loanService.findByMember(member);
            String selectedTitle = (String) tableModel.getValueAt(selectedRow, 0);

            Loan loanToReturn = loans.stream()
                    .filter(loan -> loan.getBook().getTitle().equals(selectedTitle)
                            && loan.getStatus() == LoanStatus.ACTIVE)
                    .findFirst()
                    .orElseThrow(() -> new Exception("Loan not found"));

            loanService.returnBook(loanToReturn.getId());

            JOptionPane.showMessageDialog(this,
                    "Book returned successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            loadLoans();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error returning book: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}