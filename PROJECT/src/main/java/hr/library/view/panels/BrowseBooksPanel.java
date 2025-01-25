package hr.library.view.panels;

import hr.library.model.Book;
import hr.library.model.Loan;
import hr.library.model.Member;
import hr.library.model.enums.BookStatus;
import hr.library.service.BookService;
import hr.library.service.LoanService;
import hr.library.service.filter.strategy.AuthorFilter;
import hr.library.service.filter.strategy.BookFilterStrategy;
import hr.library.service.filter.strategy.YearFilter;
import hr.library.util.JPAUtil;
import jakarta.persistence.EntityManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;
/**
 * Panel for browsing and borrowing books.
 */
public class BrowseBooksPanel extends JPanel {
    private final BookService bookService;
    private final LoanService loanService;
    private final Member member;
    private final JPanel mainPanel;
    private final CardLayout cardLayout;
    private DefaultTableModel tableModel;
    private JTable bookTable;
    private JTextField searchField;
    private JComboBox<String> filterTypeComboBox;
    private BookFilterStrategy currentFilter;
    private List<Book> currentBooks;
    /**
     * Instantiates a new {@link BrowseBooksPanel} object.
     *
     * @param bookService the {@link BookService} to use
     * @param loanService the {@link LoanService} to use
     * @param member the member
     * @param mainPanel the main panel
     * @param cardLayout the card layout
     */
    public BrowseBooksPanel(BookService bookService, LoanService loanService,
                            Member member, JPanel mainPanel, CardLayout cardLayout) {
        this.bookService = bookService;
        this.loanService = loanService;
        this.member = member;
        this.mainPanel = mainPanel;
        this.cardLayout = cardLayout;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initializeComponents();
        loadBooks();
    }
    /**
     * Initializes the components of the panel.
     */
    private void initializeComponents() {
        // Search and Filter Panel
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        // Search components
        searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");

        // Filter components
        filterTypeComboBox = new JComboBox<>(new String[]{"No Filter", "By Year", "By Author"});
        JButton applyFilterButton = new JButton("Apply Filter");

        searchButton.addActionListener(e -> searchBooks());
        applyFilterButton.addActionListener(e -> applyFilter());

        topPanel.add(new JLabel("Search:"));
        topPanel.add(searchField);
        topPanel.add(searchButton);
        topPanel.add(new JLabel("Filter:"));
        topPanel.add(filterTypeComboBox);
        topPanel.add(applyFilterButton);

        // Books Table
        String[] columns = {"ISBN", "Title", "Author", "Publication Year", "Available Copies", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        bookTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(bookTable);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton borrowButton = new JButton("Borrow Selected Book");
        JButton backButton = new JButton("Back to Dashboard");
        JButton resetButton = new JButton("Reset Filters");

        borrowButton.addActionListener(e -> handleBorrowBook());
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "DASHBOARD"));
        resetButton.addActionListener(e -> resetFilters());

        buttonPanel.add(borrowButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(backButton);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    /**
     * Applies the selected filter to the book list.
     */
    private void applyFilter() {
        String filterType = (String) filterTypeComboBox.getSelectedItem();
        String searchValue = searchField.getText().trim();

        if (searchValue.isEmpty() && !filterType.equals("No Filter")) {
            JOptionPane.showMessageDialog(this, "Please enter a search value");
            return;
        }

        try {
            switch (filterType) {
                case "By Year" -> {
                    int year = Integer.parseInt(searchValue);
                    currentFilter = new YearFilter(year);
                }
                case "By Author" -> currentFilter = new AuthorFilter(searchValue);
                default -> currentFilter = null;
            }
            refreshTableWithFilter();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid year");
        }
    }
    /**
     * Refreshes the table with the applied filter.
     */
    private void refreshTableWithFilter() {
        if (currentFilter != null) {
            List<Book> filteredBooks = currentFilter.filter(currentBooks);
            updateTableData(filteredBooks);
        } else {
            updateTableData(currentBooks);
        }
    }

    /**
     * Resets the filters and reloads the book list.
     */
    private void resetFilters() {
        currentFilter = null;
        filterTypeComboBox.setSelectedItem("No Filter");
        searchField.setText("");
        refreshTableWithFilter();
    }

    /**
     * Loads the books into the table.
     */
    private void loadBooks() {
        currentBooks = bookService.findAll();
        updateTableData(currentBooks);
    }

    /**
     * Searches for books based on the search term.
     */
    private void searchBooks() {
        String searchTerm = searchField.getText().trim();
        if (searchTerm.isEmpty()) {
            loadBooks();
            return;
        }

        currentBooks = bookService.findByAuthor(searchTerm);
        refreshTableWithFilter();
    }

    /**
     * Updates the table data with the given list of books.
     *
     * @param books the list of books
     */
    private void updateTableData(List<Book> books) {
        tableModel.setRowCount(0);
        for (Book book : books) {
            tableModel.addRow(new Object[]{
                    book.getIsbn(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getPublicationYear(),
                    book.getAvailableCopies() + "/" + book.getTotalCopies(),
                    book.getStatus()
            });
        }
    }

    /**
     * Handles the borrow book action.
     */
    private void handleBorrowBook() {
        int selectedRow = bookTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a book");
            return;
        }

        EntityManager em = JPAUtil.getEntityManager();
        try {
            String isbn = (String) tableModel.getValueAt(selectedRow, 0);
            Book book = bookService.findBookByIsbn(isbn);

            if (!member.canBorrowBooks()) {
                JOptionPane.showMessageDialog(this, "Cannot borrow more books");
                return;
            }

            LocalDate dueDate = LocalDate.now().plusDays(14);
            em.getTransaction().begin();
            Loan loan = loanService.createLoan(member.getId(), book.getId(), dueDate);
            em.getTransaction().commit();

            if (loan != null) {
                JOptionPane.showMessageDialog(this, "Book borrowed successfully");
                loadBooks();
            }
        } catch (Exception ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        } finally {
            em.close();
        }
    }
}