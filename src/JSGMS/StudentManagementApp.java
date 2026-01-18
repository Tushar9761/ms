package JSGMS;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StudentManagementApp extends JFrame {
    private JTextField nameField, s1Field, s2Field, s3Field;
    private JTable table;
    private DefaultTableModel model;

    public StudentManagementApp() {
        setTitle("Student Grade Management System");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(5, 2));
        nameField = new JTextField();
        s1Field = new JTextField();
        s2Field = new JTextField();
        s3Field = new JTextField();
        JButton addButton = new JButton("Add Student");

        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Subject 1 Marks:"));
        formPanel.add(s1Field);
        formPanel.add(new JLabel("Subject 2 Marks:"));
        formPanel.add(s2Field);
        formPanel.add(new JLabel("Subject 3 Marks:"));
        formPanel.add(s3Field);
        formPanel.add(new JLabel(""));
        formPanel.add(addButton);

        add(formPanel, BorderLayout.NORTH);

        // Table
        model = new DefaultTableModel(new String[]{"ID", "Name", "S1", "S2", "S3", "Total", "Avg", "Grade"}, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel btnPanel = new JPanel();
        JButton refreshBtn = new JButton("Refresh");
        JButton deleteBtn = new JButton("Delete Selected");
        btnPanel.add(refreshBtn);
        btnPanel.add(deleteBtn);
        add(btnPanel, BorderLayout.SOUTH);

        // Events
        addButton.addActionListener(e -> addStudent());
        refreshBtn.addActionListener(e -> loadStudents());
        deleteBtn.addActionListener(e -> deleteStudent());

        loadStudents();
    }

    private void addStudent() {
        try {
            String name = nameField.getText();
            int s1 = Integer.parseInt(s1Field.getText());
            int s2 = Integer.parseInt(s2Field.getText());
            int s3 = Integer.parseInt(s3Field.getText());

            Student s = new Student(name, s1, s2, s3);
            Connection conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO students (name, subject1, subject2, subject3, total, average, grade) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, s.getName());
            ps.setInt(2, s.getSubject1());
            ps.setInt(3, s.getSubject2());
            ps.setInt(4, s.getSubject3());
            ps.setInt(5, s.getTotal());
            ps.setFloat(6, s.getAverage());
            ps.setString(7, String.valueOf(s.getGrade()));
            ps.executeUpdate();
            conn.close();

            loadStudents();
            nameField.setText(""); s1Field.setText(""); s2Field.setText(""); s3Field.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void loadStudents() {
        try {
            model.setRowCount(0);
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("subject1"),
                        rs.getInt("subject2"),
                        rs.getInt("subject3"),
                        rs.getInt("total"),
                        rs.getFloat("average"),
                        rs.getString("grade")
                });
            }
            conn.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Load Error: " + ex.getMessage());
        }
    }

    private void deleteStudent() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            int id = (int) model.getValueAt(selectedRow, 0);
            try {
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement("DELETE FROM students WHERE id = ?");
                ps.setInt(1, id);
                ps.executeUpdate();
                conn.close();
                loadStudents();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Delete Error: " + ex.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(this, "Select a row to delete.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentManagementApp().setVisible(true));
    }
}

