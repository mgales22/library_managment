package hr.library.view.panels;

import hr.library.model.Book;
import hr.library.model.Loan;
import hr.library.model.Member;
import hr.library.model.enums.BookStatus;
import hr.library.service.BookService;
import hr.library.service.LoanService;
import hr.library.util.JPAUtil;
import jakarta.persistence.EntityManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class BrowseBooksPanel extends JPanel {
    private final BookService bookService;
    private final LoanService loanService;
    private final Member member;
    private final JPanel mainPanel;
    private final CardLayout cardLayout;
    private DefaultTableModel tableModel;
    private JTable bookTable;
    private JTextField searchField;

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

    private void initializeComponents() {
        // Top Panel with Search
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel titleLabel = new JLabel("Available Books");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");
        JButton resetButton = new JButton("Reset");

        searchButton.addActionListener(e -> searchBooks());
        resetButton.addActionListener(e -> loadBooks());

        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(resetButton);

        topPanel.add(titleLabel, BorderLayout.WEST);
        topPanel.add(searchPanel, BorderLayout.EAST);

        // Table Panel
        String[] columns = {"ISBN", "Title", "Author", "Publication Year", "Publisher", "Available/Total", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        bookTable = new JTable(tableModel);
        bookTable.getSelectionModel().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(bookTable);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton borrowButton = new JButton("Borrow Selected Book");
        JButton backButton = new JButton("Back to Dashboard");

        borrowButton.addActionListener(e -> handleBorrowBook());
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "DASHBOARD"));

        buttonPanel.add(borrowButton);
        buttonPanel.add(backButton);

        // Main Layout
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void loadBooks() {
        tableModel.setRowCount(0);
        try {
            List<Book> books = bookService.findByStatus(BookStatus.AVAILABLE);
            displayBooks(books);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error loading books: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchBooks() {
        String searchTerm = searchField.getText().trim();
        if (searchTerm.isEmpty()) {
            loadBooks();
            return;
        }

        try {
            List<Book> books = bookService.findByAuthor(searchTerm);
            displayBooks(books.stream()
                    .filter(book -> book.getStatus() == BookStatus.AVAILABLE)
                    .toList());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error searching books: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void displayBooks(List<Book> books) {
        tableModel.setRowCount(0);
        for (Book book : books) {
            tableModel.addRow(new Object[]{
                    book.getIsbn(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getPublicationYear(),
                    book.getPublisher(),
                    book.getAvailableCopies() + "/" + book.getTotalCopies(),
                    book.getStatus()
            });
        }
    }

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