package hr.library.view.panels;

import hr.library.model.Member;
import hr.library.service.MemberService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
/**
 * Panel for managing member operations.
 */
public class ManageMembersPanel extends JPanel {

    private final DefaultTableModel tableModel;
    private final JTable memberTable;
    private final MemberService memberService;
    private final JPanel mainPanel;
    private final CardLayout cardLayout;

    /**
     * Instantiates a new {@link ManageMembersPanel} object.
     *
     * @param memberService the {@link MemberService} to use
     * @param mainPanel the main panel
     * @param cardLayout the card layout
     */
    public ManageMembersPanel(MemberService memberService, JPanel mainPanel, CardLayout cardLayout) {
        this.memberService = memberService;
        this.mainPanel = mainPanel;
        this.cardLayout = cardLayout;
        setLayout(new BorderLayout());

        // Table for displaying members
        String[] columnNames = {"ID", "Name", "Email", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0);
        memberTable = new JTable(tableModel);
        loadMembers();

        JScrollPane tableScrollPane = new JScrollPane(memberTable);
        add(tableScrollPane, BorderLayout.CENTER);

        // Buttons for actions
        JPanel buttonPanel = new JPanel();
        JButton deleteButton = new JButton("Delete Member");
        JButton backButton = new JButton("Back to Dashboard");

        deleteButton.addActionListener(e -> deleteMember());
        backButton.addActionListener(e -> goBackToDashboard());

        buttonPanel.add(deleteButton);
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * Loads the members into the table.
     */
    private void loadMembers() {
        tableModel.setRowCount(0); // Clear existing rows
        List<Member> members = memberService.getAllMembers();
        for (Member member : members) {
            tableModel.addRow(new Object[]{member.getId(), member.getUsername(), member.getEmail(), member.getStatus().toString()});
        }
    }

    /**
     * Deletes the selected member.
     */
    private void deleteMember() {
        int selectedRow = memberTable.getSelectedRow();
        if (selectedRow != -1) {
            Long memberId = (Long) tableModel.getValueAt(selectedRow, 0);
            int confirmation = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this member?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirmation == JOptionPane.YES_OPTION) {
                try {
                    memberService.deleteMember(memberId); // Ensure delete works with EntityManager
                    tableModel.removeRow(selectedRow);
                    JOptionPane.showMessageDialog(this, "Member deleted successfully.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error deleting member: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a member to delete.");
        }
    }

    /**
     * Goes back to the dashboard.
     */
    private void goBackToDashboard() {
        cardLayout.show(mainPanel, "DASHBOARD");
    }
}
