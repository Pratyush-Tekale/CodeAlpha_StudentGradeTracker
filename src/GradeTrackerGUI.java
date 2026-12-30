import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class GradeTrackerGUI extends JFrame {
    private ArrayList<Student> students;
    private JTextField nameField;
    private JTextField subjectField;
    private JTextField marksField;
    private DefaultTableModel tableModel;
    private JLabel summaryLabel;

    public GradeTrackerGUI() {
        students = new ArrayList<>();

        setTitle("Student Grade Tracker");
        setSize(800, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(12, 12));
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // Top: Title + Input Bar
        JPanel topPanel = new JPanel(new BorderLayout(8, 8));

        JLabel titleLabel = new JLabel("Student Grade Tracker");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        topPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add / Update Subject Marks"));

        nameField = new JTextField(12);
        subjectField = new JTextField(10);
        marksField = new JTextField(6);
        JButton addButton = new JButton("Add Grade");
        JButton clearButton = new JButton("Clear Fields");

        addButton.setBackground(new Color(45, 118, 232));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);

        inputPanel.add(new JLabel("Student Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Subject:"));
        inputPanel.add(subjectField);
        inputPanel.add(new JLabel("Marks (0-100):"));
        inputPanel.add(marksField);
        inputPanel.add(addButton);
        inputPanel.add(clearButton);

        topPanel.add(inputPanel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);

        // Center: Table for Students & Grades
        String[] columns = {"Student Name", "Subjects & Marks", "Average", "Highest", "Lowest"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // read-only table
            }
        };
        JTable table = new JTable(tableModel);
        table.setRowHeight(26);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Summary Report"));
        add(scrollPane, BorderLayout.CENTER);

        // Bottom: Class-wide summary bar
        JPanel bottomPanel = new JPanel(new BorderLayout());
        summaryLabel = new JLabel("Total Students: 0 | Class Average: 0.00 | Top Score: 0.00 | Lowest Score: 0.00");
        summaryLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(6, 4, 2, 4));
        bottomPanel.add(summaryLabel, BorderLayout.WEST);

        JButton resetAllButton = new JButton("Reset All Data");
        bottomPanel.add(resetAllButton, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);

        // Event Listeners
        addButton.addActionListener(e -> handleAddGrade());
        clearButton.addActionListener(e -> clearFields());
        resetAllButton.addActionListener(e -> handleResetAll());
    }

    private void handleAddGrade() {
        String name = nameField.getText().trim();
        String subject = subjectField.getText().trim();
        String marksText = marksField.getText().trim();

        if (name.isEmpty() || subject.isEmpty() || marksText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in Name, Subject, and Marks.", "Missing Input", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            double marks = Double.parseDouble(marksText);
            Student student = findOrCreateStudent(name);
            student.addGrade(subject, marks);

            refreshTableAndSummary();
            subjectField.setText("");
            marksField.setText("");
            subjectField.requestFocus();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Marks must be a valid number.", "Invalid Number", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Marks", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Student findOrCreateStudent(String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        Student newStudent = new Student(name);
        students.add(newStudent);
        return newStudent;
    }

    private void refreshTableAndSummary() {
        tableModel.setRowCount(0);

        double totalAvgSum = 0.0;
        double classHigh = -1.0;
        double classLow = 101.0;
        boolean hasAnyGrade = false;

        for (Student s : students) {
            tableModel.addRow(new Object[]{
                s.getName(),
                s.getGrades().toString(),
                String.format("%.2f", s.getAverage()),
                String.format("%.2f", s.getHighest()),
                String.format("%.2f", s.getLowest())
            });

            if (!s.getGrades().isEmpty()) {
                hasAnyGrade = true;
                totalAvgSum += s.getAverage();
                if (s.getHighest() > classHigh) classHigh = s.getHighest();
                if (s.getLowest() < classLow) classLow = s.getLowest();
            }
        }

        if (hasAnyGrade) {
            double classAvg = totalAvgSum / students.size();
            summaryLabel.setText(String.format(
                "Total Students: %d | Class Average: %.2f | Top Score: %.2f | Lowest Score: %.2f",
                students.size(), classAvg, classHigh, classLow
            ));
        } else {
            summaryLabel.setText("Total Students: 0 | Class Average: 0.00 | Top Score: 0.00 | Lowest Score: 0.00");
        }
    }

    private void clearFields() {
        nameField.setText("");
        subjectField.setText("");
        marksField.setText("");
        nameField.requestFocus();
    }

    private void handleResetAll() {
        int confirm = JOptionPane.showConfirmDialog(this, "Clear all students and grades?", "Confirm Reset", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            students.clear();
            refreshTableAndSummary();
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // fallback to default look and feel
        }

        SwingUtilities.invokeLater(() -> {
            new GradeTrackerGUI().setVisible(true);
        });
    }
}
