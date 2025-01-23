package hr.library.view.frames;

import javax.swing.*;
import java.awt.*;

public class AdminDashboardFrame extends JFrame {

    public AdminDashboardFrame() {
        setTitle("Library Management System - Admin Dashboard");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Gornji panel (naslov)
        JPanel topPanel = new JPanel();
        JLabel titleLabel = new JLabel("Admin Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        topPanel.add(titleLabel);

        // Središnji panel (opcije)
        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        JButton manageBooksButton = new JButton("Manage Books");
        JButton manageMembersButton = new JButton("Manage Members");
        JButton viewReportsButton = new JButton("View Reports");
        JButton logoutButton = new JButton("Logout");

        centerPanel.add(manageBooksButton);
        centerPanel.add(manageMembersButton);
        centerPanel.add(viewReportsButton);
        centerPanel.add(logoutButton);

        // Dodavanje panela u glavni prozor
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        // Akcije za gumbe
        manageBooksButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Manage Books clicked!", "Info", JOptionPane.INFORMATION_MESSAGE);
            // Otvori ManageBooksPanel ili sličnu funkcionalnost
        });

        manageMembersButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Manage Members clicked!", "Info", JOptionPane.INFORMATION_MESSAGE);
            // Otvori ManageMembersPanel ili sličnu funkcionalnost
        });

        viewReportsButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "View Reports clicked!", "Info", JOptionPane.INFORMATION_MESSAGE);
            // Implementiraj funkcionalnost za prikaz izvješća
        });

        logoutButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Logged out!", "Info", JOptionPane.INFORMATION_MESSAGE);
            new LoginFrame(null).setVisible(true); // Vraća na Login
            this.dispose();
        });
    }
}

