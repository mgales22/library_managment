package hr.library.view.frames;

import javax.swing.*;
import java.awt.*;

public class MemberDashboardFrame extends JFrame {

    public MemberDashboardFrame() {
        // Postavljanje osnovnih parametara prozora
        setTitle("Library Management System - Member Dashboard");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Gornji panel (naslov)
        JPanel topPanel = new JPanel();
        JLabel titleLabel = new JLabel("Member Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        topPanel.add(titleLabel);

        // Središnji panel (opcije)
        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        JButton viewBooksButton = new JButton("View Available Books");
        JButton viewLoansButton = new JButton("View My Loans");

        centerPanel.add(viewBooksButton);
        centerPanel.add(viewLoansButton);

        // Dodavanje panela u glavni prozor
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        // Akcije za gumbe
        viewBooksButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "View Books clicked!", "Info", JOptionPane.INFORMATION_MESSAGE);
            // Otvori pregled dostupnih knjiga (BooksPanel)
        });

        viewLoansButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "View My Loans clicked!", "Info", JOptionPane.INFORMATION_MESSAGE);
            // Otvori pregled aktivnih posudbi člana
        });
    }
}
