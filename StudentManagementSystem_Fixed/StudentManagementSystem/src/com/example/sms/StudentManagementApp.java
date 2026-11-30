package com.example.sms;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.util.List;

public class StudentManagementApp extends JFrame {
    private final StudentService service;
    private final DefaultTableModel tableModel;
    private final JTable table;
    private final JTextField searchField;
    private final JLabel statusLabel;

    private static final String[] COLUMNS =
            {"Student ID", "Name", "Email", "Phone", "Course", "Semester", "Marks", "Grade"};

    public StudentManagementApp(StudentService service) {
        this.service = service;
        setTitle("Student Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1000, 620));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(new EmptyBorder(18, 18, 14, 18));
        root.setBackground(new Color(245, 247, 251));
        setContentPane(root);

        JLabel heading = new JLabel("Student Management System");
        heading.setFont(new Font("SansSerif", Font.BOLD, 25));
        heading.setForeground(new Color(30, 48, 78));
        JLabel subheading = new JLabel("Manage student records • Add • Update • Search • Delete");
        subheading.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subheading.setForeground(new Color(95, 107, 125));
        JPanel header = new JPanel(new GridLayout(2, 1, 0, 5));
        header.setOpaque(false);
        header.add(heading);
        header.add(subheading);
        root.add(header, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(COLUMNS, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(29);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoCreateRowSorter(true);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 226, 235)));
        root.add(scrollPane, BorderLayout.CENTER);

        JButton addButton = button("Add Student", new Color(35, 116, 190));
        JButton editButton = button("Update Selected", new Color(64, 91, 140));
        JButton deleteButton = button("Delete Selected", new Color(190, 65, 65));
        JButton refreshButton = button("Refresh", new Color(95, 105, 120));
        searchField = new JTextField(18);
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JButton searchButton = button("Search", new Color(42, 139, 110));
        JButton showAllButton = button("Show All", new Color(95, 105, 120));

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        actions.setOpaque(false);
        actions.add(addButton);
        actions.add(editButton);
        actions.add(deleteButton);
        actions.add(refreshButton);
        actions.add(new JLabel("  Search:"));
        actions.add(searchField);
        actions.add(searchButton);
        actions.add(showAllButton);

        statusLabel = new JLabel("Ready");
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        statusLabel.setForeground(new Color(90, 101, 118));
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.add(actions, BorderLayout.CENTER);
        bottom.add(statusLabel, BorderLayout.SOUTH);
        root.add(bottom, BorderLayout.SOUTH);

        addButton.addActionListener(e -> openStudentDialog(null));
        editButton.addActionListener(e -> editSelected());
        deleteButton.addActionListener(e -> deleteSelected());
        refreshButton.addActionListener(e -> refreshTable(service.getAllStudents()));
        searchButton.addActionListener(e -> refreshTable(service.search(searchField.getText())));
        showAllButton.addActionListener(e -> {
            searchField.setText("");
            refreshTable(service.getAllStudents());
        });
        searchField.addActionListener(e -> refreshTable(service.search(searchField.getText())));

        refreshTable(service.getAllStudents());
    }

    private JButton button(String text, Color color) {
        JButton b = new JButton(text);
        b.setFocusPainted(false);
        b.setForeground(Color.WHITE);
        b.setBackground(color);
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setBorder(new EmptyBorder(9, 13, 9, 13));
        return b;
    }

    private void refreshTable(List<Student> students) {
        tableModel.setRowCount(0);
        for (Student s : students) {
            tableModel.addRow(new Object[]{s.getStudentId(), s.getName(), s.getEmail(),
                    s.getPhone(), s.getCourse(), s.getSemester(), s.getMarks(), s.getGrade()});
        }
        statusLabel.setText("Showing " + students.size() + " student(s)  |  Data is saved automatically");
    }

    private void openStudentDialog(Student existing) {
        JTextField idField = new JTextField(existing == null ? "" : existing.getStudentId());
        JTextField nameField = new JTextField(existing == null ? "" : existing.getName());
        JTextField emailField = new JTextField(existing == null ? "" : existing.getEmail());
        JTextField phoneField = new JTextField(existing == null ? "" : existing.getPhone());
        JTextField courseField = new JTextField(existing == null ? "" : existing.getCourse());
        JSpinner semesterSpinner = new JSpinner(new SpinnerNumberModel(
                existing == null ? 1 : existing.getSemester(), 1, 8, 1));
        JTextField marksField = new JTextField(existing == null ? "" : String.valueOf(existing.getMarks()));

        JPanel panel = new JPanel(new GridLayout(0, 2, 9, 9));
        panel.setPreferredSize(new Dimension(390, 300));
        panel.add(new JLabel("Student ID *")); panel.add(idField);
        panel.add(new JLabel("Full name *")); panel.add(nameField);
        panel.add(new JLabel("Email")); panel.add(emailField);
        panel.add(new JLabel("Phone")); panel.add(phoneField);
        panel.add(new JLabel("Course *")); panel.add(courseField);
        panel.add(new JLabel("Semester (1-8)")); panel.add(semesterSpinner);
        panel.add(new JLabel("Marks (0-100) *")); panel.add(marksField);

        int choice = JOptionPane.showConfirmDialog(this, panel,
                existing == null ? "Add Student" : "Update Student",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (choice != JOptionPane.OK_OPTION) return;

        try {
            double marks = Double.parseDouble(marksField.getText().trim());
            Student student = new Student(idField.getText(), nameField.getText(),
                    emailField.getText(), phoneField.getText(), courseField.getText(),
                    (Integer) semesterSpinner.getValue(), marks);
            if (existing == null) {
                service.addStudent(student);
                statusLabel.setText("Student added successfully.");
            } else {
                service.updateStudent(existing.getStudentId(), student);
                statusLabel.setText("Student updated successfully.");
            }
            refreshTable(service.getAllStudents());
        } catch (NumberFormatException ex) {
            showError("Enter a valid number for marks.");
        } catch (IllegalArgumentException | IOException ex) {
            showError(ex.getMessage());
        }
    }

    private void editSelected() {
        Student selected = getSelectedStudent();
        if (selected == null) {
            showError("Select a student row to update.");
            return;
        }
        openStudentDialog(selected);
    }

    private void deleteSelected() {
        Student selected = getSelectedStudent();
        if (selected == null) {
            showError("Select a student row to delete.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete student " + selected.getName() + " (" + selected.getStudentId() + ")?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                service.deleteStudent(selected.getStudentId());
                refreshTable(service.getAllStudents());
            } catch (IOException | IllegalArgumentException ex) {
                showError(ex.getMessage());
            }
        }
    }

    private Student getSelectedStudent() {
        int viewRow = table.getSelectedRow();
        if (viewRow < 0) return null;
        int modelRow = table.convertRowIndexToModel(viewRow);
        String id = String.valueOf(tableModel.getValueAt(modelRow, 0));
        return service.findById(id);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Student Management System",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                StudentRepository repository = new StudentRepository();
                StudentService service = new StudentService(repository);
                StudentManagementApp app = new StudentManagementApp(service);
                app.setVisible(true);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null,
                        "Unable to start application: " + ex.getMessage(),
                        "Startup Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
