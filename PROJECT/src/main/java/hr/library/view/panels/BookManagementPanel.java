package hr.library.view.panels;

import hr.library.model.Book;
import hr.library.service.BookService;
import hr.library.view.frames.AdminDashboardFrame;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Panel for managing book operations.
 */
public class BookManagementPanel extends JPanel {
    private final BookService bookService;
    private final JPanel mainPanel;
    private final CardLayout cardLayout;
    private JTable bookTable;
    private DefaultTableModel tableModel;
    private JTextField isbnField, titleField, authorField, yearField, publisherField, copiesField;
    /**
     * Instantiates a new {@link BookManagementPanel} object.
     *
     * @param bookService the {@link BookService} to use
     * @param mainPanel the main panel
     * @param cardLayout the card layout
     */
    public BookManagementPanel(BookService bookService, JPanel mainPanel, CardLayout cardLayout) {
        this.bookService = bookService;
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
        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        isbnField = new JTextField();
        titleField = new JTextField();
        authorField = new JTextField();
        yearField = new JTextField();
        publisherField = new JTextField();
        copiesField = new JTextField();

        formPanel.add(new JLabel("ISBN:"));
        formPanel.add(isbnField);
        formPanel.add(new JLabel("Title:"));
        formPanel.add(titleField);
        formPanel.add(new JLabel("Author:"));
        formPanel.add(authorField);
        formPanel.add(new JLabel("Publication Year:"));
        formPanel.add(yearField);
        formPanel.add(new JLabel("Publisher:"));
        formPanel.add(publisherField);
        formPanel.add(new JLabel("Total Copies:"));
        formPanel.add(copiesField);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        JButton addButton = new JButton("Add Book");
        JButton deleteButton = new JButton("Delete Book");
        JButton clearButton = new JButton("Clear Fields");
        JButton returnButton = new JButton("Return");

        deleteButton.setEnabled(false);

        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(returnButton);

        // Table
        String[] columns = {"ISBN", "Title", "Author", "Year", "Publisher", "Available/Total", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        bookTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(bookTable);

        // Layout
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Event Handlers
        addButton.addActionListener(e -> handleAddBook());
        deleteButton.addActionListener(e -> handleDeleteBook());
        clearButton.addActionListener(e -> clearFields());
        returnButton.addActionListener(e -> handleReturn());

        bookTable.getSelectionModel().addListSelectionListener(e -> {
            int selectedRow = bookTable.getSelectedRow();
            deleteButton.setEnabled(selectedRow != -1);
        });
    }
    /**
     * Handles the return action.
     */
    private void handleReturn() {
        JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
        if (parentFrame instanceof AdminDashboardFrame adminDashboardFrame) {
            adminDashboardFrame.showDashboard(); // Pozovi metodu za prikaz dashboarda
        }
    }


    /**
     * Handles the add book action.
     */
    public void handleAddBook() {
        try {
            validateFields();
            Book newBook = new Book(
                    isbnField.getText(),
                    titleField.getText(),
                    authorField.getText(),
                    Integer.parseInt(yearField.getText()),
                    publisherField.getText(),
                    Integer.parseInt(copiesField.getText())
            );

            Book savedBook = bookService.addBook(newBook);
            addBookToTable(savedBook);
            clearFields();
            JOptionPane.showMessageDialog(this, "Book added successfully!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }


    /**
     * Handles the delete book action.
     */
    public void handleDeleteBook() {
        int selectedRow = bookTable.getSelectedRow();
        if (selectedRow != -1) {
            try {
                String isbn = (String) tableModel.getValueAt(selectedRow, 0);
                Book book = bookService.findBookByIsbn(isbn);
                bookService.deleteBook(book);
                tableModel.removeRow(selectedRow);
                JOptionPane.showMessageDialog(this, "Book deleted successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Error deleting book: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    /**
     * Validates the input fields.
     */
    private void validateFields() {
        if (isbnField.getText().trim().isEmpty() ||
                titleField.getText().trim().isEmpty() ||
                authorField.getText().trim().isEmpty() ||
                yearField.getText().trim().isEmpty() ||
                publisherField.getText().trim().isEmpty() ||
                copiesField.getText().trim().isEmpty()) {
            throw new IllegalArgumentException("All fields are required");
        }
    }
    /**
     * Clears the input fields.
     */
    private void clearFields() {
        isbnField.setText("");
        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        publisherField.setText("");
        copiesField.setText("");
    }
    /**
     * Loads the books into the table.
     */
    private void loadBooks() {
        tableModel.setRowCount(0);
        List<Book> books = bookService.findAll();
        for (Book book : books) {
            addBookToTable(book);
        }
    }
    /**
     * Adds a book to the table.
     *
     * @param book the book to add
     */
    private void addBookToTable(Book book) {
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